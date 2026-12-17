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
import androidx.compose.ui.res.colorResource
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
    val colors: List<Int>,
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
        colors = listOf(R.color.mana_green, R.color.mana_black),
        colorLabels = listOf("G", "B"),
    ),
    DeckPreview(
        name = "Elven Politics",
        commander = "Commander",
        cardCount = 100,
        folder = "Guild Box",
        updated = "Updated 12 mo. ago",
        tags = "Elves, Politics, Group Hug, Tokens",
        colors = listOf(R.color.mana_green, R.color.mana_white),
        colorLabels = listOf("G", "W"),
    ),
    DeckPreview(
        name = "Squirreled Away",
        commander = "Commander",
        cardCount = 100,
        folder = "Genic Box",
        updated = "Updated 13 mo. ago",
        tags = "Squirrels, Food",
        colors = listOf(R.color.mana_green, R.color.mana_black),
        colorLabels = listOf("G", "B"),
    ),
    DeckPreview(
        name = "Peace Offering",
        commander = "Commander",
        cardCount = 100,
        folder = "Genic Box",
        updated = "Updated 16 mo. ago",
        tags = "Group Hug, Alternate Wincon, Draw",
        colors = listOf(R.color.mana_blue, R.color.mana_white, R.color.mana_green),
        colorLabels = listOf("U", "W", "G"),
    ),
)

private val deckFolders = listOf("Guild Box", "Genic Box", "Eclipse Box", "Boulder Box")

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
            containerColor = colorResource(R.color.app_background),
            bottomBar = {
                NavigationBar(containerColor = colorResource(R.color.navigation_bar)) {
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
                    containerColor = colorResource(R.color.mana_green),
                    contentColor = colorResource(R.color.mana_green),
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
                            color = colorResource(R.color.text_white),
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
                                containerColor = if (selectedFolder == null) colorResource(R.color.mana_green) else colorResource(R.color.control_surface),
                                contentColor = colorResource(R.color.text_white),
                            ),
                        ) {
                            Text("Folders")
                        }
                        Button(
                            onClick = { selectedFolder = null },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = colorResource(R.color.control_surface),
                                contentColor = colorResource(R.color.text_white),
                            ),
                        ) {
                            Text("Filter")
                        }
                        Spacer(Modifier.weight(1f))
                        Text("Updated ⌄", color = colorResource(R.color.secondary_text), style = MaterialTheme.typography.labelLarge)
                    }
                }

                item {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text("FOLDERS", style = MaterialTheme.typography.labelLarge, color = colorResource(R.color.text_white))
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
                        Text("YOUR DECKS", style = MaterialTheme.typography.labelLarge, color = colorResource(R.color.text_white))
                        Text("${visibleDecks.size}", color = colorResource(R.color.tertiary_text))
                    }
                }

                if (visibleDecks.isEmpty()) {
                    item {
                        Text(
                            "No decks found. Try another search or folder.",
                            modifier = Modifier.padding(vertical = 24.dp),
                            color = colorResource(R.color.tertiary_text),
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
            containerColor = if (selected) colorResource(R.color.mana_green) else colorResource(R.color.unselected_folder_surface),
        ),
        shape = RoundedCornerShape(10.dp),
    ) {
        Text("▰", color = colorResource(R.color.primary_icon))
        Spacer(Modifier.width(7.dp))
        Text(name, color = colorResource(R.color.text_white), maxLines = 1)
    }
}

@Composable
private fun DeckCard(deck: DeckPreview) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = colorResource(R.color.card_surface)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
                    .background(Brush.linearGradient(deck.colors.map { colorResource(it) })),
            ) {
                Text(
                    "✦",
                    modifier = Modifier
                        .align(Alignment.Center)
                        .padding(bottom = 16.dp),
                    color = colorResource(R.color.white_overlay),
                    style = MaterialTheme.typography.displayLarge,
                )
                Text(
                    deck.updated,
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(10.dp)
                        .clip(RoundedCornerShape(6.dp))
                        .background(colorResource(R.color.black_overlay))
                        .padding(horizontal = 8.dp, vertical = 4.dp),
                    color = colorResource(R.color.text_white),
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
                    Text(deck.name, color = colorResource(R.color.text_white), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(3.dp))
                    Text(
                        "${deck.commander} · ${deck.cardCount} cards",
                        color = colorResource(R.color.tertiary_text),
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }
                Text("⋮", color = colorResource(R.color.tertiary_text), style = MaterialTheme.typography.titleLarge)
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 14.dp, top = 10.dp, end = 14.dp),
                horizontalArrangement = Arrangement.spacedBy(5.dp),
            ) {
                deck.colorLabels.forEach { color ->
                    val swatch = when (color) {
                        "W" -> R.color.mana_white
                        "U" -> R.color.mana_blue
                        "B" -> R.color.mana_black
                        "R" -> R.color.mana_red
                        "G" -> R.color.mana_green
                        "C" -> R.color.mana_colorless
                        else -> R.color.mana_colorless
                    }
                    val labelColor = when (color) {
                        "W", "C" -> R.color.navigation_bar
                        else -> R.color.text_white
                    }
                    Box(
                        modifier = Modifier
                            .size(22.dp)
                            .clip(CircleShape)
                            .background(colorResource(swatch)),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(color, color = colorResource(labelColor), style = MaterialTheme.typography.labelSmall)
                    }
                }
            }

            Row(
                modifier = Modifier.padding(start = 14.dp, top = 10.dp, end = 14.dp, bottom = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text("◆", color = colorResource(R.color.mana_green), style = MaterialTheme.typography.labelMedium)
                Spacer(Modifier.width(7.dp))
                Text(
                    deck.tags,
                    color = colorResource(R.color.secondary_text),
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
