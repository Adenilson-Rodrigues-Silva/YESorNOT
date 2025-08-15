package com.example.yesornot

import android.animation.ObjectAnimator
import android.content.Intent
import android.graphics.Rect
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import kotlin.random.Random
import android.os.VibrationEffect
import android.os.Vibrator


class QuestionActivity : AppCompatActivity() {

    private var noClickCount = 0
    private lateinit var txtMensagem: TextView
    private lateinit var btnPremio: Button
    private lateinit var btnYes: Button
    private lateinit var btnNo: Button
    private lateinit var layout: ConstraintLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_question)

        btnYes = findViewById(R.id.btnYes)
        btnNo = findViewById(R.id.btnNo)
        layout = findViewById(R.id.questionLayout)
        txtMensagem = findViewById(R.id.txtMensagem)
        btnPremio = findViewById(R.id.btnPremio)

        // Deixa o botão invisível mas ainda clicável
        btnPremio.alpha = 0f
        btnPremio.isClickable = true

        // Botão SIM
        btnYes.setOnClickListener {
            vibrar() // vibra ao clicar
            val intent = Intent(this, ResultActivity::class.java)
            intent.putExtra("NO_CLICK_COUNT", noClickCount)
            startActivity(intent)
        }

        // Botão NÃO
        btnNo.setOnClickListener {
            vibrar() // vibra ao clicar
            noClickCount++
            efeitoClique(btnNo)      // efeito de encolher
            moverBotaoAleatorio(btnNo) // move aleatoriamente
            atualizarFrases(noClickCount) // atualiza mensagens
        }


        // Botão SECRETO (ela só vai achar se clicar sem ver)
        btnPremio.setOnClickListener {
            vibrar() // vibra ao clicar
            AlertDialog.Builder(this)
                .setTitle("🎉 Surpresa Secreta!")
                .setMessage("Você encontrou o botão secreto! ❤️\nPrêmio: UM LANBEJO DA ARYA")
                .setPositiveButton("Ebaa!") { dialog, _ -> dialog.dismiss() }
                .show()
        }

    }

    private fun animarBotao(botao: Button) {
        ObjectAnimator.ofFloat(botao, "translationY", -120f).apply {
            duration = 150
            repeatCount = 1
            repeatMode = ObjectAnimator.REVERSE
            start()
        }
    }


    private fun moverBotaoAleatorio(botao: Button) {
        botao.post {
            val maxX = layout.width - botao.width
            val maxY = layout.height - botao.height

            var randomX: Int
            var randomY: Int

            val yesRect = Rect(
                btnYes.x.toInt(),
                btnYes.y.toInt(),
                (btnYes.x + btnYes.width).toInt(),
                (btnYes.y + btnYes.height).toInt()
            )

            do {
                randomX = Random.nextInt(0, maxX)
                randomY = Random.nextInt(0, maxY)

                val margin = 20
                val noRect = Rect(
                    randomX - margin,
                    randomY - margin,
                    randomX + botao.width + margin,
                    randomY + botao.height + margin
                )
            } while (Rect.intersects(yesRect, noRect))

            // Cria rastro na posição atual antes de mover
            criarRastro(botao.x, botao.y)

            // Move botão para nova posição
            botao.x = randomX.toFloat()
            botao.y = randomY.toFloat()
        }
    }


    private fun atualizarFrases(tentativas: Int) {
        when (tentativas) {
            3 -> txtMensagem.text = "Haha! Tá começando a ficar difícil, né?"
            5 -> txtMensagem.text = "Nossa, você não desiste mesmo! 😂"
            8 -> txtMensagem.text = "Ok, você venceu (ou quase...)!"
            11 -> txtMensagem.text = "Você CONSEGUE!"
        }
    }


    private fun efeitoClique(botao: Button) {
        botao.animate()
            .scaleX(0.85f)
            .scaleY(0.85f)
            .setDuration(100)
            .withEndAction {
                botao.animate()
                    .scaleX(1f)
                    .scaleY(1f)
                    .setDuration(100)
                    .start()
            }
            .start()
    }

    private fun criarRastro(origemX: Float, origemY: Float) {
        val rastro = View(this).apply {
            layoutParams = ConstraintLayout.LayoutParams(30, 30) // círculo pequeno
            setBackgroundResource(android.R.drawable.presence_online) // bolinha verde padrão (pode mudar)
            alpha = 0.6f
            this.x = origemX
            this.y = origemY
        }

        layout.addView(rastro)

        // Anima o rastro sumindo
        rastro.animate()
            .alpha(0f)
            .setDuration(300)
            .withEndAction {
                layout.removeView(rastro)
            }
            .start()
    }

    private fun vibrar() {
        val vibrator = getSystemService(VIBRATOR_SERVICE) as Vibrator
        if (vibrator.hasVibrator()) {
            vibrator.vibrate(VibrationEffect.createOneShot(80, VibrationEffect.DEFAULT_AMPLITUDE))
        }
    }


}






