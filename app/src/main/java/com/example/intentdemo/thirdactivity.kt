package com.example.intentdemo

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.ContactsContract
import android.provider.MediaStore
import android.widget.Button
import android.view.View
import androidx.appcompat.app.AppCompatActivity

class thirdactivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Set layout from activity_thirdactivity.xml
        setContentView(R.layout.activity_thirdactivity)

        // 1. Open Contacts Button
        val btnContacts = findViewById<View>(R.id.layout_phone_book)
        btnContacts.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, ContactsContract.Contacts.CONTENT_URI)
            startActivity(intent)
        }

        // 2. Call Number Button
        val btnDial = findViewById<View>(R.id.layout_dial_pad)
        btnDial.setOnClickListener {
            // ACTION_DIAL opens the dialer with the number without requiring permission
            val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:9876543210"))
            startActivity(intent)
        }

        // 3. Open Camera Button
        val btnCamera = findViewById<View>(R.id.layout_camera)
        btnCamera.setOnClickListener {
            // Opens the device camera app
            val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
            startActivity(intent)
        }

        // 4. Logout Button
        val btnLogout = findViewById<Button>(R.id.btn_logout)
        btnLogout.setOnClickListener {
            // Return to MainActivity and clear the activity stack
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }
    }
}