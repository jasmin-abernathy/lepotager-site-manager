package org.lepotager.sitemanager.ui

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class WebAdministrationTest {
    @Test
    fun usesTheVerifiedHttpsOriginWithTheAdvertisedAbsolutePath() {
        assertEquals(
            "https://example.test:8443/admin/",
            webAdministrationUrl("https://example.test:8443/api/?example=1#fragment", "/admin/"),
        )
    }

    @Test
    fun hidesTheLinkOnOlderSitesOrInvalidConfiguration() {
        val origin = "https://example.test"
        assertNull(webAdministrationUrl(origin, null))
        assertNull(webAdministrationUrl(origin, "admin/"))
        assertNull(webAdministrationUrl(origin, "https://other.example/admin/"))
        assertNull(webAdministrationUrl(origin, "//other.example/admin/"))
        assertNull(webAdministrationUrl(origin, "/admin/?example=1"))
        assertNull(webAdministrationUrl("http://example.test", "/admin/"))
    }
}
