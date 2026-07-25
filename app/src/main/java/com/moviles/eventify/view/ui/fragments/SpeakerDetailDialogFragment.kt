package com.moviles.eventify.view.ui.fragments

import android.os.Build
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.DialogFragment
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.moviles.eventify.databinding.FragmentSpeakerDetailDialogBinding
import com.moviles.eventify.model.Speaker

class SpeakerDetailDialogFragment : DialogFragment() {
    private var _binding: FragmentSpeakerDetailDialogBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSpeakerDetailDialogBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.tbSpeakerDetail.setNavigationOnClickListener {
            dismiss()
        }

        val speaker = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            arguments?.getSerializable("speaker", Speaker::class.java)
        } else {
            @Suppress("DEPRECATION")
            arguments?.getSerializable("speaker") as? Speaker
        }

        speaker?.let { s ->
            binding.tvSpeakerDetailName.text = s.name
            binding.tvSpeakerDetailJob.text = s.jobtitle
            binding.tvSpeakerDetailBio.text = s.biography
            // Por ahora el campo talks no está en el modelo, se deja el de ejemplo del XML
            
            Glide.with(view.context)
                .load(s.image)
                .apply(RequestOptions.circleCropTransform())
                .into(binding.ivSpeakerDetailImage)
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
