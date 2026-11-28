package androidx.compose.ui.graphics.colorspace;

import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.IvVqPzQ;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class GU39Hcg {
    public static final MY3jR dUI84 = new MY3jR(null);
    public final RFQ3AA8 aXYSYCVY;
    public final RFQ3AA8 eLbhX59K;
    public final RFQ3AA8 eszJ2B0a;
    public final int ivfTYNl;
    public final float[] osx7Pl0E;
    public final RFQ3AA8 zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class AAnYcst extends GU39Hcg {
        public final H8UuVVi oZ7qYn;
        public final H8UuVVi rjljd6i;
        public final float[] zPJpxWz;

        public /* synthetic */ AAnYcst(H8UuVVi h8UuVVi, H8UuVVi h8UuVVi2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(h8UuVVi, h8UuVVi2, i10);
        }

        public final float[] aXYSYCVY(H8UuVVi h8UuVVi, H8UuVVi h8UuVVi2, int i10) {
            if (LNd998w.osx7Pl0E(h8UuVVi.ydGaB1bU(), h8UuVVi2.ydGaB1bU())) {
                return LNd998w.q1ORKN(h8UuVVi2.z3luKc(), h8UuVVi.sgXstV());
            }
            float[] fArrSgXstV = h8UuVVi.sgXstV();
            float[] fArrZ3luKc = h8UuVVi2.z3luKc();
            float[] fArrELbhX59K = h8UuVVi.ydGaB1bU().eLbhX59K();
            float[] fArrELbhX59K2 = h8UuVVi2.ydGaB1bU().eLbhX59K();
            RkdvoZ rkdvoZYdGaB1bU = h8UuVVi.ydGaB1bU();
            Lx1jI lx1jI = Lx1jI.eszJ2B0a;
            if (!LNd998w.osx7Pl0E(rkdvoZYdGaB1bU, lx1jI.aXYSYCVY())) {
                float[] fArrAXYSYCVY = androidx.compose.ui.graphics.colorspace.MY3jR.aXYSYCVY.eszJ2B0a().aXYSYCVY();
                float[] fArrELbhX59K3 = lx1jI.eLbhX59K();
                float[] fArrCopyOf = Arrays.copyOf(fArrELbhX59K3, fArrELbhX59K3.length);
                Intrinsics.checkNotNullExpressionValue(fArrCopyOf, "copyOf(this, size)");
                fArrSgXstV = LNd998w.q1ORKN(LNd998w.ivfTYNl(fArrAXYSYCVY, fArrELbhX59K, fArrCopyOf), h8UuVVi.sgXstV());
            }
            if (!LNd998w.osx7Pl0E(h8UuVVi2.ydGaB1bU(), lx1jI.aXYSYCVY())) {
                float[] fArrAXYSYCVY2 = androidx.compose.ui.graphics.colorspace.MY3jR.aXYSYCVY.eszJ2B0a().aXYSYCVY();
                float[] fArrELbhX59K4 = lx1jI.eLbhX59K();
                float[] fArrCopyOf2 = Arrays.copyOf(fArrELbhX59K4, fArrELbhX59K4.length);
                Intrinsics.checkNotNullExpressionValue(fArrCopyOf2, "copyOf(this, size)");
                fArrZ3luKc = LNd998w.qLLw0g(LNd998w.q1ORKN(LNd998w.ivfTYNl(fArrAXYSYCVY2, fArrELbhX59K2, fArrCopyOf2), h8UuVVi2.sgXstV()));
            }
            if (SFMiYa.ivfTYNl(i10, SFMiYa.eszJ2B0a.eszJ2B0a())) {
                fArrSgXstV = LNd998w.uTIfLNK0(new float[]{fArrELbhX59K[0] / fArrELbhX59K2[0], fArrELbhX59K[1] / fArrELbhX59K2[1], fArrELbhX59K[2] / fArrELbhX59K2[2]}, fArrSgXstV);
            }
            return LNd998w.q1ORKN(fArrZ3luKc, fArrSgXstV);
        }

        @Override // androidx.compose.ui.graphics.colorspace.GU39Hcg
        public long eszJ2B0a(long j10) {
            float fOyaOvpOs = ANa7XE.oyaOvpOs(j10);
            float fRtsRj = ANa7XE.rtsRj(j10);
            float fRJCQt16 = ANa7XE.rJCQt16(j10);
            float fMTWLV = ANa7XE.mTWLV(j10);
            float fEszJ2B0a = (float) this.oZ7qYn.gA0EO().eszJ2B0a(fOyaOvpOs);
            float fEszJ2B0a2 = (float) this.oZ7qYn.gA0EO().eszJ2B0a(fRtsRj);
            float fEszJ2B0a3 = (float) this.oZ7qYn.gA0EO().eszJ2B0a(fRJCQt16);
            float[] fArr = this.zPJpxWz;
            return IvVqPzQ.eszJ2B0a((float) this.rjljd6i.ceTXybVl().eszJ2B0a((fArr[0] * fEszJ2B0a) + (fArr[3] * fEszJ2B0a2) + (fArr[6] * fEszJ2B0a3)), (float) this.rjljd6i.ceTXybVl().eszJ2B0a((fArr[1] * fEszJ2B0a) + (fArr[4] * fEszJ2B0a2) + (fArr[7] * fEszJ2B0a3)), (float) this.rjljd6i.ceTXybVl().eszJ2B0a((fArr[2] * fEszJ2B0a) + (fArr[5] * fEszJ2B0a2) + (fArr[8] * fEszJ2B0a3)), fMTWLV, this.rjljd6i);
        }

        public AAnYcst(H8UuVVi h8UuVVi, H8UuVVi h8UuVVi2, int i10) {
            super(h8UuVVi, h8UuVVi2, h8UuVVi, h8UuVVi2, i10, null, null);
            this.oZ7qYn = h8UuVVi;
            this.rjljd6i = h8UuVVi2;
            this.zPJpxWz = aXYSYCVY(h8UuVVi, h8UuVVi2, i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final float[] aXYSYCVY(RFQ3AA8 rfq3aa8, RFQ3AA8 rfq3aa9, int i10) {
            if (!SFMiYa.ivfTYNl(i10, SFMiYa.eszJ2B0a.eszJ2B0a())) {
                return null;
            }
            long jIvfTYNl = rfq3aa8.ivfTYNl();
            androidx.compose.ui.graphics.colorspace.AAnYcst.MY3jR mY3jR = androidx.compose.ui.graphics.colorspace.AAnYcst.eszJ2B0a;
            boolean zIvfTYNl = androidx.compose.ui.graphics.colorspace.AAnYcst.ivfTYNl(jIvfTYNl, mY3jR.aXYSYCVY());
            boolean zIvfTYNl2 = androidx.compose.ui.graphics.colorspace.AAnYcst.ivfTYNl(rfq3aa9.ivfTYNl(), mY3jR.aXYSYCVY());
            if (zIvfTYNl && zIvfTYNl2) {
                return null;
            }
            if (!zIvfTYNl && !zIvfTYNl2) {
                return null;
            }
            if (!zIvfTYNl) {
                rfq3aa8 = rfq3aa9;
            }
            Intrinsics.checkNotNull(rfq3aa8, "null cannot be cast to non-null type androidx.compose.ui.graphics.colorspace.Rgb");
            H8UuVVi h8UuVVi = (H8UuVVi) rfq3aa8;
            float[] fArrELbhX59K = zIvfTYNl ? h8UuVVi.ydGaB1bU().eLbhX59K() : Lx1jI.eszJ2B0a.eLbhX59K();
            float[] fArrELbhX59K2 = zIvfTYNl2 ? h8UuVVi.ydGaB1bU().eLbhX59K() : Lx1jI.eszJ2B0a.eLbhX59K();
            return new float[]{fArrELbhX59K[0] / fArrELbhX59K2[0], fArrELbhX59K[1] / fArrELbhX59K2[1], fArrELbhX59K[2] / fArrELbhX59K2[2]};
        }

        public final GU39Hcg eLbhX59K(RFQ3AA8 rfq3aa8) {
            return new C0506MY3jR(rfq3aa8, SFMiYa.eszJ2B0a.eLbhX59K());
        }

        public MY3jR() {
        }

        /* JADX INFO: renamed from: androidx.compose.ui.graphics.colorspace.GU39Hcg$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0506MY3jR extends GU39Hcg {
            public C0506MY3jR(RFQ3AA8 rfq3aa8, int i10) {
                super(rfq3aa8, rfq3aa8, i10, null);
            }

            @Override // androidx.compose.ui.graphics.colorspace.GU39Hcg
            public long eszJ2B0a(long j10) {
                return j10;
            }
        }
    }

    public /* synthetic */ GU39Hcg(RFQ3AA8 rfq3aa8, RFQ3AA8 rfq3aa9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(rfq3aa8, rfq3aa9, i10);
    }

    public long eszJ2B0a(long j10) {
        float fOyaOvpOs = ANa7XE.oyaOvpOs(j10);
        float fRtsRj = ANa7XE.rtsRj(j10);
        float fRJCQt16 = ANa7XE.rJCQt16(j10);
        float fMTWLV = ANa7XE.mTWLV(j10);
        long jOZ7qYn = this.eLbhX59K.oZ7qYn(fOyaOvpOs, fRtsRj, fRJCQt16);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jOZ7qYn >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jOZ7qYn & 4294967295L));
        float fRjljd6i = this.eLbhX59K.rjljd6i(fOyaOvpOs, fRtsRj, fRJCQt16);
        float[] fArr = this.osx7Pl0E;
        if (fArr != null) {
            fIntBitsToFloat *= fArr[0];
            fIntBitsToFloat2 *= fArr[1];
            fRjljd6i *= fArr[2];
        }
        float f10 = fIntBitsToFloat;
        return this.zDWsfFRp.zPJpxWz(f10, fIntBitsToFloat2, fRjljd6i, fMTWLV, this.aXYSYCVY);
    }

    public /* synthetic */ GU39Hcg(RFQ3AA8 rfq3aa8, RFQ3AA8 rfq3aa9, RFQ3AA8 rfq3aa10, RFQ3AA8 rfq3aa11, int i10, float[] fArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(rfq3aa8, rfq3aa9, rfq3aa10, rfq3aa11, i10, fArr);
    }

    public GU39Hcg(RFQ3AA8 rfq3aa8, RFQ3AA8 rfq3aa9, RFQ3AA8 rfq3aa10, RFQ3AA8 rfq3aa11, int i10, float[] fArr) {
        this.eszJ2B0a = rfq3aa8;
        this.aXYSYCVY = rfq3aa9;
        this.eLbhX59K = rfq3aa10;
        this.zDWsfFRp = rfq3aa11;
        this.ivfTYNl = i10;
        this.osx7Pl0E = fArr;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GU39Hcg(RFQ3AA8 rfq3aa8, RFQ3AA8 rfq3aa9, int i10) {
        long jIvfTYNl = rfq3aa8.ivfTYNl();
        androidx.compose.ui.graphics.colorspace.AAnYcst.MY3jR mY3jR = androidx.compose.ui.graphics.colorspace.AAnYcst.eszJ2B0a;
        this(rfq3aa8, rfq3aa9, androidx.compose.ui.graphics.colorspace.AAnYcst.ivfTYNl(jIvfTYNl, mY3jR.aXYSYCVY()) ? LNd998w.zDWsfFRp(rfq3aa8, Lx1jI.eszJ2B0a.aXYSYCVY(), null, 2, null) : rfq3aa8, androidx.compose.ui.graphics.colorspace.AAnYcst.ivfTYNl(rfq3aa9.ivfTYNl(), mY3jR.aXYSYCVY()) ? LNd998w.zDWsfFRp(rfq3aa9, Lx1jI.eszJ2B0a.aXYSYCVY(), null, 2, null) : rfq3aa9, i10, dUI84.aXYSYCVY(rfq3aa8, rfq3aa9, i10), null);
    }
}
