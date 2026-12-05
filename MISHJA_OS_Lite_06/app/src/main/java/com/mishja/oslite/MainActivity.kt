package com.mishja.oslite

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import android.content.Intent
import android.net.Uri

private val Bg = Color(0xFF08090B)
private val Panel = Color(0xFF15171C)
private val Panel2 = Color(0xFF20232A)
private val Red = Color(0xFFFF334F)
private val Green = Color(0xFF75D69A)
private val TextMain = Color(0xFFE9EDF3)
private val Muted = Color(0xFF9299A5)

private data class AppItem(val name: String, val glyph: String, val tint: Color)
private val appItems = listOf(
    AppItem("Phone","☎",Red), AppItem("Messages","▤",Color(0xFF63B8FF)),
    AppItem("Camera","◉",Color(0xFFB6BCC8)), AppItem("Gallery","▧",Color(0xFFCA82E8)),
    AppItem("Browser","⌘",Color(0xFF63B8FF)), AppItem("Files","▣",Color(0xFFE0B45E)),
    AppItem("Settings","⚙",Muted), AppItem("Music","♫",Color(0xFFE87991)),
    AppItem("PICKLE JAR","⌁",Green), AppItem("Maps","⌖",Green),
    AppItem("Clock","◷",Color(0xFFE0B45E)), AppItem("Tools","▤",Color(0xFFB59AE8)),
    AppItem("MISHJA Store","▦",Red), AppItem("Wilderness","♧",Green)
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MishjaApp { url -> startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url))) } }
    }
}

@Composable
private fun MishjaApp(openUrl: (String) -> Unit) {
    var page by remember { mutableStateOf("HOME") }
    var number by remember { mutableStateOf("") }
    var calling by remember { mutableStateOf(false) }
    var muted by remember { mutableStateOf(false) }
    var held by remember { mutableStateOf(false) }
    var speaker by remember { mutableStateOf(false) }
    var btAudio by remember { mutableStateOf(false) }
    var contacts by remember { mutableStateOf(listOf<Pair<String,String>>()) }
    var contactName by remember { mutableStateOf("") }
    var contactPhone by remember { mutableStateOf("") }
    var messages by remember { mutableStateOf(listOf("MISHJA: Welcome to your local demo inbox.")) }
    var draft by remember { mutableStateOf("") }
    var captures by remember { mutableIntStateOf(0) }
    var address by remember { mutableStateOf("https://duckduckgo.com") }
    var notes by remember { mutableStateOf(listOf("Welcome to MISHJA Notes.")) }
    var note by remember { mutableStateOf("") }
    var installed by remember { mutableStateOf(setOf("VLC Player","F-Droid")) }
    var wifi by remember { mutableStateOf(true) }
    var mobile by remember { mutableStateOf(true) }
    var bluetooth by remember { mutableStateOf(true) }
    var dnd by remember { mutableStateOf(false) }
    var flash by remember { mutableStateOf(false) }
    var brightness by remember { mutableFloatStateOf(.70f) }
    var playing by remember { mutableStateOf(false) }
    var track by remember { mutableIntStateOf(0) }
    var wildernessTopic by remember { mutableStateOf("Survival basics") }
    var wildernessQuestion by remember { mutableStateOf("") }
    var wildernessAnswer by remember { mutableStateOf("") }
    var module by remember { mutableStateOf("Wi-Fi Analyzer") }
    var gameOverlay by remember { mutableStateOf(true) }
    var autoShow by remember { mutableStateOf(true) }
    var compact by remember { mutableStateOf(true) }
    var timerRunning by remember { mutableStateOf(false) }
    var stopwatchRunning by remember { mutableStateOf(false) }

    MaterialTheme(colorScheme = darkColorScheme(
        background = Bg, surface = Panel, primary = Red, secondary = Green,
        onBackground = TextMain, onSurface = TextMain
    )) {
        Column(Modifier.fillMaxSize().background(Bg).padding(horizontal = 16.dp)) {
            Row(Modifier.fillMaxWidth().padding(vertical = 12.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("11:51  ▴  ▰", color = TextMain, fontFamily = FontFamily.Monospace, fontSize = 12.sp)
                Text("MISHJA // OS LITE", color = Red, fontWeight = FontWeight.Black, fontFamily = FontFamily.Monospace)
                Text("87% ▣", color = Green, fontFamily = FontFamily.Monospace, fontSize = 12.sp)
            }
            if (page != "HOME") {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)) {
                    Text("‹ HOME", color = Red, modifier = Modifier.clickable { page = "HOME" }.padding(end = 18.dp), fontFamily = FontFamily.Monospace)
                    Text(page.uppercase(), color = TextMain, fontWeight = FontWeight.Bold, fontFamily = FontFamily.Monospace)
                }
            }
            when (page) {
                "HOME" -> {
                    Text("BREAK THE ORDINARY.", color = Muted, fontSize = 11.sp, fontFamily = FontFamily.Monospace)
                    Text("MISHJA", color = TextMain, fontSize = 32.sp, fontWeight = FontWeight.Black, fontFamily = FontFamily.Monospace)
                    Text("SYSTEM STATUS  //  ALL MODULES READY", color = Green, fontSize = 10.sp, fontFamily = FontFamily.Monospace)
                    Spacer(Modifier.height(16.dp))
                    for (row in appItems.chunked(3)) {
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(9.dp)) {
                            row.forEach { item ->
                                Column(
                                    Modifier.weight(1f).padding(bottom = 9.dp).background(Panel, RoundedCornerShape(14.dp))
                                        .clickable { page = item.name }.padding(vertical = 15.dp, horizontal = 4.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text(item.glyph, color = item.tint, fontSize = 29.sp)
                                    Spacer(Modifier.height(5.dp))
                                    Text(item.name, color = TextMain, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                            repeat(3-row.size) { Spacer(Modifier.weight(1f)) }
                        }
                    }
                    Spacer(Modifier.height(8.dp))
                    CardBox {
                        Text("DEVICE MONITOR", color = Green, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        Text("RAM  2.2 / 4 GB     STORAGE  42 / 64 GB", color = TextMain, fontSize = 10.sp)
                        Text("CPU  38%             BATTERY  87%", color = Muted, fontSize = 10.sp)
                    }
                    Text("DEMO METRICS · NOT LIVE HARDWARE DATA", color = Muted, fontSize = 9.sp, modifier = Modifier.padding(top=8.dp))
                }
                "Phone" -> {
                    if (calling) {
                        Text(number, color = TextMain, fontSize = 26.sp)
                        Text("SIMULATED CALL  //  00:42", color = Green, fontSize = 11.sp)
                        Text("PARTICIPANTS: 1", color = Muted, fontSize = 10.sp)
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            HackerButton(if(muted) "UNMUTE" else "MUTE", Modifier.weight(1f)) { muted = !muted }
                            HackerButton(if(held) "RESUME" else "HOLD", Modifier.weight(1f)) { held = !held }
                        }
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            HackerButton(if(speaker) "SPEAKER ON" else "SPEAKER", Modifier.weight(1f)) { speaker = !speaker }
                            HackerButton(if(btAudio) "BT ON" else "BLUETOOTH", Modifier.weight(1f)) { btAudio = !btAudio }
                        }
                        HackerButton("END CALL", Modifier.fillMaxWidth(), danger=true) { calling=false; held=false }
                    } else {
                        Text(number.ifBlank { "ENTER NUMBER" }, color = TextMain, fontSize = 25.sp, fontFamily = FontFamily.Monospace)
                        val keys = listOf("1","2","3","4","5","6","7","8","9","*","0","#")
                        keys.chunked(3).forEach { row -> Row(horizontalArrangement=Arrangement.spacedBy(8.dp)) {
                            row.forEach { k -> HackerButton(k, Modifier.weight(1f)) { number += k } }
                        } }
                        HackerButton("CALL", Modifier.fillMaxWidth()) { if(number.isNotBlank()) calling=true }
                        HackerButton("DELETE DIGIT", Modifier.fillMaxWidth()) { number=number.dropLast(1) }
                        Text("CONTACTS", color=Green, fontWeight=FontWeight.Bold)
                        HackerField(contactName,{contactName=it},"Name")
                        HackerField(contactPhone,{contactPhone=it},"Phone number")
                        HackerButton("SAVE CONTACT", Modifier.fillMaxWidth()) {
                            if(contactName.isNotBlank() && contactPhone.isNotBlank()) {
                                contacts = contacts + (contactName to contactPhone); contactName=""; contactPhone=""
                            }
                        }
                        contacts.forEach { c -> HackerButton("${c.first}  //  ${c.second}", Modifier.fillMaxWidth()) { number=c.second } }
                    }
                }
                "Messages" -> {
                    messages.forEach { Text("> $it", color=TextMain, modifier=Modifier.padding(vertical=4.dp)) }
                    Spacer(Modifier.height(10.dp))
                    HackerField(draft,{draft=it},"Type message")
                    HackerButton("SEND MESSAGE", Modifier.fillMaxWidth()) { if(draft.isNotBlank()){messages=messages+"YOU: $draft";draft=""} }
                    Text("LOCAL DEMO ONLY · NO SMS SENT", color=Muted, fontSize=9.sp)
                }
                "Camera" -> {
                    CardBox { Text("CAMERA PREVIEW // SIMULATED", color=Green); Text("◉", color=Muted, fontSize=72.sp); Text("CAPTURES: $captures", color=TextMain) }
                    HackerButton("CAPTURE", Modifier.fillMaxWidth()) { captures++ }
                    Text("No real camera access in this prototype.", color=Muted, fontSize=10.sp)
                }
                "Gallery" -> {
                    Text("LOCAL DEMO GALLERY", color=Green)
                    Text("$captures captured image placeholder(s)", color=TextMain)
                    repeat(captures.coerceAtMost(12)) { Text("▧  CAPTURE_${it+1}.jpg", color=Muted, modifier=Modifier.padding(5.dp)) }
                }
                "Browser" -> {
                    HackerField(address,{address=it},"Search / URL")
                    HackerButton("OPEN ADDRESS", Modifier.fillMaxWidth()) {
                        val target = if(address.startsWith("http")) address else "https://duckduckgo.com/?q="+Uri.encode(address)
                        openUrl(target)
                    }
                    HackerButton("DUCKDUCKGO", Modifier.fillMaxWidth()) { openUrl("https://duckduckgo.com") }
                }
                "Files" -> listOf("RECENT","DOWNLOADS","DOCUMENTS","PICTURES","MUSIC","MISHJA").forEach { Text("▣  $it", color=TextMain, modifier=Modifier.fillMaxWidth().padding(10.dp).background(Panel, RoundedCornerShape(8.dp)).padding(12.dp)) }
                "Settings" -> listOf("MISHJA Control","MISHJA Game","Network & Internet","Display","Battery","About phone").forEach { HackerButton(it.uppercase(),Modifier.fillMaxWidth()){page=it} }
                "MISHJA Control" -> listOf("DEVICE  Redmi Note 9 target profile","STORAGE  42 / 64 GB","RAM  2.2 / 4 GB","CPU  38%","THERMAL  42 C","BATTERY  87%").forEach { Text(it,color=TextMain,modifier=Modifier.padding(8.dp)) }
                "MISHJA Game" -> {
                    ToggleRow("GAME OVERLAY",gameOverlay){gameOverlay=it}
                    ToggleRow("AUTO SHOW",autoShow){autoShow=it}
                    ToggleRow("COMPACT MODE",compact){compact=it}
                    Text("FPS 60  //  CPU 38%  //  RAM 2.2 GB",color=Green,fontFamily=FontFamily.Monospace)
                }
                "Network & Internet" -> {
                    ToggleRow("WI-FI",wifi){wifi=it}; ToggleRow("MOBILE DATA",mobile){mobile=it}; ToggleRow("BLUETOOTH",bluetooth){bluetooth=it}
                }
                "Display" -> {
                    Text("BRIGHTNESS ${(brightness*100).toInt()}%",color=TextMain)
                    Slider(value=brightness,onValueChange={brightness=it},colors=SliderDefaults.colors(thumbColor=Red,activeTrackColor=Red))
                    Text("DARK THEME // CRIMSON ACCENT",color=Green)
                }
                "Battery" -> { Text("87%",color=Green,fontSize=32.sp); Text("DEMO BATTERY STATUS",color=Muted) }
                "About phone" -> { Text("MISHJA OS LITE 0.6",color=TextMain); Text("TARGET: REDMI NOTE 9",color=Muted); Text("PROTOTYPE · ANDROID APP",color=Muted) }
                "Music" -> {
                    Text(listOf("MIDNIGHT DRIVE","CRIMSON SKIES","WILDERNESS AMBIENCE")[track%3],color=TextMain,fontSize=20.sp)
                    HackerButton(if(playing) "PAUSE" else "PLAY",Modifier.fillMaxWidth()){playing=!playing}
                    HackerButton("NEXT TRACK",Modifier.fillMaxWidth()){track++}
                    HackerButton("PREVIOUS TRACK",Modifier.fillMaxWidth()){track=(track+2)%3}
                    Text("PLAYER CONTROLS DEMO · NO AUDIO FILES INCLUDED",color=Muted,fontSize=9.sp)
                }
                "PICKLE JAR" -> {
                    Text("PICKLE JAR // AUTHORIZED TOOLKIT",color=Green,fontWeight=FontWeight.Bold)
                    listOf("Wi-Fi Analyzer","BLE Explorer","IR Remote","NFC Reader","Scooter Diagnostics","System Monitor").forEach { HackerButton(it.uppercase(),Modifier.fillMaxWidth()){module=it} }
                    CardBox { Text(module.uppercase(),color=Green); Text("Safe diagnostic interface preview. Hardware access requires a native implementation and permission.",color=TextMain,fontSize=11.sp) }
                }
                "Maps" -> { Text("MAP SERVICE",color=Green); HackerButton("OPEN OPENSTREETMAP",Modifier.fillMaxWidth()){openUrl("https://www.openstreetmap.org")} }
                "Clock" -> {
                    Text("11:51:00",color=TextMain,fontSize=32.sp)
                    ToggleRow("TIMER DEMO",timerRunning){timerRunning=it}
                    ToggleRow("STOPWATCH DEMO",stopwatchRunning){stopwatchRunning=it}
                }
                "Tools" -> {
                    HackerField(note,{note=it},"New note")
                    HackerButton("SAVE NOTE",Modifier.fillMaxWidth()){if(note.isNotBlank()){notes=notes+note;note=""}}
                    notes.forEach { Text("▸ $it",color=TextMain,modifier=Modifier.padding(6.dp)) }
                }
                "MISHJA Store" -> {
                    Text("APP REPOSITORY // DEMO CATALOG",color=Green)
                    listOf("VLC Player","F-Droid","Simple Notes","Open Camera","Network Tools","Retro Racer").forEach { item ->
                        Row(Modifier.fillMaxWidth().padding(vertical=4.dp),verticalAlignment=Alignment.CenterVertically) {
                            Text(item,color=TextMain,modifier=Modifier.weight(1f))
                            HackerButton(if(installed.contains(item)) "REMOVE" else "INSTALL") {
                                installed = if(installed.contains(item)) installed-item else installed+item
                            }
                        }
                    }
                    Text("DEMO INSTALL LIST ONLY · NO APK INSTALLATION",color=Muted,fontSize=9.sp)
                }
                "Wilderness" -> {
                    Text("WILDERNESS // FIELD GUIDE",color=Green,fontSize=19.sp,fontWeight=FontWeight.Bold)
                    Text("OFFLINE GUIDE PREVIEW",color=Muted,fontSize=10.sp)
                    listOf("Survival basics","First aid","Water safety","Shelter","Plants","Wildlife","Navigation").forEach { HackerButton(it.uppercase(),Modifier.fillMaxWidth()){wildernessTopic=it} }
                    CardBox {
                        Text(wildernessTopic.uppercase(),color=Green,fontWeight=FontWeight.Bold)
                        Text(when(wildernessTopic){
                            "First aid" -> "For serious injury or sudden illness, contact emergency services and follow the operator's instructions. Seek help from a trained adult or first aider."
                            "Water safety" -> "Clear water is not necessarily safe. Use a reliable treatment method according to its instructions. Avoid unknown sources when possible."
                            "Shelter" -> "Choose a dry place away from flood channels, unstable trees, cliffs and exposed ridges. Avoid abandoned structures and caves."
                            "Plants" -> "Never eat a wild plant based on an app or image. Some toxic plants resemble edible ones. Ask a qualified local expert."
                            "Wildlife" -> "Keep your distance. Do not approach, feed or corner wild animals. Move away calmly and follow local wildlife guidance."
                            "Navigation" -> "Use a compass with a reliable map. Save offline maps before travelling and never rely on a phone alone."
                            else -> "Stay calm, avoid unnecessary movement, protect yourself from exposure, conserve phone battery and contact emergency services if in danger. Tell a trusted adult your plans."
                        },color=TextMain,fontSize=12.sp)
                    }
                    HackerField(wildernessQuestion,{wildernessQuestion=it},"Ask the field guide")
                    HackerButton("ASK OFFLINE GUIDE",Modifier.fillMaxWidth()) {
                        wildernessAnswer = "This starter build contains a curated guide, not a downloaded AI model. For safety, do not eat unknown plants or drink untreated water; move away from hazards and contact emergency services or a trusted adult if in danger."
                    }
                    if(wildernessAnswer.isNotBlank()) Text(wildernessAnswer,color=Green,fontSize=11.sp)
                }
                else -> Text("MODULE NOT FOUND",color=Red)
            }
            Spacer(Modifier.weight(1f))
            Text("MISHJA OS LITE 0.6  //  INTERACTIVE DEMO",color=Muted,fontSize=9.sp,modifier=Modifier.padding(vertical=12.dp))
        }
    }
}

@Composable
private fun CardBox(content: @Composable ColumnScope.() -> Unit) {
    Column(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(12.dp)).padding(12.dp), verticalArrangement=Arrangement.spacedBy(7.dp), content=content)
}
@Composable
private fun HackerButton(label: String, modifier: Modifier = Modifier, danger: Boolean = false, onClick: () -> Unit) {
    Button(onClick=onClick,modifier=modifier.padding(vertical=3.dp),shape=RoundedCornerShape(9.dp),
        colors=ButtonDefaults.buttonColors(containerColor=if(danger) Color(0xFF761D2B) else Panel2,contentColor=if(danger) Color.White else Red),
        contentPadding=PaddingValues(horizontal=10.dp,vertical=10.dp)) {
        Text(label, fontFamily=FontFamily.Monospace, fontWeight=FontWeight.Bold, fontSize=11.sp)
    }
}
@Composable
private fun HackerField(value: String,onValueChange:(String)->Unit,hint:String) {
    Column(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(9.dp)).padding(12.dp)) {
        if(value.isEmpty()) Text(hint,color=Muted,fontSize=12.sp)
        BasicTextField(value,onValueChange, textStyle=androidx.compose.ui.text.TextStyle(color=TextMain,fontFamily=FontFamily.Monospace,fontSize=13.sp), modifier=Modifier.fillMaxWidth())
    }
}
@Composable
private fun ToggleRow(label:String,value:Boolean,onChange:(Boolean)->Unit) {
    Row(Modifier.fillMaxWidth().padding(vertical=6.dp),horizontalArrangement=Arrangement.SpaceBetween,verticalAlignment=Alignment.CenterVertically) {
        Text(label,color=TextMain,fontFamily=FontFamily.Monospace,fontSize=12.sp)
        Switch(checked=value,onCheckedChange=onChange,colors=SwitchDefaults.colors(checkedThumbColor=Green,checkedTrackColor=Color(0xFF24543A)))
    }
}
