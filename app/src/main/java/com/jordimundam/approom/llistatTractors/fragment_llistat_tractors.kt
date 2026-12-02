package com.jordimundam.approom.llistatTractors

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.jordimundam.approom.R
import com.jordimundam.approom.databinding.FragmentAfegirTractorBinding
import com.jordimundam.approom.databinding.FragmentLlistatTractorsBinding
import com.jordimundam.approom.llistatTractors.TractorAdapter
import com.jordimundam.approom.llistatTractors.llistarTractorsViewModel

class fragment_llistat_tractors : Fragment() {
    private lateinit var binding: FragmentLlistatTractorsBinding

    private lateinit var llistarViewModel: llistarTractorsViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = DataBindingUtil.inflate(
            inflater,
            R.layout.fragment_llistat_tractors, container, false
        )

        llistarViewModel = ViewModelProvider(this).get(llistarTractorsViewModel::class.java)
        llistarViewModel.llistar_tractors(requireContext())
        binding.recyclerViewTractor.layoutManager = LinearLayoutManager(requireContext())

        llistarViewModel.llistat_tractors?.observe(viewLifecycleOwner, Observer { tractorsLlistat ->
            binding.recyclerViewTractor.adapter = TractorAdapter(tractorsLlistat)
        })


        binding.buttonTornar.setOnClickListener {
            findNavController().navigate(R.id.action_llistatCotxesFragment_to_afegirCotxeFragment)
        }

        findNavController().navigate(
            R.id.action_llistatTractors_to_afegirCotxe
        )
        return binding.root
    }
}