package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Call
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Language
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.OpenInNew
import androidx.compose.material.icons.outlined.Send
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.ExecutiveData
import com.example.ui.components.ExecutiveFooter
import com.example.ui.components.ExecutiveIntents
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.MonoSmallStyle
import com.example.ui.theme.OnElectricBlue
import kotlinx.coroutines.launch

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ConnectScreen(
    onNavigateHome: () -> Unit,
    onNavigateToCareer: () -> Unit,
    onNavigateToExpertise: () -> Unit,
    onNavigateToTestimonials: () -> Unit,
    onNavigateToConnect: () -> Unit,
    onShowSnackbar: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()

    var senderName by remember { mutableStateOf("") }
    var senderOrg by remember { mutableStateOf("") }
    var selectedTopic by remember { mutableStateOf(ExecutiveData.inquiryTopics.first()) }
    var messageBody by remember { mutableStateOf("") }

    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val isWide = maxWidth >= 720.dp
        val horizontalPadding = if (isWide) 28.dp else 16.dp

        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .testTag("connect_screen_list"),
            contentPadding = PaddingValues(
                start = horizontalPadding,
                end = horizontalPadding,
                top = 24.dp,
                bottom = 28.dp
            ),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // Header
            item(key = "connect_header") {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = stringResource(R.string.connect_eyebrow).uppercase(),
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = stringResource(R.string.connect_title),
                        style = MaterialTheme.typography.displayLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = stringResource(R.string.connect_subtitle),
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Direct Contact Cards
            item(key = "direct_contact_cards") {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    ContactActionRow(
                        icon = Icons.Outlined.Email,
                        label = "Direct Email",
                        value = ExecutiveData.CONTACT_EMAIL,
                        trailingIcon = Icons.Outlined.ContentCopy,
                        trailingDescription = stringResource(R.string.action_copy_email),
                        onClick = {
                            ExecutiveIntents.sendEmail(
                                context = context,
                                email = ExecutiveData.CONTACT_EMAIL,
                                subject = "Executive Inquiry — Jignesh Bhatt",
                                body = "Hello Jignesh,\n\n"
                            )
                        },
                        onTrailingClick = {
                            ExecutiveIntents.copyToClipboard(
                                context = context,
                                label = "Email",
                                value = ExecutiveData.CONTACT_EMAIL,
                                toastMessage = context.getString(R.string.email_copied)
                            )
                        },
                        testTag = "contact_email_row"
                    )

                    ContactActionRow(
                        icon = Icons.Outlined.Call,
                        label = "Direct Phone",
                        value = ExecutiveData.CONTACT_PHONE,
                        trailingIcon = Icons.Outlined.ContentCopy,
                        trailingDescription = "Copy phone number",
                        onClick = {
                            ExecutiveIntents.dialPhone(context, "+919987548641")
                        },
                        onTrailingClick = {
                            ExecutiveIntents.copyToClipboard(
                                context = context,
                                label = "Phone",
                                value = ExecutiveData.CONTACT_PHONE
                            )
                        },
                        testTag = "contact_phone_row"
                    )

                    ContactActionRow(
                        icon = Icons.Outlined.Language,
                        label = "Executive Website",
                        value = "jigneshbhatt.in",
                        trailingIcon = Icons.Outlined.OpenInNew,
                        trailingDescription = "Open website",
                        onClick = { ExecutiveIntents.openUrl(context, ExecutiveData.WEBSITE_URL) },
                        onTrailingClick = { ExecutiveIntents.openUrl(context, ExecutiveData.WEBSITE_URL) },
                        testTag = "contact_website_row"
                    )

                    ContactActionRow(
                        icon = Icons.Outlined.LocationOn,
                        label = "LinkedIn & Base",
                        value = "linkedin.com/in/bhattjignesh · ${ExecutiveData.CONTACT_LOCATION}",
                        trailingIcon = Icons.Outlined.OpenInNew,
                        trailingDescription = "Open LinkedIn profile",
                        onClick = { ExecutiveIntents.openUrl(context, ExecutiveData.LINKEDIN_URL) },
                        onTrailingClick = { ExecutiveIntents.openUrl(context, ExecutiveData.LINKEDIN_URL) },
                        testTag = "contact_linkedin_row"
                    )
                }
            }

            // Executive Inquiry Composer
            item(key = "inquiry_form") {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLowest,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                text = "Send an Executive Inquiry",
                                style = MaterialTheme.typography.headlineSmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "Compose your message below to open a pre-addressed email.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        val fieldColors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = MaterialTheme.colorScheme.primary,
                            unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant
                        )

                        OutlinedTextField(
                            value = senderName,
                            onValueChange = { senderName = it },
                            label = { Text(stringResource(R.string.inquiry_name_label)) },
                            singleLine = true,
                            colors = fieldColors,
                            shape = RoundedCornerShape(6.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("inquiry_name_input")
                        )

                        OutlinedTextField(
                            value = senderOrg,
                            onValueChange = { senderOrg = it },
                            label = { Text(stringResource(R.string.inquiry_org_label)) },
                            singleLine = true,
                            colors = fieldColors,
                            shape = RoundedCornerShape(6.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("inquiry_org_input")
                        )

                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(
                                text = stringResource(R.string.inquiry_topic_label),
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                ExecutiveData.inquiryTopics.forEach { topic ->
                                    val selected = selectedTopic == topic
                                    FilterChip(
                                        selected = selected,
                                        onClick = { selectedTopic = topic },
                                        label = {
                                            Text(
                                                text = topic,
                                                style = MaterialTheme.typography.labelSmall
                                            )
                                        },
                                        shape = CircleShape,
                                        border = null,
                                        colors = FilterChipDefaults.filterChipColors(
                                            containerColor = MaterialTheme.colorScheme.surfaceContainer,
                                            labelColor = MaterialTheme.colorScheme.onSurface,
                                            selectedContainerColor = ElectricBlue,
                                            selectedLabelColor = OnElectricBlue
                                        )
                                    )
                                }
                            }
                        }

                        OutlinedTextField(
                            value = messageBody,
                            onValueChange = { messageBody = it },
                            label = { Text(stringResource(R.string.inquiry_message_label)) },
                            minLines = 3,
                            maxLines = 6,
                            colors = fieldColors,
                            shape = RoundedCornerShape(6.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("inquiry_message_input")
                        )

                        Button(
                            onClick = {
                                if (senderName.isBlank()) {
                                    onShowSnackbar("Please enter your name before sending.")
                                    return@Button
                                }
                                val subject = "$selectedTopic — Inquiry from ${senderName.trim()}"
                                val body = buildString {
                                    append("Hello Jignesh,\n\n")
                                    if (messageBody.isNotBlank()) {
                                        append(messageBody.trim())
                                        append("\n\n")
                                    }
                                    append("Best regards,\n")
                                    append(senderName.trim())
                                    if (senderOrg.isNotBlank()) {
                                        append("\n")
                                        append(senderOrg.trim())
                                    }
                                }
                                onShowSnackbar(context.getString(R.string.inquiry_ready))
                                ExecutiveIntents.sendEmail(
                                    context = context,
                                    email = ExecutiveData.CONTACT_EMAIL,
                                    subject = subject,
                                    body = body
                                )
                            },
                            shape = RoundedCornerShape(6.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = ElectricBlue,
                                contentColor = OnElectricBlue
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("inquiry_submit_button")
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Send,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(Modifier.width(8.dp))
                            Text(
                                text = stringResource(R.string.inquiry_submit),
                                style = MaterialTheme.typography.labelLarge
                            )
                        }
                    }
                }
            }

            item(key = "connect_footer") {
                ExecutiveFooter(
                    onNavigateHome = onNavigateHome,
                    onNavigateCareer = onNavigateToCareer,
                    onNavigateExpertise = onNavigateToExpertise,
                    onNavigateTestimonials = onNavigateToTestimonials,
                    onOpenInquiry = onNavigateToConnect,
                    onBackToTop = {
                        coroutineScope.launch { listState.animateScrollToItem(0) }
                    }
                )
            }
        }
    }
}

@Composable
private fun ContactActionRow(
    icon: ImageVector,
    label: String,
    value: String,
    trailingIcon: ImageVector,
    trailingDescription: String,
    onClick: () -> Unit,
    onTrailingClick: () -> Unit,
    testTag: String
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .clickable(onClick = onClick)
            .testTag(testTag),
        shape = RoundedCornerShape(8.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, top = 10.dp, bottom = 10.dp, end = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(22.dp)
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = value,
                    style = MonoSmallStyle,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
            IconButton(onClick = onTrailingClick) {
                Icon(
                    imageVector = trailingIcon,
                    contentDescription = trailingDescription,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}
