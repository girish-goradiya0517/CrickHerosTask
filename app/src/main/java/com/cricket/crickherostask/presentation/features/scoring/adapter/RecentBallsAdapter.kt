package com.cricket.crickherostask.presentation.features.scoring.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.cricket.crickherostask.R
import com.cricket.crickherostask.databinding.ItemRecentBallBinding



enum class BallType { NORMAL, WIDE, NO_BALL, FOUR, LEG_BYE, WICKET }
data class Ball(val text: String, val type: BallType, val subText: String? = null)

 class RecentBallsAdapter : RecyclerView.Adapter<RecentBallsAdapter.BallViewHolder>() {
    private var balls = listOf<Ball>()

    fun setBalls(newBalls: List<Ball>) {
        this.balls = newBalls
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BallViewHolder {
        val binding = ItemRecentBallBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return BallViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BallViewHolder, position: Int) {
        val ball = balls[position]
        holder.binding.tvBallText.text = ball.text
        holder.binding.tvBallSubtext.text = ball.subText ?: ""
        holder.binding.tvBallSubtext.visibility = if (ball.subText != null) View.VISIBLE else View.INVISIBLE

        val context = holder.itemView.context
        val (bgColor, textColor) = when (ball.type) {
            BallType.NORMAL -> R.color.white to R.color.black
            BallType.WIDE -> R.color.wide_tan to R.color.black
            BallType.NO_BALL, BallType.LEG_BYE -> R.color.dark_gray_ball to R.color.white
            BallType.FOUR -> R.color.four_orange to R.color.white
            BallType.WICKET -> R.color.wicket_red to R.color.white
        }

        holder.binding.ballCircle.background.setTint(ContextCompat.getColor(context, bgColor))
        holder.binding.tvBallText.setTextColor(ContextCompat.getColor(context, textColor))
    }

    override fun getItemCount(): Int = balls.size

    inner class BallViewHolder(val binding: ItemRecentBallBinding) : RecyclerView.ViewHolder(binding.root)
}