package net.one97.paytm.passbook.utility;

import com.airbnb.lottie.LottieAnimationView;
import com.paytm.network.CJRCommonNetworkCall;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class BgOcqi {
    public static final BgOcqi eszJ2B0a = new BgOcqi();

    public final void aXYSYCVY(LottieAnimationView lottieAnimationView, boolean z10) {
        if (z10) {
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(0);
            }
            RFQ3AA8.eszJ2B0a.aXYSYCVY(lottieAnimationView);
        } else {
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(8);
            }
            RFQ3AA8.eszJ2B0a.eLbhX59K(lottieAnimationView);
        }
    }

    public final void eLbhX59K(LottieAnimationView lottieAnimationView, boolean z10) {
        if (z10) {
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(0);
            }
            RFQ3AA8.eszJ2B0a.eszJ2B0a(lottieAnimationView);
        } else {
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(8);
            }
            RFQ3AA8.eszJ2B0a.eLbhX59K(lottieAnimationView);
        }
    }

    public final long eszJ2B0a() {
        return net.one97.paytm.passbook.AAnYcst.aXYSYCVY().currentTimeMillis();
    }

    public final CJRCommonNetworkCall.VerticalId ivfTYNl() {
        return net.one97.paytm.passbook.AAnYcst.aXYSYCVY().passbookVerticalId();
    }

    public final boolean osx7Pl0E() {
        return net.one97.paytm.passbook.AAnYcst.aXYSYCVY().isDarkModeEnabled();
    }

    public final String zDWsfFRp() {
        return StringsKt.trim((CharSequence) NUIvmoc.kOOHmYh(JQAVH.rtsRj.cD2sVQK(eszJ2B0a(), "MMMM yyyy"))).toString();
    }
}
