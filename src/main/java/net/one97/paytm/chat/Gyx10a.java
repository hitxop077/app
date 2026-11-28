package net.one97.paytm.chat;

import com.paytm.network.CJRCommonNetworkCall;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.gtm.GTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Gyx10a {
    public static final Gyx10a eszJ2B0a = new Gyx10a();
    public static final Lazy aXYSYCVY = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.chat.SFMiYa
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(Gyx10a.dUI84());
        }
    });
    public static final Lazy eLbhX59K = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.chat.U080F
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Gyx10a.zDWsfFRp();
        }
    });
    public static final MY3jR zDWsfFRp = new MY3jR();
    public static final int ivfTYNl = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Uf.RFQ3AA8 {
        @Override // Uf.RFQ3AA8
        public String aXYSYCVY() {
            Object objM429constructorimpl;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(p497q7.LNd998w.gOqrBax(CJRJarvisApplication.INSTANCE.aXYSYCVY()));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m435isFailureimpl(objM429constructorimpl)) {
                objM429constructorimpl = null;
            }
            String str = (String) objM429constructorimpl;
            return str == null ? "" : str;
        }

        @Override // Uf.RFQ3AA8
        public String eLbhX59K(String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr(key, null);
            return strKHUok5hr == null ? "" : strKHUok5hr;
        }

        @Override // Uf.RFQ3AA8
        public void eszJ2B0a(String tag, String msg) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(msg, "msg");
        }
    }

    public static final boolean dUI84() {
        return GTMLoader.pGHyP().mK94T("oc234_identifier_masking", true);
    }

    public static final boolean rjljd6i() {
        return eszJ2B0a.osx7Pl0E();
    }

    public static final Uf.MY3jR zDWsfFRp() {
        return new Uf.MY3jR(zDWsfFRp);
    }

    public final Uf.MY3jR ivfTYNl() {
        return (Uf.MY3jR) eLbhX59K.getValue();
    }

    public final void oZ7qYn() {
        Vf.RFQ3AA8.eszJ2B0a(new Function0() { // from class: net.one97.paytm.chat.VI3TfJlk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(Gyx10a.rjljd6i());
            }
        });
        osx7Pl0E();
    }

    public final boolean osx7Pl0E() {
        return ((Boolean) aXYSYCVY.getValue()).booleanValue();
    }

    public final boolean zPJpxWz(String featureName, CJRCommonNetworkCall.VerticalId verticalId) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        return ivfTYNl().eLbhX59K(featureName);
    }
}
