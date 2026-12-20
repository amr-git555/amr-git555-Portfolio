package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.ArrowOutward
import androidx.compose.material.icons.filled.Biotech
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedIconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.ExperienceItem
import com.example.model.ProfileInfo
import com.example.model.ProjectItem
import com.example.model.ProjectSimulatorType
import com.example.model.SkillCategory
import com.example.ui.components.GlassBentoCard
import com.example.ui.components.LivePulsePill
import com.example.ui.components.ModernSectionTitle

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun OverviewScreen(
    profile: ProfileInfo,
    experiences: List<ExperienceItem>,
    projects: List<ProjectItem>,
    skillCategories: List<SkillCategory>,
    onOpenProjectLab: (String) -> Unit,
    onNavigateToLabs: () -> Unit,
    onNavigateToResume: () -> Unit,
    onEmailClick: () -> Unit,
    onCallClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val primary = MaterialTheme.colorScheme.primary
    val secondary = MaterialTheme.colorScheme.secondary
    val tertiary = MaterialTheme.colorScheme.tertiary

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter,
    ) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 920.dp)
                .fillMaxSize(),
            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                top = 8.dp,
                bottom = 112.dp,
            ),
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            // 1. Immersive 3D Hardware Glass Hero Card
            item {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("hero_profile_card"),
                    shape = RoundedCornerShape(28.dp),
                    color = Color(0xFF0B0B10),
                    border = BorderStroke(
                        width = 1.dp,
                        brush = Brush.linearGradient(
                            colors = listOf(
                                primary.copy(alpha = 0.55f),
                                Color.White.copy(alpha = 0.14f),
                                secondary.copy(alpha = 0.45f),
                            ),
                        ),
                    ),
                ) {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        // Generated 3D Frosted Silicon Wafer Render
                        Image(
                            painter = painterResource(id = R.drawable.img_hero_silicon_1797760317536),
                            contentDescription = "3D frosted glass silicon wafer artwork",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.matchParentSize(),
                        )

                        // Sleek directional dark scrim for razor-sharp contrast
                        Box(
                            modifier = Modifier
                                .matchParentSize()
                                .background(
                                    Brush.horizontalGradient(
                                        colorStops = arrayOf(
                                            0.0f to Color(0xEB09090B),
                                            0.55f to Color(0xC209090B),
                                            1.0f to Color(0x3809090B),
                                        ),
                                    ),
                                ),
                        )
                        Box(
                            modifier = Modifier
                                .matchParentSize()
                                .background(
                                    Brush.verticalGradient(
                                        colors = listOf(
                                            Color.Transparent,
                                            Color(0xD809090B),
                                        ),
                                    ),
                                ),
                        )

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(22.dp),
                            verticalArrangement = Arrangement.spacedBy(16.dp),
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                LivePulsePill(text = "OPEN FOR 2026 ROLES")
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.LocationOn,
                                        contentDescription = null,
                                        tint = Color(0xFFA1A1AA),
                                        modifier = Modifier.size(14.dp),
                                    )
                                    Text(
                                        text = "India",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Color(0xFFD4D4D8),
                                    )
                                }
                            }

                            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text(
                                    text = "Alupana\nMurali Reddy",
                                    style = MaterialTheme.typography.displayMedium,
                                    color = Color(0xFFF8FAFC),
                                )
                                Text(
                                    text = "VLSI • RTL Design • Embedded Systems",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = Color(0xFF2EF2B8),
                                )
                                Text(
                                    text = "ECE undergrad designing analog/digital ICs, Verilog datapaths, and autonomous hardware.",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color(0xFFD4D4D8),
                                    modifier = Modifier.widthIn(max = 310.dp),
                                )
                            }

                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp),
                            ) {
                                Button(
                                    onClick = onNavigateToLabs,
                                    modifier = Modifier.testTag("explore_labs_button"),
                                    shape = CircleShape,
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = Color(0xFF2EF2B8),
                                        contentColor = Color(0xFF02261C),
                                    ),
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Bolt,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp),
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("Explore Labs")
                                }

                                OutlinedButton(
                                    onClick = onNavigateToResume,
                                    modifier = Modifier.testTag("view_resume_button"),
                                    shape = CircleShape,
                                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.28f)),
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Description,
                                        contentDescription = null,
                                        tint = Color(0xFFF8FAFC),
                                        modifier = Modifier.size(16.dp),
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = "Resume",
                                        color = Color(0xFFF8FAFC),
                                    )
                                }

                                OutlinedIconButton(
                                    onClick = onEmailClick,
                                    modifier = Modifier.testTag("quick_email_button"),
                                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.25f)),
                                    colors = IconButtonDefaults.outlinedIconButtonColors(
                                        containerColor = Color.White.copy(alpha = 0.08f),
                                        contentColor = Color(0xFFF8FAFC),
                                    ),
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Email,
                                        contentDescription = stringResource(R.string.email_action),
                                        modifier = Modifier.size(18.dp),
                                    )
                                }

                                OutlinedIconButton(
                                    onClick = onCallClick,
                                    modifier = Modifier.testTag("quick_call_button"),
                                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.25f)),
                                    colors = IconButtonDefaults.outlinedIconButtonColors(
                                        containerColor = Color.White.copy(alpha = 0.08f),
                                        contentColor = Color(0xFFF8FAFC),
                                    ),
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Phone,
                                        contentDescription = stringResource(R.string.call_action),
                                        modifier = Modifier.size(18.dp),
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // 2. Asymmetric Bento Stats & Credentials Grid
            item {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        GlassBentoCard(
                            modifier = Modifier.weight(1f),
                            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                            accentBorder = primary.copy(alpha = 0.55f),
                        ) {
                            Column(
                                modifier = Modifier.padding(18.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                Text(
                                    text = "B.TECH CGPA",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = primary,
                                )
                                Text(
                                    text = "8.87",
                                    style = MaterialTheme.typography.displaySmall,
                                    color = MaterialTheme.colorScheme.onBackground,
                                )
                                Text(
                                    text = "out of 10.0 • ECE",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        }

                        GlassBentoCard(
                            modifier = Modifier.weight(1f),
                            containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.45f),
                            accentBorder = tertiary.copy(alpha = 0.55f),
                        ) {
                            Column(
                                modifier = Modifier.padding(18.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Verified,
                                        contentDescription = null,
                                        tint = tertiary,
                                        modifier = Modifier.size(14.dp),
                                    )
                                    Text(
                                        text = "NATIONAL",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = tertiary,
                                    )
                                }
                                Text(
                                    text = "GATE '26",
                                    style = MaterialTheme.typography.displaySmall,
                                    color = MaterialTheme.colorScheme.onBackground,
                                )
                                Text(
                                    text = "Qualified • ECE",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        }
                    }

                    // Full-width IIT Bhubaneswar Research Intern Bento Tile
                    val internship = experiences.firstOrNull()
                    if (internship != null) {
                        GlassBentoCard(
                            accentBorder = secondary.copy(alpha = 0.55f),
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(18.dp),
                                horizontalArrangement = Arrangement.spacedBy(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(16.dp),
                                    color = MaterialTheme.colorScheme.secondaryContainer,
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Biotech,
                                        contentDescription = null,
                                        tint = secondary,
                                        modifier = Modifier
                                            .padding(12.dp)
                                            .size(22.dp),
                                    )
                                }
                                Column(
                                    modifier = Modifier.weight(1f),
                                    verticalArrangement = Arrangement.spacedBy(2.dp),
                                ) {
                                    Text(
                                        text = "RESEARCH INTERN • ${internship.duration.uppercase()}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = secondary,
                                    )
                                    Text(
                                        text = "IIT Bhubaneswar",
                                        style = MaterialTheme.typography.titleLarge,
                                        color = MaterialTheme.colorScheme.onSurface,
                                    )
                                    Text(
                                        text = "Analog & Digital IC Design • Prof. V. S. Pasupureddi",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                }
                            }
                        }
                    }

                    // Split micro-bento
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        GlassBentoCard(modifier = Modifier.weight(1f)) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Groups,
                                    contentDescription = null,
                                    tint = secondary,
                                    modifier = Modifier.size(18.dp),
                                )
                                Column {
                                    Text(
                                        text = "IEEE Treasurer",
                                        style = MaterialTheme.typography.titleSmall,
                                        color = MaterialTheme.colorScheme.onSurface,
                                    )
                                    Text(
                                        text = "SPS • 2024–Now",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                }
                            }
                        }

                        GlassBentoCard(modifier = Modifier.weight(1f)) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Text(
                                    text = "92.5% Topper",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = primary,
                                )
                                Text(
                                    text = "Intermediate MPC",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        }
                    }
                }
            }

            // 3. Featured Interactive Hardware Builds with 3D Studio Renders
            item {
                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    ModernSectionTitle(
                        tag = "Hardware Showcase",
                        title = "Interactive Builds",
                        trailingBadge = "2 SIMULATORS",
                    )

                    LazyRow(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                        items(projects) { project ->
                            val imageRes = if (project.simulatorType == ProjectSimulatorType.ALU_4BIT) {
                                R.drawable.img_project_alu_1797760317996
                            } else {
                                R.drawable.img_project_robotics_1797760316641
                            }

                            GlassBentoCard(
                                modifier = Modifier
                                    .width(292.dp)
                                    .testTag("overview_project_${project.id}"),
                                onClick = { onOpenProjectLab(project.id) },
                                accentBorder = primary.copy(alpha = 0.35f),
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(164.dp)
                                        .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)),
                                ) {
                                    Image(
                                        painter = painterResource(id = imageRes),
                                        contentDescription = project.title,
                                        contentScale = ContentScale.Crop,
                                        modifier = Modifier.fillMaxSize(),
                                    )
                                    Box(
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .background(
                                                Brush.verticalGradient(
                                                    colors = listOf(
                                                        Color.Transparent,
                                                        Color(0xB809090B),
                                                    ),
                                                ),
                                            ),
                                    )
                                    Surface(
                                        modifier = Modifier
                                            .align(Alignment.TopStart)
                                            .padding(12.dp),
                                        shape = CircleShape,
                                        color = Color(0xCC09090B),
                                        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.16f)),
                                    ) {
                                        Text(
                                            text = project.year,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = Color(0xFF2EF2B8),
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                        )
                                    }
                                    Surface(
                                        modifier = Modifier
                                            .align(Alignment.TopEnd)
                                            .padding(12.dp),
                                        shape = CircleShape,
                                        color = Color(0xCC2EF2B8),
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.ArrowOutward,
                                            contentDescription = "Open simulator",
                                            tint = Color(0xFF02261C),
                                            modifier = Modifier
                                                .padding(7.dp)
                                                .size(16.dp),
                                        )
                                    }
                                }

                                Column(
                                    modifier = Modifier.padding(16.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp),
                                ) {
                                    Text(
                                        text = project.title,
                                        style = MaterialTheme.typography.titleLarge,
                                        color = MaterialTheme.colorScheme.onSurface,
                                    )
                                    Text(
                                        text = project.summary,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 2,
                                    )
                                    FlowRow(
                                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                                        verticalArrangement = Arrangement.spacedBy(6.dp),
                                    ) {
                                        project.techStack.take(3).forEach { tech ->
                                            Surface(
                                                shape = CircleShape,
                                                color = MaterialTheme.colorScheme.surfaceContainerHigh,
                                            ) {
                                                Text(
                                                    text = tech,
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                                    modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp),
                                                )
                                            }
                                        }
                                    }
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                                        modifier = Modifier.padding(top = 2.dp),
                                    ) {
                                        Text(
                                            text = "Run Live Sandbox",
                                            style = MaterialTheme.typography.labelLarge,
                                            color = primary,
                                        )
                                        Icon(
                                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                            contentDescription = null,
                                            tint = primary,
                                            modifier = Modifier.size(15.dp),
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // 4. Compact Stack & About Tile
            item {
                GlassBentoCard {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        ModernSectionTitle(
                            tag = "Tooling & Core",
                            title = "Engineering Stack",
                        )
                        val featuredTools = listOf(
                            "Verilog HDL",
                            "Cadence Virtuoso",
                            "KiCad",
                            "Microwind",
                            "Arduino",
                            "MATLAB",
                            "C / C++",
                            "Python",
                            "8086",
                        )
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            featuredTools.forEach { tool ->
                                Surface(
                                    shape = CircleShape,
                                    color = MaterialTheme.colorScheme.surfaceContainerHigh,
                                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                ) {
                                    Text(
                                        text = tool,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // 5. About Summary Strip
            item {
                GlassBentoCard {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Text(
                            text = "SUMMARY",
                            style = MaterialTheme.typography.labelSmall,
                            color = secondary,
                        )
                        Text(
                            text = profile.summary,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
        }
    }
}
