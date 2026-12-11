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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

private data class Topic(val title:String,val section:String,val description:String)
private val topics=listOf(
 Topic("Système solaire","Planètes","Soleil, planètes, satellites naturels, astéroïdes et comètes."),
 Topic("Soleil et étoiles","Étoiles","Structure des étoiles, lumière, énergie et évolution."),
 Topic("Lune et éclipses","Observation","Phases lunaires, éclipses et observation du ciel."),
 Topic("Galaxies","Univers","Voie lactée, galaxies spirales et amas galactiques."),
 Topic("Cosmologie","Univers","Expansion de l'Univers, Big Bang et grandes structures."),
 Topic("Constellations","Observation","Repérage des constellations et étoiles principales."),
 Topic("Exploration spatiale","Astronautique","Sondes, télescopes, satellites et missions spatiales."),
 Topic("Exoplanètes","Planètes","Détection et diversité des planètes hors du système solaire."),
 Topic("Trous noirs","Astrophysique","Objets compacts dont la gravité empêche la lumière de s'échapper au-delà de l'horizon."),
 Topic("Nébuleuses","Astrophysique","Nuages de gaz et de poussières où naissent ou évoluent les étoiles."),
 Topic("Météorites et météores","Petits corps","Différence entre météoroïde, météore et météorite."),
 Topic("Comètes et astéroïdes","Petits corps","Petits corps du système solaire, composition et trajectoires."),
 Topic("Télescopes","Observation","Instruments optiques et radio pour observer l'Univers."),
 Topic("Mars et ses missions","Astronautique","Robots, orbiteurs et recherches sur la planète Mars.")
)
class MainActivity:ComponentActivity(){override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState);setContent{AstronomyHome()}}}
@OptIn(ExperimentalMaterial3Api::class)
@Composable private fun AstronomyHome(){
 val context= LocalContext.current
 val prefs=remember{context.getSharedPreferences("leaf_astronomie",0)}
 var query by remember{mutableStateOf("")};var section by remember{mutableStateOf("Tout")};var selected by remember{mutableStateOf<Topic?>(null)};var tab by remember{mutableStateOf("Explorer")}
 var favorites by remember{mutableStateOf(prefs.getStringSet("favorites", emptySet())?.toSet()?: emptySet())}
 var answer by remember{mutableStateOf("")}
 val sections=listOf("Tout","Planètes","Étoiles","Observation","Univers","Astronautique","Astrophysique","Petits corps")
 val filtered=topics.filter{(section=="Tout"||it.section==section)&&(it.title.contains(query,true)||it.description.contains(query,true))}
 MaterialTheme(colorScheme=lightColorScheme(primary=Color(0xFF285A49),secondary=Color(0xFFB58A58))){
 Scaffold(topBar={TopAppBar(title={Column { Text("LeafAstronomie"); Text("Explorer l'Univers", style=MaterialTheme.typography.labelSmall) }})}){padding->
 LazyColumn(Modifier.fillMaxSize().padding(padding).padding(16.dp),verticalArrangement=Arrangement.spacedBy(12.dp)){
 item{Text("L'Univers à portée de main",style=MaterialTheme.typography.headlineSmall);Text("Découvre le système solaire, les étoiles, les galaxies et les grandes missions spatiales.")}
 item{Row(horizontalArrangement=Arrangement.spacedBy(8.dp)){listOf("Explorer","Favoris","Quiz").forEach{FilterChip(selected=tab==it,onClick={tab=it},label={Text(it)})}}}
 if(tab=="Quiz"){item{QuizPanel("Quiz d’astronomie",listOf(QuizQuestion("Quelle étoile se trouve au centre du système solaire ?","Le Soleil",listOf("Sirius","Le Soleil","Véga")),QuizQuestion("Quelle planète est surnommée la planète rouge ?","Mars",listOf("Vénus","Mars","Jupiter")),QuizQuestion("Quel objet orbite autour de la Terre ?","La Lune",listOf("La Lune","Soleil","Saturne")),QuizQuestion("Comment appelle-t-on une planète située hors du système solaire ?","Exoplanète",listOf("Comète","Exoplanète","Astéroïde")),QuizQuestion("Quelle galaxie abrite le système solaire ?","La Voie lactée",listOf("Andromède","La Voie lactée","Sombrero"))),prefs)}} else{
 item{OutlinedTextField(query,{query=it},Modifier.fillMaxWidth(),label={Text("Rechercher une notion")},singleLine=true)}
 item{androidx.compose.foundation.lazy.LazyRow(horizontalArrangement=Arrangement.spacedBy(6.dp)){items(sections){s->FilterChip(selected=section==s,onClick={section=s},label={Text(s)})}}}
 val shown=if(tab=="Favoris")filtered.filter{favorites.contains(it.title)}else filtered
 items(shown){topic->ElevatedCard(onClick={selected=topic},modifier=Modifier.fillMaxWidth()){Row(Modifier.padding(14.dp)){Column(Modifier.weight(1f)){Text(topic.title,style=MaterialTheme.typography.titleMedium);Text(topic.section,style=MaterialTheme.typography.labelMedium);Text(topic.description,style=MaterialTheme.typography.bodySmall)};TextButton(onClick={val next=if(favorites.contains(topic.title))favorites-topic.title else favorites+topic.title;favorites=next;prefs.edit().putStringSet("favorites",next).apply()}){Text(if(favorites.contains(topic.title))"★" else "☆")}}}}
 if(shown.isEmpty())item{Text("Aucun résultat dans cette sélection.")}
 }
 selected?.let{topic->item{ElevatedCard{Column(Modifier.padding(16.dp),verticalArrangement=Arrangement.spacedBy(8.dp)){Text(topic.title,style=MaterialTheme.typography.titleLarge);Text(topic.section,style=MaterialTheme.typography.labelMedium);Text(topic.description);Text("Fiche pédagogique : définitions, repères, phénomènes à comprendre, exemples, ressources et sources à compléter.");OutlinedButton(onClick={selected=null}){Text("Retour")}}}}}
 }
 }}
}


private data class QuizQuestion(val prompt:String,val answer:String,val choices:List<String>)
@Composable
private fun QuizPanel(title:String,questions:List<QuizQuestion>,prefs:android.content.SharedPreferences){
 var index by remember{mutableStateOf(0)}
 var score by remember{mutableStateOf(0)}
 var selected by remember{mutableStateOf("")}
 Column(verticalArrangement=Arrangement.spacedBy(10.dp)){
  Text(title,style=MaterialTheme.typography.titleLarge)
  if(index<questions.size){
   val question=questions[index]
   Text("Question ${index+1} / ${questions.size}")
   Text(question.prompt)
   question.choices.forEach{choice->Row{RadioButton(selected=selected==choice,onClick={selected=choice});Text(choice,Modifier.padding(top=12.dp))}}
   if(selected.isNotEmpty()){
    Text(if(selected==question.answer)"Bonne réponse !" else "Réponse attendue : ${question.answer}")
    Button(onClick={val updated=score+(if(selected==question.answer)1 else 0);score=updated;prefs.edit().putInt("best_quiz",maxOf(prefs.getInt("best_quiz",0),updated)).apply();selected="";index++}){Text(if(index==questions.lastIndex)"Voir le résultat" else "Question suivante")}
   }
  }else{
   Text("Résultat : $score / ${questions.size}",style=MaterialTheme.typography.headlineSmall)
   Text("Meilleur score : ${prefs.getInt("best_quiz",0)} / ${questions.size}")
   Button(onClick={index=0;score=0;selected=""}){Text("Recommencer")}
  }
 }
}
