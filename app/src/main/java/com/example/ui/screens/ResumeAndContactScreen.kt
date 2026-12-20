package com.example.ui.screens

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas as AndroidCanvas
import android.graphics.Color as AndroidColor
import android.graphics.pdf.PdfRenderer
import android.os.ParcelFileDescriptor
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.ProfileInfo
import com.example.ui.components.GlassBentoCard
import com.example.ui.components.ModernSectionTitle
import java.io.File
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

private const val RESUME_ASSET_NAME = "resume_murali_reddy.pdf"
private const val SHARED_RESUME_FILENAME = "Alupana_Murali_Reddy_Resume.pdf"

fun ensureCachedResumePdf(context: Context): File {
    val sharedDir = File(context.cacheDir, "shared").apply { mkdirs() }
    val outFile = File(sharedDir, SHARED_RESUME_FILENAME)
    if (!outFile.exists() || outFile.length() == 0L) {
        context.assets.open(RESUME_ASSET_NAME).use { input ->
            outFile.outputStream().use { output ->
                input.copyTo(output)
            }
        }
    }
    return outFile
}

private suspend fun renderResumePage(context: Context, pageIndex: Int): Bitmap? =
    withContext(Dispatchers.IO) {
        runCatching {
            val pdfFile = ensureCachedResumePdf(context)
            ParcelFileDescriptor.open(pdfFile, ParcelFileDescriptor.MODE_READ_ONLY).use { pfd ->
                PdfRenderer(pfd).use { renderer ->
                    if (pageIndex !in 0 until renderer.pageCount) return@withContext null
                    renderer.openPage(pageIndex).use { page ->
                        val scale = 2
                        val width = (page.width * scale).coerceAtLeast(1)
                        val height = (page.height * scale).coerceAtLeast(1)
                        val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
                        val canvas = AndroidCanvas(bitmap)
                        canvas.drawColor(AndroidColor.WHITE)
                        page.render(bitmap, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)
                        bitmap
                    }
                }
            }
        }.getOrNull()
    }

private suspend fun getResumePageCount(context: Context): Int = withContext(Dispatchers.IO) {
    runCatching {
        val pdfFile = ensureCachedResumePdf(context)
        ParcelFileDescriptor.open(pdfFile, ParcelFileDescriptor.MODE_READ_ONLY).use { pfd ->
            PdfRenderer(pfd).use { it.pageCount }
        }
    }.getOrDefault(0)
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ResumeAndContactScreen(
    profile: ProfileInfo,
    onCallClick: () -> Unit,
    onEmailClick: () -> Unit,
    onCopyText: (label: String, value: String) -> Unit,
    onSharePdfClick: (File) -> Unit,
    onShareSummaryClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    var pageCount by remember { mutableIntStateOf(0) }
    var selectedPage by remember { mutableIntStateOf(0) }
    var renderedBitmap by remember { mutableStateOf<Bitmap?>(null) }
    var isLoadingPage by remember { mutableStateOf(true) }

    LaunchedEffect(Unit) {
        pageCount = getResumePageCount(context)
    }

    LaunchedEffect(selectedPage, pageCount) {
        if (pageCount > 0) {
            isLoadingPage = true
            renderedBitmap = renderResumePage(context, selectedPage)
            isLoadingPage = false
        } else {
            isLoadingPage = false
        }
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter,
    ) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 920.dp)
                .fillMaxSize(),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 112.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    ModernSectionTitle(
                        tag = "Connect",
                        title = "Direct Channels",
                    )
                    GlassBentoCard(accentBorder = MaterialTheme.colorScheme.primary.copy(alpha = 0.4f)) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            ContactActionRow(
                                icon = Icons.Default.Phone,
                                label = "Phone",
                                value = profile.phone,
                                onPrimaryClick = onCallClick,
                                onCopyClick = { onCopyText("Phone", profile.phone) },
                                primaryTestTag = "contact_call_button",
                                copyTestTag = "copy_phone_button",
                            )
                            ContactActionRow(
                                icon = Icons.Default.Email,
                                label = "Email",
                                value = profile.email,
                                onPrimaryClick = onEmailClick,
                                onCopyClick = { onCopyText("Email", profile.email) },
                                primaryTestTag = "contact_email_button",
                                copyTestTag = "copy_email_button",
                            )
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Default.LocationOn,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(16.dp),
                                )
                                Text(
                                    text = profile.location,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }

                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp),
                            ) {
                                Button(
                                    onClick = {
                                        val file = ensureCachedResumePdf(context)
                                        onSharePdfClick(file)
                                    },
                                    shape = CircleShape,
                                    modifier = Modifier.testTag("share_resume_pdf_button"),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = MaterialTheme.colorScheme.primary,
                                        contentColor = MaterialTheme.colorScheme.onPrimary,
                                    ),
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.PictureAsPdf,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp),
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(stringResource(R.string.share_pdf_action))
                                }

                                OutlinedButton(
                                    onClick = onShareSummaryClick,
                                    shape = CircleShape,
                                    modifier = Modifier.testTag("share_summary_button"),
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Share,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp),
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("Share Brief")
                                }
                            }
                        }
                    }
                }
            }

            item {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    ModernSectionTitle(
                        tag = "Document",
                        title = "Resume PDF",
                        trailingBadge = if (pageCount > 0) "$pageCount PAGES" else null,
                    )

                    if (pageCount > 1) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            for (i in 0 until pageCount) {
                                FilterChip(
                                    selected = selectedPage == i,
                                    onClick = { selectedPage = i },
                                    label = { Text("Page ${i + 1}") },
                                    shape = CircleShape,
                                    modifier = Modifier.testTag("resume_page_${i + 1}_chip"),
                                )
                            }
                        }
                    }

                    GlassBentoCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("resume_pdf_preview_card"),
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            contentAlignment = Alignment.Center,
                        ) {
                            val bmp = renderedBitmap
                            when {
                                isLoadingPage -> {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(320.dp),
                                        contentAlignment = Alignment.Center,
                                    ) {
                                        CircularProgressIndicator()
                                    }
                                }
                                bmp != null -> {
                                    Image(
                                        bitmap = bmp.asImageBitmap(),
                                        contentDescription = "Alupana Murali Reddy Resume Page ${selectedPage + 1}",
                                        contentScale = ContentScale.FillWidth,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .aspectRatio(bmp.width.toFloat() / bmp.height.toFloat())
                                            .clip(RoundedCornerShape(14.dp)),
                                    )
                                }
                                else -> {
                                    Text(
                                        text = "Resume preview unavailable on this device.",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.padding(24.dp),
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ContactActionRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    value: String,
    onPrimaryClick: () -> Unit,
    onCopyClick: () -> Unit,
    primaryTestTag: String,
    copyTestTag: String,
) {
    Surface(
        onClick = onPrimaryClick,
        modifier = Modifier
            .fillMaxWidth()
            .testTag(primaryTestTag),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surfaceContainerHigh,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
    ) {
        Row(
            modifier = Modifier.padding(start = 14.dp, end = 4.dp, top = 6.dp, bottom = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(18.dp),
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Text(
                    text = value,
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }
            IconButton(
                onClick = onCopyClick,
                modifier = Modifier.testTag(copyTestTag),
            ) {
                Icon(
                    imageVector = Icons.Default.ContentCopy,
                    contentDescription = "Copy $label",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(18.dp),
                )
            }
        }
    }
}
