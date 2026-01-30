package com.example.belajarfragment

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.DialogFragment
import com.example.belajarfragment.databinding.FragmentOptionDialogBinding

class OptionDialogFragment : DialogFragment() {

    private var _binding: FragmentOptionDialogBinding? = null
    private val binding get() = _binding!!

    // Interface untuk mengirim data kembali ke DetailCategoryFragment
    var optionDialogListener: OnOptionDialogListener? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentOptionDialogBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnChoose.setOnClickListener {
            val checkedRadioButtonId = binding.rgOptions.checkedRadioButtonId
            if (checkedRadioButtonId != -1) {
                var coach: String? = when (checkedRadioButtonId) {
                    R.id.rb_saf -> binding.rbSaf.text.toString()
                    R.id.rb_mou -> binding.rbMou.text.toString()
                    R.id.rb_lvg -> binding.rbLvg.text.toString()
                    R.id.rb_moyes -> binding.rbMoyes.text.toString()
                    else -> null
                }
                optionDialogListener?.onOptionChosen(coach)
                dialog?.dismiss()
            }
        }

        binding.btnClose.setOnClickListener {
            dialog?.cancel()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    interface OnOptionDialogListener {
        fun onOptionChosen(text: String?)
    }
}