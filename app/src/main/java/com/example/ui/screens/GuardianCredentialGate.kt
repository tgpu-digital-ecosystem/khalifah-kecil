package com.example.ui.screens

import android.app.Activity
import android.app.KeyguardManager
import android.content.Context
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.AppLanguage
import com.example.data.LocalizedText
import com.example.ui.components.KhalifaBrandBadge
import com.example.ui.components.LanguageSwitcherRow
import com.example.ui.theme.CreamCanvas

/** Device credential proves access to the device lock, not the age or legal identity of a person. */
@Suppress("DEPRECATION")
@Composable
fun GuardianCredentialGate(
    language: AppLanguage,
    onUnlocked: () -> Unit,
    modifier: Modifier = Modifier,
    consent: Boolean = false,
    onLanguageChange: ((AppLanguage) -> Unit)? = null,
    onDeleteExisting: (() -> Unit)? = null,
    storageStatus: String? = null
) {
    val context = LocalContext.current
    val keyguard = context.getSystemService(Context.KEYGUARD_SERVICE) as? KeyguardManager
    var failed by remember { mutableStateOf(false) }
    var pendingAction by remember { mutableStateOf("") }
    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        val action = pendingAction
        pendingAction = ""
        if (result.resultCode == Activity.RESULT_OK && action.isNotEmpty()) {
            if (action == "delete") onDeleteExisting?.invoke() else onUnlocked()
        } else {
            failed = true
        }
    }
    fun authenticate(action: String) {
        if (pendingAction.isNotEmpty()) return
        val intent = if (keyguard?.isDeviceSecure == true)
            keyguard.createConfirmDeviceCredentialIntent("KHALIFA WORLD", "Guardian device credential")
        else null
        if (intent == null) {
            failed = true
            return
        }
        pendingAction = action
        try { launcher.launch(intent) } catch (_: Exception) {
            pendingAction = ""
            failed = true
        }
    }
    Column(
        modifier.fillMaxSize().background(CreamCanvas).safeDrawingPadding().verticalScroll(rememberScrollState()).padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        KhalifaBrandBadge(language = language, compact = false, showSubtitle = true)
        Spacer(Modifier.height(16.dp))
        onLanguageChange?.let { LanguageSwitcherRow(current = language, onSelect = it) }
        Text(LocalizedText("Guardian authorization", "Kebenaran penjaga", "إذن ولي الأمر").get(language), style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(10.dp))
        Text(LocalizedText(
            "Parent or guardian only: use your own device screen lock. Do not share your credential with children. A device credential does not verify your age or identity.",
            "Ibu bapa atau penjaga sahaja: gunakan kunci skrin anda sendiri. Jangan kongsi dengan kanak-kanak. Kunci peranti tidak mengesahkan umur atau identiti.",
            "لولي الأمر فقط: استخدم قفل الشاشة الخاص بك ولا تشاركه مع الأطفال. لا يثبت القفل العمر أو الهوية."
        ).get(language))
        if (consent) {
            Spacer(Modifier.height(12.dp))
            Text(LocalizedText(
                "Local storage only: nickname, age, avatar, game progress and optional notes. Use a nickname, not real identifying details. No accounts, online transfer, advertising, tracking or export. You may withdraw consent and delete data in Guardian Space.",
                "Simpanan setempat sahaja: nama panggilan, umur, avatar, kemajuan permainan dan nota pilihan. Jangan gunakan identiti sebenar. Tiada akaun, penghantaran dalam talian, iklan, penjejakan atau eksport. Tarik persetujuan dan padam data di Ruang Penjaga.",
                "حفظ محلي فقط: الاسم المستعار والعمر والشخصية والتقدم والملاحظات الاختيارية. لا تدخل معلومات تعريفية حقيقية. لا حسابات أو إرسال عبر الإنترنت أو إعلانات أو تتبع أو تصدير. يمكن سحب الموافقة وحذف البيانات في مساحة ولي الأمر."
            ).get(language))
        }
        Spacer(Modifier.height(16.dp))
        Button(onClick = { authenticate("unlock") }, enabled = pendingAction.isEmpty(),
            modifier = Modifier.testTag("guardian_credential_button")) {
            Text(if (consent) LocalizedText("I am the guardian; consent and unlock", "Saya penjaga; setuju dan buka", "أنا ولي الأمر؛ أوافق وأفتح").get(language)
            else LocalizedText("Authenticate on device", "Sahkan pada peranti", "تحقق عبر الجهاز").get(language))
        }
        if (consent && onDeleteExisting != null) {
            OutlinedButton(onClick = { authenticate("delete") }, enabled = pendingAction.isEmpty()) {
                Text(LocalizedText("Decline consent and erase local data", "Tolak persetujuan dan padam data", "رفض الموافقة وحذف البيانات").get(language))
            }
        }
        storageStatus?.let { Text(it, color = MaterialTheme.colorScheme.error) }
        if (failed) Text(LocalizedText(
            "Authentication unavailable or cancelled. Enable your guardian-controlled device screen lock and retry. Access remains locked.",
            "Pengesahan tidak tersedia atau dibatalkan. Aktifkan kunci skrin penjaga dan cuba lagi. Akses kekal terkunci.",
            "تعذر التحقق أو ألغي. فعّل قفل شاشة ولي الأمر وحاول مجدداً. يظل الوصول مقفلاً."
        ).get(language), color = MaterialTheme.colorScheme.error)
    }
}


// One-time local-use notice displayed only for an empty install; no device identity assertion.
// Existing unconsented records and all sensitive settings still use GuardianCredentialGate.
@Composable
fun ParentLocalNotice(
    language: AppLanguage,
    onContinue: () -> Unit,
    onLanguageChange: (AppLanguage) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier.fillMaxSize().background(CreamCanvas).safeDrawingPadding()
            .verticalScroll(rememberScrollState()).padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        KhalifaBrandBadge(language = language, compact = false, showSubtitle = true)
        Spacer(Modifier.height(16.dp))
        LanguageSwitcherRow(current = language, onSelect = onLanguageChange)
        Text(LocalizedText("For parents and guardians", "Untuk ibu bapa dan penjaga", "للوالدين وأولياء الأمور").get(language),
            style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(12.dp))
        Text(LocalizedText(
            "Play offline with your child. An optional fictional nickname, age setting, avatar and progress stay on this device. No account, adverts, tracking, online sharing or purchases. Sensitive settings and data deletion are protected by your device screen lock. Only a parent or guardian should continue.",
            "Bermain di luar talian bersama anak anda. Nama samaran pilihan, tetapan umur, avatar dan kemajuan kekal pada peranti ini. Tiada akaun, iklan, penjejakan, perkongsian dalam talian atau pembelian. Tetapan sensitif dan pemadaman data dilindungi oleh kunci skrin. Hanya ibu bapa atau penjaga boleh meneruskan.",
            "العب مع طفلك دون اتصال. يبقى الاسم المستعار الاختياري وإعداد العمر والشخصية والتقدم على هذا الجهاز. لا حسابات ولا إعلانات ولا تتبع ولا مشاركة عبر الإنترنت ولا مشتريات. يحمي قفل الشاشة الإعدادات الحساسة وحذف البيانات. على ولي الأمر وحده المتابعة."
        ).get(language))
        Spacer(Modifier.height(16.dp))
        Button(onClick = onContinue, modifier = Modifier.testTag("parent_local_notice_continue")) {
            Text(LocalizedText("I am the parent or guardian · Start playing", "Saya ibu bapa atau penjaga · Mula bermain", "أنا ولي الأمر · ابدأ اللعب").get(language))
        }
    }
}
