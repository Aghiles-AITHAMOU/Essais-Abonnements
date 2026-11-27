package fr.univparis8.essaisabonnements.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.runtime.tooling.ComposeToolingApi
import fr.univparis8.essaisabonnements.viewmodel.AbonnementViewModel
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.fillMaxSize
import  androidx.compose.foundation.layout.Arrangement

@Composable
fun ListeScreen(viewModel: AbonnementViewModel){
    val maList = viewModel.listeAbonnementFactices //recuperer la liste
    //faire defiler la liste
    LazyColumn{
        items(maList){ abonnement ->// on fait afficher le nom de l'abonnement
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.SpaceBetween
            ){
                Text(text = abonnement.nom)
                Text(text = "${abonnement.price}€")
            }
        }
    }
}


