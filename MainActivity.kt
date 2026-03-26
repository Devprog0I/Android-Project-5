package com.example.task5

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.task5.data.Character
import com.example.task5.data.Episode
import com.example.task5.data.Location
import com.example.task5.ui.*
import com.example.task5.ui.theme.Task5Theme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Task5Theme {
                RickMortyAppMain()
            }
        }
    }
}

@Composable
fun RickMortyAppMain(viewModel: RickMortyViewModel = hiltViewModel()) {
    var selectedCharacter by remember { mutableStateOf<Character?>(null) }
    var selectedLocation by remember { mutableStateOf<Location?>(null) }
    var selectedEpisode by remember { mutableStateOf<Episode?>(null) }

    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        if (selectedCharacter != null) {
            CharacterDetailScreen(character = selectedCharacter!!, onBack = { selectedCharacter = null })
        } else if (selectedLocation != null) {
            LocationDetailScreen(location = selectedLocation!!, onBack = { selectedLocation = null })
        } else if (selectedEpisode != null) {
            EpisodeDetailScreen(episode = selectedEpisode!!, onBack = { selectedEpisode = null })
        } else {
            MainTabsScreen(viewModel, 
                onCharacterClick = { selectedCharacter = it },
                onLocationClick = { selectedLocation = it },
                onEpisodeClick = { selectedEpisode = it }
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainTabsScreen(
    viewModel: RickMortyViewModel,
    onCharacterClick: (Character) -> Unit,
    onLocationClick: (Location) -> Unit,
    onEpisodeClick: (Episode) -> Unit
) {
    val tabs = listOf("Characters", "Locations", "Episodes")
    val pagerState = rememberPagerState(pageCount = { tabs.size })
    val scope = rememberCoroutineScope()
    var searchQuery by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            Column {
                TopAppBar(title = { Text("Rick and Morty") })
                TextField(
                    value = searchQuery,
                    onValueChange = { 
                        searchQuery = it
                        when (pagerState.currentPage) {
                            0 -> viewModel.getCharacters(it)
                            1 -> viewModel.getLocations(it)
                            2 -> viewModel.getEpisodes(it)
                        }
                    },
                    modifier = Modifier.fillMaxWidth().padding(8.dp),
                    placeholder = { Text("Search...") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    singleLine = true
                )
                TabRow(selectedTabIndex = pagerState.currentPage) {
                    tabs.forEachIndexed { index, title ->
                        Tab(
                            selected = pagerState.currentPage == index,
                            onClick = { scope.launch { pagerState.animateScrollToPage(index) } },
                            text = { Text(title) }
                        )
                    }
                }
            }
        }
    ) { padding ->
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.padding(padding)
        ) { page ->
            when (page) {
                0 -> ListScreen(viewModel.characterState) { character ->
                    CharacterCard(character) { onCharacterClick(character) }
                }
                1 -> ListScreen(viewModel.locationState) { location ->
                    LocationCard(location) { onLocationClick(location) }
                }
                2 -> ListScreen(viewModel.episodeState) { episode ->
                    EpisodeCard(episode) { onEpisodeClick(episode) }
                }
            }
        }
    }
}
