package com.example.tembosokogarden

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView
import org.w3c.dom.Text

class MainActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val signinbutton=findViewById<Button>(R.id.Signin)
        val signupbutton=findViewById<Button>(R.id.Signup)


        val prefs = getSharedPreferences("auth", MODE_PRIVATE)
        val isLoggedIn = prefs.getBoolean("isLoggedIn", false)

        if (isLoggedIn) {
            signinbutton.visibility = View.GONE
            signupbutton.visibility = View.GONE
        }


        signupbutton.setOnClickListener {
            val intent= Intent(this, Signup::class.java)
            startActivity(intent)
        }
        signinbutton.setOnClickListener {
            val intent= Intent(this, Signin::class.java)
            startActivity(intent)
        }

        val  recyclerView=findViewById<RecyclerView>(R.id.recycleview)
        val progressbar=findViewById<ProgressBar>(R.id.progressbar)

        val api="https://bivony.alwaysdata.net/api/get_product"

        val helper= ApiHelper(applicationContext)

        helper.loadProducts(api,recyclerView,progressbar)

    }

}