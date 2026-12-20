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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Memory
import androidx.compose.material.icons.filled.Sensors
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.AluOperation
import com.example.model.ProjectItem
import com.example.model.ProjectSimulatorType
import com.example.model.SkillCategory
import com.example.ui.AluLabState
import com.example.ui.SmartDustbinLabState
import com.example.ui.components.AluInteractiveSimulator
import com.example.ui.components.GlassBentoCard
import com.example.ui.components.ModernSectionTitle
import com.example.ui.components.SmartDustbinInteractiveSimulator

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ProjectsAndLabsScreen(
    skillCategories: List<SkillCategory>,
    selectedSkillCategoryId: String,
    onSelectSkillCategory: (String) -> Unit,
    projects: List<ProjectItem>,
    activeLabId: String,
    onSelectActiveLab: (String) -> Unit,
    aluLab: AluLabState,
    onToggleAluBitA: (Int) -> Unit,
    onToggleAluBitB: (Int) -> Unit,
    onSelectAluOp: (AluOperation) -> Unit,
    dustbinLab: SmartDustbinLabState,
    onUpdateHumanDistance: (Float) -> Unit,
    onToggleObstacleAhead: () -> Unit,
    onToggleDriveEnabled: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val visibleCategories = remember(skillCategories, selectedSkillCategoryId) {
        if (selectedSkillCategoryId == "all") skillCategories
        else skillCategories.filter { it.id == selectedSkillCategoryId }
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
                        tag = "Workbench",
                        title = "Interactive Labs",
                        trailingBadge = "LIVE",
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        projects.forEach { project ->
                            FilterChip(
                                selected = activeLabId == project.id,
                                onClick = { onSelectActiveLab(project.id) },
                                label = { Text(project.title) },
                                shape = CircleShape,
                                leadingIcon = {
                                    Icon(
                                        imageVector = if (project.simulatorType == ProjectSimulatorType.ALU_4BIT) {
                                            Icons.Default.Memory
                                        } else {
                                            Icons.Default.Sensors
                                        },
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp),
                                    )
                                },
                                modifier = Modifier.testTag("lab_tab_${project.id}"),
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                    selectedLabelColor = MaterialTheme.colorScheme.primary,
                                ),
                            )
                        }
                    }
                }
            }

            item {
                val activeProject = projects.find { it.id == activeLabId } ?: projects.first()
                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    ProjectSpecSheet(project = activeProject)
                    when (activeProject.simulatorType) {
                        ProjectSimulatorType.ALU_4BIT -> AluInteractiveSimulator(
                            aluLab = aluLab,
                            onToggleBitA = onToggleAluBitA,
                            onToggleBitB = onToggleAluBitB,
                            onSelectOp = onSelectAluOp,
                        )
                        ProjectSimulatorType.SMART_DUSTBIN -> SmartDustbinInteractiveSimulator(
                            lab = dustbinLab,
                            onDistanceChange = onUpdateHumanDistance,
                            onToggleObstacle = onToggleObstacleAhead,
                            onToggleDrive = onToggleDriveEnabled,
                        )
                    }
                }
            }

            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    ModernSectionTitle(
                        tag = "Capabilities",
                        title = "Skill Matrix",
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        FilterChip(
                            selected = selectedSkillCategoryId == "all",
                            onClick = { onSelectSkillCategory("all") },
                            label = { Text("All") },
                            shape = CircleShape,
                            modifier = Modifier.testTag("skill_filter_all"),
                        )
                        skillCategories.forEach { cat ->
                            FilterChip(
                                selected = selectedSkillCategoryId == cat.id,
                                onClick = { onSelectSkillCategory(cat.id) },
                                label = { Text(cat.shortLabel) },
                                shape = CircleShape,
                                modifier = Modifier.testTag("skill_filter_${cat.id}"),
                            )
                        }
                    }
                }
            }

            items(visibleCategories) { category ->
                GlassBentoCard {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Text(
                            text = category.title,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            category.skills.forEach { skill ->
                                Surface(
                                    shape = CircleShape,
                                    color = MaterialTheme.colorScheme.surfaceContainerHigh,
                                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                ) {
                                    Text(
                                        text = skill,
                                        style = MaterialTheme.typography.bodySmall.copy(
                                            fontWeight = FontWeight.Medium,
                                        ),
                                        color = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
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

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ProjectSpecSheet(project: ProjectItem) {
    val imageRes = if (project.simulatorType == ProjectSimulatorType.ALU_4BIT) {
        R.drawable.img_project_alu_1797760317996
    } else {
        R.drawable.img_project_robotics_1797760316641
    }

    GlassBentoCard {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(140.dp)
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
                            colors = listOf(Color.Transparent, Color(0xCC09090B)),
                        ),
                    ),
            )
            Surface(
                modifier = Modifier
                    .align(Alignment.TopEnd)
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
            Text(
                text = project.title,
                style = MaterialTheme.typography.titleLarge,
                color = Color(0xFFF8FAFC),
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(16.dp),
            )
        }

        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                project.techStack.forEach { tech ->
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.surfaceContainerHigh,
                    ) {
                        Text(
                            text = tech,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        )
                    }
                }
            }

            project.highlights.forEach { point ->
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.Top,
                ) {
                    Text(
                        text = "›",
                        color = MaterialTheme.colorScheme.primary,
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                    )
                    Text(
                        text = point,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
    }
}
