package com.example.taxi


import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.taxi.databinding.ActivityQrcodeBinding
import com.example.taxi.utils.QRCodeGenerator
import com.example.taxi.viewmodel.TaxiMeterViewModel

class QRCodeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityQrcodeBinding
    private val viewModel: TaxiMeterViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityQrcodeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = getString(R.string.show_qr_code)

        generateQRCode()
    }

    private fun generateQRCode() {
        viewModel.driverProfile.observe(this) { profile ->
            val qrContent = profile.toQRString()
            val qrBitmap = QRCodeGenerator.generateQRCode(qrContent)

            qrBitmap?.let {
                binding.ivQrCode.setImageBitmap(it)
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}
