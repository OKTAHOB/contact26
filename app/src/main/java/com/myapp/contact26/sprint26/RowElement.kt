package com.myapp.contact26.sprint26

import com.myapp.contact26.R
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun RowElement(leftText: String, rightText: String) {
    val labelStyle = TextStyle(
        fontStyle = FontStyle.Italic,
        textAlign = TextAlign.End
    )
    val verticalSpace = 7.dp
    val horizontalSpace = 10.dp
    
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = verticalSpace)
    ) {
        Text(
            style = labelStyle,
            text = leftText,
            modifier = Modifier
                .padding(horizontal = horizontalSpace)
                .weight(1f)
        )
        Text(
            modifier = Modifier.weight(1f),
            text = rightText
        )
    }
}