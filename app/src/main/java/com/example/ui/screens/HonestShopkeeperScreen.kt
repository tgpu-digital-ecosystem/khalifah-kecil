package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.AppLanguage
import com.example.data.GameCatalog
import com.example.data.LocalizedText
import com.example.data.SouqItem
import com.example.data.UiStrings
import com.example.ui.theme.CoralSoft
import com.example.ui.theme.CreamBorder
import com.example.ui.theme.CreamCanvas
import com.example.ui.theme.CreamCardAlt
import com.example.ui.theme.CreamSurface
import com.example.ui.theme.EmeraldDeep
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.EmeraldSoft
import com.example.ui.theme.GoldSoft
import com.example.ui.theme.GoldWarm
import com.example.ui.theme.InkDark
import com.example.ui.theme.InkMuted

private data class SouqOrder(
    val customerEmoji: String,
    val customerName: LocalizedText,
    val itemA: SouqItem,
    val qtyA: Int,
    val itemB: SouqItem,
    val qtyB: Int,
    val paidAmount: Int,
    val hasHonestOverpay: Boolean
) {
    val totalPrice: Int get() = itemA.unitPrice * qtyA + itemB.unitPrice * qtyB
    val expectedChange: Int get() = paidAmount - totalPrice
}

private fun buildSouqOrder(roundIndex: Int): SouqOrder {
    val items = GameCatalog.souqItems
    val itemA = items[(roundIndex * 2) % items.size]
    val itemB = items[(roundIndex * 2 + 1) % items.size]
    val qtyA = if (roundIndex % 2 == 0) 2 else 1
    val qtyB = 1
    val total = itemA.unitPrice * qtyA + itemB.unitPrice * qtyB
    val isOverpay = roundIndex % 2 == 1
    val paid = when {
        isOverpay -> total + 7 // accidentally gave extra coins!
        total <= 10 -> 10
        total <= 15 -> 15
        total <= 20 -> 20
        else -> 25
    }
    val customers = listOf(
        "🧕" to LocalizedText("Auntie Aminah", "Mak Cik Aminah", "الخالة أمينة"),
        "👴" to LocalizedText("Grandpa Hakim", "Datuk Hakim", "الجد حكيم"),
        "🧒" to LocalizedText("Yusuf", "Yusuf", "يوسف"),
        "👩" to LocalizedText("Neighbour Sara", "Jiran Sara", "الجارة سارة")
    )
    val cust = customers[roundIndex % customers.size]
    return SouqOrder(cust.first, cust.second, itemA, qtyA, itemB, qtyB, paid, isOverpay)
}

@Composable
fun HonestShopkeeperScreen(
    language: AppLanguage,
    onBack: () -> Unit,
    onTradeComplete: (returnedExtraHonestly: Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    var roundIndex by remember { mutableIntStateOf(0) }
    val order = remember(roundIndex) { buildSouqOrder(roundIndex) }
    var givenChange by remember(roundIndex) { mutableIntStateOf(0) }
    var tradeDone by remember(roundIndex) { mutableStateOf(false) }
    var feedback by remember(roundIndex) { mutableStateOf<String?>(null) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(CreamCanvas)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 620.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("souq_back_button")
                    ) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = UiStrings.back(language), tint = EmeraldDeep)
                    }
                    Column {
                        Text(
                            text = UiStrings.souqGameTitle(language),
                            style = MaterialTheme.typography.titleLarge,
                            color = EmeraldDeep
                        )
                        Text(
                            text = LocalizedText("Customer ${roundIndex + 1} · Sidq", "Pelanggan ${roundIndex + 1} · Sidq", "الزبون ${roundIndex + 1} · الصدق").get(language),
                            style = MaterialTheme.typography.labelSmall,
                            color = InkMuted
                        )
                    }
                }
                IconButton(
                    onClick = { roundIndex++ },
                    modifier = Modifier.testTag("souq_next_button")
                ) {
                    Icon(Icons.Rounded.Refresh, contentDescription = LocalizedText("Next customer", "Pelanggan seterusnya", "الزبون التالي").get(language), tint = GoldWarm)
                }
            }

            // Friendly Customer Order Card
            Surface(
                shape = RoundedCornerShape(24.dp),
                color = CreamSurface,
                border = BorderStroke(1.5.dp, CreamBorder),
                shadowElevation = 3.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(16.dp))
                                .background(GoldSoft)
                                .padding(horizontal = 12.dp, vertical = 8.dp)
                        ) {
                            Text(order.customerEmoji, fontSize = 30.sp)
                        }
                        Column {
                            Text(order.customerName.get(language), style = MaterialTheme.typography.titleMedium, color = InkDark)
                            Text(
                                text = LocalizedText(
                                    "As-salamu alaykum! Here is my basket:",
                                    "Assalamualaikum! Ini bakul pesanan saya:",
                                    "السلام عليكم! هذه سلّتي:"
                                ).get(language),
                                style = MaterialTheme.typography.bodySmall,
                                color = InkMuted
                            )
                        }
                    }

                    OrderLineRow(order.itemA, order.qtyA, language)
                    OrderLineRow(order.itemB, order.qtyB, language)

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .background(CreamCardAlt)
                            .padding(horizontal = 14.dp, vertical = 10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(LocalizedText("Fair Total", "Jumlah Harga", "المجموع الصحيح").get(language), style = MaterialTheme.typography.titleSmall, color = InkDark)
                        Text("${order.totalPrice} 🪙", style = MaterialTheme.typography.titleMedium, color = EmeraldDeep)
                    }

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .background(if (order.hasHonestOverpay) CoralSoft else EmeraldSoft)
                            .padding(horizontal = 14.dp, vertical = 10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = LocalizedText("Customer Paid", "Pelanggan Bayar", "دفع الزبون").get(language),
                                style = MaterialTheme.typography.titleSmall,
                                color = InkDark
                            )
                            if (order.hasHonestOverpay) {
                                Text(
                                    text = LocalizedText(
                                        "Oops! They handed extra coins by mistake.",
                                        "Eh! Mereka terlebih bayar syiling tanpa sengaja.",
                                        "لقد أعطى عملات زائدة بالخطأ!"
                                    ).get(language),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = InkMuted
                                )
                            }
                        }
                        Text("${order.paidAmount} 🪙", style = MaterialTheme.typography.titleLarge, color = InkDark, fontWeight = FontWeight.Bold)
                    }
                }
            }

            // Change Tray
            Surface(
                shape = RoundedCornerShape(24.dp),
                color = CreamSurface,
                border = BorderStroke(1.dp, CreamBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = LocalizedText("Change to Return", "Baki Untuk Dipulangkan", "الباقي المطلوب إعادته").get(language),
                            style = MaterialTheme.typography.titleSmall,
                            color = InkDark
                        )
                        Text(
                            text = "$givenChange 🪙",
                            style = MaterialTheme.typography.headlineSmall,
                            color = GoldWarm,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.testTag("souq_current_change")
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        listOf(1, 2, 5, 10).forEach { coin ->
                            Button(
                                onClick = {
                                    if (!tradeDone) {
                                        givenChange += coin
                                        feedback = null
                                    }
                                },
                                shape = RoundedCornerShape(16.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = GoldSoft, contentColor = InkDark),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(52.dp)
                                    .testTag("souq_coin_$coin")
                            ) {
                                Text("+$coin", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            }
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedButton(
                            onClick = {
                                givenChange = 0
                                feedback = null
                            },
                            shape = RoundedCornerShape(999.dp),
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("souq_clear_btn")
                        ) {
                            Text(LocalizedText("Reset", "Set Semula", "إعادة").get(language))
                        }
                        Button(
                            onClick = {
                                if (tradeDone) return@Button
                                when {
                                    givenChange == order.expectedChange -> {
                                        tradeDone = true
                                        onTradeComplete(order.hasHonestOverpay)
                                        feedback = if (order.hasHonestOverpay) {
                                            LocalizedText(
                                                "MashaAllah, honest choice! You returned all ${order.expectedChange} extra coins. (+18 Coins, +2 Wood)",
                                                "Hebat & jujur! Kamu pulangkan semua ${order.expectedChange} syiling baki. (+18 Syiling, +2 Kayu)",
                                                "اختيار صادق ورائع! أعدت كامل الباقي (${order.expectedChange}). (+18 عملة، +2 خشب)"
                                            ).get(language)
                                        } else {
                                            LocalizedText(
                                                "Exact fair change (${order.expectedChange} coins)! (+10 Coins, +2 Wood)",
                                                "Baki tepat & adil (${order.expectedChange} syiling)! (+10 Syiling, +2 Kayu)",
                                                "باقي دقيق وعادل (${order.expectedChange} عملات)! (+10 عملات، +2 خشب)"
                                            ).get(language)
                                        }
                                    }
                                    givenChange < order.expectedChange -> {
                                        feedback = LocalizedText(
                                            "Hint: ${order.paidAmount} − ${order.totalPrice} needs a little more change!",
                                            "Petunjuk: ${order.paidAmount} − ${order.totalPrice} perlukan sedikit lagi syiling!",
                                            "تلميح: ${order.paidAmount} − ${order.totalPrice} يحتاج إلى مزيد من العملات!"
                                        ).get(language)
                                    }
                                    else -> {
                                        feedback = LocalizedText(
                                            "Slightly too much! Try resetting and checking ${order.paidAmount} − ${order.totalPrice}.",
                                            "Terlebih sedikit! Cuba kira semula ${order.paidAmount} − ${order.totalPrice}.",
                                            "أكثر قليلًا! جرّب إعادة الحساب: ${order.paidAmount} − ${order.totalPrice}."
                                        ).get(language)
                                    }
                                }
                            },
                            shape = RoundedCornerShape(999.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = EmeraldPrimary),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("souq_submit_btn")
                        ) {
                            Icon(Icons.Rounded.CheckCircle, contentDescription = null)
                            Spacer(Modifier.width(6.dp))
                            Text(LocalizedText("Give Change", "Pulangkan Baki", "أعطِ الباقي").get(language))
                        }
                    }
                }
            }

            feedback?.let { msg ->
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = if (tradeDone) EmeraldSoft else GoldSoft,
                    border = BorderStroke(1.dp, if (tradeDone) EmeraldPrimary else GoldWarm),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = msg,
                            style = MaterialTheme.typography.bodyMedium,
                            color = InkDark,
                            textAlign = TextAlign.Center
                        )
                        if (tradeDone) {
                            Button(
                                onClick = { roundIndex++ },
                                shape = RoundedCornerShape(999.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = GoldWarm, contentColor = InkDark),
                                modifier = Modifier
                                    .height(48.dp)
                                    .testTag("souq_next_customer_btn")
                            ) {
                                Text(
                                    LocalizedText("Next Friendly Customer", "Pelanggan Seterusnya", "الزبون التالي").get(language),
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }
            Spacer(Modifier.height(12.dp))
        }
    }
}

@Composable
private fun OrderLineRow(item: SouqItem, qty: Int, language: AppLanguage) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(item.emoji, fontSize = 22.sp)
            Text(
                text = "${item.name.get(language)} × $qty",
                style = MaterialTheme.typography.bodyLarge,
                color = InkDark
            )
        }
        Text(
            text = "${item.unitPrice * qty} 🪙",
            style = MaterialTheme.typography.titleSmall,
            color = InkMuted
        )
    }
}
