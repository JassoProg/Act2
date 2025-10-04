package com.example.mejf_myapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.TextView
import android.widget.Button
import android.widget.Toast

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main) // Conecta el layout XML

        // Referencia al TextView del título
        val titleText = findViewById<TextView>(R.id.titleText)
        titleText.text = "¿Cómo funciona Rust?"

        // Referencia al TextView de la explicación
        val textExplanation = findViewById<TextView>(R.id.textExplanation)
        textExplanation.text = """
            Rust es un juego de supervivencia multijugador en mundo abierto. 
            Los jugadores deben recolectar recursos, construir bases y protegerse 
            de peligros naturales y de otros jugadores. Mantén tus niveles de vida, 
            hambre y sed, forma equipos, cocina y sobrevive el mayor tiempo posible 
            en un entorno hostil y competitivo.
        """.trimIndent()

        // Referencia al botón y acción decorativa
        val btnSiguiente = findViewById<Button>(R.id.btnSiguiente)
        btnSiguiente.setOnClickListener {
            Toast.makeText(this, "¡Aún no implementado!", Toast.LENGTH_SHORT).show()
        }
    }
}
