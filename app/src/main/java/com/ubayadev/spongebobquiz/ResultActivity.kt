package com.ubayadev.spongebobquiz

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.ubayadev.spongebobquiz.databinding.ActivityResultBinding

class ResultActivity : AppCompatActivity() {
    private lateinit var binding: ActivityResultBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root) // remember this

        val score = intent.getIntExtra(MainActivity.SCORE, 0)
        binding.txtScore.text = score.toString()

        // get saved highscore
        var sharedFile = packageName
        var shared = getSharedPreferences(sharedFile, Context.MODE_PRIVATE)
        val highscore = shared.getInt("highscore", 0)

        if(score > highscore) {
            // update the highscore
            val editor = shared.edit()
            editor.putInt("highscore", score)
            editor.apply()
            binding.txtHighScore.text = score.toString()
        } else {
            binding.txtHighScore.text = highscore.toString()
        }

        binding.btnPlayAgain.setOnClickListener {
            startActivity(Intent(this, IntroActivity::class.java))
            finish()
        }
    }
}