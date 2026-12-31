package dev.pointandshoot

import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class SettingsExportBundleTest {

    /**
     * Q12 schema lock: the cross-device preset envelope is pinned by a golden
     * fixture. Changing `SCHEMA`, `SCHEMA_VERSION`, or the prefs groups must
     * update the fixture in the same commit, and the iOS / desktop readers
     * must be checked against it.
     */
    @Test
    fun schemaConstants_matchGoldenEnvelope() {
        val golden = JSONObject(goldenResource())
        assertEquals(SettingsExportBundle.SCHEMA, golden.getString("schema"))
        assertEquals(SettingsExportBundle.SCHEMA_VERSION, golden.getInt("schemaVersion"))
        assertTrue(golden.getString("exportedAtUtc").matches(Regex("""\d{8}T\d{6}Z""")))
    }

    @Test
    fun prefsGroups_matchSourceBuildJson() {
        val golden = JSONObject(goldenResource()).getJSONObject("prefs")
        val groups = golden.keys().asSequence().toSet()
        assertEquals(setOf("hud", "chrome", "ux", "workflow", "jpegCredits"), groups)
        val source = settingsExportBundleSource()
        for (group in groups) {
            assertTrue("buildJson must emit prefs.$group", source.contains("\"$group\""))
        }
    }

    @Test
    fun envelope_roundTripsWithoutLoss() {
        val original = JSONObject(goldenResource())
        val reparsed = JSONObject(original.toString(2))
        assertEquals(original.toString(), reparsed.toString())
    }

    private fun goldenResource(): String {
        val url = javaClass.classLoader?.getResource("settings_export/pns_settings_export.v1.golden.json")
            ?: error("golden settings export fixture missing")
        return url.readText()
    }

    @Test
    fun source_containsSafExportImportAndSkipKeys() {
        val source = settingsExportBundleSource()
        assertTrue(source.contains(SettingsExportBundle.SCHEMA))
        assertTrue(source.contains("intervalometer_running"))
        assertTrue(source.contains("application/json"))
        assertTrue(source.contains("writeToUri"))
        assertTrue(source.contains("importFromUri"))
        assertTrue(source.contains("last_rear_camera_id"))
        assertTrue(source.contains("HudSettings.PREFS_NAME"))
        assertTrue(source.contains("jpegCredits"))
        assertTrue(source.contains("PnsJpegCreditPrefs.PREFS"))
        assertTrue(source.contains("PreviewChromePreferences.PREFS_NAME"))
        assertFalse("donate/update prefs must stay device-local", source.contains("pns_updates"))
        assertFalse(
            "donate/update prefs must not Android-backup",
            backupRulesSource().contains("pns_updates"),
        )
        assertFalse(
            "donate/update prefs must not device-transfer",
            dataExtractionRulesSource().contains("pns_updates"),
        )
    }

    private fun settingsExportBundleSource(): String =
        repoFile("app/src/main/java/dev/pointandshoot/SettingsExportBundle.kt")

    private fun backupRulesSource(): String =
        repoFile("app/src/main/res/xml/pns_backup_rules.xml")

    private fun dataExtractionRulesSource(): String =
        repoFile("app/src/main/res/xml/pns_data_extraction_rules.xml")

    private fun repoFile(relativePath: String): String {
        var dir = File(System.getProperty("user.dir") ?: error("no user.dir"))
        while (true) {
            val candidate = File(dir, relativePath)
            if (candidate.isFile) return candidate.readText()
            val parent = dir.parentFile ?: error("$relativePath not found")
            dir = parent
        }
    }
}
