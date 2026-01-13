package com.example.brstmagapp

import android.database.Cursor
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class StudentAdapter(private var cursor: Cursor?) :
    RecyclerView.Adapter<StudentAdapter.StudentViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StudentViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.list_item_student, parent, false)
        return StudentViewHolder(view)
    }

    override fun onBindViewHolder(holder: StudentViewHolder, position: Int) {
        if (cursor?.moveToPosition(position) == true) {
            val name = cursor?.getString(cursor!!.getColumnIndexOrThrow("name"))
            val email = cursor?.getString(cursor!!.getColumnIndexOrThrow("email"))
            val phone = cursor?.getString(cursor!!.getColumnIndexOrThrow("phone"))

            holder.textViewName.text = name
            holder.textViewEmail.text = email
            holder.textViewPhone.text = phone
        }
    }

    override fun getItemCount(): Int {
        return cursor?.count ?: 0
    }

    fun swapCursor(newCursor: Cursor?) {
        if (cursor != null) {
            cursor?.close()
        }
        cursor = newCursor
        if (newCursor != null) {
            notifyDataSetChanged()
        }
    }

    inner class StudentViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val textViewName: TextView = itemView.findViewById(R.id.textViewName)
        val textViewEmail: TextView = itemView.findViewById(R.id.textViewEmail)
        val textViewPhone: TextView = itemView.findViewById(R.id.textViewPhone)
    }
}