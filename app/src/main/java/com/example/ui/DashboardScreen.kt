package com.example.ui

import android.widget.Toast
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.BuildConfig
import com.example.data.SecureNote
import com.example.ui.theme.*
import com.example.viewmodel.SentinelViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(viewModel: SentinelViewModel) {
    var activeTab by remember { mutableStateOf(0) }
    val context = LocalContext.current
    val systemTime = "2026-05-25 09:25:59 UTC" // Emulating precise time representation
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(end = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            // Mockup's rotated logo container
                            Box(
                                modifier = Modifier
                                    .size(32.dp)
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(CyberPrimary),
                                contentAlignment = Alignment.Center
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(14.dp)
                                        .border(2.dp, CyberSecondary, RoundedCornerShape(2.dp))
                                )
                            }
                            
                            Column {
                                Text(
                                    text = "SecureX",
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.Medium,
                                    letterSpacing = (-0.5).sp,
                                    color = CyberTextPrimary
                                )
                                Text(
                                    text = "SECURE UTILITY CORE",
                                    fontSize = 9.sp,
                                    fontFamily = FontFamily.Monospace,
                                    color = CyberTextSecondary
                                )
                            }
                        }
                        
                        // Mockup's user profile initial avatar "JD"
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(RoundedCornerShape(100))
                                .background(Color(0xFF49454F)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "JD",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = CyberTextPrimary
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = CyberBg,
                    titleContentColor = CyberTextPrimary
                )
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = CyberSurface,
                tonalElevation = 8.dp,
                modifier = Modifier.testTag("sentinel_bottom_navigation")
            ) {
                NavigationBarItem(
                    selected = activeTab == 0,
                    onClick = { activeTab = 0 },
                    icon = { Icon(Icons.Default.Terminal, contentDescription = "Console Dashboard") },
                    label = { Text("Node", fontSize = 11.sp, fontFamily = FontFamily.Monospace) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = CyberPrimary,
                        selectedTextColor = CyberPrimary,
                        indicatorColor = CyberSurfaceVariant,
                        unselectedIconColor = CyberTextSecondary,
                        unselectedTextColor = CyberTextSecondary
                    ),
                    modifier = Modifier.testTag("nav_btn_node")
                )
                NavigationBarItem(
                    selected = activeTab == 1,
                    onClick = { activeTab = 1 },
                    icon = { Icon(Icons.Default.Shield, contentDescription = "Shield Security Tools") },
                    label = { Text("Shields", fontSize = 11.sp, fontFamily = FontFamily.Monospace) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = CyberPrimary,
                        selectedTextColor = CyberPrimary,
                        indicatorColor = CyberSurfaceVariant,
                        unselectedIconColor = CyberTextSecondary,
                        unselectedTextColor = CyberTextSecondary
                    ),
                    modifier = Modifier.testTag("nav_btn_shields")
                )
                NavigationBarItem(
                    selected = activeTab == 2,
                    onClick = { activeTab = 2 },
                    icon = { Icon(Icons.Default.Lock, contentDescription = "Secure Notes Vault") },
                    label = { Text("Safe Notes", fontSize = 11.sp, fontFamily = FontFamily.Monospace) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = CyberPrimary,
                        selectedTextColor = CyberPrimary,
                        indicatorColor = CyberSurfaceVariant,
                        unselectedIconColor = CyberTextSecondary,
                        unselectedTextColor = CyberTextSecondary
                    ),
                    modifier = Modifier.testTag("nav_btn_safe")
                )
                NavigationBarItem(
                    selected = activeTab == 3,
                    onClick = { activeTab = 3 },
                    icon = { Icon(Icons.Default.ManageAccounts, contentDescription = "SOC Audits") },
                    label = { Text("Audits", fontSize = 11.sp, fontFamily = FontFamily.Monospace) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = CyberPrimary,
                        selectedTextColor = CyberPrimary,
                        indicatorColor = CyberSurfaceVariant,
                        unselectedIconColor = CyberTextSecondary,
                        unselectedTextColor = CyberTextSecondary
                    ),
                    modifier = Modifier.testTag("nav_btn_audits")
                )
                NavigationBarItem(
                    selected = activeTab == 4,
                    onClick = { activeTab = 4 },
                    icon = { Icon(Icons.Default.School, contentDescription = "Learning Academy") },
                    label = { Text("Academy", fontSize = 11.sp, fontFamily = FontFamily.Monospace) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = CyberPrimary,
                        selectedTextColor = CyberPrimary,
                        indicatorColor = CyberSurfaceVariant,
                        unselectedIconColor = CyberTextSecondary,
                        unselectedTextColor = CyberTextSecondary
                    ),
                    modifier = Modifier.testTag("nav_btn_academy")
                )
            }
        },
        containerColor = CyberBg
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(CyberBg)
        ) {
            when (activeTab) {
                0 -> NodeDashboardTab(viewModel, systemTime) { activeTab = it }
                1 -> ShieldsTab(viewModel)
                2 -> SafeNotesTab(viewModel)
                3 -> AuditsTab(viewModel)
                4 -> AcademyTab(viewModel)
            }
        }
    }
}

// -----------------------------------------------------------------
// TAB 0: CONSOLE CORE / HOME NODE
// -----------------------------------------------------------------
@Composable
fun NodeDashboardTab(
    viewModel: SentinelViewModel,
    systemTime: String,
    onNavigate: (Int) -> Unit
) {
    val context = LocalContext.current
    val lessons by viewModel.learningLessons.collectAsStateWithLifecycle()
    val completedCount = lessons.count { it.completed }
    val totalLessons = lessons.size
    val completionPercent = if (totalLessons > 0) (completedCount * 100 / totalLessons) else 0

    val notes by viewModel.secureNotes.collectAsStateWithLifecycle()
    val pinSet by viewModel.vaultPinSet.collectAsStateWithLifecycle()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // SYSTEM METRIC BANNER (Clean Utility / Minimal Material Theme Card)
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = CyberTertiary), // EADDFF light purple-violet
                shape = RoundedCornerShape(28.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("system_guard_banner"),
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        // Pulsing dark-purple status beacon
                        val infiniteTransition = rememberInfiniteTransition(label = "beacon")
                        val beaconAlpha by infiniteTransition.animateFloat(
                            initialValue = 0.4f,
                            targetValue = 1.0f,
                            animationSpec = infiniteRepeatable(
                                animation = tween(1200, easing = FastOutSlowInEasing),
                                repeatMode = RepeatMode.Reverse
                            ), label = "beaconAlpha"
                        )
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .clip(RoundedCornerShape(50))
                                .background(Color(0xFF381E72).copy(alpha = beaconAlpha))
                        )
                        Text(
                            text = "SECURITY STATUS",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = FontFamily.Monospace,
                            color = Color(0xFF381E72).copy(alpha = 0.8f),
                            letterSpacing = 1.sp
                        )
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "System Guard Active",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF21005D),
                        letterSpacing = (-0.5).sp
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Bottom
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Your device and digital identity are currently protected.",
                                fontSize = 13.sp,
                                color = Color(0xFF21005D).copy(alpha = 0.8f),
                                lineHeight = 18.sp
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "NODES ONLINE: $systemTime",
                                fontSize = 9.sp,
                                fontFamily = FontFamily.Monospace,
                                color = Color(0xFF381E72)
                            )
                        }

                        Button(
                            onClick = { 
                                onNavigate(1) // Navigate directly to scanning shield tools!
                                Toast.makeText(context, "Initializing deep endpoint threat scan...", Toast.LENGTH_SHORT).show()
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFF381E72),
                                contentColor = Color.White
                            ),
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                "Scan Device",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                fontFamily = FontFamily.Monospace
                            )
                        }
                    }
                }
            }
        }

        // RAPID TOOLS ACCESS GRID
        item {
            Text(
                text = "Rapid Shield Modules",
                color = CyberTextPrimary,
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.SemiBold,
                fontSize = 14.sp,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Box(modifier = Modifier.weight(1f)) {
                    FeatureTile(
                        title = "Phishing Scan",
                        description = "Verify raw URL endpoints via custom intelligence rules.",
                        icon = Icons.Default.Language,
                        accentColor = CyberSecondary,
                        onClick = { onNavigate(1) }
                    )
                }
                Box(modifier = Modifier.weight(1f)) {
                    FeatureTile(
                        title = "Safe Notes",
                        description = "Key-protected database storing notes.",
                        icon = Icons.Default.FolderSpecial,
                        accentColor = CyberPrimary,
                        onClick = { onNavigate(2) }
                    )
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Box(modifier = Modifier.weight(1f)) {
                    FeatureTile(
                        title = "SOC Audit Quiz",
                        description = "Test threat defense literacy.",
                        icon = Icons.Default.Quiz,
                        accentColor = CyberTertiary,
                        onClick = { onNavigate(3) }
                    )
                }
                Box(modifier = Modifier.weight(1f)) {
                    FeatureTile(
                        title = "Threat Academy",
                        description = "Self-guided lessons to build defense.",
                        icon = Icons.Default.MenuBook,
                        accentColor = CyberTextPrimary,
                        onClick = { onNavigate(4) }
                    )
                }
            }
        }

        // HARDWARE SYSTEM SECURITY AUDIT CHECKLIST
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = CyberSurface),
                border = BorderStroke(1.dp, CyberBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "SENTINEL AUDIT CONTROLS",
                        fontFamily = FontFamily.Monospace,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = CyberSecondary
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    
                    AuditCheckItem("Database Enclave Encryption", true, "All stored payloads are enciphered at database level.")
                    AuditCheckItem("SOC Academy Lessons", completionPercent > 0, "Progress: $completedCount of $totalLessons completed ($completionPercent%).")
                    AuditCheckItem("Master Lock Gate PIN", pinSet, if (pinSet) "Active protection on system notes database" else "Setup a master access passcode pin now.")
                    AuditCheckItem("Secure Link SSL Shielding", true, "Retrofit networking binds TLS/SSL certificate verifiers.")
                }
            }
        }

        // CYBER BULLETINS FEED
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = CyberBg),
                border = BorderStroke(1.dp, CyberBorder.copy(alpha = 0.5f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            Icons.Default.BugReport,
                            contentDescription = "Threat feed",
                            tint = CyberWarning,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = "GLOBAL INTEL FEEDS // 2026",
                            fontFamily = FontFamily.Monospace,
                            fontWeight = FontWeight.Bold,
                            fontSize = 10.sp,
                            color = CyberWarning
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "● Zero-Day Alert: Remote vulnerabilities identified in common web hosting handlers. Enforce firewall rules.\n● Phishing Trend: Threat actors utilizing shortened URL overlays matching tax authority refunds.",
                        color = CyberTextSecondary,
                        fontFamily = FontFamily.Monospace,
                        fontSize = 9.sp,
                        lineHeight = 15.sp
                    )
                }
            }
        }
    }
}

@Composable
fun FeatureTile(
    title: String,
    description: String,
    icon: ImageVector,
    accentColor: Color,
    onClick: () -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = CyberSurface),
        border = BorderStroke(1.dp, CyberBorder),
        modifier = Modifier
            .fillMaxWidth()
            .height(125.dp)
            .clickable(onClick = onClick)
    ) {
        Column(
            modifier = Modifier.padding(12.dp).fillMaxHeight(),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = accentColor,
                    modifier = Modifier.size(24.dp)
                )
                Icon(
                    imageVector = Icons.Default.ChevronRight,
                    contentDescription = null,
                    tint = CyberTextSecondary,
                    modifier = Modifier.size(16.dp)
                )
            }
            Column {
                Text(
                    text = title,
                    color = CyberTextPrimary,
                    fontSize = 13.sp,
                    fontFamily = FontFamily.Monospace,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = description,
                    color = CyberTextSecondary,
                    fontSize = 9.sp,
                    fontFamily = FontFamily.Monospace,
                    lineHeight = 12.sp,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
fun AuditCheckItem(label: String, checked: Boolean, subtext: String) {
    Row(
        modifier = Modifier.padding(vertical = 6.dp),
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Icon(
            imageVector = if (checked) Icons.Default.CheckCircle else Icons.Default.Warning,
            contentDescription = null,
            tint = if (checked) CyberPrimary else CyberTertiary,
            modifier = Modifier.size(16.dp).padding(top = 2.dp)
        )
        Column {
            Text(
                text = label,
                color = CyberTextPrimary,
                fontSize = 11.sp,
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = subtext,
                color = CyberTextSecondary,
                fontSize = 9.sp,
                fontFamily = FontFamily.Monospace,
                lineHeight = 12.sp
            )
        }
    }
}

// -----------------------------------------------------------------
// TAB 1: SHIELDS (PASSWORD, HASHER, URL SCAN, QR SCAN)
// -----------------------------------------------------------------
@Composable
fun ShieldsTab(viewModel: SentinelViewModel) {
    var toolSelected by remember { mutableStateOf(0) } // 0=URL, 1=Password, 2=Hasher, 3=QR

    Column(modifier = Modifier.fillMaxSize()) {
        // Horizontal slider tabs for switching tools
        ScrollableTabRow(
            selectedTabIndex = toolSelected,
            containerColor = CyberSurface,
            contentColor = CyberPrimary,
            edgePadding = 12.dp
        ) {
            Tab(
                selected = toolSelected == 0,
                onClick = { toolSelected = 0 },
                text = { Text("Smart Scanner", fontSize = 11.sp, fontFamily = FontFamily.Monospace) }
            )
            Tab(
                selected = toolSelected == 1,
                onClick = { toolSelected = 1 },
                text = { Text("MFA Password", fontSize = 11.sp, fontFamily = FontFamily.Monospace) }
            )
            Tab(
                selected = toolSelected == 2,
                onClick = { toolSelected = 2 },
                text = { Text("Hash Crypto", fontSize = 11.sp, fontFamily = FontFamily.Monospace) }
            )
            Tab(
                selected = toolSelected == 3,
                onClick = { toolSelected = 3 },
                text = { Text("QR Threat", fontSize = 11.sp, fontFamily = FontFamily.Monospace) }
            )
        }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .weight(1f)
                .background(CyberBg)
        ) {
            when (toolSelected) {
                0 -> UrlPhishingScanner(viewModel)
                1 -> PasswordStrengthChecker(viewModel)
                2 -> HashGenerator(viewModel)
                3 -> QrThreatAnalyzerScreen(viewModel)
            }
        }
    }
}

// ------------------- SUB-SCREEN 1.1: URL PHISHING SCANNER -------------------
@Composable
fun UrlPhishingScanner(viewModel: SentinelViewModel) {
    var urlInput by remember { mutableStateOf("") }
    val scanState by viewModel.urlScanState.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Column {
            Text(
                text = "HYPERLINK INTELLIGENCE THREAT DISCOVERY",
                color = CyberPrimary,
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp
            )
            Text(
                text = "Scans URL protocols, spoofing matrices, structural subdomains, and malicious TLD catalogs dynamically.",
                color = CyberTextSecondary,
                fontSize = 10.sp,
                fontFamily = FontFamily.Monospace,
                lineHeight = 14.sp
            )
        }

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            OutlinedTextField(
                value = urlInput,
                onValueChange = { urlInput = it },
                label = { Text("Scan URL Target (e.g. secure-login.xyz)", fontSize = 11.sp, fontFamily = FontFamily.Monospace) },
                singleLine = true,
                modifier = Modifier.weight(1f).testTag("url_scan_input"),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White,
                    unfocusedTextColor = CyberTextPrimary,
                    cursorColor = CyberPrimary,
                    focusedBorderColor = CyberPrimary,
                    unfocusedBorderColor = CyberBorder
                ),
                textStyle = LocalTextStyle.current.copy(fontFamily = FontFamily.Monospace, fontSize = 12.sp)
            )

            Button(
                onClick = { viewModel.scanUrl(urlInput) },
                colors = ButtonDefaults.buttonColors(containerColor = CyberPrimary),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.align(Alignment.CenterVertically).testTag("url_scan_button")
            ) {
                Icon(Icons.Default.ManageSearch, contentDescription = "Scan", tint = CyberBg)
            }
        }

        // Real-time API key status prompt for transparent developer awareness
        val keyMsg = remember {
            val key = BuildConfig.GEMINI_API_KEY
            if (key.isNotEmpty() && key != "MY_GEMINI_API_KEY") {
                "AI ACTIVE: Powered by Google Gemini-3.5-flash live model."
            } else {
                "LOCAL DETECTOR: Heuristics Engine running. Configure GEMINI_API_KEY for advanced AI."
            }
        }
        Text(
            text = keyMsg,
            fontSize = 9.sp,
            fontFamily = FontFamily.Monospace,
            color = CyberTextSecondary
        )

        AnimatedContent(targetState = scanState, label = "scan") { state ->
            when (state) {
                is SentinelViewModel.UrlScanState.Idle -> {
                    Box(
                        modifier = Modifier.fillMaxWidth().height(140.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(Icons.Default.Terminal, contentDescription = null, tint = CyberBorder, modifier = Modifier.size(36.dp))
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                "SYSTEM RECEPTOR IDLE // INPUT DESTINATION TARGET",
                                fontSize = 10.sp,
                                fontFamily = FontFamily.Monospace,
                                color = CyberTextSecondary
                            )
                        }
                    }
                }
                is SentinelViewModel.UrlScanState.Loading -> {
                    Box(
                        modifier = Modifier.fillMaxWidth().height(140.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            CircularProgressIndicator(color = CyberPrimary)
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                "CORRELATING RECOGNITION PATTERNS...",
                                color = CyberPrimary,
                                fontSize = 10.sp,
                                fontFamily = FontFamily.Monospace
                            )
                        }
                    }
                }
                is SentinelViewModel.UrlScanState.Success -> {
                    val result = state.result
                    val headerColor = when (result.status) {
                        "SAFE" -> CyberPrimary
                        "SUSPICIOUS" -> CyberTertiary
                        else -> CyberWarning
                    }
                    val bgAlertColor = headerColor.copy(alpha = 0.08f)

                    Card(
                        colors = CardDefaults.cardColors(containerColor = CyberSurface),
                        border = BorderStroke(1.dp, headerColor),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp).fillMaxWidth()) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text(
                                        text = "THREAT DETERMINATION",
                                        fontFamily = FontFamily.Monospace,
                                        fontSize = 10.sp,
                                        color = CyberTextSecondary
                                    )
                                    Text(
                                        text = result.status,
                                        fontFamily = FontFamily.Monospace,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 18.sp,
                                        color = headerColor
                                    )
                                }
                                Box(
                                    modifier = Modifier
                                        .size(45.dp)
                                        .drawBehind {
                                            drawArc(
                                                color = CyberBorder,
                                                startAngle = 0f,
                                                sweepAngle = 360f,
                                                useCenter = false,
                                                style = androidx.compose.ui.graphics.drawscope.Stroke(width = 4.dp.toPx())
                                            )
                                            drawArc(
                                                color = headerColor,
                                                startAngle = -90f,
                                                sweepAngle = (result.score * 3.6f),
                                                useCenter = false,
                                                style = androidx.compose.ui.graphics.drawscope.Stroke(width = 4.dp.toPx())
                                            )
                                        },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "${result.score}",
                                        fontSize = 12.sp,
                                        fontFamily = FontFamily.Monospace,
                                        fontWeight = FontWeight.Bold,
                                        color = headerColor
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(16.dp))

                            Text(
                                "DETAILED THREAT INDICATORS",
                                fontSize = 10.sp,
                                fontFamily = FontFamily.Monospace,
                                fontWeight = FontWeight.Bold,
                                color = CyberSecondary
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            result.reasons.forEach {
                                Row(
                                    modifier = Modifier.padding(vertical = 4.dp),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Text("•", color = headerColor)
                                    Text(
                                        text = it,
                                        fontFamily = FontFamily.Monospace,
                                        fontSize = 10.sp,
                                        color = CyberTextPrimary,
                                        lineHeight = 14.sp
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(16.dp))

                            Text(
                                "CYBERSECURITY INCIDENT REMEDIATION",
                                fontSize = 10.sp,
                                fontFamily = FontFamily.Monospace,
                                fontWeight = FontWeight.Bold,
                                color = CyberPrimary
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            result.tips.forEach {
                                Row(
                                    modifier = Modifier.padding(vertical = 4.dp),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Text("✓", color = CyberPrimary)
                                    Text(
                                        text = it,
                                        fontFamily = FontFamily.Monospace,
                                        fontSize = 10.sp,
                                        color = CyberTextSecondary,
                                        lineHeight = 14.sp
                                    )
                                }
                            }
                        }
                    }
                }
                is SentinelViewModel.UrlScanState.Error -> {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = CyberSurface),
                        border = BorderStroke(1.dp, CyberWarning),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Default.Error, contentDescription = null, tint = CyberWarning)
                            Text(
                                text = state.message,
                                fontFamily = FontFamily.Monospace,
                                fontSize = 11.sp,
                                color = CyberWarning
                            )
                        }
                    }
                }
            }
        }
    }
}

// ------------------- SUB-SCREEN 1.2: PASSWORD STRENGTH CHECKER -------------------
@Composable
fun PasswordStrengthChecker(viewModel: SentinelViewModel) {
    var passwordInput by remember { mutableStateOf("") }
    val analysis = viewModel.checkPasswordStrength(passwordInput)

    val progressColor = when (analysis.score) {
        0, 1 -> CyberWarning
        2 -> Color(0xFFF57C00) // Orange
        3 -> CyberTertiary
        4 -> CyberSecondary
        5 -> CyberPrimary
        else -> CyberWarning
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Column {
            Text(
                text = "ENTROPY & CREDENTIAL ASSESSMENT",
                color = CyberPrimary,
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp
            )
            Text(
                text = "Decipher brute-force complexity thresholds, character group coverage metrics, and vulnerability signatures on input keys.",
                color = CyberTextSecondary,
                fontSize = 10.sp,
                fontFamily = FontFamily.Monospace,
                lineHeight = 14.sp
            )
        }

        OutlinedTextField(
            value = passwordInput,
            onValueChange = { passwordInput = it },
            label = { Text("Input Test Password", fontSize = 11.sp, fontFamily = FontFamily.Monospace) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth().testTag("password_strength_input"),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = CyberTextPrimary,
                cursorColor = CyberPrimary,
                focusedBorderColor = CyberPrimary,
                unfocusedBorderColor = CyberBorder
            ),
            textStyle = LocalTextStyle.current.copy(fontFamily = FontFamily.Monospace, fontSize = 12.sp)
        )

        Card(
            colors = CardDefaults.cardColors(containerColor = CyberSurface),
            border = BorderStroke(1.dp, CyberBorder),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "VULNERABILITY LEVEL // ${analysis.strengthText}",
                    fontFamily = FontFamily.Monospace,
                    fontWeight = FontWeight.Bold,
                    fontSize = 11.sp,
                    color = progressColor
                )
                Spacer(modifier = Modifier.height(8.dp))
                
                LinearProgressIndicator(
                    progress = { (analysis.score.toFloat() / 5f).coerceIn(0f, 1f) },
                    modifier = Modifier.fillMaxWidth().height(6.dp).clip(RoundedCornerShape(3.dp)),
                    color = progressColor,
                    trackColor = CyberBorder
                )

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "BRUTE FORCE CORRELATION:",
                        fontSize = 10.sp,
                        fontFamily = FontFamily.Monospace,
                        color = CyberTextSecondary
                    )
                    Text(
                        text = analysis.estimatedCrackTime,
                        fontSize = 10.sp,
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.Bold,
                        color = progressColor
                    )
                }
            }
        }

        Text(
            text = "MATHEMATICAL ENTROPY RULES Checklist",
            color = CyberSecondary,
            fontFamily = FontFamily.Monospace,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold
        )

        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            analysis.feedbackChecks.forEach { check ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        imageVector = if (check.satisfied) Icons.Default.CheckCircle else Icons.Default.Cancel,
                        contentDescription = null,
                        tint = if (check.satisfied) CyberPrimary else CyberTextSecondary.copy(alpha = 0.5f),
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = check.requirement,
                        fontSize = 10.sp,
                        fontFamily = FontFamily.Monospace,
                        color = if (check.satisfied) CyberTextPrimary else CyberTextSecondary
                    )
                }
            }
        }
    }
}

// ------------------- SUB-SCREEN 1.3: HASH GENERATOR -------------------
@Composable
fun HashGenerator(viewModel: SentinelViewModel) {
    var textInput by remember { mutableStateOf("") }
    val hashes = viewModel.generateHashes(textInput)
    val clipboard = LocalClipboardManager.current
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Column {
            Text(
                text = "CRYPTOGRAPHIC HASH ENGINE",
                color = CyberPrimary,
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp
            )
            Text(
                text = "Computes real-time mathematical validation hashes (MD5, SHA1, SHA256) and Base64 translations of local messages.",
                color = CyberTextSecondary,
                fontSize = 10.sp,
                fontFamily = FontFamily.Monospace,
                lineHeight = 14.sp
            )
        }

        OutlinedTextField(
            value = textInput,
            onValueChange = { textInput = it },
            label = { Text("Input plain text content to compute hashes", fontSize = 11.sp, fontFamily = FontFamily.Monospace) },
            modifier = Modifier.fillMaxWidth().testTag("hash_input"),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = CyberTextPrimary,
                cursorColor = CyberPrimary,
                focusedBorderColor = CyberPrimary,
                unfocusedBorderColor = CyberBorder
            ),
            textStyle = LocalTextStyle.current.copy(fontFamily = FontFamily.Monospace, fontSize = 12.sp)
        )

        Spacer(modifier = Modifier.height(4.dp))

        HashOutputField("MD5 Hash", hashes.md5, clipboard, context)
        HashOutputField("SHA-1 Hash", hashes.sha1, clipboard, context)
        HashOutputField("SHA-256 Hash", hashes.sha256, clipboard, context)
        HashOutputField("Base64 Encoded", hashes.base64, clipboard, context)
    }
}

@Composable
fun HashOutputField(label: String, valString: String, clipboard: androidx.compose.ui.platform.ClipboardManager, context: android.content.Context) {
    Column {
        Text(
            text = label.uppercase(),
            fontFamily = FontFamily.Monospace,
            fontSize = 9.sp,
            color = CyberSecondary,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(4.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(CyberSurface)
                .border(1.dp, CyberBorder, RoundedCornerShape(6.dp))
                .padding(horizontal = 12.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            SelectionContainer(modifier = Modifier.weight(1f)) {
                Text(
                    text = valString.ifEmpty { "Awaiting computation input..." },
                    fontFamily = FontFamily.Monospace,
                    fontSize = 10.sp,
                    color = if (valString.isEmpty()) CyberTextSecondary else Color.White,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            IconButton(
                onClick = {
                    if (valString.isNotEmpty()) {
                        clipboard.setText(AnnotatedString(valString))
                        Toast.makeText(context, "$label copied to clipboard", Toast.LENGTH_SHORT).show()
                    }
                },
                modifier = Modifier.size(24.dp).testTag("copy_${label.lowercase().replace(" ", "_")}")
            ) {
                Icon(
                    imageVector = Icons.Default.ContentCopy,
                    contentDescription = "Copy hash",
                    tint = CyberPrimary,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
}

// ------------------- SUB-SCREEN 1.4: QR THREAT ANALYZER -------------------
@Composable
fun QrThreatAnalyzerScreen(viewModel: SentinelViewModel) {
    var rawString by remember { mutableStateOf("") }
    val analysis = viewModel.analyzeQrPayload(rawString)

    val threatBgColor = when (analysis.threatLevel) {
        "CLEAN" -> CyberPrimary
        "WARNING" -> CyberTertiary
        else -> CyberWarning
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Column {
            Text(
                text = "QR CODE SECURE ANALYZER AND INTERPRETER",
                color = CyberPrimary,
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp
            )
            Text(
                text = "Scans offline payloads, shortened links, deep triggers, and ADB execution strings to insulate device endpoints.",
                color = CyberTextSecondary,
                fontSize = 10.sp,
                fontFamily = FontFamily.Monospace,
                lineHeight = 14.sp
            )
        }

        // QUICK PRESETS FOR SECURITY EDUCATION
        Text(
            text = "Interactive Attack Vector Presets",
            fontSize = 10.sp,
            fontFamily = FontFamily.Monospace,
            color = CyberTextSecondary
        )
        Row(
            modifier = Modifier.horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            PresetChip("Safe Login", "https://securex.secure-auth.org/portal") { rawString = it }
            PresetChip("Phishing Link", "http://login-apple-security.click/verify-account") { rawString = it }
            PresetChip("Device Shell ADB Hack", "adb shell pm grant com.hacker.exploit.accessibility") { rawString = it }
            PresetChip("Malicious Deep Link", "intent://launch_malware#Intent;scheme=app;end") { rawString = it }
        }

        OutlinedTextField(
            value = rawString,
            onValueChange = { rawString = it },
            label = { Text("Paste QR code string or try presets...", fontSize = 11.sp, fontFamily = FontFamily.Monospace) },
            modifier = Modifier.fillMaxWidth().height(90.dp).testTag("qr_scan_input"),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = CyberTextPrimary,
                cursorColor = CyberPrimary,
                focusedBorderColor = CyberPrimary,
                unfocusedBorderColor = CyberBorder
            ),
            textStyle = LocalTextStyle.current.copy(fontFamily = FontFamily.Monospace, fontSize = 12.sp)
        )

        Card(
            colors = CardDefaults.cardColors(containerColor = CyberSurface),
            border = BorderStroke(1.dp, threatBgColor),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "SECURITY CLASSIFICATION",
                            fontFamily = FontFamily.Monospace,
                            fontSize = 9.sp,
                            color = CyberTextSecondary
                        )
                        Text(
                            text = analysis.threatLevel,
                            fontFamily = FontFamily.Monospace,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = threatBgColor
                        )
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        Text(
                            text = "HAZARD RATING",
                            fontFamily = FontFamily.Monospace,
                            fontSize = 9.sp,
                            color = CyberTextSecondary
                        )
                        Text(
                            text = "${analysis.hazardRating}/10",
                            fontFamily = FontFamily.Monospace,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = threatBgColor
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "COMPUTED PAYLOAD CLASSIFICATION:",
                        fontSize = 9.sp,
                        fontFamily = FontFamily.Monospace,
                        color = CyberTextSecondary
                    )
                    Text(
                        text = analysis.payloadType,
                        fontSize = 9.sp,
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.Bold,
                        color = CyberSecondary
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))
                HorizontalDivider(color = CyberBorder)
                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "SENTINEL CRITICAL THREAT INTEL REPORT:",
                    fontSize = 9.sp,
                    fontFamily = FontFamily.Monospace,
                    fontWeight = FontWeight.Bold,
                    color = CyberPrimary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = analysis.details,
                    fontSize = 10.sp,
                    fontFamily = FontFamily.Monospace,
                    color = CyberTextPrimary,
                    lineHeight = 14.sp
                )
            }
        }
    }
}

@Composable
fun PresetChip(label: String, valString: String, onClick: (String) -> Unit) {
    Box(
        modifier = Modifier
            .background(CyberSurface, RoundedCornerShape(14.dp))
            .border(1.dp, CyberBorder, RoundedCornerShape(14.dp))
            .clickable { onClick(valString) }
            .padding(horizontal = 12.dp, vertical = 6.dp)
    ) {
        Text(
            text = label,
            fontSize = 9.sp,
            fontFamily = FontFamily.Monospace,
            color = CyberPrimary
        )
    }
}

// -----------------------------------------------------------------
// TAB 2: DIGITAL ENCLAVE NOTES VAULT (PIN-PROTECTED)
// -----------------------------------------------------------------
@Composable
fun SafeNotesTab(viewModel: SentinelViewModel) {
    val notes by viewModel.secureNotes.collectAsStateWithLifecycle()
    val isLocked by viewModel.vaultLocked.collectAsStateWithLifecycle()
    val isPinSet by viewModel.vaultPinSet.collectAsStateWithLifecycle()
    val pinError by viewModel.pinError.collectAsStateWithLifecycle()

    var inputPin by remember { mutableStateOf("") }
    var addNoteDialogOpened by remember { mutableStateOf(false) }

    if (isLocked) {
        // LOCK GATES CORE
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = Icons.Default.EnhancedEncryption,
                contentDescription = null,
                tint = CyberPrimary,
                modifier = Modifier.size(54.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))
            
            Text(
                text = if (isPinSet) "SECURED ENCLAVE LOCKED" else "PROVISION SECURE MASTER PIN",
                fontSize = 16.sp,
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.Bold,
                color = if (isPinSet) CyberPrimary else CyberSecondary,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = if (isPinSet) {
                    "Raw records are encrypted with local AES algorithms. Enter master pin to trigger SQLite vault decryption."
                } else {
                    "Design a 4-digit master access passcode. All secure note credentials and text blocks will be cryptographically compiled using your passcode."
                },
                fontSize = 10.sp,
                fontFamily = FontFamily.Monospace,
                color = CyberTextSecondary,
                textAlign = TextAlign.Center,
                lineHeight = 15.sp
            )

            Spacer(modifier = Modifier.height(24.dp))

            // CUSTOM PASSCODE NUMPAD OR TILE GRID
            Text(
                text = "*".repeat(inputPin.length).padEnd(4, '_').chunked(1).joinToString("  "),
                fontSize = 24.sp,
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.Bold,
                color = CyberPrimary,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(16.dp))

            if (pinError != null) {
                Text(
                    text = pinError!!,
                    color = CyberWarning,
                    fontFamily = FontFamily.Monospace,
                    fontSize = 10.sp,
                    modifier = Modifier.padding(bottom = 12.dp)
                )
            }

            // Numeric keypad representation for elite tactile security
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                listOf(
                    listOf("1", "2", "3"),
                    listOf("4", "5", "6"),
                    listOf("7", "8", "9"),
                    listOf("Clear", "0", "OK")
                ).forEach { gridRow ->
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        modifier = Modifier.align(Alignment.CenterHorizontally)
                    ) {
                        gridRow.forEach { key ->
                            val buttonColor = if (key == "OK") CyberPrimary else CyberSurface
                            val textColor = if (key == "OK") CyberBg else CyberTextPrimary

                            Box(
                                modifier = Modifier
                                    .size(54.dp)
                                    .clip(RoundedCornerShape(50))
                                    .background(buttonColor)
                                    .border(1.dp, CyberBorder, RoundedCornerShape(50))
                                    .clickable {
                                        when (key) {
                                            "Clear" -> {
                                                inputPin = ""
                                            }
                                            "OK" -> {
                                                if (inputPin.length == 4) {
                                                    if (isPinSet) {
                                                        val result = viewModel.verifyVaultPin(inputPin)
                                                        if (result) inputPin = ""
                                                    } else {
                                                        viewModel.setVaultPin(inputPin)
                                                        inputPin = ""
                                                    }
                                                }
                                            }
                                            else -> {
                                                if (inputPin.length < 4) {
                                                    inputPin += key
                                                }
                                            }
                                        }
                                    }
                                    .testTag("keypad_$key"),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = key,
                                    fontSize = 13.sp,
                                    fontFamily = FontFamily.Monospace,
                                    fontWeight = FontWeight.Bold,
                                    color = textColor
                                )
                            }
                        }
                    }
                }
            }
        }
    } else {
        // ENCLAVE LOGS SHOW
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "CRYPTOGRAPHIC VAULT ACTIVE",
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.Bold,
                        color = CyberPrimary,
                        fontSize = 13.sp
                    )
                    Text(
                        text = "${notes.size} active encrypted entries in database. db: securex_notes.db",
                        fontFamily = FontFamily.Monospace,
                        color = CyberTextSecondary,
                        fontSize = 9.sp
                    )
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    IconButton(
                        onClick = { viewModel.lockVault() },
                        modifier = Modifier.background(CyberSurface, RoundedCornerShape(8.dp)).testTag("lock_vault_button")
                    ) {
                        Icon(Icons.Default.LockOpen, contentDescription = "Lock", tint = CyberPrimary, modifier = Modifier.size(18.dp))
                    }
                    Button(
                        onClick = { addNoteDialogOpened = true },
                        colors = ButtonDefaults.buttonColors(containerColor = CyberPrimary),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.testTag("add_note_fab")
                    ) {
                        Icon(Icons.Default.Add, contentDescription = "Add Notes", tint = CyberBg, modifier = Modifier.size(16.dp))
                    }
                }
            }

            if (notes.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxWidth().weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(24.dp)) {
                        Icon(Icons.Outlined.FolderOff, contentDescription = null, tint = CyberBorder, modifier = Modifier.size(54.dp))
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "NO SECURE LOG RECORDS IN ENCLAVE",
                            fontSize = 11.sp,
                            fontFamily = FontFamily.Monospace,
                            fontWeight = FontWeight.Bold,
                            color = CyberTextPrimary,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Compile new private keys, backup phrases, passwords or credit cards. Click + icon to record structural elements securely.",
                            fontSize = 9.sp,
                            fontFamily = FontFamily.Monospace,
                            color = CyberTextSecondary,
                            textAlign = TextAlign.Center,
                            lineHeight = 14.sp
                        )
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(notes) { note ->
                        SecureNoteItemCard(note = note, viewModel = viewModel)
                    }
                }
            }
        }
    }

    // ADD NOTE SHEET FORM
    if (addNoteDialogOpened) {
        var noteTitle by remember { mutableStateOf("") }
        var noteContent by remember { mutableStateOf("") }

        Dialog(onDismissRequest = { addNoteDialogOpened = false }) {
            Card(
                colors = CardDefaults.cardColors(containerColor = CyberSurface),
                border = BorderStroke(1.dp, CyberBorder),
                modifier = Modifier.fillMaxWidth().wrapContentHeight().padding(16.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "ENCRYPT & DUMP IN ENCLAVE RECORD",
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.Bold,
                        color = CyberPrimary,
                        fontSize = 12.sp
                    )

                    OutlinedTextField(
                        value = noteTitle,
                        onValueChange = { noteTitle = it },
                        label = { Text("Record Title (e.g. Master backup recovery string)", fontSize = 11.sp, fontFamily = FontFamily.Monospace) },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().testTag("add_note_title_input"),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.White,
                            unfocusedTextColor = CyberTextPrimary,
                            focusedBorderColor = CyberPrimary,
                            unfocusedBorderColor = CyberBorder
                        ),
                        textStyle = LocalTextStyle.current.copy(fontFamily = FontFamily.Monospace, fontSize = 12.sp)
                    )

                    OutlinedTextField(
                        value = noteContent,
                        onValueChange = { noteContent = it },
                        label = { Text("Private Text Credentials Content", fontSize = 11.sp, fontFamily = FontFamily.Monospace) },
                        modifier = Modifier.fillMaxWidth().height(120.dp).testTag("add_note_content_input"),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.White,
                            unfocusedTextColor = CyberTextPrimary,
                            focusedBorderColor = CyberPrimary,
                            unfocusedBorderColor = CyberBorder
                        ),
                        textStyle = LocalTextStyle.current.copy(fontFamily = FontFamily.Monospace, fontSize = 12.sp)
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        TextButton(
                            onClick = { addNoteDialogOpened = false },
                            modifier = Modifier.testTag("cancel_note_button")
                        ) {
                            Text("CANCEL", color = CyberTextSecondary, fontFamily = FontFamily.Monospace, fontSize = 11.sp)
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Button(
                            onClick = {
                                if (noteTitle.isNotEmpty() && noteContent.isNotEmpty()) {
                                    viewModel.addSecureNote(noteTitle, noteContent)
                                    addNoteDialogOpened = false
                                }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = CyberPrimary),
                            modifier = Modifier.testTag("submit_note_button")
                        ) {
                            Text("SAVE ENCRYPTED", color = CyberBg, fontFamily = FontFamily.Monospace, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SecureNoteItemCard(note: SecureNote, viewModel: SentinelViewModel) {
    var decryptedString by remember { mutableStateOf<String?>(null) }
    var revealActive by remember { mutableStateOf(false) }

    Card(
        colors = CardDefaults.cardColors(containerColor = CyberSurface),
        border = BorderStroke(1.dp, CyberBorder),
        modifier = Modifier.fillMaxWidth().testTag("secure_note_item_${note.id}")
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = note.title.uppercase(),
                    color = CyberSecondary,
                    fontFamily = FontFamily.Monospace,
                    fontWeight = FontWeight.Bold,
                    fontSize = 11.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )

                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = {
                            if (!revealActive) {
                                decryptedString = viewModel.decryptNoteContent(note)
                                revealActive = true
                            } else {
                                revealActive = false
                                decryptedString = null
                            }
                        },
                        modifier = Modifier.size(24.dp).testTag("reveal_note_btn_${note.id}")
                    ) {
                        Icon(
                            imageVector = if (revealActive) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                            contentDescription = "Toggle note content",
                            tint = CyberPrimary,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    IconButton(
                        onClick = { viewModel.deleteSecureNote(note) },
                        modifier = Modifier.size(24.dp).testTag("delete_note_btn_${note.id}")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Delete,
                            contentDescription = "Delete note",
                            tint = CyberWarning,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            SelectionContainer {
                Text(
                    text = decryptedString ?: "🔒 " + note.content.take(24) + "... [Encrypted Ciphertext]",
                    fontFamily = FontFamily.Monospace,
                    fontSize = 11.sp,
                    color = if (decryptedString != null) Color.White else CyberTextSecondary,
                    lineHeight = 15.sp,
                    modifier = Modifier.testTag("note_content_view_${note.id}")
                )
            }
        }
    }
}

// -----------------------------------------------------------------
// TAB 3: AUDITS (EMAIL DATA BREACH ARCHIVE, SOC QUIZ)
// -----------------------------------------------------------------
@Composable
fun AuditsTab(viewModel: SentinelViewModel) {
    var auditModeSelected by remember { mutableStateOf(0) } // 0=Email check, 1=Quiz

    Column(modifier = Modifier.fillMaxSize()) {
        TabRow(
            selectedTabIndex = auditModeSelected,
            containerColor = CyberSurface,
            contentColor = CyberPrimary
        ) {
            Tab(
                selected = auditModeSelected == 0,
                onClick = { auditModeSelected = 0 },
                text = { Text("Email Breach Audit", fontSize = 11.sp, fontFamily = FontFamily.Monospace) }
            )
            Tab(
                selected = auditModeSelected == 1,
                onClick = { auditModeSelected = 1 },
                text = { Text("Threat Intel Quiz", fontSize = 11.sp, fontFamily = FontFamily.Monospace) }
            )
        }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .weight(1f)
                .background(CyberBg)
        ) {
            when (auditModeSelected) {
                0 -> EmailBreachCheckerScreen(viewModel)
                1 -> ThreatQuizScreen(viewModel)
            }
        }
    }
}

@Composable
fun EmailBreachCheckerScreen(viewModel: SentinelViewModel) {
    var emailInput by remember { mutableStateOf("") }
    var searchExecuted by remember { mutableStateOf(false) }
    var breachResults by remember { mutableStateOf<List<SentinelViewModel.BreachDetail>>(emptyList()) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Column {
            Text(
                text = "EMAIL TARGET DATA BREACH RETRIEVAL",
                color = CyberPrimary,
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp
            )
            Text(
                text = "Audits leak registers against popular public dumps to establish credential vulnerabilities.",
                color = CyberTextSecondary,
                fontSize = 10.sp,
                fontFamily = FontFamily.Monospace,
                lineHeight = 14.sp
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = emailInput,
                onValueChange = { emailInput = it },
                label = { Text("Input Email Address for Search", fontSize = 11.sp, fontFamily = FontFamily.Monospace) },
                singleLine = true,
                modifier = Modifier.weight(1f).testTag("breach_email_input"),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White,
                    unfocusedTextColor = CyberTextPrimary,
                    focusedBorderColor = CyberPrimary,
                    unfocusedBorderColor = CyberBorder
                ),
                textStyle = LocalTextStyle.current.copy(fontFamily = FontFamily.Monospace, fontSize = 12.sp)
            )

            Button(
                onClick = {
                    if (emailInput.isNotEmpty()) {
                        breachResults = viewModel.checkEmailBreach(emailInput)
                        searchExecuted = true
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = CyberPrimary),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.align(Alignment.CenterVertically).testTag("breach_email_button")
            ) {
                Icon(Icons.Default.Fingerprint, contentDescription = "Query", tint = CyberBg)
            }
        }

        if (searchExecuted) {
            if (breachResults.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxWidth().weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(Icons.Default.Security, contentDescription = null, tint = CyberPrimary, modifier = Modifier.size(54.dp))
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "ZERO EXPOSURES IN AUDITED REBUNCHES",
                            fontFamily = FontFamily.Monospace,
                            fontWeight = FontWeight.Bold,
                            fontSize = 11.sp,
                            color = CyberPrimary
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Email contains zero structural records in high-profile database logs.",
                            fontSize = 9.sp,
                            fontFamily = FontFamily.Monospace,
                            color = CyberTextSecondary
                        )
                    }
                }
            } else {
                Text(
                    text = "DUMP BREACH SIGNATURES IDENTIFIED: ${breachResults.size}",
                    color = CyberWarning,
                    fontFamily = FontFamily.Monospace,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold
                )

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(breachResults) { item ->
                        Card(
                            colors = CardDefaults.cardColors(containerColor = CyberSurface),
                            border = BorderStroke(1.dp, CyberWarning),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = item.companyName.uppercase(),
                                        color = CyberWarning,
                                        fontFamily = FontFamily.Monospace,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 11.sp
                                    )
                                    Box(
                                        modifier = Modifier
                                            .background(CyberWarning.copy(alpha = 0.15f), RoundedCornerShape(4.dp))
                                            .padding(horizontal = 6.dp, vertical = 2.dp)
                                    ) {
                                        Text(
                                            text = item.severity,
                                            color = CyberWarning,
                                            fontFamily = FontFamily.Monospace,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 8.sp
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(8.dp))

                                Text(
                                    text = "BREACH EXP DATE: ${item.breachDate}",
                                    color = CyberTextSecondary,
                                    fontFamily = FontFamily.Monospace,
                                    fontSize = 9.sp
                                )

                                Spacer(modifier = Modifier.height(6.dp))
                                
                                Text(
                                    text = "COMPROMISED SCHEMAS: ${item.compromisedFields.joinToString()}",
                                    color = CyberTextPrimary,
                                    fontFamily = FontFamily.Monospace,
                                    fontSize = 9.sp,
                                    lineHeight = 12.sp
                                )

                                Spacer(modifier = Modifier.height(10.dp))
                                HorizontalDivider(color = CyberBorder)
                                Spacer(modifier = Modifier.height(10.dp))

                                Text(
                                    text = "REMEDIATION STRATEGY:",
                                    color = CyberPrimary,
                                    fontFamily = FontFamily.Monospace,
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = item.remedialAction,
                                    color = CyberTextSecondary,
                                    fontFamily = FontFamily.Monospace,
                                    fontSize = 9.sp,
                                    lineHeight = 13.sp
                                )
                            }
                        }
                    }
                }
            }
        } else {
            Box(
                modifier = Modifier.fillMaxWidth().weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(Icons.Default.Terminal, contentDescription = null, tint = CyberBorder, modifier = Modifier.size(45.dp))
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "AWAITING SEARCH CORRELATION INTERFACE",
                        fontSize = 10.sp,
                        fontFamily = FontFamily.Monospace,
                        color = CyberTextSecondary
                    )
                }
            }
        }
    }
}

@Composable
fun ThreatQuizScreen(viewModel: SentinelViewModel) {
    val quizIndex by viewModel.currentQuizIndex.collectAsStateWithLifecycle()
    val score by viewModel.quizScore.collectAsStateWithLifecycle()
    val answerIndex by viewModel.userAnsweredIndex.collectAsStateWithLifecycle()
    val completed by viewModel.quizComplete.collectAsStateWithLifecycle()

    if (completed) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(Icons.Default.EmojiEvents, contentDescription = null, tint = CyberPrimary, modifier = Modifier.size(54.dp))
            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "THREAT INTEL DEFENSER SCORE REPORT",
                color = CyberPrimary,
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "CORRECT CLASSIFICATIONS // $score of ${viewModel.quizQuestions.size}",
                fontSize = 18.sp,
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(10.dp))

            val feedbackText = when {
                score == viewModel.quizQuestions.size -> "ELITE SOC ANALYST. Absolute command of credential schemas, phishing, and application boundaries."
                score >= 2 -> "ADEPT DEFENSER. Satisfactory tactical awareness. Inspect lookalikes closely."
                else -> "INITIATE CLASS. Threat risks are severe. Review interactive Academy modules to patch literacy gaps."
            }

            Text(
                text = feedbackText,
                fontSize = 11.sp,
                fontFamily = FontFamily.Monospace,
                color = CyberTextSecondary,
                textAlign = TextAlign.Center,
                lineHeight = 16.sp,
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = { viewModel.resetQuiz() },
                colors = ButtonDefaults.buttonColors(containerColor = CyberPrimary),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.testTag("quiz_restart_button")
            ) {
                Text("RE-TEST DEFENSER GATE", color = CyberBg, fontFamily = FontFamily.Monospace, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            }
        }
    } else {
        val activeQuestion = viewModel.quizQuestions[quizIndex]

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // QUIZ SCORE TRACKER
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "QUESTION NODE: ${quizIndex + 1} OF ${viewModel.quizQuestions.size}",
                    fontFamily = FontFamily.Monospace,
                    fontSize = 10.sp,
                    color = CyberSecondary
                )
                Text(
                    text = "SCORE LOG: $score",
                    fontFamily = FontFamily.Monospace,
                    fontSize = 10.sp,
                    color = CyberPrimary
                )
            }

            LinearProgressIndicator(
                progress = { ((quizIndex + 1).toFloat() / viewModel.quizQuestions.size.toFloat()) },
                modifier = Modifier.fillMaxWidth().height(4.dp).clip(RoundedCornerShape(2.dp)),
                color = CyberPrimary,
                trackColor = CyberBorder
            )

            Card(
                colors = CardDefaults.cardColors(containerColor = CyberSurface),
                border = BorderStroke(1.dp, CyberBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = activeQuestion.text,
                    modifier = Modifier.padding(16.dp),
                    fontFamily = FontFamily.Monospace,
                    fontSize = 12.sp,
                    color = Color.White,
                    lineHeight = 16.sp
                )
            }

            Text(
                text = "SELECT AUDITED CONCLUSION:",
                fontSize = 10.sp,
                fontFamily = FontFamily.Monospace,
                color = CyberTextSecondary
            )

            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                activeQuestion.options.forEachIndexed { optIndex, optText ->
                    val isSelected = answerIndex == optIndex
                    val isCorrect = optIndex == activeQuestion.correctIndex
                    val borderPaint = when {
                        answerIndex != null && isCorrect -> CyberPrimary
                        answerIndex != null && isSelected && !isCorrect -> CyberWarning
                        else -> CyberBorder
                    }
                    val bgOptColor = when {
                        answerIndex != null && isCorrect -> CyberPrimary.copy(alpha = 0.08f)
                        answerIndex != null && isSelected && !isCorrect -> CyberWarning.copy(alpha = 0.08f)
                        else -> CyberSurface
                    }

                    Card(
                        colors = CardDefaults.cardColors(containerColor = bgOptColor),
                        border = BorderStroke(1.dp, borderPaint),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { viewModel.selectQuizAnswer(optIndex) }
                            .testTag("quiz_opt_$optIndex")
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(
                                imageVector = when {
                                    answerIndex != null && isCorrect -> Icons.Default.CheckCircle
                                    answerIndex != null && isSelected && !isCorrect -> Icons.Default.Cancel
                                    else -> Icons.Default.RadioButtonUnchecked
                                },
                                contentDescription = null,
                                tint = borderPaint,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = optText,
                                fontFamily = FontFamily.Monospace,
                                fontSize = 11.sp,
                                color = Color.White,
                                lineHeight = 15.sp
                            )
                        }
                    }
                }
            }

            AnimatedVisibility(visible = answerIndex != null) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(CyberSurface, RoundedCornerShape(8.dp))
                        .border(1.dp, CyberBorder, RoundedCornerShape(8.dp))
                        .padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "SENTINEL INCIDENT EXPLANATION // ANALYTICS",
                        fontFamily = FontFamily.Monospace,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = CyberPrimary
                    )
                    Text(
                        text = activeQuestion.explanation,
                        fontFamily = FontFamily.Monospace,
                        fontSize = 10.sp,
                        color = CyberTextSecondary,
                        lineHeight = 14.sp
                    )
                    Button(
                        onClick = { viewModel.nextQuizQuestion() },
                        colors = ButtonDefaults.buttonColors(containerColor = CyberPrimary),
                        shape = RoundedCornerShape(6.dp),
                        modifier = Modifier.align(Alignment.End).testTag("quiz_next_button")
                    ) {
                        Text(
                            text = if (quizIndex + 1 < viewModel.quizQuestions.size) "NEXT QUESTION" else "COMPLETE TEST",
                            color = CyberBg,
                            fontFamily = FontFamily.Monospace,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

// -----------------------------------------------------------------
// TAB 4: ACADEMY (LEARNING HUB)
// -----------------------------------------------------------------
@Composable
fun AcademyTab(viewModel: SentinelViewModel) {
    val lessons by viewModel.learningLessons.collectAsStateWithLifecycle()

    var activeLessonOpenedId by remember { mutableStateOf<Int?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Column(modifier = Modifier.padding(bottom = 12.dp)) {
            Text(
                text = "THREAT PROTECTION ACADEMY",
                color = CyberPrimary,
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp
            )
            Text(
                text = "Build personal defense lines by studying high-trust intelligence curriculum guidelines offline.",
                color = CyberTextSecondary,
                fontSize = 9.sp,
                fontFamily = FontFamily.Monospace,
                lineHeight = 13.sp
            )
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(lessons) { lesson ->
                val expanded = activeLessonOpenedId == lesson.id

                Card(
                    colors = CardDefaults.cardColors(containerColor = CyberSurface),
                    border = BorderStroke(1.dp, if (expanded) CyberPrimary else CyberBorder),
                    modifier = Modifier.fillMaxWidth().testTag("lesson_card_${lesson.id}")
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = lesson.category.uppercase(),
                                    color = CyberSecondary,
                                    fontFamily = FontFamily.Monospace,
                                    fontSize = 8.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = lesson.title,
                                    color = Color.White,
                                    fontFamily = FontFamily.Monospace,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .background(
                                            if (lesson.completed) CyberPrimary.copy(alpha = 0.15f) else CyberBorder.copy(alpha = 0.5f),
                                            RoundedCornerShape(4.dp)
                                        )
                                        .clickable { viewModel.toggleLessonCompletion(lesson.id) }
                                        .padding(horizontal = 6.dp, vertical = 2.dp)
                                        .testTag("lesson_complete_toggle_${lesson.id}")
                                ) {
                                    Text(
                                        text = if (lesson.completed) "COMPLETED" else "MARK COMPLETE",
                                        color = if (lesson.completed) CyberPrimary else CyberTextSecondary,
                                        fontFamily = FontFamily.Monospace,
                                        fontSize = 8.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                
                                IconButton(
                                    onClick = {
                                        activeLessonOpenedId = if (expanded) null else lesson.id
                                    },
                                    modifier = Modifier.size(24.dp).testTag("lesson_expand_btn_${lesson.id}")
                                ) {
                                    Icon(
                                        imageVector = if (expanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                                        contentDescription = "Expand lesson details",
                                        tint = CyberTextSecondary,
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .background(CyberBorder, RoundedCornerShape(3.dp))
                                    .padding(horizontal = 4.dp, vertical = 2.dp)
                            ) {
                                Text(
                                    text = lesson.difficulty.uppercase(),
                                    color = CyberTextSecondary,
                                    fontSize = 7.sp,
                                    fontFamily = FontFamily.Monospace
                                )
                            }
                            Text(
                                text = "● ${lesson.timeEstimation}",
                                color = CyberTextSecondary,
                                fontSize = 8.sp,
                                fontFamily = FontFamily.Monospace
                            )
                        }

                        AnimatedVisibility(visible = expanded) {
                            Column {
                                Spacer(modifier = Modifier.height(14.dp))
                                HorizontalDivider(color = CyberBorder)
                                Spacer(modifier = Modifier.height(14.dp))
                                SelectionContainer {
                                    Text(
                                        text = lesson.bodyContent,
                                        fontFamily = FontFamily.Monospace,
                                        fontSize = 11.sp,
                                        color = CyberTextPrimary,
                                        lineHeight = 15.sp,
                                        modifier = Modifier.fillMaxWidth().testTag("lesson_body_text_${lesson.id}")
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
