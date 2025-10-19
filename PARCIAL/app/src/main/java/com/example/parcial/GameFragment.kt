package com.example.parcial

import android.graphics.Color
import android.os.Bundle
import android.os.CountDownTimer
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AnimationUtils
import androidx.fragment.app.Fragment
import com.example.parcial.databinding.FragmentGameBinding

class GameFragment : Fragment() {

    private var _ui: FragmentGameBinding? = null
    private val ui get() = _ui!!

    private var marcador = 0
    private var segundos = 30
    private var colorEnPantalla = Color.RED
    private var reloj: CountDownTimer? = null

    private val paleta = mapOf(
        "Rojo" to Color.RED,
        "Verde" to Color.GREEN,
        "Azul" to Color.BLUE,
        "Amarillo" to Color.YELLOW
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _ui = FragmentGameBinding.inflate(inflater, container, false)
        return ui.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        iniciarJuegoAnimado()
        configurarBotonesConEfecto()
    }

    private fun iniciarJuegoAnimado() {
        marcador = 0
        segundos = 30
        ui.tvScore.text = "Puntaje: $marcador"
        ui.tvTimer.text = "Tiempo: ${segundos}s"

        cambiarColorConAnimacion()
        activarTemporizador()
    }

    private fun configurarBotonesConEfecto() {
        val animRebote = AnimationUtils.loadAnimation(requireContext(), R.anim.bounce)

        ui.btnRojo.setOnClickListener {
            it.startAnimation(animRebote)
            validar(Color.RED)
        }
        ui.btnVerde.setOnClickListener {
            it.startAnimation(animRebote)
            validar(Color.GREEN)
        }
        ui.btnAzul.setOnClickListener {
            it.startAnimation(animRebote)
            validar(Color.BLUE)
        }
        ui.btnAmarillo.setOnClickListener {
            it.startAnimation(animRebote)
            validar(Color.YELLOW)
        }
    }

    private fun validar(seleccionado: Int) {
        if (seleccionado == colorEnPantalla) marcador++
        ui.tvScore.text = "Puntaje: $marcador"
        cambiarColorConAnimacion()
    }

    private fun cambiarColorConAnimacion() {
        val lista = paleta.values.toList()
        colorEnPantalla = lista.random()
        val animFondo = AnimationUtils.loadAnimation(requireContext(), R.anim.fade_in_out)
        ui.vistaColor.startAnimation(animFondo)
        ui.vistaColor.setBackgroundColor(colorEnPantalla)
    }

    private fun activarTemporizador() {
        reloj?.cancel()
        reloj = object : CountDownTimer(30000, 1000) {
            override fun onTick(ms: Long) {
                segundos = (ms / 1000).toInt()
                ui.tvTimer.text = "Tiempo: ${segundos}s"
            }

            override fun onFinish() {
                ui.tvTimer.text = "⏰ Tiempo agotado"
                mostrarPantallaFinal()
            }
        }.start()
    }

    private fun mostrarPantallaFinal() {
        val final = ResultFragment.newInstance(marcador)
        parentFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, final)
            .addToBackStack(null)
            .commit()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        reloj?.cancel()
        _ui = null
    }
}
