package isimm.ing1.tp3hiba

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class ConfirmSMS : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_confirm_sms)

        val editPhone = findViewById<EditText>(R.id.editConfirmPhone)
        val editMessage = findViewById<EditText>(R.id.editConfirmMessage)

        val btnSend = findViewById<Button>(R.id.btnSendSms)
        val btnCancel = findViewById<Button>(R.id.btnCancelSms)

        editPhone.setText(intent.getStringExtra("phone") ?: "")
        editMessage.setText(intent.getStringExtra("message") ?: "")

        btnSend.setOnClickListener {

            val phone = editPhone.text.toString().trim()
            val message = editMessage.text.toString().trim()

            if (phone.isEmpty()) {
                editPhone.error = "Entrez un numéro"
                return@setOnClickListener
            }

            if (message.isEmpty()) {
                editMessage.error = "Entrez un message"
                return@setOnClickListener
            }

            val smsIntent = Intent(
                Intent.ACTION_SENDTO,
                Uri.parse("smsto:$phone")
            )

            smsIntent.putExtra("sms_body", message)

            if (smsIntent.resolveActivity(packageManager) != null) {
                startActivity(smsIntent)
                finish()
            } else {
                Toast.makeText(
                    this,
                    "Aucune application SMS disponible",
                    Toast.LENGTH_LONG
                ).show()
            }
        }

        btnCancel.setOnClickListener {
            Toast.makeText(
                this,
                "Envoi annulé",
                Toast.LENGTH_SHORT
            ).show()

            finish()
        }
    }
}
