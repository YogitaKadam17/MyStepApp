package com.self.mysteps.ui.screens


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.self.mysteps.R


@Composable
fun Layout_Toolbar(
    startIcon: Int?, title: String, endIcon: Int?

) {

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp)
            .padding(10.dp),
        contentAlignment = Alignment.Center,

        ) {

        Text(
            text = title,
            color = colorResource(id = R.color.toolbar_title_color),
            fontSize = 22.sp,
            fontFamily = FontFamily(Font(R.font.font_inter_bold))
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            if (startIcon != null) {
                Image(
                    painter = painterResource(id = startIcon),
                    contentDescription = "Start Icon",
                    modifier = Modifier.size(20.dp)
                )
            }

            if (endIcon != null) {
                Image(
                    painter = painterResource(id = endIcon ),
                    contentDescription = "End Icon",
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }

}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun LayoutToolbarPreview() {
    Layout_Toolbar(
        startIcon = R.drawable.ic_bell,   // replace with your drawable
        title = "My Steps", endIcon = R.drawable.ic_settings  // replace with your drawable
    )
}