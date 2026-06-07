package com.epn.tallerMoviles.ui.crud
import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.epn.tallerMoviles.databinding.FragmentCrudBinding
import com.epn.tallerMoviles.ui.crud.adapter.ItemAdapter
import kotlinx.coroutines.launch

class CrudFragment : Fragment() {

    private var _binding: FragmentCrudBinding? = null
    private val binding get() = _binding!!
    private val viewModel: CrudViewModel by viewModels()
    private lateinit var adapter: ItemAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentCrudBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        setupSwitch()
        setupAddButton()
        observeItems()
    }

    private fun setupRecyclerView() {
        adapter = ItemAdapter { item -> viewModel.deleteItem(item) }
        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = adapter
    }

    private fun setupSwitch() {
        binding.switchStorage.setOnCheckedChangeListener { _, isChecked ->
            viewModel.setStorageMode(isChecked)
            binding.tvStorageMode.text = if (isChecked) "SQL" else "NoSQL"
        }
    }

    private fun setupAddButton() {
        binding.btnAgregar.setOnClickListener {
            val nombre = binding.etNombre.text?.toString() ?: ""
            val descripcion = binding.etDescripcion.text?.toString() ?: ""
            if (nombre.isBlank()) { binding.tilNombre.error = "Campo requerido"; return@setOnClickListener }
            binding.tilNombre.error = null
            viewModel.insertItem(nombre, descripcion)
            binding.etNombre.text?.clear()
            binding.etDescripcion.text?.clear()
        }
    }

    private fun observeItems() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.items.collect { list ->
                adapter.submitList(list)
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}