package androidx.compose.runtime;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class HUx1xD extends XR9Xco {
    public HUx1xD(Function0 function0) {
        super(function0, null);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0034 A[PHI: r5
  0x0034: PHI (r5v2 androidx.compose.runtime.JmDWKvbs) = (r5v5 androidx.compose.runtime.JmDWKvbs), (r5v6 androidx.compose.runtime.JmDWKvbs) binds: [B:17:0x0044, B:12:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.compose.runtime.XR9Xco
    public JmDWKvbs aXYSYCVY(HTDmd hTDmd, JmDWKvbs jmDWKvbs) {
        JmDWKvbs jmDWKvbs2;
        JmDWKvbs jmDWKvbs3 = null;
        jmDWKvbs3 = null;
        jmDWKvbs3 = null;
        jmDWKvbs3 = null;
        jmDWKvbs3 = null;
        if (jmDWKvbs instanceof YcaGN) {
            if (hTDmd.rjljd6i()) {
                YcaGN ycaGN = (YcaGN) jmDWKvbs;
                ycaGN.aXYSYCVY().setValue(hTDmd.zDWsfFRp());
                jmDWKvbs3 = ycaGN;
            }
        } else if (jmDWKvbs instanceof Pjwub) {
            if (hTDmd.zPJpxWz()) {
                Pjwub pjwub = (Pjwub) jmDWKvbs;
                boolean zAreEqual = Intrinsics.areEqual(hTDmd.zDWsfFRp(), pjwub.aXYSYCVY());
                jmDWKvbs2 = pjwub;
                if (zAreEqual) {
                    jmDWKvbs3 = jmDWKvbs2;
                }
            }
        } else if (jmDWKvbs instanceof ZKBAd) {
            Function1 function1ELbhX59K = hTDmd.eLbhX59K();
            ZKBAd zKBAd = (ZKBAd) jmDWKvbs;
            Function1 function1AXYSYCVY = zKBAd.aXYSYCVY();
            jmDWKvbs2 = zKBAd;
            if (function1ELbhX59K == function1AXYSYCVY) {
                jmDWKvbs3 = jmDWKvbs2;
            }
        }
        return jmDWKvbs3 == null ? osx7Pl0E(hTDmd) : jmDWKvbs3;
    }

    public abstract HTDmd eLbhX59K(Object obj);

    public final HTDmd ivfTYNl(Object obj) {
        return eLbhX59K(obj).oZ7qYn();
    }

    public final JmDWKvbs osx7Pl0E(HTDmd hTDmd) {
        if (!hTDmd.rjljd6i()) {
            if (hTDmd.eLbhX59K() != null) {
                return new ZKBAd(hTDmd.eLbhX59K());
            }
            return hTDmd.osx7Pl0E() != null ? new YcaGN(hTDmd.osx7Pl0E()) : new Pjwub(hTDmd.zDWsfFRp());
        }
        FjjWA4N fjjWA4NOsx7Pl0E = hTDmd.osx7Pl0E();
        if (fjjWA4NOsx7Pl0E == null) {
            Object objDUI84 = hTDmd.dUI84();
            KeEzd6Yp keEzd6YpIvfTYNl = hTDmd.ivfTYNl();
            if (keEzd6YpIvfTYNl == null) {
                keEzd6YpIvfTYNl = SvaBAkIt.oyaOvpOs();
            }
            fjjWA4NOsx7Pl0E = SvaBAkIt.rjljd6i(objDUI84, keEzd6YpIvfTYNl);
        }
        return new YcaGN(fjjWA4NOsx7Pl0E);
    }

    public final HTDmd zDWsfFRp(Object obj) {
        return eLbhX59K(obj);
    }
}
