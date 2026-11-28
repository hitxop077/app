package net.one97.paytm.app;

import android.content.Intent;
import android.os.Bundle;
import com.keyprotectt.plugin.KeyProtectt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.utils.YcaGN;
import p346l8.IjfY.LwAUqfUpxBRxY;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lnet/one97/paytm/app/LauncherActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "isAppLaunchingActivity", "()Z", "", "njNibPNp", "Ljava/lang/String;", "getSECRET_KEY", "()Ljava/lang/String;", "SECRET_KEY", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LauncherActivity extends PaytmActivity {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final String SECRET_KEY = KeyProtectt.eszJ2B0a("ff9d6632b3752277e2f5d0e081391b304b5c43af5f86ea9ce4efcd73692d9eed05");

    @Override // net.one97.paytm.activity.PaytmActivity
    public boolean isAppLaunchingActivity() {
        return true;
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, LwAUqfUpxBRxY.WTGqMXOnBwT);
        setIntent(ycaGN.eszJ2B0a(this, intent));
        startActivity(getIntent());
        finish();
    }
}
