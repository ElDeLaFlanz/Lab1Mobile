package com.example.lab1mobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.ui.res.stringResource
import com.example.lab1mobile.data.BusinessCardInfo
import com.example.lab1mobile.ui.BusinessCardScreen
import com.example.lab1mobile.ui.theme.Lab1MobileTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Lab1MobileTheme {
                val info = BusinessCardInfo(
                    fullName = stringResource(id = R.string.full_name),
                    groupOrCourse = stringResource(id = R.string.group_or_course),
                    email = stringResource(id = R.string.contact_email),
                    telegram = stringResource(id = R.string.contact_telegram)
                )
                BusinessCardScreen(info = info)
            }
        }
    }
}