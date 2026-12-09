package org.polyfrost.polyplus.client.i18n

//? if > 1.8.9 {
import com.google.gson.JsonParser
import net.minecraft.client.resources.language.I18n
//?}

/**
 * Looks an English UI string up in the bundled Polish table when the game language is Polish.
 * Anything without an entry is shown as written, so wrapping a string is always safe.
 */
object Trp {
    //? if > 1.8.9 {
    private val pl: Map<String, String> by lazy {
        runCatching {
            Trp::class.java.getResourceAsStream("/assets/polyplus/i18n/pl.json")?.use { stream ->
                JsonParser.parseReader(stream.reader(Charsets.UTF_8)).asJsonObject.entrySet()
                    .associate { it.key to it.value.asString }
            }
        }.getOrNull() ?: emptyMap()
    }

    private fun polish(): Boolean = I18n.get("polyplus.lang.code") == "pl"

    fun translate(text: String): String = if (polish()) pl[text] ?: text else text
    //?} else {
    /*fun translate(text: String): String = text
    *///?}
}

fun trp(text: String): String = Trp.translate(text)
