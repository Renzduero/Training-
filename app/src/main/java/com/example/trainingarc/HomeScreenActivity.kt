package com.example.trainingarc

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.EditText
import android.widget.LinearLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


class HomeScreenActivity : AppCompatActivity() {

    private lateinit var enterName: EditText
    private lateinit var enterButton: LinearLayout
    private lateinit var backButton: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home_screen)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        enterName = findViewById(R.id.enterName)
        enterButton = findViewById(R.id.enterButton)
        backButton = findViewById(R.id.backButton)

        backButton.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
        enterButton.setOnClickListener {
            val name = enterName.text.toString()
            if (name == "renz") {
                val intent = Intent(this, InformationActivity::class.java)
                startActivity(intent)
            } else {
                enterName.error = "Invalid Name"
            }
            enterName.text.toString()
            if (name == "discaya") {
                val intent = Intent(this, InformationActivity2::class.java)
                startActivity(intent)
            } else {
                enterName.error = "Invalid Name"
            }
            enterName.text.toString()
            if (name == "luffy") {
                val intent = Intent(this, InformationActivity3::class.java)
                startActivity(intent)
            } else {
                enterName.error = "Invalid Name"
            }
            enterName.text.toString()
            if (name == "message") {
                val intent = Intent(this, InformationActivity4::class.java)
                startActivity(intent)
            }
        }
    }
}

