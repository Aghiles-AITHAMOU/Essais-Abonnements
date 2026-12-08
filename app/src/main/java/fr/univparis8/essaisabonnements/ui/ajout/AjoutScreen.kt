package fr.univparis8.essaisabonnements.ui.ajout

import android.app.DatePickerDialog
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import fr.univparis8.essaisabonnements.R
import fr.univparis8.essaisabonnements.ui.theme.EssaisAbonnementsTheme
import fr.univparis8.essaisabonnements.ui.utils.formatDate
import fr.univparis8.essaisabonnements.ui.utils.formatPrix
import java.util.Calendar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AjoutScreen(
    uiState: AjoutUiState,
    onNomChange: (String) -> Unit,
    onPrixChange: (String) -> Unit,
    onDeviseChange: (String) -> Unit,
    estimatedEur: Double?,
    onPeriodiciteChange: (String) -> Unit,
    onCategorieChange: (String) -> Unit,
    onEssaiGratuitChange: (Boolean) -> Unit,
    onLienResiliationChange: (String) -> Unit,
    onNoteChange: (String) -> Unit,
    onProchainPrelevementChange: (Long) -> Unit,
    onSauvegarder: () -> Unit,
    onArchiver: () -> Unit,
    onSupprimer: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val scrollState = rememberScrollState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        if (uiState.abonnementId != null) stringResource(R.string.title_modifier)
                        else stringResource(R.string.title_ajouter)
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.action_retour)
                        )
                    }
                }
            )
        },
        modifier = modifier
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
                .verticalScroll(scrollState),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = uiState.nom,
                onValueChange = onNomChange,
                label = { Text(stringResource(R.string.label_nom)) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = uiState.prix,
                onValueChange = onPrixChange,
                label = { Text(stringResource(R.string.label_prix)) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                enabled = !uiState.estEssaiGratuit
            )

            if (!uiState.estEssaiGratuit) {
                Text(
                    text = stringResource(R.string.label_devise),
                    style = MaterialTheme.typography.titleMedium
                )
                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    val devises = listOf("EUR", "USD", "GBP", "CHF", "CAD", "JPY")
                    devises.forEach { dev ->
                        FilterChip(
                            selected = uiState.devise == dev,
                            onClick = { onDeviseChange(dev) },
                            label = {
                                Text(
                                    text = dev,
                                    maxLines = 1,
                                    softWrap = false
                                )
                            }
                        )
                    }
                }

                if (estimatedEur != null) {
                    Text(
                        text = stringResource(R.string.label_estimation_eur, formatPrix(estimatedEur)),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            Text(
                text = stringResource(R.string.label_periodicite),
                style = MaterialTheme.typography.titleMedium
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                val listPeriodicites = listOf(
                    "HEBDO" to stringResource(R.string.periodicite_hebdo),
                    "MENSUEL" to stringResource(R.string.periodicite_mensuel),
                    "ANNUEL" to stringResource(R.string.periodicite_annuel)
                )
                listPeriodicites.forEach { (code, label) ->
                    FilterChip(
                        selected = uiState.periodicite == code,
                        onClick = { onPeriodiciteChange(code) },
                        label = {
                            Text(
                                text = label,
                                maxLines = 1,
                                softWrap = false
                            )
                        }
                    )
                }
            }

            Text(
                text = stringResource(R.string.label_categorie),
                style = MaterialTheme.typography.titleMedium
            )

            val shortCategories = listOf(
                "DIVERTISSEMENT" to stringResource(R.string.cat_divertissement),
                "SPORT" to stringResource(R.string.cat_sport),
                "SHOPPING" to stringResource(R.string.cat_shopping),
                "AUTRE" to stringResource(R.string.cat_autre)
            )
            val cloudCategory = "CLOUD" to stringResource(R.string.cat_cloud)

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                shortCategories.chunked(2).forEach { rowItems ->
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        rowItems.forEach { (code, label) ->
                            FilterChip(
                                selected = uiState.categorie == code,
                                onClick = { onCategorieChange(code) },
                                label = {
                                    Text(
                                        text = label,
                                        maxLines = 1,
                                        softWrap = false
                                    )
                                },
                                modifier = Modifier.weight(1f)
                            )
                        }
                        if (rowItems.size == 1) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
                // Cloud / Productivité alone at the bottom spanning full width
                FilterChip(
                    selected = uiState.categorie == cloudCategory.first,
                    onClick = { onCategorieChange(cloudCategory.first) },
                    label = {
                        Text(
                            text = cloudCategory.second,
                            maxLines = 1,
                            softWrap = false
                        )
                    },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            // Date Picker for prochainPrelevement
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = stringResource(R.string.label_prochain_prelevement),
                    style = MaterialTheme.typography.titleMedium
                )
                val dateStr = formatDate(uiState.prochainPrelevement)
                OutlinedButton(
                    onClick = {
                        val calendar = Calendar.getInstance().apply {
                            timeInMillis = uiState.prochainPrelevement
                        }
                        DatePickerDialog(
                            context,
                            { _, year, month, dayOfMonth ->
                                val selectedCalendar = Calendar.getInstance().apply {
                                    set(year, month, dayOfMonth)
                                }
                                onProchainPrelevementChange(selectedCalendar.timeInMillis)
                            },
                            calendar.get(Calendar.YEAR),
                            calendar.get(Calendar.MONTH),
                            calendar.get(Calendar.DAY_OF_MONTH)
                        ).show()
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(dateStr)
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(R.string.label_essai_gratuit),
                    style = MaterialTheme.typography.bodyLarge
                )
                Switch(
                    checked = uiState.estEssaiGratuit,
                    onCheckedChange = onEssaiGratuitChange
                )
            }

            OutlinedTextField(
                value = uiState.lienResiliation,
                onValueChange = onLienResiliationChange,
                label = { Text(stringResource(R.string.label_lien_resiliation)) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = uiState.noteLibre,
                onValueChange = onNoteChange,
                label = { Text(stringResource(R.string.label_note)) },
                modifier = Modifier.fillMaxWidth(),
                maxLines = 3
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = onSauvegarder,
                enabled = uiState.estValide,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(stringResource(R.string.action_enregistrer))
            }

            if (uiState.abonnementId != null) {
                OutlinedButton(
                    onClick = onArchiver,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(stringResource(R.string.action_archiver))
                }

                Button(
                    onClick = onSupprimer,
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(stringResource(R.string.action_supprimer))
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AjoutScreenPreview() {
    EssaisAbonnementsTheme {
        Surface {
            AjoutScreen(
                uiState = AjoutUiState(),
                onNomChange = {},
                onPrixChange = {},
                onDeviseChange = {},
                estimatedEur = null,
                onPeriodiciteChange = {},
                onCategorieChange = {},
                onEssaiGratuitChange = {},
                onLienResiliationChange = {},
                onNoteChange = {},
                onProchainPrelevementChange = {},
                onSauvegarder = {},
                onArchiver = {},
                onSupprimer = {},
                onBack = {}
            )
        }
    }
}
