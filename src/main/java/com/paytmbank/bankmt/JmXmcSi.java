package com.paytmbank.bankmt;

import android.app.Activity;
import android.content.Intent;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.p2p.WalletPaymentCallbackListener;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class JmXmcSi {
    public static I1KGSb0S aXYSYCVY;
    public static final JmXmcSi eszJ2B0a = new JmXmcSi();

    public final void aXYSYCVY(Activity activity, Fragment fragment, O1 walletPaymentModel, WalletPaymentCallbackListener walletPaymentCallbackListener, FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(walletPaymentModel, "walletPaymentModel");
        Intrinsics.checkNotNullParameter(walletPaymentCallbackListener, "walletPaymentCallbackListener");
        Intrinsics.checkNotNullParameter(frameLayout, "frameLayout");
        if (activity.isFinishing()) {
            throw new IOException("activity is null or finishing");
        }
        if (!fragment.isAdded()) {
            throw new IOException("fragment is not added");
        }
        I1KGSb0S i1KGSb0S = new I1KGSb0S(activity, fragment);
        aXYSYCVY = i1KGSb0S;
        i1KGSb0S.mTWLV();
        I1KGSb0S i1KGSb0S2 = aXYSYCVY;
        if (i1KGSb0S2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("walletPaymentHandler");
            i1KGSb0S2 = null;
        }
        i1KGSb0S2.zPJpxWz(walletPaymentModel, walletPaymentCallbackListener, frameLayout);
    }

    public final void eszJ2B0a(Activity activity, Fragment fragment, Intent intent, int i10, O1 walletPaymentModel, WalletPaymentCallbackListener walletPaymentCallbackListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(walletPaymentModel, "walletPaymentModel");
        Intrinsics.checkNotNullParameter(walletPaymentCallbackListener, "walletPaymentCallbackListener");
        I1KGSb0S i1KGSb0S = aXYSYCVY;
        if (i1KGSb0S != null) {
            i1KGSb0S.ivfTYNl(intent, i10, walletPaymentModel, walletPaymentCallbackListener);
            return;
        }
        I1KGSb0S i1KGSb0S2 = new I1KGSb0S(activity, fragment);
        aXYSYCVY = i1KGSb0S2;
        i1KGSb0S2.ivfTYNl(intent, i10, walletPaymentModel, walletPaymentCallbackListener);
    }
}
