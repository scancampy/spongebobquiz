package com.ubayadev.spongebobquiz

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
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
        holder.binding.imgQuestion.setImageResource(QuestionData.questions[position].imageId)
    }

    override fun getItemCount() = QuestionData.questions.size
}