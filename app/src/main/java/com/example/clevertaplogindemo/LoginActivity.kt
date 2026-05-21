package com.example.clevertaplogindemo

import android.Manifest
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.clevertap.android.sdk.CleverTapAPI
import com.example.clevertaplogindemo.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    private val requestNotificationPermission =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { /* result ignored */ }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val prefs = getSharedPreferences(SessionPrefs.NAME, Context.MODE_PRIVATE)
        if (prefs.getBoolean(SessionPrefs.KEY_LOGGED_IN, false)) {
            startActivity(
                Intent(this, MainActivity::class.java)
                    .putExtra("name", prefs.getString(SessionPrefs.KEY_NAME, ""))
                    .putExtra("identity", prefs.getString(SessionPrefs.KEY_IDENTITY, ""))
            )
            finish()
            return
        }

        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        askNotificationPermissionIfNeeded()

        binding.btnLogin.setOnClickListener { handleLogin() }
    }

    private fun handleLogin() {
        val name = binding.etName.text?.toString()?.trim().orEmpty()
        val phone = binding.etPhone.text?.toString()?.trim().orEmpty()
        val identity = binding.etIdentity.text?.toString()?.trim().orEmpty()

        binding.tilName.error = null
        binding.tilPhone.error = null
        binding.tilIdentity.error = null

        var hasError = false
        if (name.isEmpty()) {
            binding.tilName.error = "Name is required"
            hasError = true
        }
        if (phone.isEmpty()) {
            binding.tilPhone.error = "Phone is required"
            hasError = true
        } else if (!phone.startsWith("+")) {
            binding.tilPhone.error = "Phone must include country code (e.g. +44…)"
            hasError = true
        }
        if (identity.isEmpty()) {
            binding.tilIdentity.error = "Identity is required"
            hasError = true
        }
        if (hasError) return

        // Push the user profile to CleverTap (creates user / logs them in)
        val profile = hashMapOf<String, Any>(
            "Name" to name,
            "Phone" to phone,
            "Identity" to identity
        )
        CleverTapAPI.getDefaultInstance(applicationContext)?.onUserLogin(profile)

        getSharedPreferences(SessionPrefs.NAME, Context.MODE_PRIVATE).edit()
            .putBoolean(SessionPrefs.KEY_LOGGED_IN, true)
            .putString(SessionPrefs.KEY_NAME, name)
            .putString(SessionPrefs.KEY_PHONE, phone)
            .putString(SessionPrefs.KEY_IDENTITY, identity)
            .apply()

        Toast.makeText(this, "Logged in to CleverTap", Toast.LENGTH_SHORT).show()

        startActivity(
            Intent(this, MainActivity::class.java)
                .putExtra("name", name)
                .putExtra("identity", identity)
        )
        finish()
    }

    private fun askNotificationPermissionIfNeeded() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            val granted = ContextCompat.checkSelfPermission(
                this, Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED
            if (!granted) {
                requestNotificationPermission.launch(Manifest.permission.POST_NOTIFICATIONS)
            }
        }
    }
}
