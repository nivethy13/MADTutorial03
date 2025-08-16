package com.example.tutorial03andriodlayouts

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


class MainActivity : AppCompatActivity() {

    lateinit var edtusername:EditText
    lateinit var edtpassword:EditText
    lateinit var btnlogin:Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        edtusername = findViewById(R.id.edt_Username)
        edtpassword = findViewById(R.id.edt_Password)
        btnlogin = findViewById(R.id.btn_Login)

        btnlogin.setOnClickListener(){
            LoginSucess()
        }
    }

    private fun LoginSucess(){
        Toast.makeText(this, ", ${edtusername.text.toString()} , Login Successfully ",Toast.LENGTH_LONG).show()

        val intent = Intent( this, LoginSucessActivity::class.java)


    }


}