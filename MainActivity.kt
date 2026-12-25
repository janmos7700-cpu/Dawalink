package com.dawalink.app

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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Teal = Color(0xFF079B83)
private val Navy = Color(0xFF073B4C)
private val Pale = Color(0xFFF2F8F7)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { DawaLinkApp() }
    }
}

@Composable
fun DawaLinkApp() {
    var tab by remember { mutableStateOf("الرئيسية") }
    var query by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("الكل") }
    val products = listOf(
        Product("باراسيتامول", "مسكن وخافض حرارة", "متوفر لدى الصيدلية"),
        Product("فيتامين C", "فيتامينات ومكملات", "تحقق من التوفر"),
        Product("شامبو طبي", "العناية بالشعر", "متوفر لدى الصيدلية"),
        Product("كريم مرطب", "العناية بالبشرة", "تحقق من التوفر"),
        Product("حفاضات أطفال", "منتجات الأطفال", "متوفر لدى الصيدلية")
    )
    val filtered = products.filter { (it.name + it.description).contains(query, true) }
    Scaffold(
        containerColor = Pale,
        bottomBar = {
            NavigationBar(containerColor = Color.White) {
                listOf("الرئيسية", "البحث", "طلباتي", "حسابي").forEach { item ->
                    NavigationBarItem(selected = tab == item, onClick = { tab = item },
                        icon = { Icon(when(item) { "الرئيسية" -> Icons.Default.Home; "البحث" -> Icons.Default.Search; "طلباتي" -> Icons.Default.ShoppingBag; else -> Icons.Default.Person }, null) },
                        label = { Text(item) })
                }
            }
        }
    ) { padding ->
        Column(Modifier.fillMaxSize().padding(padding)) {
            when (tab) {
                "الرئيسية", "البحث" -> {
                    Header()
                    OutlinedTextField(value = query, onValueChange = { query = it }, modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp),
                        placeholder = { Text("ابحث عن دواء أو منتج...") }, leadingIcon = { Icon(Icons.Default.Search, null) }, singleLine = true, shape = RoundedCornerShape(16.dp))
                    if (tab == "الرئيسية") {
                        Card(Modifier.fillMaxWidth().padding(horizontal = 16.dp), colors = CardDefaults.cardColors(containerColor = Navy), shape = RoundedCornerShape(20.dp)) {
                            Column(Modifier.padding(18.dp)) {
                                Text("دواؤك أقرب إليك", color = Color.White, fontSize = 23.sp, fontWeight = FontWeight.Bold)
                                Text("ابحث، احجز، وتواصل مع الصيدلية بسهولة", color = Color.White.copy(alpha = .9f), modifier = Modifier.padding(top = 6.dp))
                                Text("عروض ومنتجات مختارة", color = Color(0xFFB7F2E4), modifier = Modifier.padding(top = 14.dp), fontWeight = FontWeight.SemiBold)
                            }
                        }
                        Text("الأقسام", modifier = Modifier.padding(start = 18.dp, top = 18.dp, bottom = 8.dp), fontWeight = FontWeight.Bold, color = Navy, fontSize = 18.sp)
                        Row(Modifier.fillMaxWidth().padding(horizontal = 12.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf("الأدوية", "العناية", "الفيتامينات").forEach { cat ->
                                FilterChip(selected = selectedCategory == cat, onClick = { selectedCategory = cat }, label = { Text(cat) })
                            }
                        }
                    }
                    Text(if (query.isBlank()) "منتجات مقترحة" else "نتائج البحث", modifier = Modifier.padding(start = 18.dp, top = 14.dp, bottom = 8.dp), fontWeight = FontWeight.Bold, color = Navy, fontSize = 18.sp)
                    LazyColumn(contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 12.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
                        items(filtered) { p -> ProductRow(p) }
                    }
                }
                "طلباتي" -> EmptyState("طلباتك ستظهر هنا", "عندما تحجز منتجاً من إحدى الصيدليات سيظهر هنا.", Icons.Default.ReceiptLong)
                else -> EmptyState("حسابك في DawaLink", "سجّل الدخول لاحقاً لمتابعة طلباتك ونقاط المكافآت.", Icons.Default.Person)
            }
        }
    }
}

@Composable
private fun Header() {
    Row(Modifier.fillMaxWidth().background(Navy).padding(horizontal = 20.dp, vertical = 18.dp), verticalAlignment = Alignment.CenterVertically) {
        Column(Modifier.weight(1f)) {
            Text("DawaLink", color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.ExtraBold)
            Text("دوا لينك · دواؤك أقرب إليك", color = Color(0xFFB7F2E4), fontSize = 13.sp)
        }
        Icon(Icons.Default.MedicalServices, contentDescription = null, tint = Color.White, modifier = Modifier.size(34.dp))
    }
}

@Composable
private fun ProductRow(product: Product) {
    Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(46.dp).background(Color(0xFFE4F5F1), RoundedCornerShape(13.dp)), contentAlignment = Alignment.Center) {
                Icon(Icons.Default.Medication, null, tint = Teal, modifier = Modifier.size(27.dp))
            }
            Column(Modifier.weight(1f).padding(horizontal = 12.dp)) {
                Text(product.name, color = Navy, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text(product.description, color = Color.Gray, fontSize = 12.sp)
                Text(product.availability, color = Teal, fontSize = 12.sp)
            }
            OutlinedButton(onClick = { }, contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)) { Text("استفسار") }
        }
    }
}

@Composable
private fun EmptyState(title: String, body: String, icon: androidx.compose.ui.graphics.vector.ImageVector) {
    Column(Modifier.fillMaxSize().padding(28.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        Icon(icon, null, tint = Teal, modifier = Modifier.size(56.dp))
        Text(title, color = Navy, fontSize = 21.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 16.dp))
        Text(body, color = Color.Gray, textAlign = TextAlign.Center, modifier = Modifier.padding(top = 8.dp))
    }
}

private data class Product(val name: String, val description: String, val availability: String)
