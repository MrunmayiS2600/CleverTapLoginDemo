package com.example.clevertaplogindemo

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.clevertap.android.sdk.CleverTapAPI
import com.example.clevertaplogindemo.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val name = intent.getStringExtra("name").orEmpty()
        val identity = intent.getStringExtra("identity").orEmpty()
        binding.tvHello.text = if (name.isNotBlank()) "Hello, $name 👋" else "Hello 👋"
        binding.tvIdentity.text = identity

        val cleverTap = CleverTapAPI.getDefaultInstance(applicationContext)

        binding.btnRaiseEvent.setOnClickListener {
            val props = hashMapOf<String, Any>(
                "Source" to "Demo App",
                "Screen" to "Home"
            )
            cleverTap?.pushEvent("Product Viewed", props)
            Toast.makeText(this, "Event 'Product Viewed' raised", Toast.LENGTH_SHORT).show()
        }

        binding.btnRaiseCharged.setOnClickListener {
            val chargeDetails = hashMapOf<String, Any>(
                "Amount" to 499,
                "Currency" to "EUR",
                "Payment Mode" to "Card"
            )
            val items = ArrayList<HashMap<String, Any>>().apply {
                add(hashMapOf("Name" to "Demo Item", "Quantity" to 1, "Price" to 499))
            }
            cleverTap?.pushChargedEvent(chargeDetails, items)
            Toast.makeText(this, "Charged event raised", Toast.LENGTH_SHORT).show()
        }

//        binding.btnShowToken.setOnClickListener {
//            val token = cleverTap?.pushRegistrationToken
//            Toast.makeText(
//                this,
//                if (token.isNullOrBlank()) "Token not ready yet — try again in a moment" else "FCM token logged to Logcat",
//                Toast.LENGTH_SHORT
//            ).show()
//            if (!token.isNullOrBlank()) {
//                android.util.Log.d("CleverTapDemo", "FCM Token: $token")
//            }
//        }

        binding.btnLogout.setOnClickListener {
            // CleverTap "logout" pattern: switch back to an anonymous profile.
            // The SDK doesn't expose an explicit logout — calling onUserLogin with
            // a fresh identity creates a new profile. Here we simply finish back
            // to LoginActivity for a clean re-entry.
            getSharedPreferences(SessionPrefs.NAME, Context.MODE_PRIVATE).edit().clear().apply()
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }
}
