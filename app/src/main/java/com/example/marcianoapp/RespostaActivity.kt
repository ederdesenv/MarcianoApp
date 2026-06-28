package com.example.marcianoapp

import android.os.Bundle
import android.view.animation.AnimationUtils
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.marcianoapp.RoboController.TipoRobo

class RespostaActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_resposta)

        val tvMensagemUsuario: TextView = findViewById(R.id.tvMensagemUsuario)
        val tvResposta: TextView        = findViewById(R.id.tvResposta)
        val tvNomeRobo: TextView        = findViewById(R.id.tvNomeRobo)
        val btnVoltar: Button           = findViewById(R.id.btnVoltar)
        val ivRoboResposta: ImageView   = findViewById(R.id.ivRoboResposta)

        // Recupera dados do Intent
        val mensagem = intent.getStringExtra("MENSAGEM") ?: ""
        val tipoStr  = intent.getStringExtra("TIPO_ROBO") ?: TipoRobo.BASICO.name
        RoboController.tipoAtual = TipoRobo.valueOf(tipoStr)

        // Gera resposta
        val resposta = RoboController.responder(mensagem)

        // Preenche UI
        tvMensagemUsuario.text = "\"$mensagem\""
        tvResposta.text        = resposta
        tvNomeRobo.text        = RoboController.nomeRobo()

        val drawableId = when (RoboController.tipoAtual) {
            TipoRobo.AVANCADO -> R.drawable.ic_robo_avancado
            TipoRobo.PREMIUM  -> R.drawable.ic_robo_premium
            else              -> R.drawable.ic_robo_basico
        }
        ivRoboResposta.setImageResource(drawableId)

        // Animação de entrada da resposta
        val fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in)
        tvResposta.startAnimation(fadeIn)

        // Botão voltar volta à MainActivity e limpa o campo (onResume cuida disso)
        btnVoltar.setOnClickListener {
            finish()
        }
    }

    // Botão físico de voltar do Android também funciona normalmente
    // (finish() é chamado automaticamente pelo sistema)
}
