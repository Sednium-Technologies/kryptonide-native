package com.sednium.kryptonide.ui.packages

import org.junit.Assert.*
import org.junit.Test

class PackageCatalogAndRegistryTest {

    @Test
    fun catalogContainsAllMajorEcosystems() {
        val ecosystems = PackageCatalog.allPackages.map { it.ecosystem }.toSet()
        for (eco in PackageEcosystem.entries) {
            assertTrue("Missing ecosystem $eco in PackageCatalog", ecosystems.contains(eco))
        }
    }

    @Test
    fun catalogIdsAreUnique() {
        val ids = PackageCatalog.allPackages.map { it.id }
        assertEquals("Duplicate package IDs found in PackageCatalog", ids.size, ids.toSet().size)
    }

    @Test
    fun remotionPackagesPresentWithRuntimeNotes() {
        val remotion = PackageCatalog.findByName("remotion", PackageEcosystem.NPM)
        assertNotNull("remotion should exist in catalog", remotion)
        assertTrue("remotion must indicate native runtime requirement", remotion!!.requiresNativeRuntime)
        assertFalse(remotion.runtimeNote.isNullOrBlank())

        val remotionCli = PackageCatalog.findByName("@remotion/cli", PackageEcosystem.NPM)
        assertNotNull("@remotion/cli should exist in catalog", remotionCli)
        assertTrue(remotionCli!!.requiresNativeRuntime)
    }

    @Test
    fun searchFiltersByQueryAndCategory() {
        val videoResults = PackageCatalog.search("remotion", PackageCategory.VIDEO_MEDIA)
        assertTrue("Expected multiple remotion packages", videoResults.size >= 5)

        val termuxFfmpeg = PackageCatalog.search("ffmpeg", PackageCategory.TERMUX_CLI)
        assertTrue(termuxFfmpeg.any { it.name == "ffmpeg" })

        val emptyMatches = PackageCatalog.search("definitely_nonexistent_pkg_xyz_123")
        assertTrue(emptyMatches.isEmpty())
    }

    @Test
    fun semverComparisonDetectsUpdatesProperly() {
        assertTrue(PackageRegistryClient.isNewerVersion("18.2.0", "19.1.0"))
        assertTrue(PackageRegistryClient.isNewerVersion("^4.0.100", "4.0.280"))
        assertTrue(PackageRegistryClient.isNewerVersion("v1.9.0", "1.10.0"))
        assertFalse(PackageRegistryClient.isNewerVersion("19.1.0", "19.1.0"))
        assertFalse(PackageRegistryClient.isNewerVersion("^19.1.0", "18.2.0"))
        assertEquals("4.0.280", PackageRegistryClient.cleanVersion("^4.0.280"))
        assertEquals("1.24.1", PackageRegistryClient.cleanVersion("v1.24.1"))
    }
}
