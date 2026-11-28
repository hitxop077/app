package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class EknO3 extends PwmNtje {
    public static final Logger aXYSYCVY = Logger.getLogger(EknO3.class.getName());
    public static final boolean eLbhX59K = A7mylo.sMxPLer();
    public LQxb1W8 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst extends IOException {
        public AAnYcst() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }

        public AAnYcst(Throwable th2) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th2);
        }

        public AAnYcst(String str, Throwable th2) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: " + str, th2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends EknO3 {
        public final int ivfTYNl;
        public int osx7Pl0E;
        public final byte[] zDWsfFRp;

        public MY3jR(byte[] bArr, int i10, int i11) {
            super();
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            if (((bArr.length - i11) | i11) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), 0, Integer.valueOf(i11)));
            }
            this.zDWsfFRp = bArr;
            this.osx7Pl0E = 0;
            this.ivfTYNl = i11;
        }

        @Override // com.google.android.gms.internal.measurement.EknO3
        public final int aXYSYCVY() {
            return this.ivfTYNl - this.osx7Pl0E;
        }

        @Override // com.google.android.gms.internal.measurement.EknO3
        public final void bsO5Vo(String str) throws AAnYcst {
            int i10 = this.osx7Pl0E;
            try {
                int iK1RnCK1W = EknO3.k1RnCK1W(str.length() * 3);
                int iK1RnCK1W2 = EknO3.k1RnCK1W(str.length());
                if (iK1RnCK1W2 != iK1RnCK1W) {
                    yiLiUsMh(R8q743X.eszJ2B0a(str));
                    this.osx7Pl0E = R8q743X.aXYSYCVY(str, this.zDWsfFRp, this.osx7Pl0E, aXYSYCVY());
                    return;
                }
                int i11 = i10 + iK1RnCK1W2;
                this.osx7Pl0E = i11;
                int iAXYSYCVY = R8q743X.aXYSYCVY(str, this.zDWsfFRp, i11, aXYSYCVY());
                this.osx7Pl0E = i10;
                yiLiUsMh((iAXYSYCVY - i10) - iK1RnCK1W2);
                this.osx7Pl0E = iAXYSYCVY;
            } catch (ZM7caB e10) {
                this.osx7Pl0E = i10;
                sMxPLer(str, e10);
            } catch (IndexOutOfBoundsException e11) {
                throw new AAnYcst(e11);
            }
        }

        @Override // com.google.android.gms.internal.measurement.EknO3
        public final void egsKh(int i10) {
            if (i10 >= 0) {
                yiLiUsMh(i10);
            } else {
                ydGaB1bU(i10);
            }
        }

        @Override // com.google.android.gms.internal.measurement.PwmNtje
        public final void eszJ2B0a(byte[] bArr, int i10, int i11) throws AAnYcst {
            sgCXktTD(bArr, i10, i11);
        }

        @Override // com.google.android.gms.internal.measurement.EknO3
        public final void f4bPf(int i10, int i11) {
            gOqrBax(i10, 0);
            egsKh(i11);
        }

        @Override // com.google.android.gms.internal.measurement.EknO3
        public final void gOqrBax(int i10, int i11) {
            yiLiUsMh((i10 << 3) | i11);
        }

        @Override // com.google.android.gms.internal.measurement.EknO3
        public final void jAM6dcNA(int i10, boolean z10) {
            gOqrBax(i10, 0);
            zPJpxWz(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.android.gms.internal.measurement.EknO3
        public final void mTWLV(int i10, Si68Zh si68Zh, GJMKnq gJMKnq) {
            gOqrBax(i10, 2);
            yiLiUsMh(((PYjlD) si68Zh).ivfTYNl(gJMKnq));
            gJMKnq.zDWsfFRp(si68Zh, this.eszJ2B0a);
        }

        @Override // com.google.android.gms.internal.measurement.EknO3
        public final void myMyVU(int i10, long j10) {
            gOqrBax(i10, 0);
            ydGaB1bU(j10);
        }

        @Override // com.google.android.gms.internal.measurement.EknO3
        public final void n84TFkA9(Si68Zh si68Zh) {
            yiLiUsMh(si68Zh.aXYSYCVY());
            si68Zh.eszJ2B0a(this);
        }

        @Override // com.google.android.gms.internal.measurement.EknO3
        public final void oqgjooY(int i10, int i11) {
            gOqrBax(i10, 0);
            yiLiUsMh(i11);
        }

        @Override // com.google.android.gms.internal.measurement.EknO3
        public final void oyaOvpOs(QYn9P qYn9P) throws IOException {
            yiLiUsMh(qYn9P.zzb());
            qYn9P.zza(this);
        }

        @Override // com.google.android.gms.internal.measurement.EknO3
        public final void q1ORKN(int i10, int i11) {
            gOqrBax(i10, 5);
            qLLw0g(i11);
        }

        @Override // com.google.android.gms.internal.measurement.EknO3
        public final void qLLw0g(int i10) throws AAnYcst {
            try {
                byte[] bArr = this.zDWsfFRp;
                int i11 = this.osx7Pl0E;
                int i12 = i11 + 1;
                this.osx7Pl0E = i12;
                bArr[i11] = (byte) i10;
                int i13 = i11 + 2;
                this.osx7Pl0E = i13;
                bArr[i12] = (byte) (i10 >> 8);
                int i14 = i11 + 3;
                this.osx7Pl0E = i14;
                bArr[i13] = (byte) (i10 >> 16);
                this.osx7Pl0E = i11 + 4;
                bArr[i14] = (byte) (i10 >>> 24);
            } catch (IndexOutOfBoundsException e10) {
                throw new AAnYcst(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.osx7Pl0E), Integer.valueOf(this.ivfTYNl), 1), e10);
            }
        }

        @Override // com.google.android.gms.internal.measurement.EknO3
        public final void rJCQt16(int i10, String str) {
            gOqrBax(i10, 2);
            bsO5Vo(str);
        }

        @Override // com.google.android.gms.internal.measurement.EknO3
        public final void rtsRj(long j10) throws AAnYcst {
            try {
                byte[] bArr = this.zDWsfFRp;
                int i10 = this.osx7Pl0E;
                int i11 = i10 + 1;
                this.osx7Pl0E = i11;
                bArr[i10] = (byte) j10;
                int i12 = i10 + 2;
                this.osx7Pl0E = i12;
                bArr[i11] = (byte) (j10 >> 8);
                int i13 = i10 + 3;
                this.osx7Pl0E = i13;
                bArr[i12] = (byte) (j10 >> 16);
                int i14 = i10 + 4;
                this.osx7Pl0E = i14;
                bArr[i13] = (byte) (j10 >> 24);
                int i15 = i10 + 5;
                this.osx7Pl0E = i15;
                bArr[i14] = (byte) (j10 >> 32);
                int i16 = i10 + 6;
                this.osx7Pl0E = i16;
                bArr[i15] = (byte) (j10 >> 40);
                int i17 = i10 + 7;
                this.osx7Pl0E = i17;
                bArr[i16] = (byte) (j10 >> 48);
                this.osx7Pl0E = i10 + 8;
                bArr[i17] = (byte) (j10 >> 56);
            } catch (IndexOutOfBoundsException e10) {
                throw new AAnYcst(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.osx7Pl0E), Integer.valueOf(this.ivfTYNl), 1), e10);
            }
        }

        public final void sgCXktTD(byte[] bArr, int i10, int i11) throws AAnYcst {
            try {
                System.arraycopy(bArr, i10, this.zDWsfFRp, this.osx7Pl0E, i11);
                this.osx7Pl0E += i11;
            } catch (IndexOutOfBoundsException e10) {
                throw new AAnYcst(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.osx7Pl0E), Integer.valueOf(this.ivfTYNl), Integer.valueOf(i11)), e10);
            }
        }

        @Override // com.google.android.gms.internal.measurement.EknO3
        public final void sgXstV(int i10, QYn9P qYn9P) {
            gOqrBax(1, 3);
            oqgjooY(2, i10);
            uYRSwDm(3, qYn9P);
            gOqrBax(1, 4);
        }

        @Override // com.google.android.gms.internal.measurement.EknO3
        public final void uTIfLNK0(int i10, long j10) {
            gOqrBax(i10, 1);
            rtsRj(j10);
        }

        @Override // com.google.android.gms.internal.measurement.EknO3
        public final void uYRSwDm(int i10, QYn9P qYn9P) {
            gOqrBax(i10, 2);
            oyaOvpOs(qYn9P);
        }

        @Override // com.google.android.gms.internal.measurement.EknO3
        public final void ydGaB1bU(long j10) throws AAnYcst {
            if (EknO3.eLbhX59K && aXYSYCVY() >= 10) {
                while ((j10 & (-128)) != 0) {
                    byte[] bArr = this.zDWsfFRp;
                    int i10 = this.osx7Pl0E;
                    this.osx7Pl0E = i10 + 1;
                    A7mylo.uTIfLNK0(bArr, i10, (byte) (((int) j10) | 128));
                    j10 >>>= 7;
                }
                byte[] bArr2 = this.zDWsfFRp;
                int i11 = this.osx7Pl0E;
                this.osx7Pl0E = i11 + 1;
                A7mylo.uTIfLNK0(bArr2, i11, (byte) j10);
                return;
            }
            while ((j10 & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.zDWsfFRp;
                    int i12 = this.osx7Pl0E;
                    this.osx7Pl0E = i12 + 1;
                    bArr3[i12] = (byte) (((int) j10) | 128);
                    j10 >>>= 7;
                } catch (IndexOutOfBoundsException e10) {
                    throw new AAnYcst(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.osx7Pl0E), Integer.valueOf(this.ivfTYNl), 1), e10);
                }
            }
            byte[] bArr4 = this.zDWsfFRp;
            int i13 = this.osx7Pl0E;
            this.osx7Pl0E = i13 + 1;
            bArr4[i13] = (byte) j10;
        }

        @Override // com.google.android.gms.internal.measurement.EknO3
        public final void yiLiUsMh(int i10) throws AAnYcst {
            while ((i10 & (-128)) != 0) {
                try {
                    byte[] bArr = this.zDWsfFRp;
                    int i11 = this.osx7Pl0E;
                    this.osx7Pl0E = i11 + 1;
                    bArr[i11] = (byte) (i10 | 128);
                    i10 >>>= 7;
                } catch (IndexOutOfBoundsException e10) {
                    throw new AAnYcst(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.osx7Pl0E), Integer.valueOf(this.ivfTYNl), 1), e10);
                }
            }
            byte[] bArr2 = this.zDWsfFRp;
            int i12 = this.osx7Pl0E;
            this.osx7Pl0E = i12 + 1;
            bArr2[i12] = (byte) i10;
        }

        @Override // com.google.android.gms.internal.measurement.EknO3
        public final void yxejkub(int i10, Si68Zh si68Zh) {
            gOqrBax(1, 3);
            oqgjooY(2, i10);
            gOqrBax(3, 2);
            n84TFkA9(si68Zh);
            gOqrBax(1, 4);
        }

        @Override // com.google.android.gms.internal.measurement.EknO3
        public final void zPJpxWz(byte b10) throws AAnYcst {
            try {
                byte[] bArr = this.zDWsfFRp;
                int i10 = this.osx7Pl0E;
                this.osx7Pl0E = i10 + 1;
                bArr[i10] = b10;
            } catch (IndexOutOfBoundsException e10) {
                throw new AAnYcst(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.osx7Pl0E), Integer.valueOf(this.ivfTYNl), 1), e10);
            }
        }
    }

    public static int aB0u11(int i10) {
        return (i10 >> 31) ^ (i10 << 1);
    }

    public static int ajI4U(long j10) {
        return (640 - (Long.numberOfLeadingZeros(j10) * 9)) >>> 6;
    }

    public static int akPTh9t(long j10) {
        return ajI4U(j10);
    }

    public static long asrpyB(long j10) {
        return (j10 >> 63) ^ (j10 << 1);
    }

    public static int ax4dV(int i10, int i11) {
        return k1RnCK1W(i10 << 3) + k1RnCK1W(aB0u11(i11));
    }

    public static int baBvqf(long j10) {
        return 8;
    }

    public static int c1pvtY(int i10, Si68Zh si68Zh, GJMKnq gJMKnq) {
        return (k1RnCK1W(i10 << 3) << 1) + ((PYjlD) si68Zh).ivfTYNl(gJMKnq);
    }

    public static int cn2fu(int i10) {
        return 4;
    }

    public static int dUI84(Si68Zh si68Zh, GJMKnq gJMKnq) {
        int iIvfTYNl = ((PYjlD) si68Zh).ivfTYNl(gJMKnq);
        return k1RnCK1W(iIvfTYNl) + iIvfTYNl;
    }

    public static int dhljW(int i10, int i11) {
        return k1RnCK1W(i10 << 3) + ajI4U(i11);
    }

    public static int e13FQ6(int i10, long j10) {
        return k1RnCK1W(i10 << 3) + ajI4U(j10);
    }

    public static int eImdmIyv(int i10, String str) {
        return k1RnCK1W(i10 << 3) + wtGiK9b(str);
    }

    public static int eLbhX59K(double d10) {
        return 8;
    }

    public static int eTQUrp(QYn9P qYn9P) {
        int iZzb = qYn9P.zzb();
        return k1RnCK1W(iZzb) + iZzb;
    }

    public static int fIz14cTt(int i10, long j10) {
        return k1RnCK1W(i10 << 3) + 8;
    }

    public static int gbFHS2(int i10, long j10) {
        return k1RnCK1W(i10 << 3) + ajI4U(asrpyB(j10));
    }

    public static int hOK23P5(Si68Zh si68Zh) {
        int iAXYSYCVY = si68Zh.aXYSYCVY();
        return k1RnCK1W(iAXYSYCVY) + iAXYSYCVY;
    }

    public static int htsFy(int i10) {
        return 4;
    }

    public static int iQPti(int i10, int i11) {
        return k1RnCK1W(i10 << 3) + 4;
    }

    public static int ivfTYNl(int i10, double d10) {
        return k1RnCK1W(i10 << 3) + 8;
    }

    public static int jNLC3lHE(int i10) {
        return ajI4U(i10);
    }

    public static EknO3 jdF33N(byte[] bArr) {
        return new MY3jR(bArr, 0, bArr.length);
    }

    public static int k1RnCK1W(int i10) {
        return (352 - (Integer.numberOfLeadingZeros(i10) * 9)) >>> 6;
    }

    public static int kOOHmYh(int i10, long j10) {
        return k1RnCK1W(i10 << 3) + ajI4U(j10);
    }

    public static int m7KrVcu(int i10, Si68Zh si68Zh, GJMKnq gJMKnq) {
        return k1RnCK1W(i10 << 3) + dUI84(si68Zh, gJMKnq);
    }

    public static int mK94T(int i10, boolean z10) {
        return k1RnCK1W(i10 << 3) + 1;
    }

    public static int nyeBEo(Si68Zh si68Zh) {
        return si68Zh.aXYSYCVY();
    }

    public static int oFBLnx7(int i10, int i11) {
        return k1RnCK1W(i10 << 3) + 4;
    }

    public static int oZ7qYn(boolean z10) {
        return 1;
    }

    public static int osx7Pl0E(int i10, float f10) {
        return k1RnCK1W(i10 << 3) + 4;
    }

    public static int pIeOLUO0(int i10, int i11) {
        return k1RnCK1W(i10 << 3) + k1RnCK1W(i11);
    }

    public static int pXVfQS(int i10, long j10) {
        return k1RnCK1W(i10 << 3) + 8;
    }

    public static int qCP0O(int i10, int i11) {
        return k1RnCK1W(i10 << 3) + ajI4U(i11);
    }

    public static int rjljd6i(byte[] bArr) {
        int length = bArr.length;
        return k1RnCK1W(length) + length;
    }

    public static int rrOpSI(long j10) {
        return 8;
    }

    public static int sVizei(int i10, QYn9P qYn9P) {
        int iK1RnCK1W = k1RnCK1W(i10 << 3);
        int iZzb = qYn9P.zzb();
        return iK1RnCK1W + k1RnCK1W(iZzb) + iZzb;
    }

    public static int supclA(long j10) {
        return ajI4U(asrpyB(j10));
    }

    public static int wZvYQ(int i10, QYn9P qYn9P) {
        return (k1RnCK1W(8) << 1) + pIeOLUO0(2, i10) + sVizei(3, qYn9P);
    }

    public static int wtGiK9b(String str) {
        int length;
        try {
            length = R8q743X.eszJ2B0a(str);
        } catch (ZM7caB unused) {
            length = str.getBytes(X7A0Z9c.eszJ2B0a).length;
        }
        return k1RnCK1W(length) + length;
    }

    public static int yRhi0ouT(int i10) {
        return k1RnCK1W(aB0u11(i10));
    }

    public static int zDWsfFRp(float f10) {
        return 4;
    }

    public static int zgyCN88q(int i10) {
        return k1RnCK1W(i10 << 3);
    }

    public static int zlPyDfl(int i10) {
        return ajI4U(i10);
    }

    public final void aNB31q(boolean z10) {
        zPJpxWz(z10 ? (byte) 1 : (byte) 0);
    }

    public abstract int aXYSYCVY();

    public abstract void bsO5Vo(String str);

    public final void cNOKsX(int i10) {
        yiLiUsMh(aB0u11(i10));
    }

    public final void ceTXybVl(int i10, double d10) {
        uTIfLNK0(i10, Double.doubleToRawLongBits(d10));
    }

    public final void d3penA(int i10, float f10) {
        q1ORKN(i10, Float.floatToRawIntBits(f10));
    }

    public abstract void egsKh(int i10);

    public abstract void f4bPf(int i10, int i11);

    public final void fk0tr(double d10) {
        rtsRj(Double.doubleToRawLongBits(d10));
    }

    public final void gA0EO() {
        if (aXYSYCVY() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    public abstract void gOqrBax(int i10, int i11);

    public abstract void jAM6dcNA(int i10, boolean z10);

    public abstract void mTWLV(int i10, Si68Zh si68Zh, GJMKnq gJMKnq);

    public abstract void myMyVU(int i10, long j10);

    public abstract void n84TFkA9(Si68Zh si68Zh);

    public abstract void oqgjooY(int i10, int i11);

    public abstract void oyaOvpOs(QYn9P qYn9P);

    public final void pGHyP(long j10) {
        ydGaB1bU(asrpyB(j10));
    }

    public abstract void q1ORKN(int i10, int i11);

    public abstract void qLLw0g(int i10);

    public final void rCZ0V(int i10, long j10) {
        myMyVU(i10, asrpyB(j10));
    }

    public abstract void rJCQt16(int i10, String str);

    public abstract void rtsRj(long j10);

    public final void sMxPLer(String str, ZM7caB zM7caB) throws AAnYcst {
        aXYSYCVY.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) zM7caB);
        byte[] bytes = str.getBytes(X7A0Z9c.eszJ2B0a);
        try {
            yiLiUsMh(bytes.length);
            eszJ2B0a(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e10) {
            throw new AAnYcst(e10);
        }
    }

    public abstract void sgXstV(int i10, QYn9P qYn9P);

    public final void u4hrVG5i(int i10, int i11) {
        oqgjooY(i10, aB0u11(i11));
    }

    public abstract void uTIfLNK0(int i10, long j10);

    public abstract void uYRSwDm(int i10, QYn9P qYn9P);

    public abstract void ydGaB1bU(long j10);

    public abstract void yiLiUsMh(int i10);

    public abstract void yxejkub(int i10, Si68Zh si68Zh);

    public final void z3luKc(float f10) {
        qLLw0g(Float.floatToRawIntBits(f10));
    }

    public abstract void zPJpxWz(byte b10);

    public EknO3() {
    }
}
