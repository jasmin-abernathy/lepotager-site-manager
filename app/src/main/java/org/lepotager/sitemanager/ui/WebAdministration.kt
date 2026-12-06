package org.lepotager.sitemanager.ui

import okhttp3.HttpUrl.Companion.toHttpUrlOrNull

private val administrationPath = Regex("/(?:[A-Za-z0-9_-]+/)*[A-Za-z0-9_-]+/?")

internal fun webAdministrationUrl(apiBaseUrl: String, path: String?): String? {
    if (path == null || path.length > 150 || !administrationPath.matches(path)) return null
    val api = apiBaseUrl.toHttpUrlOrNull() ?: return null
    if (!api.isHttps || api.username.isNotEmpty() || api.password.isNotEmpty()) return null
    return api.newBuilder().encodedPath(path).query(null).fragment(null).build().toString()
}
