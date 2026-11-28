package com.paytmbank.bankmt;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.paytmbank.bankmt.moneytransfer.ppsNew.BankMTInterface;
import com.paytmbank.bankmt.moneytransfer.ppsNew.MTCommManager;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import p346l8.IjfY.LwAUqfUpxBRxY;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class k0 extends PaytmActivity {
    public final void a() {
        View decorView = getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
        getWindow().setStatusBarColor(-1);
    }

    public final void kbvYIwF(String str, Bundle bundle) {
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
            if (extras != null ? extras.getBoolean(ScanNPayPaymentsConstants.KEY_IS_FROM_FRAGMENT) : false) {
                kbvYIwF(string, extras);
            } else {
                z4RQA(string, extras);
            }
        }
        super.onActivityResult(i10, i11, intent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i10) {
        super.onTrimMemory(i10);
        QeEV5ji.eszJ2B0a.eszJ2B0a(i10, androidx.lifecycle.IMpOqqn.eszJ2B0a(this));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        Intrinsics.checkNotNullParameter(context, LwAUqfUpxBRxY.cYIf);
        BankMTInterface mTCommunicator = MTCommManager.getMTCommunicator();
        super.attachBaseContext(mTCommunicator != null ? mTCommunicator.wrapContextByRestring(context) : null);
    }

    public void z4RQA(String str, Bundle bundle) {
    }
}
