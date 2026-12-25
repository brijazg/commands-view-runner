package app.brijazg.commandsviewrunner

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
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

private val Navy = Color(0xFF071A33)
private val Blue = Color(0xFF1677F8)
private val Panel = Color(0xFF102947)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme(colorScheme = darkColorScheme(
            primary = Blue, background = Navy, surface = Panel
        )) { Dashboard() } }
    }
}

@Composable
fun Dashboard() {
    val sections = listOf(
        Triple("Extract", "Track files and project extraction", Icons.Default.FolderOpen),
        Triple("Clone", "Track repository cloning", Icons.Default.ContentCopy),
        Triple("Install", "Track dependencies and installations", Icons.Default.Download),
        Triple("Scripts", "Review script changes and notes", Icons.Default.Code),
        Triple("App changes", "Follow application modifications", Icons.Default.Apps),
        Triple("Testing", "Record checks and test results", Icons.Default.BugReport),
        Triple("Updates & releases", "Track versions and release readiness", Icons.Default.Publish)
    )
    var selected by remember { mutableStateOf("Overview") }
    var note by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf(listOf<String>()) }

    Scaffold(containerColor = Navy, bottomBar = {
        Surface(color = Panel) {
            Row(Modifier.fillMaxWidth().padding(12.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Commands View Runner", color = Color.White, fontSize = 12.sp)
                Text("v0.0.1", color = Blue, fontWeight = FontWeight.Bold)
            }
        }
    }) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Text("COMMAND CENTER", color = Blue, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                Text("Commands View Runner", color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.Bold)
                Text("Your project workflow, in one view.", color = Color.LightGray)
            }
            item {
                Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(18.dp)) {
                    Column(Modifier.padding(16.dp)) {
                        Text("Project overview", color = Color.White, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(8.dp))
                        Text("Follow extraction, cloning, installs, scripts, app changes, tests and releases.", color = Color.LightGray)
                        Spacer(Modifier.height(12.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Visibility, null, tint = Blue)
                            Spacer(Modifier.width(8.dp))
                            Text("Local tracking dashboard", color = Blue, fontSize = 13.sp)
                        }
                    }
                }
            }
            item {
                Text("WORKFLOW PANELS", color = Color.White, fontWeight = FontWeight.Bold)
            }
            items(sections) { item ->
                Card(
                    onClick = { selected = item.first },
                    colors = CardDefaults.cardColors(containerColor = if (selected == item.first) Blue.copy(alpha = 0.22f) else Panel),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Row(Modifier.fillMaxWidth().padding(15.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(item.third, null, tint = Blue, modifier = Modifier.size(28.dp))
                        Spacer(Modifier.width(14.dp))
                        Column(Modifier.weight(1f)) {
                            Text(item.first, color = Color.White, fontWeight = FontWeight.SemiBold)
                            Text(item.second, color = Color.LightGray, fontSize = 12.sp)
                        }
                        Icon(Icons.Default.ChevronRight, null, tint = Color.LightGray)
                    }
                }
            }
            item {
                Text("QUICK NOTES — $selected", color = Color.White, fontWeight = FontWeight.Bold)
                OutlinedTextField(
                    value = note, onValueChange = { note = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("Add a progress note…") },
                    minLines = 2
                )
                Button(
                    onClick = { if (note.isNotBlank()) { notes = notes + note.trim(); note = "" } },
                    modifier = Modifier.padding(top = 8.dp)
                ) { Icon(Icons.Default.Add, null); Spacer(Modifier.width(6.dp)); Text("Save note") }
                notes.forEach { Text("• $it", color = Color.LightGray, modifier = Modifier.padding(top = 6.dp)) }
            }
            item {
                Text("© brijazg-apps", color = Blue, fontSize = 12.sp, modifier = Modifier.padding(vertical = 12.dp))
            }
        }
    }
}
