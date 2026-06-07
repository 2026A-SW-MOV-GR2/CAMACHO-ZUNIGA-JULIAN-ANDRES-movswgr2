package com.epn.tallerMoviles.ui.secrets
import android.os.Bundle
import android.view.*
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.epn.tallerMoviles.databinding.FragmentSecretsBinding
import kotlinx.coroutines.launch
import com.epn.tallerMoviles.R

class SecretsFragment : Fragment() {

    private var _binding: FragmentSecretsBinding? = null
    private val binding get() = _binding!!
    private val viewModel: SecretsViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentSecretsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnGuardar.setOnClickListener {
            val key = binding.etKey.text?.toString() ?: ""
            val value = binding.etValue.text?.toString() ?: ""
            if (key.isBlank()) { binding.tilKey.error = "Ingresa una clave"; return@setOnClickListener }
            if (value.isBlank()) { binding.tilValue.error = "Ingresa un valor"; return@setOnClickListener }
            binding.tilKey.error = null
            binding.tilValue.error = null
            viewModel.saveSecret(key, value, getSelectedMechanism())
        }

        binding.btnRecuperar.setOnClickListener {
            val key = binding.etKey.text?.toString() ?: ""
            if (key.isBlank()) { binding.tilKey.error = "Ingresa una clave para buscar"; return@setOnClickListener }
            binding.tilKey.error = null
            viewModel.getSecret(key, getSelectedMechanism())
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.result.collect { message ->
                if (message != null) {
                    binding.cardResult.isVisible = true
                    binding.tvResult.text = message
                }
            }
        }
    }

    private fun getSelectedMechanism(): StorageMechanism {
        return when (binding.radioGroupMechanism.checkedRadioButtonId) {
            R.id.radioSharedPrefs -> StorageMechanism.SHARED_PREFERENCES
            R.id.radioDataStore -> StorageMechanism.DATA_STORE
            R.id.radioEncrypted -> StorageMechanism.ENCRYPTED_SHARED_PREFERENCES
            else -> StorageMechanism.SHARED_PREFERENCES
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}