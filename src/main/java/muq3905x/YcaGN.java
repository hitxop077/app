package muq3905x;

import java.io.EOFException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class YcaGN {
    public final int aXYSYCVY;
    public long dUI84;
    public final t3jmd7k.ZKBAd eLbhX59K;
    public final ay2txtgj.AAnYcst eszJ2B0a;
    public MY3jR ivfTYNl;
    public MY3jR osx7Pl0E;
    public MY3jR zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements ay2txtgj.AAnYcst.MY3jR {
        public long aXYSYCVY;
        public ay2txtgj.MY3jR eLbhX59K;
        public long eszJ2B0a;
        public MY3jR zDWsfFRp;

        public MY3jR(long j10, int i10) {
            zDWsfFRp(j10, i10);
        }

        public MY3jR aXYSYCVY() {
            this.eLbhX59K = null;
            MY3jR mY3jR = this.zDWsfFRp;
            this.zDWsfFRp = null;
            return mY3jR;
        }

        public void eLbhX59K(ay2txtgj.MY3jR mY3jR, MY3jR mY3jR2) {
            this.eLbhX59K = mY3jR;
            this.zDWsfFRp = mY3jR2;
        }

        @Override // ay2txtgj.AAnYcst.MY3jR
        public ay2txtgj.MY3jR eszJ2B0a() {
            return (ay2txtgj.MY3jR) t3jmd7k.MY3jR.ivfTYNl(this.eLbhX59K);
        }

        public int ivfTYNl(long j10) {
            return ((int) (j10 - this.eszJ2B0a)) + this.eLbhX59K.aXYSYCVY;
        }

        @Override // ay2txtgj.AAnYcst.MY3jR
        public ay2txtgj.AAnYcst.MY3jR next() {
            MY3jR mY3jR = this.zDWsfFRp;
            if (mY3jR == null || mY3jR.eLbhX59K == null) {
                return null;
            }
            return mY3jR;
        }

        public void zDWsfFRp(long j10, int i10) {
            t3jmd7k.MY3jR.osx7Pl0E(this.eLbhX59K == null);
            this.eszJ2B0a = j10;
            this.aXYSYCVY = j10 + ((long) i10);
        }
    }

    public YcaGN(ay2txtgj.AAnYcst aAnYcst) {
        this.eszJ2B0a = aAnYcst;
        int iIvfTYNl = aAnYcst.ivfTYNl();
        this.aXYSYCVY = iIvfTYNl;
        this.eLbhX59K = new t3jmd7k.ZKBAd(32);
        MY3jR mY3jR = new MY3jR(0L, iIvfTYNl);
        this.zDWsfFRp = mY3jR;
        this.ivfTYNl = mY3jR;
        this.osx7Pl0E = mY3jR;
    }

    public static MY3jR eLbhX59K(MY3jR mY3jR, long j10) {
        while (j10 >= mY3jR.aXYSYCVY) {
            mY3jR = mY3jR.zDWsfFRp;
        }
        return mY3jR;
    }

    public static MY3jR oZ7qYn(MY3jR mY3jR, long j10, ByteBuffer byteBuffer, int i10) {
        MY3jR mY3jRELbhX59K = eLbhX59K(mY3jR, j10);
        while (i10 > 0) {
            int iMin = Math.min(i10, (int) (mY3jRELbhX59K.aXYSYCVY - j10));
            byteBuffer.put(mY3jRELbhX59K.eLbhX59K.eszJ2B0a, mY3jRELbhX59K.ivfTYNl(j10), iMin);
            i10 -= iMin;
            j10 += (long) iMin;
            if (j10 == mY3jRELbhX59K.aXYSYCVY) {
                mY3jRELbhX59K = mY3jRELbhX59K.zDWsfFRp;
            }
        }
        return mY3jRELbhX59K;
    }

    public static MY3jR qLLw0g(MY3jR mY3jR, btej7.W7Cnq5 w7Cnq5, BgOcqi.AAnYcst aAnYcst, t3jmd7k.ZKBAd zKBAd) {
        if (w7Cnq5.bsO5Vo()) {
            mY3jR = zPJpxWz(mY3jR, w7Cnq5, aAnYcst, zKBAd);
        }
        if (!w7Cnq5.uTIfLNK0()) {
            w7Cnq5.oyaOvpOs(aAnYcst.eszJ2B0a);
            return oZ7qYn(mY3jR, aAnYcst.aXYSYCVY, w7Cnq5.gmzPK, aAnYcst.eszJ2B0a);
        }
        zKBAd.myMyVU(4);
        MY3jR mY3jRRjljd6i = rjljd6i(mY3jR, aAnYcst.aXYSYCVY, zKBAd.zDWsfFRp(), 4);
        int iEgsKh = zKBAd.egsKh();
        aAnYcst.aXYSYCVY += 4;
        aAnYcst.eszJ2B0a -= 4;
        w7Cnq5.oyaOvpOs(iEgsKh);
        MY3jR mY3jROZ7qYn = oZ7qYn(mY3jRRjljd6i, aAnYcst.aXYSYCVY, w7Cnq5.gmzPK, iEgsKh);
        aAnYcst.aXYSYCVY += (long) iEgsKh;
        int i10 = aAnYcst.eszJ2B0a - iEgsKh;
        aAnYcst.eszJ2B0a = i10;
        w7Cnq5.eImdmIyv(i10);
        return oZ7qYn(mY3jROZ7qYn, aAnYcst.aXYSYCVY, w7Cnq5.fdmP9GD, aAnYcst.eszJ2B0a);
    }

    public static MY3jR rjljd6i(MY3jR mY3jR, long j10, byte[] bArr, int i10) {
        MY3jR mY3jRELbhX59K = eLbhX59K(mY3jR, j10);
        int i11 = i10;
        while (i11 > 0) {
            int iMin = Math.min(i11, (int) (mY3jRELbhX59K.aXYSYCVY - j10));
            System.arraycopy(mY3jRELbhX59K.eLbhX59K.eszJ2B0a, mY3jRELbhX59K.ivfTYNl(j10), bArr, i10 - i11, iMin);
            i11 -= iMin;
            j10 += (long) iMin;
            if (j10 == mY3jRELbhX59K.aXYSYCVY) {
                mY3jRELbhX59K = mY3jRELbhX59K.zDWsfFRp;
            }
        }
        return mY3jRELbhX59K;
    }

    public static MY3jR zPJpxWz(MY3jR mY3jR, btej7.W7Cnq5 w7Cnq5, BgOcqi.AAnYcst aAnYcst, t3jmd7k.ZKBAd zKBAd) {
        long j10 = aAnYcst.aXYSYCVY;
        int iD3penA = 1;
        zKBAd.myMyVU(1);
        MY3jR mY3jRRjljd6i = rjljd6i(mY3jR, j10, zKBAd.zDWsfFRp(), 1);
        long j11 = j10 + 1;
        byte b10 = zKBAd.zDWsfFRp()[0];
        boolean z10 = (b10 & ByteCompanionObject.MIN_VALUE) != 0;
        int i10 = b10 & ByteCompanionObject.MAX_VALUE;
        btej7.RFQ3AA8 rfq3aa8 = w7Cnq5.vo5p9AUA;
        byte[] bArr = rfq3aa8.eszJ2B0a;
        if (bArr == null) {
            rfq3aa8.eszJ2B0a = new byte[16];
        } else {
            Arrays.fill(bArr, (byte) 0);
        }
        MY3jR mY3jRRjljd6i2 = rjljd6i(mY3jRRjljd6i, j11, rfq3aa8.eszJ2B0a, i10);
        long j12 = j11 + ((long) i10);
        if (z10) {
            zKBAd.myMyVU(2);
            mY3jRRjljd6i2 = rjljd6i(mY3jRRjljd6i2, j12, zKBAd.zDWsfFRp(), 2);
            j12 += 2;
            iD3penA = zKBAd.d3penA();
        }
        int i11 = iD3penA;
        int[] iArr = rfq3aa8.zDWsfFRp;
        if (iArr == null || iArr.length < i11) {
            iArr = new int[i11];
        }
        int[] iArr2 = iArr;
        int[] iArr3 = rfq3aa8.ivfTYNl;
        if (iArr3 == null || iArr3.length < i11) {
            iArr3 = new int[i11];
        }
        int[] iArr4 = iArr3;
        if (z10) {
            int i12 = i11 * 6;
            zKBAd.myMyVU(i12);
            mY3jRRjljd6i2 = rjljd6i(mY3jRRjljd6i2, j12, zKBAd.zDWsfFRp(), i12);
            j12 += (long) i12;
            zKBAd.fIz14cTt(0);
            for (int i13 = 0; i13 < i11; i13++) {
                iArr2[i13] = zKBAd.d3penA();
                iArr4[i13] = zKBAd.egsKh();
            }
        } else {
            iArr2[0] = 0;
            iArr4[0] = aAnYcst.eszJ2B0a - ((int) (j12 - aAnYcst.aXYSYCVY));
        }
        l1vhbl.LksRT6.MY3jR mY3jR2 = (l1vhbl.LksRT6.MY3jR) t3jmd7k.YcaGN.zPJpxWz(aAnYcst.eLbhX59K);
        rfq3aa8.eLbhX59K(i11, iArr2, iArr4, mY3jR2.aXYSYCVY, rfq3aa8.eszJ2B0a, mY3jR2.eszJ2B0a, mY3jR2.eLbhX59K, mY3jR2.zDWsfFRp);
        long j13 = aAnYcst.aXYSYCVY;
        int i14 = (int) (j12 - j13);
        aAnYcst.aXYSYCVY = j13 + ((long) i14);
        aAnYcst.eszJ2B0a -= i14;
        return mY3jRRjljd6i2;
    }

    public void aXYSYCVY(long j10) {
        MY3jR mY3jR;
        if (j10 == -1) {
            return;
        }
        while (true) {
            mY3jR = this.zDWsfFRp;
            if (j10 < mY3jR.aXYSYCVY) {
                break;
            }
            this.eszJ2B0a.zDWsfFRp(mY3jR.eLbhX59K);
            this.zDWsfFRp = this.zDWsfFRp.aXYSYCVY();
        }
        if (this.ivfTYNl.eszJ2B0a < mY3jR.eszJ2B0a) {
            this.ivfTYNl = mY3jR;
        }
    }

    public final int dUI84(int i10) {
        MY3jR mY3jR = this.osx7Pl0E;
        if (mY3jR.eLbhX59K == null) {
            mY3jR.eLbhX59K(this.eszJ2B0a.eLbhX59K(), new MY3jR(this.osx7Pl0E.aXYSYCVY, this.aXYSYCVY));
        }
        return Math.min(i10, (int) (this.osx7Pl0E.aXYSYCVY - this.dUI84));
    }

    public final void eszJ2B0a(MY3jR mY3jR) {
        if (mY3jR.eLbhX59K == null) {
            return;
        }
        this.eszJ2B0a.aXYSYCVY(mY3jR);
        mY3jR.aXYSYCVY();
    }

    public void ivfTYNl(btej7.W7Cnq5 w7Cnq5, BgOcqi.AAnYcst aAnYcst) {
        qLLw0g(this.ivfTYNl, w7Cnq5, aAnYcst, this.eLbhX59K);
    }

    public void mTWLV(t3jmd7k.ZKBAd zKBAd, int i10) {
        while (i10 > 0) {
            int iDUI84 = dUI84(i10);
            MY3jR mY3jR = this.osx7Pl0E;
            zKBAd.zPJpxWz(mY3jR.eLbhX59K.eszJ2B0a, mY3jR.ivfTYNl(this.dUI84), iDUI84);
            i10 -= iDUI84;
            osx7Pl0E(iDUI84);
        }
    }

    public final void osx7Pl0E(int i10) {
        long j10 = this.dUI84 + ((long) i10);
        this.dUI84 = j10;
        MY3jR mY3jR = this.osx7Pl0E;
        if (j10 == mY3jR.aXYSYCVY) {
            this.osx7Pl0E = mY3jR.zDWsfFRp;
        }
    }

    public void q1ORKN(btej7.W7Cnq5 w7Cnq5, BgOcqi.AAnYcst aAnYcst) {
        this.ivfTYNl = qLLw0g(this.ivfTYNl, w7Cnq5, aAnYcst, this.eLbhX59K);
    }

    public void uTIfLNK0() {
        eszJ2B0a(this.zDWsfFRp);
        this.zDWsfFRp.zDWsfFRp(0L, this.aXYSYCVY);
        MY3jR mY3jR = this.zDWsfFRp;
        this.ivfTYNl = mY3jR;
        this.osx7Pl0E = mY3jR;
        this.dUI84 = 0L;
        this.eszJ2B0a.eszJ2B0a();
    }

    public void uYRSwDm() {
        this.ivfTYNl = this.zDWsfFRp;
    }

    public int yxejkub(ay2txtgj.Bv3FS bv3FS, int i10, boolean z10) throws EOFException {
        int iDUI84 = dUI84(i10);
        MY3jR mY3jR = this.osx7Pl0E;
        int i11 = bv3FS.read(mY3jR.eLbhX59K.eszJ2B0a, mY3jR.ivfTYNl(this.dUI84), iDUI84);
        if (i11 != -1) {
            osx7Pl0E(i11);
            return i11;
        }
        if (z10) {
            return -1;
        }
        throw new EOFException();
    }

    public long zDWsfFRp() {
        return this.dUI84;
    }
}
