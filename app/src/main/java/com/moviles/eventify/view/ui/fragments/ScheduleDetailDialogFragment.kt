package com.moviles.eventify.view.ui.fragments

import android.graphics.Color
import android.os.Build
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.fragment.app.DialogFragment
import com.moviles.eventify.R
import com.moviles.eventify.databinding.FragmentScheduleDetailDialogBinding
import com.moviles.eventify.model.Conference
import java.text.SimpleDateFormat
import java.util.Locale

class ScheduleDetailDialogFragment : DialogFragment() {
    private var _binding: FragmentScheduleDetailDialogBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentScheduleDetailDialogBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        binding.tbScheduleDetailDialog.setNavigationOnClickListener {
            dismiss()
        }

        val conference = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            arguments?.getSerializable("conference", Conference::class.java)
        } else {
            @Suppress("DEPRECATION")
            arguments?.getSerializable("conference") as? Conference
        }

        conference?.let { conf ->
            binding.tbScheduleDetailDialog.title = conf.title
            binding.tvItemScheduleTittleConference.text = conf.title
            
            val pattern = "EEEE dd 'de' MMMM, hh:mm a"
            val simpleDF = SimpleDateFormat(pattern, Locale("es", "ES"))
            val date = simpleDF.format(conf.datetime)
            
            binding.tvDetailConferenceHour.text = date
            binding.tvDetailSpeaker.text = conf.speaker
            binding.tvDetailDescription.text = conf.description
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
