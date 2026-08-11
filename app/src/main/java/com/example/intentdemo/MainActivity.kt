package com.example.intentdemo

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Find views
        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val btnClear = findViewById<Button>(R.id.btnClear)

        btnLogin.setOnClickListener {

            val uname = etUsername.text.toString().trim()
            val pwd = etPassword.text.toString().trim()

            if (uname == "" && pwd == "") {

                etUsername.error = "Username is required"
                etPassword.error = "Password is required"

            }
            else if (uname == "") {

                etUsername.error = "Username is required"

            }
            else if (pwd == "") {

                etPassword.error = "Password is required"

            }
            else {

                val intent = Intent(this, secondactivity::class.java)
                intent.putExtra("uname", uname)
                intent.putExtra("pwd", pwd)
                startActivity(intent)

            }
        }

        btnClear.setOnClickListener {
            etUsername.text.clear()
            etPassword.text.clear()
            etUsername.error = null
            etPassword.error = null
        }
    }
}