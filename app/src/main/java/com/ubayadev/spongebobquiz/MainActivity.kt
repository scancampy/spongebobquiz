package com.ubayadev.spongebobquiz

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.ubayadev.spongebobquiz.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    // setup view binding
    private lateinit var binding: ActivityMainBinding
    var score = 0

    companion object {
        val SCORE = "score_key"
    }

    // bank soal
    var currentQuestion = 0


    fun displayQuestion() {
        binding.txtQuestion.text = QuestionData.questions[currentQuestion].question
        binding.txtScore.text = "Score: $score"
    }

    // function yang dijalankan pertama kali dan cuman dijalankan sekali saja
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // baca intent
        val name = intent.getStringExtra(IntroActivity.PLAYER_NAME)
        binding.txtWelcome.text = "Welcome, $name"

        displayQuestion()

        // handle button
        binding.btnTrue.setOnClickListener {
            if(QuestionData.questions[currentQuestion].answer) {
                Toast.makeText(this, "Correct", Toast.LENGTH_SHORT).show()
                score = score + 5
            } else {
                Toast.makeText(this, "Incorrect", Toast.LENGTH_SHORT).show()
                score = score - 3
            }
            nextQuestion()
        }
        binding.btnFalse.setOnClickListener {
            if(!QuestionData.questions[currentQuestion].answer) {
                Toast.makeText(this, "Correct", Toast.LENGTH_SHORT).show()
                score = score + 5
            } else {
                Toast.makeText(this, "Incorrect", Toast.LENGTH_SHORT).show()
                score = score - 3
            }
            nextQuestion()
        }


    }

    fun nextQuestion() {
        currentQuestion++
        if(currentQuestion >= QuestionData.questions.size ) {
            // tendang user ke halaman result
            val intent = Intent(this, ResultActivity::class.java)
            intent.putExtra(SCORE, score) // key-value pair
            startActivity(intent)
            finish()

            // currentQuestion = 0
            binding.txtQuestion.text = "Congratulations, you have answered all questions"
            binding.btnTrue.isEnabled = false
            binding.btnFalse.isEnabled = false
            // binding.btnTrue.visibility = View.INVISIBLE
            return
        }
        displayQuestion()
    }
}