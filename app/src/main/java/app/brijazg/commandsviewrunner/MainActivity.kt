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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF06142D)
private val Blue = Color(0xFF168BFF)
private val Cyan = Color(0xFF25D9F2)
private val Panel = Color(0xFF10294B)
private val Muted = Color(0xFFB7C9E4)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = android.graphics.Color.rgb(6, 20, 45)
        window.navigationBarColor = android.graphics.Color.rgb(6, 20, 45)
        setContent {
            MaterialTheme(colorScheme = darkColorScheme(
                primary = Blue, secondary = Cyan, background = Navy, surface = Panel
            )) { Dashboard() }
        }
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

    val backdrop = Brush.verticalGradient(
        colors = listOf(Color(0xFF09295B), Navy, Color(0xFF030B1B))
    )
    Scaffold(
        containerColor = Color.Transparent,
        bottomBar = {
            Surface(color = Color(0xFF091D3A), tonalElevation = 10.dp) {
                Row(
                    Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 13.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Terminal, null, tint = Cyan, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text("COMMANDS VIEW RUNNER", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }
                    Text("v0.1.0", color = Cyan, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                }
            }
        }
    ) { padding ->
        Box(Modifier.fillMaxSize().background(backdrop).padding(padding)) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(start = 18.dp, end = 18.dp, top = 20.dp, bottom = 22.dp),
                verticalArrangement = Arrangement.spacedBy(15.dp)
            ) {
                item {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(color = Blue.copy(alpha = 0.18f), shape = RoundedCornerShape(14.dp)) {
                            Icon(Icons.Default.Terminal, null, tint = Cyan, modifier = Modifier.padding(12.dp).size(27.dp))
                        }
                        Spacer(Modifier.width(12.dp))
                        Column {
                            Text("BRIJAZG APPS  /  WORKSPACE", color = Cyan, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.4.sp)
                            Text("COMMAND CENTER", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                        }
                    }
                    Spacer(Modifier.height(18.dp))
                    Text("Your workflow.\nUnder control.", color = Color.White, fontSize = 31.sp, lineHeight = 36.sp, fontWeight = FontWeight.ExtraBold)
                    Spacer(Modifier.height(7.dp))
                    Text("One clear view for every project step.", color = Muted, fontSize = 14.sp)
                }
                item {
                    Card(
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Box(Modifier.background(Brush.linearGradient(listOf(Color(0xFF1267D8), Color(0xFF123C83), Color(0xFF0C2A55))))) {
                            Column(Modifier.padding(19.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Column(Modifier.weight(1f)) {
                                        Text("PROJECT OVERVIEW", color = Color(0xFFD8F7FF), fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.2.sp)
                                        Spacer(Modifier.height(7.dp))
                                        Text("Stay in the flow.", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                                    }
                                    Icon(Icons.Default.AutoAwesome, null, tint = Cyan, modifier = Modifier.size(38.dp))
                                }
                                Spacer(Modifier.height(9.dp))
                                Text("Organize extraction, cloning, installs, scripts, app changes, testing and releases from one dashboard.", color = Color(0xFFE0ECFF), fontSize = 13.sp, lineHeight = 19.sp)
                                Spacer(Modifier.height(14.dp))
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.Visibility, null, tint = Cyan, modifier = Modifier.size(17.dp))
                                    Spacer(Modifier.width(7.dp))
                                    Text("Private local workspace", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                                }
                            }
                        }
                    }
                }
                item {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("WORKFLOW PANELS", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp, letterSpacing = 1.sp)
                        Spacer(Modifier.weight(1f))
                        Text("7 AREAS", color = Cyan, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    }
                }
                items(sections.size) { index ->
                    val item = sections[index]
                    val active = selected == item.first
                    Card(
                        onClick = { selected = item.first },
                        colors = CardDefaults.cardColors(containerColor = if (active) Color(0xFF123F7D) else Panel.copy(alpha = 0.94f)),
                        shape = RoundedCornerShape(18.dp),
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp, if (active) Cyan.copy(alpha = 0.65f) else Color(0xFF25466E)
                        )
                    ) {
                        Row(Modifier.fillMaxWidth().padding(horizontal = 15.dp, vertical = 16.dp), verticalAlignment = Alignment.CenterVertically) {
                            Surface(color = Blue.copy(alpha = 0.18f), shape = RoundedCornerShape(12.dp)) {
                                Icon(item.third, null, tint = Cyan, modifier = Modifier.padding(10.dp).size(23.dp))
                            }
                            Spacer(Modifier.width(13.dp))
                            Column(Modifier.weight(1f)) {
                                Text(item.first, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                                Spacer(Modifier.height(3.dp))
                                Text(item.second, color = Muted, fontSize = 11.sp)
                            }
                            Icon(if (active) Icons.Default.CheckCircle else Icons.Default.ChevronRight, null, tint = if (active) Cyan else Muted)
                        }
                    }
                }
                item {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = Color(0xFF0B2343)),
                        shape = RoundedCornerShape(20.dp),
                        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF25466E))
                    ) {
                        Column(Modifier.padding(16.dp)) {
                            Text("QUICK NOTES", color = Cyan, fontWeight = FontWeight.Bold, fontSize = 11.sp, letterSpacing = 1.sp)
                            Spacer(Modifier.height(4.dp))
                            Text(selected, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                            Spacer(Modifier.height(10.dp))
                            OutlinedTextField(
                                value = note, onValueChange = { note = it },
                                modifier = Modifier.fillMaxWidth(),
                                placeholder = { Text("Add a progress note…", color = Muted) },
                                minLines = 2,
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = Cyan,
                                    unfocusedBorderColor = Color(0xFF36577F),
                                    focusedTextColor = Color.White,
                                    unfocusedTextColor = Color.White,
                                    cursorColor = Cyan
                                )
                            )
                            Button(
                                onClick = { if (note.isNotBlank()) { notes = notes + note.trim(); note = "" } },
                                modifier = Modifier.padding(top = 9.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = Blue),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Icon(Icons.Default.Add, null)
                                Spacer(Modifier.width(6.dp))
                                Text("Save note")
                            }
                            notes.forEach { Text("• $it", color = Muted, modifier = Modifier.padding(top = 7.dp), fontSize = 13.sp) }
                        }
                    }
                }
                item {
                    Text("© 2026 brijazg-apps. All rights reserved.", color = Muted, fontSize = 11.sp, modifier = Modifier.padding(vertical = 8.dp))
                }
            }
        }
    }
}
