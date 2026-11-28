package androidx.compose.ui.graphics;

import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Mxizm49z {
    public static /* synthetic */ void aXYSYCVY(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b, OKFkKs oKFkKs, BcXKTU bcXKTU, float f10, androidx.compose.ui.graphics.drawscope.W7Cnq5 w7Cnq5, CpUzy cpUzy, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            f10 = 1.0f;
        }
        float f11 = f10;
        if ((i11 & 8) != 0) {
            w7Cnq5 = androidx.compose.ui.graphics.drawscope.JQAVH.eszJ2B0a;
        }
        androidx.compose.ui.graphics.drawscope.W7Cnq5 w7Cnq6 = w7Cnq5;
        if ((i11 & 16) != 0) {
            cpUzy = null;
        }
        CpUzy cpUzy2 = cpUzy;
        if ((i11 & 32) != 0) {
            i10 = androidx.compose.ui.graphics.drawscope.XbU7b.osx7Pl0E.eszJ2B0a();
        }
        eszJ2B0a(xbU7b, oKFkKs, bcXKTU, f11, w7Cnq6, cpUzy2, i10);
    }

    public static final long dUI84(fu36n3.HicDZW hicDZW) {
        return fu36n3.GU39Hcg.eszJ2B0a(hicDZW.rjljd6i(), hicDZW.q1ORKN());
    }

    public static final void eLbhX59K(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b, OKFkKs oKFkKs, long j10, float f10, androidx.compose.ui.graphics.drawscope.W7Cnq5 w7Cnq5, CpUzy cpUzy, int i10) {
        if (oKFkKs instanceof OKFkKs.AAnYcst) {
            fu36n3.HicDZW hicDZWAXYSYCVY = ((OKFkKs.AAnYcst) oKFkKs).aXYSYCVY();
            xbU7b.pCNha(j10, dUI84(hicDZWAXYSYCVY), ivfTYNl(hicDZWAXYSYCVY), f10, w7Cnq5, cpUzy, i10);
            return;
        }
        if (!(oKFkKs instanceof OKFkKs.RFQ3AA8)) {
            if (!(oKFkKs instanceof OKFkKs.MY3jR)) {
                throw new NoWhenBranchMatchedException();
            }
            xbU7b.ajI4U(((OKFkKs.MY3jR) oKFkKs).aXYSYCVY(), j10, f10, w7Cnq5, cpUzy, i10);
            return;
        }
        OKFkKs.RFQ3AA8 rfq3aa8 = (OKFkKs.RFQ3AA8) oKFkKs;
        FjpcyPCD fjpcyPCDELbhX59K = rfq3aa8.eLbhX59K();
        if (fjpcyPCDELbhX59K != null) {
            xbU7b.ajI4U(fjpcyPCDELbhX59K, j10, f10, w7Cnq5, cpUzy, i10);
            return;
        }
        fu36n3.Lx1jI lx1jIAXYSYCVY = rfq3aa8.aXYSYCVY();
        xbU7b.kuaYnerb(j10, oZ7qYn(lx1jIAXYSYCVY), osx7Pl0E(lx1jIAXYSYCVY), fu36n3.AAnYcst.aXYSYCVY(fu36n3.MY3jR.zDWsfFRp(lx1jIAXYSYCVY.aXYSYCVY()), 0.0f, 2, null), w7Cnq5, f10, cpUzy, i10);
    }

    public static final void eszJ2B0a(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b, OKFkKs oKFkKs, BcXKTU bcXKTU, float f10, androidx.compose.ui.graphics.drawscope.W7Cnq5 w7Cnq5, CpUzy cpUzy, int i10) {
        if (oKFkKs instanceof OKFkKs.AAnYcst) {
            fu36n3.HicDZW hicDZWAXYSYCVY = ((OKFkKs.AAnYcst) oKFkKs).aXYSYCVY();
            xbU7b.qCP0O(bcXKTU, dUI84(hicDZWAXYSYCVY), ivfTYNl(hicDZWAXYSYCVY), f10, w7Cnq5, cpUzy, i10);
            return;
        }
        if (!(oKFkKs instanceof OKFkKs.RFQ3AA8)) {
            if (!(oKFkKs instanceof OKFkKs.MY3jR)) {
                throw new NoWhenBranchMatchedException();
            }
            xbU7b.jNLC3lHE(((OKFkKs.MY3jR) oKFkKs).aXYSYCVY(), bcXKTU, f10, w7Cnq5, cpUzy, i10);
            return;
        }
        OKFkKs.RFQ3AA8 rfq3aa8 = (OKFkKs.RFQ3AA8) oKFkKs;
        FjpcyPCD fjpcyPCDELbhX59K = rfq3aa8.eLbhX59K();
        if (fjpcyPCDELbhX59K != null) {
            xbU7b.jNLC3lHE(fjpcyPCDELbhX59K, bcXKTU, f10, w7Cnq5, cpUzy, i10);
            return;
        }
        fu36n3.Lx1jI lx1jIAXYSYCVY = rfq3aa8.aXYSYCVY();
        xbU7b.ksKCnVS(bcXKTU, oZ7qYn(lx1jIAXYSYCVY), osx7Pl0E(lx1jIAXYSYCVY), fu36n3.AAnYcst.aXYSYCVY(fu36n3.MY3jR.zDWsfFRp(lx1jIAXYSYCVY.aXYSYCVY()), 0.0f, 2, null), f10, w7Cnq5, cpUzy, i10);
    }

    public static final long ivfTYNl(fu36n3.HicDZW hicDZW) {
        return fu36n3.SFMiYa.eszJ2B0a(hicDZW.uYRSwDm(), hicDZW.oZ7qYn());
    }

    public static final long oZ7qYn(fu36n3.Lx1jI lx1jI) {
        return fu36n3.GU39Hcg.eszJ2B0a(lx1jI.ivfTYNl(), lx1jI.dUI84());
    }

    public static final long osx7Pl0E(fu36n3.Lx1jI lx1jI) {
        return fu36n3.SFMiYa.eszJ2B0a(lx1jI.zPJpxWz(), lx1jI.zDWsfFRp());
    }

    public static /* synthetic */ void zDWsfFRp(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b, OKFkKs oKFkKs, long j10, float f10, androidx.compose.ui.graphics.drawscope.W7Cnq5 w7Cnq5, CpUzy cpUzy, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            f10 = 1.0f;
        }
        float f11 = f10;
        if ((i11 & 8) != 0) {
            w7Cnq5 = androidx.compose.ui.graphics.drawscope.JQAVH.eszJ2B0a;
        }
        androidx.compose.ui.graphics.drawscope.W7Cnq5 w7Cnq6 = w7Cnq5;
        if ((i11 & 16) != 0) {
            cpUzy = null;
        }
        eLbhX59K(xbU7b, oKFkKs, j10, f11, w7Cnq6, cpUzy, (i11 & 32) != 0 ? androidx.compose.ui.graphics.drawscope.XbU7b.osx7Pl0E.eszJ2B0a() : i10);
    }
}
