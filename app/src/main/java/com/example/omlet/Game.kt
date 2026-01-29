package com.example.omlet


import android.content.Intent
import android.os.Bundle
import android.view.MotionEvent
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.Timer
import java.util.TimerTask


class Game : AppCompatActivity() {

    private lateinit var gameLogic: GameLogic
    private lateinit var basketImageView: ImageView
    private lateinit var eggImageView: ImageView
    private lateinit var scoreTextView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_game)

        basketImageView = findViewById(R.id.imageViewBox)
        eggImageView = findViewById(R.id.imageViewEgg)
        scoreTextView = findViewById(R.id.textViewScore)

        gameLogic = GameLogic(resources.displayMetrics.widthPixels, resources.displayMetrics.heightPixels)
        resetGame()

        val timer = Timer()
        timer.scheduleAtFixedRate(object : TimerTask() {
            override fun run() {
                runOnUiThread {
                    updateGame()
                }
            }
        }, 0, 16)

        basketImageView.setOnTouchListener { _, event ->
            when (event.action) {
                MotionEvent.ACTION_MOVE -> {
                    val x = event.rawX.toInt()
                    val basketCenterX = basketImageView.x + basketImageView.width / 2
                    val direction = if (x < basketCenterX) Direction.LEFT else Direction.RIGHT
                    gameLogic.moveBasket(direction)
                    basketImageView.x = gameLogic.getBasketX().toFloat()
                }
            }
            true
        }
    }

    private fun resetGame() {
        gameLogic.resetEgg()
        basketImageView.x = (gameLogic.getBasketX()).toFloat()
    }

    private fun updateGame() {
        gameLogic.update()
        eggImageView.x = (gameLogic.getEggX()).toFloat()
        eggImageView.y = (gameLogic.getEggY()).toFloat()

        if (gameLogic.isEggCaught()) {
            resetGame()
            updateScore()
        }

        if (gameLogic.isGameOver()) {
            scoreTextView.text = "         Final Score: ${gameLogic.getScore()}"
            navigateToGameOver()
        }
    }

    private fun updateScore() {
        scoreTextView.text = "Score: ${gameLogic.getScore()}"


    }
    private fun navigateToGameOver() {
        val intent = Intent(this, GameOver::class.java)
        startActivity(intent)
        finish() // Optionally, you can finish the Game activity to prevent returning to it with the back button
    }
}
