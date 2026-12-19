package com.sednium.kryptonide.ui.packages

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.composables.icons.lucide.*
import com.sednium.kryptonide.ui.theme.KryptonColorPalette
import com.sednium.kryptonide.ui.theme.LocalKryptonColors
import kotlinx.coroutines.launch

enum class PackagesSubTab(val label: String) {
    BROWSE("Browse"),
    INSTALLED("Installed"),
    UPDATES("Updates")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PackagesPanel(
    initialTab: PackagesSubTab = PackagesSubTab.BROWSE
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val colors = LocalKryptonColors.current

    var activeSubTab by remember { mutableStateOf(initialTab) }
    var searchQuery by remember { mutableStateOf("") }
    var activeCategory by remember { mutableStateOf(PackageCategory.ALL) }
    var customPkgName by remember { mutableStateOf("") }
    var customEcosystem by remember { mutableStateOf(PackageEcosystem.NPM) }

    var installedList by remember { mutableStateOf<List<InstalledPackageInfo>>(emptyList()) }
    var busyIds by remember { mutableStateOf<Set<String>>(emptySet()) }
    var isCheckingUpdates by remember { mutableStateOf(false) }
    var updateProgressText by remember { mutableStateOf("") }
    var statusBanner by remember { mutableStateOf<String?>(null) }

    val installedMap = remember(installedList) { installedList.associateBy { it.id } }
    val updatesAvailable = remember(installedList) { installedList.filter { it.hasUpdate } }

    LaunchedEffect(Unit) {
        installedList = PackageInstaller.getInstalledPackages()
    }

    val filteredCatalog = remember(searchQuery, activeCategory) {
        PackageCatalog.search(searchQuery, activeCategory)
    }

    fun installPkg(pkg: CatalogPackage) {
        if (busyIds.contains(pkg.id)) return
        busyIds = busyIds + pkg.id
        statusBanner = null
        scope.launch {
            val res = PackageInstaller.installCatalogPackage(context, pkg) { line ->
                statusBanner = line
            }
            installedList = PackageInstaller.getInstalledPackages()
            busyIds = busyIds - pkg.id
            res.onSuccess {
                statusBanner = "✓ Installed ${it.name}@${it.installedVersion}"
            }.onFailure {
                statusBanner = "! Error: ${it.message}"
            }
        }
    }

    fun installCustom() {
        val raw = customPkgName.trim()
        if (raw.isEmpty()) return
        val prefix = when (customEcosystem) {
            PackageEcosystem.NPM -> "npm"
            PackageEcosystem.PYTHON -> "py"
            PackageEcosystem.RUST -> "rs"
            PackageEcosystem.GO -> "go"
            PackageEcosystem.CPP -> "cpp"
            PackageEcosystem.PHP -> "php"
            PackageEcosystem.TERMUX -> "termux"
        }
        val pkg = PackageCatalog.findByName(raw, customEcosystem) ?: CatalogPackage(
            id = "$prefix:$raw",
            name = raw,
            ecosystem = customEcosystem,
            category = PackageCategory.ALL,
            description = "Custom ${customEcosystem.label} package",
            defaultVersion = "latest"
        )
        customPkgName = ""
        installPkg(pkg)
    }

    fun checkUpdates() {
        if (isCheckingUpdates) return
        isCheckingUpdates = true
        updateProgressText = "Checking live registries…"
        scope.launch {
            val updated = PackageInstaller.checkForUpdates { done, total ->
                updateProgressText = "Checking $done / $total…"
            }
            installedList = updated
            val count = updated.count { it.hasUpdate }
            updateProgressText = if (count > 0) "$count update(s) available" else "All packages up to date"
            isCheckingUpdates = false
        }
    }

    fun updateSingle(info: InstalledPackageInfo) {
        val catalogMatch = PackageCatalog.findByName(info.name, info.ecosystem) ?: CatalogPackage(
            id = info.id,
            name = info.name,
            ecosystem = info.ecosystem,
            category = PackageCategory.ALL,
            description = "${info.ecosystem.label} package",
            defaultVersion = info.latestVersion ?: info.installedVersion
        )
        installPkg(catalogMatch)
    }

    fun updateAll() {
        val outdated = updatesAvailable
        if (outdated.isEmpty()) return
        scope.launch {
            outdated.forEach { updateSingle(it) }
        }
    }

    fun uninstallSingle(info: InstalledPackageInfo) {
        if (busyIds.contains(info.id)) return
        busyIds = busyIds + info.id
        scope.launch {
            PackageInstaller.uninstallPackage(info)
            installedList = PackageInstaller.getInstalledPackages()
            busyIds = busyIds - info.id
            statusBanner = "Removed ${info.name}"
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.Background)
    ) {
        // ── Sub-Tab Bar (Browse | Installed | Updates) ────────────────────────
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(colors.Surface)
                .padding(horizontal = 12.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            PackagesSubTab.entries.forEach { tab ->
                val selected = activeSubTab == tab
                val badgeCount = when (tab) {
                    PackagesSubTab.BROWSE -> filteredCatalog.size
                    PackagesSubTab.INSTALLED -> installedList.size
                    PackagesSubTab.UPDATES -> updatesAvailable.size
                }
                Row(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(8.dp))
                        .background(if (selected) colors.Primary.copy(alpha = 0.16f) else Color.Transparent)
                        .border(
                            width = 1.dp,
                            color = if (selected) colors.Primary else colors.Border.copy(alpha = 0.5f),
                            shape = RoundedCornerShape(8.dp)
                        )
                        .clickable { activeSubTab = tab }
                        .padding(vertical = 7.dp, horizontal = 6.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = tab.label,
                        color = if (selected) colors.Primary else colors.Muted,
                        fontSize = 11.sp,
                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                        maxLines = 1
                    )
                    if (badgeCount > 0) {
                        Spacer(Modifier.width(4.dp))
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .background(
                                    if (tab == PackagesSubTab.UPDATES) colors.Secondary.copy(alpha = 0.2f)
                                    else colors.Border.copy(alpha = 0.45f)
                                )
                                .padding(horizontal = 4.dp, vertical = 1.dp)
                        ) {
                            Text(
                                text = "$badgeCount",
                                color = if (tab == PackagesSubTab.UPDATES) colors.Secondary else colors.OnSurface,
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }

        HorizontalDivider(color = colors.Border, thickness = 0.5.dp)

        // ── Status Toast Banner ───────────────────────────────────────────────
        statusBanner?.let { msg ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(colors.Primary.copy(alpha = 0.1f))
                    .padding(horizontal = 12.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = msg,
                    color = colors.OnBackground,
                    fontSize = 11.sp,
                    fontFamily = FontFamily.Monospace,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )
                IconButton(onClick = { statusBanner = null }, modifier = Modifier.size(22.dp)) {
                    Icon(Lucide.X, "Dismiss", tint = colors.Muted, modifier = Modifier.size(13.dp))
                }
            }
        }

        when (activeSubTab) {
            PackagesSubTab.BROWSE -> {
                // Search
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("Search remotion, react, python, termux…", color = colors.Muted, fontSize = 12.sp) },
                    leadingIcon = { Icon(Lucide.Search, null, tint = colors.Muted, modifier = Modifier.size(16.dp)) },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(Lucide.X, "Clear", tint = colors.Muted, modifier = Modifier.size(14.dp))
                            }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    singleLine = true,
                    shape = RoundedCornerShape(10.dp),
                    colors = TextFieldDefaults.outlinedTextFieldColors(
                        containerColor = colors.Surface,
                        focusedBorderColor = colors.Primary,
                        unfocusedBorderColor = colors.Border,
                        textColor = colors.OnBackground
                    )
                )

                // Quick Custom Install Bar
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp)
                        .padding(bottom = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .background(colors.Surface)
                            .border(1.dp, colors.Border, RoundedCornerShape(8.dp))
                            .clickable {
                                val list = PackageEcosystem.entries
                                customEcosystem = list[(list.indexOf(customEcosystem) + 1) % list.size]
                            }
                            .padding(horizontal = 8.dp, vertical = 10.dp)
                    ) {
                        Text(
                            text = customEcosystem.label,
                            color = colors.Primary,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    OutlinedTextField(
                        value = customPkgName,
                        onValueChange = { customPkgName = it },
                        placeholder = { Text("Custom pkg (e.g. remotion)", color = colors.Muted, fontSize = 11.sp) },
                        singleLine = true,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(8.dp),
                        colors = TextFieldDefaults.outlinedTextFieldColors(
                            containerColor = colors.Surface,
                            focusedBorderColor = colors.Primary,
                            unfocusedBorderColor = colors.Border,
                            textColor = colors.OnBackground
                        )
                    )
                    Button(
                        onClick = { installCustom() },
                        enabled = customPkgName.isNotBlank(),
                        shape = RoundedCornerShape(8.dp),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 10.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = colors.Primary)
                    ) {
                        Icon(Lucide.Download, null, modifier = Modifier.size(14.dp))
                    }
                }

                // Category Chips
                LazyRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp),
                    contentPadding = PaddingValues(horizontal = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    items(PackageCategory.entries) { cat ->
                        val selected = activeCategory == cat
                        FilterChip(
                            selected = selected,
                            onClick = { activeCategory = cat },
                            label = { Text(cat.label, fontSize = 11.sp) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = colors.Primary.copy(alpha = 0.2f),
                                selectedLabelColor = colors.Primary
                            )
                        )
                    }
                }

                // Package List
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(filteredCatalog, key = { it.id }) { pkg ->
                        val installed = installedMap[pkg.id]
                        CatalogPackageCard(
                            pkg = pkg,
                            installed = installed,
                            isBusy = busyIds.contains(pkg.id),
                            colors = colors,
                            onInstall = { installPkg(pkg) },
                            onRemove = { installed?.let { uninstallSingle(it) } }
                        )
                    }
                    item { Spacer(Modifier.height(24.dp)) }
                }
            }

            PackagesSubTab.INSTALLED -> {
                if (installedList.isEmpty()) {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(Lucide.Package, null, tint = colors.Muted, modifier = Modifier.size(36.dp))
                            Spacer(Modifier.height(8.dp))
                            Text("No packages installed yet", color = colors.Muted, fontSize = 13.sp)
                            Text("Browse the catalog to install packages", color = colors.Muted.copy(alpha = 0.7f), fontSize = 11.sp)
                        }
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(installedList, key = { it.id }) { info ->
                            InstalledPackageCard(
                                info = info,
                                isBusy = busyIds.contains(info.id),
                                colors = colors,
                                onUpdate = { updateSingle(info) },
                                onRemove = { uninstallSingle(info) }
                            )
                        }
                    }
                }
            }

            PackagesSubTab.UPDATES -> {
                // Header Actions
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Package Updates",
                            color = colors.OnBackground,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = updateProgressText.ifBlank { "Check npm, PyPI & crates.io for latest versions" },
                            color = colors.Muted,
                            fontSize = 11.sp
                        )
                    }
                    OutlinedButton(
                        onClick = { checkUpdates() },
                        enabled = !isCheckingUpdates,
                        shape = RoundedCornerShape(8.dp),
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp)
                    ) {
                        if (isCheckingUpdates) {
                            CircularProgressIndicator(modifier = Modifier.size(13.dp), strokeWidth = 2.dp)
                        } else {
                            Icon(Lucide.RefreshCw, null, modifier = Modifier.size(13.dp))
                        }
                        Spacer(Modifier.width(5.dp))
                        Text("Check", fontSize = 11.sp)
                    }
                    if (updatesAvailable.isNotEmpty()) {
                        Button(
                            onClick = { updateAll() },
                            shape = RoundedCornerShape(8.dp),
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = colors.Primary)
                        ) {
                            Text("Update All (${updatesAvailable.size})", fontSize = 11.sp)
                        }
                    }
                }

                HorizontalDivider(color = colors.Border, thickness = 0.5.dp)

                if (updatesAvailable.isEmpty()) {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(Lucide.CircleCheck, null, tint = colors.Primary.copy(alpha = 0.7f), modifier = Modifier.size(36.dp))
                            Spacer(Modifier.height(8.dp))
                            Text(
                                text = if (updateProgressText.isBlank()) "Tap Check to scan registries" else "Everything is up to date",
                                color = colors.Muted,
                                fontSize = 13.sp
                            )
                        }
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(updatesAvailable, key = { it.id }) { info ->
                            InstalledPackageCard(
                                info = info,
                                isBusy = busyIds.contains(info.id),
                                colors = colors,
                                onUpdate = { updateSingle(info) },
                                onRemove = { uninstallSingle(info) }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CatalogPackageCard(
    pkg: CatalogPackage,
    installed: InstalledPackageInfo?,
    isBusy: Boolean,
    colors: KryptonColorPalette,
    onInstall: () -> Unit,
    onRemove: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(colors.Surface)
            .border(1.dp, colors.Border.copy(alpha = 0.6f), RoundedCornerShape(12.dp))
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = pkg.name,
                        color = colors.OnBackground,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        fontFamily = FontFamily.Monospace,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    EcosystemBadge(pkg.ecosystem, colors)
                }
                Text(
                    text = "v${installed?.installedVersion ?: pkg.defaultVersion}",
                    color = colors.Muted,
                    fontSize = 10.sp,
                    fontFamily = FontFamily.Monospace
                )
            }

            if (isBusy) {
                CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp, color = colors.Primary)
            } else if (installed != null) {
                if (installed.hasUpdate) {
                    Button(
                        onClick = onInstall,
                        shape = RoundedCornerShape(8.dp),
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                        modifier = Modifier.height(30.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = colors.Secondary)
                    ) {
                        Text("Update", fontSize = 11.sp)
                    }
                } else {
                    OutlinedButton(
                        onClick = onRemove,
                        shape = RoundedCornerShape(8.dp),
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                        modifier = Modifier.height(30.dp)
                    ) {
                        Text("Installed", fontSize = 11.sp, color = colors.Primary)
                    }
                }
            } else {
                Button(
                    onClick = onInstall,
                    shape = RoundedCornerShape(8.dp),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                    modifier = Modifier.height(30.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = colors.Primary)
                ) {
                    Text("Install", fontSize = 11.sp)
                }
            }
        }

        Text(
            text = pkg.description,
            color = colors.OnSurface.copy(alpha = 0.8f),
            fontSize = 11.sp,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )

        if (pkg.requiresNativeRuntime && !pkg.runtimeNote.isNullOrBlank()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(6.dp))
                    .background(Color(0xFFF59E0B).copy(alpha = 0.12f))
                    .padding(horizontal = 8.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(Lucide.TriangleAlert, null, tint = Color(0xFFF59E0B), modifier = Modifier.size(12.dp))
                Text(
                    text = pkg.runtimeNote,
                    color = Color(0xFFF59E0B),
                    fontSize = 10.sp,
                    maxLines = 2
                )
            }
        }
    }
}

@Composable
private fun InstalledPackageCard(
    info: InstalledPackageInfo,
    isBusy: Boolean,
    colors: KryptonColorPalette,
    onUpdate: () -> Unit,
    onRemove: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(colors.Surface)
            .border(1.dp, colors.Border.copy(alpha = 0.6f), RoundedCornerShape(12.dp))
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = info.name,
                    color = colors.OnBackground,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    fontFamily = FontFamily.Monospace
                )
                EcosystemBadge(info.ecosystem, colors)
            }
            val verText = if (info.hasUpdate && info.latestVersion != null) {
                "v${info.installedVersion} → v${info.latestVersion}"
            } else {
                "v${info.installedVersion}"
            }
            Text(
                text = verText,
                color = if (info.hasUpdate) colors.Secondary else colors.Muted,
                fontSize = 11.sp,
                fontFamily = FontFamily.Monospace,
                fontWeight = if (info.hasUpdate) FontWeight.Bold else FontWeight.Normal
            )
        }

        if (isBusy) {
            CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp, color = colors.Primary)
        } else {
            if (info.hasUpdate) {
                Button(
                    onClick = onUpdate,
                    shape = RoundedCornerShape(8.dp),
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                    modifier = Modifier.height(30.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = colors.Secondary)
                ) {
                    Text("Update", fontSize = 11.sp)
                }
            }
            IconButton(onClick = onRemove, modifier = Modifier.size(30.dp)) {
                Icon(Lucide.Trash2, "Remove", tint = colors.Muted, modifier = Modifier.size(15.dp))
            }
        }
    }
}

@Composable
private fun EcosystemBadge(ecosystem: PackageEcosystem, colors: KryptonColorPalette) {
    val bgColor = when (ecosystem) {
        PackageEcosystem.NPM -> Color(0xFFCB3837).copy(alpha = 0.16f)
        PackageEcosystem.PYTHON -> Color(0xFF3776AB).copy(alpha = 0.18f)
        PackageEcosystem.RUST -> Color(0xFFDEA584).copy(alpha = 0.2f)
        PackageEcosystem.GO -> Color(0xFF00ADD8).copy(alpha = 0.16f)
        PackageEcosystem.CPP -> Color(0xFF659AD2).copy(alpha = 0.18f)
        PackageEcosystem.PHP -> Color(0xFF777BB4).copy(alpha = 0.18f)
        PackageEcosystem.TERMUX -> Color(0xFF10B981).copy(alpha = 0.18f)
    }
    val fgColor = when (ecosystem) {
        PackageEcosystem.NPM -> Color(0xFFEF5350)
        PackageEcosystem.PYTHON -> Color(0xFF64B5F6)
        PackageEcosystem.RUST -> Color(0xFFFFB74D)
        PackageEcosystem.GO -> Color(0xFF4DD0E1)
        PackageEcosystem.CPP -> Color(0xFF90CAF9)
        PackageEcosystem.PHP -> Color(0xFFB39DDB)
        PackageEcosystem.TERMUX -> Color(0xFF34D399)
    }
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(4.dp))
            .background(bgColor)
            .padding(horizontal = 5.dp, vertical = 1.dp)
    ) {
        Text(
            text = ecosystem.label,
            color = fgColor,
            fontSize = 9.sp,
            fontWeight = FontWeight.Bold
        )
    }
}
