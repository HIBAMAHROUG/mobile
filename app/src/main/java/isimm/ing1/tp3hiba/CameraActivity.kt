package isimm.ing1.tp3hiba

import android.app.Activity
import android.content.Intent
import android.graphics.Bitmap
import android.os.Bundle
import android.provider.MediaStore
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast

class CameraActivity : Activity() {

    companion object {
        private const val CAMERA_REQUEST_CODE = 300
    }

    private lateinit var imageCamera: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_camera)

        imageCamera = findViewById(R.id.imageCamera)

        val btnCamera = findViewById<Button>(R.id.btnCamera)

        btnCamera.setOnClickListener {
            openCamera()
        }
    }

    private fun openCamera() {

        val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)

        if (intent.resolveActivity(packageManager) != null) {
            startActivityForResult(intent, CAMERA_REQUEST_CODE)
        } else {
            Toast.makeText(
                this,
                "Aucune caméra disponible",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    @Deprecated("Use Activity Result API in new projects")
    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?
    ) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == CAMERA_REQUEST_CODE &&
            resultCode == RESULT_OK) {

            val photo = data?.extras?.get("data") as? Bitmap

            if (photo != null) {
                imageCamera.setImageBitmap(photo)
            }
        }
    }
}
