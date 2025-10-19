package com.example.parcial

import android.content.DialogInterface
import android.os.Bundle
import android.view.View
import android.view.animation.AnimationUtils
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.fragment.app.commit
import com.example.parcial.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var ui: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        ui = ActivityMainBinding.inflate(layoutInflater)
        setContentView(ui.root)

        mostrarGuia()
        configurarVisibilidad()

        ui.btnIniciarJuego.setOnClickListener {
            val rebote = AnimationUtils.loadAnimation(this, R.anim.bounce)
            ui.btnIniciarJuego.startAnimation(rebote)

            it.postDelayed({
                supportFragmentManager.commit {
                    setReorderingAllowed(true)
                    replace(R.id.fragmentContainer, GameFragment())
                    addToBackStack(null)
                }
            }, 400)
        }
    }

    private fun mostrarGuia() {
        val reglas = """
            🎮 Bienvenido al Juego de Colores 🎨

            REGLAS:
            1️⃣ Observa el color mostrado.
            2️⃣ Presiona el botón que coincida.
            3️⃣ Cada acierto suma un punto.
            4️⃣ Tienes 30 segundos para lograr el mejor puntaje.
        """.trimIndent()

        AlertDialog.Builder(this)
            .setTitle("Guía del Juego")
            .setMessage(reglas)
            .setPositiveButton("Comenzar", DialogInterface.OnClickListener { cuadro, _ ->
                cuadro.dismiss()
            })
            .show()
    }

    /** 🔁 Oculta el menú cuando el fragmento de juego esté activo */
    private fun configurarVisibilidad() {
        supportFragmentManager.addOnBackStackChangedListener {
            val fragmentActual: Fragment? =
                supportFragmentManager.findFragmentById(R.id.fragmentContainer)

            if (fragmentActual is GameFragment) {
                ui.layoutPrincipal.visibility = View.GONE
            } else {
                ui.layoutPrincipal.visibility = View.GONE
            }
        }

    }

}
