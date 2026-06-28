package com.example.marcianoapp

// Interface para ações personalizadas
interface AcaoPersonalizada {
    fun executar(): String
}

open class Marciano {
    open fun responda(frase: String?): String {
        if (frase.isNullOrBlank()) return "Não me incomode"
        val fraseTrim = frase.trim()
        val ehPergunta = fraseTrim.endsWith("?")
        val contemEu = fraseTrim.contains("eu", ignoreCase = true)
        val ehGrito = fraseTrim == fraseTrim.uppercase() && fraseTrim.any { it.isLetter() }
        return when {
            ehPergunta && ehGrito -> "Relaxa, eu sei o que estou fazendo!"
            ehPergunta            -> "Certamente"
            ehGrito               -> "Opa! Calma aí!"
            contemEu              -> "A responsabilidade é sua"
            else                  -> "Tudo bem, como quiser"
        }
    }
}

open class MarcianoAvancado : Marciano() {
    fun responda(operacao: String, a: Double, b: Double): String {
        val resultado = when (operacao.lowercase()) {
            "some"        -> a + b
            "subtraia"    -> a - b
            "multiplique" -> a * b
            "divida"      -> if (b != 0.0) a / b else return "Não posso dividir por zero!"
            else          -> return super.responda(operacao)
        }
        return "Essa eu sei: $resultado"
    }

    override fun responda(frase: String?): String {
        if (frase.isNullOrBlank()) return super.responda(frase)
        val partes = frase.trim().split("\\s+".toRegex())
        if (partes.size == 3) {
            val a = partes[1].toDoubleOrNull()
            val b = partes[2].toDoubleOrNull()
            if (a != null && b != null) {
                return responda(partes[0], a, b)
            }
        }
        return super.responda(frase)
    }
}

class MostrarMensagem : AcaoPersonalizada {
    override fun executar(): String =
        "✨ Ação personalizada: 'Nunca desista dos seus sonhos!' ✨"
}

class MarcianoPremium(private val acao: AcaoPersonalizada) : MarcianoAvancado() {
    override fun responda(frase: String?): String {
        if (frase.isNullOrBlank()) return super.responda(frase)
        if (frase.contains("agir", ignoreCase = true)) {
            return "É pra já!\n${acao.executar()}"
        }
        return super.responda(frase)
    }
}

// Singleton para acesso global ao robô selecionado
object RoboController {
    enum class TipoRobo { BASICO, AVANCADO, PREMIUM }

    private val basico   = Marciano()
    private val avancado = MarcianoAvancado()
    private val premium  = MarcianoPremium(MostrarMensagem())

    var tipoAtual: TipoRobo = TipoRobo.BASICO

    fun responder(mensagem: String): String {
        return when (tipoAtual) {
            TipoRobo.BASICO    -> basico.responda(mensagem)
            TipoRobo.AVANCADO  -> avancado.responda(mensagem)
            TipoRobo.PREMIUM   -> premium.responda(mensagem)
        }
    }

    fun nomeRobo(): String = when (tipoAtual) {
        TipoRobo.BASICO   -> "Marciano"
        TipoRobo.AVANCADO -> "Marciano Avançado"
        TipoRobo.PREMIUM  -> "Marciano Premium"
    }

    fun dicaRobo(): String = when (tipoAtual) {
        TipoRobo.BASICO   -> "Digite qualquer mensagem ou pergunta!"
        TipoRobo.AVANCADO -> "Posso calcular! Ex: \"some 10 5\", \"divida 8 2\""
        TipoRobo.PREMIUM  -> "Diga \"agir\" para ver minha ação especial!"
    }
}
