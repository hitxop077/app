package net.one97.paytm;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import net.one97.paytm.activity.PaytmActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class DeeplinkDeciderActivity extends PaytmActivity {
    public void kbvYIwF() {
        Intent intent = getIntent();
        if (intent == null) {
            finish();
        }
        if (intent.getBooleanExtra(p497q7.SFMiYa.IS_BENEFICIARY_DEEPLINK, false)) {
            nimiGA();
        } else {
            finish();
        }
    }

    public final void nimiGA() {
        if (!z4RQA()) {
            p745yi.MY3jR.eszJ2B0a(this, "paytmmp://upgrade_wallet");
        }
        finish();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_deeplink_decider);
        kbvYIwF();
    }

    public final boolean z4RQA() {
        if (!p497q7.LNd998w.iQPti(this)) {
            return false;
        }
        K7.AAnYcst aAnYcst = K7.AAnYcst.eszJ2B0a;
        return aAnYcst.zDWsfFRp(this) == 1 && !TextUtils.isEmpty(aAnYcst.eLbhX59K(this));
    }
}
