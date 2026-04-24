package com.example.catalogofrutas

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Referencias a los botones
        val btnManzana: ImageButton = findViewById(R.id.btnManzana)
        val btnBanana: ImageButton  = findViewById(R.id.btnBanana)
        val btnNaranja: ImageButton = findViewById(R.id.btnNaranja)
        val btnMango: ImageButton   = findViewById(R.id.btnMango)

        btnManzana.setOnClickListener {
            abrirDetalle(
                nombre      = "Manzana",
                descripcion = "La manzana es una fruta crujiente y dulce, rica en fibra " +
                        "y vitamina C. Existen más de 7,500 variedades en el mundo. " +
                        "Mejora la digestión, fortalece el sistema inmunológico y " +
                        "ayuda a mantener niveles de colesterol saludables.",
                imagen      = R.drawable.manzanas
            )
        }

        btnBanana.setOnClickListener {
            abrirDetalle(
                nombre      = "Banana",
                descripcion = "La banana es una fruta tropical rica en potasio, magnesio " +
                        "y vitaminas del grupo B. Es fuente de energía rápida, ideal " +
                        "para deportistas. Ayuda a regular la presión arterial y " +
                        "mejora el estado de ánimo.",
                imagen      = R.drawable.bananas
            )
        }

        btnNaranja.setOnClickListener {
            abrirDetalle(
                nombre      = "Naranja",
                descripcion = "La naranja es una fruta cítrica con alto contenido de " +
                        "vitamina C. Su consumo regular fortalece el sistema " +
                        "inmunológico, mejora la absorción de hierro y contribuye " +
                        "a la salud de la piel.",
                imagen      = R.drawable.naranjas
            )
        }

        btnMango.setOnClickListener {
            abrirDetalle(
                nombre      = "Mango",
                descripcion = "El mango es conocido como el rey de las frutas. Es rico " +
                        "en vitaminas A, C y E, antioxidantes y fibra. Beneficia la " +
                        "digestión, protege la vista y fortalece el sistema " +
                        "inmunológico.",
                imagen      = R.drawable.mangos
            )
        }
    }

    // Función que crea el Intent y envía los datos a DetalleActivity
    private fun abrirDetalle(nombre: String, descripcion: String, imagen: Int) {
        val intent = Intent(this, DetalleActivity::class.java)
        intent.putExtra("FRUTA_NOMBRE", nombre)
        intent.putExtra("FRUTA_DESCRIPCION", descripcion)
        intent.putExtra("FRUTA_IMAGEN", imagen)
        startActivity(intent)
    }
}
