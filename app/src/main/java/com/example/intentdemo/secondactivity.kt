package com.example.intentdemo

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class secondactivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_secondactivity)

        val tvStatus = findViewById<TextView>(R.id.tv_status)
        val btnOk = findViewById<Button>(R.id.btn_ok)

        val uname = intent.getStringExtra("uname")
        val pwd = intent.getStringExtra("pwd")

        val regUsrId = "admin"
        val regPwd = "1234"

        if ((uname == "admin" && pwd == "1234") ||
            (uname == "rk" && pwd == "rk123")) {

            tvStatus.text = "Login Successful"

        } else {

            tvStatus.text = "Login Failed"

        }

        btnOk.setOnClickListener {

            if ((uname == "admin" && pwd == "1234") ||
                (uname == "rk" && pwd == "rk123")) {

                val intent = Intent(this, thirdactivity::class.java)
                startActivity(intent)
                finish()

            } else {

                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)
                finish()

            }

        }

    }
}