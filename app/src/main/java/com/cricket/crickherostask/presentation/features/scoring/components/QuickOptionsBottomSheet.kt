package com.cricket.crickherostask.presentation.features.scoring.components

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.cricket.crickherostask.R
import com.cricket.crickherostask.databinding.LayoutQuickOptionsBottomSheetBinding
import com.cricket.crickherostask.presentation.features.scoring.adapter.QuickOptionsAdapter
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.cricket.crickherostask.presentation.features.scoring.adapter.QuickOption
import com.google.android.material.bottomsheet.BottomSheetDialog

class QuickOptionsBottomSheet : BottomSheetDialogFragment() {

    private var _binding: LayoutQuickOptionsBottomSheetBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = LayoutQuickOptionsBottomSheetBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setStyle(STYLE_NORMAL, R.style.TransparentBottomSheetDialog)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        (view.parent as? View)?.setBackgroundColor(Color.TRANSPARENT)
        
        setupRecyclerView()
    }

    override fun onStart() {
        super.onStart()
        val dialog = dialog as? BottomSheetDialog
        val bottomSheet = dialog?.findViewById<View>(com.google.android.material.R.id.design_bottom_sheet)
        bottomSheet?.let {
            it.setBackgroundColor(Color.TRANSPARENT)
            it.elevation = 0f
        }
    }

    private fun setupRecyclerView() {
        val options = listOf(
            QuickOption(R.drawable.ic_dropped_catch, getString(R.string.option_dropped_catch)),
            QuickOption(R.drawable.ic_runs_missed_saved, getString(R.string.option_runs_saved_missed)),
            QuickOption(R.drawable.ic_change_wicket_keeper, getString(R.string.option_change_keeper)),
            QuickOption(R.drawable.ic_set_intervals, getString(R.string.option_match_breaks)),
            QuickOption(R.drawable.ic_full_scorecard, getString(R.string.option_full_scorecard)),
            QuickOption(R.drawable.ic_setting_gray_20, getString(R.string.option_match_settings)),
            QuickOption(R.drawable.ic_change_scorer_menu, getString(R.string.option_change_scorer)),
            QuickOption(R.drawable.ic_change_playing_squad, getString(R.string.option_change_squad))
        )
        binding.rvQuickOptions.adapter = QuickOptionsAdapter(options) { dismiss() }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        const val TAG = "QuickOptionsBottomSheet"
        fun newInstance() = QuickOptionsBottomSheet()
    }
}
