package com.sadiqteam.ridexpress.compunds

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp


@Composable
fun RidesText(string: String,
              fontSize: Int=18,
              color:Color = Color.White,
              textAlign:TextAlign = TextAlign.Start,
) {
    Text(string,
        fontSize = fontSize.sp,
        fontFamily = androidx.compose.ui.text.font.FontFamily.Default,
        textAlign = textAlign,
        color =color
    )
}