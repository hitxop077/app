package H1;

import C1.HicDZW;
import C1.Lx1jI;
import C1.SFMiYa;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes8.dex */
public abstract class W7Cnq5 {
    public static void aXYSYCVY(Lx1jI lx1jI, C1.XbU7b xbU7b, HicDZW hicDZW) {
        if (lx1jI == Lx1jI.NONE) {
            throw new IllegalArgumentException("Impression owner is none");
        }
        if (xbU7b == C1.XbU7b.DEFINED_BY_JAVASCRIPT && lx1jI == Lx1jI.NATIVE) {
            throw new IllegalArgumentException("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
        }
        if (hicDZW == HicDZW.DEFINED_BY_JAVASCRIPT && lx1jI == Lx1jI.NATIVE) {
            throw new IllegalArgumentException("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
        }
    }

    public static void dUI84(SFMiYa sFMiYa) {
        if (sFMiYa.oyaOvpOs()) {
            throw new IllegalStateException("AdSession is finished");
        }
    }

    public static void eLbhX59K(SFMiYa sFMiYa) {
        rjljd6i(sFMiYa);
        dUI84(sFMiYa);
    }

    public static void eszJ2B0a() {
        if (!B1.MY3jR.aXYSYCVY()) {
            throw new IllegalStateException("Method called before OM SDK activation");
        }
    }

    public static void ivfTYNl(String str, int i10, String str2) {
        if (str.length() > i10) {
            throw new IllegalArgumentException(str2);
        }
    }

    public static void oZ7qYn(SFMiYa sFMiYa) {
        if (sFMiYa.c1pvtY()) {
            throw new IllegalStateException("AdSession is started");
        }
    }

    public static void osx7Pl0E(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException(str2);
        }
    }

    public static void q1ORKN(SFMiYa sFMiYa) {
        if (sFMiYa.n84TFkA9().rJCQt16() != null) {
            throw new IllegalStateException("AdEvents already exists for AdSession");
        }
    }

    public static void qLLw0g(SFMiYa sFMiYa) {
        if (!sFMiYa.sMxPLer()) {
            throw new IllegalStateException("Cannot create MediaEvents for JavaScript AdSession");
        }
    }

    public static void rjljd6i(SFMiYa sFMiYa) {
        if (!sFMiYa.c1pvtY()) {
            throw new IllegalStateException("AdSession is not started");
        }
    }

    public static void uTIfLNK0(SFMiYa sFMiYa) {
        if (sFMiYa.n84TFkA9().jAM6dcNA() != null) {
            throw new IllegalStateException("MediaEvents already exists for AdSession");
        }
    }

    public static void zDWsfFRp(Object obj, String str) {
        if (obj == null) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void zPJpxWz(SFMiYa sFMiYa) {
        if (!sFMiYa.bsO5Vo()) {
            throw new IllegalStateException("Impression event is not expected from the Native AdSession");
        }
    }
}
