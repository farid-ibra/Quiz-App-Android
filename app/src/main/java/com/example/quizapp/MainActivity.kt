package com.example.quizapp

import android.graphics.Color
import android.os.Bundle
import android.widget.Toast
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

        displayQuestion()
        binding.option1Button.setOnClickListener {
            checkAnswer( 0)
        }
        binding.option2Button.setOnClickListener {
            checkAnswer ( 1)
        }
        binding.option3Button.setOnClickListener {
            checkAnswer( 2)
        }
        binding.restartButton.setOnClickListener {
            restartQuiz()
        }
    }

    private fun correctButtonColors(buttonIndex: Int) {
        when (buttonIndex) {
            0 -> binding.option1Button.setBackgroundColor(getColor(R.color.lime))
            1 -> binding.option2Button.setBackgroundColor(getColor(R.color.lime))
            2 -> binding.option3Button.setBackgroundColor(getColor(R.color.lime))
        }
    }

    private fun wrongButtonColors(buttonIndex: Int) {
        when (buttonIndex) {
            0 -> binding.option1Button.setBackgroundColor(getColor(R.color.red))
            1 -> binding.option2Button.setBackgroundColor(getColor(R.color.red))
            2 -> binding.option3Button.setBackgroundColor(getColor(R.color.red))
        }
    }


    private fun resetButtonColors () {
        binding.option1Button.setBackgroundColor(Color.rgb(50, 59, 96))
        binding.option2Button.setBackgroundColor(Color.rgb(50, 59, 96))
        binding.option3Button.setBackgroundColor(Color.rgb(50, 59, 96))
    }


    private fun showResults() {
        Toast.makeText(this, "Your score: $score out of ${questions.size}", Toast.LENGTH_LONG).show()
        binding.restartButton.isEnabled = true
    }


    private fun displayQuestion () {
        binding.questionText.text = questions [currentQuestionIndex]
        binding.option1Button.text = options[currentQuestionIndex] [0]
        binding.option2Button.text = options[currentQuestionIndex] [1]
        binding.option3Button.text = options[currentQuestionIndex] [2]
        resetButtonColors ()
    }


    private fun checkAnswer (selectedAnswerIndex: Int) {
        val correctAnswerIndex = correctAnswers[currentQuestionIndex]
        if (selectedAnswerIndex == correctAnswerIndex) {
            score++
            correctButtonColors(selectedAnswerIndex)
        } else {
            wrongButtonColors(selectedAnswerIndex)
            correctButtonColors(correctAnswerIndex)
        }
        if (currentQuestionIndex < questions.size - 1) {
            currentQuestionIndex++
            binding.questionText.postDelayed({ displayQuestion() }, 1000)
        } else {
            showResults()
        }
    }

    private fun restartQuiz() {
        currentQuestionIndex = 0
        score = 0
        displayQuestion()
        binding.restartButton.isEnabled = false
    }
}