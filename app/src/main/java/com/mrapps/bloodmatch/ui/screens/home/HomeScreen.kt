package com.mrapps.bloodmatch.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.google.firebase.auth.FirebaseAuth
import com.mrapps.bloodmatch.data.model.BloodRequest
import com.mrapps.bloodmatch.ui.requests.RequestViewModel
import java.text.SimpleDateFormat
import java.util.*

data class BottomTab(val title: String, val icon: ImageVector)

val tabs = listOf(
    BottomTab("Home", Icons.Filled.Home),
    BottomTab("Donors", Icons.Filled.Bloodtype),
    BottomTab("Requests", Icons.Filled.VolunteerActivism),
    BottomTab("Profile", Icons.Filled.Person)
)

// --- Liquid Glass helpers ---
private val GlassWhite = Color.White.copy(alpha = 0.55f)
private val GlassWhiteStrong = Color.White.copy(alpha = 0.72f)
private val GlassBorder = Color.White.copy(alpha = 0.65f)
private val GlassShape = RoundedCornerShape(28.dp)

@Composable
private fun LiquidBackground() {
    Box(Modifier.fillMaxSize().background(Brush.linearGradient(
        listOf(Color(0xFFFFF1F1), Color(0xFFFFE3E3), Color(0xFFF3C9D4), Color(0xFFE8D9FF))
    ))) {
        // blurred color blobs for refraction feel
        Box(Modifier.offset((-40).dp, (-30).dp).size(260.dp).clip(CircleShape)
            .background(Color(0xFFFF6B6B).copy(alpha = 0.55f)).blur(60.dp))
        Box(Modifier.offset(220.dp, 90.dp).size(300.dp).clip(CircleShape)
            .background(Color(0xFFB00020).copy(alpha = 0.35f)).blur(80.dp))
        Box(Modifier.offset((-60).dp, 480.dp).size(320.dp).clip(CircleShape)
            .background(Color(0xFF7C4DFF).copy(alpha = 0.28f)).blur(80.dp))
        Box(Modifier.offset(200.dp, 560.dp).size(220.dp).clip(CircleShape)
            .background(Color(0xFFFFB3C1).copy(alpha = 0.7f)).blur(50.dp))
    }
}

@Composable
private fun GlassCard(modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) {
    Card(
        modifier = modifier,
        shape = GlassShape,
        colors = CardDefaults.cardColors(containerColor = GlassWhite),
        border = androidx.compose.foundation.BorderStroke(1.dp, GlassBorder),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) { Column(Modifier.padding(18.dp), content = content) }

}

@Composable
fun HomeScreen(onLogout: () -> Unit, reqVm: RequestViewModel = viewModel()) {
    var selected by remember { mutableIntStateOf(0) }
    Box(Modifier.fillMaxSize()) {
        LiquidBackground()
        Scaffold(
            containerColor = Color.Transparent,
            bottomBar = {
                // floating frosted dock
                Box(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 14.dp)) {
                    Row(
                        Modifier.fillMaxWidth().clip(RoundedCornerShape(30.dp))
                            .background(GlassWhiteStrong)
                            .border(1.dp, GlassBorder, RoundedCornerShape(30.dp))
                            .padding(horizontal = 8.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        tabs.forEachIndexed { i, t ->
                            val sel = selected == i
                            FilledTonalIconButton(
                                onClick = { selected = i },
                                colors = IconButtonDefaults.filledTonalIconButtonColors(
                                    containerColor = if (sel) Color(0xFFB00020) else Color.Transparent,
                                    contentColor = if (sel) Color.White else Color(0xFF7F0000)
                                )
                            ) { Icon(t.icon, contentDescription = t.title) }
                        }
                    }
                }
            }
        ) { padding ->
            Box(Modifier.fillMaxSize().padding(padding)) {
                when (selected) {
                    0 -> HomeTab(vm = reqVm, onRequestClick = { selected = 2 })
                    1 -> Box(Modifier.padding(24.dp), contentAlignment = Alignment.Center) {
                        GlassCard { Text("Find blood donors near you.\nComing soon.", style = MaterialTheme.typography.bodyLarge) }
                    }
                    2 -> com.mrapps.bloodmatch.ui.screens.requests.RequestsTab(vm = reqVm)
                    3 -> Box(Modifier.padding(24.dp), contentAlignment = Alignment.Center) { ProfileTab(onLogout) }
                }
            }
        }
    }
}

@Composable
private fun HomeTab(vm: RequestViewModel, onRequestClick: () -> Unit) {
    val requests by vm.requests.collectAsState()
    val myUid = FirebaseAuth.getInstance().currentUser?.uid
    val feed = remember(requests, myUid) {
        requests.filter { it.requesterId != myUid && it.status == "OPEN" }
            .sortedByDescending { it.createdAt }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                // glass hero
                Box(
                    Modifier.fillMaxWidth().clip(GlassShape)
                        .background(Brush.linearGradient(listOf(Color(0xFFB00020).copy(alpha = 0.85f), Color(0xFFE57373).copy(alpha = 0.75f))))
                        .border(1.dp, GlassBorder, GlassShape).padding(20.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(Modifier.size(58.dp).clip(CircleShape).background(Color.White.copy(alpha = 0.3f)), contentAlignment = Alignment.Center) {
                            Icon(Icons.Filled.Bloodtype, null, tint = Color.White, modifier = Modifier.size(32.dp))
                        }
                        Spacer(Modifier.width(14.dp))
                        Column(Modifier.weight(1f)) {
                            Text("Blood Requests", style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold), color = Color.White)
                            Text("Latest requests, newest first", style = MaterialTheme.typography.bodyMedium, color = Color.White.copy(alpha = 0.85f))
                        }
                    }
                    Spacer(Modifier.height(14.dp))
                    Button(
                        onClick = onRequestClick,
                        colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = Color(0xFFB00020)),
                        shape = RoundedCornerShape(20.dp), modifier = Modifier.fillMaxWidth()
                    ) { Icon(Icons.Filled.Add, null); Spacer(Modifier.width(6.dp)); Text("Request Blood", fontWeight = FontWeight.Bold) }
                }
            }
        }
        if (feed.isEmpty()) {
            item {
                GlassCard(Modifier.fillMaxWidth()) {
                    Text("No requests from others yet.", style = MaterialTheme.typography.bodyLarge)
                }
            }
        } else {
            items(feed, key = { it.id }) { FeedCard(it) }
        }
    }
}

@Composable
private fun FeedCard(r: BloodRequest) {
    val fmt = remember { SimpleDateFormat("dd MMM, HH:mm", Locale.getDefault()) }
    Card(
        Modifier.fillMaxWidth(), shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = GlassWhite),
        border = androidx.compose.foundation.BorderStroke(1.dp, GlassBorder)
    ) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(52.dp).clip(CircleShape)
                .background(Brush.linearGradient(listOf(Color(0xFFB00020), Color(0xFFFF6B6B)))),
                contentAlignment = Alignment.Center) {
                Text(r.bloodGroup, color = Color.White, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text("${r.bloodGroup}  •  ${r.units} unit(s)  •  ${r.urgency}", style = MaterialTheme.typography.titleMedium, color = Color(0xFF7F0000), fontWeight = FontWeight.SemiBold)
                Text("${r.hospital} — ${r.city}", style = MaterialTheme.typography.bodyMedium)
                Text("by ${r.requesterName} • ${fmt.format(Date(r.createdAt))}", style = MaterialTheme.typography.bodySmall, color = Color.Gray)
                if (r.note.isNotBlank()) {
                    Spacer(Modifier.height(6.dp))
                    Box(Modifier.clip(RoundedCornerShape(12.dp)).background(Color.White.copy(alpha = 0.6f)).padding(horizontal = 10.dp, vertical = 6.dp)) {
                        Text(r.note, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}

@Composable
private fun PlaceholderTab(text: String) {
    Text(text, style = MaterialTheme.typography.bodyLarge)
}

@Composable
private fun ProfileTab(onLogout: () -> Unit) {
    var profile by remember { mutableStateOf<com.mrapps.bloodmatch.data.model.AppUser?>(null) }
    LaunchedEffect(Unit) {
        val uid = FirebaseAuth.getInstance().currentUser?.uid ?: return@LaunchedEffect
        com.google.firebase.firestore.FirebaseFirestore.getInstance().collection("users").document(uid).get()
            .addOnSuccessListener { profile = it.toObject(com.mrapps.bloodmatch.data.model.AppUser::class.java) }
    }
    GlassCard(Modifier.fillMaxWidth()) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
            Box(Modifier.size(76.dp).clip(CircleShape)
                .background(Brush.linearGradient(listOf(Color(0xFFB00020), Color(0xFFFF8A80)))),
                contentAlignment = Alignment.Center) {
                Icon(Icons.Filled.Person, null, tint = Color.White, modifier = Modifier.size(40.dp))
            }
            Spacer(Modifier.height(10.dp))
            Text(profile?.name ?: "Loading...", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text(profile?.email ?: "", style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
            Text("${profile?.bloodGroup ?: ""}  •  ${profile?.phone ?: ""}", style = MaterialTheme.typography.bodyMedium)
            Spacer(Modifier.height(16.dp))
            Button(onClick = onLogout, colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFB00020), contentColor = Color.White), shape = RoundedCornerShape(20.dp)) { Text("Logout") }
        }
    }
}
