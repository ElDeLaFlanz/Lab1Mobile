package com.example.lab1mobile.ui

import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.material.icons.filled.Person

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.lab1mobile.R
import com.example.lab1mobile.data.BusinessCardInfo
import com.example.lab1mobile.ui.components.ContactRow

@Composable
fun BusinessCardScreen(
    info: BusinessCardInfo,
    modifier: Modifier = Modifier
) {
    val screenPadding = dimensionResource(id = R.dimen.padding_screen)
    val blockPadding = dimensionResource(id = R.dimen.padding_block)
    val avatarSize = dimensionResource(id = R.dimen.avatar_size)
    val gapMedium = dimensionResource(id = R.dimen.gap_medium)

    Surface(
        modifier = modifier
            .fillMaxSize()
            .padding(WindowInsets.safeDrawing.asPaddingValues())
    ) {
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .padding(screenPadding)
        ) {
            val isLandscape = maxWidth > maxHeight
            val isTablet = maxWidth >= 600.dp

            if (isLandscape || isTablet) {
                Row(
                    modifier = Modifier.fillMaxSize(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(blockPadding)
                ) {
                    Column(
                        modifier = Modifier.weight(1f),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.android_logo),
                            contentDescription = stringResource(id = R.string.content_desc_logo),
                            modifier = Modifier
                                .size(avatarSize)
                                .clip(CircleShape),
                            contentScale = ContentScale.Crop
                        )
                        Spacer(modifier = Modifier.height(gapMedium))
                        Text(
                            text = info.fullName,
                            style = MaterialTheme.typography.headlineMedium,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(dimensionResource(id = R.dimen.gap_small)))
                        Text(
                            text = info.groupOrCourse,
                            style = MaterialTheme.typography.bodyMedium,
                            textAlign = TextAlign.Center
                        )
                    }
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(gapMedium)
                    ) {
                        ContactRow(
                            icon = Icons.Filled.Email,
                            label = stringResource(id = R.string.label_email),
                            value = info.email
                        )
                        ContactRow(
                            icon = Icons.Filled.Person,
                            label = stringResource(id = R.string.label_telegram),
                            value = info.telegram
                        )
                    }
                }
            } else {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(top = blockPadding)
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.android_logo),
                            contentDescription = stringResource(id = R.string.content_desc_logo),
                            modifier = Modifier
                                .size(avatarSize)
                                .clip(CircleShape),
                            contentScale = ContentScale.Crop
                        )
                        Spacer(modifier = Modifier.height(gapMedium))
                        Text(
                            text = info.fullName,
                            style = MaterialTheme.typography.headlineMedium,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(dimensionResource(id = R.dimen.gap_small)))
                        Text(
                            text = info.groupOrCourse,
                            style = MaterialTheme.typography.bodyMedium,
                            textAlign = TextAlign.Center
                        )
                    }

                    Column(
                        verticalArrangement = Arrangement.spacedBy(gapMedium),
                        modifier = Modifier.padding(bottom = blockPadding)
                    ) {
                        ContactRow(
                            icon = Icons.Filled.Email,
                            label = stringResource(id = R.string.label_email),
                            value = info.email
                        )
                        ContactRow(
                            icon = Icons.Filled.Person,
                            label = stringResource(id = R.string.label_telegram),
                            value = info.telegram
                        )
                    }
                }
            }
        }
    }
}