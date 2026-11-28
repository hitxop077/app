package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class Bv3FS extends GU39Hcg {
    public static final Logger eLbhX59K = Logger.getLogger(Bv3FS.class.getName());
    public static final boolean zDWsfFRp = AjKBk.z3luKc();
    public boolean aXYSYCVY;
    public VVpVRy eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst extends Bv3FS {
        public final int dUI84;
        public final byte[] ivfTYNl;
        public int oZ7qYn;
        public final int osx7Pl0E;

        public AAnYcst(byte[] bArr, int i10, int i11) {
            super();
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            int i12 = i10 + i11;
            if ((i10 | i11 | (bArr.length - i12)) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i10), Integer.valueOf(i11)));
            }
            this.ivfTYNl = bArr;
            this.osx7Pl0E = i10;
            this.oZ7qYn = i10;
            this.dUI84 = i12;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Bv3FS, com.google.crypto.tink.shaded.protobuf.GU39Hcg
        public final void aXYSYCVY(byte[] bArr, int i10, int i11) throws RFQ3AA8 {
            cSo0B(bArr, i10, i11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Bv3FS
        public final void asrpyB(int i10, HicDZW hicDZW) throws IOException {
            oG3PNj(1, 3);
            gGesuy64(2, i10);
            oqgjooY(3, hicDZW);
            oG3PNj(1, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Bv3FS
        public final void ax4dV(int i10, QLaNltKD qLaNltKD) throws RFQ3AA8 {
            oG3PNj(1, 3);
            gGesuy64(2, i10);
            oZuW0(3, qLaNltKD);
            oG3PNj(1, 4);
        }

        public final void bJd1xA(HicDZW hicDZW) throws IOException {
            jwHWK(hicDZW.size());
            hicDZW.writeTo(this);
        }

        public final void cSo0B(byte[] bArr, int i10, int i11) throws RFQ3AA8 {
            try {
                System.arraycopy(bArr, i10, this.ivfTYNl, this.oZ7qYn, i11);
                this.oZ7qYn += i11;
            } catch (IndexOutOfBoundsException e10) {
                throw new RFQ3AA8(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.oZ7qYn), Integer.valueOf(this.dUI84), Integer.valueOf(i11)), e10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GU39Hcg
        public final void eszJ2B0a(ByteBuffer byteBuffer) throws RFQ3AA8 {
            o2Yc6s8(byteBuffer);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Bv3FS
        public final void gGesuy64(int i10, int i11) throws RFQ3AA8 {
            oG3PNj(i10, 0);
            jwHWK(i11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Bv3FS
        public final void gbFHS2(int i10, long j10) throws RFQ3AA8 {
            oG3PNj(i10, 1);
            supclA(j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Bv3FS
        public final void iQPti(int i10) throws RFQ3AA8 {
            if (i10 >= 0) {
                jwHWK(i10);
            } else {
                pfHToxF(i10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Bv3FS
        public final int jNLC3lHE() {
            return this.dUI84 - this.oZ7qYn;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Bv3FS
        public final void jwHWK(int i10) throws RFQ3AA8 {
            if (!Bv3FS.zDWsfFRp || LNd998w.eLbhX59K() || jNLC3lHE() < 5) {
                while ((i10 & (-128)) != 0) {
                    try {
                        byte[] bArr = this.ivfTYNl;
                        int i11 = this.oZ7qYn;
                        this.oZ7qYn = i11 + 1;
                        bArr[i11] = (byte) ((i10 & 127) | 128);
                        i10 >>>= 7;
                    } catch (IndexOutOfBoundsException e10) {
                        throw new RFQ3AA8(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.oZ7qYn), Integer.valueOf(this.dUI84), 1), e10);
                    }
                }
                byte[] bArr2 = this.ivfTYNl;
                int i12 = this.oZ7qYn;
                this.oZ7qYn = i12 + 1;
                bArr2[i12] = (byte) i10;
                return;
            }
            if ((i10 & (-128)) == 0) {
                byte[] bArr3 = this.ivfTYNl;
                int i13 = this.oZ7qYn;
                this.oZ7qYn = i13 + 1;
                AjKBk.sgXstV(bArr3, i13, (byte) i10);
                return;
            }
            byte[] bArr4 = this.ivfTYNl;
            int i14 = this.oZ7qYn;
            this.oZ7qYn = i14 + 1;
            AjKBk.sgXstV(bArr4, i14, (byte) (i10 | 128));
            int i15 = i10 >>> 7;
            if ((i15 & (-128)) == 0) {
                byte[] bArr5 = this.ivfTYNl;
                int i16 = this.oZ7qYn;
                this.oZ7qYn = i16 + 1;
                AjKBk.sgXstV(bArr5, i16, (byte) i15);
                return;
            }
            byte[] bArr6 = this.ivfTYNl;
            int i17 = this.oZ7qYn;
            this.oZ7qYn = i17 + 1;
            AjKBk.sgXstV(bArr6, i17, (byte) (i15 | 128));
            int i18 = i10 >>> 14;
            if ((i18 & (-128)) == 0) {
                byte[] bArr7 = this.ivfTYNl;
                int i19 = this.oZ7qYn;
                this.oZ7qYn = i19 + 1;
                AjKBk.sgXstV(bArr7, i19, (byte) i18);
                return;
            }
            byte[] bArr8 = this.ivfTYNl;
            int i20 = this.oZ7qYn;
            this.oZ7qYn = i20 + 1;
            AjKBk.sgXstV(bArr8, i20, (byte) (i18 | 128));
            int i21 = i10 >>> 21;
            if ((i21 & (-128)) == 0) {
                byte[] bArr9 = this.ivfTYNl;
                int i22 = this.oZ7qYn;
                this.oZ7qYn = i22 + 1;
                AjKBk.sgXstV(bArr9, i22, (byte) i21);
                return;
            }
            byte[] bArr10 = this.ivfTYNl;
            int i23 = this.oZ7qYn;
            this.oZ7qYn = i23 + 1;
            AjKBk.sgXstV(bArr10, i23, (byte) (i21 | 128));
            byte[] bArr11 = this.ivfTYNl;
            int i24 = this.oZ7qYn;
            this.oZ7qYn = i24 + 1;
            AjKBk.sgXstV(bArr11, i24, (byte) (i10 >>> 28));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Bv3FS
        public final void kOOHmYh(byte b10) throws RFQ3AA8 {
            try {
                byte[] bArr = this.ivfTYNl;
                int i10 = this.oZ7qYn;
                this.oZ7qYn = i10 + 1;
                bArr[i10] = b10;
            } catch (IndexOutOfBoundsException e10) {
                throw new RFQ3AA8(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.oZ7qYn), Integer.valueOf(this.dUI84), 1), e10);
            }
        }

        public final void o2Yc6s8(ByteBuffer byteBuffer) throws RFQ3AA8 {
            int iRemaining = byteBuffer.remaining();
            try {
                byteBuffer.get(this.ivfTYNl, this.oZ7qYn, iRemaining);
                this.oZ7qYn += iRemaining;
            } catch (IndexOutOfBoundsException e10) {
                throw new RFQ3AA8(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.oZ7qYn), Integer.valueOf(this.dUI84), Integer.valueOf(iRemaining)), e10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Bv3FS
        public final void oFBLnx7(int i10) throws RFQ3AA8 {
            try {
                byte[] bArr = this.ivfTYNl;
                int i11 = this.oZ7qYn;
                int i12 = i11 + 1;
                this.oZ7qYn = i12;
                bArr[i11] = (byte) (i10 & 255);
                int i13 = i11 + 2;
                this.oZ7qYn = i13;
                bArr[i12] = (byte) ((i10 >> 8) & 255);
                int i14 = i11 + 3;
                this.oZ7qYn = i14;
                bArr[i13] = (byte) ((i10 >> 16) & 255);
                this.oZ7qYn = i11 + 4;
                bArr[i14] = (byte) ((i10 >> 24) & 255);
            } catch (IndexOutOfBoundsException e10) {
                throw new RFQ3AA8(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.oZ7qYn), Integer.valueOf(this.dUI84), 1), e10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Bv3FS
        public final void oG3PNj(int i10, int i11) throws RFQ3AA8 {
            jwHWK(ZIAa4n.eLbhX59K(i10, i11));
        }

        public final void oZuW0(int i10, QLaNltKD qLaNltKD) throws RFQ3AA8 {
            oG3PNj(i10, 2);
            rD35B(qLaNltKD);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Bv3FS
        public final void oqgjooY(int i10, HicDZW hicDZW) throws IOException {
            oG3PNj(i10, 2);
            bJd1xA(hicDZW);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Bv3FS
        public final void pfHToxF(long j10) throws RFQ3AA8 {
            if (Bv3FS.zDWsfFRp && jNLC3lHE() >= 10) {
                while ((j10 & (-128)) != 0) {
                    byte[] bArr = this.ivfTYNl;
                    int i10 = this.oZ7qYn;
                    this.oZ7qYn = i10 + 1;
                    AjKBk.sgXstV(bArr, i10, (byte) ((((int) j10) & 127) | 128));
                    j10 >>>= 7;
                }
                byte[] bArr2 = this.ivfTYNl;
                int i11 = this.oZ7qYn;
                this.oZ7qYn = i11 + 1;
                AjKBk.sgXstV(bArr2, i11, (byte) j10);
                return;
            }
            while ((j10 & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.ivfTYNl;
                    int i12 = this.oZ7qYn;
                    this.oZ7qYn = i12 + 1;
                    bArr3[i12] = (byte) ((((int) j10) & 127) | 128);
                    j10 >>>= 7;
                } catch (IndexOutOfBoundsException e10) {
                    throw new RFQ3AA8(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.oZ7qYn), Integer.valueOf(this.dUI84), 1), e10);
                }
            }
            byte[] bArr4 = this.ivfTYNl;
            int i13 = this.oZ7qYn;
            this.oZ7qYn = i13 + 1;
            bArr4[i13] = (byte) j10;
        }

        public final void pwNLHN6(String str) throws RFQ3AA8 {
            int i10 = this.oZ7qYn;
            try {
                int iANB31q = Bv3FS.aNB31q(str.length() * 3);
                int iANB31q2 = Bv3FS.aNB31q(str.length());
                if (iANB31q2 != iANB31q) {
                    jwHWK(Wg91SLQ.zPJpxWz(str));
                    this.oZ7qYn = Wg91SLQ.rjljd6i(str, this.ivfTYNl, this.oZ7qYn, jNLC3lHE());
                    return;
                }
                int i11 = i10 + iANB31q2;
                this.oZ7qYn = i11;
                int iRjljd6i = Wg91SLQ.rjljd6i(str, this.ivfTYNl, i11, jNLC3lHE());
                this.oZ7qYn = i10;
                jwHWK((iRjljd6i - i10) - iANB31q2);
                this.oZ7qYn = iRjljd6i;
            } catch (Wg91SLQ.LNd998w e10) {
                this.oZ7qYn = i10;
                hOK23P5(str, e10);
            } catch (IndexOutOfBoundsException e11) {
                throw new RFQ3AA8(e11);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Bv3FS
        public final void r5PETn(int i10, long j10) throws RFQ3AA8 {
            oG3PNj(i10, 0);
            pfHToxF(j10);
        }

        public final void rD35B(QLaNltKD qLaNltKD) throws RFQ3AA8 {
            jwHWK(qLaNltKD.aXYSYCVY());
            qLaNltKD.oZ7qYn(this);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Bv3FS
        public final void rE2D9ww(int i10, String str) throws RFQ3AA8 {
            oG3PNj(i10, 2);
            pwNLHN6(str);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Bv3FS
        public final void supclA(long j10) throws RFQ3AA8 {
            try {
                byte[] bArr = this.ivfTYNl;
                int i10 = this.oZ7qYn;
                int i11 = i10 + 1;
                this.oZ7qYn = i11;
                bArr[i10] = (byte) (((int) j10) & 255);
                int i12 = i10 + 2;
                this.oZ7qYn = i12;
                bArr[i11] = (byte) (((int) (j10 >> 8)) & 255);
                int i13 = i10 + 3;
                this.oZ7qYn = i13;
                bArr[i12] = (byte) (((int) (j10 >> 16)) & 255);
                int i14 = i10 + 4;
                this.oZ7qYn = i14;
                bArr[i13] = (byte) (((int) (j10 >> 24)) & 255);
                int i15 = i10 + 5;
                this.oZ7qYn = i15;
                bArr[i14] = (byte) (((int) (j10 >> 32)) & 255);
                int i16 = i10 + 6;
                this.oZ7qYn = i16;
                bArr[i15] = (byte) (((int) (j10 >> 40)) & 255);
                int i17 = i10 + 7;
                this.oZ7qYn = i17;
                bArr[i16] = (byte) (((int) (j10 >> 48)) & 255);
                this.oZ7qYn = i10 + 8;
                bArr[i17] = (byte) (((int) (j10 >> 56)) & 255);
            } catch (IndexOutOfBoundsException e10) {
                throw new RFQ3AA8(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.oZ7qYn), Integer.valueOf(this.dUI84), 1), e10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Bv3FS
        public final void wZvYQ(int i10, boolean z10) throws RFQ3AA8 {
            oG3PNj(i10, 0);
            kOOHmYh(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Bv3FS
        public final void yRhi0ouT(int i10, int i11) throws RFQ3AA8 {
            oG3PNj(i10, 0);
            iQPti(i11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Bv3FS
        public final void zgyCN88q(int i10, QLaNltKD qLaNltKD, CuakH3s9 cuakH3s9) throws RFQ3AA8 {
            oG3PNj(i10, 2);
            jwHWK(((com.google.crypto.tink.shaded.protobuf.MY3jR) qLaNltKD).rjljd6i(cuakH3s9));
            cuakH3s9.zPJpxWz(qLaNltKD, this.eszJ2B0a);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Bv3FS
        public final void zlPyDfl(int i10, int i11) throws RFQ3AA8 {
            oG3PNj(i10, 5);
            oFBLnx7(i11);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 extends IOException {
        private static final String MESSAGE = "CodedOutputStream was writing to a flat byte array and ran out of space.";
        private static final long serialVersionUID = -6947486886997889499L;

        public RFQ3AA8() {
            super(MESSAGE);
        }

        public RFQ3AA8(String str) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: " + str);
        }

        public RFQ3AA8(Throwable th2) {
            super(MESSAGE, th2);
        }

        public RFQ3AA8(String str, Throwable th2) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: " + str, th2);
        }
    }

    public static int aNB31q(int i10) {
        if ((i10 & (-128)) == 0) {
            return 1;
        }
        if ((i10 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i10) == 0) {
            return 3;
        }
        return (i10 & (-268435456)) == 0 ? 4 : 5;
    }

    public static int bsO5Vo(int i10) {
        if (i10 >= 0) {
            return aNB31q(i10);
        }
        return 10;
    }

    public static Bv3FS bzHsCEa(byte[] bArr, int i10, int i11) {
        return new AAnYcst(bArr, i10, i11);
    }

    public static int c1pvtY(long j10) {
        return sVizei(j10);
    }

    public static int ceTXybVl(int i10, long j10) {
        return sgXstV(i10) + d3penA(j10);
    }

    public static int d3penA(long j10) {
        return sVizei(rrOpSI(j10));
    }

    public static int dUI84(int i10, HicDZW hicDZW) {
        return sgXstV(i10) + oZ7qYn(hicDZW);
    }

    public static int eImdmIyv(int i10) {
        return aNB31q(i10) + i10;
    }

    public static int eTQUrp(QLaNltKD qLaNltKD, CuakH3s9 cuakH3s9) {
        return eImdmIyv(((com.google.crypto.tink.shaded.protobuf.MY3jR) qLaNltKD).rjljd6i(cuakH3s9));
    }

    public static int egsKh(int i10) {
        return aNB31q(m7KrVcu(i10));
    }

    public static int f4bPf(int i10, String str) {
        return sgXstV(i10) + myMyVU(str);
    }

    public static int fIz14cTt(int i10, long j10) {
        return sgXstV(i10) + sVizei(j10);
    }

    public static int fk0tr(long j10) {
        return 8;
    }

    public static int gA0EO(int i10, long j10) {
        return sgXstV(i10) + fk0tr(j10);
    }

    public static Bv3FS gOqrBax(byte[] bArr) {
        return bzHsCEa(bArr, 0, bArr.length);
    }

    public static int ivfTYNl(int i10, boolean z10) {
        return sgXstV(i10) + osx7Pl0E(z10);
    }

    public static int jAM6dcNA(float f10) {
        return 4;
    }

    public static int jdF33N(int i10) {
        return 4;
    }

    public static int m7KrVcu(int i10) {
        return (i10 >> 31) ^ (i10 << 1);
    }

    public static int mK94T(int i10, QLaNltKD qLaNltKD, CuakH3s9 cuakH3s9) {
        return sgXstV(i10) + eTQUrp(qLaNltKD, cuakH3s9);
    }

    public static int mTWLV(long j10) {
        return 8;
    }

    public static int myMyVU(String str) {
        int length;
        try {
            length = Wg91SLQ.zPJpxWz(str);
        } catch (Wg91SLQ.LNd998w unused) {
            length = str.getBytes(IMpOqqn.eszJ2B0a).length;
        }
        return eImdmIyv(length);
    }

    public static int n84TFkA9(int i10, int i11) {
        return sgXstV(i10) + bsO5Vo(i11);
    }

    public static int nyeBEo(int i10, HicDZW hicDZW) {
        return (sgXstV(1) * 2) + ydGaB1bU(2, i10) + dUI84(3, hicDZW);
    }

    public static int oZ7qYn(HicDZW hicDZW) {
        return eImdmIyv(hicDZW.size());
    }

    public static int osx7Pl0E(boolean z10) {
        return 1;
    }

    public static int oyaOvpOs(QLaNltKD qLaNltKD, CuakH3s9 cuakH3s9) {
        return ((com.google.crypto.tink.shaded.protobuf.MY3jR) qLaNltKD).rjljd6i(cuakH3s9);
    }

    public static int q1ORKN(int i10) {
        return bsO5Vo(i10);
    }

    public static int qLLw0g(int i10, int i11) {
        return sgXstV(i10) + q1ORKN(i11);
    }

    public static int rJCQt16(int i10, float f10) {
        return sgXstV(i10) + jAM6dcNA(f10);
    }

    public static int rjljd6i(int i10, double d10) {
        return sgXstV(i10) + zPJpxWz(d10);
    }

    public static long rrOpSI(long j10) {
        return (j10 >> 63) ^ (j10 << 1);
    }

    public static int rtsRj(int i10, QLaNltKD qLaNltKD, CuakH3s9 cuakH3s9) {
        return (sgXstV(i10) * 2) + oyaOvpOs(qLaNltKD, cuakH3s9);
    }

    public static int sMxPLer(int i10, long j10) {
        return sgXstV(i10) + c1pvtY(j10);
    }

    public static int sVizei(long j10) {
        int i10;
        if (((-128) & j10) == 0) {
            return 1;
        }
        if (j10 < 0) {
            return 10;
        }
        if (((-34359738368L) & j10) != 0) {
            j10 >>>= 28;
            i10 = 6;
        } else {
            i10 = 2;
        }
        if (((-2097152) & j10) != 0) {
            i10 += 2;
            j10 >>>= 14;
        }
        return (j10 & (-16384)) != 0 ? i10 + 1 : i10;
    }

    public static int sgXstV(int i10) {
        return aNB31q(ZIAa4n.eLbhX59K(i10, 0));
    }

    public static int uTIfLNK0(int i10, int i11) {
        return sgXstV(i10) + uYRSwDm(i11);
    }

    public static int uYRSwDm(int i10) {
        return 4;
    }

    public static int wtGiK9b(int i10, int i11) {
        return sgXstV(i10) + jdF33N(i11);
    }

    public static int ydGaB1bU(int i10, int i11) {
        return sgXstV(i10) + aNB31q(i11);
    }

    public static int yxejkub(int i10, long j10) {
        return sgXstV(i10) + mTWLV(j10);
    }

    public static int z3luKc(int i10, int i11) {
        return sgXstV(i10) + egsKh(i11);
    }

    public static int zPJpxWz(double d10) {
        return 8;
    }

    public final void aB0u11(int i10, int i11) {
        gGesuy64(i10, m7KrVcu(i11));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GU39Hcg
    public abstract void aXYSYCVY(byte[] bArr, int i10, int i11);

    public final void ajI4U(QLaNltKD qLaNltKD, CuakH3s9 cuakH3s9) {
        cuakH3s9.zPJpxWz(qLaNltKD, this.eszJ2B0a);
    }

    public final void akPTh9t(boolean z10) {
        kOOHmYh(z10 ? (byte) 1 : (byte) 0);
    }

    public abstract void asrpyB(int i10, HicDZW hicDZW);

    public abstract void ax4dV(int i10, QLaNltKD qLaNltKD);

    public final void baBvqf(int i10) {
        iQPti(i10);
    }

    public final void cNOKsX(int i10, long j10) {
        gbFHS2(i10, j10);
    }

    public final void cn2fu(int i10, float f10) {
        zlPyDfl(i10, Float.floatToRawIntBits(f10));
    }

    public final void dhljW(double d10) {
        supclA(Double.doubleToRawLongBits(d10));
    }

    public final void e13FQ6(int i10, QLaNltKD qLaNltKD, CuakH3s9 cuakH3s9) {
        oG3PNj(i10, 3);
        ajI4U(qLaNltKD, cuakH3s9);
        oG3PNj(i10, 4);
    }

    public abstract void gGesuy64(int i10, int i11);

    public abstract void gbFHS2(int i10, long j10);

    public final void hOK23P5(String str, Wg91SLQ.LNd998w lNd998w) throws RFQ3AA8 {
        eLbhX59K.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) lNd998w);
        byte[] bytes = str.getBytes(IMpOqqn.eszJ2B0a);
        try {
            jwHWK(bytes.length);
            aXYSYCVY(bytes, 0, bytes.length);
        } catch (RFQ3AA8 e10) {
            throw e10;
        } catch (IndexOutOfBoundsException e11) {
            throw new RFQ3AA8(e11);
        }
    }

    public final void htsFy(int i10, double d10) {
        gbFHS2(i10, Double.doubleToRawLongBits(d10));
    }

    public abstract void iQPti(int i10);

    public abstract int jNLC3lHE();

    public abstract void jwHWK(int i10);

    public final void k1RnCK1W(int i10, int i11) {
        zlPyDfl(i10, i11);
    }

    public abstract void kOOHmYh(byte b10);

    public final void nZaGFW(long j10) {
        pfHToxF(rrOpSI(j10));
    }

    public abstract void oFBLnx7(int i10);

    public abstract void oG3PNj(int i10, int i11);

    public abstract void oqgjooY(int i10, HicDZW hicDZW);

    public final void pGHyP(long j10) {
        pfHToxF(j10);
    }

    public final void pIeOLUO0(int i10) {
        oFBLnx7(i10);
    }

    public final void pXVfQS(int i10, int i11) {
        yRhi0ouT(i10, i11);
    }

    public abstract void pfHToxF(long j10);

    public final void pv6OM(int i10, long j10) {
        r5PETn(i10, rrOpSI(j10));
    }

    public final void qCP0O(float f10) {
        oFBLnx7(Float.floatToRawIntBits(f10));
    }

    public abstract void r5PETn(int i10, long j10);

    public final void rCZ0V(int i10, long j10) {
        r5PETn(i10, j10);
    }

    public abstract void rE2D9ww(int i10, String str);

    public final void sgCXktTD(int i10) {
        jwHWK(m7KrVcu(i10));
    }

    public abstract void supclA(long j10);

    public final void u4hrVG5i(long j10) {
        supclA(j10);
    }

    public abstract void wZvYQ(int i10, boolean z10);

    public abstract void yRhi0ouT(int i10, int i11);

    public boolean yiLiUsMh() {
        return this.aXYSYCVY;
    }

    public final void zDWsfFRp() {
        if (jNLC3lHE() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    public abstract void zgyCN88q(int i10, QLaNltKD qLaNltKD, CuakH3s9 cuakH3s9);

    public abstract void zlPyDfl(int i10, int i11);

    public Bv3FS() {
    }
}
