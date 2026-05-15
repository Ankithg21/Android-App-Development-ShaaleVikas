package com.shaalevikas.app.utils

import java.text.NumberFormat
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale

private val indianCurrency = NumberFormat.getCurrencyInstance(Locale("en", "IN")).apply {
    maximumFractionDigits = 0
}

fun Double.toRupees(): String = indianCurrency.format(this)

fun String.toFriendlyDate(): String = runCatching {
    val instant = Instant.parse(this)
    DateTimeFormatter.ofPattern("dd MMM yyyy", Locale.ENGLISH)
        .withZone(ZoneId.systemDefault())
        .format(instant)
}.getOrElse { ifBlank { "Recently" } }
