package androidx.compose.ui.text;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class RkdvoZ {
    public static final long eszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();

    public static final LksRT6 aXYSYCVY(LksRT6 lksRT6, LksRT6 lksRT7, float f10) {
        int iUYRSwDm = ((androidx.compose.ui.text.style.JQAVH) Qq2TyU2J.zDWsfFRp(androidx.compose.ui.text.style.JQAVH.oZ7qYn(lksRT6.oZ7qYn()), androidx.compose.ui.text.style.JQAVH.oZ7qYn(lksRT7.oZ7qYn()), f10)).uYRSwDm();
        int iUTIfLNK0 = ((androidx.compose.ui.text.style.Bv3FS) Qq2TyU2J.zDWsfFRp(androidx.compose.ui.text.style.Bv3FS.dUI84(lksRT6.rjljd6i()), androidx.compose.ui.text.style.Bv3FS.dUI84(lksRT7.rjljd6i()), f10)).uTIfLNK0();
        long jOsx7Pl0E = Qq2TyU2J.osx7Pl0E(lksRT6.ivfTYNl(), lksRT7.ivfTYNl(), f10);
        androidx.compose.ui.text.style.Gyx10a gyx10aZPJpxWz = lksRT6.zPJpxWz();
        if (gyx10aZPJpxWz == null) {
            gyx10aZPJpxWz = androidx.compose.ui.text.style.Gyx10a.eLbhX59K.eszJ2B0a();
        }
        androidx.compose.ui.text.style.Gyx10a gyx10aZPJpxWz2 = lksRT7.zPJpxWz();
        if (gyx10aZPJpxWz2 == null) {
            gyx10aZPJpxWz2 = androidx.compose.ui.text.style.Gyx10a.eLbhX59K.eszJ2B0a();
        }
        return new LksRT6(iUYRSwDm, iUTIfLNK0, jOsx7Pl0E, androidx.compose.ui.text.style.NUIvmoc.eszJ2B0a(gyx10aZPJpxWz, gyx10aZPJpxWz2, f10), eLbhX59K(lksRT6.dUI84(), lksRT7.dUI84(), f10), (androidx.compose.ui.text.style.GU39Hcg) Qq2TyU2J.zDWsfFRp(lksRT6.osx7Pl0E(), lksRT7.osx7Pl0E(), f10), ((androidx.compose.ui.text.style.XbU7b) Qq2TyU2J.zDWsfFRp(androidx.compose.ui.text.style.XbU7b.zDWsfFRp(lksRT6.zDWsfFRp()), androidx.compose.ui.text.style.XbU7b.zDWsfFRp(lksRT7.zDWsfFRp()), f10)).uTIfLNK0(), ((androidx.compose.ui.text.style.N1vNRFSd) Qq2TyU2J.zDWsfFRp(androidx.compose.ui.text.style.N1vNRFSd.zDWsfFRp(lksRT6.eLbhX59K()), androidx.compose.ui.text.style.N1vNRFSd.zDWsfFRp(lksRT7.eLbhX59K()), f10)).zPJpxWz(), (androidx.compose.ui.text.style.O5Z56VT6) Qq2TyU2J.zDWsfFRp(lksRT6.qLLw0g(), lksRT7.qLLw0g(), f10), null);
    }

    public static final AliKj1I eLbhX59K(AliKj1I aliKj1I, AliKj1I aliKj1I2, float f10) {
        if (aliKj1I == null && aliKj1I2 == null) {
            return null;
        }
        if (aliKj1I == null) {
            aliKj1I = AliKj1I.eLbhX59K.eszJ2B0a();
        }
        if (aliKj1I2 == null) {
            aliKj1I2 = AliKj1I.eLbhX59K.eszJ2B0a();
        }
        return RFQ3AA8.aXYSYCVY(aliKj1I, aliKj1I2, f10);
    }

    public static final LksRT6 eszJ2B0a(LksRT6 lksRT6, int i10, int i11, long j10, androidx.compose.ui.text.style.Gyx10a gyx10a, AliKj1I aliKj1I, androidx.compose.ui.text.style.GU39Hcg gU39Hcg, int i12, int i13, androidx.compose.ui.text.style.O5Z56VT6 o5z56vt6) {
        long j11;
        int iOZ7qYn = i10;
        androidx.compose.ui.text.style.Gyx10a gyx10aZPJpxWz = gyx10a;
        androidx.compose.ui.text.style.JQAVH.MY3jR mY3jR = androidx.compose.ui.text.style.JQAVH.aXYSYCVY;
        if (androidx.compose.ui.text.style.JQAVH.qLLw0g(iOZ7qYn, mY3jR.dUI84()) || androidx.compose.ui.text.style.JQAVH.qLLw0g(iOZ7qYn, lksRT6.oZ7qYn())) {
            if (fxz8mb.XR9Xco.zPJpxWz(j10)) {
                j11 = j10;
            } else {
                j11 = j10;
                if (fxz8mb.Jg4Z0Io9.ivfTYNl(j11, lksRT6.ivfTYNl())) {
                }
            }
            if ((gyx10aZPJpxWz == null || Intrinsics.areEqual(gyx10aZPJpxWz, lksRT6.zPJpxWz())) && ((androidx.compose.ui.text.style.Bv3FS.zPJpxWz(i11, androidx.compose.ui.text.style.Bv3FS.aXYSYCVY.osx7Pl0E()) || androidx.compose.ui.text.style.Bv3FS.zPJpxWz(i11, lksRT6.rjljd6i())) && ((aliKj1I == null || Intrinsics.areEqual(aliKj1I, lksRT6.dUI84())) && ((gU39Hcg == null || Intrinsics.areEqual(gU39Hcg, lksRT6.osx7Pl0E())) && ((androidx.compose.ui.text.style.XbU7b.dUI84(i12, androidx.compose.ui.text.style.XbU7b.aXYSYCVY.eLbhX59K()) || androidx.compose.ui.text.style.XbU7b.dUI84(i12, lksRT6.zDWsfFRp())) && ((androidx.compose.ui.text.style.N1vNRFSd.dUI84(i13, androidx.compose.ui.text.style.N1vNRFSd.aXYSYCVY.eLbhX59K()) || androidx.compose.ui.text.style.N1vNRFSd.dUI84(i13, lksRT6.eLbhX59K())) && (o5z56vt6 == null || Intrinsics.areEqual(o5z56vt6, lksRT6.qLLw0g())))))))) {
                return lksRT6;
            }
        } else {
            j11 = j10;
        }
        long jIvfTYNl = fxz8mb.XR9Xco.zPJpxWz(j11) ? lksRT6.ivfTYNl() : j11;
        if (gyx10aZPJpxWz == null) {
            gyx10aZPJpxWz = lksRT6.zPJpxWz();
        }
        androidx.compose.ui.text.style.Gyx10a gyx10a2 = gyx10aZPJpxWz;
        if (androidx.compose.ui.text.style.JQAVH.qLLw0g(iOZ7qYn, mY3jR.dUI84())) {
            iOZ7qYn = lksRT6.oZ7qYn();
        }
        return new LksRT6(iOZ7qYn, !androidx.compose.ui.text.style.Bv3FS.zPJpxWz(i11, androidx.compose.ui.text.style.Bv3FS.aXYSYCVY.osx7Pl0E()) ? i11 : lksRT6.rjljd6i(), jIvfTYNl, gyx10a2, zDWsfFRp(lksRT6, aliKj1I), gU39Hcg == null ? lksRT6.osx7Pl0E() : gU39Hcg, !androidx.compose.ui.text.style.XbU7b.dUI84(i12, androidx.compose.ui.text.style.XbU7b.aXYSYCVY.eLbhX59K()) ? i12 : lksRT6.zDWsfFRp(), !androidx.compose.ui.text.style.N1vNRFSd.dUI84(i13, androidx.compose.ui.text.style.N1vNRFSd.aXYSYCVY.eLbhX59K()) ? i13 : lksRT6.eLbhX59K(), o5z56vt6 == null ? lksRT6.qLLw0g() : o5z56vt6, null);
    }

    public static final LksRT6 ivfTYNl(LksRT6 lksRT6, fxz8mb.AXWzg4r aXWzg4r) {
        int iOZ7qYn = lksRT6.oZ7qYn();
        androidx.compose.ui.text.style.JQAVH.MY3jR mY3jR = androidx.compose.ui.text.style.JQAVH.aXYSYCVY;
        int iOsx7Pl0E = androidx.compose.ui.text.style.JQAVH.qLLw0g(iOZ7qYn, mY3jR.dUI84()) ? mY3jR.osx7Pl0E() : lksRT6.oZ7qYn();
        int iIvfTYNl = ZQB7k.ivfTYNl(aXWzg4r, lksRT6.rjljd6i());
        long jIvfTYNl = fxz8mb.XR9Xco.zPJpxWz(lksRT6.ivfTYNl()) ? eszJ2B0a : lksRT6.ivfTYNl();
        androidx.compose.ui.text.style.Gyx10a gyx10aZPJpxWz = lksRT6.zPJpxWz();
        if (gyx10aZPJpxWz == null) {
            gyx10aZPJpxWz = androidx.compose.ui.text.style.Gyx10a.eLbhX59K.eszJ2B0a();
        }
        androidx.compose.ui.text.style.Gyx10a gyx10a = gyx10aZPJpxWz;
        AliKj1I aliKj1IDUI84 = lksRT6.dUI84();
        androidx.compose.ui.text.style.GU39Hcg gU39HcgOsx7Pl0E = lksRT6.osx7Pl0E();
        int iZDWsfFRp = lksRT6.zDWsfFRp();
        androidx.compose.ui.text.style.XbU7b.MY3jR mY3jR2 = androidx.compose.ui.text.style.XbU7b.aXYSYCVY;
        int iAXYSYCVY = androidx.compose.ui.text.style.XbU7b.dUI84(iZDWsfFRp, mY3jR2.eLbhX59K()) ? mY3jR2.aXYSYCVY() : lksRT6.zDWsfFRp();
        int iELbhX59K = lksRT6.eLbhX59K();
        androidx.compose.ui.text.style.N1vNRFSd.MY3jR mY3jR3 = androidx.compose.ui.text.style.N1vNRFSd.aXYSYCVY;
        int iAXYSYCVY2 = androidx.compose.ui.text.style.N1vNRFSd.dUI84(iELbhX59K, mY3jR3.eLbhX59K()) ? mY3jR3.aXYSYCVY() : lksRT6.eLbhX59K();
        androidx.compose.ui.text.style.O5Z56VT6 o5z56vt6QLLw0g = lksRT6.qLLw0g();
        if (o5z56vt6QLLw0g == null) {
            o5z56vt6QLLw0g = androidx.compose.ui.text.style.O5Z56VT6.eLbhX59K.eszJ2B0a();
        }
        return new LksRT6(iOsx7Pl0E, iIvfTYNl, jIvfTYNl, gyx10a, aliKj1IDUI84, gU39HcgOsx7Pl0E, iAXYSYCVY, iAXYSYCVY2, o5z56vt6QLLw0g, null);
    }

    public static final AliKj1I zDWsfFRp(LksRT6 lksRT6, AliKj1I aliKj1I) {
        if (lksRT6.dUI84() == null) {
            return aliKj1I;
        }
        return aliKj1I == null ? lksRT6.dUI84() : lksRT6.dUI84().zDWsfFRp(aliKj1I);
    }
}
