package net.one97.paytm;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.gtm.GTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lnet/one97/paytm/AJRUserLoggedInCheckActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "z4RQA", "()Z", "", "packageName", "nimiGA", "(Ljava/lang/String;)Z", "booleanResult", "kbvYIwF", "(Z)V", "njNibPNp", "MY3jR", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AJRUserLoggedInCheckActivity extends PaytmActivity {
    public final void kbvYIwF(boolean booleanResult) {
        Intent intent = new Intent();
        intent.putExtra("user_logged_in", booleanResult);
        setResult(-1, intent);
        finish();
    }

    public final boolean nimiGA(String packageName) {
        if (TextUtils.isEmpty(packageName)) {
            return false;
        }
        String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr("login_status_verification_blocked_packages", " ");
        if (TextUtils.isEmpty(strKHUok5hr)) {
            return true;
        }
        Intrinsics.checkNotNull(strKHUok5hr);
        List listSplit$default = StringsKt.split$default((CharSequence) StringsKt.replace$default(StringsKt.trim((CharSequence) strKHUok5hr).toString(), " ", "", false, 4, (Object) null), new String[]{","}, false, 0, 6, (Object) null);
        Objects.toString(listSplit$default);
        return !CollectionsKt.contains(listSplit$default, packageName != null ? StringsKt.trim((CharSequence) packageName).toString() : null);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTheme(2132083414);
        setContentView(R.layout.activity_user_login_check);
        setRequestedOrientation(Build.VERSION.SDK_INT == 26 ? -1 : 1);
        if (savedInstanceState != null) {
            finish();
            return;
        }
        if (!z4RQA()) {
            kbvYIwF(true);
        } else if (nimiGA(getCallingPackage())) {
            kbvYIwF(p497q7.LNd998w.iQPti(this));
        } else {
            kbvYIwF(true);
        }
    }

    public final boolean z4RQA() {
        return GTMLoader.pGHyP().mK94T("login_status_verification_feature_enabled", true);
    }
}
