package com.moviles.eventify.view.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.moviles.eventify.R
import com.moviles.eventify.data.preferences.PreferenceHelper
import com.moviles.eventify.databinding.FragmentPreferencesBinding
import com.moviles.eventify.network.ApiDniService

class PreferencesFragment : Fragment(R.layout.fragment_preferences){
    private lateinit var preferenceHelper: PreferenceHelper
    private var _binding: FragmentPreferencesBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPreferencesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        preferenceHelper = PreferenceHelper(requireContext())

        binding.etUserName.setText(preferenceHelper.getUserName())
        binding.etUserEmail.setText(preferenceHelper.getUserEmail())
        binding.cbNotifications.isChecked = preferenceHelper.areNotificationsEnabled()

        binding.btnSavePreferences.setOnClickListener {
            val name = binding.etUserName.text.toString().trim()
            val email = binding.etUserEmail.text.toString().trim()
            val notifications = binding.cbNotifications.isChecked

            if (name.isEmpty()){
                binding.etUserName.error="Ingrese su nombre"
                return@setOnClickListener
            }
            if (email.isEmpty()){
                binding.etUserEmail.error="Ingrese su correo"
                return@setOnClickListener
            }
            preferenceHelper.saveUserName(name)
            preferenceHelper.saveUserEmail(email)
            preferenceHelper.saveNotificationsEnabled(notifications)
            preferenceHelper.saveLastSection("Preferencias")

            Toast.makeText(
                requireContext(),
                "Preferencias guardadas correctamente",
                Toast.LENGTH_SHORT
            ).show()
        }
        binding.btnShowPreferences.setOnClickListener {
            val message= """
                Nombre: ${preferenceHelper.getUserName()}
                Correo: ${preferenceHelper.getUserEmail()}
                Notificaciones: ${if (preferenceHelper.areNotificationsEnabled())"Activadas" else "Desactivadas"}
                Ultima Sección: ${preferenceHelper.getLastSection()}
            """.trimIndent()
            binding.tvPreferencesResult.text= message
        }
        binding.btnClearPreferences.setOnClickListener {
            preferenceHelper.clearPreference()

            binding.etUserName.setText("")
            binding.etUserEmail.setText("")
            binding.cbNotifications.isChecked = false
            binding.tvPreferencesResult.text= "Preferencias Eliminadas"
            Toast.makeText(
                requireContext(),
                "Preferencias Eliminadas",
                Toast.LENGTH_SHORT
            ).show()
        }
        binding.btnBuscarDni.setOnClickListener {
            val dni = binding.etDni.text.toString()
            if (dni.length!=8){
                Toast.makeText(
                    requireContext(), "Ingrese DNI Válido", Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }
            ApiDniService().buscarDni(dni){
                respuesta ->
                requireActivity().runOnUiThread {
                    Toast.makeText(
                        requireContext(),respuesta, Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}