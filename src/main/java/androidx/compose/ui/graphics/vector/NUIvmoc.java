package androidx.compose.ui.graphics.vector;

import androidx.compose.ui.graphics.CpUzy;
import androidx.compose.ui.platform.CuakH3s9;
import kotlin.Unit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class NUIvmoc {
    public static final CpUzy aXYSYCVY(long j10, int i10) {
        if (j10 != 16) {
            return CpUzy.aXYSYCVY.eszJ2B0a(j10, i10);
        }
        return null;
    }

    public static final Gyx10a dUI84(LNd998w lNd998w, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(1413834416, i10, -1, "androidx.compose.ui.graphics.vector.rememberVectorPainter (VectorPainter.kt:171)");
        }
        fxz8mb.LNd998w lNd998w2 = (fxz8mb.LNd998w) sFMiYa.gA0EO(CuakH3s9.ivfTYNl());
        float fOsx7Pl0E = lNd998w.osx7Pl0E();
        boolean zBsO5Vo = sFMiYa.bsO5Vo((((long) Float.floatToRawIntBits(lNd998w2.getDensity())) & 4294967295L) | (Float.floatToRawIntBits(fOsx7Pl0E) << 32));
        Object objSgXstV = sFMiYa.sgXstV();
        if (zBsO5Vo || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            RFQ3AA8 rfq3aa8 = new RFQ3AA8();
            eLbhX59K(rfq3aa8, lNd998w.oZ7qYn());
            Unit unit = Unit.INSTANCE;
            objSgXstV = zDWsfFRp(lNd998w2, lNd998w, rfq3aa8);
            sFMiYa.z3luKc(objSgXstV);
        }
        Gyx10a gyx10a = (Gyx10a) objSgXstV;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return gyx10a;
    }

    public static final RFQ3AA8 eLbhX59K(RFQ3AA8 rfq3aa8, SFMiYa sFMiYa) {
        int iEImdmIyv = sFMiYa.eImdmIyv();
        for (int i10 = 0; i10 < iEImdmIyv; i10++) {
            VI3TfJlk vI3TfJlkIvfTYNl = sFMiYa.ivfTYNl(i10);
            if (vI3TfJlkIvfTYNl instanceof O5Z56VT6) {
                W7Cnq5 w7Cnq5 = new W7Cnq5();
                O5Z56VT6 o5z56vt6 = (O5Z56VT6) vI3TfJlkIvfTYNl;
                w7Cnq5.qLLw0g(o5z56vt6.qLLw0g());
                w7Cnq5.q1ORKN(o5z56vt6.q1ORKN());
                w7Cnq5.zPJpxWz(o5z56vt6.dUI84());
                w7Cnq5.oZ7qYn(o5z56vt6.eLbhX59K());
                w7Cnq5.rjljd6i(o5z56vt6.ivfTYNl());
                w7Cnq5.uTIfLNK0(o5z56vt6.yxejkub());
                w7Cnq5.uYRSwDm(o5z56vt6.mTWLV());
                w7Cnq5.jAM6dcNA(o5z56vt6.nyeBEo());
                w7Cnq5.yxejkub(o5z56vt6.sMxPLer());
                w7Cnq5.mTWLV(o5z56vt6.c1pvtY());
                w7Cnq5.rJCQt16(o5z56vt6.eImdmIyv());
                w7Cnq5.n84TFkA9(o5z56vt6.egsKh());
                w7Cnq5.rtsRj(o5z56vt6.wtGiK9b());
                w7Cnq5.oyaOvpOs(o5z56vt6.fk0tr());
                rfq3aa8.rjljd6i(i10, w7Cnq5);
            } else if (vI3TfJlkIvfTYNl instanceof SFMiYa) {
                RFQ3AA8 rfq3aa9 = new RFQ3AA8();
                SFMiYa sFMiYa2 = (SFMiYa) vI3TfJlkIvfTYNl;
                rfq3aa9.mTWLV(sFMiYa2.qLLw0g());
                rfq3aa9.rtsRj(sFMiYa2.mTWLV());
                rfq3aa9.oyaOvpOs(sFMiYa2.sMxPLer());
                rfq3aa9.n84TFkA9(sFMiYa2.c1pvtY());
                rfq3aa9.bsO5Vo(sFMiYa2.nyeBEo());
                rfq3aa9.sMxPLer(sFMiYa2.wtGiK9b());
                rfq3aa9.rJCQt16(sFMiYa2.q1ORKN());
                rfq3aa9.jAM6dcNA(sFMiYa2.yxejkub());
                rfq3aa9.yxejkub(sFMiYa2.dUI84());
                eLbhX59K(rfq3aa9, sFMiYa2);
                rfq3aa8.rjljd6i(i10, rfq3aa9);
            }
        }
        return rfq3aa8;
    }

    public static final Gyx10a eszJ2B0a(Gyx10a gyx10a, long j10, long j11, String str, CpUzy cpUzy, boolean z10) {
        gyx10a.n84TFkA9(j10);
        gyx10a.rJCQt16(z10);
        gyx10a.jAM6dcNA(cpUzy);
        gyx10a.bsO5Vo(j11);
        gyx10a.oyaOvpOs(str);
        return gyx10a;
    }

    public static final long ivfTYNl(fxz8mb.LNd998w lNd998w, float f10, float f11) {
        return fu36n3.SFMiYa.eszJ2B0a(lNd998w.wsnPLH(f10), lNd998w.wsnPLH(f11));
    }

    public static final long osx7Pl0E(long j10, float f10, float f11) {
        if (Float.isNaN(f10)) {
            f10 = fu36n3.VVpVRy.rjljd6i(j10);
        }
        if (Float.isNaN(f11)) {
            f11 = fu36n3.VVpVRy.dUI84(j10);
        }
        return fu36n3.SFMiYa.eszJ2B0a(f10, f11);
    }

    public static final Gyx10a zDWsfFRp(fxz8mb.LNd998w lNd998w, LNd998w lNd998w2, RFQ3AA8 rfq3aa8) {
        long jIvfTYNl = ivfTYNl(lNd998w, lNd998w2.ivfTYNl(), lNd998w2.zDWsfFRp());
        return eszJ2B0a(new Gyx10a(rfq3aa8), jIvfTYNl, osx7Pl0E(jIvfTYNl, lNd998w2.q1ORKN(), lNd998w2.qLLw0g()), lNd998w2.dUI84(), aXYSYCVY(lNd998w2.zPJpxWz(), lNd998w2.rjljd6i()), lNd998w2.eLbhX59K());
    }
}
