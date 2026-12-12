package com.alad.app.presentation.main

data class DialectOption(
    val code: String,
    val label: String,
    val prompt: String
)

data class Language(
    val code: String,
    val name: String
)

val supportedLanguages: List<Language> = listOf(
    Language("ar", "العربية"),
    Language("en", "English"),
    Language("es", "Español"),
    Language("fa", "فارسی"),
    Language("fr", "Français"),
    Language("pt", "Português"),
    Language("de", "Deutsch")
)

private const val BASE = "Translate only. Output only the translation, no explanations. "

val supportedDialects: Map<String, List<DialectOption>> = mapOf(
    "ar" to listOf(
        DialectOption("ar-STANDARD", "🌍 Modern Standard (فصحی)", BASE + "Use Modern Standard Arabic."),
        DialectOption("ar-IQ", "🇮🇶 Iraqi (عراقي)", BASE + "Use Iraqi Arabic (Baghdadi), never Fusha. Prefer: شلونك، شنو، هسه، اكو، ماكو، هواية، زين."),
        DialectOption("ar-EG", "🇪🇬 Egyptian (مصری)", BASE + "Use Egyptian Arabic."),
        DialectOption("ar-SA", "🇸🇦 Gulf / Saudi (خلیجی / سعودی)", BASE + "Use Gulf Arabic."),
        DialectOption("ar-MA", "🇲🇦 Moroccan (مراکشی / داریجة)", BASE + "Use Moroccan Darija."),
        DialectOption("ar-DZ", "🇩🇿 Algerian (الجزایری)", BASE + "Use Algerian Derja."),
        DialectOption("ar-SY", "🇸🇾 Levantine (شامی)", BASE + "Use Levantine Arabic.")
    ),
    "en" to listOf(
        DialectOption("en-US", "🇺🇸 American", BASE + "Use American English."),
        DialectOption("en-GB", "🇬🇧 British", BASE + "Use British English."),
        DialectOption("en-AU", "🇦🇺 Australian", BASE + "Use Australian English."),
        DialectOption("en-IN", "🇮🇳 Indian", BASE + "Use Indian English.")
    ),
    "es" to listOf(
        DialectOption("es-419", "🌎 Latin American (Neutral)", BASE + "Use neutral Latin American Spanish."),
        DialectOption("es-ES", "🇪🇸 Spain (Castilian)", BASE + "Use Castilian Spanish."),
        DialectOption("es-MX", "🇲🇽 Mexican", BASE + "Use Mexican Spanish."),
        DialectOption("es-AR", "🇦🇷 Argentine (Rioplatense)", BASE + "Use Argentine Spanish with voseo.")
    ),
    "fa" to listOf(
        DialectOption("fa-IR", "🇮🇷 Standard Persian (تهرانی معیار)", BASE + "Use conversational Tehran Persian."),
        DialectOption("fa-AF", "🇦🇫 Dari (دری افغانستان)", BASE + "Use Afghan Dari."),
        DialectOption("tg-TJ", "🇹🇯 Tajiki (تاجیکی)", BASE + "Use Tajiki Persian.")
    ),
    "fr" to listOf(
        DialectOption("fr-FR", "🇫🇷 France (Standard)", BASE + "Use standard French."),
        DialectOption("fr-CA", "🇨🇦 Canadian (Québécois)", BASE + "Use Quebec French.")
    ),
    "pt" to listOf(
        DialectOption("pt-BR", "🇧🇷 Brazilian", BASE + "Use Brazilian Portuguese."),
        DialectOption("pt-PT", "🇵🇹 European", BASE + "Use European Portuguese.")
    ),
    "de" to listOf(
        DialectOption("de-DE", "🇩🇪 Standard German", BASE + "Use Hochdeutsch."),
        DialectOption("de-AT", "🇦🇹 Austrian", BASE + "Use Austrian German.")
    )
)
