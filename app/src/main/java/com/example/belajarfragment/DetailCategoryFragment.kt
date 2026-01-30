package com.example.belajarfragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.belajarfragment.databinding.FragmentDetailCategoryBinding

class DetailCategoryFragment : Fragment() {
    private var _binding: FragmentDetailCategoryBinding? = null
    private val binding get() = _binding!!
    var description: String? = null
    companion object {
        const val EXTRA_NAME = "extra_name"
        const val EXTRA_DESCRIPTION = "extra_description"
    }
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // Inisialisasi binding
        _binding = FragmentDetailCategoryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1. Prioritas ambil dari savedInstanceState (jika ada rotasi)
        if (savedInstanceState != null) {
            description = savedInstanceState.getString(EXTRA_DESCRIPTION)
        }

        // 2. Ambil data dari arguments
        arguments?.let {
            val categoryName = it.getString(EXTRA_NAME)
            binding.tvCategoryName.text = categoryName

            // Jika description masih null (belum terisi dari savedInstance),
            // coba ambil dari arguments (jika dikirim via bundle)
            if (description == null) {
                description = it.getString(EXTRA_DESCRIPTION)
            }
        }
        // 3. Set teks ke UI
        binding.tvCategoryDescription.text = description

        // 4. Aksi Tombol untuk memunculkan Dialog
        binding.btnShowDialog.setOnClickListener {
            val optionDialogFragment = OptionDialogFragment()

            val fragmentManager = childFragmentManager
            // Set listener untuk menerima data dari dialog
            optionDialogFragment.optionDialogListener =
                object : OptionDialogFragment.OnOptionDialogListener {
                    override fun onOptionChosen(text: String?) {
                        android.widget.Toast.makeText(
                            requireContext(),
                            text,
                            android.widget.Toast.LENGTH_SHORT
                        ).show()
                    }
                }

            optionDialogFragment.show(fragmentManager, OptionDialogFragment::class.java.simpleName)
        }
    }
    // Sangat penting untuk mencegah memory leak pada Fragment
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
    // Menyimpan state saat terjadi perubahan konfigurasi (seperti rotasi)
    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString(EXTRA_DESCRIPTION, description)
    }
}