package com.example.lab3_martin.ui.showcase

import android.os.Build
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.lab3_martin.ui.components.KitButton
import com.example.lab3_martin.ui.components.KitButtonStyle
import com.example.lab3_martin.ui.components.KitCard
import com.example.lab3_martin.ui.components.KitSearchBar
import com.example.lab3_martin.ui.components.KitTextField
import com.example.lab3_martin.ui.components.Status
import com.example.lab3_martin.ui.components.StatusChip
import com.example.lab3_martin.ui.theme.AppTheme
import com.example.lab3_martin.ui.theme.ThemePreviews

@Composable
fun ComponentShowcaseScreen(
    useDynamic: Boolean,
    onDynamicChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    val dynamicSupported = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S

    var name by rememberSaveable { mutableStateOf("") }
    var status by rememberSaveable { mutableStateOf(Status.Pending) }
    var expanded by rememberSaveable { mutableStateOf(false) }
    var searchQuery by rememberSaveable { mutableStateOf("") }

    Scaffold(modifier = modifier) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Component Kit",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.padding(vertical = 4.dp)
            ) {
                Text(
                    text = "Dynamic color",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.weight(1f)
                )
                Switch(
                    checked = useDynamic && dynamicSupported,
                    onCheckedChange = onDynamicChange,
                    enabled = dynamicSupported
                )
            }

            KitTextField(
                value = name,
                onValueChange = { name = it },
                label = "Your name",
                errorMessage = if (name.length > 20) "Maximum 20 characters" else null,
                leadingIcon = Icons.Default.Person
            )

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                KitButton(
                    text = "Next status",
                    onClick = {
                        status = Status.entries[(status.ordinal + 1) % Status.entries.size]
                    }
                )
                KitButton(
                    text = "Reset",
                    onClick = { status = Status.Pending },
                    style = KitButtonStyle.Outlined
                )
            }

            KitCard(
                title = "Lab 2-D",
                subtitle = "Tap to see details",
                expanded = expanded,
                onExpandedChange = { expanded = it },
                trailing = { StatusChip(status = status) }
            ) {
                Text(
                    text = "Hello, ${name.ifBlank { "student" }}! This card reads only from MaterialTheme.",
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            KitSearchBar(
                query = searchQuery,
                onQueryChange = { searchQuery = it },
                placeholder = "Search components..."
            )

            if (searchQuery.isNotBlank()) {
                Text(
                    text = "Searching for: \"$searchQuery\"",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.secondary
                )
            }
        }
    }
}

@ThemePreviews
@Composable
private fun ComponentShowcaseScreenPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            ComponentShowcaseScreen(
                useDynamic = false,
                onDynamicChange = {}
            )
        }
    }
}
