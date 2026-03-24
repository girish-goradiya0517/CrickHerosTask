package com.cricket.crickherostask.presentation.features.scoring.components

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.SportsVolleyball
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cricket.crickherostask.ui.theme.DarkGrayBall
import com.cricket.crickherostask.ui.theme.FourOrange
import com.cricket.crickherostask.ui.theme.GreenTeal
import com.cricket.crickherostask.ui.theme.RecentBallsBg
import com.cricket.crickherostask.ui.theme.TextGray
import com.cricket.crickherostask.ui.theme.WicketRed
import com.cricket.crickherostask.ui.theme.WideTan
import com.cricket.crickherostask.R


@Composable
fun BowlerAndRecentBalls() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(RecentBallsBg)
            .padding(vertical = 12.dp)
    ) {
        // --- Bowler Info Row ---
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.SportsVolleyball,
                    contentDescription = null,
                    tint = TextGray,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Deep Tekchandani",
                    color = Color.White.copy(alpha = 0.9f),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )
                Spacer(modifier = Modifier.width(6.dp))
                Icon(
                    painter = painterResource(id = R.drawable.ic_wicket),
                    contentDescription = null,
                    tint = GreenTeal,
                    modifier = Modifier.size(18.dp)
                )
            }
            Text(
                text = "0.5-0-8-1",
                color = TextGray,
                fontSize = 13.sp,
                letterSpacing = 0.5.sp
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // --- Recent Balls Row ---
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 14.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.Top // Align tops so circles stay in line
        ) {
            RecentBallCircle("1", type = BallType.NORMAL)
            RecentBallCircle("1", type = BallType.NORMAL)
            RecentBallCircle("0", subText = "WD", type = BallType.WIDE)
            RecentBallCircle("0", subText = "NB", type = BallType.NO_BALL)
            RecentBallCircle("4", type = BallType.FOUR)
            RecentBallCircle("1", subText = "LB", type = BallType.LEG_BYE)
            RecentBallCircle("BWL", type = BallType.WICKET)
        }
    }
}

enum class BallType { NORMAL, WIDE, NO_BALL, FOUR, LEG_BYE, WICKET }

@Composable
fun RecentBallCircle(
    text: String,
    subText: String? = null,
    type: BallType
) {
    val bgColor = when (type) {
        BallType.NORMAL -> Color.White
        BallType.WIDE -> WideTan
        BallType.NO_BALL, BallType.LEG_BYE -> DarkGrayBall
        BallType.FOUR -> FourOrange
        BallType.WICKET -> WicketRed
    }

    val textColor = when (type) {
        BallType.NORMAL, BallType.WIDE -> Color.Black
        else -> Color.White
    }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.width(IntrinsicSize.Min)
    ) {
        Box(
            modifier = Modifier
                .size(42.dp)
                .clip(CircleShape)
                .background(bgColor),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = text,
                color = textColor,
                fontSize = if (text.length > 2) 10.sp else 15.sp,
                fontWeight = FontWeight.Bold
            )
        }

        // Use a Box with a fixed height for subtext to prevent circle misalignment
        Box(modifier = Modifier.height(20.dp), contentAlignment = Alignment.BottomCenter) {
            if (subText != null) {
                Text(
                    text = subText,
                    color = TextGray,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }
    }
}

@Preview
@Composable
fun PreviewBowlerRecent() {
    Box(Modifier.fillMaxWidth().background(Color.Black)) {
        BowlerAndRecentBalls()
    }
}