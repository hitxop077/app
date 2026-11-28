package com.paytm.android.ebd.view;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.utils.XaeRKn;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/paytm/android/ebd/view/EBDBaseActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lnet/one97/paytm/utils/XaeRKn;", "getSystemBarInsetMode", "()Lnet/one97/paytm/utils/XaeRKn;", "Landroid/content/Context;", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class EBDBaseActivity extends PaytmActivity {
    public static final boolean ldrPnFf5(boolean z10, Resources it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return z10;
    }

    public static final boolean nimiGA(boolean z10, Resources it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return z10;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        try {
            newBase = p760z3.AAnYcst.zDWsfFRp.eszJ2B0a().zDWsfFRp().zPJpxWz(newBase);
        } catch (Exception unused) {
        }
        super.attachBaseContext(newBase);
        p760z3.AAnYcst.zDWsfFRp.eLbhX59K(newBase);
    }

    @Override // net.one97.paytm.activity.PaytmActivity
    public XaeRKn getSystemBarInsetMode() {
        return XaeRKn.NONE;
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        Boolean boolAkPTh9t = p497q7.LNd998w.akPTh9t();
        Intrinsics.checkNotNullExpressionValue(boolAkPTh9t, "isDarkModeEnabled(...)");
        final boolean zBooleanValue = boolAkPTh9t.booleanValue();
        Uc.AAnYcst.qLLw0g(this, zBooleanValue);
        androidx.activity.UjGBKKw.MY3jR mY3jR = androidx.activity.UjGBKKw.ivfTYNl;
        androidx.activity.NUIvmoc.aXYSYCVY(this, mY3jR.eszJ2B0a(0, 0, new Function1() { // from class: com.paytm.android.ebd.view.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(EBDBaseActivity.nimiGA(zBooleanValue, (Resources) obj));
            }
        }), mY3jR.eszJ2B0a(0, 0, new Function1() { // from class: com.paytm.android.ebd.view.RFQ3AA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(EBDBaseActivity.ldrPnFf5(zBooleanValue, (Resources) obj));
            }
        }));
        super.onCreate(savedInstanceState);
        p760z3.AAnYcst.zDWsfFRp.eLbhX59K(this);
    }
}
