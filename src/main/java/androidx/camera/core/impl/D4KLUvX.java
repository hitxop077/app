package androidx.camera.core.impl;

import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface D4KLUvX {

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        boolean eszJ2B0a(MY3jR mY3jR);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static abstract class MY3jR {
        public static MY3jR aXYSYCVY(String str, Class cls, Object obj) {
            return new HicDZW(str, cls, obj);
        }

        public static MY3jR eszJ2B0a(String str, Class cls) {
            return aXYSYCVY(str, cls, null);
        }

        public abstract String eLbhX59K();

        public abstract Class ivfTYNl();

        public abstract Object zDWsfFRp();
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public enum RFQ3AA8 {
        ALWAYS_OVERRIDE,
        HIGH_PRIORITY_REQUIRED,
        REQUIRED,
        OPTIONAL
    }

    static D4KLUvX kOOHmYh(D4KLUvX d4KLUvX, D4KLUvX d4KLUvX2) {
        if (d4KLUvX == null && d4KLUvX2 == null) {
            return OTtpwH.pXVfQS();
        }
        B7jyquGm b7jyquGmOFBLnx7 = d4KLUvX2 != null ? B7jyquGm.oFBLnx7(d4KLUvX2) : B7jyquGm.zlPyDfl();
        if (d4KLUvX != null) {
            Iterator it2 = d4KLUvX.dUI84().iterator();
            while (it2.hasNext()) {
                sMxPLer(b7jyquGmOFBLnx7, d4KLUvX2, d4KLUvX, (MY3jR) it2.next());
            }
        }
        return OTtpwH.baBvqf(b7jyquGmOFBLnx7);
    }

    static boolean m7KrVcu(RFQ3AA8 rfq3aa8, RFQ3AA8 rfq3aa9) {
        RFQ3AA8 rfq3aa10 = RFQ3AA8.REQUIRED;
        return rfq3aa8 == rfq3aa10 && rfq3aa9 == rfq3aa10;
    }

    static void sMxPLer(B7jyquGm b7jyquGm, D4KLUvX d4KLUvX, D4KLUvX d4KLUvX2, MY3jR mY3jR) {
        if (!Objects.equals(mY3jR, PI2oT3rO.n84TFkA9)) {
            b7jyquGm.uYRSwDm(mY3jR, d4KLUvX2.oZ7qYn(mY3jR), d4KLUvX2.eszJ2B0a(mY3jR));
            return;
        }
        v2muo1.RFQ3AA8 rfq3aa8 = (v2muo1.RFQ3AA8) d4KLUvX2.zDWsfFRp(mY3jR, null);
        b7jyquGm.uYRSwDm(mY3jR, d4KLUvX2.oZ7qYn(mY3jR), irvr1b.Jg4Z0Io9.eszJ2B0a((v2muo1.RFQ3AA8) d4KLUvX.zDWsfFRp(mY3jR, null), rfq3aa8));
    }

    void aXYSYCVY(String str, AAnYcst aAnYcst);

    Set dUI84();

    Set eLbhX59K(MY3jR mY3jR);

    Object eszJ2B0a(MY3jR mY3jR);

    boolean ivfTYNl(MY3jR mY3jR);

    RFQ3AA8 oZ7qYn(MY3jR mY3jR);

    Object osx7Pl0E(MY3jR mY3jR, RFQ3AA8 rfq3aa8);

    Object zDWsfFRp(MY3jR mY3jR, Object obj);
}
