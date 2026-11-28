package androidx.compose.foundation.text.selection;

import androidx.compose.ui.text.Kuh1mAB7;
import androidx.compose.ui.text.QLaNltKD;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class NUIvmoc {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function0 {
        final /* synthetic */ int $currentRawOffset;
        final /* synthetic */ JQAVH $info;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(JQAVH jqavh, int i10) {
            super(0);
            this.$info = jqavh;
            this.$currentRawOffset = i10;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.$info.qLLw0g().rJCQt16(this.$currentRawOffset));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        final /* synthetic */ Lazy<Integer> $currentRawLine$delegate;
        final /* synthetic */ int $currentRawOffset;
        final /* synthetic */ JQAVH $info;
        final /* synthetic */ int $otherRawOffset;
        final /* synthetic */ XR9Xco $this_updateSelectionBoundary;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(JQAVH jqavh, int i10, int i11, XR9Xco xR9Xco, Lazy<Integer> lazy) {
            super(0);
            this.$info = jqavh;
            this.$currentRawOffset = i10;
            this.$otherRawOffset = i11;
            this.$this_updateSelectionBoundary = xR9Xco;
            this.$currentRawLine$delegate = lazy;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Lx1jI.MY3jR invoke() {
            return NUIvmoc.qLLw0g(this.$info, NUIvmoc.uTIfLNK0(this.$currentRawLine$delegate), this.$currentRawOffset, this.$otherRawOffset, this.$this_updateSelectionBoundary.eszJ2B0a(), this.$this_updateSelectionBoundary.zDWsfFRp() == N1vNRFSd.CROSSED);
        }
    }

    public static final Lx1jI.MY3jR dUI84(Lx1jI.MY3jR mY3jR, JQAVH jqavh, int i10) {
        return Lx1jI.MY3jR.aXYSYCVY(mY3jR, jqavh.qLLw0g().eLbhX59K(i10), i10, 0L, 4, null);
    }

    public static final Lx1jI ivfTYNl(XR9Xco xR9Xco, RFQ3AA8 rfq3aa8) {
        boolean z10 = xR9Xco.zDWsfFRp() == N1vNRFSd.CROSSED;
        return new Lx1jI(osx7Pl0E(xR9Xco.oZ7qYn(), z10, true, xR9Xco.rjljd6i(), rfq3aa8), osx7Pl0E(xR9Xco.dUI84(), z10, false, xR9Xco.qLLw0g(), rfq3aa8), z10);
    }

    public static final Lx1jI oZ7qYn(Lx1jI lx1jI, XR9Xco xR9Xco) {
        if (H8UuVVi.zDWsfFRp(lx1jI, xR9Xco)) {
            return (xR9Xco.aXYSYCVY() > 1 || xR9Xco.ivfTYNl() == null || xR9Xco.eLbhX59K().eLbhX59K().length() == 0) ? lx1jI : rjljd6i(lx1jI, xR9Xco);
        }
        return lx1jI;
    }

    public static final Lx1jI.MY3jR osx7Pl0E(JQAVH jqavh, boolean z10, boolean z11, int i10, RFQ3AA8 rfq3aa8) {
        int iDUI84 = z11 ? jqavh.dUI84() : jqavh.ivfTYNl();
        if (i10 != jqavh.rjljd6i()) {
            return jqavh.eszJ2B0a(iDUI84);
        }
        long jEszJ2B0a = rfq3aa8.eszJ2B0a(jqavh, iDUI84);
        return jqavh.eszJ2B0a(z10 ^ z11 ? Kuh1mAB7.uYRSwDm(jEszJ2B0a) : Kuh1mAB7.rjljd6i(jEszJ2B0a));
    }

    public static final Lx1jI.MY3jR q1ORKN(XR9Xco xR9Xco, JQAVH jqavh, Lx1jI.MY3jR mY3jR) {
        int iDUI84 = xR9Xco.eszJ2B0a() ? jqavh.dUI84() : jqavh.ivfTYNl();
        if ((xR9Xco.eszJ2B0a() ? xR9Xco.rjljd6i() : xR9Xco.qLLw0g()) != jqavh.rjljd6i()) {
            return jqavh.eszJ2B0a(iDUI84);
        }
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        Lazy lazy = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new AAnYcst(jqavh, iDUI84));
        Lazy lazy2 = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new MY3jR(jqavh, iDUI84, xR9Xco.eszJ2B0a() ? jqavh.ivfTYNl() : jqavh.dUI84(), xR9Xco, lazy));
        if (jqavh.oZ7qYn() != mY3jR.zDWsfFRp()) {
            return uYRSwDm(lazy2);
        }
        int iOsx7Pl0E = jqavh.osx7Pl0E();
        if (iDUI84 == iOsx7Pl0E) {
            return mY3jR;
        }
        if (uTIfLNK0(lazy) != jqavh.qLLw0g().rJCQt16(iOsx7Pl0E)) {
            return uYRSwDm(lazy2);
        }
        int iELbhX59K = mY3jR.eLbhX59K();
        long jWtGiK9b = jqavh.qLLw0g().wtGiK9b(iELbhX59K);
        if (zPJpxWz(jqavh, iDUI84, xR9Xco.eszJ2B0a())) {
            return (iELbhX59K == Kuh1mAB7.uYRSwDm(jWtGiK9b) || iELbhX59K == Kuh1mAB7.rjljd6i(jWtGiK9b)) ? uYRSwDm(lazy2) : jqavh.eszJ2B0a(iDUI84);
        }
        return jqavh.eszJ2B0a(iDUI84);
    }

    public static final Lx1jI.MY3jR qLLw0g(JQAVH jqavh, int i10, int i11, int i12, boolean z10, boolean z11) {
        int iN84TFkA9;
        int iMTWLV;
        long jWtGiK9b = jqavh.qLLw0g().wtGiK9b(i11);
        if (jqavh.qLLw0g().rJCQt16(Kuh1mAB7.uYRSwDm(jWtGiK9b)) == i10) {
            iN84TFkA9 = Kuh1mAB7.uYRSwDm(jWtGiK9b);
        } else {
            iN84TFkA9 = i10 >= jqavh.qLLw0g().uYRSwDm() ? jqavh.qLLw0g().n84TFkA9(jqavh.qLLw0g().uYRSwDm() - 1) : jqavh.qLLw0g().n84TFkA9(i10);
        }
        if (jqavh.qLLw0g().rJCQt16(Kuh1mAB7.rjljd6i(jWtGiK9b)) == i10) {
            iMTWLV = Kuh1mAB7.rjljd6i(jWtGiK9b);
        } else {
            iMTWLV = i10 >= jqavh.qLLw0g().uYRSwDm() ? QLaNltKD.mTWLV(jqavh.qLLw0g(), jqavh.qLLw0g().uYRSwDm() - 1, false, 2, null) : QLaNltKD.mTWLV(jqavh.qLLw0g(), i10, false, 2, null);
        }
        if (iN84TFkA9 == i12) {
            return jqavh.eszJ2B0a(iMTWLV);
        }
        if (iMTWLV == i12) {
            return jqavh.eszJ2B0a(iN84TFkA9);
        }
        if (!(z10 ^ z11) ? i11 >= iN84TFkA9 : i11 > iMTWLV) {
            iN84TFkA9 = iMTWLV;
        }
        return jqavh.eszJ2B0a(iN84TFkA9);
    }

    public static final Lx1jI rjljd6i(Lx1jI lx1jI, XR9Xco xR9Xco) {
        JQAVH jqavhELbhX59K = xR9Xco.eLbhX59K();
        String strELbhX59K = jqavhELbhX59K.eLbhX59K();
        int iDUI84 = jqavhELbhX59K.dUI84();
        int length = strELbhX59K.length();
        if (iDUI84 == 0) {
            int iEszJ2B0a = androidx.compose.foundation.text.Qq2TyU2J.eszJ2B0a(strELbhX59K, 0);
            return xR9Xco.eszJ2B0a() ? Lx1jI.aXYSYCVY(lx1jI, dUI84(lx1jI.ivfTYNl(), jqavhELbhX59K, iEszJ2B0a), null, true, 2, null) : Lx1jI.aXYSYCVY(lx1jI, null, dUI84(lx1jI.eLbhX59K(), jqavhELbhX59K, iEszJ2B0a), false, 1, null);
        }
        if (iDUI84 == length) {
            int iAXYSYCVY = androidx.compose.foundation.text.Qq2TyU2J.aXYSYCVY(strELbhX59K, length);
            return xR9Xco.eszJ2B0a() ? Lx1jI.aXYSYCVY(lx1jI, dUI84(lx1jI.ivfTYNl(), jqavhELbhX59K, iAXYSYCVY), null, false, 2, null) : Lx1jI.aXYSYCVY(lx1jI, null, dUI84(lx1jI.eLbhX59K(), jqavhELbhX59K, iAXYSYCVY), true, 1, null);
        }
        Lx1jI lx1jIIvfTYNl = xR9Xco.ivfTYNl();
        boolean z10 = lx1jIIvfTYNl != null && lx1jIIvfTYNl.zDWsfFRp();
        int iAXYSYCVY2 = xR9Xco.eszJ2B0a() ^ z10 ? androidx.compose.foundation.text.Qq2TyU2J.aXYSYCVY(strELbhX59K, iDUI84) : androidx.compose.foundation.text.Qq2TyU2J.eszJ2B0a(strELbhX59K, iDUI84);
        return xR9Xco.eszJ2B0a() ? Lx1jI.aXYSYCVY(lx1jI, dUI84(lx1jI.ivfTYNl(), jqavhELbhX59K, iAXYSYCVY2), null, z10, 2, null) : Lx1jI.aXYSYCVY(lx1jI, null, dUI84(lx1jI.eLbhX59K(), jqavhELbhX59K, iAXYSYCVY2), z10, 1, null);
    }

    public static final int uTIfLNK0(Lazy lazy) {
        return ((Number) lazy.getValue()).intValue();
    }

    public static final Lx1jI.MY3jR uYRSwDm(Lazy lazy) {
        return (Lx1jI.MY3jR) lazy.getValue();
    }

    public static final boolean zPJpxWz(JQAVH jqavh, int i10, boolean z10) {
        if (jqavh.osx7Pl0E() == -1) {
            return true;
        }
        if (i10 == jqavh.osx7Pl0E()) {
            return false;
        }
        if (z10 ^ (jqavh.zDWsfFRp() == N1vNRFSd.CROSSED)) {
            return i10 < jqavh.osx7Pl0E();
        }
        return i10 > jqavh.osx7Pl0E();
    }
}
