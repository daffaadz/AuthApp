package com.example.authapp2

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.authapp2.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    companion object {
        const val EXTRA_USERNAME = "extra_username"
        const val EXTRA_EMAIL = "extra_email"
        const val EXTRA_PHONE = "extra_phone"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Function to check if all fields are filled and checkbox is checked
        fun checkFormValidity() {
            val isFormValid = binding.edtUsername.text.toString().trim().isNotEmpty() &&
                    binding.edtEmail.text.toString().trim().isNotEmpty() &&
                    binding.edtPhone.text.toString().trim().isNotEmpty() &&
                    binding.edtPassword.text.toString().trim().isNotEmpty() &&
                    binding.cbTerms.isChecked

            binding.btnRegister.isEnabled = isFormValid
            binding.btnRegister.alpha = if (isFormValid) 1.0f else 0.5f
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
            // Add TextWatcher to all EditText fields
            edtUsername.addTextChangedListener(textWatcher)
            edtEmail.addTextChangedListener(textWatcher)
            edtPhone.addTextChangedListener(textWatcher)
            edtPassword.addTextChangedListener(textWatcher)

            // Add CheckBox listener
            cbTerms.setOnCheckedChangeListener { _, _ ->
                checkFormValidity()
            }

            // Initial form validation check
            checkFormValidity()

            // Register button click listener
            btnRegister.setOnClickListener {
                val intentToHome = Intent(this@MainActivity, HomeActivity::class.java)
                intentToHome.putExtra(EXTRA_USERNAME, edtUsername.text.toString())
                intentToHome.putExtra(EXTRA_EMAIL, edtEmail.text.toString())
                intentToHome.putExtra(EXTRA_PHONE, edtPhone.text.toString())
                startActivity(intentToHome)
            }

            // Login text click listener
            txtLogin.setOnClickListener {
                val intentToLogin = Intent(this@MainActivity, LoginActivity::class.java)
                startActivity(intentToLogin)
            }
        }
    }
}