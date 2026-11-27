package fr.univparis8.essaisabonnements.ui.ajout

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
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import fr.univparis8.essaisabonnements.R

@Composable
fun AjoutScreen(
    uiState: AjoutUiState,
    onNomChange: (String) -> Unit,
    onPrixChange: (String) -> Unit,
    onPeriodiciteChange: (String) -> Unit,
    onCategorieChange: (String) -> Unit,
    onEssaiGratuitChange: (Boolean) -> Unit,
    onLienResiliationChange: (String) -> Unit,
    onNoteChange: (String) -> Unit,
    onSauvegarder: () -> Unit,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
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
            singleLine = true
        )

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
                    label = { Text(label) }
                )
            }
        }

        Text(
            text = stringResource(R.string.label_categorie),
            style = MaterialTheme.typography.titleMedium
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            val listCategories = listOf(
                "DIVERTISSEMENT" to stringResource(R.string.cat_divertissement),
                "SPORT" to stringResource(R.string.cat_sport),
                "SHOPPING" to stringResource(R.string.cat_shopping),
                "CLOUD" to stringResource(R.string.cat_cloud)
            )
            listCategories.forEach { (code, label) ->
                FilterChip(
                    selected = uiState.categorie == code,
                    onClick = { onCategorieChange(code) },
                    label = { Text(label) }
                )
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
    }
}

@Preview(showBackground = true)
@Composable
fun AjoutScreenPreview() {
    MaterialTheme {
        Surface {
            AjoutScreen(
                uiState = AjoutUiState(),
                onNomChange = {},
                onPrixChange = {},
                onPeriodiciteChange = {},
                onCategorieChange = {},
                onEssaiGratuitChange = {},
                onLienResiliationChange = {},
                onNoteChange = {},
                onSauvegarder = {}
            )
        }
    }
}
