package fr.univparis8.essaisabonnements.ui.liste

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Archive
import androidx.compose.material.icons.filled.OpenInNew
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Badge
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import fr.univparis8.essaisabonnements.EssaisAbonnementsApplication
import fr.univparis8.essaisabonnements.R
import fr.univparis8.essaisabonnements.data.Abonnement
import fr.univparis8.essaisabonnements.data.AbonnementsRepository
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class ListeViewModelFactory(
    private val repository: AbonnementsRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ListeViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ListeViewModel(repository) as T
        }
        throw IllegalArgumentException("Classe ViewModel inconnue : ${modelClass.name}")
    }
}

@Composable
fun ListeRoute(
    onAjouterClick: () -> Unit,
    onAbonnementClick: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val app = context.applicationContext as EssaisAbonnementsApplication
    val viewModel: ListeViewModel = viewModel(
        factory = ListeViewModelFactory(app.container.abonnementsRepository)
    )
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    ListeScreen(
        uiState = uiState,
        onAjouterClick = onAjouterClick,
        onModifierAbonnement = onAbonnementClick,
        onArchiver = { id -> viewModel.archiverAbonnement(id) },
        modifier = modifier
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListeScreen(
    uiState: ListeUiState,
    onAjouterClick: () -> Unit,
    onModifierAbonnement: (Long) -> Unit,
    onArchiver: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.tab_abonnements),
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background,
                    titleContentColor = MaterialTheme.colorScheme.onBackground
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onAjouterClick,
                shape = RoundedCornerShape(16.dp),
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = stringResource(R.string.action_ajouter)
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.Center
        ) {
            when (uiState) {
                is ListeUiState.Loading -> {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = stringResource(R.string.loading),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                is ListeUiState.Empty -> {
                    Text(
                        text = stringResource(R.string.empty_liste),
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(24.dp)
                    )
                }

                is ListeUiState.Error -> {
                    Text(
                        text = uiState.message,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.padding(24.dp)
                    )
                }

                is ListeUiState.Content -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(
                            start = 16.dp,
                            end = 16.dp,
                            top = 8.dp,
                            bottom = 88.dp
                        ),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        item {
                            SummaryCard(
                                totalMensuel = uiState.totalMensuel,
                                totalAnnuel = uiState.totalAnnuel
                            )
                        }

                        if (uiState.essaisProches.isNotEmpty()) {
                            item {
                                AlerteEssaiBanner()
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
}

@Composable
fun SummaryCard(
    totalMensuel: Double,
    totalAnnuel: Double,
    modifier: Modifier = Modifier
) {
    val violetGradient = Brush.linearGradient(
        colors = listOf(
            Color(0xFF4C1D95),
            Color(0xFF6D28D9)
        )
    )

    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(violetGradient)
            .padding(20.dp)
    ) {
        Column {
            Text(
                text = stringResource(R.string.stat_total_mensuel).uppercase(Locale.getDefault()),
                style = MaterialTheme.typography.labelMedium,
                color = Color.White.copy(alpha = 0.8f)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "${String.format(Locale.getDefault(), "%.2f", totalMensuel)} €",
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.ExtraBold,
                color = Color.White
            )
            Spacer(modifier = Modifier.height(10.dp))
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = Color.Black.copy(alpha = 0.25f)
            ) {
                Text(
                    text = "${stringResource(R.string.stat_total_annuel)} : ${String.format(Locale.getDefault(), "%.2f", totalAnnuel)} €",
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.Medium,
                    color = Color.White.copy(alpha = 0.9f),
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                )
            }
        }
    }
}

@Composable
fun AlerteEssaiBanner(
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.85f)
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.error.copy(alpha = 0.5f))
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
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
    val dateText = remember(abonnement.prochainPrelevement) {
        SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
            .format(Date(abonnement.prochainPrelevement))
    }

    val libellePeriodicite = when (abonnement.periodicite) {
        "HEBDO" -> stringResource(R.string.periodicite_hebdo)
        "MENSUEL" -> stringResource(R.string.periodicite_mensuel)
        "ANNUEL" -> stringResource(R.string.periodicite_annuel)
        else -> abonnement.periodicite
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerHigh
        ),
        border = BorderStroke(
            width = 1.dp,
            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.22f)
        )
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
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.weight(1f)
                )

                Text(
                    text = "${String.format(Locale.getDefault(), "%.2f", abonnement.prix)} ${abonnement.devise}",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${abonnement.categorie} • $libellePeriodicite",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                if (abonnement.estEssaiGratuit) {
                    Badge(
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                    ) {
                        Text(
                            text = stringResource(R.string.badge_essai),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.SemiBold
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

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                val url = abonnement.lienResiliation
                if (!url.isNullOrBlank()) {
                    OutlinedButton(
                        onClick = {
                            runCatching {
                                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url.formatUrl()))
                                context.startActivity(intent)
                            }
                        },
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.OpenInNew,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = stringResource(R.string.action_resilier),
                            style = MaterialTheme.typography.labelMedium
                        )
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

private fun String.formatUrl(): String {
    return if (!startsWith("http://") && !startsWith("https://")) {
        "https://$this"
    } else {
        this
    }
}

private val DarkVioletPreviewColors = darkColorScheme(
    primary = Color(0xFFC084FC),
    onPrimary = Color(0xFF2E0758),
    primaryContainer = Color(0xFF4C1D95),
    onPrimaryContainer = Color(0xFFF3E8FF),
    background = Color(0xFF0E0B14),
    onBackground = Color(0xFFF4EFFA),
    surface = Color(0xFF0E0B14),
    onSurface = Color(0xFFF4EFFA),
    surfaceContainerHigh = Color(0xFF1B1526),
    onSurfaceVariant = Color(0xFFC9BEDA)
)

@Preview(showBackground = true)
@Composable
fun ListeScreenContentPreview() {
    MaterialTheme(colorScheme = DarkVioletPreviewColors) {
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
                onAjouterClick = {},
                onModifierAbonnement = {},
                onArchiver = {}
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ListeScreenEmptyPreview() {
    MaterialTheme(colorScheme = DarkVioletPreviewColors) {
        Surface {
            ListeScreen(
                uiState = ListeUiState.Empty,
                onAjouterClick = {},
                onModifierAbonnement = {},
                onArchiver = {}
            )
        }
    }
}