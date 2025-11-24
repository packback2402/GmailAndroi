package com.example.gmailui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView

class EmailAdapter(
    private val emails: List<Email>
) : RecyclerView.Adapter<EmailAdapter.EmailViewHolder>() {

    inner class EmailViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvCircle: TextView = itemView.findViewById(R.id.tvCircle)
        val tvSender: TextView = itemView.findViewById(R.id.tvSender)
        val tvSubject: TextView = itemView.findViewById(R.id.tvSubject)
        val tvPreview: TextView = itemView.findViewById(R.id.tvPreview)
        val tvTime: TextView = itemView.findViewById(R.id.tvTime)
        val imgStar: ImageView = itemView.findViewById(R.id.imgStar)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EmailViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_email, parent, false)
        return EmailViewHolder(view)
    }

    override fun onBindViewHolder(holder: EmailViewHolder, position: Int) {
        val email = emails[position]

        holder.tvCircle.text = email.firstLetter
        holder.tvCircle.background.setTint(email.circleColor)

        holder.tvSender.text = email.senderName
        holder.tvSubject.text = email.subject
        holder.tvPreview.text = email.preview
        holder.tvTime.text = email.time

        holder.imgStar.setImageResource(
            if (email.starred) android.R.drawable.btn_star_big_on
            else android.R.drawable.btn_star_big_off
        )
        holder.imgStar.setColorFilter(
            ContextCompat.getColor(
                holder.itemView.context,
                if (email.starred) android.R.color.holo_orange_light
                else android.R.color.darker_gray
            )
        )
    }

    override fun getItemCount(): Int = emails.size
}