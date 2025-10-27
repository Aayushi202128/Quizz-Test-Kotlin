package com.example.quizztest

import android.graphics.Color
import android.os.Bundle
import android.os.Handler
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.quizztest.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

            private lateinit var binding: ActivityMainBinding

            private val questions = arrayOf(
                "Which database is used in Android?",
                "What does API stand for?",
                "In which year was Kotlin officially supported?"
            )

            private val options = arrayOf(
                arrayOf("MySQL", "SQLite", "Firebase"),
                arrayOf("Application Programming Interface", "Applied Programming Interface", "Applied Program Interface"),
                arrayOf("2015", "2017", "2008")
            )

            private val correctAnswers = arrayOf(1, 0, 2)

            private var currentQuestionIndex = 0
            private var score = 0

            override fun onCreate(savedInstanceState: Bundle?) {
                super.onCreate(savedInstanceState)
                binding = ActivityMainBinding.inflate(layoutInflater)
                setContentView(binding.root)

                displayQuestion()

                binding.optionOneButton.setOnClickListener {
                    checkAnswer(0)
                }
                binding.optionTwoButton.setOnClickListener {
                    checkAnswer(1)
                }
                binding.optionThreeButton.setOnClickListener {
                    checkAnswer(2)
                }
                binding.restartButton.setOnClickListener {
                    restartQuiz()
                }
            }

            private fun displayQuestion() {
                binding.questionText.text = questions[currentQuestionIndex]
                binding.optionOneButton.text = options[currentQuestionIndex][0]
                binding.optionTwoButton.text = options[currentQuestionIndex][1]
                binding.optionThreeButton.text = options[currentQuestionIndex][2]
                resetButtonColors()
                binding.restartButton.isEnabled = false
            }

            private fun checkAnswer(selectedIndex: Int) {
                val correctIndex = correctAnswers[currentQuestionIndex]

                if (selectedIndex == correctIndex) {
                    score++
                    setButtonColor(selectedIndex, true)
                } else {
                    setButtonColor(selectedIndex, false)
                    setButtonColor(correctIndex, true)
                }

                // Move to next question with delay
                if (currentQuestionIndex < questions.size - 1) {
                    Handler().postDelayed({
                        currentQuestionIndex++
                        displayQuestion()
                    }, 1000)
                } else {
                    showResult()
                }
            }

            private fun setButtonColor(index: Int, isCorrect: Boolean) {
                val color = if (isCorrect) Color.GREEN else Color.RED
                when (index) {
                    0 -> binding.optionOneButton.setBackgroundColor(color)
                    1 -> binding.optionTwoButton.setBackgroundColor(color)
                    2 -> binding.optionThreeButton.setBackgroundColor(color)
                }
            }

            private fun resetButtonColors() {
                val defaultColor = resources.getColor(R.color.pink)
                binding.optionOneButton.setBackgroundColor(defaultColor)
                binding.optionTwoButton.setBackgroundColor(defaultColor)
                binding.optionThreeButton.setBackgroundColor(defaultColor)
            }

            private fun showResult() {
                Toast.makeText(this, "Your score: $score out of ${questions.size}", Toast.LENGTH_LONG).show()
                binding.restartButton.isEnabled = true
            }

            private fun restartQuiz() {
                score = 0
                currentQuestionIndex = 0
                displayQuestion()
            }
        }



