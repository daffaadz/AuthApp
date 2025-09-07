package com.example.authapp2

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.authapp2.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Function to check if all required fields are filled
        fun checkFormValidity() {
            val isFormValid = binding.edtUsername.text.toString().trim().isNotEmpty() &&
                    binding.edtPassword.text.toString().trim().isNotEmpty()

            binding.btnLogin.isEnabled = isFormValid
            binding.btnLogin.alpha = if (isFormValid) 1.0f else 0.5f
        }

        // TextWatcher untuk memantau perubahan text
        val textWatcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                checkFormValidity()
            }
        }

        with(binding) {
            // Add TextWatcher to EditText fields
            edtUsername.addTextChangedListener(textWatcher)
            edtPassword.addTextChangedListener(textWatcher)

            // Initial form validation check
            checkFormValidity()

            // Login button click listener
            btnLogin.setOnClickListener {
                val intentToHome = Intent(this@LoginActivity, HomeActivity::class.java)
                intentToHome.putExtra(MainActivity.EXTRA_USERNAME, edtUsername.text.toString())
                // Untuk login, kita gunakan data dummy untuk email dan phone
                intentToHome.putExtra(MainActivity.EXTRA_EMAIL, "${edtUsername.text}@gmail.com")
                intentToHome.putExtra(MainActivity.EXTRA_PHONE, "08000000000")
                startActivity(intentToHome)
            }

            // Register text click listener
            txtRegister.setOnClickListener {
                val intentToRegister = Intent(this@LoginActivity, MainActivity::class.java)
                startActivity(intentToRegister)
            }
        }
    }
}