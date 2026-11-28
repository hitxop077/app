package net.one97.paytm.passbook;

import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.utility.AXWzg4r;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AAnYcst {
    public static MY3jR aXYSYCVY;
    public static final AAnYcst eszJ2B0a = new AAnYcst();
    public static final int eLbhX59K = 8;

    public static final MY3jR aXYSYCVY() {
        if (aXYSYCVY == null) {
            eszJ2B0a.ivfTYNl();
        }
        MY3jR mY3jR = aXYSYCVY;
        if (mY3jR != null) {
            return mY3jR;
        }
        throw new RuntimeException("getInstance() called before PassbookImplProvider's init()");
    }

    public static final boolean dUI84() {
        if (aXYSYCVY == null) {
            eszJ2B0a.ivfTYNl();
        }
        return aXYSYCVY == null;
    }

    public static final net.one97.paytm.passbook.passbookupiinteractor.MY3jR eLbhX59K() {
        return aXYSYCVY().passbookUpiInteraction();
    }

    public static final void eszJ2B0a() {
        AXWzg4r.eszJ2B0a.zDWsfFRp();
    }

    public static final boolean osx7Pl0E() {
        return aXYSYCVY != null;
    }

    public static final void zDWsfFRp(MY3jR passbookListener) {
        Intrinsics.checkNotNullParameter(passbookListener, "passbookListener");
        aXYSYCVY = passbookListener;
    }

    public final void ivfTYNl() {
        try {
            PassbookImplProvider.Companion mY3jR = PassbookImplProvider.INSTANCE;
            PassbookImplProvider.class.getDeclaredMethod("init", null).invoke(null, null);
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
        }
    }
}
