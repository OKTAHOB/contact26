package com.myapp.contact26.sprint26

import com.myapp.contact26.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun ContactDetails(contact: Contact) {
    val fullName = buildString {
        append(contact.name)
        contact.surname?.let { append("  $it") }
    }
    
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxSize()
    ) {
        ProfileImage(contact)
        
        Text(text = fullName)
        
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(text = contact.familyName)
            contact.isFavorite.takeIf { it }?.let {
                Image(
                    contentDescription = "",
                    painter = painterResource(android.R.drawable.star_big_on)
                )
            }
        }
        
        Spacer(modifier = Modifier.height(10.dp))
        
        val phoneLabel = stringResource(R.string.phone)
        val addressLabel = stringResource(R.string.address)
        val emailLabel = stringResource(R.string.email)
        
        RowElement(rightText = contact.phone, leftText = phoneLabel)
        RowElement(rightText = contact.address, leftText = addressLabel)
        contact.email?.let { emailValue ->
            RowElement(rightText = emailValue, leftText = emailLabel)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ContactDetailsPreviewWithPhoto() {
    ContactDetails(contact = contact2)
}

@Preview(showBackground = true)
@Composable
fun ContactDetailsPreviewWithInitials() {
    ContactDetails(contact = contact1)
}