package com.example.omlet

import kotlin.random.Random

class GameLogic(private val screenWidth: Int, private val screenHeight: Int) {
    private val basketWidth = 200
    private val basketHeight = 200
    private val eggWidth = 100
    private val eggHeight = 100

    private var basketX = (screenWidth - basketWidth) / 2
    private var eggX = 0
    private var eggY = -100
    private var eggSpeed = 10

    private var score = 0
    private var gameOver = false

    fun moveBasket(direction: Direction) {
        val moveAmount = 20
        when (direction) {
            Direction.LEFT -> basketX -= moveAmount
            Direction.RIGHT -> basketX += moveAmount
        }
        // Make sure basket stays within screen bounds
        if (basketX < 0) basketX = 0
        if (basketX + basketWidth > screenWidth) basketX = screenWidth - basketWidth
    }

    fun update() {
        if (!gameOver) {
            eggY += eggSpeed
            if (eggY > screenHeight) {
                resetEgg()
                gameOver = true
            }
        }
    }

    fun resetEgg() {
        eggX = Random.nextInt(screenWidth - eggWidth)
        eggY = -eggHeight
        if (!gameOver) {
            score++
            if (score % 10 == 0) {
                eggSpeed += 5
            }
        }
    }

    fun isEggCaught(): Boolean {
        val eggCaught = eggY + eggHeight >= screenHeight - basketHeight &&
                eggX + eggWidth >= basketX && eggX <= basketX + basketWidth
        if (eggCaught && !gameOver) {
            score++
            resetEgg()
        }
        return eggCaught
    }

    fun getScore(): Int {
        return score
    }

    fun isGameOver(): Boolean {
        return gameOver
    }

    fun getBasketX(): Int {
        return basketX
    }

    fun getBasketWidth(): Int {
        return basketWidth
    }

    fun getBasketHeight(): Int {
        return basketHeight
    }

    fun getEggX(): Int {
        return eggX
    }

    fun getEggY(): Int {
        return eggY
    }

    fun getEggWidth(): Int {
        return eggWidth
    }

    fun getEggHeight(): Int {
        return eggHeight
    }
}



enum class Direction {
    LEFT, RIGHT
}
