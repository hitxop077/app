package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Lx1jI extends W7Cnq5 {
    public static final Logger eLbhX59K = Logger.getLogger(Lx1jI.class.getName());
    public static final boolean zDWsfFRp = ZIAa4n.ceTXybVl();
    public boolean aXYSYCVY;
    public Bv3FS eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AAnYcst extends Lx1jI {
        public int dUI84;
        public final byte[] ivfTYNl;
        public int oZ7qYn;
        public final int osx7Pl0E;

        public AAnYcst(int i10) {
            super();
            if (i10 < 0) {
                throw new IllegalArgumentException("bufferSize must be >= 0");
            }
            byte[] bArr = new byte[Math.max(i10, 20)];
            this.ivfTYNl = bArr;
            this.osx7Pl0E = bArr.length;
        }

        public final void elpzZmY(byte b10) {
            byte[] bArr = this.ivfTYNl;
            int i10 = this.dUI84;
            this.dUI84 = i10 + 1;
            bArr[i10] = b10;
            this.oZ7qYn++;
        }

        public final void ixFdeR(int i10) {
            if (!Lx1jI.zDWsfFRp) {
                while ((i10 & (-128)) != 0) {
                    byte[] bArr = this.ivfTYNl;
                    int i11 = this.dUI84;
                    this.dUI84 = i11 + 1;
                    bArr[i11] = (byte) ((i10 | 128) & 255);
                    this.oZ7qYn++;
                    i10 >>>= 7;
                }
                byte[] bArr2 = this.ivfTYNl;
                int i12 = this.dUI84;
                this.dUI84 = i12 + 1;
                bArr2[i12] = (byte) i10;
                this.oZ7qYn++;
                return;
            }
            long j10 = this.dUI84;
            while ((i10 & (-128)) != 0) {
                byte[] bArr3 = this.ivfTYNl;
                int i13 = this.dUI84;
                this.dUI84 = i13 + 1;
                ZIAa4n.fIz14cTt(bArr3, i13, (byte) ((i10 | 128) & 255));
                i10 >>>= 7;
            }
            byte[] bArr4 = this.ivfTYNl;
            int i14 = this.dUI84;
            this.dUI84 = i14 + 1;
            ZIAa4n.fIz14cTt(bArr4, i14, (byte) i10);
            this.oZ7qYn += (int) (((long) this.dUI84) - j10);
        }

        public final void jQ1un5PA(long j10) {
            byte[] bArr = this.ivfTYNl;
            int i10 = this.dUI84;
            int i11 = i10 + 1;
            this.dUI84 = i11;
            bArr[i10] = (byte) (j10 & 255);
            int i12 = i10 + 2;
            this.dUI84 = i12;
            bArr[i11] = (byte) ((j10 >> 8) & 255);
            int i13 = i10 + 3;
            this.dUI84 = i13;
            bArr[i12] = (byte) ((j10 >> 16) & 255);
            int i14 = i10 + 4;
            this.dUI84 = i14;
            bArr[i13] = (byte) (255 & (j10 >> 24));
            int i15 = i10 + 5;
            this.dUI84 = i15;
            bArr[i14] = (byte) (((int) (j10 >> 32)) & 255);
            int i16 = i10 + 6;
            this.dUI84 = i16;
            bArr[i15] = (byte) (((int) (j10 >> 40)) & 255);
            int i17 = i10 + 7;
            this.dUI84 = i17;
            bArr[i16] = (byte) (((int) (j10 >> 48)) & 255);
            this.dUI84 = i10 + 8;
            bArr[i17] = (byte) (((int) (j10 >> 56)) & 255);
            this.oZ7qYn += 8;
        }

        public final void k85yoboL(int i10) {
            if (i10 >= 0) {
                ixFdeR(i10);
            } else {
                yeAakhkZ(i10);
            }
        }

        public final void pjLCAo(int i10, int i11) {
            ixFdeR(Ctz0A.eLbhX59K(i10, i11));
        }

        public final void rxiMtKDl(int i10) {
            byte[] bArr = this.ivfTYNl;
            int i11 = this.dUI84;
            int i12 = i11 + 1;
            this.dUI84 = i12;
            bArr[i11] = (byte) (i10 & 255);
            int i13 = i11 + 2;
            this.dUI84 = i13;
            bArr[i12] = (byte) ((i10 >> 8) & 255);
            int i14 = i11 + 3;
            this.dUI84 = i14;
            bArr[i13] = (byte) ((i10 >> 16) & 255);
            this.dUI84 = i11 + 4;
            bArr[i14] = (byte) ((i10 >> 24) & 255);
            this.oZ7qYn += 4;
        }

        public final void yeAakhkZ(long j10) {
            if (!Lx1jI.zDWsfFRp) {
                while ((j10 & (-128)) != 0) {
                    byte[] bArr = this.ivfTYNl;
                    int i10 = this.dUI84;
                    this.dUI84 = i10 + 1;
                    bArr[i10] = (byte) ((((int) j10) | 128) & 255);
                    this.oZ7qYn++;
                    j10 >>>= 7;
                }
                byte[] bArr2 = this.ivfTYNl;
                int i11 = this.dUI84;
                this.dUI84 = i11 + 1;
                bArr2[i11] = (byte) j10;
                this.oZ7qYn++;
                return;
            }
            long j11 = this.dUI84;
            while ((j10 & (-128)) != 0) {
                byte[] bArr3 = this.ivfTYNl;
                int i12 = this.dUI84;
                this.dUI84 = i12 + 1;
                ZIAa4n.fIz14cTt(bArr3, i12, (byte) ((((int) j10) | 128) & 255));
                j10 >>>= 7;
            }
            byte[] bArr4 = this.ivfTYNl;
            int i13 = this.dUI84;
            this.dUI84 = i13 + 1;
            ZIAa4n.fIz14cTt(bArr4, i13, (byte) j10);
            this.oZ7qYn += (int) (((long) this.dUI84) - j11);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class LNd998w extends IOException {
        private static final String MESSAGE = "CodedOutputStream was writing to a flat byte array and ran out of space.";
        private static final long serialVersionUID = -6947486886997889499L;

        public LNd998w() {
            super(MESSAGE);
        }

        public LNd998w(String str) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: " + str);
        }

        public LNd998w(Throwable th2) {
            super(MESSAGE, th2);
        }

        public LNd998w(String str, Throwable th2) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: " + str, th2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends AAnYcst {
        public final OutputStream rjljd6i;

        public N1vNRFSd(OutputStream outputStream, int i10) {
            super(i10);
            if (outputStream == null) {
                throw new NullPointerException("out");
            }
            this.rjljd6i = outputStream;
        }

        @Override // androidx.datastore.preferences.protobuf.Lx1jI, androidx.datastore.preferences.protobuf.W7Cnq5
        public void aXYSYCVY(byte[] bArr, int i10, int i11) throws IOException {
            bYzRfh(bArr, i10, i11);
        }

        @Override // androidx.datastore.preferences.protobuf.Lx1jI
        public void ajI4U(int i10, int i11) throws IOException {
            wzitIAJ8(14);
            pjLCAo(i10, 5);
            rxiMtKDl(i11);
        }

        public void bYzRfh(byte[] bArr, int i10, int i11) throws IOException {
            int i12 = this.osx7Pl0E;
            int i13 = this.dUI84;
            if (i12 - i13 >= i11) {
                System.arraycopy(bArr, i10, this.ivfTYNl, i13, i11);
                this.dUI84 += i11;
                this.oZ7qYn += i11;
                return;
            }
            int i14 = i12 - i13;
            System.arraycopy(bArr, i10, this.ivfTYNl, i13, i14);
            int i15 = i10 + i14;
            int i16 = i11 - i14;
            this.dUI84 = this.osx7Pl0E;
            this.oZ7qYn += i14;
            nCkWf();
            if (i16 <= this.osx7Pl0E) {
                System.arraycopy(bArr, i15, this.ivfTYNl, 0, i16);
                this.dUI84 = i16;
            } else {
                this.rjljd6i.write(bArr, i15, i16);
            }
            this.oZ7qYn += i16;
        }

        @Override // androidx.datastore.preferences.protobuf.Lx1jI
        public void bzHsCEa() throws IOException {
            if (this.dUI84 > 0) {
                nCkWf();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.Lx1jI
        public void cNOKsX(int i10, int i11) throws IOException {
            wzitIAJ8(20);
            pjLCAo(i10, 0);
            k85yoboL(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.Lx1jI
        public void dhljW(int i10, boolean z10) throws IOException {
            wzitIAJ8(11);
            pjLCAo(i10, 0);
            elpzZmY(z10 ? (byte) 1 : (byte) 0);
        }

        public void e0iijGfH(BgOcqi bgOcqi, D4KLUvX d4KLUvX) throws IOException {
            tV9jQB5(((androidx.datastore.preferences.protobuf.MY3jR) bgOcqi).osx7Pl0E(d4KLUvX));
            d4KLUvX.oZ7qYn(bgOcqi, this.eszJ2B0a);
        }

        @Override // androidx.datastore.preferences.protobuf.W7Cnq5
        public void eszJ2B0a(ByteBuffer byteBuffer) throws IOException {
            g6RGH0(byteBuffer);
        }

        public void fDw2PHn(int i10, BgOcqi bgOcqi) throws IOException {
            h50zL1N(i10, 2);
            nZaGFW(bgOcqi);
        }

        public void g6RGH0(ByteBuffer byteBuffer) throws IOException {
            int iRemaining = byteBuffer.remaining();
            int i10 = this.osx7Pl0E;
            int i11 = this.dUI84;
            if (i10 - i11 >= iRemaining) {
                byteBuffer.get(this.ivfTYNl, i11, iRemaining);
                this.dUI84 += iRemaining;
                this.oZ7qYn += iRemaining;
                return;
            }
            int i12 = i10 - i11;
            byteBuffer.get(this.ivfTYNl, i11, i12);
            int i13 = iRemaining - i12;
            this.dUI84 = this.osx7Pl0E;
            this.oZ7qYn += i12;
            nCkWf();
            while (true) {
                int i14 = this.osx7Pl0E;
                if (i13 <= i14) {
                    byteBuffer.get(this.ivfTYNl, 0, i13);
                    this.dUI84 = i13;
                    this.oZ7qYn += i13;
                    return;
                } else {
                    byteBuffer.get(this.ivfTYNl, 0, i14);
                    this.rjljd6i.write(this.ivfTYNl, 0, this.osx7Pl0E);
                    int i15 = this.osx7Pl0E;
                    i13 -= i15;
                    this.oZ7qYn += i15;
                }
            }
        }

        @Override // androidx.datastore.preferences.protobuf.Lx1jI
        public void gbFHS2(GU39Hcg gU39Hcg) throws IOException {
            tV9jQB5(gU39Hcg.size());
            gU39Hcg.writeTo(this);
        }

        @Override // androidx.datastore.preferences.protobuf.Lx1jI
        public void h50zL1N(int i10, int i11) throws IOException {
            tV9jQB5(Ctz0A.eLbhX59K(i10, i11));
        }

        @Override // androidx.datastore.preferences.protobuf.Lx1jI
        public void hFmLjv(long j10) throws IOException {
            wzitIAJ8(10);
            yeAakhkZ(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.Lx1jI
        public void htsFy(byte b10) throws IOException {
            if (this.dUI84 == this.osx7Pl0E) {
                nCkWf();
            }
            elpzZmY(b10);
        }

        @Override // androidx.datastore.preferences.protobuf.Lx1jI
        public void iQPti(int i10, long j10) throws IOException {
            wzitIAJ8(18);
            pjLCAo(i10, 1);
            jQ1un5PA(j10);
        }

        public final void nCkWf() throws IOException {
            this.rjljd6i.write(this.ivfTYNl, 0, this.dUI84);
            this.dUI84 = 0;
        }

        @Override // androidx.datastore.preferences.protobuf.Lx1jI
        public void nZaGFW(BgOcqi bgOcqi) throws IOException {
            tV9jQB5(bgOcqi.aXYSYCVY());
            bgOcqi.zDWsfFRp(this);
        }

        @Override // androidx.datastore.preferences.protobuf.Lx1jI
        public void oFBLnx7(int i10, GU39Hcg gU39Hcg) throws IOException {
            h50zL1N(i10, 2);
            gbFHS2(gU39Hcg);
        }

        @Override // androidx.datastore.preferences.protobuf.Lx1jI
        public void oG3PNj(int i10, GU39Hcg gU39Hcg) throws IOException {
            h50zL1N(1, 3);
            xAepMXB(2, i10);
            oFBLnx7(3, gU39Hcg);
            h50zL1N(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.Lx1jI
        public void pv6OM(int i10, BgOcqi bgOcqi, D4KLUvX d4KLUvX) throws IOException {
            h50zL1N(i10, 2);
            e0iijGfH(bgOcqi, d4KLUvX);
        }

        @Override // androidx.datastore.preferences.protobuf.Lx1jI
        public void pwNLHN6(String str) throws IOException {
            int iZPJpxWz;
            try {
                int length = str.length() * 3;
                int iM7KrVcu = Lx1jI.m7KrVcu(length);
                int i10 = iM7KrVcu + length;
                int i11 = this.osx7Pl0E;
                if (i10 > i11) {
                    byte[] bArr = new byte[length];
                    int iRjljd6i = FjjWA4N.rjljd6i(str, bArr, 0, length);
                    tV9jQB5(iRjljd6i);
                    aXYSYCVY(bArr, 0, iRjljd6i);
                    return;
                }
                if (i10 > i11 - this.dUI84) {
                    nCkWf();
                }
                int iM7KrVcu2 = Lx1jI.m7KrVcu(str.length());
                int i12 = this.dUI84;
                try {
                    if (iM7KrVcu2 == iM7KrVcu) {
                        int i13 = i12 + iM7KrVcu2;
                        this.dUI84 = i13;
                        int iRjljd6i2 = FjjWA4N.rjljd6i(str, this.ivfTYNl, i13, this.osx7Pl0E - i13);
                        this.dUI84 = i12;
                        iZPJpxWz = (iRjljd6i2 - i12) - iM7KrVcu2;
                        ixFdeR(iZPJpxWz);
                        this.dUI84 = iRjljd6i2;
                    } else {
                        iZPJpxWz = FjjWA4N.zPJpxWz(str);
                        ixFdeR(iZPJpxWz);
                        this.dUI84 = FjjWA4N.rjljd6i(str, this.ivfTYNl, this.dUI84, iZPJpxWz);
                    }
                    this.oZ7qYn += iZPJpxWz;
                } catch (FjjWA4N.LNd998w e10) {
                    this.oZ7qYn -= this.dUI84 - i12;
                    this.dUI84 = i12;
                    throw e10;
                } catch (ArrayIndexOutOfBoundsException e11) {
                    throw new LNd998w(e11);
                }
            } catch (FjjWA4N.LNd998w e12) {
                jNLC3lHE(str, e12);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.Lx1jI
        public void rCZ0V(long j10) throws IOException {
            wzitIAJ8(8);
            jQ1un5PA(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.Lx1jI
        public void rD35B(int i10, String str) throws IOException {
            h50zL1N(i10, 2);
            pwNLHN6(str);
        }

        @Override // androidx.datastore.preferences.protobuf.Lx1jI
        public void rE2D9ww(int i10, BgOcqi bgOcqi) throws IOException {
            h50zL1N(1, 3);
            xAepMXB(2, i10);
            fDw2PHn(3, bgOcqi);
            h50zL1N(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.Lx1jI
        public void sxIF4R1(int i10, long j10) throws IOException {
            wzitIAJ8(20);
            pjLCAo(i10, 0);
            yeAakhkZ(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.Lx1jI
        public void tV9jQB5(int i10) throws IOException {
            wzitIAJ8(5);
            ixFdeR(i10);
        }

        @Override // androidx.datastore.preferences.protobuf.Lx1jI
        public void u4hrVG5i(int i10) throws IOException {
            if (i10 >= 0) {
                tV9jQB5(i10);
            } else {
                hFmLjv(i10);
            }
        }

        public final void wzitIAJ8(int i10) throws IOException {
            if (this.osx7Pl0E - this.dUI84 < i10) {
                nCkWf();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.Lx1jI
        public void xAepMXB(int i10, int i11) throws IOException {
            wzitIAJ8(20);
            pjLCAo(i10, 0);
            ixFdeR(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.Lx1jI
        public void yRhi0ouT(int i10) throws IOException {
            wzitIAJ8(4);
            rxiMtKDl(i10);
        }

        @Override // androidx.datastore.preferences.protobuf.Lx1jI
        public void zlPyDfl(byte[] bArr, int i10, int i11) throws IOException {
            tV9jQB5(i11);
            bYzRfh(bArr, i10, i11);
        }
    }

    public static int aNB31q(String str) {
        int length;
        try {
            length = FjjWA4N.zPJpxWz(str);
        } catch (FjjWA4N.LNd998w unused) {
            length = str.getBytes(RkdvoZ.aXYSYCVY).length;
        }
        return mK94T(length);
    }

    public static Lx1jI akPTh9t(byte[] bArr) {
        return oqgjooY(bArr, 0, bArr.length);
    }

    public static int bsO5Vo(int i10, int i11) {
        return fIz14cTt(i10) + sMxPLer(i11);
    }

    public static int c1pvtY(int i10, long j10) {
        return fIz14cTt(i10) + eImdmIyv(j10);
    }

    public static int ceTXybVl(long j10) {
        return 8;
    }

    public static int d3penA(int i10, int i11) {
        return fIz14cTt(i10) + f4bPf(i11);
    }

    public static int dUI84(int i10, GU39Hcg gU39Hcg) {
        return fIz14cTt(i10) + oZ7qYn(gU39Hcg);
    }

    public static int eImdmIyv(long j10) {
        return hOK23P5(j10);
    }

    public static int eTQUrp(int i10, BgOcqi bgOcqi, D4KLUvX d4KLUvX) {
        return fIz14cTt(i10) + wtGiK9b(bgOcqi, d4KLUvX);
    }

    public static int egsKh(int i10, long j10) {
        return fIz14cTt(i10) + ceTXybVl(j10);
    }

    public static int f4bPf(int i10) {
        return m7KrVcu(yiLiUsMh(i10));
    }

    public static int fIz14cTt(int i10) {
        return m7KrVcu(Ctz0A.eLbhX59K(i10, 0));
    }

    public static int fk0tr(int i10, int i11) {
        return fIz14cTt(i10) + z3luKc(i11);
    }

    public static int gA0EO(int i10, GU39Hcg gU39Hcg) {
        return (fIz14cTt(1) * 2) + sVizei(2, i10) + dUI84(3, gU39Hcg);
    }

    public static long gOqrBax(long j10) {
        return (j10 >> 63) ^ (j10 << 1);
    }

    public static int hOK23P5(long j10) {
        return (640 - (Long.numberOfLeadingZeros(j10) * 9)) >>> 6;
    }

    public static int ivfTYNl(boolean z10) {
        return 1;
    }

    public static int jAM6dcNA(float f10) {
        return 4;
    }

    public static int jdF33N(int i10) {
        if (i10 > 4096) {
            return 4096;
        }
        return i10;
    }

    public static int m7KrVcu(int i10) {
        return (352 - (Integer.numberOfLeadingZeros(i10) * 9)) >>> 6;
    }

    public static int mK94T(int i10) {
        return m7KrVcu(i10) + i10;
    }

    public static int mTWLV(long j10) {
        return 8;
    }

    public static int myMyVU(int i10, long j10) {
        return fIz14cTt(i10) + sgXstV(j10);
    }

    public static int n84TFkA9(BgOcqi bgOcqi, D4KLUvX d4KLUvX) {
        return ((androidx.datastore.preferences.protobuf.MY3jR) bgOcqi).osx7Pl0E(d4KLUvX);
    }

    public static int nyeBEo(BgOcqi bgOcqi) {
        return mK94T(bgOcqi.aXYSYCVY());
    }

    public static int oZ7qYn(GU39Hcg gU39Hcg) {
        return mK94T(gU39Hcg.size());
    }

    public static Lx1jI oqgjooY(byte[] bArr, int i10, int i11) {
        return new RFQ3AA8(bArr, i10, i11);
    }

    public static int osx7Pl0E(byte[] bArr) {
        return mK94T(bArr.length);
    }

    public static int oyaOvpOs(BgOcqi bgOcqi) {
        return bgOcqi.aXYSYCVY();
    }

    public static int q1ORKN(int i10) {
        return sMxPLer(i10);
    }

    public static int qLLw0g(int i10, int i11) {
        return fIz14cTt(i10) + q1ORKN(i11);
    }

    public static int rJCQt16(int i10, float f10) {
        return fIz14cTt(i10) + jAM6dcNA(f10);
    }

    public static int rjljd6i(int i10, double d10) {
        return fIz14cTt(i10) + zPJpxWz(d10);
    }

    public static int rrOpSI(int i10, long j10) {
        return fIz14cTt(i10) + hOK23P5(j10);
    }

    public static int rtsRj(int i10, BgOcqi bgOcqi, D4KLUvX d4KLUvX) {
        return (fIz14cTt(i10) * 2) + n84TFkA9(bgOcqi, d4KLUvX);
    }

    public static int sMxPLer(int i10) {
        return hOK23P5(i10);
    }

    public static int sVizei(int i10, int i11) {
        return fIz14cTt(i10) + m7KrVcu(i11);
    }

    public static int sgXstV(long j10) {
        return hOK23P5(gOqrBax(j10));
    }

    public static int uTIfLNK0(int i10, int i11) {
        return fIz14cTt(i10) + uYRSwDm(i11);
    }

    public static int uYRSwDm(int i10) {
        return 4;
    }

    public static Lx1jI wZvYQ(OutputStream outputStream, int i10) {
        return new N1vNRFSd(outputStream, i10);
    }

    public static int wtGiK9b(BgOcqi bgOcqi, D4KLUvX d4KLUvX) {
        return mK94T(((androidx.datastore.preferences.protobuf.MY3jR) bgOcqi).osx7Pl0E(d4KLUvX));
    }

    public static int ydGaB1bU(int i10, String str) {
        return fIz14cTt(i10) + aNB31q(str);
    }

    public static int yiLiUsMh(int i10) {
        return (i10 >> 31) ^ (i10 << 1);
    }

    public static int yxejkub(int i10, long j10) {
        return fIz14cTt(i10) + mTWLV(j10);
    }

    public static int z3luKc(int i10) {
        return 4;
    }

    public static int zDWsfFRp(int i10, boolean z10) {
        return fIz14cTt(i10) + ivfTYNl(z10);
    }

    public static int zPJpxWz(double d10) {
        return 8;
    }

    public final void aB0u11(int i10, long j10) {
        sxIF4R1(i10, j10);
    }

    @Override // androidx.datastore.preferences.protobuf.W7Cnq5
    public abstract void aXYSYCVY(byte[] bArr, int i10, int i11);

    public abstract void ajI4U(int i10, int i11);

    public final void asrpyB(int i10, BgOcqi bgOcqi, D4KLUvX d4KLUvX) {
        h50zL1N(i10, 3);
        pIeOLUO0(bgOcqi, d4KLUvX);
        h50zL1N(i10, 4);
    }

    public final void ax4dV(int i10, BgOcqi bgOcqi) {
        h50zL1N(i10, 3);
        k1RnCK1W(bgOcqi);
        h50zL1N(i10, 4);
    }

    public final void bJd1xA(int i10, long j10) {
        sxIF4R1(i10, gOqrBax(j10));
    }

    public final void baBvqf(byte[] bArr) {
        zlPyDfl(bArr, 0, bArr.length);
    }

    public abstract void bzHsCEa();

    public abstract void cNOKsX(int i10, int i11);

    public final void cSo0B(int i10) {
        tV9jQB5(yiLiUsMh(i10));
    }

    public final void cn2fu(double d10) {
        rCZ0V(Double.doubleToRawLongBits(d10));
    }

    public abstract void dhljW(int i10, boolean z10);

    public final void e13FQ6(int i10) {
        u4hrVG5i(i10);
    }

    public final void gGesuy64(int i10, int i11) {
        ajI4U(i10, i11);
    }

    public abstract void gbFHS2(GU39Hcg gU39Hcg);

    public abstract void h50zL1N(int i10, int i11);

    public abstract void hFmLjv(long j10);

    public abstract void htsFy(byte b10);

    public abstract void iQPti(int i10, long j10);

    public final void jNLC3lHE(String str, FjjWA4N.LNd998w lNd998w) throws LNd998w {
        eLbhX59K.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) lNd998w);
        byte[] bytes = str.getBytes(RkdvoZ.aXYSYCVY);
        try {
            tV9jQB5(bytes.length);
            aXYSYCVY(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e10) {
            throw new LNd998w(e10);
        }
    }

    public final void jwHWK(int i10) {
        yRhi0ouT(i10);
    }

    public final void k1RnCK1W(BgOcqi bgOcqi) {
        bgOcqi.zDWsfFRp(this);
    }

    public boolean kOOHmYh() {
        return this.aXYSYCVY;
    }

    public abstract void nZaGFW(BgOcqi bgOcqi);

    public final void o2Yc6s8(int i10, int i11) {
        xAepMXB(i10, yiLiUsMh(i11));
    }

    public abstract void oFBLnx7(int i10, GU39Hcg gU39Hcg);

    public abstract void oG3PNj(int i10, GU39Hcg gU39Hcg);

    public final void oZuW0(long j10) {
        hFmLjv(gOqrBax(j10));
    }

    public final void pGHyP(int i10, float f10) {
        ajI4U(i10, Float.floatToRawIntBits(f10));
    }

    public final void pIeOLUO0(BgOcqi bgOcqi, D4KLUvX d4KLUvX) {
        d4KLUvX.oZ7qYn(bgOcqi, this.eszJ2B0a);
    }

    public final void pXVfQS(boolean z10) {
        htsFy(z10 ? (byte) 1 : (byte) 0);
    }

    public final void pfHToxF(long j10) {
        rCZ0V(j10);
    }

    public abstract void pv6OM(int i10, BgOcqi bgOcqi, D4KLUvX d4KLUvX);

    public abstract void pwNLHN6(String str);

    public final void qCP0O(int i10, int i11) {
        cNOKsX(i10, i11);
    }

    public final void r5PETn(int i10, long j10) {
        iQPti(i10, j10);
    }

    public abstract void rCZ0V(long j10);

    public abstract void rD35B(int i10, String str);

    public abstract void rE2D9ww(int i10, BgOcqi bgOcqi);

    public final void sgCXktTD(long j10) {
        hFmLjv(j10);
    }

    public final void supclA(int i10, double d10) {
        iQPti(i10, Double.doubleToRawLongBits(d10));
    }

    public abstract void sxIF4R1(int i10, long j10);

    public abstract void tV9jQB5(int i10);

    public abstract void u4hrVG5i(int i10);

    public abstract void xAepMXB(int i10, int i11);

    public abstract void yRhi0ouT(int i10);

    public final void zgyCN88q(float f10) {
        yRhi0ouT(Float.floatToRawIntBits(f10));
    }

    public abstract void zlPyDfl(byte[] bArr, int i10, int i11);

    public Lx1jI() {
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class RFQ3AA8 extends Lx1jI {
        public final int dUI84;
        public final byte[] ivfTYNl;
        public int oZ7qYn;
        public final int osx7Pl0E;

        public RFQ3AA8(byte[] bArr, int i10, int i11) {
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

        @Override // androidx.datastore.preferences.protobuf.Lx1jI, androidx.datastore.preferences.protobuf.W7Cnq5
        public final void aXYSYCVY(byte[] bArr, int i10, int i11) throws LNd998w {
            jQ1un5PA(bArr, i10, i11);
        }

        @Override // androidx.datastore.preferences.protobuf.Lx1jI
        public final void ajI4U(int i10, int i11) throws LNd998w {
            h50zL1N(i10, 5);
            yRhi0ouT(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.Lx1jI
        public final void cNOKsX(int i10, int i11) throws LNd998w {
            h50zL1N(i10, 0);
            u4hrVG5i(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.Lx1jI
        public final void dhljW(int i10, boolean z10) throws LNd998w {
            h50zL1N(i10, 0);
            htsFy(z10 ? (byte) 1 : (byte) 0);
        }

        public final int elpzZmY() {
            return this.dUI84 - this.oZ7qYn;
        }

        @Override // androidx.datastore.preferences.protobuf.W7Cnq5
        public final void eszJ2B0a(ByteBuffer byteBuffer) throws LNd998w {
            rxiMtKDl(byteBuffer);
        }

        @Override // androidx.datastore.preferences.protobuf.Lx1jI
        public final void gbFHS2(GU39Hcg gU39Hcg) throws IOException {
            tV9jQB5(gU39Hcg.size());
            gU39Hcg.writeTo(this);
        }

        @Override // androidx.datastore.preferences.protobuf.Lx1jI
        public final void h50zL1N(int i10, int i11) throws LNd998w {
            tV9jQB5(Ctz0A.eLbhX59K(i10, i11));
        }

        @Override // androidx.datastore.preferences.protobuf.Lx1jI
        public final void hFmLjv(long j10) throws LNd998w {
            if (Lx1jI.zDWsfFRp && elpzZmY() >= 10) {
                while ((j10 & (-128)) != 0) {
                    byte[] bArr = this.ivfTYNl;
                    int i10 = this.oZ7qYn;
                    this.oZ7qYn = i10 + 1;
                    ZIAa4n.fIz14cTt(bArr, i10, (byte) ((((int) j10) | 128) & 255));
                    j10 >>>= 7;
                }
                byte[] bArr2 = this.ivfTYNl;
                int i11 = this.oZ7qYn;
                this.oZ7qYn = i11 + 1;
                ZIAa4n.fIz14cTt(bArr2, i11, (byte) j10);
                return;
            }
            while ((j10 & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.ivfTYNl;
                    int i12 = this.oZ7qYn;
                    this.oZ7qYn = i12 + 1;
                    bArr3[i12] = (byte) ((((int) j10) | 128) & 255);
                    j10 >>>= 7;
                } catch (IndexOutOfBoundsException e10) {
                    throw new LNd998w(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.oZ7qYn), Integer.valueOf(this.dUI84), 1), e10);
                }
            }
            byte[] bArr4 = this.ivfTYNl;
            int i13 = this.oZ7qYn;
            this.oZ7qYn = i13 + 1;
            bArr4[i13] = (byte) j10;
        }

        @Override // androidx.datastore.preferences.protobuf.Lx1jI
        public final void htsFy(byte b10) throws LNd998w {
            try {
                byte[] bArr = this.ivfTYNl;
                int i10 = this.oZ7qYn;
                this.oZ7qYn = i10 + 1;
                bArr[i10] = b10;
            } catch (IndexOutOfBoundsException e10) {
                throw new LNd998w(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.oZ7qYn), Integer.valueOf(this.dUI84), 1), e10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.Lx1jI
        public final void iQPti(int i10, long j10) throws LNd998w {
            h50zL1N(i10, 1);
            rCZ0V(j10);
        }

        public final void jQ1un5PA(byte[] bArr, int i10, int i11) throws LNd998w {
            try {
                System.arraycopy(bArr, i10, this.ivfTYNl, this.oZ7qYn, i11);
                this.oZ7qYn += i11;
            } catch (IndexOutOfBoundsException e10) {
                throw new LNd998w(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.oZ7qYn), Integer.valueOf(this.dUI84), Integer.valueOf(i11)), e10);
            }
        }

        public final void k85yoboL(int i10, BgOcqi bgOcqi) throws LNd998w {
            h50zL1N(i10, 2);
            nZaGFW(bgOcqi);
        }

        @Override // androidx.datastore.preferences.protobuf.Lx1jI
        public final void nZaGFW(BgOcqi bgOcqi) throws LNd998w {
            tV9jQB5(bgOcqi.aXYSYCVY());
            bgOcqi.zDWsfFRp(this);
        }

        @Override // androidx.datastore.preferences.protobuf.Lx1jI
        public final void oFBLnx7(int i10, GU39Hcg gU39Hcg) throws IOException {
            h50zL1N(i10, 2);
            gbFHS2(gU39Hcg);
        }

        @Override // androidx.datastore.preferences.protobuf.Lx1jI
        public final void oG3PNj(int i10, GU39Hcg gU39Hcg) throws IOException {
            h50zL1N(1, 3);
            xAepMXB(2, i10);
            oFBLnx7(3, gU39Hcg);
            h50zL1N(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.Lx1jI
        public final void pv6OM(int i10, BgOcqi bgOcqi, D4KLUvX d4KLUvX) throws LNd998w {
            h50zL1N(i10, 2);
            tV9jQB5(((androidx.datastore.preferences.protobuf.MY3jR) bgOcqi).osx7Pl0E(d4KLUvX));
            d4KLUvX.oZ7qYn(bgOcqi, this.eszJ2B0a);
        }

        @Override // androidx.datastore.preferences.protobuf.Lx1jI
        public final void pwNLHN6(String str) throws LNd998w {
            int i10 = this.oZ7qYn;
            try {
                int iM7KrVcu = Lx1jI.m7KrVcu(str.length() * 3);
                int iM7KrVcu2 = Lx1jI.m7KrVcu(str.length());
                if (iM7KrVcu2 != iM7KrVcu) {
                    tV9jQB5(FjjWA4N.zPJpxWz(str));
                    this.oZ7qYn = FjjWA4N.rjljd6i(str, this.ivfTYNl, this.oZ7qYn, elpzZmY());
                    return;
                }
                int i11 = i10 + iM7KrVcu2;
                this.oZ7qYn = i11;
                int iRjljd6i = FjjWA4N.rjljd6i(str, this.ivfTYNl, i11, elpzZmY());
                this.oZ7qYn = i10;
                tV9jQB5((iRjljd6i - i10) - iM7KrVcu2);
                this.oZ7qYn = iRjljd6i;
            } catch (FjjWA4N.LNd998w e10) {
                this.oZ7qYn = i10;
                jNLC3lHE(str, e10);
            } catch (IndexOutOfBoundsException e11) {
                throw new LNd998w(e11);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.Lx1jI
        public final void rCZ0V(long j10) throws LNd998w {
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
                throw new LNd998w(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.oZ7qYn), Integer.valueOf(this.dUI84), 1), e10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.Lx1jI
        public final void rD35B(int i10, String str) throws LNd998w {
            h50zL1N(i10, 2);
            pwNLHN6(str);
        }

        @Override // androidx.datastore.preferences.protobuf.Lx1jI
        public final void rE2D9ww(int i10, BgOcqi bgOcqi) throws LNd998w {
            h50zL1N(1, 3);
            xAepMXB(2, i10);
            k85yoboL(3, bgOcqi);
            h50zL1N(1, 4);
        }

        public final void rxiMtKDl(ByteBuffer byteBuffer) throws LNd998w {
            int iRemaining = byteBuffer.remaining();
            try {
                byteBuffer.get(this.ivfTYNl, this.oZ7qYn, iRemaining);
                this.oZ7qYn += iRemaining;
            } catch (IndexOutOfBoundsException e10) {
                throw new LNd998w(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.oZ7qYn), Integer.valueOf(this.dUI84), Integer.valueOf(iRemaining)), e10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.Lx1jI
        public final void sxIF4R1(int i10, long j10) throws LNd998w {
            h50zL1N(i10, 0);
            hFmLjv(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.Lx1jI
        public final void tV9jQB5(int i10) throws LNd998w {
            while ((i10 & (-128)) != 0) {
                try {
                    byte[] bArr = this.ivfTYNl;
                    int i11 = this.oZ7qYn;
                    this.oZ7qYn = i11 + 1;
                    bArr[i11] = (byte) ((i10 | 128) & 255);
                    i10 >>>= 7;
                } catch (IndexOutOfBoundsException e10) {
                    throw new LNd998w(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.oZ7qYn), Integer.valueOf(this.dUI84), 1), e10);
                }
            }
            byte[] bArr2 = this.ivfTYNl;
            int i12 = this.oZ7qYn;
            this.oZ7qYn = i12 + 1;
            bArr2[i12] = (byte) i10;
        }

        @Override // androidx.datastore.preferences.protobuf.Lx1jI
        public final void u4hrVG5i(int i10) throws LNd998w {
            if (i10 >= 0) {
                tV9jQB5(i10);
            } else {
                hFmLjv(i10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.Lx1jI
        public final void xAepMXB(int i10, int i11) throws LNd998w {
            h50zL1N(i10, 0);
            tV9jQB5(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.Lx1jI
        public final void yRhi0ouT(int i10) throws LNd998w {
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
                throw new LNd998w(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.oZ7qYn), Integer.valueOf(this.dUI84), 1), e10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.Lx1jI
        public final void zlPyDfl(byte[] bArr, int i10, int i11) throws LNd998w {
            tV9jQB5(i11);
            jQ1un5PA(bArr, i10, i11);
        }

        @Override // androidx.datastore.preferences.protobuf.Lx1jI
        public void bzHsCEa() {
        }
    }
}
