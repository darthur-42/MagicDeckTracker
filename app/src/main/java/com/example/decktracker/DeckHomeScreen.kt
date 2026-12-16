package com.example.decktracker

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

private data class DeckPreview(
    val name: String,
    val commander: String,
    val cardCount: Int,
    val folder: String,
    val updated: String,
    val tags: String,
    val colors: List<Color>,
    val colorLabels: List<String>,
)

private val sampleDecks = listOf(
    DeckPreview(
        name = "Elven Perfection",
        commander = "Commander",
        cardCount = 100,
        folder = "Guild Box",
        updated = "Updated 7 mo. ago",
        tags = "Elves, -1/-1 Counters, Reanimator",
        colors = listOf(Color(0xFF536B42), Color(0xFFB88A5A), Color(0xFF263B31)),
        colorLabels = listOf("G", "B"),
    ),
    DeckPreview(
        name = "Elven Politics",
        commander = "Commander",
        cardCount = 100,
        folder = "Guild Box",
        updated = "Updated 12 mo. ago",
        tags = "Elves, Politics, Group Hug, Tokens",
        colors = listOf(Color(0xFF725C4E), Color(0xFFB7A58B), Color(0xFF313B43)),
        colorLabels = listOf("G", "W"),
    ),
    DeckPreview(
        name = "Squirreled Away",
        commander = "Commander",
        cardCount = 100,
        folder = "Genic Box",
        updated = "Updated 13 mo. ago",
        tags = "Squirrels, Food",
        colors = listOf(Color(0xFF7F5D38), Color(0xFF78904D), Color(0xFF3B4532)),
        colorLabels = listOf("G", "B"),
    ),
    DeckPreview(
        name = "Peace Offering",
        commander = "Commander",
        cardCount = 100,
        folder = "Genic Box",
        updated = "Updated 16 mo. ago",
        tags = "Group Hug, Alternate Wincon, Draw",
        colors = listOf(Color(0xFF567886), Color(0xFFB4A96F), Color(0xFF374951)),
        colorLabels = listOf("U", "W", "G"),
    ),
)

private val deckFolders = listOf("Guild Box", "Genic Box", "Eclipse Box", "Boulder Box", "Deprecated")

@Composable
fun DeckHomeScreen(
    modifier: Modifier = Modifier,
    onAddDeck: () -> Unit = {},
) {
    var searchText by remember { mutableStateOf("") }
    var selectedFolder by remember { mutableStateOf<String?>(null) }
    var selectedTab by remember { mutableStateOf("Decks") }

    val visibleDecks = sampleDecks.filter { deck ->
        val matchesSearch = deck.name.contains(searchText, ignoreCase = true)
        val matchesFolder = selectedFolder == null || deck.folder == selectedFolder
        matchesSearch && matchesFolder
    }

    MaterialTheme(colorScheme = darkColorScheme()) {
        Scaffold(
            modifier = modifier.fillMaxSize(),
            containerColor = Color(0xFF171717),
            bottomBar = {
                NavigationBar(containerColor = Color(0xFF202020)) {
                    listOf("Decks", "Cards", "More").forEach { tab ->
                        NavigationBarItem(
                            selected = selectedTab == tab,
                            onClick = { selectedTab = tab },
                            icon = { Text(if (tab == "Decks") "▰" else if (tab == "Cards") "▧" else "⋯") },
                            label = { Text(tab) },
                        )
                    }
                }
            },
            floatingActionButton = {
                FloatingActionButton(
                    onClick = onAddDeck,
                    containerColor = Color(0xFFB9D7C0),
                    contentColor = Color(0xFF152018),
                ) {
                    Text("+", style = MaterialTheme.typography.headlineMedium)
                }
            },
        ) { innerPadding ->
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentPadding = androidx.compose.foundation.layout.PaddingValues(
                    start = 16.dp,
                    top = 18.dp,
                    end = 16.dp,
                    bottom = 96.dp,
                ),
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Text(
                            "My Decks",
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold,
                        )
                        TextButton(onClick = { selectedFolder = null }) {
                            Text("⋮", style = MaterialTheme.typography.titleLarge)
                        }
                    }
                }

                item {
                    OutlinedTextField(
                        value = searchText,
                        onValueChange = { searchText = it },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        placeholder = { Text("Search your decks") },
                        leadingIcon = { Text("⌕", style = MaterialTheme.typography.titleLarge) },
                    )
                }

                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Button(
                            onClick = { selectedFolder = null },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (selectedFolder == null) Color(0xFF35443A) else Color(0xFF292929),
                            ),
                        ) {
                            Text("Folders")
                        }
                        Button(
                            onClick = { selectedFolder = null },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF292929)),
                        ) {
                            Text("Filter")
                        }
                        Spacer(Modifier.weight(1f))
                        Text("Updated ⌄", color = Color(0xFFCFD2CE), style = MaterialTheme.typography.labelLarge)
                    }
                }

                item {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text("FOLDERS", style = MaterialTheme.typography.labelLarge, color = Color(0xFFB8BDB9))
                            TextButton(onClick = { selectedFolder = null }) {
                                Text("See all")
                            }
                        }
                        Row(
                            modifier = Modifier.horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            deckFolders.forEach { folder ->
                                FolderChip(
                                    name = folder,
                                    selected = selectedFolder == folder,
                                    onClick = {
                                        selectedFolder = if (selectedFolder == folder) null else folder
                                    },
                                )
                            }
                        }
                    }
                }

                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text("YOUR DECKS", style = MaterialTheme.typography.labelLarge, color = Color(0xFFB8BDB9))
                        Text("${visibleDecks.size}", color = Color(0xFFB8BDB9))
                    }
                }

                if (visibleDecks.isEmpty()) {
                    item {
                        Text(
                            "No decks found. Try another search or folder.",
                            modifier = Modifier.padding(vertical = 24.dp),
                            color = Color(0xFFB8BDB9),
                        )
                    }
                } else {
                    items(visibleDecks, key = { it.name }) { deck ->
                        DeckCard(deck)
                    }
                }
            }
        }
    }
}

@Composable
private fun FolderChip(
    name: String,
    selected: Boolean,
    onClick: () -> Unit,
) {
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            containerColor = if (selected) Color(0xFF35443A) else Color(0xFF242424),
        ),
        shape = RoundedCornerShape(10.dp),
    ) {
        Text("▰", color = Color(0xFFE0E2DE))
        Spacer(Modifier.width(7.dp))
        Text(name, maxLines = 1)
    }
}

@Composable
private fun DeckCard(deck: DeckPreview) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF222222)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
                    .background(Brush.linearGradient(deck.colors)),
            ) {
                Text(
                    "✦",
                    modifier = Modifier
                        .align(Alignment.Center)
                        .padding(bottom = 16.dp),
                    color = Color.White.copy(alpha = 0.28f),
                    style = MaterialTheme.typography.displayLarge,
                )
                Text(
                    deck.updated,
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(10.dp)
                        .clip(RoundedCornerShape(6.dp))
                        .background(Color.Black.copy(alpha = 0.55f))
                        .padding(horizontal = 8.dp, vertical = 4.dp),
                    color = Color.White,
                    style = MaterialTheme.typography.labelSmall,
                )
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 14.dp, top = 12.dp, end = 14.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top,
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(deck.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(3.dp))
                    Text(
                        "${deck.commander} · ${deck.cardCount} cards",
                        color = Color(0xFFB8BDB9),
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }
                Text("⋮", color = Color(0xFFB8BDB9), style = MaterialTheme.typography.titleLarge)
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 14.dp, top = 10.dp, end = 14.dp),
                horizontalArrangement = Arrangement.spacedBy(5.dp),
            ) {
                deck.colorLabels.forEach { color ->
                    val swatch = when (color) {
                        "W" -> Color(0xFFE7E0C8)
                        "U" -> Color(0xFF75AFC4)
                        "B" -> Color(0xFF8A7B8C)
                        "R" -> Color(0xFFCF765D)
                        else -> Color(0xFF84A978)
                    }
                    Box(
                        modifier = Modifier
                            .size(22.dp)
                            .clip(CircleShape)
                            .background(swatch),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(color, color = Color(0xFF202020), style = MaterialTheme.typography.labelSmall)
                    }
                }
            }

            Row(
                modifier = Modifier.padding(start = 14.dp, top = 10.dp, end = 14.dp, bottom = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text("◆", color = Color(0xFFB9D7C0), style = MaterialTheme.typography.labelMedium)
                Spacer(Modifier.width(7.dp))
                Text(
                    deck.tags,
                    color = Color(0xFFCFD2CE),
                    style = MaterialTheme.typography.bodySmall,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun DeckHomeScreenPreview() {
    DeckHomeScreen()
}
