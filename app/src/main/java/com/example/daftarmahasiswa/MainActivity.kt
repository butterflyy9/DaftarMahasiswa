package com.example.daftarmahasiswa

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.daftarmahasiswa.model.AppDatabase
import com.example.daftarmahasiswa.model.Student
import com.example.daftarmahasiswa.model.StudentAdapter
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var db: AppDatabase
    private lateinit var studentAdapter: StudentAdapter

    private lateinit var etNama: EditText
    private lateinit var etNim: EditText
    private lateinit var btnSave: Button
    private lateinit var rvStudent: RecyclerView

    private var isEdit = false
    private var selectedStudent: Student? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inisialisasi View
        etNama = findViewById(R.id.etNama)
        etNim = findViewById(R.id.etNim)
        btnSave = findViewById(R.id.btnSave)
        rvStudent = findViewById(R.id.rvStudent)

        // Inisialisasi Database
        db = AppDatabase.getDatabase(this)

        // Setup RecyclerView & Adapter
        studentAdapter = StudentAdapter(
            arrayListOf(),
            onDeleteClick = { student ->
                lifecycleScope.launch {
                    db.studentDao().deleteStudent(student)
                    loadData()
                }
            },
            onItemClick = { student ->
                setDataToForm(student)
            }
        )

        rvStudent.layoutManager = LinearLayoutManager(this)
        rvStudent.adapter = studentAdapter

        // Load data awal
        loadData()

        // Aksi tombol Simpan / Update
        btnSave.setOnClickListener {
            val nama = etNama.text.toString()
            val nim = etNim.text.toString()

            if (nama.isEmpty() || nim.isEmpty()) {
                return@setOnClickListener
            }

            lifecycleScope.launch {
                if (isEdit) {
                    // UPDATE
                    selectedStudent?.let {
                        val updatedStudent = it.copy(nama = nama, nim = nim)
                        db.studentDao().updateStudent(updatedStudent)
                    }
                    isEdit = false
                    selectedStudent = null
                    btnSave.text = "Simpan"
                } else {
                    // INSERT
                    val newStudent = Student(nama = nama, nim = nim)
                    db.studentDao().insertStudent(newStudent)
                }

                etNama.text.clear()
                etNim.text.clear()
                loadData()
            }
        }
    }

    private fun loadData() {
        lifecycleScope.launch {
            val students = db.studentDao().getAllStudents()
            studentAdapter.setData(students)
        }
    }

    private fun setDataToForm(student: Student) {
        etNama.setText(student.nama)
        etNim.setText(student.nim)
        isEdit = true
        selectedStudent = student
        btnSave.text = "Update"
    }
}
