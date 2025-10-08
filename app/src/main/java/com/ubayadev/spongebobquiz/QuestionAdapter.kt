package com.ubayadev.spongebobquiz

import android.content.Intent
import android.graphics.ColorMatrix
import android.graphics.ColorMatrixColorFilter
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.recyclerview.widget.RecyclerView
import com.squareup.picasso.Picasso
import com.ubayadev.spongebobquiz.databinding.QuestionCardBinding

class QuestionAdapter(): RecyclerView.Adapter
                         <QuestionAdapter.QuestionViewHolder>() {
    class QuestionViewHolder(val binding: QuestionCardBinding)
        : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): QuestionViewHolder {
        // load custom layout
        val binding = QuestionCardBinding.inflate(
                        LayoutInflater.from(parent.context), parent, false)
        return QuestionViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: QuestionViewHolder,
        position: Int
    ) {
        holder.binding.txtQuestion.text = QuestionData.questions[position].question
        if(QuestionData.questions[position].url.isNotEmpty()) {
            //load picasso
            val url = QuestionData.questions[position].url
            val builder = Picasso.Builder(holder.itemView.context)
            builder.listener { picasso, uri, exception ->
                exception.printStackTrace()
                Toast.makeText(holder.itemView.context, "Invalid URL",
                    Toast.LENGTH_SHORT).show()
            }
            builder.build().load(url).into(holder.binding.imgQuestion)
        } else {
            // load dari drawable
            holder.binding.imgQuestion.setImageResource(QuestionData.questions[position].imageId)
        }

        // handle grayscale not available question
        if(!QuestionData.questions[position].isAvailable) {
            val colorMatrix = ColorMatrix().apply { setSaturation(0f) }
            val colorFilter = ColorMatrixColorFilter(colorMatrix)
            holder.binding.imgQuestion.colorFilter = colorFilter
        }

        // handle button edit
        holder.binding.btnDetail.setOnClickListener {
            val intent = Intent(holder.itemView.context, EditQuestionActivity::class.java)
            intent.putExtra("question_index", position)
            holder.itemView.context.startActivity(intent)
        }

        // handle button delete
        holder.binding.btnDelete.setOnClickListener {
            val builder = AlertDialog.Builder(holder.itemView.context)
            builder.setTitle("Alert")
            builder.setMessage("Are you sure you want to delete this item?")
            builder.setPositiveButton("Yes") { dialog, _ ->
                val list = QuestionData.questions.toMutableList()
                list.removeAt(position)
                QuestionData.questions = list.toTypedArray()
                notifyDataSetChanged()
                dialog.dismiss()
            }

            builder.setNegativeButton("No") { dialog, _ ->
                dialog.dismiss()
            }

            builder.create().show()
        }
    }

    override fun getItemCount() = QuestionData.questions.size
}