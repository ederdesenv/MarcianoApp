package com.example.marcianoapp

import android.content.Intent
import android.os.Bundle
import android.view.animation.AnimationUtils
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.marcianoapp.RoboController.TipoRobo

class MainActivity : AppCompatActivity() {

    private lateinit var etMensagem: EditText
    private lateinit var btnEnviar: Button
    private lateinit var tvDica: TextView
    private lateinit var tvTituloRobo: TextView
    private lateinit var ivRobo: ImageView
    private lateinit var rgTipoRobo: RadioGroup
    private lateinit var rbBasico: RadioButton
    private lateinit var rbAvancado: RadioButton
    private lateinit var rbPremium: RadioButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        bindViews()
        setupRoboSelector()
        setupEnviarButton()
        atualizarUI()
    }

    override fun onResume() {
        super.onResume()
        // Limpa o campo ao voltar da tela de resposta
        etMensagem.text.clear()
        etMensagem.requestFocus()
    }

    private fun bindViews() {
        etMensagem    = findViewById(R.id.etMensagem)
        btnEnviar     = findViewById(R.id.btnEnviar)
        tvDica        = findViewById(R.id.tvDica)
        tvTituloRobo  = findViewById(R.id.tvTituloRobo)
        ivRobo        = findViewById(R.id.ivRobo)
        rgTipoRobo    = findViewById(R.id.rgTipoRobo)
        rbBasico      = findViewById(R.id.rbBasico)
        rbAvancado    = findViewById(R.id.rbAvancado)
        rbPremium     = findViewById(R.id.rbPremium)
    }

    private fun setupRoboSelector() {
        rgTipoRobo.setOnCheckedChangeListener { _, checkedId ->
            RoboController.tipoAtual = when (checkedId) {
                R.id.rbAvancado -> TipoRobo.AVANCADO
                R.id.rbPremium  -> TipoRobo.PREMIUM
                else            -> TipoRobo.BASICO
            }
            atualizarUI()
            // Animação de troca de robô
            val anim = AnimationUtils.loadAnimation(this, R.anim.bounce)
            ivRobo.startAnimation(anim)
        }
    }

    private fun setupEnviarButton() {
        btnEnviar.setOnClickListener {
            val mensagem = etMensagem.text.toString().trim()
            if (mensagem.isEmpty()) {
                etMensagem.error = "Digite uma mensagem para o Marciano!"
                return@setOnClickListener
            }
            val intent = Intent(this, RespostaActivity::class.java).apply {
                putExtra("MENSAGEM", mensagem)
                putExtra("TIPO_ROBO", RoboController.tipoAtual.name)
            }
            startActivity(intent)
        }
    }

    private fun atualizarUI() {
        tvTituloRobo.text = RoboController.nomeRobo()
        tvDica.text       = RoboController.dicaRobo()

        // Troca o drawable do robô conforme o tipo
        val drawableId = when (RoboController.tipoAtual) {
            TipoRobo.AVANCADO -> R.drawable.ic_robo_avancado
            TipoRobo.PREMIUM  -> R.drawable.ic_robo_premium
            else              -> R.drawable.ic_robo_basico
        }
        ivRobo.setImageResource(drawableId)
    }
}
