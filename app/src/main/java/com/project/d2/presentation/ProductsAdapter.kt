package com.project.d2.presentation

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.project.d2.R
import com.project.d2.databinding.ItemProductBinding
import com.project.d2.domain.Products


class ProductsAdapter(
    private val onDeleteClick: (Products) -> Unit,
    private val onUpdateClick: (Products) -> Unit
) : ListAdapter<Products, ProductsAdapter.ProductViewHolder>(ProductsDiffUtil()) {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ProductViewHolder {
        val binding = ItemProductBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ProductViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ProductViewHolder,
        position: Int
    ) {
        val product = getItem(position)
        holder.bind(product, onDeleteClick, onUpdateClick)
    }


    class ProductsDiffUtil : DiffUtil.ItemCallback<Products>() {
        override fun areItemsTheSame(
            oldItem: Products,
            newItem: Products
        ): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(
            oldItem: Products,
            newItem: Products
        ): Boolean {
            return oldItem == newItem
        }

    }

    class ProductViewHolder(private val binding: ItemProductBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(
            products: Products,
            onDeleteClick: (Products) -> Unit,
            onUpdateClick: (Products) -> Unit
        ) {
            binding.tvProductName.text = products.productName
            binding.tvProductDescription.text = products.productDescription
            binding.deleteBtn.setOnClickListener {
                onDeleteClick(products)
            }
            binding.updateBtn.setOnClickListener {
                onUpdateClick(products)
            }

        }

    }

}