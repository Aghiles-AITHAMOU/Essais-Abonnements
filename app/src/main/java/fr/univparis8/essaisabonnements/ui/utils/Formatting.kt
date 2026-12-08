package fr.univparis8.essaisabonnements.ui.utils

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun formatPrix(prix: Double): String {
    return String.format(Locale.getDefault(), "%.2f", prix)
}

fun formatDate(timestamp: Long): String {
    return SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date(timestamp))
}
