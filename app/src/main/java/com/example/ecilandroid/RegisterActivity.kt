package com.example.ecilandroid

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {

    private lateinit var etNamaRegister: EditText
    private lateinit var etEmailRegister: EditText
    private lateinit var etPasswordRegister: EditText
    private lateinit var btnRegister: Button
    private lateinit var btnKembaliLogin: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        etNamaRegister = findViewById(R.id.etNamaRegister)
        etEmailRegister = findViewById(R.id.etEmailRegister)
        etPasswordRegister = findViewById(R.id.etPasswordRegister)
        btnRegister = findViewById(R.id.btnRegister)
        btnKembaliLogin = findViewById(R.id.btnKembaliLogin)

        btnRegister.setOnClickListener {
            val nama = etNamaRegister.text.toString().trim()
            val email = etEmailRegister.text.toString().trim()
            val password = etPasswordRegister.text.toString().trim()

            if (nama.isEmpty()) {
                etNamaRegister.error = "Nama harus diisi"
                etNamaRegister.requestFocus()
                return@setOnClickListener
            }

            if (email.isEmpty()) {
                etEmailRegister.error = "Email harus diisi"
                etEmailRegister.requestFocus()
                return@setOnClickListener
            }

            if (password.isEmpty()) {
                etPasswordRegister.error = "Password harus diisi"
                etPasswordRegister.requestFocus()
                return@setOnClickListener
            }

            Toast.makeText(this, "Registrasi berhasil", Toast.LENGTH_SHORT).show()

            val intent = Intent(this, LoginActivity::class.java)
            intent.putExtra("EMAIL_DAFTAR", email)
            startActivity(intent)
            finish()
        }

        btnKembaliLogin.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}