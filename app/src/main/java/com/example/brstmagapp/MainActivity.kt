package com.example.brstmagapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var db: DatabaseHelper
    private lateinit var editTextName: EditText
    private lateinit var editTextEmail: EditText
    private lateinit var editTextPhone: EditText
    private lateinit var buttonAdd: Button
    private lateinit var buttonView: Button
    private lateinit var buttonUpdate: Button
    private lateinit var buttonDelete: Button
    private lateinit var recyclerView: RecyclerView
    private var adapter: StudentAdapter? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        db = DatabaseHelper(this)
        editTextName = findViewById(R.id.editTextName)
        editTextEmail = findViewById(R.id.editTextEmail)
        editTextPhone = findViewById(R.id.editTextPhone)
        buttonAdd = findViewById(R.id.buttonAdd)
        buttonView = findViewById(R.id.buttonView)
        buttonUpdate = findViewById(R.id.buttonUpdate)
        buttonDelete = findViewById(R.id.buttonDelete)
        recyclerView = findViewById(R.id.recyclerView)

        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = StudentAdapter(null)
        recyclerView.adapter = adapter

        buttonAdd.setOnClickListener { addStudent() }
        buttonView.setOnClickListener { viewStudents() }
        buttonUpdate.setOnClickListener { showUpdateDialog() }
        buttonDelete.setOnClickListener { showDeleteDialog() }

        viewStudents()
    }

    private fun addStudent() {
        val name = editTextName.text.toString()
        val email = editTextEmail.text.toString()
        val phone = editTextPhone.text.toString()
        if (name.isNotEmpty() && email.isNotEmpty() && phone.isNotEmpty()) {
            val id = db.addStudent(name, email, phone)
            if (id > -1) {
                Toast.makeText(this, "Student Added", Toast.LENGTH_SHORT).show()
                editTextName.text.clear()
                editTextEmail.text.clear()
                editTextPhone.text.clear()
                viewStudents()
            } else {
                Toast.makeText(this, "Error Adding Student", Toast.LENGTH_SHORT).show()
            }
        } else {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
        }
    }

    private fun viewStudents() {
        val cursor = db.viewStudents()
        adapter?.swapCursor(cursor)
    }


    private fun showUpdateDialog() {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Update Student")

        val view = layoutInflater.inflate(R.layout.dialog_update, null)
        builder.setView(view)

        val editTextId = view.findViewById<EditText>(R.id.editTextId)
        val editTextName = view.findViewById<EditText>(R.id.editTextName)
        val editTextEmail = view.findViewById<EditText>(R.id.editTextEmail)
        val editTextPhone = view.findViewById<EditText>(R.id.editTextPhone)

        builder.setPositiveButton("Update") { _, _ ->
            val id = editTextId.text.toString()
            val name = editTextName.text.toString()
            val email = editTextEmail.text.toString()
            val phone = editTextPhone.text.toString()

            if (id.isNotEmpty() && name.isNotEmpty() && email.isNotEmpty() && phone.isNotEmpty()) {
                val result = db.updateStudent(id, name, email, phone)
                if (result > 0) {
                    Toast.makeText(this, "Student Updated", Toast.LENGTH_SHORT).show()
                    viewStudents()
                } else {
                    Toast.makeText(this, "Error Updating Student", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            }
        }
        builder.setNegativeButton("Cancel") { dialog, _ -> dialog.cancel() }

        val dialog = builder.create()
        dialog.show()
    }

    private fun showDeleteDialog() {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Delete Student")

        val view = layoutInflater.inflate(R.layout.dialog_delete, null)
        builder.setView(view)

        val editTextId = view.findViewById<EditText>(R.id.editTextId)

        builder.setPositiveButton("Delete") { _, _ ->
            val id = editTextId.text.toString()

            if (id.isNotEmpty()) {
                val result = db.deleteStudent(id)
                if (result > 0) {
                    Toast.makeText(this, "Student Deleted", Toast.LENGTH_SHORT).show()
                    viewStudents()
                } else {
                    Toast.makeText(this, "Error Deleting Student", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Please enter an ID", Toast.LENGTH_SHORT).show()
            }
        }
        builder.setNegativeButton("Cancel") { dialog, _ -> dialog.cancel() }

        val dialog = builder.create()
        dialog.show()
    }
}
