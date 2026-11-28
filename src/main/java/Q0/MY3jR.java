package Q0;

import com.google.zxing.Bv3FS;
import com.google.zxing.NUIvmoc;
import kotlin.text.Typography;
import p095d1.AAnYcst;
import p095d1.HicDZW;
import p155f1.N1vNRFSd;
import p155f1.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR {
    public static final int[] dUI84 = {3808, 476, 2107, 1799};
    public boolean aXYSYCVY;
    public int eLbhX59K;
    public final AAnYcst eszJ2B0a;
    public int ivfTYNl;
    public int osx7Pl0E;
    public int zDWsfFRp;

    /* JADX INFO: renamed from: Q0.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0164MY3jR {
        public final int aXYSYCVY;
        public final int eszJ2B0a;

        public C0164MY3jR(int i10, int i11) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
        }

        public int aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public NUIvmoc eLbhX59K() {
            return new NUIvmoc(eszJ2B0a(), aXYSYCVY());
        }

        public int eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public String toString() {
            return "<" + this.eszJ2B0a + ' ' + this.aXYSYCVY + Typography.greater;
        }
    }

    public MY3jR(AAnYcst aAnYcst) {
        this.eszJ2B0a = aAnYcst;
    }

    public static float aXYSYCVY(C0164MY3jR c0164MY3jR, C0164MY3jR c0164MY3jR2) {
        return p124e1.MY3jR.aXYSYCVY(c0164MY3jR.eszJ2B0a(), c0164MY3jR.aXYSYCVY(), c0164MY3jR2.eszJ2B0a(), c0164MY3jR2.aXYSYCVY());
    }

    public static float eLbhX59K(NUIvmoc nUIvmoc, NUIvmoc nUIvmoc2) {
        return p124e1.MY3jR.eszJ2B0a(nUIvmoc.eLbhX59K(), nUIvmoc.zDWsfFRp(), nUIvmoc2.eLbhX59K(), nUIvmoc2.zDWsfFRp());
    }

    public static int oZ7qYn(long j10, boolean z10) throws Bv3FS {
        int i10;
        int i11;
        if (z10) {
            i10 = 7;
            i11 = 2;
        } else {
            i10 = 10;
            i11 = 4;
        }
        int i12 = i10 - i11;
        int[] iArr = new int[i10];
        for (int i13 = i10 - 1; i13 >= 0; i13--) {
            iArr[i13] = ((int) j10) & 15;
            j10 >>= 4;
        }
        try {
            new RFQ3AA8(p155f1.MY3jR.qLLw0g).eszJ2B0a(iArr, i12);
            int i14 = 0;
            for (int i15 = 0; i15 < i11; i15++) {
                i14 = (i14 << 4) + iArr[i15];
            }
            return i14;
        } catch (N1vNRFSd unused) {
            throw Bv3FS.getNotFoundInstance();
        }
    }

    public static int uTIfLNK0(int[] iArr, int i10) throws Bv3FS {
        int i11 = 0;
        for (int i12 : iArr) {
            i11 = (i11 << 3) + ((i12 >> (i10 - 2)) << 1) + (i12 & 1);
        }
        int i13 = ((i11 & 1) << 11) + (i11 >> 1);
        for (int i14 = 0; i14 < 4; i14++) {
            if (Integer.bitCount(dUI84[i14] ^ i13) <= 2) {
                return i14;
            }
        }
        throw Bv3FS.getNotFoundInstance();
    }

    public static NUIvmoc[] zDWsfFRp(NUIvmoc[] nUIvmocArr, int i10, int i11) {
        float f10 = i11 / (i10 * 2.0f);
        float fELbhX59K = nUIvmocArr[0].eLbhX59K() - nUIvmocArr[2].eLbhX59K();
        float fZDWsfFRp = nUIvmocArr[0].zDWsfFRp() - nUIvmocArr[2].zDWsfFRp();
        float fELbhX59K2 = (nUIvmocArr[0].eLbhX59K() + nUIvmocArr[2].eLbhX59K()) / 2.0f;
        float fZDWsfFRp2 = (nUIvmocArr[0].zDWsfFRp() + nUIvmocArr[2].zDWsfFRp()) / 2.0f;
        float f11 = fELbhX59K * f10;
        float f12 = fZDWsfFRp * f10;
        NUIvmoc nUIvmoc = new NUIvmoc(fELbhX59K2 + f11, fZDWsfFRp2 + f12);
        NUIvmoc nUIvmoc2 = new NUIvmoc(fELbhX59K2 - f11, fZDWsfFRp2 - f12);
        float fELbhX59K3 = nUIvmocArr[1].eLbhX59K() - nUIvmocArr[3].eLbhX59K();
        float fZDWsfFRp3 = nUIvmocArr[1].zDWsfFRp() - nUIvmocArr[3].zDWsfFRp();
        float fELbhX59K4 = (nUIvmocArr[1].eLbhX59K() + nUIvmocArr[3].eLbhX59K()) / 2.0f;
        float fZDWsfFRp4 = (nUIvmocArr[1].zDWsfFRp() + nUIvmocArr[3].zDWsfFRp()) / 2.0f;
        float f13 = fELbhX59K3 * f10;
        float f14 = f10 * fZDWsfFRp3;
        return new NUIvmoc[]{nUIvmoc, new NUIvmoc(fELbhX59K4 + f13, fZDWsfFRp4 + f14), nUIvmoc2, new NUIvmoc(fELbhX59K4 - f13, fZDWsfFRp4 - f14)};
    }

    public final int dUI84(C0164MY3jR c0164MY3jR, C0164MY3jR c0164MY3jR2) {
        float fAXYSYCVY = aXYSYCVY(c0164MY3jR, c0164MY3jR2);
        float fEszJ2B0a = (c0164MY3jR2.eszJ2B0a() - c0164MY3jR.eszJ2B0a()) / fAXYSYCVY;
        float fAXYSYCVY2 = (c0164MY3jR2.aXYSYCVY() - c0164MY3jR.aXYSYCVY()) / fAXYSYCVY;
        float fEszJ2B0a2 = c0164MY3jR.eszJ2B0a();
        float fAXYSYCVY3 = c0164MY3jR.aXYSYCVY();
        boolean zIvfTYNl = this.eszJ2B0a.ivfTYNl(c0164MY3jR.eszJ2B0a(), c0164MY3jR.aXYSYCVY());
        int iCeil = (int) Math.ceil(fAXYSYCVY);
        int i10 = 0;
        for (int i11 = 0; i11 < iCeil; i11++) {
            fEszJ2B0a2 += fEszJ2B0a;
            fAXYSYCVY3 += fAXYSYCVY2;
            if (this.eszJ2B0a.ivfTYNl(p124e1.MY3jR.eLbhX59K(fEszJ2B0a2), p124e1.MY3jR.eLbhX59K(fAXYSYCVY3)) != zIvfTYNl) {
                i10++;
            }
        }
        float f10 = i10 / fAXYSYCVY;
        if (f10 <= 0.1f || f10 >= 0.9f) {
            return (f10 <= 0.1f) == zIvfTYNl ? 1 : -1;
        }
        return 0;
    }

    public O0.MY3jR eszJ2B0a(boolean z10) throws Bv3FS {
        NUIvmoc[] nUIvmocArrOsx7Pl0E = osx7Pl0E(qLLw0g());
        if (z10) {
            NUIvmoc nUIvmoc = nUIvmocArrOsx7Pl0E[0];
            nUIvmocArrOsx7Pl0E[0] = nUIvmocArrOsx7Pl0E[2];
            nUIvmocArrOsx7Pl0E[2] = nUIvmoc;
        }
        ivfTYNl(nUIvmocArrOsx7Pl0E);
        AAnYcst aAnYcst = this.eszJ2B0a;
        int i10 = this.osx7Pl0E;
        return new O0.MY3jR(rJCQt16(aAnYcst, nUIvmocArrOsx7Pl0E[i10 % 4], nUIvmocArrOsx7Pl0E[(i10 + 1) % 4], nUIvmocArrOsx7Pl0E[(i10 + 2) % 4], nUIvmocArrOsx7Pl0E[(i10 + 3) % 4]), q1ORKN(nUIvmocArrOsx7Pl0E), this.aXYSYCVY, this.zDWsfFRp, this.eLbhX59K);
    }

    public final void ivfTYNl(NUIvmoc[] nUIvmocArr) throws Bv3FS {
        long j10;
        long j11;
        if (!yxejkub(nUIvmocArr[0]) || !yxejkub(nUIvmocArr[1]) || !yxejkub(nUIvmocArr[2]) || !yxejkub(nUIvmocArr[3])) {
            throw Bv3FS.getNotFoundInstance();
        }
        int i10 = this.ivfTYNl * 2;
        int[] iArr = {jAM6dcNA(nUIvmocArr[0], nUIvmocArr[1], i10), jAM6dcNA(nUIvmocArr[1], nUIvmocArr[2], i10), jAM6dcNA(nUIvmocArr[2], nUIvmocArr[3], i10), jAM6dcNA(nUIvmocArr[3], nUIvmocArr[0], i10)};
        this.osx7Pl0E = uTIfLNK0(iArr, i10);
        long j12 = 0;
        for (int i11 = 0; i11 < 4; i11++) {
            int i12 = iArr[(this.osx7Pl0E + i11) % 4];
            if (this.aXYSYCVY) {
                j10 = j12 << 7;
                j11 = (i12 >> 1) & 127;
            } else {
                j10 = j12 << 10;
                j11 = ((i12 >> 2) & 992) + ((i12 >> 1) & 31);
            }
            j12 = j10 + j11;
        }
        int iOZ7qYn = oZ7qYn(j12, this.aXYSYCVY);
        if (this.aXYSYCVY) {
            this.eLbhX59K = (iOZ7qYn >> 6) + 1;
            this.zDWsfFRp = (iOZ7qYn & 63) + 1;
        } else {
            this.eLbhX59K = (iOZ7qYn >> 11) + 1;
            this.zDWsfFRp = (iOZ7qYn & 2047) + 1;
        }
    }

    public final int jAM6dcNA(NUIvmoc nUIvmoc, NUIvmoc nUIvmoc2, int i10) {
        float fELbhX59K = eLbhX59K(nUIvmoc, nUIvmoc2);
        float f10 = fELbhX59K / i10;
        float fELbhX59K2 = nUIvmoc.eLbhX59K();
        float fZDWsfFRp = nUIvmoc.zDWsfFRp();
        float fELbhX59K3 = ((nUIvmoc2.eLbhX59K() - nUIvmoc.eLbhX59K()) * f10) / fELbhX59K;
        float fZDWsfFRp2 = (f10 * (nUIvmoc2.zDWsfFRp() - nUIvmoc.zDWsfFRp())) / fELbhX59K;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            float f11 = i12;
            if (this.eszJ2B0a.ivfTYNl(p124e1.MY3jR.eLbhX59K((f11 * fELbhX59K3) + fELbhX59K2), p124e1.MY3jR.eLbhX59K((f11 * fZDWsfFRp2) + fZDWsfFRp))) {
                i11 |= 1 << ((i10 - i12) - 1);
            }
        }
        return i11;
    }

    public final boolean mTWLV(C0164MY3jR c0164MY3jR, C0164MY3jR c0164MY3jR2, C0164MY3jR c0164MY3jR3, C0164MY3jR c0164MY3jR4) {
        C0164MY3jR c0164MY3jR5 = new C0164MY3jR(c0164MY3jR.eszJ2B0a() - 3, c0164MY3jR.aXYSYCVY() + 3);
        C0164MY3jR c0164MY3jR6 = new C0164MY3jR(c0164MY3jR2.eszJ2B0a() - 3, c0164MY3jR2.aXYSYCVY() - 3);
        C0164MY3jR c0164MY3jR7 = new C0164MY3jR(c0164MY3jR3.eszJ2B0a() + 3, c0164MY3jR3.aXYSYCVY() - 3);
        C0164MY3jR c0164MY3jR8 = new C0164MY3jR(c0164MY3jR4.eszJ2B0a() + 3, c0164MY3jR4.aXYSYCVY() + 3);
        int iDUI84 = dUI84(c0164MY3jR8, c0164MY3jR5);
        return iDUI84 != 0 && dUI84(c0164MY3jR5, c0164MY3jR6) == iDUI84 && dUI84(c0164MY3jR6, c0164MY3jR7) == iDUI84 && dUI84(c0164MY3jR7, c0164MY3jR8) == iDUI84;
    }

    public final NUIvmoc[] osx7Pl0E(C0164MY3jR c0164MY3jR) throws Bv3FS {
        this.ivfTYNl = 1;
        C0164MY3jR c0164MY3jR2 = c0164MY3jR;
        C0164MY3jR c0164MY3jR3 = c0164MY3jR2;
        C0164MY3jR c0164MY3jR4 = c0164MY3jR3;
        boolean z10 = true;
        while (this.ivfTYNl < 9) {
            C0164MY3jR c0164MY3jRZPJpxWz = zPJpxWz(c0164MY3jR, z10, 1, -1);
            C0164MY3jR c0164MY3jRZPJpxWz2 = zPJpxWz(c0164MY3jR2, z10, 1, 1);
            C0164MY3jR c0164MY3jRZPJpxWz3 = zPJpxWz(c0164MY3jR3, z10, -1, 1);
            C0164MY3jR c0164MY3jRZPJpxWz4 = zPJpxWz(c0164MY3jR4, z10, -1, -1);
            if (this.ivfTYNl > 2) {
                double dAXYSYCVY = (aXYSYCVY(c0164MY3jRZPJpxWz4, c0164MY3jRZPJpxWz) * this.ivfTYNl) / (aXYSYCVY(c0164MY3jR4, c0164MY3jR) * (this.ivfTYNl + 2));
                if (dAXYSYCVY < 0.75d || dAXYSYCVY > 1.25d || !mTWLV(c0164MY3jRZPJpxWz, c0164MY3jRZPJpxWz2, c0164MY3jRZPJpxWz3, c0164MY3jRZPJpxWz4)) {
                    break;
                }
            }
            z10 = !z10;
            this.ivfTYNl++;
            c0164MY3jR4 = c0164MY3jRZPJpxWz4;
            c0164MY3jR = c0164MY3jRZPJpxWz;
            c0164MY3jR2 = c0164MY3jRZPJpxWz2;
            c0164MY3jR3 = c0164MY3jRZPJpxWz3;
        }
        int i10 = this.ivfTYNl;
        if (i10 != 5 && i10 != 7) {
            throw Bv3FS.getNotFoundInstance();
        }
        this.aXYSYCVY = i10 == 5;
        NUIvmoc[] nUIvmocArr = {new NUIvmoc(c0164MY3jR.eszJ2B0a() + 0.5f, c0164MY3jR.aXYSYCVY() - 0.5f), new NUIvmoc(c0164MY3jR2.eszJ2B0a() + 0.5f, c0164MY3jR2.aXYSYCVY() + 0.5f), new NUIvmoc(c0164MY3jR3.eszJ2B0a() - 0.5f, c0164MY3jR3.aXYSYCVY() + 0.5f), new NUIvmoc(c0164MY3jR4.eszJ2B0a() - 0.5f, c0164MY3jR4.aXYSYCVY() - 0.5f)};
        int i11 = this.ivfTYNl;
        return zDWsfFRp(nUIvmocArr, (i11 * 2) - 3, i11 * 2);
    }

    public final NUIvmoc[] q1ORKN(NUIvmoc[] nUIvmocArr) {
        return zDWsfFRp(nUIvmocArr, this.ivfTYNl * 2, rjljd6i());
    }

    public final C0164MY3jR qLLw0g() {
        NUIvmoc nUIvmocELbhX59K;
        NUIvmoc nUIvmoc;
        NUIvmoc nUIvmoc2;
        NUIvmoc nUIvmoc3;
        NUIvmoc nUIvmocELbhX59K2;
        NUIvmoc nUIvmocELbhX59K3;
        NUIvmoc nUIvmocELbhX59K4;
        NUIvmoc nUIvmocELbhX59K5;
        try {
            NUIvmoc[] nUIvmocArrELbhX59K = new p124e1.AAnYcst(this.eszJ2B0a).eLbhX59K();
            nUIvmoc2 = nUIvmocArrELbhX59K[0];
            nUIvmoc3 = nUIvmocArrELbhX59K[1];
            nUIvmoc = nUIvmocArrELbhX59K[2];
            nUIvmocELbhX59K = nUIvmocArrELbhX59K[3];
        } catch (Bv3FS unused) {
            int iUYRSwDm = this.eszJ2B0a.uYRSwDm() / 2;
            int iRjljd6i = this.eszJ2B0a.rjljd6i() / 2;
            int i10 = iUYRSwDm + 7;
            int i11 = iRjljd6i - 7;
            NUIvmoc nUIvmocELbhX59K6 = zPJpxWz(new C0164MY3jR(i10, i11), false, 1, -1).eLbhX59K();
            int i12 = iRjljd6i + 7;
            NUIvmoc nUIvmocELbhX59K7 = zPJpxWz(new C0164MY3jR(i10, i12), false, 1, 1).eLbhX59K();
            int i13 = iUYRSwDm - 7;
            NUIvmoc nUIvmocELbhX59K8 = zPJpxWz(new C0164MY3jR(i13, i12), false, -1, 1).eLbhX59K();
            nUIvmocELbhX59K = zPJpxWz(new C0164MY3jR(i13, i11), false, -1, -1).eLbhX59K();
            nUIvmoc = nUIvmocELbhX59K8;
            nUIvmoc2 = nUIvmocELbhX59K6;
            nUIvmoc3 = nUIvmocELbhX59K7;
        }
        int iELbhX59K = p124e1.MY3jR.eLbhX59K((((nUIvmoc2.eLbhX59K() + nUIvmocELbhX59K.eLbhX59K()) + nUIvmoc3.eLbhX59K()) + nUIvmoc.eLbhX59K()) / 4.0f);
        int iELbhX59K2 = p124e1.MY3jR.eLbhX59K((((nUIvmoc2.zDWsfFRp() + nUIvmocELbhX59K.zDWsfFRp()) + nUIvmoc3.zDWsfFRp()) + nUIvmoc.zDWsfFRp()) / 4.0f);
        try {
            NUIvmoc[] nUIvmocArrELbhX59K2 = new p124e1.AAnYcst(this.eszJ2B0a, 15, iELbhX59K, iELbhX59K2).eLbhX59K();
            nUIvmocELbhX59K2 = nUIvmocArrELbhX59K2[0];
            nUIvmocELbhX59K3 = nUIvmocArrELbhX59K2[1];
            nUIvmocELbhX59K4 = nUIvmocArrELbhX59K2[2];
            nUIvmocELbhX59K5 = nUIvmocArrELbhX59K2[3];
        } catch (Bv3FS unused2) {
            int i14 = iELbhX59K + 7;
            int i15 = iELbhX59K2 - 7;
            nUIvmocELbhX59K2 = zPJpxWz(new C0164MY3jR(i14, i15), false, 1, -1).eLbhX59K();
            int i16 = iELbhX59K2 + 7;
            nUIvmocELbhX59K3 = zPJpxWz(new C0164MY3jR(i14, i16), false, 1, 1).eLbhX59K();
            int i17 = iELbhX59K - 7;
            nUIvmocELbhX59K4 = zPJpxWz(new C0164MY3jR(i17, i16), false, -1, 1).eLbhX59K();
            nUIvmocELbhX59K5 = zPJpxWz(new C0164MY3jR(i17, i15), false, -1, -1).eLbhX59K();
        }
        return new C0164MY3jR(p124e1.MY3jR.eLbhX59K((((nUIvmocELbhX59K2.eLbhX59K() + nUIvmocELbhX59K5.eLbhX59K()) + nUIvmocELbhX59K3.eLbhX59K()) + nUIvmocELbhX59K4.eLbhX59K()) / 4.0f), p124e1.MY3jR.eLbhX59K((((nUIvmocELbhX59K2.zDWsfFRp() + nUIvmocELbhX59K5.zDWsfFRp()) + nUIvmocELbhX59K3.zDWsfFRp()) + nUIvmocELbhX59K4.zDWsfFRp()) / 4.0f));
    }

    public final AAnYcst rJCQt16(AAnYcst aAnYcst, NUIvmoc nUIvmoc, NUIvmoc nUIvmoc2, NUIvmoc nUIvmoc3, NUIvmoc nUIvmoc4) {
        HicDZW hicDZWAXYSYCVY = HicDZW.aXYSYCVY();
        int iRjljd6i = rjljd6i();
        float f10 = iRjljd6i / 2.0f;
        int i10 = this.ivfTYNl;
        float f11 = f10 - i10;
        float f12 = f10 + i10;
        return hicDZWAXYSYCVY.eLbhX59K(aAnYcst, iRjljd6i, iRjljd6i, f11, f11, f12, f11, f12, f12, f11, f12, nUIvmoc.eLbhX59K(), nUIvmoc.zDWsfFRp(), nUIvmoc2.eLbhX59K(), nUIvmoc2.zDWsfFRp(), nUIvmoc3.eLbhX59K(), nUIvmoc3.zDWsfFRp(), nUIvmoc4.eLbhX59K(), nUIvmoc4.zDWsfFRp());
    }

    public final int rjljd6i() {
        if (this.aXYSYCVY) {
            return (this.eLbhX59K * 4) + 11;
        }
        int i10 = this.eLbhX59K;
        return i10 <= 4 ? (i10 * 4) + 15 : (i10 * 4) + ((((i10 - 4) / 8) + 1) * 2) + 15;
    }

    public final boolean uYRSwDm(int i10, int i11) {
        return i10 >= 0 && i10 < this.eszJ2B0a.uYRSwDm() && i11 > 0 && i11 < this.eszJ2B0a.rjljd6i();
    }

    public final boolean yxejkub(NUIvmoc nUIvmoc) {
        return uYRSwDm(p124e1.MY3jR.eLbhX59K(nUIvmoc.eLbhX59K()), p124e1.MY3jR.eLbhX59K(nUIvmoc.zDWsfFRp()));
    }

    public final C0164MY3jR zPJpxWz(C0164MY3jR c0164MY3jR, boolean z10, int i10, int i11) {
        int iEszJ2B0a = c0164MY3jR.eszJ2B0a() + i10;
        int iAXYSYCVY = c0164MY3jR.aXYSYCVY();
        while (true) {
            iAXYSYCVY += i11;
            if (!uYRSwDm(iEszJ2B0a, iAXYSYCVY) || this.eszJ2B0a.ivfTYNl(iEszJ2B0a, iAXYSYCVY) != z10) {
                break;
            }
            iEszJ2B0a += i10;
        }
        int i12 = iEszJ2B0a - i10;
        int i13 = iAXYSYCVY - i11;
        while (uYRSwDm(i12, i13) && this.eszJ2B0a.ivfTYNl(i12, i13) == z10) {
            i12 += i10;
        }
        int i14 = i12 - i10;
        while (uYRSwDm(i14, i13) && this.eszJ2B0a.ivfTYNl(i14, i13) == z10) {
            i13 += i11;
        }
        return new C0164MY3jR(i14, i13 - i11);
    }
}
