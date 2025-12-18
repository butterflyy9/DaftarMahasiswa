package com.example.daftarmahasiswa.model

import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.daftarmahasiswa.R

class StudentAdapter(
    private val studentList: ArrayList<Student>,
    private val onDeleteClick: (Student) -> Unit,
    private val onItemClick: (Student) -> Unit
) : RecyclerView.Adapter<StudentAdapter.StudentViewHolder>() {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): StudentViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val view = inflater.inflate(R.layout.item_student, parent, false)
        return StudentViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: StudentViewHolder,
        position: Int
    ) {
        val student = studentList[position]
        holder.itemNama.text = student.nama
        holder.itemNim.text = student.nim

        // Click ikon hapus
        holder.ivDelete.setOnClickListener {
            onDeleteClick(student)
        }

        // Click item untuk edit
        holder.itemView.setOnClickListener {
            onItemClick(student)
        }
    }

    override fun getItemCount(): Int {
        Log.d("table", studentList.size.toString())
        return studentList.size
    }

    class StudentViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val itemNama: TextView = view.findViewById(R.id.itemNama)
        val itemNim: TextView = view.findViewById(R.id.itemNim)
        val ivDelete: ImageView = view.findViewById(R.id.ivDelete)
    }

    fun setData(students: List<Student>) {
        studentList.clear()
        studentList.addAll(students)
        notifyDataSetChanged()
    }
}
