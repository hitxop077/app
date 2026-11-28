package net.one97.paytm.pluginupi.base;

import Xj.RFQ3AA8;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.pluginupi.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0014J\u0012\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0014¨\u0006\u000b"}, d2 = {"Lnet/one97/paytm/pluginupi/base/UpiPluginBaseActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "attachBaseContext", "", "newBase", "Landroid/content/Context;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class UpiPluginBaseActivity extends PaytmActivity {
    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        ContextWrapper contextWrapperIvfTYNl;
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        MY3jR mY3jR = MY3jR.eszJ2B0a;
        if (mY3jR.osx7Pl0E() == null) {
            super.attachBaseContext(newBase);
        }
        if (mY3jR.osx7Pl0E() != null) {
            RFQ3AA8 rfq3aa8Osx7Pl0E = mY3jR.osx7Pl0E();
            Intrinsics.checkNotNull(rfq3aa8Osx7Pl0E);
            contextWrapperIvfTYNl = rfq3aa8Osx7Pl0E.ivfTYNl(newBase);
        } else {
            contextWrapperIvfTYNl = null;
        }
        if (contextWrapperIvfTYNl != null) {
            super.attachBaseContext(contextWrapperIvfTYNl);
        } else {
            super.attachBaseContext(newBase);
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (Build.VERSION.SDK_INT != 26) {
            setRequestedOrientation(1);
        }
    }
}
