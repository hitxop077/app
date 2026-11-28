package com.paytmbank.walletnew;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.airbnb.lottie.LottieAnimationView;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Wgo6ZTRg {
    public static final Wgo6ZTRg eszJ2B0a = new Wgo6ZTRg();

    public final Double aXYSYCVY(R19Com cjrcashWalletResponse) {
        Intrinsics.checkNotNullParameter(cjrcashWalletResponse, "cjrcashWalletResponse");
        return Double.valueOf(cjrcashWalletResponse.a());
    }

    public final void dUI84(View view, Integer num, Integer num2, Integer num3, Integer num4) {
        if (view != null) {
            Iq79ZI.aXYSYCVY(view, num, num2, num3, num4);
        }
    }

    public final String eLbhX59K() {
        return "net.one97.paytm.addmoney.AddMoneyDataProvider";
    }

    public final PBNetworkCommonApiListener eszJ2B0a(GNtmR mNetworkCallBuilder) {
        Intrinsics.checkNotNullParameter(mNetworkCallBuilder, "mNetworkCallBuilder");
        PBNetworkCommonApiListener paytmBankCommonApiListener = mNetworkCallBuilder.getPaytmBankCommonApiListener();
        Intrinsics.checkNotNullExpressionValue(paytmBankCommonApiListener, "getPaytmBankCommonApiListener(...)");
        return paytmBankCommonApiListener;
    }

    public final void ivfTYNl(Context context, String imageUrl, Object obj, Object obj2, ImageView imageView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(context), imageUrl, null, 2, null).aB0u11(obj).zPJpxWz(obj2), imageView, null, 2, null);
    }

    public final void oZ7qYn(LottieAnimationView lottieAnimationView) {
        net.one97.paytm.common.widgets.MY3jR.eszJ2B0a(lottieAnimationView);
    }

    public final void osx7Pl0E(View view) {
        if (view != null) {
            Iq79ZI.eszJ2B0a(view, 200L);
        }
    }

    public final String q1ORKN() {
        return "net.one97.paytm.paymentsLimit.PaymentsLimitImpl";
    }

    public final String qLLw0g() {
        return "net.one97.paytm.p2b.P2BDataProvider";
    }

    public final String rjljd6i() {
        return "net.one97.paytm.walletpassbook.WalletPassbookImplProvider";
    }

    public final String uTIfLNK0() {
        return "paytmmp://mini-app?aId=6195710ba5cb4f33827ababc67f1de5c&data=eyJzcGFyYW1zIjp7InNob3dUaXRsZUJhciI6ZmFsc2V9LCJwYXJhbXMiOiI/b3Blbl9zY3JlZW49cmVxX3dhbGxldF9zdGF0ZW1lbnQifQ==";
    }

    public final void zDWsfFRp(double d10, R19Com r19Com) {
        if (r19Com != null) {
            r19Com.d(d10);
        }
    }

    public final void zPJpxWz(LottieAnimationView lottieAnimationView) {
        net.one97.paytm.common.widgets.MY3jR.aXYSYCVY(lottieAnimationView);
    }
}
