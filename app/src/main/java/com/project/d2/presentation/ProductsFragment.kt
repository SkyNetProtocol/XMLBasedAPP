package com.project.d2.presentation

import android.adservices.ondevicepersonalization.FederatedComputeInput
import android.app.AlertDialog
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.project.d2.R
import com.project.d2.databinding.FragmentProductsBinding
import com.project.d2.databinding.SheetProductBinding
import com.project.d2.domain.Products
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch


@AndroidEntryPoint
class ProductsFragment : Fragment() {

    private var _binding : FragmentProductsBinding? = null
    private val binding get() = _binding!!

    private val viewModel: ProductsViewModel by activityViewModels()
    private lateinit var productsAdapter: ProductsAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentProductsBinding.inflate(layoutInflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        initRecyclerView() // Initialize adapter first
        initViews()        // Setup listeners
        observe()
    }

    private fun observe(){
            viewLifecycleOwner.lifecycleScope.launch {
                viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED){
                    viewModel.state.collect { state ->
                        when(state) {
                            is ProductsUiState.Error -> {

                            }
                            ProductsUiState.Loading -> {

                            }
                            is ProductsUiState.Success -> {
                                productsAdapter.submitList(state.data)
                            }
                        }
                    }
                }
            }
    }

    private fun initViews(){
        binding.add.setOnClickListener {
            showProductSheet(productToUpdate = null)
        }
    }

    private fun initRecyclerView(){
        productsAdapter = ProductsAdapter(
            onDeleteClick = { deleteProduct ->
                showDeleteConfirmation(deleteProduct)
            },
            onUpdateClick = { updateProduct ->
                showProductSheet(updateProduct)
            }
        )
        binding.recyclerView.apply {
            adapter = productsAdapter
            layoutManager = LinearLayoutManager(context)
        }
    }

    private fun showProductSheet(productToUpdate: Products?) {
        val dialogBinding = SheetProductBinding.inflate(layoutInflater)

        val dialog = BottomSheetDialog(requireContext())
        dialog.setContentView(dialogBinding.root)

        if (productToUpdate != null) {
            dialogBinding.tvSheetTitle.text = "Update Product"
            dialogBinding.btnSave.text = "Update"
            dialogBinding.etName.setText(productToUpdate.productName)
            dialogBinding.etDescription.setText(productToUpdate.productDescription)
        } else {
            dialogBinding.tvSheetTitle.text = "Add Product"
            dialogBinding.btnSave.text = "Save"
        }

        // 3. Handle Save/Update Click
        dialogBinding.btnSave.setOnClickListener {
            val name = dialogBinding.etName.text.toString()
            val desc = dialogBinding.etDescription.text.toString()

            if (name.isBlank()) {
                dialogBinding.etName.error = "Name is required"
                return@setOnClickListener
            }

            if (productToUpdate == null) {
                // CREATE Logic
                val newProduct = Products(productName = name, productDescription = desc)
                viewModel.addProduct(newProduct)
            } else {
                // UPDATE Logic (Keep the same ID!)
                val updatedProduct = productToUpdate.copy(productName = name, productDescription = desc)
                viewModel.updateProduct(updatedProduct)
            }
            dialog.dismiss()
        }

        dialog.show()
    }

    private fun showDeleteConfirmation(product: Products) {
        AlertDialog.Builder(requireContext())
            .setTitle("Delete Product")
            .setMessage("Are you sure you want to delete ${product.productName}?")
            .setPositiveButton("Delete") { _, _ ->
                viewModel.deleteProduct(product)
            }
            .setNegativeButton("Cancel", null)
            .show()
    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }




}