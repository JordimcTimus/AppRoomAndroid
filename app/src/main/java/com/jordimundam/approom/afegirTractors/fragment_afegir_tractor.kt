package com.jordimundam.approom.afegirTractors

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.jordimundam.approom.R
import com.jordimundam.approom.databinding.FragmentAfegirTractorBinding

class fragment_afegir_tractor : Fragment() {
    private lateinit var binding: FragmentAfegirTractorBinding

    private lateinit var afegirTractorViewModel: afegirTractorViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = DataBindingUtil.inflate(
            inflater,
            R.layout.fragment_afegir_tractor, container, false
        )
        afegirTractorViewModel = ViewModelProvider(this).get(afegirTractorViewModel::class.java)

        binding.buttonInsert.setOnClickListener{
            var marca=binding.editTextMarca.text.toString()
            var any = binding.editTextAny.text.toString().toIntOrNull()
            var combustible=binding.editTextCombustible.text.toString()
            var cavalls = binding.editTextCavalls.text.toString().toIntOrNull()
            if (any != null) {
                if (cavalls != null) {
                    afegirTractorViewModel.nouTractor(requireContext(),any,combustible,marca,cavalls)
                }
            }
        }
        binding.buttonGoToLlistar.setOnClickListener{
            findNavController().navigate(R.id.action_afegirCotxeFragment_to_llistatCotxesFragment)
        }

        binding.buttonIrCotxes.setOnClickListener {
            findNavController().navigate(
                R.id.action_afegirTractor_to_afegirCotxe
            )
        }
        return binding.root
    }
}