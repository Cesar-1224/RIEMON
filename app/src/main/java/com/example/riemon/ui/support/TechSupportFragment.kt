package com.example.riemon.ui.support

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.riemon.databinding.FragmentPlaceholderBinding // Reutilizamos el layout

class TechSupportFragment : Fragment() {

    private var _binding: FragmentPlaceholderBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPlaceholderBinding.inflate(inflater, container, false)
        val root: View = binding.root

        val textView: TextView = binding.textPlaceholder
        textView.text = "Pantalla de Soporte Técnico" // Personaliza el texto

        return root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}