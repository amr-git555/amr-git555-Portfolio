package com.example

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Timeline
import androidx.compose.material.icons.outlined.Bolt
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Timeline
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.FileProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.data.PortfolioRepository
import com.example.model.ProjectSimulatorType
import com.example.ui.PortfolioViewModel
import com.example.ui.components.AluInteractiveSimulator
import com.example.ui.components.DockNavItem
import com.example.ui.components.FloatingGlassDock
import com.example.ui.components.SmartDustbinInteractiveSimulator
import com.example.ui.components.ambientAuroraBackdrop
import com.example.ui.screens.CredentialsScreen
import com.example.ui.screens.OverviewScreen
import com.example.ui.screens.ProjectSpecSheet
import com.example.ui.screens.ProjectsAndLabsScreen
import com.example.ui.screens.ResumeAndContactScreen
import com.example.ui.theme.MyApplicationTheme
import java.io.File
import kotlinx.coroutines.launch

const val ROUTE_OVERVIEW = "overview"
const val ROUTE_CREDENTIALS = "credentials"
const val ROUTE_PROJECTS = "projects"
const val ROUTE_RESUME = "resume"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: PortfolioViewModel = viewModel()
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()

            MyApplicationTheme(darkTheme = uiState.isDarkTheme) {
                PortfolioAppShell(viewModel = viewModel)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PortfolioAppShell(viewModel: PortfolioViewModel) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route ?: ROUTE_OVERVIEW
    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()
    val context = LocalContext.current

    val navItems = listOf(
        DockNavItem(
            route = ROUTE_OVERVIEW,
            label = stringResource(R.string.nav_overview),
            selectedIcon = Icons.Filled.Home,
            unselectedIcon = Icons.Outlined.Home,
            testTag = "nav_overview",
        ),
        DockNavItem(
            route = ROUTE_CREDENTIALS,
            label = stringResource(R.string.nav_credentials),
            selectedIcon = Icons.Filled.Timeline,
            unselectedIcon = Icons.Outlined.Timeline,
            testTag = "nav_credentials",
        ),
        DockNavItem(
            route = ROUTE_PROJECTS,
            label = stringResource(R.string.nav_projects),
            selectedIcon = Icons.Filled.Bolt,
            unselectedIcon = Icons.Outlined.Bolt,
            testTag = "nav_projects",
        ),
        DockNavItem(
            route = ROUTE_RESUME,
            label = stringResource(R.string.nav_resume),
            selectedIcon = Icons.Filled.Description,
            unselectedIcon = Icons.Outlined.Description,
            testTag = "nav_resume",
        ),
    )

    fun navigateToRoute(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    fun showFeedback(message: String) {
        coroutineScope.launch {
            snackbarHostState.currentSnackbarData?.dismiss()
            snackbarHostState.showSnackbar(message)
        }
    }

    fun dialPhone(phone: String) {
        runCatching {
            context.startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:$phone")))
        }.onFailure {
            showFeedback("No dialer app available")
        }
    }

    fun sendEmail(email: String) {
        runCatching {
            val intent = Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:$email")).apply {
                putExtra(Intent.EXTRA_SUBJECT, "Engineering Opportunity — Alupana Murali Reddy")
            }
            context.startActivity(intent)
        }.onFailure {
            showFeedback("No email app available")
        }
    }

    fun copyToClipboard(label: String, value: String) {
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        clipboard.setPrimaryClip(ClipData.newPlainText(label, value))
        showFeedback("$label copied: $value")
    }

    fun sharePortfolioSummary() {
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, "Alupana Murali Reddy — Portfolio")
            putExtra(Intent.EXTRA_TEXT, PortfolioRepository.buildShareSummary())
        }
        context.startActivity(Intent.createChooser(intent, "Share Portfolio"))
    }

    fun shareResumePdf(file: File) {
        runCatching {
            val uri = FileProvider.getUriForFile(
                context,
                "${context.packageName}.fileprovider",
                file,
            )
            val intent = Intent(Intent.ACTION_SEND).apply {
                type = "application/pdf"
                putExtra(Intent.EXTRA_STREAM, uri)
                putExtra(Intent.EXTRA_SUBJECT, "Alupana Murali Reddy — Resume")
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            context.startActivity(Intent.createChooser(intent, "Share Resume PDF"))
        }.onFailure {
            showFeedback("Unable to share resume PDF")
        }
    }

    val sheetProjectId = uiState.openLabSheetProjectId
    if (sheetProjectId != null) {
        val project = viewModel.projects.find { it.id == sheetProjectId } ?: viewModel.projects.first()
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ModalBottomSheet(
            onDismissRequest = { viewModel.closeLabSheet() },
            sheetState = sheetState,
            containerColor = MaterialTheme.colorScheme.background,
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp)
                    .padding(bottom = 32.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                ProjectSpecSheet(project = project)
                when (project.simulatorType) {
                    ProjectSimulatorType.ALU_4BIT -> AluInteractiveSimulator(
                        aluLab = uiState.aluLab,
                        onToggleBitA = viewModel::toggleAluBitA,
                        onToggleBitB = viewModel::toggleAluBitB,
                        onSelectOp = viewModel::selectAluOperation,
                    )
                    ProjectSimulatorType.SMART_DUSTBIN -> SmartDustbinInteractiveSimulator(
                        lab = uiState.dustbinLab,
                        onDistanceChange = viewModel::updateHumanDistance,
                        onToggleObstacle = viewModel::toggleObstacleAhead,
                        onToggleDrive = viewModel::toggleDriveEnabled,
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavRail = maxWidth >= 600.dp

        Scaffold(
            modifier = Modifier
                .fillMaxSize()
                .ambientAuroraBackdrop(
                    primaryGlow = MaterialTheme.colorScheme.primary,
                    secondaryGlow = MaterialTheme.colorScheme.secondary,
                    isDark = uiState.isDarkTheme,
                ),
            containerColor = MaterialTheme.colorScheme.background,
            snackbarHost = {
                SnackbarHost(
                    hostState = snackbarHostState,
                    modifier = Modifier.padding(bottom = if (useNavRail) 12.dp else 88.dp),
                )
            },
            topBar = {
                TopAppBar(
                    title = {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Text(
                                text = "murali",
                                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onBackground,
                            )
                            Text(
                                text = ".ece",
                                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.primary,
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color.Transparent,
                        titleContentColor = MaterialTheme.colorScheme.onBackground,
                    ),
                    actions = {
                        IconButton(
                            onClick = { sharePortfolioSummary() },
                            modifier = Modifier.testTag("top_share_button"),
                        ) {
                            Icon(
                                imageVector = Icons.Default.Share,
                                contentDescription = stringResource(R.string.share_portfolio_desc),
                                modifier = Modifier.size(20.dp),
                            )
                        }
                        IconButton(
                            onClick = { viewModel.toggleTheme() },
                            modifier = Modifier.testTag("top_theme_toggle_button"),
                        ) {
                            Icon(
                                imageVector = if (uiState.isDarkTheme) Icons.Default.LightMode else Icons.Default.DarkMode,
                                contentDescription = stringResource(R.string.toggle_theme_desc),
                                modifier = Modifier.size(20.dp),
                            )
                        }
                    },
                )
            },
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
            ) {
                Row(modifier = Modifier.fillMaxSize()) {
                    if (useNavRail) {
                        NavigationRail(
                            containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f),
                        ) {
                            navItems.forEach { item ->
                                val selected = currentRoute == item.route
                                NavigationRailItem(
                                    selected = selected,
                                    onClick = { navigateToRoute(item.route) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                            contentDescription = item.label,
                                        )
                                    },
                                    label = { Text(item.label) },
                                    modifier = Modifier.testTag("${item.testTag}_rail"),
                                )
                            }
                        }
                    }

                    NavHost(
                        navController = navController,
                        startDestination = ROUTE_OVERVIEW,
                        enterTransition = { fadeIn(animationSpec = tween(220)) },
                        exitTransition = { fadeOut(animationSpec = tween(160)) },
                        modifier = Modifier.weight(1f),
                    ) {
                        composable(ROUTE_OVERVIEW) {
                            OverviewScreen(
                                profile = viewModel.profile,
                                experiences = viewModel.experiences,
                                projects = viewModel.projects,
                                skillCategories = viewModel.skillCategories,
                                onOpenProjectLab = { projectId -> viewModel.openLabSheet(projectId) },
                                onNavigateToLabs = { navigateToRoute(ROUTE_PROJECTS) },
                                onNavigateToResume = { navigateToRoute(ROUTE_RESUME) },
                                onEmailClick = { sendEmail(viewModel.profile.email) },
                                onCallClick = { dialPhone(viewModel.profile.phone) },
                            )
                        }
                        composable(ROUTE_CREDENTIALS) {
                            CredentialsScreen(
                                experiences = viewModel.experiences,
                                leadership = viewModel.leadership,
                                education = viewModel.education,
                                achievements = viewModel.achievements,
                                certifications = viewModel.certifications,
                                selectedCertFilter = uiState.selectedCertFilter,
                                onSelectCertFilter = viewModel::selectCertFilter,
                            )
                        }
                        composable(ROUTE_PROJECTS) {
                            ProjectsAndLabsScreen(
                                skillCategories = viewModel.skillCategories,
                                selectedSkillCategoryId = uiState.selectedSkillCategoryId,
                                onSelectSkillCategory = viewModel::selectSkillCategory,
                                projects = viewModel.projects,
                                activeLabId = uiState.activeLabId,
                                onSelectActiveLab = viewModel::selectActiveLab,
                                aluLab = uiState.aluLab,
                                onToggleAluBitA = viewModel::toggleAluBitA,
                                onToggleAluBitB = viewModel::toggleAluBitB,
                                onSelectAluOp = viewModel::selectAluOperation,
                                dustbinLab = uiState.dustbinLab,
                                onUpdateHumanDistance = viewModel::updateHumanDistance,
                                onToggleObstacleAhead = viewModel::toggleObstacleAhead,
                                onToggleDriveEnabled = viewModel::toggleDriveEnabled,
                            )
                        }
                        composable(ROUTE_RESUME) {
                            ResumeAndContactScreen(
                                profile = viewModel.profile,
                                onCallClick = { dialPhone(viewModel.profile.phone) },
                                onEmailClick = { sendEmail(viewModel.profile.email) },
                                onCopyText = ::copyToClipboard,
                                onSharePdfClick = ::shareResumePdf,
                                onShareSummaryClick = ::sharePortfolioSummary,
                            )
                        }
                    }
                }

                // Floating Glass Capsule Dock for compact screens
                if (!useNavRail) {
                    FloatingGlassDock(
                        items = navItems,
                        currentRoute = currentRoute,
                        onSelect = ::navigateToRoute,
                        modifier = Modifier.align(Alignment.BottomCenter),
                    )
                }
            }
        }
    }
}
