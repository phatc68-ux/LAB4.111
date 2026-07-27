package com.example.free

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.Date


class AddNoteActivity : AppCompatActivity() {

    private lateinit var title: EditText
    private lateinit var content: EditText
    private lateinit var addButton: Button
    private lateinit var showNote: TextView


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContentView(R.layout.activity_add_note)


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->

            val systemBars =
                insets.getInsets(WindowInsetsCompat.Type.systemBars())

            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )

            insets
        }


        title = findViewById(R.id.editTextText2)
        content = findViewById(R.id.editTextText3)
        addButton = findViewById(R.id.button2)
        showNote = findViewById(R.id.textView5)


        addButton.setOnClickListener {

            val strTitle = title.text.toString()
            val strContent = content.text.toString()
            val strDate = Date().toString()


            val note1 = TextNote()

            note1.setTitle(strTitle)
            note1.setContent(strContent)
            note1.setCreatedDate(strDate)


            showNote.text =
                "Title : ${note1.getTitle()}\n" +
                        "Date : ${note1.getCreatedDate()}\n" +
                        "Content : ${note1.getContent()}"
        }
    }
}