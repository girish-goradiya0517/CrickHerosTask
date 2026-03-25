package com.cricket.crickherostask.presentation.features.scoring

import android.graphics.Typeface
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.WindowCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.cricket.crickherostask.R
import com.cricket.crickherostask.databinding.ActivityScoringBinding
import com.cricket.crickherostask.databinding.ComponentBatsmenStatsBinding
import com.cricket.crickherostask.databinding.ComponentBowlerRecentBallsBinding
import com.cricket.crickherostask.databinding.ComponentScoreHeaderBinding
import com.cricket.crickherostask.databinding.ComponentScoringKeypadBinding
import com.cricket.crickherostask.databinding.LayoutKeypadButtonBinding
import com.cricket.crickherostask.presentation.features.scoring.adapter.Ball
import com.cricket.crickherostask.presentation.features.scoring.adapter.BallType
import com.cricket.crickherostask.presentation.features.scoring.adapter.RecentBallsAdapter
import com.cricket.crickherostask.presentation.features.scoring.components.QuickOptionsBottomSheet

class ScoringActivity : AppCompatActivity() {

    private lateinit var _binding: ActivityScoringBinding
    private val binding get() = _binding

    private lateinit var scoreHeaderBinding: ComponentScoreHeaderBinding
    private lateinit var batsmenStatsBinding: ComponentBatsmenStatsBinding
    private lateinit var bowlerRecentBallsBinding: ComponentBowlerRecentBallsBinding
    private lateinit var keypadBinding: ComponentScoringKeypadBinding
    private lateinit var recentBallsAdapter: RecentBallsAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        WindowCompat.setDecorFitsSystemWindows(window, false)

        _binding = ActivityScoringBinding.inflate(layoutInflater)
        setContentView(_binding.root)

        scoreHeaderBinding = binding.scoreHeader
        batsmenStatsBinding = binding.batsmenStats
        bowlerRecentBallsBinding = binding.bowlerRecentBalls
        keypadBinding = binding.keypad

        setupToolbar()
        setupScoreHeader()
        setupBatsmenStats()
        setupBowlerAndRecentBalls()
        setupKeypad()
        setupQuickOptions()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayShowTitleEnabled(false)

        binding.toolbar.setNavigationOnClickListener { finish() }
        binding.btnShare.setOnClickListener {
            Toast.makeText(this, getString(R.string.share), Toast.LENGTH_SHORT).show()
        }
        binding.btnSettings.setOnClickListener {
            Toast.makeText(this, getString(R.string.settings), Toast.LENGTH_SHORT).show()
        }
    }

    private fun setupScoreHeader() {
        scoreHeaderBinding.apply {
            tvScore.text = getString(R.string.sample_score)
            tvOvers.text = getString(R.string.sample_overs)
            tvRequireText.text = getString(R.string.require_text)
        }
    }

    private fun setupBatsmenStats() {
        batsmenStatsBinding.batsman1.apply {
            iconContainer.background.setTint(ContextCompat.getColor(this@ScoringActivity, R.color.gold_color))
            ivCricketIcon.setColorFilter(ContextCompat.getColor(this@ScoringActivity, R.color.darker_background))
            tvBatsmanName.text = getString(R.string.batsman_1)
            tvBatsmanName.setTextColor(ContextCompat.getColor(this@ScoringActivity, R.color.gold_color))
            tvBatsmanRuns.text = getString(R.string.batsman_1_score)
        }

        batsmenStatsBinding.batsman2.apply {
            iconContainer.background.setTint(ContextCompat.getColor(this@ScoringActivity, R.color.divider_color))
            ivCricketIcon.setColorFilter(ContextCompat.getColor(this@ScoringActivity, R.color.gray_text))
            tvBatsmanName.text = getString(R.string.batsman_2)
            tvBatsmanName.setTextColor(ContextCompat.getColor(this@ScoringActivity, R.color.light_text))
            tvBatsmanRuns.text = getString(R.string.batsman_2_score)
        }
    }

    private fun setupBowlerAndRecentBalls() {
        bowlerRecentBallsBinding.apply {
            tvBowlerName.text = getString(R.string.bowler_name)
            tvBowlerStats.text = getString(R.string.bowler_stats)
        }

        recentBallsAdapter = RecentBallsAdapter()
        bowlerRecentBallsBinding.rvRecentBalls.apply {
            adapter = recentBallsAdapter
            layoutManager = LinearLayoutManager(this@ScoringActivity, LinearLayoutManager.HORIZONTAL, false)
        }

        val balls = listOf(
            Ball(getString(R.string.key_1), BallType.NORMAL),
            Ball(getString(R.string.key_1), BallType.NORMAL),
            Ball(getString(R.string.key_0), BallType.WIDE, getString(R.string.ball_wide)),
            Ball(getString(R.string.key_0), BallType.NO_BALL, getString(R.string.ball_no_ball)),
            Ball(getString(R.string.key_4_val), BallType.FOUR),
            Ball(getString(R.string.key_1), BallType.LEG_BYE, getString(R.string.ball_leg_bye)),
            Ball(getString(R.string.ball_wicket), BallType.WICKET)
        )
        recentBallsAdapter.setBalls(balls)
    }

    private fun setupKeypad() {
        keypadBinding.apply {
            setupKeypadButton(btn0, getString(R.string.key_0))
            setupKeypadButton(btn1, getString(R.string.key_1))
            setupKeypadButton(btn2, getString(R.string.key_2))
            setupKeypadButton(btnUndo, getString(R.string.key_undo), textColor = R.color.undo_teal, isBold = true)
            setupKeypadButton(btn3, getString(R.string.key_3))
            setupKeypadButton(btn4, getString(R.string.key_4_val), subText = getString(R.string.key_four))
            setupKeypadButton(btn6, getString(R.string.key_6_val), subText = getString(R.string.key_six))
            setupKeypadButton(btn57, getString(R.string.key_5_7), textColor = R.color.label_gray)
            setupKeypadButton(btnOut, getString(R.string.key_out), textColor = R.color.out_red, isBold = true)
            setupKeypadButton(btnWd, getString(R.string.ball_wide), textColor = R.color.label_gray)
            setupKeypadButton(btnNb, getString(R.string.ball_no_ball), textColor = R.color.label_gray)
            setupKeypadButton(btnBye, getString(R.string.ball_bye), textColor = R.color.label_gray)
            setupKeypadButton(btnLb, getString(R.string.ball_leg_bye), textColor = R.color.label_gray)
        }
    }

    private fun setupKeypadButton(
        buttonBinding: LayoutKeypadButtonBinding,
        mainText: String,
        subText: String? = null,
        textColor: Int = R.color.number_gray,
        isBold: Boolean = false
    ) {
        buttonBinding.tvMainText.text = mainText
        buttonBinding.tvMainText.setTextColor(ContextCompat.getColor(this, textColor))
        if (isBold) {
            buttonBinding.tvMainText.setTypeface(null, Typeface.BOLD)
            buttonBinding.tvMainText.textSize = 16f
        } else {
            buttonBinding.tvMainText.textSize = 22f
        }

        if (subText != null) {
            buttonBinding.tvSubText.text = subText
            buttonBinding.tvSubText.visibility = View.VISIBLE
        } else {
            buttonBinding.tvSubText.visibility = View.GONE
        }

    }

    private fun setupQuickOptions() {
        keypadBinding.layoutQuickOptions.setOnClickListener {
            showQuickOptionsBottomSheet()
        }
    }

    private fun showQuickOptionsBottomSheet() {
        QuickOptionsBottomSheet.newInstance().show(supportFragmentManager, QuickOptionsBottomSheet.TAG)
    }
}
