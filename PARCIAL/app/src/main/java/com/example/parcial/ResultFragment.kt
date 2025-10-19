package com.example.parcial

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AnimationUtils
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.parcial.databinding.FragmentResultBinding
import com.example.parcial.databinding.ItemPuntajeBinding

class ResultFragment : Fragment() {

    private var _ui: FragmentResultBinding? = null
    private val ui get() = _ui!!

    private var resultado: Int = 0
    private val historial = mutableListOf<Int>() // 📊 Lista temporal de puntajes

    companion object {
        private const val ARG_SCORE = "score"

        fun newInstance(score: Int): ResultFragment {
            val f = ResultFragment()
            f.arguments = Bundle().apply { putInt(ARG_SCORE, score) }
            return f
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        resultado = arguments?.getInt(ARG_SCORE) ?: 0
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _ui = FragmentResultBinding.inflate(inflater, container, false)
        return ui.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        mostrarDatos()
        prepararListaPuntajes()
        prepararReinicio()
    }

    /** Muestra el puntaje final actual */
    private fun mostrarDatos() {
        ui.tvFinalScore.text = "Puntaje final: $resultado"
        ui.tvHighScore.text = "🎯 ¡Buen trabajo!"
    }

    /** Simula un historial de puntajes y muestra el RecyclerView */
    private fun prepararListaPuntajes() {
        // Añadimos el puntaje actual y algunos anteriores simulados
        historial.clear()
        historial.add(resultado)
        historial.addAll(listOf(10, 20, 15, 30, 25)) // ejemplos

        ui.recyclerHistorial.layoutManager = LinearLayoutManager(requireContext())
        ui.recyclerHistorial.adapter = PuntajeAdapter(historial)
    }

    /** Botón de reinicio del juego */
    private fun prepararReinicio() {
        val bounce = AnimationUtils.loadAnimation(requireContext(), R.anim.bounce)
        ui.btnReiniciar.setOnClickListener {
            it.startAnimation(bounce)
            it.postDelayed({
                parentFragmentManager.beginTransaction()
                    .replace(R.id.fragmentContainer, GameFragment())
                    .addToBackStack(null)
                    .commit()
            }, 500)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _ui = null
    }
    class PuntajeAdapter(private val puntajes: List<Int>) :
        RecyclerView.Adapter<PuntajeAdapter.ViewHolder>() {

        inner class ViewHolder(private val binding: ItemPuntajeBinding) :
            RecyclerView.ViewHolder(binding.root) {

            fun bind(puntaje: Int) {
                binding.tvPuntajeItem.text = "Puntaje: $puntaje"
            }
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            val binding = ItemPuntajeBinding.inflate(
                LayoutInflater.from(parent.context), parent, false
            )
            return ViewHolder(binding)
        }

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            holder.bind(puntajes[position])
        }

        override fun getItemCount(): Int = puntajes.size
    }
}
