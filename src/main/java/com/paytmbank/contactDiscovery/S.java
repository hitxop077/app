package com.paytmbank.contactDiscovery;

import Jq.nWf.npHpAFFKC;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import androidx.lifecycle.IMpOqqn;
import com.paytm.network.utils.RedirectTrail;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class S extends J implements XbU7b {
    public final void a(boolean z10) {
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            Intrinsics.checkNotNullExpressionValue(attributes, "getAttributes(...)");
            if (!z10) {
                attributes.dimAmount = 0.0f;
                window.setAttributes(attributes);
                window.clearFlags(2);
            } else {
                attributes.dimAmount = 0.5f;
                window.setAttributes(attributes);
                window.addFlags(2);
                window.clearFlags(RedirectTrail.MAX_SERIALIZED_LEN);
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        super.attachBaseContext(new ContextWrapper(newBase));
    }

    public Boolean kbvYIwF() {
        return XbU7b.MY3jR.eszJ2B0a(this);
    }

    public final void nimiGA(String str, Bundle bundle) {
        Intent intent = new Intent(ScanNPayPaymentsConstants.ACTION_RELOGIN_BROADCAST);
        if (bundle != null) {
            intent.putExtra("extra_data", bundle);
        }
        if (str != null) {
            intent.putExtra(ScanNPayPaymentsConstants.KEY_RELOGIN_TAG, str);
        }
        aedbszp.MY3jR mY3jRAXYSYCVY = aedbszp.MY3jR.aXYSYCVY(this);
        Intrinsics.checkNotNullExpressionValue(mY3jRAXYSYCVY, "getInstance(...)");
        mY3jRAXYSYCVY.zDWsfFRp(intent);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        if (i10 == 3 && i11 == -1) {
            Bundle extras = intent != null ? intent.getExtras() : null;
            String string = extras != null ? extras.getString(ScanNPayPaymentsConstants.KEY_RELOGIN_TAG) : null;
            if (extras != null ? extras.getBoolean(npHpAFFKC.xClOgVuux) : false) {
                nimiGA(string, extras);
            } else {
                z4RQA(string, extras);
            }
        }
        super.onActivityResult(i10, i11, intent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i10) {
        super.onTrimMemory(i10);
        W7Cnq5.eszJ2B0a.eszJ2B0a(i10, IMpOqqn.eszJ2B0a(this));
    }

    public void z4RQA(String str, Bundle bundle) {
    }
}
