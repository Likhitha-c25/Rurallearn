package in.rurallearn.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF17324D)
private val Green = Color(0xFF19795B)
private val Pale = Color(0xFFF3F7F5)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { RuralLearnApp() }
    }
}

@Composable
fun RuralLearnApp() {
    var selectedClass by remember { mutableIntStateOf(8) }
    var selectedTab by remember { mutableStateOf("Home") }
    var language by remember { mutableStateOf("ಕನ್ನಡ / English") }
    MaterialTheme(colorScheme = lightColorScheme(
        primary = Green, secondary = Ink, background = Pale, surface = Color.White
    )) {
        Scaffold(
            containerColor = Pale,
            bottomBar = {
                NavigationBar(containerColor = Color.White) {
                    listOf("Home", "Learn", "Notes", "Videos", "Profile").forEach { tab ->
                        NavigationBarItem(
                            selected = selectedTab == tab,
                            onClick = { selectedTab = tab },
                            icon = {
                                Icon(
                                    when(tab) {
                                        "Home" -> Icons.Default.Home
                                        "Learn" -> Icons.Default.MenuBook
                                        "Notes" -> Icons.Default.Description
                                        "Videos" -> Icons.Default.PlayCircle
                                        else -> Icons.Default.Person
                                    }, contentDescription = tab
                                )
                            },
                            label = { Text(tab) }
                        )
                    }
                }
            }
        ) { padding ->
            Column(Modifier.fillMaxSize().padding(padding)) {
                when (selectedTab) {
                    "Home" -> HomeScreen(selectedClass, { selectedClass = it }, language, { language = it })
                    "Learn" -> ContentScreen("Subjects & Chapters", selectedClass, "Select a subject to view its chapters.")
                    "Notes" -> ContentScreen("Notes Library", selectedClass, "Chapter notes will appear here when verified PDF or text materials are added.")
                    "Videos" -> ContentScreen("Video Library", selectedClass, "Teacher lessons will appear here when authorised video files are added.")
                    else -> ContentScreen("Student Profile", selectedClass, "Your learning progress and saved lessons will appear here.")
                }
            }
        }
    }
}

@Composable
fun HomeScreen(
    selectedClass: Int,
    onClass: (Int) -> Unit,
    language: String,
    onLanguage: (String) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(18.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Column {
                    Text("RURAL LEARN", color = Green, fontSize = 13.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                    Text("Learn. Grow. Succeed.", color = Ink, fontSize = 25.sp, fontWeight = FontWeight.Bold)
                    Text("Karnataka State Board • Classes 8–10", color = Color.DarkGray, fontSize = 12.sp)
                }
                Icon(Icons.Default.School, contentDescription = null, tint = Green, modifier = Modifier.size(42.dp))
            }
        }
        item {
            Card(colors = CardDefaults.cardColors(containerColor = Ink), shape = RoundedCornerShape(20.dp)) {
                Column(Modifier.padding(18.dp)) {
                    Text("Welcome to Rural Learn", color = Color.White, fontSize = 19.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(6.dp))
                    Text("Your learning space for Karnataka State Board studies.", color = Color.White.copy(alpha = .88f))
                    Spacer(Modifier.height(12.dp))
                    Text("Offline-ready learning library", color = Color(0xFFB8E8D5), fontWeight = FontWeight.SemiBold)
                }
            }
        }
        item { Text("Choose your class", fontSize = 19.sp, fontWeight = FontWeight.Bold, color = Ink) }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                (8..10).forEach { grade ->
                    Card(
                        modifier = Modifier.weight(1f).clickable { onClass(grade) },
                        colors = CardDefaults.cardColors(containerColor = if (selectedClass == grade) Green else Color.White),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Column(Modifier.fillMaxWidth().padding(vertical = 18.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("Class", color = if (selectedClass == grade) Color.White else Color.Gray)
                            Text("$grade", color = if (selectedClass == grade) Color.White else Ink, fontSize = 30.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
        item {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                Text("Learning language", color = Ink, fontWeight = FontWeight.SemiBold)
                TextButton(onClick = { onLanguage(if (language.startsWith("ಕನ್ನಡ")) "English" else "ಕನ್ನಡ / English") }) {
                    Text(language)
                }
            }
        }
        item { Text("Explore learning", fontSize = 19.sp, fontWeight = FontWeight.Bold, color = Ink) }
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                FeatureRow(Icons.Default.MenuBook, "Subjects & Chapters", "Explore the prescribed syllabus")
                FeatureRow(Icons.Default.Description, "Notes & Revision", "Chapter notes and summaries")
                FeatureRow(Icons.Default.PlayCircle, "Teacher Videos", "Watch lessons offline when downloaded")
                FeatureRow(Icons.Default.Quiz, "Quizzes & Tests", "Practise and check your understanding")
            }
        }
        item {
            Text("Content status: starter library", color = Color(0xFF8A5A00), fontSize = 12.sp)
            Text("Official chapter lists, verified notes and authorised teacher videos still need to be added. Sample content is not presented as the complete syllabus.", color = Color.DarkGray, fontSize = 12.sp)
        }
    }
}

@Composable
fun FeatureRow(icon: androidx.compose.ui.graphics.vector.ImageVector, title: String, subtitle: String) {
    Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(14.dp)) {
        Row(Modifier.fillMaxWidth().padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, contentDescription = null, tint = Green, modifier = Modifier.size(28.dp))
            Spacer(Modifier.width(12.dp))
            Column {
                Text(title, color = Ink, fontWeight = FontWeight.SemiBold)
                Text(subtitle, color = Color.Gray, fontSize = 12.sp)
            }
        }
    }
}

@Composable
fun ContentScreen(title: String, grade: Int, description: String) {
    Column(Modifier.fillMaxSize().padding(20.dp)) {
        Text("RURAL LEARN", color = Green, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
        Spacer(Modifier.height(8.dp))
        Text(title, color = Ink, fontSize = 25.sp, fontWeight = FontWeight.Bold)
        Text("Karnataka State Board • Class $grade", color = Color.Gray)
        Spacer(Modifier.height(20.dp))
        Card(colors = CardDefaults.cardColors(containerColor = Color.White)) {
            Column(Modifier.padding(18.dp)) {
                Text(description, color = Ink)
                Spacer(Modifier.height(10.dp))
                Text("Content will be populated from verified Karnataka State Board resources.", color = Color.Gray, fontSize = 12.sp)
            }
        }
    }
}
