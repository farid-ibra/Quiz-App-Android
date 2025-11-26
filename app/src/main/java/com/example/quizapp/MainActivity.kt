package com.example.quizapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.quizapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    private val questions = arrayOf("Capital of France",
                                    "Largest country in the world",
                                    "Longest river in the world")

    private val options = arrayOf(arrayOf("Paris", "London", "Berlin"),
                        arrayOf("Mexico", "Canada", "Russia"),
                        arrayOf("Amazon", "Nile", "Yangtze"))

    private val correctAnswers = arrayOf(0, 2, 1)
    private var currentQuestionIndex = 0
    private var score = 0


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }

    private fun correctAnswerColor(buttonIndex: Int) {
        when (buttonIndex) {
            0 -> binding.option1Button.setBackgroundColor(getColor(R.color.lime))
            1 -> binding.option2Button.setBackgroundColor(getColor(R.color.lime))
            2 -> binding.option3Button.setBackgroundColor(getColor(R.color.lime))
        }
    }
}