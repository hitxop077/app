package androidx.compose.ui.platform;

import androidx.compose.ui.graphics.FjpcyPCD;
import androidx.compose.ui.graphics.OKFkKs;
import androidx.compose.ui.graphics.ZzUok5;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class PxxW8Q1 {
    public static final boolean aXYSYCVY(OKFkKs oKFkKs, float f10, float f11, FjpcyPCD fjpcyPCD, FjpcyPCD fjpcyPCD2) {
        if (oKFkKs instanceof OKFkKs.AAnYcst) {
            return ivfTYNl(((OKFkKs.AAnYcst) oKFkKs).aXYSYCVY(), f10, f11);
        }
        if (oKFkKs instanceof OKFkKs.RFQ3AA8) {
            return osx7Pl0E((OKFkKs.RFQ3AA8) oKFkKs, f10, f11, fjpcyPCD, fjpcyPCD2);
        }
        if (oKFkKs instanceof OKFkKs.MY3jR) {
            return zDWsfFRp(((OKFkKs.MY3jR) oKFkKs).aXYSYCVY(), f10, f11, fjpcyPCD, fjpcyPCD2);
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final boolean dUI84(float f10, float f11, long j10, float f12, float f13) {
        float f14 = f10 - f12;
        float f15 = f11 - f13;
        float fZDWsfFRp = fu36n3.MY3jR.zDWsfFRp(j10);
        float fIvfTYNl = fu36n3.MY3jR.ivfTYNl(j10);
        return ((f14 * f14) / (fZDWsfFRp * fZDWsfFRp)) + ((f15 * f15) / (fIvfTYNl * fIvfTYNl)) <= 1.0f;
    }

    public static /* synthetic */ boolean eLbhX59K(OKFkKs oKFkKs, float f10, float f11, FjpcyPCD fjpcyPCD, FjpcyPCD fjpcyPCD2, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            fjpcyPCD = null;
        }
        if ((i10 & 16) != 0) {
            fjpcyPCD2 = null;
        }
        return aXYSYCVY(oKFkKs, f10, f11, fjpcyPCD, fjpcyPCD2);
    }

    public static final boolean eszJ2B0a(fu36n3.Lx1jI lx1jI) {
        return fu36n3.MY3jR.zDWsfFRp(lx1jI.oZ7qYn()) + fu36n3.MY3jR.zDWsfFRp(lx1jI.rjljd6i()) <= lx1jI.zPJpxWz() && fu36n3.MY3jR.zDWsfFRp(lx1jI.aXYSYCVY()) + fu36n3.MY3jR.zDWsfFRp(lx1jI.eLbhX59K()) <= lx1jI.zPJpxWz() && fu36n3.MY3jR.ivfTYNl(lx1jI.oZ7qYn()) + fu36n3.MY3jR.ivfTYNl(lx1jI.aXYSYCVY()) <= lx1jI.zDWsfFRp() && fu36n3.MY3jR.ivfTYNl(lx1jI.rjljd6i()) + fu36n3.MY3jR.ivfTYNl(lx1jI.eLbhX59K()) <= lx1jI.zDWsfFRp();
    }

    public static final boolean ivfTYNl(fu36n3.HicDZW hicDZW, float f10, float f11) {
        return hicDZW.rjljd6i() <= f10 && f10 < hicDZW.zPJpxWz() && hicDZW.q1ORKN() <= f11 && f11 < hicDZW.ivfTYNl();
    }

    public static final boolean osx7Pl0E(OKFkKs.RFQ3AA8 rfq3aa8, float f10, float f11, FjpcyPCD fjpcyPCD, FjpcyPCD fjpcyPCD2) {
        fu36n3.Lx1jI lx1jIAXYSYCVY = rfq3aa8.aXYSYCVY();
        if (f10 < lx1jIAXYSYCVY.ivfTYNl() || f10 >= lx1jIAXYSYCVY.osx7Pl0E() || f11 < lx1jIAXYSYCVY.dUI84() || f11 >= lx1jIAXYSYCVY.eszJ2B0a()) {
            return false;
        }
        if (!eszJ2B0a(lx1jIAXYSYCVY)) {
            FjpcyPCD fjpcyPCDEszJ2B0a = fjpcyPCD2 == null ? androidx.compose.ui.graphics.VX4rr.eszJ2B0a() : fjpcyPCD2;
            FjpcyPCD.qLLw0g(fjpcyPCDEszJ2B0a, lx1jIAXYSYCVY, null, 2, null);
            return zDWsfFRp(fjpcyPCDEszJ2B0a, f10, f11, fjpcyPCD, fjpcyPCD2);
        }
        float fZDWsfFRp = fu36n3.MY3jR.zDWsfFRp(lx1jIAXYSYCVY.oZ7qYn()) + lx1jIAXYSYCVY.ivfTYNl();
        float fIvfTYNl = fu36n3.MY3jR.ivfTYNl(lx1jIAXYSYCVY.oZ7qYn()) + lx1jIAXYSYCVY.dUI84();
        float fOsx7Pl0E = lx1jIAXYSYCVY.osx7Pl0E() - fu36n3.MY3jR.zDWsfFRp(lx1jIAXYSYCVY.rjljd6i());
        float fDUI84 = lx1jIAXYSYCVY.dUI84() + fu36n3.MY3jR.ivfTYNl(lx1jIAXYSYCVY.rjljd6i());
        float fOsx7Pl0E2 = lx1jIAXYSYCVY.osx7Pl0E() - fu36n3.MY3jR.zDWsfFRp(lx1jIAXYSYCVY.eLbhX59K());
        float fEszJ2B0a = lx1jIAXYSYCVY.eszJ2B0a() - fu36n3.MY3jR.ivfTYNl(lx1jIAXYSYCVY.eLbhX59K());
        float fEszJ2B0a2 = lx1jIAXYSYCVY.eszJ2B0a() - fu36n3.MY3jR.ivfTYNl(lx1jIAXYSYCVY.aXYSYCVY());
        float fIvfTYNl2 = lx1jIAXYSYCVY.ivfTYNl() + fu36n3.MY3jR.zDWsfFRp(lx1jIAXYSYCVY.aXYSYCVY());
        if (f10 < fZDWsfFRp && f11 < fIvfTYNl) {
            return dUI84(f10, f11, lx1jIAXYSYCVY.oZ7qYn(), fZDWsfFRp, fIvfTYNl);
        }
        if (f10 < fIvfTYNl2 && f11 > fEszJ2B0a2) {
            return dUI84(f10, f11, lx1jIAXYSYCVY.aXYSYCVY(), fIvfTYNl2, fEszJ2B0a2);
        }
        if (f10 > fOsx7Pl0E && f11 < fDUI84) {
            return dUI84(f10, f11, lx1jIAXYSYCVY.rjljd6i(), fOsx7Pl0E, fDUI84);
        }
        if (f10 <= fOsx7Pl0E2 || f11 <= fEszJ2B0a) {
            return true;
        }
        return dUI84(f10, f11, lx1jIAXYSYCVY.eLbhX59K(), fOsx7Pl0E2, fEszJ2B0a);
    }

    public static final boolean zDWsfFRp(FjpcyPCD fjpcyPCD, float f10, float f11, FjpcyPCD fjpcyPCD2, FjpcyPCD fjpcyPCD3) {
        fu36n3.HicDZW hicDZW = new fu36n3.HicDZW(f10 - 0.005f, f11 - 0.005f, f10 + 0.005f, f11 + 0.005f);
        if (fjpcyPCD2 == null) {
            fjpcyPCD2 = androidx.compose.ui.graphics.VX4rr.eszJ2B0a();
        }
        FjpcyPCD.rtsRj(fjpcyPCD2, hicDZW, null, 2, null);
        if (fjpcyPCD3 == null) {
            fjpcyPCD3 = androidx.compose.ui.graphics.VX4rr.eszJ2B0a();
        }
        fjpcyPCD3.oyaOvpOs(fjpcyPCD, fjpcyPCD2, ZzUok5.eszJ2B0a.aXYSYCVY());
        boolean zIsEmpty = fjpcyPCD3.isEmpty();
        fjpcyPCD3.reset();
        fjpcyPCD2.reset();
        return !zIsEmpty;
    }
}
