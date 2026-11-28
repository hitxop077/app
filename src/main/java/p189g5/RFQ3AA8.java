package p189g5;

import kotlin.jvm.internal.Intrinsics;
import p281j5.AAnYcst;
import p343l5.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 {
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

    public static final synchronized MY3jR eszJ2B0a(AAnYcst paytmErrorEvent, p220h5.MY3jR configErrorSdk, String str) {
        MY3jR mY3jR;
        try {
            Intrinsics.checkNotNullParameter(paytmErrorEvent, "paytmErrorEvent");
            Intrinsics.checkNotNullParameter(configErrorSdk, "configErrorSdk");
            mY3jR = new MY3jR();
            mY3jR.uYRSwDm(paytmErrorEvent.eszJ2B0a() == null ? configErrorSdk.rjljd6i() : paytmErrorEvent.eszJ2B0a());
            mY3jR.rJCQt16(paytmErrorEvent.eLbhX59K() == null ? configErrorSdk.zPJpxWz() : paytmErrorEvent.eLbhX59K());
            mY3jR.mK94T(paytmErrorEvent.rjljd6i() == 0 ? 5 : paytmErrorEvent.rjljd6i());
            mY3jR.yxejkub(paytmErrorEvent.aXYSYCVY());
            mY3jR.rtsRj(paytmErrorEvent.ivfTYNl());
            mY3jR.oyaOvpOs(paytmErrorEvent.osx7Pl0E());
            mY3jR.mK94T(paytmErrorEvent.rjljd6i());
            if (paytmErrorEvent.oZ7qYn().booleanValue() && (paytmErrorEvent.zDWsfFRp() instanceof String)) {
                Object objZDWsfFRp = paytmErrorEvent.zDWsfFRp();
                Intrinsics.checkNotNull(objZDWsfFRp, "null cannot be cast to non-null type kotlin.String");
                mY3jR.jAM6dcNA((String) objZDWsfFRp);
            } else {
                mY3jR.jAM6dcNA(MY3jR.eszJ2B0a(paytmErrorEvent.zDWsfFRp()));
            }
            if (paytmErrorEvent.dUI84() != null) {
                str = paytmErrorEvent.dUI84();
            }
            mY3jR.eImdmIyv(str);
        } catch (Throwable th2) {
            throw th2;
        }
        return mY3jR;
    }
}
