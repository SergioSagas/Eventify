package com.moviles.eventify.view.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.DialogFragment
import androidx.navigation.fragment.findNavController
import com.moviles.eventify.R
import com.moviles.eventify.databinding.FragmentUbicationDetailDialogBinding
import com.moviles.eventify.model.Ubication

class UbicationDetailDialogFragment : DialogFragment() {
    private var _binding: FragmentUbicationDetailDialogBinding? = null
    private val binding get() = _binding!!
    private var ubication: Ubication? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        ubication = arguments?.getSerializable("ubication") as? Ubication
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentUbicationDetailDialogBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.tbUbicationDetail.setNavigationOnClickListener {
            dismiss()
        }

        binding.tvUbicationDetailTitle.text = ubication?.name ?: "Ubicación"
        binding.tvUbicationDetailAddress.text = ubication?.address ?: ""

        // Al dar clic en "Cómo llegar", navegamos al nuevo fragmento de Mapa
        binding.cardDirections.setOnClickListener {
            val bundle = Bundle()
            bundle.putSerializable("ubication", ubication)
            findNavController().navigate(R.id.action_ubicationDetail_to_mapFragment, bundle)
        }
    }

    override fun onStart() {
        super.onStart()
        dialog?.window?.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
