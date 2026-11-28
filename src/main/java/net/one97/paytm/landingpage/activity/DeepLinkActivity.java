package net.one97.paytm.landingpage.activity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.app.ActionBar;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014J\b\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lnet/one97/paytm/landingpage/activity/DeepLinkActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "isAppLaunchingActivity", "", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeepLinkActivity extends PaytmActivity {
    @Override // net.one97.paytm.activity.PaytmActivity
    public boolean isAppLaunchingActivity() {
        return true;
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        Bi.LNd998w lNd998w = Bi.LNd998w.eszJ2B0a;
        if (Intrinsics.areEqual(lNd998w.dUI84(), "HOT")) {
            lNd998w.uYRSwDm(System.currentTimeMillis());
        }
        super.onCreate(savedInstanceState);
        Uri data = getIntent().getData();
        if (data != null) {
            data.getPath();
        }
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.uTIfLNK0();
        }
        Intent intent = getIntent();
        net.one97.paytm.deeplink.AXWzg4r.MY3jR mY3jRRjljd6i = net.one97.paytm.deeplink.AXWzg4r.rjljd6i(intent, getReferrer(), true);
        net.one97.paytm.deeplink.AXWzg4r.ivfTYNl(this, intent != null ? intent.getDataString() : null, mY3jRRjljd6i, "DeepLinkActivity", "fresh");
        net.one97.paytm.deeplink.AXWzg4r.q1ORKN(this, intent, mY3jRRjljd6i.aXYSYCVY());
        Intent intentELbhX59K = net.one97.paytm.utils.YcaGN.eszJ2B0a.eLbhX59K(this);
        intentELbhX59K.setData(intent != null ? intent.getData() : null);
        intentELbhX59K.setAction(intent != null ? intent.getAction() : null);
        net.one97.paytm.deeplink.AXWzg4r.q1ORKN(this, intentELbhX59K, mY3jRRjljd6i.aXYSYCVY());
        startActivity(intentELbhX59K);
        finish();
    }
}
