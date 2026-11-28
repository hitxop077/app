package com.paytmbank.bankmt;

import android.content.Context;
import com.paytmbank.bankmt.moneytransfer.ppsNew.BankMTInterface;
import com.paytmbank.bankmt.moneytransfer.ppsNew.MTCommManager;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class i extends PaytmActivity {
    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        BankMTInterface mTCommunicator = MTCommManager.getMTCommunicator();
        super.attachBaseContext(mTCommunicator != null ? mTCommunicator.getBaseContext(newBase) : null);
    }
}
