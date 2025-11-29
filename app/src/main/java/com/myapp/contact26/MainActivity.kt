package com.myapp.contact26

import com.myapp.contact26.sprint26.ContactDetails
import com.myapp.contact26.sprint26.contact1
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ContactDetails(contact1)
        }
    }
}
