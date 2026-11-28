package Zh;

import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.utility.BgOcqi;
import net.one97.paytm.passbook.utility.GTMLoader;
import net.one97.paytm.passbook.utility.JQAVH;
import net.one97.paytm.passbook.utility.NUIvmoc;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class W7Cnq5 {
    public static final W7Cnq5 eszJ2B0a = new W7Cnq5();

    public final void aXYSYCVY(boolean z10, LottieAnimationView loaderTagButton, TextView textView) {
        Intrinsics.checkNotNullParameter(loaderTagButton, "loaderTagButton");
        BgOcqi.eszJ2B0a.aXYSYCVY(loaderTagButton, z10);
        if (textView != null) {
            textView.setClickable(!z10);
        }
        if (z10) {
            if (textView != null) {
                NUIvmoc.rtsRj(textView);
            }
        } else if (textView != null) {
            NUIvmoc.eImdmIyv(textView, false, 1, null);
        }
    }

    public final void eszJ2B0a(TextView textView, LottieAnimationView rippleTagButton) {
        Intrinsics.checkNotNullParameter(rippleTagButton, "rippleTagButton");
        int iP7HVIC = JQAVH.rtsRj.p7HVIC(textView != null ? textView.getContext() : null);
        GTMLoader gTMLoader = GTMLoader.eszJ2B0a;
        if (iP7HVIC <= gTMLoader.rrOpSI()) {
            if (Ph.LNd998w.eLbhX59K(textView != null ? textView.getContext() : null) && gTMLoader.c8t6q() && !NUIvmoc.egsKh(rippleTagButton)) {
                NUIvmoc.eImdmIyv(rippleTagButton, false, 1, null);
                return;
            }
        }
        NUIvmoc.jAM6dcNA(rippleTagButton);
    }
}
