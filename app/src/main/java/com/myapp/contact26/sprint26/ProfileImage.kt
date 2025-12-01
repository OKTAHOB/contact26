package com.myapp.contact26.sprint26

import com.myapp.contact26.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import coil3.compose.AsyncImage

@Composable
fun ProfileImage(contact: Contact) {
    val imagePadding = dimensionResource(R.dimen.padding)
    val imageSize = dimensionResource(R.dimen.profile_image_size)
    val imageModifier = Modifier
        .size(imageSize)
        .padding(all = imagePadding)

    contact.imageRes?.let { imageResource ->
        AsyncImage(
            contentDescription = "",
            model = imageResource,
            modifier = imageModifier
        )
    } ?: run {
        Box(
            contentAlignment = Alignment.Center,
            modifier = imageModifier
        ) {
            Image(contentDescription = "null", painter = painterResource(R.drawable.circle))
            Text(text = getUserInitials(contact))
        }
    }
}

private fun getUserInitials(contact: Contact): String {
    val firstInitial = contact.name.firstOrNull() ?: ""
    val lastInitial = contact.familyName.firstOrNull() ?: ""
    return "$firstInitial$lastInitial"
}