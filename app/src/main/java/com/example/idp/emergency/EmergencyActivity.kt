package com.example.idp.emergency

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.idp.R

class EmergencyActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_emergency)

        val callEmergencyButton: Button = findViewById(R.id.callEmergencyButton)
        callEmergencyButton.setOnClickListener {
            val intent = Intent(Intent.ACTION_DIAL).apply {
                data = Uri.parse("tel:911") // It is best practice to not hardcode this.
            }
            startActivity(intent)
        }

        val understoodButton: Button = findViewById(R.id.emergencyUnderstoodButton)
        understoodButton.setOnClickListener {
            finishAffinity()
        }
    }

    @Deprecated("This method is deprecated and should not be used.", ReplaceWith(""))
    override fun onBackPressed() {
        // Prevent the user from going back to the main app flow.
    }
}