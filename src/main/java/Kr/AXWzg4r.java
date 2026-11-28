package Kr;

import Or.Db8eU7XV;
import Or.VX4rr;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: classes5.dex */
public class AXWzg4r implements Kr.MY3jR {
    public final Lr.RFQ3AA8 aXYSYCVY;
    public AAnYcst dUI84;
    public final byte[] eLbhX59K;
    public final org.bouncycastle.crypto.N1vNRFSd eszJ2B0a;
    public final RFQ3AA8 ivfTYNl;
    public AAnYcst oZ7qYn;
    public final RFQ3AA8 osx7Pl0E;
    public int q1ORKN;
    public byte[] qLLw0g;
    public boolean rjljd6i;
    public byte[] uTIfLNK0;
    public final byte[] zDWsfFRp;
    public byte[] zPJpxWz;

    public static class AAnYcst extends ByteArrayOutputStream {
        public void eszJ2B0a() {
            wt.MY3jR.mK94T(ivfTYNl(), (byte) 0);
        }

        public byte[] ivfTYNl() {
            return ((ByteArrayOutputStream) this).buf;
        }
    }

    public class RFQ3AA8 {
        public final byte[] aXYSYCVY;
        public int eLbhX59K;
        public final byte[] eszJ2B0a;
        public long zDWsfFRp;

        public RFQ3AA8() {
            this.eszJ2B0a = new byte[16];
            this.aXYSYCVY = new byte[1];
        }

        public long aXYSYCVY() {
            return this.zDWsfFRp;
        }

        public void eLbhX59K() {
            this.eLbhX59K = 0;
            this.zDWsfFRp = 0L;
        }

        public void eszJ2B0a() {
            if (this.eLbhX59K > 0) {
                wt.MY3jR.mK94T(AXWzg4r.this.zDWsfFRp, (byte) 0);
                AXWzg4r.mTWLV(this.eszJ2B0a, 0, this.eLbhX59K, AXWzg4r.this.zDWsfFRp);
                AXWzg4r aXWzg4r = AXWzg4r.this;
                aXWzg4r.rJCQt16(aXWzg4r.zDWsfFRp);
            }
        }

        public void ivfTYNl(byte[] bArr, int i10, int i11) {
            int i12;
            int i13 = this.eLbhX59K;
            int i14 = 16 - i13;
            if (i13 <= 0 || i11 < i14) {
                i12 = i11;
                i14 = 0;
            } else {
                System.arraycopy(bArr, i10, this.eszJ2B0a, i13, i14);
                AXWzg4r.mTWLV(this.eszJ2B0a, 0, 16, AXWzg4r.this.zDWsfFRp);
                AXWzg4r aXWzg4r = AXWzg4r.this;
                aXWzg4r.rJCQt16(aXWzg4r.zDWsfFRp);
                i12 = i11 - i14;
                this.eLbhX59K = 0;
            }
            while (i12 >= 16) {
                AXWzg4r.mTWLV(bArr, i10 + i14, 16, AXWzg4r.this.zDWsfFRp);
                AXWzg4r aXWzg4r2 = AXWzg4r.this;
                aXWzg4r2.rJCQt16(aXWzg4r2.zDWsfFRp);
                i14 += 16;
                i12 -= 16;
            }
            if (i12 > 0) {
                System.arraycopy(bArr, i10 + i14, this.eszJ2B0a, this.eLbhX59K, i12);
                this.eLbhX59K += i12;
            }
            this.zDWsfFRp += (long) i11;
        }

        public void zDWsfFRp(byte b10) {
            byte[] bArr = this.aXYSYCVY;
            bArr[0] = b10;
            ivfTYNl(bArr, 0, 1);
        }
    }

    public AXWzg4r(org.bouncycastle.crypto.N1vNRFSd n1vNRFSd) {
        this(n1vNRFSd, new Lr.N1vNRFSd());
    }

    public static void bsO5Vo(byte[] bArr, byte[] bArr2) {
        for (int i10 = 0; i10 < 16; i10++) {
            bArr[i10] = (byte) (bArr[i10] ^ bArr2[i10]);
        }
    }

    public static int dUI84(byte[] bArr) {
        if (bArr == null) {
            return 0;
        }
        return bArr.length;
    }

    public static void mTWLV(byte[] bArr, int i10, int i11, byte[] bArr2) {
        int i12 = 0;
        int i13 = 15;
        while (i12 < i11) {
            bArr2[i13] = bArr[i10 + i12];
            i12++;
            i13--;
        }
    }

    public static void oyaOvpOs(byte[] bArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < 16; i11++) {
            byte b10 = bArr[i11];
            bArr[i11] = (byte) (i10 | ((b10 >> 1) & 127));
            i10 = (b10 & 1) == 0 ? 0 : -128;
        }
        if (i10 != 0) {
            bArr[0] = (byte) (bArr[0] ^ (-31));
        }
    }

    public static void rtsRj(byte[] bArr) {
        for (int i10 = 0; i10 < 4; i10++) {
            byte b10 = (byte) (bArr[i10] + 1);
            bArr[i10] = b10;
            if (b10 != 0) {
                return;
            }
        }
    }

    public static void sMxPLer(byte[] bArr, byte[] bArr2, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            bArr[i12] = (byte) (bArr[i12] ^ bArr2[i12 + i10]);
        }
    }

    public static void zPJpxWz(byte[] bArr, int i10, int i11, boolean z10) {
        int iDUI84 = dUI84(bArr);
        int i12 = i10 + i11;
        if (i11 < 0 || i10 < 0 || i12 < 0 || i12 > iDUI84) {
            if (!z10) {
                throw new org.bouncycastle.crypto.AXWzg4r("Input buffer too short.");
            }
        }
    }

    @Override // Kr.AAnYcst
    public void aXYSYCVY(byte[] bArr, int i10, int i11) {
        rjljd6i(i11);
        zPJpxWz(bArr, i10, i11, false);
        this.ivfTYNl.ivfTYNl(bArr, i10, i11);
    }

    @Override // Kr.AAnYcst
    public int doFinal(byte[] bArr, int i10) throws IOException, org.bouncycastle.crypto.PGzD6265 {
        qLLw0g(0);
        zPJpxWz(bArr, i10, getOutputSize(0), true);
        if (!this.rjljd6i) {
            uTIfLNK0();
            int size = this.dUI84.size();
            System.arraycopy(this.dUI84.ivfTYNl(), 0, bArr, i10, size);
            n84TFkA9();
            return size;
        }
        byte[] bArrOZ7qYn = oZ7qYn();
        int iYxejkub = yxejkub(bArrOZ7qYn, bArr, i10) + 16;
        System.arraycopy(bArrOZ7qYn, 0, bArr, i10 + this.dUI84.size(), 16);
        byte[] bArr2 = this.uTIfLNK0;
        System.arraycopy(bArrOZ7qYn, 0, bArr2, 0, bArr2.length);
        n84TFkA9();
        return iYxejkub;
    }

    @Override // Kr.AAnYcst
    public byte[] eszJ2B0a() {
        return wt.MY3jR.oZ7qYn(this.uTIfLNK0);
    }

    @Override // Kr.AAnYcst
    public String getAlgorithmName() {
        return this.eszJ2B0a.getAlgorithmName() + "-GCM-SIV";
    }

    @Override // Kr.AAnYcst
    public int getOutputSize(int i10) {
        if (this.rjljd6i) {
            return i10 + this.dUI84.size() + 16;
        }
        int size = i10 + this.oZ7qYn.size();
        if (size > 16) {
            return size - 16;
        }
        return 0;
    }

    @Override // Kr.MY3jR
    public org.bouncycastle.crypto.N1vNRFSd getUnderlyingCipher() {
        return this.eszJ2B0a;
    }

    @Override // Kr.AAnYcst
    public int getUpdateOutputSize(int i10) {
        return 0;
    }

    @Override // Kr.AAnYcst
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        byte[] bArrEszJ2B0a;
        VX4rr vX4rrAXYSYCVY;
        byte[] bArrEszJ2B0a2;
        if (jqavh instanceof Or.MY3jR) {
            Or.MY3jR mY3jR = (Or.MY3jR) jqavh;
            bArrEszJ2B0a2 = mY3jR.eszJ2B0a();
            bArrEszJ2B0a = mY3jR.zDWsfFRp();
            vX4rrAXYSYCVY = mY3jR.aXYSYCVY();
        } else {
            if (!(jqavh instanceof Db8eU7XV)) {
                throw new IllegalArgumentException("invalid parameters passed to GCM-SIV");
            }
            Db8eU7XV db8eU7XV = (Db8eU7XV) jqavh;
            bArrEszJ2B0a = db8eU7XV.eszJ2B0a();
            vX4rrAXYSYCVY = (VX4rr) db8eU7XV.aXYSYCVY();
            bArrEszJ2B0a2 = null;
        }
        if (bArrEszJ2B0a == null || bArrEszJ2B0a.length != 12) {
            throw new IllegalArgumentException("Invalid nonce");
        }
        if (vX4rrAXYSYCVY == null || !(vX4rrAXYSYCVY.eLbhX59K() == 16 || vX4rrAXYSYCVY.eLbhX59K() == 32)) {
            throw new IllegalArgumentException("Invalid key");
        }
        this.rjljd6i = z10;
        this.zPJpxWz = bArrEszJ2B0a2;
        this.qLLw0g = bArrEszJ2B0a;
        uYRSwDm(vX4rrAXYSYCVY);
        n84TFkA9();
    }

    public final void jAM6dcNA() {
        byte[] bArr = new byte[16];
        wt.SFMiYa.oyaOvpOs(this.osx7Pl0E.aXYSYCVY() * 8, bArr, 0);
        wt.SFMiYa.oyaOvpOs(this.ivfTYNl.aXYSYCVY() * 8, bArr, 8);
        rJCQt16(bArr);
    }

    public final void n84TFkA9() {
        AAnYcst aAnYcst = this.dUI84;
        if (aAnYcst != null) {
            aAnYcst.eszJ2B0a();
        }
        this.ivfTYNl.eLbhX59K();
        this.osx7Pl0E.eLbhX59K();
        this.dUI84 = new AAnYcst();
        this.oZ7qYn = this.rjljd6i ? null : new AAnYcst();
        this.q1ORKN &= -3;
        wt.MY3jR.mK94T(this.eLbhX59K, (byte) 0);
        byte[] bArr = this.zPJpxWz;
        if (bArr != null) {
            this.ivfTYNl.ivfTYNl(bArr, 0, bArr.length);
        }
    }

    public final byte[] oZ7qYn() {
        this.osx7Pl0E.eszJ2B0a();
        byte[] bArrQ1ORKN = q1ORKN();
        byte[] bArr = new byte[16];
        for (int i10 = 0; i10 < 12; i10++) {
            bArrQ1ORKN[i10] = (byte) (bArrQ1ORKN[i10] ^ this.qLLw0g[i10]);
        }
        bArrQ1ORKN[15] = (byte) (bArrQ1ORKN[15] & ByteCompanionObject.MAX_VALUE);
        this.eszJ2B0a.eLbhX59K(bArrQ1ORKN, 0, bArr, 0);
        return bArr;
    }

    @Override // Kr.AAnYcst
    public int processByte(byte b10, byte[] bArr, int i10) throws IOException {
        qLLw0g(1);
        if (!this.rjljd6i) {
            this.oZ7qYn.write(b10);
            return 0;
        }
        this.dUI84.write(b10);
        this.osx7Pl0E.zDWsfFRp(b10);
        return 0;
    }

    @Override // Kr.AAnYcst
    public int processBytes(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws IOException {
        qLLw0g(i11);
        zPJpxWz(bArr, i10, i11, false);
        if (this.rjljd6i) {
            this.dUI84.write(bArr, i10, i11);
            this.osx7Pl0E.ivfTYNl(bArr, i10, i11);
        } else {
            this.oZ7qYn.write(bArr, i10, i11);
        }
        return 0;
    }

    public final byte[] q1ORKN() {
        byte[] bArr = new byte[16];
        jAM6dcNA();
        mTWLV(this.eLbhX59K, 0, 16, bArr);
        return bArr;
    }

    public final void qLLw0g(int i10) {
        long j10;
        int i11 = this.q1ORKN;
        if ((i11 & 1) == 0) {
            throw new IllegalStateException("Cipher is not initialised");
        }
        if ((i11 & 2) == 0) {
            this.ivfTYNl.eszJ2B0a();
            this.q1ORKN |= 2;
        }
        long size = this.dUI84.size();
        if (this.rjljd6i) {
            j10 = 2147483623;
        } else {
            size = this.oZ7qYn.size();
            j10 = 2147483639;
        }
        if (size - Long.MIN_VALUE > (j10 - ((long) i10)) - Long.MIN_VALUE) {
            throw new IllegalStateException("byte count exceeded");
        }
    }

    public final void rJCQt16(byte[] bArr) {
        bsO5Vo(this.eLbhX59K, bArr);
        this.aXYSYCVY.aXYSYCVY(this.eLbhX59K);
    }

    @Override // Kr.AAnYcst
    public void reset() {
        n84TFkA9();
    }

    public final void rjljd6i(int i10) {
        int i11 = this.q1ORKN;
        if ((i11 & 1) == 0) {
            throw new IllegalStateException("Cipher is not initialised");
        }
        if ((i11 & 2) != 0) {
            throw new IllegalStateException("AEAD data cannot be processed after ordinary data");
        }
        if (this.ivfTYNl.aXYSYCVY() - Long.MIN_VALUE > ((long) (2147483623 - i10)) - Long.MIN_VALUE) {
            throw new IllegalStateException("AEAD byte count exceeded");
        }
    }

    public final void uTIfLNK0() throws IOException, org.bouncycastle.crypto.PGzD6265 {
        byte[] bArrIvfTYNl = this.oZ7qYn.ivfTYNl();
        int size = this.oZ7qYn.size();
        int i10 = size - 16;
        if (i10 < 0) {
            throw new org.bouncycastle.crypto.PGzD6265("Data too short");
        }
        byte[] bArrC1pvtY = wt.MY3jR.c1pvtY(bArrIvfTYNl, i10, size);
        byte[] bArrOZ7qYn = wt.MY3jR.oZ7qYn(bArrC1pvtY);
        bArrOZ7qYn[15] = (byte) (bArrOZ7qYn[15] | ByteCompanionObject.MIN_VALUE);
        byte[] bArr = new byte[16];
        int i11 = 0;
        while (i10 > 0) {
            this.eszJ2B0a.eLbhX59K(bArrOZ7qYn, 0, bArr, 0);
            int iMin = Math.min(16, i10);
            sMxPLer(bArr, bArrIvfTYNl, i11, iMin);
            this.dUI84.write(bArr, 0, iMin);
            this.osx7Pl0E.ivfTYNl(bArr, 0, iMin);
            i10 -= iMin;
            i11 += iMin;
            rtsRj(bArrOZ7qYn);
        }
        byte[] bArrOZ7qYn2 = oZ7qYn();
        if (!wt.MY3jR.n84TFkA9(bArrOZ7qYn2, bArrC1pvtY)) {
            reset();
            throw new org.bouncycastle.crypto.PGzD6265("mac check failed");
        }
        byte[] bArr2 = this.uTIfLNK0;
        System.arraycopy(bArrOZ7qYn2, 0, bArr2, 0, bArr2.length);
    }

    public final void uYRSwDm(VX4rr vX4rr) {
        byte[] bArr = new byte[16];
        byte[] bArr2 = new byte[16];
        byte[] bArr3 = new byte[16];
        int iELbhX59K = vX4rr.eLbhX59K();
        byte[] bArr4 = new byte[iELbhX59K];
        System.arraycopy(this.qLLw0g, 0, bArr, 4, 12);
        this.eszJ2B0a.init(true, vX4rr);
        this.eszJ2B0a.eLbhX59K(bArr, 0, bArr2, 0);
        System.arraycopy(bArr2, 0, bArr3, 0, 8);
        bArr[0] = (byte) (bArr[0] + 1);
        this.eszJ2B0a.eLbhX59K(bArr, 0, bArr2, 0);
        System.arraycopy(bArr2, 0, bArr3, 8, 8);
        bArr[0] = (byte) (bArr[0] + 1);
        this.eszJ2B0a.eLbhX59K(bArr, 0, bArr2, 0);
        System.arraycopy(bArr2, 0, bArr4, 0, 8);
        bArr[0] = (byte) (bArr[0] + 1);
        this.eszJ2B0a.eLbhX59K(bArr, 0, bArr2, 0);
        System.arraycopy(bArr2, 0, bArr4, 8, 8);
        if (iELbhX59K == 32) {
            bArr[0] = (byte) (bArr[0] + 1);
            this.eszJ2B0a.eLbhX59K(bArr, 0, bArr2, 0);
            System.arraycopy(bArr2, 0, bArr4, 16, 8);
            bArr[0] = (byte) (bArr[0] + 1);
            this.eszJ2B0a.eLbhX59K(bArr, 0, bArr2, 0);
            System.arraycopy(bArr2, 0, bArr4, 24, 8);
        }
        this.eszJ2B0a.init(true, new VX4rr(bArr4));
        mTWLV(bArr3, 0, 16, bArr2);
        oyaOvpOs(bArr2);
        this.aXYSYCVY.eszJ2B0a(bArr2);
        this.q1ORKN |= 1;
    }

    public final int yxejkub(byte[] bArr, byte[] bArr2, int i10) {
        byte[] bArrIvfTYNl = this.dUI84.ivfTYNl();
        byte[] bArrOZ7qYn = wt.MY3jR.oZ7qYn(bArr);
        bArrOZ7qYn[15] = (byte) (bArrOZ7qYn[15] | ByteCompanionObject.MIN_VALUE);
        byte[] bArr3 = new byte[16];
        int size = this.dUI84.size();
        int i11 = 0;
        while (size > 0) {
            this.eszJ2B0a.eLbhX59K(bArrOZ7qYn, 0, bArr3, 0);
            int iMin = Math.min(16, size);
            sMxPLer(bArr3, bArrIvfTYNl, i11, iMin);
            System.arraycopy(bArr3, 0, bArr2, i10 + i11, iMin);
            size -= iMin;
            i11 += iMin;
            rtsRj(bArrOZ7qYn);
        }
        return this.dUI84.size();
    }

    public AXWzg4r(org.bouncycastle.crypto.N1vNRFSd n1vNRFSd, Lr.RFQ3AA8 rfq3aa8) {
        this.eLbhX59K = new byte[16];
        this.zDWsfFRp = new byte[16];
        this.uTIfLNK0 = new byte[16];
        if (n1vNRFSd.eszJ2B0a() != 16) {
            throw new IllegalArgumentException("Cipher required with a block size of 16.");
        }
        this.eszJ2B0a = n1vNRFSd;
        this.aXYSYCVY = rfq3aa8;
        this.ivfTYNl = new RFQ3AA8();
        this.osx7Pl0E = new RFQ3AA8();
    }
}
