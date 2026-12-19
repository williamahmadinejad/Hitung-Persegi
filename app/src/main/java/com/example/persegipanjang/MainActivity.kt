package com.example.persegipanjang

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etPanjang = findViewById<EditText>(R.id.etPanjang)
        val etLebar = findViewById<EditText>(R.id.etLebar)
        val btnHitung = findViewById<Button>(R.id.btnHitung)
        val tvLuas = findViewById<TextView>(R.id.tvLuas)
        val tvKeliling = findViewById<TextView>(R.id.tvKeliling)

        btnHitung.setOnClickListener {
            val p = etPanjang.text.toString().toDoubleOrNull()
            val l = etLebar.text.toString().toDoubleOrNull()

            if (p == null || l == null) {
                Toast.makeText(this, "Isi panjang dan lebar dengan angka", Toast.LENGTH_SHORT).show()
            } else {
                val luas = p * l
                val keliling = 2 * (p + l)
                tvLuas.text = "Luas: $luas"
                tvKeliling.text = "Keliling: $keliling"
            }
        }
    }
}
