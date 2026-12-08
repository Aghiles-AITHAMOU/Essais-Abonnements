package fr.univparis8.essaisabonnements.widget

import android.content.Context
import androidx.compose.ui.unit.dp
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.GlanceTheme
import androidx.glance.action.actionStartActivity
import androidx.glance.action.clickable
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Column
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import fr.univparis8.essaisabonnements.EssaisAbonnementsApplication
import fr.univparis8.essaisabonnements.MainActivity
import fr.univparis8.essaisabonnements.R
import kotlinx.coroutines.flow.first
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class EssaisWidget : GlanceAppWidget() {
    override suspend fun provideGlance(context: Context, id: GlanceId) {
        val app = context.applicationContext as EssaisAbonnementsApplication
        val actifs = try {
            app.container.abonnementsRepository.observerActifs().first()
        } catch (_: Exception) {
            emptyList()
        }

        var totalMensuel = 0.0
        actifs.forEach { ab ->
            val coutM = when (ab.periodicite) {
                "HEBDO" -> ab.prix * 4.33
                "MENSUEL" -> ab.prix
                "ANNUEL" -> ab.prix / 12.0
                else -> ab.prix
            }
            totalMensuel += coutM
        }

        val prochain = actifs.minByOrNull { abonnement -> abonnement.prochainPrelevement }
        val dateProchain = prochain?.let {
            SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date(it.prochainPrelevement))
        } ?: ""

        val aucunText = context.getString(R.string.widget_aucun)
        val titleText = context.getString(R.string.widget_title)
        val totalText = context.getString(R.string.widget_total, totalMensuel)
        val prochainText = if (prochain != null) {
            context.getString(R.string.widget_prochain, prochain.nom, dateProchain)
        } else {
            aucunText
        }

        provideContent {
            GlanceTheme {
                Column(
                    modifier = GlanceModifier
                        .fillMaxSize()
                        .background(GlanceTheme.colors.background)
                        .padding(16.dp)
                        .clickable(actionStartActivity<MainActivity>()),
                    horizontalAlignment = Alignment.Horizontal.CenterHorizontally,
                    verticalAlignment = Alignment.Vertical.CenterVertically
                ) {
                    Text(
                        text = titleText,
                        style = TextStyle(
                            color = GlanceTheme.colors.onBackground,
                            fontWeight = FontWeight.Bold
                        )
                    )
                    Spacer(modifier = GlanceModifier.height(8.dp))
                    Text(
                        text = totalText,
                        style = TextStyle(color = GlanceTheme.colors.primary)
                    )
                    Spacer(modifier = GlanceModifier.height(4.dp))
                    Text(
                        text = prochainText,
                        style = TextStyle(color = GlanceTheme.colors.onSurfaceVariant)
                    )
                }
            }
        }
    }
}
