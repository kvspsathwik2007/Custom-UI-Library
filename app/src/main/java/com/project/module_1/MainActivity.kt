package com.project.module_1

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Initialize buttons and set click listeners
        findViewById<AppCompatButton>(R.id.btnPrimary).setOnClickListener {
            Toast.makeText(this, "Primary Button Clicked", Toast.LENGTH_SHORT).show()
        }

        findViewById<AppCompatButton>(R.id.btnSecondary).setOnClickListener {
            Toast.makeText(this, "Secondary Button Clicked", Toast.LENGTH_SHORT).show()
        }

        findViewById<AppCompatButton>(R.id.btnDanger).setOnClickListener {
            Toast.makeText(this, "Danger Button Clicked", Toast.LENGTH_SHORT).show()
        }

        findViewById<AppCompatButton>(R.id.btnSuccess).setOnClickListener {
            Toast.makeText(this, "Success Button Clicked", Toast.LENGTH_SHORT).show()
        }

        findViewById<AppCompatButton>(R.id.btnWarning).setOnClickListener {
            Toast.makeText(this, "Warning Button Clicked", Toast.LENGTH_SHORT).show()
        }
        
        findViewById<AppCompatButton>(R.id.btnToggleLoading).setOnClickListener {
            Toast.makeText(this, "Toggle Loading Clicked", Toast.LENGTH_SHORT).show()
        }
    }
}