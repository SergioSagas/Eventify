package com.moviles.eventify.view.ui.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import com.moviles.eventify.R
import com.moviles.eventify.databinding.FragmentSpeakerBinding
import com.moviles.eventify.model.Speaker
import com.moviles.eventify.view.adapter.SpeakerAdapter
import com.moviles.eventify.view.adapter.SpeakerListener
import com.moviles.eventify.viewmodel.SpeakersViewModel

class SpeakerFragment : Fragment(), SpeakerListener {
    private var _binding: FragmentSpeakerBinding? = null
    private val binding get() = _binding!!
    private lateinit var speakerAdapter: SpeakerAdapter
    private lateinit var viewModel: SpeakersViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSpeakerBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel = ViewModelProvider(this)[SpeakersViewModel::class.java]
        viewModel.refresh()

        speakerAdapter = SpeakerAdapter(this)

        binding.rvSpeakers.apply {
            layoutManager = GridLayoutManager(context, 2)
            adapter = speakerAdapter
        }

        observeViewModel()
    }

    private fun observeViewModel() {
        viewModel.listSpeakers.observe(viewLifecycleOwner, Observer<List<Speaker>> { speakers ->
            speakerAdapter.updateData(speakers)
        })

        viewModel.isLoading.observe(viewLifecycleOwner, Observer<Boolean> {
            if (it != null && !it) {
                binding.rlBase.visibility = View.GONE
            } else {
                binding.rlBase.visibility = View.VISIBLE
            }
        })
    }

    override fun onSpeakerClicked(speaker: Speaker, position: Int) {
        val bundle = Bundle()
        bundle.putSerializable("speaker", speaker)
        findNavController().navigate(R.id.speakerDetailFragmentDialog, bundle)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
