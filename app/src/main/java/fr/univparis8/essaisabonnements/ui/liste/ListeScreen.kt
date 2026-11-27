package fr.univparis8.essaisabonnements.ui.liste

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Archive
import androidx.compose.material.icons.filled.OpenInNew
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Badge
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import fr.univparis8.essaisabonnements.R
import fr.univparis8.essaisabonnements.data.Abonnement
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun ListeScreen(
    uiState: ListeUiState,
    onModifierAbonnement: (Long) -> Unit,
    onArchiver: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        when (uiState) {
            is ListeUiState.Loading -> CircularProgressIndicator()

            is ListeUiState.Empty -> {
                Text(
                    text = stringResource(R.string.empty_liste),
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            is ListeUiState.Error -> {
                Text(
                    text = uiState.message,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.error
                )
            }

            is ListeUiState.Content -> {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        SummaryCard(
                            totalMensuel = uiState.totalMensuel,
                            totalAnnuel = uiState.totalAnnuel
                        )
                    }

                    if (uiState.essaisProches.isNotEmpty()) {
                        item {
                            AlerteEssaiBanner(essaisProches = uiState.essaisProches)
                        }
                    }

                    items(
                        items = uiState.abonnements,
                        key = { abonnement -> abonnement.id }
                    ) { abonnement ->
                        AbonnementItemCard(
                            abonnement = abonnement,
                            onClick = { onModifierAbonnement(abonnement.id) },
                            onArchiver = { onArchiver(abonnement.id) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun SummaryCard(
    totalMensuel: Double,
    totalAnnuel: Double,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = stringResource(R.string.stat_total_mensuel),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            Text(
                text = "${String.format(Locale.getDefault(), "%.2f", totalMensuel)} €",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "${stringResource(R.string.stat_total_annuel)} : ${String.format(Locale.getDefault(), "%.2f", totalAnnuel)} €",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
            )
        }
    }
}

@Composable
fun AlerteEssaiBanner(
    essaisProches: List<Abonnement>,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.errorContainer
        )
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Warning,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onErrorContainer
            )
            Column {
                Text(
                    text = stringResource(R.string.alerte_essai_titre),
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onErrorContainer
                )
                Text(
                    text = stringResource(R.string.alerte_essai_desc),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onErrorContainer
                )
            }
        }
    }
}

@Composable
fun AbonnementItemCard(
    abonnement: Abonnement,
    onClick: () -> Unit,
    onArchiver: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
    val dateText = dateFormat.format(Date(abonnement.prochainPrelevement))

    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = abonnement.nom,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Text(
                    text = "${String.format(Locale.getDefault(), "%.2f", abonnement.prix)} ${abonnement.devise}",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${abonnement.categorie} • ${abonnement.periodicite}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f)
                )

                if (abonnement.estEssaiGratuit) {
                    Badge(
                        containerColor = MaterialTheme.colorScheme.tertiary,
                        contentColor = MaterialTheme.colorScheme.onTertiary
                    ) {
                        Text(
                            text = stringResource(R.string.badge_essai),
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                            style = MaterialTheme.typography.labelSmall
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "${stringResource(R.string.label_prochain_prelevement)} : $dateText",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                val url = abonnement.lienResiliation
                if (!url.isNullAndBlank()) {
                    OutlinedButton(
                        onClick = {
                            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url.formatUrl()))
                            context.startActivity(intent)
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.OpenInNew,
                            contentDescription = null,
                            modifier = Modifier.padding(end = 4.dp)
                        )
                        Text(stringResource(R.string.action_resilier))
                    }
                } else {
                    Spacer(modifier = Modifier.weight(1f))
                }

                IconButton(onClick = onArchiver) {
                    Icon(
                        imageVector = Icons.Default.Archive,
                        contentDescription = stringResource(R.string.action_archiver),
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }
    }
}

private fun String?.isNullAndBlank(): Boolean = this.isNullOrEmpty() || this.isBlank()

private fun String.formatUrl(): String {
    return if (!startsWith("http://") && !startsWith("https://")) {
        "https://$this"
    } else {
        this
    }
}

@Preview(showBackground = true)
@Composable
fun ListeScreenContentPreview() {
    MaterialTheme {
        Surface {
            ListeScreen(
                uiState = ListeUiState.Content(
                    abonnements = listOf(
                        Abonnement(
                            id = 1,
                            nom = "Netflix",
                            prix = 13.49,
                            periodicite = "MENSUEL",
                            categorie = "DIVERTISSEMENT",
                            prochainPrelevement = System.currentTimeMillis() + 864000000L,
                            estEssaiGratuit = true,
                            lienResiliation = "https://netflix.com/account"
                        )
                    ),
                    totalMensuel = 13.49,
                    totalAnnuel = 161.88,
                    essaisProches = emptyList()
                ),
                onModifierAbonnement = {},
                onArchiver = {}
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ListeScreenEmptyPreview() {
    MaterialTheme {
        Surface {
            ListeScreen(
                uiState = ListeUiState.Empty,
                onModifierAbonnement = {},
                onArchiver = {}
            )
        }
    }
}
