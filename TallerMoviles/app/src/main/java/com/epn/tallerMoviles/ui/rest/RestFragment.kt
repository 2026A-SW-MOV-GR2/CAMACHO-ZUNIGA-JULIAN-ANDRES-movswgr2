package com.epn.tallerMoviles.ui.rest
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.epn.tallerMoviles.databinding.FragmentRestBinding
import com.epn.tallerMoviles.utils.Resource
import com.google.android.material.R
import com.google.android.material.snackbar.Snackbar

class RestFragment : Fragment() {

    // ViewBinding: acceso seguro a las vistas (sin findViewById)
    private var _binding: FragmentRestBinding? = null
    private val binding get() = _binding!!

    // ViewModel: sobrevive a rotaciones de pantalla
    private val viewModel: RestViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentRestBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupClickListeners()
        observeViewModelStates()
    }

    private fun setupClickListeners() {
        binding.btnGetPost.setOnClickListener {
            val idText = binding.etPostId.text?.toString()
            if (idText.isNullOrEmpty()) {
                binding.tilPostId.error = "Ingresa un ID"
                return@setOnClickListener
            }
            binding.tilPostId.error = null
            val id = idText.toIntOrNull()
            if (id == null || id < 1 || id > 100) {
                binding.tilPostId.error = "ID debe ser entre 1 y 100"
                return@setOnClickListener
            }
            viewModel.getPost(id)
        }

        binding.btnUpdatePost.setOnClickListener {
            val idText = binding.etPostId.text?.toString() ?: return@setOnClickListener
            val id = idText.toIntOrNull() ?: return@setOnClickListener
            val title = binding.etTitle.text?.toString() ?: return@setOnClickListener
            val body = binding.etBody.text?.toString() ?: return@setOnClickListener

            if (title.isBlank()) { binding.tilTitle.error = "El título no puede estar vacío"; return@setOnClickListener }
            if (body.isBlank()) { binding.tilBody.error = "El cuerpo no puede estar vacío"; return@setOnClickListener }

            binding.tilTitle.error = null
            binding.tilBody.error = null
            viewModel.updatePost(id, title, body)
        }
    }

    private fun observeViewModelStates() {
        // Observar GET
        viewModel.postState.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    binding.progressBar.isVisible = true
                    binding.btnGetPost.isEnabled = false
                    binding.cardForm.isVisible = false
                    binding.tvMessage.isVisible = false
                }
                is Resource.Success -> {
                    binding.progressBar.isVisible = false
                    binding.btnGetPost.isEnabled = true
                    binding.cardForm.isVisible = true
                    // Poblar el formulario con los datos recibidos
                    binding.etTitle.setText(resource.data.title)
                    binding.etBody.setText(resource.data.body)
                    binding.tvMessage.isVisible = false
                }
                is Resource.Error -> {
                    binding.progressBar.isVisible = false
                    binding.btnGetPost.isEnabled = true
                    binding.cardForm.isVisible = false
                    showError(resource.message)
                }
            }
        }

        // Observar PUT
        viewModel.updateState.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    binding.progressBar.isVisible = true
                    binding.btnUpdatePost.isEnabled = false
                }
                is Resource.Success -> {
                    binding.progressBar.isVisible = false
                    binding.btnUpdatePost.isEnabled = true
                    // Actualizar campos con la respuesta del servidor
                    binding.etTitle.setText(resource.data.title)
                    binding.etBody.setText(resource.data.body)
                    Snackbar.make(
                        binding.root,
                        "✅ Actualizado exitosamente (HTTP 200)",
                        Snackbar.LENGTH_LONG
                    ).show()
                }
                is Resource.Error -> {
                    binding.progressBar.isVisible = false
                    binding.btnUpdatePost.isEnabled = true
                    showError(resource.message)
                }
            }
        }
    }

    private fun showError(message: String) {
        binding.tvMessage.isVisible = true
        binding.tvMessage.text = "❌ Error: $message"
        binding.tvMessage.setTextColor(
            resources.getColor(R.color.design_error, null)
        )
    }

    // MUY IMPORTANTE: limpiar binding al destruir la vista
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}