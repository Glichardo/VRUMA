package com.glichardo.vruma

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.glichardo.vruma.ui.theme.VRUMATheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            VRUMATheme {
                VRUMAApp()
            }
        }
    }
}