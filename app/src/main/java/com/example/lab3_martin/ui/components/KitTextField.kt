package com.example.lab3_martin.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.example.lab3_martin.ui.theme.AppTheme
import com.example.lab3_martin.ui.theme.ThemePreviews

@Composable
fun KitTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    errorMessage: String? = null,
    leadingIcon: ImageVector? = null
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        leadingIcon = leadingIcon?.let { icon ->
            { Icon(imageVector = icon, contentDescription = null) }
        },
        isError = errorMessage != null,
        supportingText = errorMessage?.let { msg ->
            { Text(msg) }
        },
        singleLine = true,
        shape = MaterialTheme.shapes.small,
        modifier = modifier.fillMaxWidth()
    )
}

@ThemePreviews
@Composable
private fun KitTextFieldPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Column(modifier = Modifier.padding(16.dp)) {
                KitTextField(
                    value = "Juan",
                    onValueChange = {},
                    label = "Your name",
                    leadingIcon = Icons.Default.Person
                )
                KitTextField(
                    value = "This text is too long for the field limit",
                    onValueChange = {},
                    label = "Your name",
                    errorMessage = "Maximum 20 characters",
                    leadingIcon = Icons.Default.Person
                )
            }
        }
    }
}
