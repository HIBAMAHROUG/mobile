package isimm.ing1.tp3hiba

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.telephony.SmsManager
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast

class MainActivity : Activity() {

    companion object {
        private const val CALL_PERMISSION_CODE = 100
        private const val SMS_PERMISSION_CODE = 200
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {

        when (item.itemId) {

            R.id.appel_normal -> {
                startActivity(Intent(this, CallActivity::class.java))
                return true
            }

            R.id.appel_urgence -> {
                emergencyCall()
                return true
            }

            R.id.sms_normal -> {
                startActivity(Intent(this, WriteSMS::class.java))
                return true
            }

            R.id.sms_urgence -> {
                emergencySms()
                return true
            }

            R.id.menu_camera -> {
                startActivity(Intent(this, CameraActivity::class.java))
                return true
            }

            R.id.menu_quitter -> {
                finish()
                return true
            }
        }

        return super.onOptionsItemSelected(item)
    }

    private fun emergencyCall() {

        if (checkSelfPermission(Manifest.permission.CALL_PHONE)
            != PackageManager.PERMISSION_GRANTED) {

            requestPermissions(
                arrayOf(Manifest.permission.CALL_PHONE),
                CALL_PERMISSION_CODE
            )

        } else {
            makeEmergencyCall()
        }
    }

    private fun makeEmergencyCall() {

        val phone = getString(R.string.phone_number)

        try {
            val intent = Intent(
                Intent.ACTION_CALL,
                Uri.parse("tel:$phone")
            )
            startActivity(intent)

        } catch (e: SecurityException) {
            Toast.makeText(this, "Permission d'appel refusée", Toast.LENGTH_SHORT).show()
        }
    }

    private fun emergencySms() {

        if (checkSelfPermission(Manifest.permission.SEND_SMS)
            != PackageManager.PERMISSION_GRANTED) {

            requestPermissions(
                arrayOf(Manifest.permission.SEND_SMS),
                SMS_PERMISSION_CODE
            )

        } else {
            sendEmergencySms()
        }
    }

    private fun sendEmergencySms() {

        val phone = getString(R.string.phone_number)
        val message = getString(R.string.emergency_message)

        try {
            val smsManager = SmsManager.getDefault()
            smsManager.sendTextMessage(phone, null, message, null, null)

            Toast.makeText(
                this,
                "SMS d'urgence envoyé",
                Toast.LENGTH_LONG
            ).show()

        } catch (e: Exception) {
            Toast.makeText(
                this,
                "Erreur lors de l'envoi du SMS",
                Toast.LENGTH_LONG
            ).show()
        }
    }

    @Deprecated("Use the Activity Result API in new projects")
    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)

        if (grantResults.isNotEmpty() &&
            grantResults[0] == PackageManager.PERMISSION_GRANTED) {

            when (requestCode) {
                CALL_PERMISSION_CODE -> makeEmergencyCall()
                SMS_PERMISSION_CODE -> sendEmergencySms()
            }

        } else {
            Toast.makeText(
                this,
                "Permission refusée",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
