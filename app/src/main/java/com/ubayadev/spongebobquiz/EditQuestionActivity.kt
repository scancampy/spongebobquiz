package com.ubayadev.spongebobquiz

import android.os.Bundle
import android.view.KeyEvent
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.squareup.picasso.Picasso
import com.ubayadev.spongebobquiz.databinding.ActivityNewQuestionBinding

class EditQuestionActivity : AppCompatActivity() {
    private lateinit var binding: ActivityNewQuestionBinding
    val items = arrayOf("karen", "mermaid", "mrkrab", "sponge", "squid")

    fun usingTemplate() {
        with(binding) {
            labelImageURL.visibility = View.GONE
            txtImageURL.visibility = View.GONE
            labelChooseImage.visibility = View.VISIBLE
            spinnerImage.visibility = View.VISIBLE
        }
    }

    fun usingExternal() {
        with(binding) {
            labelImageURL.visibility = View.VISIBLE
            txtImageURL.visibility = View.VISIBLE
            labelChooseImage.visibility = View.GONE
            spinnerImage.visibility = View.GONE
        }
    }

    fun loadQuestion() {
        val pos = intent.getIntExtra("question_index", -1)
        with(QuestionData.questions[pos]) {
            binding.txtNewQuestion.setText(question)
            binding.txtImageURL.setText(url)
            binding.checkAvailable.isChecked = isAvailable

            if(answer) {
                binding.radioTrue.isChecked = true
            }  else {
                binding.radioFalse.isChecked = true
            }

            val imageName = resources.getResourceEntryName(imageId)
            val index = items.indexOf(imageName)
            binding.spinnerImage.setSelection(index)

            if(url.isNotEmpty()) {
                binding.radioEksternal.isChecked = true
                usingExternal()
                // load picasso
                val builder = Picasso.Builder(applicationContext)
                builder.listener { picasso, uri, exception ->
                    exception.printStackTrace()
                    Toast.makeText(applicationContext, "Invalid URL",
                        Toast.LENGTH_SHORT).show()
                }
                builder.build().load(url).into(binding.imgPreview)
            } else {
                binding.radioTemplate.isChecked = true
                usingTemplate()
                binding.imgPreview.setImageResource(imageId)
            }
        }
    }

    override fun onResume() {
        super.onResume()
        loadQuestion()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityNewQuestionBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // hide the image url UI
        binding.labelImageURL.visibility = View.GONE
        binding.txtImageURL.visibility = View.GONE

        binding.radioTemplate.setOnClickListener {
            usingTemplate()
        }

        binding.radioEksternal.setOnClickListener {
            usingExternal()
        }

        // handle spinner
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item,
            items)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerImage.adapter = adapter

        val imgid = resources.getIdentifier(items[0], "drawable", packageName)
        binding.imgPreview.setImageResource(imgid)

        binding.spinnerImage.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                val imgid = resources.getIdentifier(items[position], "drawable", packageName)
                binding.imgPreview.setImageResource(imgid)
            }

            override fun onNothingSelected(p0: AdapterView<*>?) {

            }
        }

        // handle edit text url
        binding.txtImageURL.setOnKeyListener { v, keyCode, event ->
            if(keyCode == KeyEvent.KEYCODE_ENTER) {
                // load picasso
                val url = binding.txtImageURL.text.toString()
                val builder = Picasso.Builder(this)
                builder.listener { picasso, uri, exception ->
                    exception.printStackTrace()
                    Toast.makeText(this, "Invalid URL",
                        Toast.LENGTH_SHORT).show()
                }
                builder.build().load(url).into(binding.imgPreview)
                // method chaining
            }
            true
        }

        // handle btn Save
        binding.btnSave.setOnClickListener {
            val question = binding.txtNewQuestion.text.toString() // immutable
            val answer = binding.radioTrue.isChecked
            val imageName = items[binding.spinnerImage.selectedItemPosition]
            val imgid = resources.getIdentifier(imageName, "drawable", packageName)
            val url = binding.txtImageURL.text.toString()
            val available = binding.checkAvailable.isChecked

            val q = Question(question, answer, imgid, url, available)
            val pos = intent.getIntExtra("question_index", -1)

            QuestionData.questions[pos] = q

            Toast.makeText(this, "Question Saved", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}