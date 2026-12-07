package fr.univparis8.essaisabonnements.ui.archives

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
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import fr.univparis8.essaisabonnements.R
import fr.univparis8.essaisabonnements.data.Abonnement
import fr.univparis8.essaisabonnements.ui.utils.formatPrix

@Composable
fun ArchivesScreen(
    uiState: ArchivesUiState,
    onSupprimer: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        when (uiState) {
            is ArchivesUiState.Loading -> CircularProgressIndicator()
            is ArchivesUiState.Empty -> {
                Text(
                    text = stringResource(R.string.empty_archives),
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            is ArchivesUiState.Content -> {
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
                        ArchiveItemCard(
                            abonnement = abonnement,
                            onSupprimer = { onSupprimer(abonnement.id) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ArchiveItemCard(
    abonnement: Abonnement,
    onSupprimer: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f)
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = abonnement.nom,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "${abonnement.categorie} • ${formatPrix(abonnement.prix)} ${abonnement.devise}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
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

@Composable
fun ArchivesRoute(
    viewModel: ArchivesViewModel,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    ArchivesScreen(
        uiState = uiState,
        onSupprimer = viewModel::supprimerDefinitivement,
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun ArchivesScreenPreview() {
    MaterialTheme {
        Surface {
            ArchivesScreen(
                uiState = ArchivesUiState.Content(
                    abonnements = listOf(
                        Abonnement(
                            id = 1,
                            nom = "Disney+",
                            prix = 8.99,
                            periodicite = "MENSUEL",
                            categorie = "DIVERTISSEMENT",
                            prochainPrelevement = System.currentTimeMillis()
                        )
                    )
                ),
                onSupprimer = {}
            )
        }
    }
}
