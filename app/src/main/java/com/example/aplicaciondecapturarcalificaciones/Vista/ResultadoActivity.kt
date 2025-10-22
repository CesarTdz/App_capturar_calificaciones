package com.example.aplicaciondecapturarcalificaciones.vista

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.aplicaciondecapturarcalificaciones.R
import com.example.aplicaciondecapturarcalificaciones.contract.InscripcionContract
import com.example.aplicaciondecapturarcalificaciones.modelo.Estudiante
import com.example.aplicaciondecapturarcalificaciones.presentador.InscripcionPresenter

class ResultadoActivity : AppCompatActivity(), InscripcionContract.View {

    private lateinit var tvNombre: TextView
    private lateinit var tvCarrera: TextView
    private lateinit var tvTotal: TextView

    private lateinit var presenter: InscripcionContract.Presenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_resultado)

        tvNombre = findViewById(R.id.tvNombre)
        tvCarrera = findViewById(R.id.tvCarrera)
        tvTotal = findViewById(R.id.tvTotal)

        presenter = InscripcionPresenter(this)

        // Recuperar datos del intent
        val nombre = intent.getStringExtra("nombre") ?: ""
        val matricula = intent.getStringExtra("matricula") ?: ""
        val carrera = intent.getStringExtra("carrera") ?: ""
        val promedio = intent.getDoubleExtra("promedio", 0.0)

        // Crear objeto estudiante
        val estudiante = Estudiante(nombre, matricula, carrera, promedio)

        // Calcular el monto total usando el presentador
        presenter.calcularMonto(estudiante)
    }

    override fun mostrarResultado(estudiante: Estudiante, totalPagar: Double) {
        tvNombre.text = "Nombre: ${estudiante.nombre}"
        tvCarrera.text = "Carrera: ${estudiante.carrera}"
        tvTotal.text = "Total a pagar: $%.2f".format(totalPagar)
    }
}
