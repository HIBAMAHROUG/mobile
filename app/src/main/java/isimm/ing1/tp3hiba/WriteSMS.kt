package isimm.ing1.tp3hiba

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class WriteSMS : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_write_sms)

        val editPhone = findViewById<EditText>(R.id.editSmsPhone)
        val editMessage = findViewById<EditText>(R.id.editSmsMessage)
        val btnConfirm = findViewById<Button>(R.id.btnConfirmSms)

        btnConfirm.setOnClickListener {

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

            val intent = Intent(this, ConfirmSMS::class.java)

            intent.putExtra("phone", phone)
            intent.putExtra("message", message)

            startActivity(intent)
        }
    }

    fun showCancelMessage() {
        Toast.makeText(
            this,
            "Envoi annulé",
            Toast.LENGTH_SHORT
        ).show()
    }
}
