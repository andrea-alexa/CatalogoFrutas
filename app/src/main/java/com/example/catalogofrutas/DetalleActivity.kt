package com.example.catalogofrutas
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.ImageView
import android.widget.TextView

class DetalleActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle)

        // Referencias a las vistas
        val imgFruta: ImageView   = findViewById(R.id.imgFrutaDetalle)
        val txtNombre: TextView   = findViewById(R.id.txtNombreFruta)
        val txtDesc: TextView     = findViewById(R.id.txtDescripcionFruta)

        // Recuperar los datos enviados desde MainActivity
        val nombre      = intent.getStringExtra("FRUTA_NOMBRE") ?: "Fruta"
        val descripcion = intent.getStringExtra("FRUTA_DESCRIPCION") ?: ""
        val imagen      = intent.getIntExtra("FRUTA_IMAGEN", R.drawable.manzanas)

        // Asignar los datos a las vistas
        txtNombre.text = nombre
        txtDesc.text   = descripcion
        imgFruta.setImageResource(imagen)

        // Mostrar botón de regreso en la barra superior
        supportActionBar?.title = nombre
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
    }

    // Botón de flecha para regresar al catálogo
    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}