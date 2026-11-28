package com.google.protobuf;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Lx1jI extends W7Cnq5 {
    public static final Logger eLbhX59K = Logger.getLogger(Lx1jI.class.getName());
    public static final boolean zDWsfFRp = Ctz0A.ceTXybVl();
    public boolean aXYSYCVY;
    public Bv3FS eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst extends Lx1jI {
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

        @Override // com.google.protobuf.Lx1jI, com.google.protobuf.W7Cnq5
        public final void aXYSYCVY(byte[] bArr, int i10, int i11) throws RFQ3AA8 {
            elpzZmY(bArr, i10, i11);
        }

        @Override // com.google.protobuf.Lx1jI
        public final void ajI4U(int i10) throws RFQ3AA8 {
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

        @Override // com.google.protobuf.Lx1jI
        public final int akPTh9t() {
            return this.dUI84 - this.oZ7qYn;
        }

        @Override // com.google.protobuf.Lx1jI
        public final void baBvqf(byte[] bArr, int i10, int i11) throws RFQ3AA8 {
            xAepMXB(i11);
            elpzZmY(bArr, i10, i11);
        }

        @Override // com.google.protobuf.Lx1jI
        public final void cNOKsX(int i10) throws RFQ3AA8 {
            if (i10 >= 0) {
                xAepMXB(i10);
            } else {
                sxIF4R1(i10);
            }
        }

        @Override // com.google.protobuf.Lx1jI
        public final void e13FQ6(int i10, int i11) throws RFQ3AA8 {
            pwNLHN6(i10, 5);
            ajI4U(i11);
        }

        public final void elpzZmY(byte[] bArr, int i10, int i11) throws RFQ3AA8 {
            try {
                System.arraycopy(bArr, i10, this.ivfTYNl, this.oZ7qYn, i11);
                this.oZ7qYn += i11;
            } catch (IndexOutOfBoundsException e10) {
                throw new RFQ3AA8(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.oZ7qYn), Integer.valueOf(this.dUI84), Integer.valueOf(i11)), e10);
            }
        }

        @Override // com.google.protobuf.W7Cnq5
        public final void eszJ2B0a(ByteBuffer byteBuffer) throws RFQ3AA8 {
            hFmLjv(byteBuffer);
        }

        @Override // com.google.protobuf.Lx1jI
        public final void h50zL1N(int i10, int i11) throws RFQ3AA8 {
            pwNLHN6(i10, 0);
            xAepMXB(i11);
        }

        public final void hFmLjv(ByteBuffer byteBuffer) throws RFQ3AA8 {
            int iRemaining = byteBuffer.remaining();
            try {
                byteBuffer.get(this.ivfTYNl, this.oZ7qYn, iRemaining);
                this.oZ7qYn += iRemaining;
            } catch (IndexOutOfBoundsException e10) {
                throw new RFQ3AA8(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.oZ7qYn), Integer.valueOf(this.dUI84), Integer.valueOf(iRemaining)), e10);
            }
        }

        @Override // com.google.protobuf.Lx1jI
        public final void htsFy(int i10, boolean z10) throws RFQ3AA8 {
            pwNLHN6(i10, 0);
            oqgjooY(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.protobuf.Lx1jI
        public final void iQPti(long j10) throws RFQ3AA8 {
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

        @Override // com.google.protobuf.Lx1jI
        public final void nZaGFW(int i10, BgOcqi bgOcqi) throws RFQ3AA8 {
            pwNLHN6(1, 3);
            h50zL1N(2, i10);
            rxiMtKDl(3, bgOcqi);
            pwNLHN6(1, 4);
        }

        @Override // com.google.protobuf.Lx1jI
        public final void oFBLnx7(GU39Hcg gU39Hcg) throws IOException {
            xAepMXB(gU39Hcg.size());
            gU39Hcg.writeTo(this);
        }

        @Override // com.google.protobuf.Lx1jI
        public final void oZuW0(int i10, String str) throws RFQ3AA8 {
            pwNLHN6(i10, 2);
            rD35B(str);
        }

        @Override // com.google.protobuf.Lx1jI
        public final void oqgjooY(byte b10) throws RFQ3AA8 {
            try {
                byte[] bArr = this.ivfTYNl;
                int i10 = this.oZ7qYn;
                this.oZ7qYn = i10 + 1;
                bArr[i10] = b10;
            } catch (IndexOutOfBoundsException e10) {
                throw new RFQ3AA8(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.oZ7qYn), Integer.valueOf(this.dUI84), 1), e10);
            }
        }

        @Override // com.google.protobuf.Lx1jI
        public final void pIeOLUO0(int i10, int i11) throws RFQ3AA8 {
            pwNLHN6(i10, 0);
            cNOKsX(i11);
        }

        @Override // com.google.protobuf.Lx1jI
        public final void pv6OM(BgOcqi bgOcqi) throws RFQ3AA8 {
            xAepMXB(bgOcqi.aXYSYCVY());
            bgOcqi.ivfTYNl(this);
        }

        @Override // com.google.protobuf.Lx1jI
        public final void pwNLHN6(int i10, int i11) throws RFQ3AA8 {
            xAepMXB(MCUSO.eLbhX59K(i10, i11));
        }

        @Override // com.google.protobuf.Lx1jI
        public final void rD35B(String str) throws RFQ3AA8 {
            int i10 = this.oZ7qYn;
            try {
                int iM7KrVcu = Lx1jI.m7KrVcu(str.length() * 3);
                int iM7KrVcu2 = Lx1jI.m7KrVcu(str.length());
                if (iM7KrVcu2 != iM7KrVcu) {
                    xAepMXB(OhhnIqrf.zPJpxWz(str));
                    this.oZ7qYn = OhhnIqrf.rjljd6i(str, this.ivfTYNl, this.oZ7qYn, akPTh9t());
                    return;
                }
                int i11 = i10 + iM7KrVcu2;
                this.oZ7qYn = i11;
                int iRjljd6i = OhhnIqrf.rjljd6i(str, this.ivfTYNl, i11, akPTh9t());
                this.oZ7qYn = i10;
                xAepMXB((iRjljd6i - i10) - iM7KrVcu2);
                this.oZ7qYn = iRjljd6i;
            } catch (OhhnIqrf.LNd998w e10) {
                this.oZ7qYn = i10;
                bzHsCEa(str, e10);
            } catch (IndexOutOfBoundsException e11) {
                throw new RFQ3AA8(e11);
            }
        }

        @Override // com.google.protobuf.Lx1jI
        public final void rE2D9ww(int i10, GU39Hcg gU39Hcg) throws IOException {
            pwNLHN6(1, 3);
            h50zL1N(2, i10);
            zlPyDfl(3, gU39Hcg);
            pwNLHN6(1, 4);
        }

        public final void rxiMtKDl(int i10, BgOcqi bgOcqi) throws RFQ3AA8 {
            pwNLHN6(i10, 2);
            pv6OM(bgOcqi);
        }

        @Override // com.google.protobuf.Lx1jI
        public final void sgCXktTD(int i10, BgOcqi bgOcqi, KpPYc30 kpPYc30) throws RFQ3AA8 {
            pwNLHN6(i10, 2);
            xAepMXB(((com.google.protobuf.MY3jR) bgOcqi).qLLw0g(kpPYc30));
            kpPYc30.oZ7qYn(bgOcqi, this.eszJ2B0a);
        }

        @Override // com.google.protobuf.Lx1jI
        public final void sxIF4R1(long j10) throws RFQ3AA8 {
            if (Lx1jI.zDWsfFRp && akPTh9t() >= 10) {
                while ((j10 & (-128)) != 0) {
                    byte[] bArr = this.ivfTYNl;
                    int i10 = this.oZ7qYn;
                    this.oZ7qYn = i10 + 1;
                    Ctz0A.fIz14cTt(bArr, i10, (byte) ((((int) j10) & 127) | 128));
                    j10 >>>= 7;
                }
                byte[] bArr2 = this.ivfTYNl;
                int i11 = this.oZ7qYn;
                this.oZ7qYn = i11 + 1;
                Ctz0A.fIz14cTt(bArr2, i11, (byte) j10);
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

        @Override // com.google.protobuf.Lx1jI
        public final void tV9jQB5(int i10, long j10) throws RFQ3AA8 {
            pwNLHN6(i10, 0);
            sxIF4R1(j10);
        }

        @Override // com.google.protobuf.Lx1jI
        public final void xAepMXB(int i10) throws RFQ3AA8 {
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
        }

        @Override // com.google.protobuf.Lx1jI
        public final void yRhi0ouT(int i10, long j10) throws RFQ3AA8 {
            pwNLHN6(i10, 1);
            iQPti(j10);
        }

        @Override // com.google.protobuf.Lx1jI
        public final void zlPyDfl(int i10, GU39Hcg gU39Hcg) throws IOException {
            pwNLHN6(i10, 2);
            oFBLnx7(gU39Hcg);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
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

    public static int aNB31q(String str) {
        int length;
        try {
            length = OhhnIqrf.zPJpxWz(str);
        } catch (OhhnIqrf.LNd998w unused) {
            length = str.getBytes(RkdvoZ.aXYSYCVY).length;
        }
        return eTQUrp(length);
    }

    public static int bsO5Vo(BgOcqi bgOcqi, KpPYc30 kpPYc30) {
        return ((com.google.protobuf.MY3jR) bgOcqi).qLLw0g(kpPYc30);
    }

    public static int c1pvtY(int i10) {
        if (i10 >= 0) {
            return m7KrVcu(i10);
        }
        return 10;
    }

    public static int ceTXybVl(long j10) {
        return 8;
    }

    public static int d3penA(int i10, int i11) {
        return fIz14cTt(i10) + f4bPf(i11);
    }

    public static int dUI84(byte[] bArr) {
        return eTQUrp(bArr.length);
    }

    public static int eImdmIyv(int i10, long j10) {
        return fIz14cTt(i10) + mK94T(j10);
    }

    public static int eTQUrp(int i10) {
        return m7KrVcu(i10) + i10;
    }

    public static int egsKh(int i10, long j10) {
        return fIz14cTt(i10) + ceTXybVl(j10);
    }

    public static int f4bPf(int i10) {
        return m7KrVcu(yiLiUsMh(i10));
    }

    public static int fIz14cTt(int i10) {
        return m7KrVcu(MCUSO.eLbhX59K(i10, 0));
    }

    public static int fk0tr(int i10, int i11) {
        return fIz14cTt(i10) + z3luKc(i11);
    }

    public static int gA0EO(int i10, GU39Hcg gU39Hcg) {
        return (fIz14cTt(1) * 2) + sVizei(2, i10) + oZ7qYn(3, gU39Hcg);
    }

    public static long gOqrBax(long j10) {
        return (j10 >> 63) ^ (j10 << 1);
    }

    public static int hOK23P5(long j10) {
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

    public static int ivfTYNl(int i10, boolean z10) {
        return fIz14cTt(i10) + osx7Pl0E(z10);
    }

    public static int jAM6dcNA(int i10, float f10) {
        return fIz14cTt(i10) + rtsRj(f10);
    }

    public static int jdF33N(BgOcqi bgOcqi, KpPYc30 kpPYc30) {
        return eTQUrp(((com.google.protobuf.MY3jR) bgOcqi).qLLw0g(kpPYc30));
    }

    public static Lx1jI kOOHmYh(byte[] bArr) {
        return wZvYQ(bArr, 0, bArr.length);
    }

    public static int m7KrVcu(int i10) {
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

    public static int mK94T(long j10) {
        return hOK23P5(j10);
    }

    public static int mTWLV(int i10, long j10) {
        return fIz14cTt(i10) + rJCQt16(j10);
    }

    public static int myMyVU(int i10, long j10) {
        return fIz14cTt(i10) + sgXstV(j10);
    }

    public static int n84TFkA9(BgOcqi bgOcqi) {
        return bgOcqi.aXYSYCVY();
    }

    public static int nyeBEo(int i10, BgOcqi bgOcqi, KpPYc30 kpPYc30) {
        return fIz14cTt(i10) + jdF33N(bgOcqi, kpPYc30);
    }

    public static int oZ7qYn(int i10, GU39Hcg gU39Hcg) {
        return fIz14cTt(i10) + rjljd6i(gU39Hcg);
    }

    public static int osx7Pl0E(boolean z10) {
        return 1;
    }

    public static int oyaOvpOs(int i10, BgOcqi bgOcqi, KpPYc30 kpPYc30) {
        return (fIz14cTt(i10) * 2) + bsO5Vo(bgOcqi, kpPYc30);
    }

    public static int q1ORKN(int i10, int i11) {
        return fIz14cTt(i10) + uTIfLNK0(i11);
    }

    public static int qLLw0g(double d10) {
        return 8;
    }

    public static int rJCQt16(long j10) {
        return 8;
    }

    public static int rjljd6i(GU39Hcg gU39Hcg) {
        return eTQUrp(gU39Hcg.size());
    }

    public static int rrOpSI(int i10, long j10) {
        return fIz14cTt(i10) + hOK23P5(j10);
    }

    public static int rtsRj(float f10) {
        return 4;
    }

    public static int sMxPLer(int i10, int i11) {
        return fIz14cTt(i10) + c1pvtY(i11);
    }

    public static int sVizei(int i10, int i11) {
        return fIz14cTt(i10) + m7KrVcu(i11);
    }

    public static int sgXstV(long j10) {
        return hOK23P5(gOqrBax(j10));
    }

    public static int uTIfLNK0(int i10) {
        return c1pvtY(i10);
    }

    public static int uYRSwDm(int i10, int i11) {
        return fIz14cTt(i10) + yxejkub(i11);
    }

    public static Lx1jI wZvYQ(byte[] bArr, int i10, int i11) {
        return new AAnYcst(bArr, i10, i11);
    }

    public static int wtGiK9b(BgOcqi bgOcqi) {
        return eTQUrp(bgOcqi.aXYSYCVY());
    }

    public static int ydGaB1bU(int i10, String str) {
        return fIz14cTt(i10) + aNB31q(str);
    }

    public static int yiLiUsMh(int i10) {
        return (i10 >> 31) ^ (i10 << 1);
    }

    public static int yxejkub(int i10) {
        return 4;
    }

    public static int z3luKc(int i10) {
        return 4;
    }

    public static int zPJpxWz(int i10, double d10) {
        return fIz14cTt(i10) + qLLw0g(d10);
    }

    public final void aB0u11(long j10) {
        sxIF4R1(j10);
    }

    @Override // com.google.protobuf.W7Cnq5
    public abstract void aXYSYCVY(byte[] bArr, int i10, int i11);

    public abstract void ajI4U(int i10);

    public abstract int akPTh9t();

    public final void asrpyB(BgOcqi bgOcqi) {
        bgOcqi.ivfTYNl(this);
    }

    public final void ax4dV(int i10, BgOcqi bgOcqi, KpPYc30 kpPYc30) {
        pwNLHN6(i10, 3);
        k1RnCK1W(bgOcqi, kpPYc30);
        pwNLHN6(i10, 4);
    }

    public final void bJd1xA(long j10) {
        sxIF4R1(gOqrBax(j10));
    }

    public abstract void baBvqf(byte[] bArr, int i10, int i11);

    public final void bzHsCEa(String str, OhhnIqrf.LNd998w lNd998w) throws RFQ3AA8 {
        eLbhX59K.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) lNd998w);
        byte[] bytes = str.getBytes(RkdvoZ.aXYSYCVY);
        try {
            xAepMXB(bytes.length);
            aXYSYCVY(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e10) {
            throw new RFQ3AA8(e10);
        }
    }

    public abstract void cNOKsX(int i10);

    public final void cSo0B(int i10, long j10) {
        tV9jQB5(i10, gOqrBax(j10));
    }

    public final void cn2fu(int i10, int i11) {
        pIeOLUO0(i10, i11);
    }

    public final void dhljW(boolean z10) {
        oqgjooY(z10 ? (byte) 1 : (byte) 0);
    }

    public abstract void e13FQ6(int i10, int i11);

    public final void gGesuy64(int i10) {
        ajI4U(i10);
    }

    public final void gbFHS2(int i10, double d10) {
        yRhi0ouT(i10, Double.doubleToRawLongBits(d10));
    }

    public abstract void h50zL1N(int i10, int i11);

    public abstract void htsFy(int i10, boolean z10);

    public abstract void iQPti(long j10);

    public boolean jNLC3lHE() {
        return this.aXYSYCVY;
    }

    public final void jwHWK(int i10, long j10) {
        yRhi0ouT(i10, j10);
    }

    public final void k1RnCK1W(BgOcqi bgOcqi, KpPYc30 kpPYc30) {
        kpPYc30.oZ7qYn(bgOcqi, this.eszJ2B0a);
    }

    public abstract void nZaGFW(int i10, BgOcqi bgOcqi);

    public final void o2Yc6s8(int i10) {
        xAepMXB(yiLiUsMh(i10));
    }

    public abstract void oFBLnx7(GU39Hcg gU39Hcg);

    public final void oG3PNj(int i10, int i11) {
        e13FQ6(i10, i11);
    }

    public abstract void oZuW0(int i10, String str);

    public abstract void oqgjooY(byte b10);

    public final void pGHyP(float f10) {
        ajI4U(Float.floatToRawIntBits(f10));
    }

    public abstract void pIeOLUO0(int i10, int i11);

    public final void pXVfQS(byte[] bArr) {
        baBvqf(bArr, 0, bArr.length);
    }

    public final void pfHToxF(int i10, int i11) {
        h50zL1N(i10, yiLiUsMh(i11));
    }

    public abstract void pv6OM(BgOcqi bgOcqi);

    public abstract void pwNLHN6(int i10, int i11);

    public final void qCP0O(int i10) {
        cNOKsX(i10);
    }

    public final void r5PETn(long j10) {
        iQPti(j10);
    }

    public final void rCZ0V(int i10, float f10) {
        e13FQ6(i10, Float.floatToRawIntBits(f10));
    }

    public abstract void rD35B(String str);

    public abstract void rE2D9ww(int i10, GU39Hcg gU39Hcg);

    public abstract void sgCXktTD(int i10, BgOcqi bgOcqi, KpPYc30 kpPYc30);

    public final void supclA(double d10) {
        iQPti(Double.doubleToRawLongBits(d10));
    }

    public abstract void sxIF4R1(long j10);

    public abstract void tV9jQB5(int i10, long j10);

    public final void u4hrVG5i(int i10, long j10) {
        tV9jQB5(i10, j10);
    }

    public abstract void xAepMXB(int i10);

    public abstract void yRhi0ouT(int i10, long j10);

    public final void zDWsfFRp() {
        if (akPTh9t() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    public final void zgyCN88q(int i10, BgOcqi bgOcqi) {
        pwNLHN6(i10, 3);
        asrpyB(bgOcqi);
        pwNLHN6(i10, 4);
    }

    public abstract void zlPyDfl(int i10, GU39Hcg gU39Hcg);

    public Lx1jI() {
    }
}
