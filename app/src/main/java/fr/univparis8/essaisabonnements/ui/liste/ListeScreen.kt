package fr.univparis8.essaisabonnements.ui.liste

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
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Badge
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
    onArchiver: (Long) -> Unit,
    onSupprimer: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        when (uiState) {
            is ListeUiState.Loading -> {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    CircularProgressIndicator()
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = stringResource(R.string.loading),
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }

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
                    items(
                        items = uiState.abonnements,
                        key = { abonnement -> abonnement.id }
                    ) { abonnement ->
                        AbonnementItemCard(
                            abonnement = abonnement,
                            onArchiver = { onArchiver(abonnement.id) },
                            onSupprimer = { onSupprimer(abonnement.id) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun AbonnementItemCard(
    abonnement: Abonnement,
    onArchiver: () -> Unit,
    onSupprimer: () -> Unit,
    modifier: Modifier = Modifier
) {
    val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
    val dateText = dateFormat.format(Date(abonnement.prochainPrelevement))

    Card(
        modifier = modifier.fillMaxWidth(),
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
                horizontalArrangement = Arrangement.End
            ) {
                IconButton(onClick = onArchiver) {
                    Icon(
                        imageVector = Icons.Default.Archive,
                        contentDescription = stringResource(R.string.action_archiver),
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
                IconButton(onClick = onSupprimer) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = stringResource(R.string.action_supprimer),
                        tint = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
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
                            estEssaiGratuit = true
                        ),
                        Abonnement(
                            id = 2,
                            nom = "Spotify",
                            prix = 9.99,
                            periodicite = "MENSUEL",
                            categorie = "DIVERTISSEMENT",
                            prochainPrelevement = System.currentTimeMillis() + 1264000000L,
                            estEssaiGratuit = false
                        )
                    )
                ),
                onArchiver = {},
                onSupprimer = {}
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
                onArchiver = {},
                onSupprimer = {}
            )
        }
    }
}
