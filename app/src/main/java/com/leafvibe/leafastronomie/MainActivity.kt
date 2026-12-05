package com.leafvibe.leafastronomie
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
class MainActivity : ComponentActivity() { override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState); setContent { Home() } } }
@OptIn(ExperimentalMaterial3Api::class)
@Composable private fun Home() {
 val topics=listOf("Système solaire", "Étoiles et galaxies", "Lune et planètes", "Cosmologie", "Observation du ciel", "Exploration spatiale")
 var query by remember { mutableStateOf("") }; var selected by remember { mutableStateOf<String?>(null) }; var tab by remember { mutableStateOf("Bibliothèque") }
 val filtered=topics.filter{it.contains(query,true)}
 MaterialTheme(colorScheme=lightColorScheme(primary=Color(0xFF263B75))) {
 Scaffold(topBar={TopAppBar(title={Text("LeafAstronomie")})}) { p ->
 LazyColumn(Modifier.fillMaxSize().padding(p).padding(16.dp),verticalArrangement=Arrangement.spacedBy(12.dp)) {
 item { Text("Astronomie : explorer, comprendre et réviser",style=MaterialTheme.typography.titleLarge); Text("Chronologies, cartes, notions, fiches, sources et quiz, avec accès hors connexion.") }
 item { Row(horizontalArrangement=Arrangement.spacedBy(8.dp)) { listOf("Bibliothèque","Fiches","Quiz","Progression").forEach { t -> FilterChip(selected=tab==t,onClick={tab=t},label={Text(t)}) } } }
 item { OutlinedTextField(query,{query=it},Modifier.fillMaxWidth(),label={Text("Rechercher en astronomie")},singleLine=true) }
 if(tab=="Quiz") item { Text("Quiz et révisions : les séries corrigées seront ajoutées avec les chapitres détaillés.") }
 else if(tab=="Progression") item { Text("Suivi des notions étudiées et à revoir : module prévu dans le socle commun.") }
 else items(filtered) { topic -> ElevatedCard(onClick={selected=topic},modifier=Modifier.fillMaxWidth()) { Column(Modifier.padding(14.dp)) { Text(topic,style=MaterialTheme.typography.titleMedium); Text("Ouvrir les fiches et ressources →") } } }
 selected?.let { topic -> item { ElevatedCard { Column(Modifier.padding(14.dp),verticalArrangement=Arrangement.spacedBy(8.dp)) { Text(topic,style=MaterialTheme.typography.titleLarge); Text("Fiche de astronomie : repères, explication, exemples, documents, sources et notions associées."); OutlinedButton(onClick={selected=null}) { Text("Retour") } } } } }
 }
 }
 }
}
