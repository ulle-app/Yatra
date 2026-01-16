package com.yatra.templetrip.util

object ImageUtils {
    // Base URL where the React app is hosted (which serves the public folder)
    private const val ASSETS_BASE_URL = "https://tirthayatra.vercel.app"

    fun getFullImageUrl(partialUrl: String?): String? {
        if (partialUrl.isNullOrEmpty()) return null
        if (partialUrl.startsWith("http")) return partialUrl
        
        // Remove leading slash if present to avoid double slashes if base has one (though here base doesn't)
        // But safe concatenation is better.
        // Our base is "https://..." and path is "/temples/..."
        // So simple concatenation works perfectly.
        
        return if (partialUrl.startsWith("/")) {
            "$ASSETS_BASE_URL$partialUrl"
        } else {
            "$ASSETS_BASE_URL/$partialUrl"
        }
    }
}
