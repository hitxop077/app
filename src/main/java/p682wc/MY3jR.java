package p682wc;

import com.airbnb.lottie.LottieAnimationView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public interface MY3jR {

    /* JADX INFO: renamed from: wc.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2315MY3jR {
        public static void eszJ2B0a(MY3jR mY3jR, LottieAnimationView walletLoader, Boolean bool) {
            Intrinsics.checkNotNullParameter(walletLoader, "walletLoader");
            if (bool != null) {
                if (bool.booleanValue()) {
                    walletLoader.setVisibility(0);
                    net.one97.paytm.common.widgets.MY3jR.eszJ2B0a(walletLoader);
                } else {
                    walletLoader.setVisibility(8);
                    net.one97.paytm.common.widgets.MY3jR.aXYSYCVY(walletLoader);
                }
            }
        }
    }
}
