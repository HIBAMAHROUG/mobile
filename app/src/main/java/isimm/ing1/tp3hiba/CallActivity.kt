package isimm.ing1.tp3hiba

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class CallActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_call)

        val editPhone = findViewById<EditText>(R.id.editPhone)
        val btnCall = findViewById<Button>(R.id.btnCall)

        btnCall.setOnClickListener {

            val phone = editPhone.text.toString().trim()

            if (phone.isEmpty()) {
                editPhone.error = "Entrez un numéro"
                return@setOnClickListener
            }

            val intent = Intent(
                Intent.ACTION_DIAL,
                Uri.parse("tel:$phone")
            )

            if (intent.resolveActivity(packageManager) != null) {
                startActivity(intent)
            } else {
                Toast.makeText(
                    this,
                    "Aucune application téléphonique disponible",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}
