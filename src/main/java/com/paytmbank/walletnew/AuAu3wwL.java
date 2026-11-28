package com.paytmbank.walletnew;

import android.content.Context;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.utilitycommon.CJRWalletUtility;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AuAu3wwL {
    public static final AuAu3wwL eszJ2B0a = new AuAu3wwL();

    public final boolean eszJ2B0a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strANB31q = p497q7.Lx1jI.aNB31q(context);
        String stringfromGTM = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_IS_P2P_SUPPORTED_VERSION, AddMoneyGTMConstants.AM_ENC_FETCH_USER_DEFAULT_VERSION);
        CJRWalletUtility cJRWalletUtility = CJRWalletUtility.INSTANCE;
        Intrinsics.checkNotNull(strANB31q);
        return cJRWalletUtility.isFeatureCompatibleWithMinVersion(stringfromGTM, strANB31q);
    }
}
