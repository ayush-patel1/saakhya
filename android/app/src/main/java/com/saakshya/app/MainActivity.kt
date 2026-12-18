package com.saakshya.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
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

private val Ink = Color(0xFF171717)
private val Yellow = Color(0xFFFFE600)
private val Canvas = Color(0xFFF5F5F2)
private val Muted = Color(0xFF777777)
private val Green = Color(0xFF247A4B)
private val Red = Color(0xFFB93832)

data class CheckItem(val id: Int, val title: String, val hint: String, val required: Boolean = true)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { SaakshyaApp() }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SaakshyaApp() {
    val checks = remember {
        listOf(
            CheckItem(1, "Confirm equipment identity", "Read the asset tag and compare it with the work order."),
            CheckItem(2, "Capture overview photo", "Include the equipment and its surrounding context."),
            CheckItem(3, "Capture nameplate evidence", "Make sure the tag is readable and in focus."),
            CheckItem(4, "Record observed condition", "Describe only what you can directly observe."),
            CheckItem(5, "Submit for supervisor review", "Unresolved or conflicting evidence must be reviewed.")
        )
    }
    val completed = remember { mutableStateListOf<Int>() }
    var selectedTab by remember { mutableIntStateOf(0) }
    var showInfo by remember { mutableStateOf(false) }
    val progress = completed.size.toFloat() / checks.size

    Scaffold(
        containerColor = Canvas,
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("saakshya", fontWeight = FontWeight.Black, fontSize = 22.sp, color = Ink)
                        Text("FIELD TASK COPILOT", fontSize = 9.sp, letterSpacing = 2.sp, color = Muted)
                    }
                },
                actions = {
                    IconButton(onClick = { showInfo = true }) {
                        Icon(Icons.Default.Info, contentDescription = "About Saakshya", tint = Ink)
                    }
                    Box(Modifier.padding(end = 16.dp).size(34.dp).background(Yellow, CircleShape), contentAlignment = Alignment.Center) {
                        Text("AP", fontWeight = FontWeight.Bold, color = Ink, fontSize = 12.sp)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Canvas)
            )
        },
        bottomBar = {
            NavigationBar(containerColor = Color.White) {
                NavigationBarItem(selected = selectedTab == 0, onClick = { selectedTab = 0 },
                    icon = { Icon(Icons.Default.Dashboard, null) }, label = { Text("Home") })
                NavigationBarItem(selected = selectedTab == 1, onClick = { selectedTab = 1 },
                    icon = { Icon(Icons.Default.Checklist, null) }, label = { Text("Checklist") })
                NavigationBarItem(selected = selectedTab == 2, onClick = { selectedTab = 2 },
                    icon = { Icon(Icons.Default.FactCheck, null) }, label = { Text("Review") })
            }
        }
    ) { padding ->
        when (selectedTab) {
            0 -> Dashboard(padding, progress, completed.size, checks.size, onStart = { selectedTab = 1 })
            1 -> ChecklistScreen(padding, checks, completed, onCapture = { showInfo = true })
            else -> ReviewScreen(padding, checks.size, completed.size)
        }
    }

    if (showInfo) {
        AlertDialog(
            onDismissRequest = { showInfo = false },
            title = { Text("Capture tools — next milestone") },
            text = { Text("Camera evidence, Hindi/Hinglish speech capture, OCR and evidence linking are being added next. This starter does not pretend to have captured or verified evidence.") },
            confirmButton = { TextButton(onClick = { showInfo = false }) { Text("Got it") } }
        )
    }
}

@Composable
private fun Dashboard(padding: PaddingValues, progress: Float, done: Int, total: Int, onStart: () -> Unit) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 18.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(top = 14.dp, bottom = 24.dp)
    ) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("Good morning", color = Muted, fontSize = 13.sp)
                    Text("Ready for the field?", color = Ink, fontSize = 25.sp, fontWeight = FontWeight.Bold)
                }
                Surface(color = Yellow, shape = RoundedCornerShape(12.dp)) {
                    Text("WORKER", Modifier.padding(horizontal = 12.dp, vertical = 8.dp), fontSize = 10.sp, fontWeight = FontWeight.ExtraBold)
                }
            }
        }
        item {
            Card(colors = CardDefaults.cardColors(containerColor = Ink), shape = RoundedCornerShape(20.dp)) {
                Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("ASSIGNED TASK", color = Yellow, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
                        Spacer(Modifier.weight(1f))
                        Surface(color = Color(0xFF333333), shape = RoundedCornerShape(50)) {
                            Text("DEMO", Modifier.padding(horizontal = 10.dp, vertical = 5.dp), color = Yellow, fontSize = 10.sp)
                        }
                    }
                    Text("Field equipment\nverification", color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.Bold, lineHeight = 30.sp)
                    Text("Illustrative task • Site A • Work order DEMO-001", color = Color.LightGray, fontSize = 12.sp)
                    HorizontalDivider(color = Color.DarkGray)
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text("$done of $total steps", color = Color.White, fontWeight = FontWeight.SemiBold)
                            Text("Checklist progress", color = Color.LightGray, fontSize = 11.sp)
                        }
                        Text("${(progress * 100).toInt()}%", color = Yellow, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                    }
                    LinearProgressIndicator(progress = { progress }, modifier = Modifier.fillMaxWidth().height(7.dp), color = Yellow, trackColor = Color.DarkGray)
                    Button(onClick = onStart, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = Yellow, contentColor = Ink)) {
                        Text("Continue task", fontWeight = FontWeight.Bold)
                        Spacer(Modifier.width(8.dp))
                        Icon(Icons.Default.ArrowForward, null)
                    }
                }
            }
        }
        item {
            Text("YOUR WORKFLOW", fontWeight = FontWeight.Bold, color = Ink, fontSize = 12.sp, letterSpacing = 1.sp)
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                MetricCard("01", "Capture", "Voice + photos", Modifier.weight(1f))
                MetricCard("02", "Verify", "Evidence checks", Modifier.weight(1f))
                MetricCard("03", "Escalate", "Human review", Modifier.weight(1f))
            }
        }
        item {
            Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(16.dp)) {
                Row(Modifier.padding(16.dp), verticalAlignment = Alignment.Top) {
                    Icon(Icons.Default.Info, contentDescription = null, tint = Muted)
                    Spacer(Modifier.width(10.dp))
                    Column {
                        Text("Prototype notice", fontWeight = FontWeight.Bold, color = Ink)
                        Text("This is a provisional demo workflow, not an organizer-issued task pack or a certified inspection.", color = Muted, fontSize = 12.sp)
                    }
                }
            }
        }
    }
}

@Composable
private fun MetricCard(number: String, title: String, subtitle: String, modifier: Modifier) {
    Card(modifier = modifier, colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(14.dp)) {
        Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
            Text(number, color = Color(0xFF9A8500), fontWeight = FontWeight.Black, fontSize = 11.sp)
            Text(title, color = Ink, fontWeight = FontWeight.Bold, fontSize = 13.sp)
            Text(subtitle, color = Muted, fontSize = 10.sp)
        }
    }
}

@Composable
private fun ChecklistScreen(padding: PaddingValues, checks: List<CheckItem>, completed: MutableList<Int>, onCapture: () -> Unit) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 18.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(top = 18.dp, bottom = 24.dp)
    ) {
        item {
            Text("Task checklist", color = Ink, fontSize = 25.sp, fontWeight = FontWeight.Bold)
            Text("Complete each step and attach supporting evidence.", color = Muted, fontSize = 13.sp)
        }
        item {
            Card(colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF6C2)), shape = RoundedCornerShape(12.dp)) {
                Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Lightbulb, null, tint = Ink)
                    Spacer(Modifier.width(10.dp))
                    Text("Record what you see. If something is unclear, flag it instead of guessing.", color = Ink, fontSize = 12.sp)
                }
            }
        }
        items(checks.size) { index ->
            val item = checks[index]
            val isDone = completed.contains(item.id)
            Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(14.dp)) {
                Column(Modifier.padding(15.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(color = if (isDone) Color(0xFFE5F4EA) else Canvas, shape = CircleShape) {
                            Box(Modifier.size(30.dp), contentAlignment = Alignment.Center) {
                                if (isDone) Icon(Icons.Default.Check, null, tint = Green)
                                else Text("%02d".format(item.id), fontWeight = FontWeight.Bold, fontSize = 11.sp)
                            }
                        }
                        Spacer(Modifier.width(10.dp))
                        Column(Modifier.weight(1f)) {
                            Text(item.title, color = Ink, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                            Text(if (isDone) "Marked complete" else "Evidence required", color = if (isDone) Green else Muted, fontSize = 11.sp)
                        }
                        Checkbox(checked = isDone, onCheckedChange = { checked ->
                            if (checked) completed.add(item.id) else completed.remove(item.id)
                        }, colors = CheckboxDefaults.colors(checkedColor = Green))
                    }
                    Text(item.hint, color = Muted, fontSize = 12.sp)
                    OutlinedButton(onClick = onCapture, modifier = Modifier.fillMaxWidth()) {
                        Icon(Icons.Default.AddAPhoto, null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(7.dp))
                        Text("Add evidence (coming next)")
                    }
                }
            }
        }
    }
}

@Composable
private fun ReviewScreen(padding: PaddingValues, total: Int, done: Int) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 18.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
        contentPadding = PaddingValues(top = 18.dp, bottom = 24.dp)
    ) {
        item {
            Text("Review & handoff", color = Ink, fontSize = 25.sp, fontWeight = FontWeight.Bold)
            Text("A transparent snapshot of the current task state.", color = Muted, fontSize = 13.sp)
        }
        item {
            Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(16.dp)) {
                Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("COMPLETION SUMMARY", color = Muted, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                    Text("$done / $total steps marked complete", color = Ink, fontWeight = FontWeight.Bold, fontSize = 21.sp)
                    LinearProgressIndicator(progress = { done.toFloat() / total }, modifier = Modifier.fillMaxWidth().height(8.dp), color = Green)
                    HorizontalDivider()
                    SummaryRow("Evidence files", "0 attached", Muted)
                    SummaryRow("Open exceptions", "Not evaluated", Red)
                    SummaryRow("Supervisor status", "Pending review", Muted)
                }
            }
        }
        item {
            Card(colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF1E9)), shape = RoundedCornerShape(14.dp)) {
                Row(Modifier.padding(16.dp), verticalAlignment = Alignment.Top) {
                    Icon(Icons.Default.WarningAmber, null, tint = Red)
                    Spacer(Modifier.width(10.dp))
                    Column {
                        Text("Not ready for sign-off", color = Ink, fontWeight = FontWeight.Bold)
                        Text("No evidence has been captured or validated in this prototype. Completion ticks alone do not establish that the task is correct.", color = Muted, fontSize = 12.sp)
                    }
                }
            }
        }
        item {
            Button(onClick = {}, enabled = false, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(disabledContainerColor = Color.LightGray)) {
                Text("Generate review dossier — coming next")
            }
        }
    }
}

@Composable
private fun SummaryRow(label: String, value: String, valueColor: Color) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, color = Muted, fontSize = 12.sp)
        Text(value, color = valueColor, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
    }
}
