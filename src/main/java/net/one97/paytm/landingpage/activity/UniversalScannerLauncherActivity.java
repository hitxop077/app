package net.one97.paytm.landingpage.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.paytm.network.utils.RedirectTrail;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.scanner.activity.PaySendActivityV2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class UniversalScannerLauncherActivity extends PaytmActivity {
    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        net.one97.paytm.gtm.LNd998w.tLvuDX9(this, "app_open", "network=" + p497q7.LNd998w.z3luKc(this) + ";root_status=false", "network_provider=" + p497q7.LNd998w.z3luKc(this) + ";current_language = " + p497q7.BgOcqi.eLbhX59K(this), "qr_scan_widget", "", Ac.RFQ3AA8.GTM_KEY_SCREEN_APP_OPEN, "wallet");
        Intent intent = new Intent(this, (Class<?>) PaySendActivityV2.class);
        intent.addFlags(p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE);
        intent.putExtra("scan_only", true);
        intent.putExtra(p497q7.SFMiYa.KEY_FROM_UNIVERSAL_SCANNER, true);
        startActivity(intent);
        finish();
        requestWindowFeature(1);
        getWindow().setFlags(RedirectTrail.MAX_SERIALIZED_LEN, RedirectTrail.MAX_SERIALIZED_LEN);
        View view = new View(this);
        view.setBackgroundColor(p497q7.SFMiYa.QR_KEY_BLACK);
        setContentView(view);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }
}
