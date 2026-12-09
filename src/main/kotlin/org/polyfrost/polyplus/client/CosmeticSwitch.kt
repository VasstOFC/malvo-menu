package org.polyfrost.polyplus.client

/**
 * Master switch for the upstream cosmetics, emotes and marketplace features.
 * Malvo ships without them: nothing is fetched, synced or subscribed while this is false.
 */
object CosmeticSwitch {
    const val ENABLED: Boolean = false
}
