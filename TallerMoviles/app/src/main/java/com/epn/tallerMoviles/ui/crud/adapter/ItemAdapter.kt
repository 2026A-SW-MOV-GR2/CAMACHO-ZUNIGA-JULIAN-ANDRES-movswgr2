package com.epn.tallerMoviles.ui.crud.adapter
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.epn.tallerMoviles.data.local.sql.entity.ItemEntity
import com.epn.tallerMoviles.databinding.ItemRowBinding

class ItemAdapter(
    private val onDeleteClick: (ItemEntity) -> Unit
) : ListAdapter<ItemEntity, ItemAdapter.ViewHolder>(DIFF_CALLBACK) {

    inner class ViewHolder(private val binding: ItemRowBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: ItemEntity) {
            binding.tvNombre.text = item.nombre
            binding.tvDescripcion.text = item.descripcion
            binding.btnEliminar.setOnClickListener { onDeleteClick(item) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemRowBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    companion object {
        val DIFF_CALLBACK = object : DiffUtil.ItemCallback<ItemEntity>() {
            override fun areItemsTheSame(a: ItemEntity, b: ItemEntity) = a.id == b.id
            override fun areContentsTheSame(a: ItemEntity, b: ItemEntity) = a == b
        }
    }
}