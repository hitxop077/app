package net.one97.paytm.landingpage.activity;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.paytm.network.utils.RedirectTrail;
import net.one97.paytm.R;
import net.one97.paytm.activity.PaytmActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class AJRLauncherUtility extends PaytmActivity {
    public String njNibPNp;
    public String vo5p9AUA;

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        getWindow().setFlags(RedirectTrail.MAX_SERIALIZED_LEN, RedirectTrail.MAX_SERIALIZED_LEN);
        View view = new View(this);
        view.setBackgroundColor(p497q7.SFMiYa.QR_KEY_BLACK);
        setContentView(view);
        this.njNibPNp = getIntent().getStringExtra("extra_deeplink");
        this.vo5p9AUA = getIntent().getStringExtra("extra_title");
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (TextUtils.isEmpty(this.njNibPNp)) {
            return;
        }
        net.one97.paytm.deeplink.Gyx10a.eszJ2B0a.rjljd6i(this, this.njNibPNp, null);
        z4RQA();
        finish();
    }

    public final void z4RQA() {
        net.one97.paytm.gtm.LNd998w.tV9jQB5(getApplicationContext(), "App_shortcuts", this.vo5p9AUA, p497q7.LNd998w.iQPti(this) ? getString(R.string.login) : getString(R.string.logout_button), "", "", "");
    }
}
