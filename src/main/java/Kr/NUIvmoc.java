package Kr;

import Or.Db8eU7XV;
import Or.VX4rr;
import kotlin.UByte;
import org.bouncycastle.crypto.AfGFIA;

/* JADX INFO: loaded from: classes5.dex */
public class NUIvmoc implements O5Z56VT6 {
    public Lr.RFQ3AA8 aXYSYCVY;
    public int bsO5Vo;
    public long c1pvtY;
    public byte[] dUI84;
    public Lr.AAnYcst eLbhX59K;
    public org.bouncycastle.crypto.N1vNRFSd eszJ2B0a;
    public boolean ivfTYNl;
    public int jAM6dcNA;
    public byte[] mTWLV;
    public byte[] n84TFkA9;
    public byte[] oZ7qYn;
    public int osx7Pl0E;
    public long oyaOvpOs;
    public byte[] q1ORKN;
    public byte[] qLLw0g;
    public byte[] rJCQt16;
    public byte[] rjljd6i;
    public int rtsRj;
    public long sMxPLer;
    public byte[] uTIfLNK0;
    public byte[] uYRSwDm;
    public byte[] yxejkub;
    public boolean zDWsfFRp;
    public byte[] zPJpxWz;

    public NUIvmoc(org.bouncycastle.crypto.N1vNRFSd n1vNRFSd) {
        this(n1vNRFSd, null);
    }

    private void q1ORKN() {
        if (this.sMxPLer > 0) {
            System.arraycopy(this.yxejkub, 0, this.mTWLV, 0, 16);
            this.c1pvtY = this.sMxPLer;
        }
        int i10 = this.bsO5Vo;
        if (i10 > 0) {
            zPJpxWz(this.mTWLV, this.n84TFkA9, 0, i10);
            this.c1pvtY += (long) this.bsO5Vo;
        }
        if (this.c1pvtY > 0) {
            System.arraycopy(this.mTWLV, 0, this.uYRSwDm, 0, 16);
        }
    }

    public static O5Z56VT6 uTIfLNK0(org.bouncycastle.crypto.N1vNRFSd n1vNRFSd) {
        return new NUIvmoc(n1vNRFSd);
    }

    private void yxejkub(boolean z10) {
        this.eszJ2B0a.reset();
        this.uYRSwDm = new byte[16];
        this.yxejkub = new byte[16];
        this.mTWLV = new byte[16];
        this.n84TFkA9 = new byte[16];
        this.bsO5Vo = 0;
        this.sMxPLer = 0L;
        this.c1pvtY = 0L;
        this.rJCQt16 = wt.MY3jR.oZ7qYn(this.qLLw0g);
        this.jAM6dcNA = -2;
        this.rtsRj = 0;
        this.oyaOvpOs = 0L;
        byte[] bArr = this.q1ORKN;
        if (bArr != null) {
            wt.MY3jR.mK94T(bArr, (byte) 0);
        }
        if (z10) {
            this.uTIfLNK0 = null;
        }
        if (this.zDWsfFRp) {
            this.ivfTYNl = false;
            return;
        }
        byte[] bArr2 = this.rjljd6i;
        if (bArr2 != null) {
            aXYSYCVY(bArr2, 0, bArr2.length);
        }
    }

    @Override // Kr.AAnYcst
    public void aXYSYCVY(byte[] bArr, int i10, int i11) {
        zDWsfFRp();
        int i12 = this.bsO5Vo;
        if (i12 > 0) {
            int i13 = 16 - i12;
            if (i11 < i13) {
                System.arraycopy(bArr, i10, this.n84TFkA9, i12, i11);
                this.bsO5Vo += i11;
                return;
            } else {
                System.arraycopy(bArr, i10, this.n84TFkA9, i12, i13);
                oZ7qYn(this.yxejkub, this.n84TFkA9);
                this.sMxPLer += 16;
                i10 += i13;
                i11 -= i13;
            }
        }
        int i14 = i11 + i10;
        int i15 = i14 - 16;
        while (i10 <= i15) {
            rjljd6i(this.yxejkub, bArr, i10);
            this.sMxPLer += 16;
            i10 += 16;
        }
        int i16 = i14 - i10;
        this.bsO5Vo = i16;
        System.arraycopy(bArr, i10, this.n84TFkA9, 0, i16);
    }

    public final void dUI84(byte[] bArr, byte[] bArr2, int i10) {
        for (int i11 = 0; i11 < i10; i11 += 16) {
            zPJpxWz(bArr, bArr2, i11, Math.min(i10 - i11, 16));
        }
    }

    @Override // Kr.AAnYcst
    public int doFinal(byte[] bArr, int i10) throws org.bouncycastle.crypto.PGzD6265 {
        NUIvmoc nUIvmoc;
        byte[] bArr2;
        int i11;
        zDWsfFRp();
        if (this.oyaOvpOs == 0) {
            q1ORKN();
        }
        int i12 = this.rtsRj;
        if (!this.zDWsfFRp) {
            int i13 = this.osx7Pl0E;
            if (i12 < i13) {
                throw new org.bouncycastle.crypto.PGzD6265("data too short");
            }
            i12 -= i13;
            if (bArr.length - i10 < i12) {
                throw new AfGFIA("Output buffer too short");
            }
        } else if (bArr.length - i10 < this.osx7Pl0E + i12) {
            throw new AfGFIA("Output buffer too short");
        }
        int i14 = i12;
        if (i14 > 0) {
            nUIvmoc = this;
            bArr2 = bArr;
            i11 = i10;
            nUIvmoc.uYRSwDm(this.q1ORKN, 0, i14, bArr2, i11);
        } else {
            nUIvmoc = this;
            bArr2 = bArr;
            i11 = i10;
        }
        long j10 = nUIvmoc.sMxPLer;
        int i15 = nUIvmoc.bsO5Vo;
        long j11 = j10 + ((long) i15);
        nUIvmoc.sMxPLer = j11;
        if (j11 > nUIvmoc.c1pvtY) {
            if (i15 > 0) {
                zPJpxWz(nUIvmoc.yxejkub, nUIvmoc.n84TFkA9, 0, i15);
            }
            if (nUIvmoc.c1pvtY > 0) {
                Lr.LNd998w.mTWLV(nUIvmoc.yxejkub, nUIvmoc.mTWLV);
            }
            long j12 = ((nUIvmoc.oyaOvpOs * 8) + 127) >>> 7;
            byte[] bArr3 = new byte[16];
            if (nUIvmoc.eLbhX59K == null) {
                Lr.MY3jR mY3jR = new Lr.MY3jR();
                nUIvmoc.eLbhX59K = mY3jR;
                mY3jR.eszJ2B0a(nUIvmoc.zPJpxWz);
            }
            nUIvmoc.eLbhX59K.aXYSYCVY(j12, bArr3);
            Lr.LNd998w.rjljd6i(nUIvmoc.yxejkub, bArr3);
            Lr.LNd998w.mTWLV(nUIvmoc.uYRSwDm, nUIvmoc.yxejkub);
        }
        byte[] bArr4 = new byte[16];
        wt.SFMiYa.oyaOvpOs(nUIvmoc.sMxPLer * 8, bArr4, 0);
        wt.SFMiYa.oyaOvpOs(nUIvmoc.oyaOvpOs * 8, bArr4, 8);
        oZ7qYn(nUIvmoc.uYRSwDm, bArr4);
        byte[] bArr5 = new byte[16];
        nUIvmoc.eszJ2B0a.eLbhX59K(nUIvmoc.qLLw0g, 0, bArr5, 0);
        Lr.LNd998w.mTWLV(bArr5, nUIvmoc.uYRSwDm);
        int i16 = nUIvmoc.osx7Pl0E;
        byte[] bArr6 = new byte[i16];
        nUIvmoc.uTIfLNK0 = bArr6;
        System.arraycopy(bArr5, 0, bArr6, 0, i16);
        if (nUIvmoc.zDWsfFRp) {
            System.arraycopy(nUIvmoc.uTIfLNK0, 0, bArr2, nUIvmoc.rtsRj + i11, nUIvmoc.osx7Pl0E);
            i14 += nUIvmoc.osx7Pl0E;
        } else {
            int i17 = nUIvmoc.osx7Pl0E;
            byte[] bArr7 = new byte[i17];
            System.arraycopy(nUIvmoc.q1ORKN, i14, bArr7, 0, i17);
            if (!wt.MY3jR.n84TFkA9(nUIvmoc.uTIfLNK0, bArr7)) {
                throw new org.bouncycastle.crypto.PGzD6265("mac check in GCM failed");
            }
        }
        yxejkub(false);
        return i14;
    }

    @Override // Kr.AAnYcst
    public void eLbhX59K(byte b10) {
        zDWsfFRp();
        byte[] bArr = this.n84TFkA9;
        int i10 = this.bsO5Vo;
        bArr[i10] = b10;
        int i11 = i10 + 1;
        this.bsO5Vo = i11;
        if (i11 == 16) {
            oZ7qYn(this.yxejkub, bArr);
            this.bsO5Vo = 0;
            this.sMxPLer += 16;
        }
    }

    @Override // Kr.AAnYcst
    public byte[] eszJ2B0a() {
        byte[] bArr = this.uTIfLNK0;
        return bArr == null ? new byte[this.osx7Pl0E] : wt.MY3jR.oZ7qYn(bArr);
    }

    @Override // Kr.AAnYcst
    public String getAlgorithmName() {
        return this.eszJ2B0a.getAlgorithmName() + "/GCM";
    }

    @Override // Kr.AAnYcst
    public int getOutputSize(int i10) {
        int i11 = i10 + this.rtsRj;
        if (this.zDWsfFRp) {
            return i11 + this.osx7Pl0E;
        }
        int i12 = this.osx7Pl0E;
        if (i11 < i12) {
            return 0;
        }
        return i11 - i12;
    }

    @Override // Kr.MY3jR
    public org.bouncycastle.crypto.N1vNRFSd getUnderlyingCipher() {
        return this.eszJ2B0a;
    }

    @Override // Kr.AAnYcst
    public int getUpdateOutputSize(int i10) {
        int i11 = i10 + this.rtsRj;
        if (!this.zDWsfFRp) {
            int i12 = this.osx7Pl0E;
            if (i11 < i12) {
                return 0;
            }
            i11 -= i12;
        }
        return i11 - (i11 % 16);
    }

    @Override // Kr.AAnYcst
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        byte[] bArrEszJ2B0a;
        VX4rr vX4rrAXYSYCVY;
        byte[] bArr;
        this.zDWsfFRp = z10;
        this.uTIfLNK0 = null;
        this.ivfTYNl = true;
        if (jqavh instanceof Or.MY3jR) {
            Or.MY3jR mY3jR = (Or.MY3jR) jqavh;
            bArrEszJ2B0a = mY3jR.zDWsfFRp();
            this.rjljd6i = mY3jR.eszJ2B0a();
            int iELbhX59K = mY3jR.eLbhX59K();
            if (iELbhX59K < 32 || iELbhX59K > 128 || iELbhX59K % 8 != 0) {
                throw new IllegalArgumentException("Invalid value for MAC size: " + iELbhX59K);
            }
            this.osx7Pl0E = iELbhX59K / 8;
            vX4rrAXYSYCVY = mY3jR.aXYSYCVY();
        } else {
            if (!(jqavh instanceof Db8eU7XV)) {
                throw new IllegalArgumentException("invalid parameters passed to GCM");
            }
            Db8eU7XV db8eU7XV = (Db8eU7XV) jqavh;
            bArrEszJ2B0a = db8eU7XV.eszJ2B0a();
            this.rjljd6i = null;
            this.osx7Pl0E = 16;
            vX4rrAXYSYCVY = (VX4rr) db8eU7XV.aXYSYCVY();
        }
        this.q1ORKN = new byte[z10 ? 16 : this.osx7Pl0E + 16];
        if (bArrEszJ2B0a == null || bArrEszJ2B0a.length < 1) {
            throw new IllegalArgumentException("IV must be at least 1 byte");
        }
        if (z10 && (bArr = this.oZ7qYn) != null && wt.MY3jR.eLbhX59K(bArr, bArrEszJ2B0a)) {
            if (vX4rrAXYSYCVY == null) {
                throw new IllegalArgumentException("cannot reuse nonce for GCM encryption");
            }
            byte[] bArr2 = this.dUI84;
            if (bArr2 != null && wt.MY3jR.eLbhX59K(bArr2, vX4rrAXYSYCVY.aXYSYCVY())) {
                throw new IllegalArgumentException("cannot reuse nonce for GCM encryption");
            }
        }
        this.oZ7qYn = bArrEszJ2B0a;
        if (vX4rrAXYSYCVY != null) {
            this.dUI84 = vX4rrAXYSYCVY.aXYSYCVY();
        }
        if (vX4rrAXYSYCVY != null) {
            this.eszJ2B0a.init(true, vX4rrAXYSYCVY);
            byte[] bArr3 = new byte[16];
            this.zPJpxWz = bArr3;
            this.eszJ2B0a.eLbhX59K(bArr3, 0, bArr3, 0);
            this.aXYSYCVY.eszJ2B0a(this.zPJpxWz);
            this.eLbhX59K = null;
        } else if (this.zPJpxWz == null) {
            throw new IllegalArgumentException("Key must be specified in initial init");
        }
        byte[] bArr4 = new byte[16];
        this.qLLw0g = bArr4;
        byte[] bArr5 = this.oZ7qYn;
        if (bArr5.length == 12) {
            System.arraycopy(bArr5, 0, bArr4, 0, bArr5.length);
            this.qLLw0g[15] = 1;
        } else {
            dUI84(bArr4, bArr5, bArr5.length);
            byte[] bArr6 = new byte[16];
            wt.SFMiYa.oyaOvpOs(((long) this.oZ7qYn.length) * 8, bArr6, 8);
            oZ7qYn(this.qLLw0g, bArr6);
        }
        this.uYRSwDm = new byte[16];
        this.yxejkub = new byte[16];
        this.mTWLV = new byte[16];
        this.n84TFkA9 = new byte[16];
        this.bsO5Vo = 0;
        this.sMxPLer = 0L;
        this.c1pvtY = 0L;
        this.rJCQt16 = wt.MY3jR.oZ7qYn(this.qLLw0g);
        this.jAM6dcNA = -2;
        this.rtsRj = 0;
        this.oyaOvpOs = 0L;
        byte[] bArr7 = this.rjljd6i;
        if (bArr7 != null) {
            aXYSYCVY(bArr7, 0, bArr7.length);
        }
    }

    public final void ivfTYNl(byte[] bArr, int i10, byte[] bArr2, int i11) {
        if (bArr2.length - i11 < 16) {
            throw new AfGFIA("Output buffer too short");
        }
        if (this.oyaOvpOs == 0) {
            q1ORKN();
        }
        byte[] bArr3 = new byte[16];
        qLLw0g(bArr3);
        rjljd6i(this.uYRSwDm, bArr, i10);
        Lr.LNd998w.yxejkub(bArr3, 0, bArr, i10, bArr2, i11);
        this.oyaOvpOs += 16;
    }

    public final void oZ7qYn(byte[] bArr, byte[] bArr2) {
        Lr.LNd998w.mTWLV(bArr, bArr2);
        this.aXYSYCVY.aXYSYCVY(bArr);
    }

    public final void osx7Pl0E(byte[] bArr, int i10, byte[] bArr2, int i11) {
        if (bArr2.length - i11 < 16) {
            throw new AfGFIA("Output buffer too short");
        }
        if (this.oyaOvpOs == 0) {
            q1ORKN();
        }
        byte[] bArr3 = new byte[16];
        qLLw0g(bArr3);
        Lr.LNd998w.rJCQt16(bArr3, bArr, i10);
        oZ7qYn(this.uYRSwDm, bArr3);
        System.arraycopy(bArr3, 0, bArr2, i11, 16);
        this.oyaOvpOs += 16;
    }

    @Override // Kr.AAnYcst
    public int processByte(byte b10, byte[] bArr, int i10) {
        zDWsfFRp();
        byte[] bArr2 = this.q1ORKN;
        int i11 = this.rtsRj;
        bArr2[i11] = b10;
        int i12 = i11 + 1;
        this.rtsRj = i12;
        if (i12 != bArr2.length) {
            return 0;
        }
        if (this.zDWsfFRp) {
            osx7Pl0E(bArr2, 0, bArr, i10);
            this.rtsRj = 0;
        } else {
            ivfTYNl(bArr2, 0, bArr, i10);
            byte[] bArr3 = this.q1ORKN;
            System.arraycopy(bArr3, 16, bArr3, 0, this.osx7Pl0E);
            this.rtsRj = this.osx7Pl0E;
        }
        return 16;
    }

    @Override // Kr.AAnYcst
    public int processBytes(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        int i13;
        zDWsfFRp();
        if (bArr.length - i10 < i11) {
            throw new org.bouncycastle.crypto.AXWzg4r("Input buffer too short");
        }
        int i14 = 16;
        if (this.zDWsfFRp) {
            int i15 = this.rtsRj;
            if (i15 > 0) {
                int i16 = 16 - i15;
                if (i11 < i16) {
                    System.arraycopy(bArr, i10, this.q1ORKN, i15, i11);
                } else {
                    System.arraycopy(bArr, i10, this.q1ORKN, i15, i16);
                    osx7Pl0E(this.q1ORKN, 0, bArr2, i12);
                    i10 += i16;
                    i11 -= i16;
                }
            } else {
                i14 = 0;
            }
            int i17 = i11 + i10;
            int i18 = i17 - 16;
            while (i10 <= i18) {
                osx7Pl0E(bArr, i10, bArr2, i12 + i14);
                i10 += 16;
                i14 += 16;
            }
            int i19 = i17 - i10;
            this.rtsRj = i19;
            System.arraycopy(bArr, i10, this.q1ORKN, 0, i19);
            return i14;
        }
        byte[] bArr3 = this.q1ORKN;
        int length = bArr3.length;
        int i20 = this.rtsRj;
        int i21 = length - i20;
        if (i11 >= i21) {
            if (i20 >= 16) {
                ivfTYNl(bArr3, 0, bArr2, i12);
                byte[] bArr4 = this.q1ORKN;
                int i22 = this.rtsRj - 16;
                this.rtsRj = i22;
                System.arraycopy(bArr4, 16, bArr4, 0, i22);
                if (i11 < i21 + 16) {
                    System.arraycopy(bArr, i10, this.q1ORKN, this.rtsRj, i11);
                    this.rtsRj += i11;
                    return 16;
                }
                i13 = 16;
            } else {
                i13 = 0;
            }
            byte[] bArr5 = this.q1ORKN;
            int length2 = (i11 + i10) - bArr5.length;
            int i23 = this.rtsRj;
            int i24 = 16 - i23;
            System.arraycopy(bArr, i10, bArr5, i23, i24);
            ivfTYNl(this.q1ORKN, 0, bArr2, i12 + i13);
            int i25 = i10 + i24;
            int i26 = i13 + 16;
            while (i25 <= length2) {
                ivfTYNl(bArr, i25, bArr2, i12 + i26);
                i25 += 16;
                i26 += 16;
            }
            byte[] bArr6 = this.q1ORKN;
            int length3 = (bArr6.length + length2) - i25;
            this.rtsRj = length3;
            System.arraycopy(bArr, i25, bArr6, 0, length3);
            return i26;
        }
        System.arraycopy(bArr, i10, bArr3, i20, i11);
        this.rtsRj += i11;
        return 0;
    }

    public final void qLLw0g(byte[] bArr) {
        int i10 = this.jAM6dcNA;
        if (i10 == 0) {
            throw new IllegalStateException("Attempt to process too many blocks");
        }
        this.jAM6dcNA = i10 - 1;
        byte[] bArr2 = this.rJCQt16;
        int i11 = (bArr2[15] & UByte.MAX_VALUE) + 1;
        bArr2[15] = (byte) i11;
        int i12 = (i11 >>> 8) + (bArr2[14] & UByte.MAX_VALUE);
        bArr2[14] = (byte) i12;
        int i13 = (i12 >>> 8) + (bArr2[13] & UByte.MAX_VALUE);
        bArr2[13] = (byte) i13;
        bArr2[12] = (byte) ((i13 >>> 8) + (bArr2[12] & UByte.MAX_VALUE));
        this.eszJ2B0a.eLbhX59K(bArr2, 0, bArr, 0);
    }

    @Override // Kr.AAnYcst
    public void reset() {
        yxejkub(true);
    }

    public final void rjljd6i(byte[] bArr, byte[] bArr2, int i10) {
        Lr.LNd998w.rJCQt16(bArr, bArr2, i10);
        this.aXYSYCVY.aXYSYCVY(bArr);
    }

    public final void uYRSwDm(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        byte[] bArr3 = new byte[16];
        qLLw0g(bArr3);
        if (this.zDWsfFRp) {
            Lr.LNd998w.uYRSwDm(bArr, i10, bArr3, 0, i11);
            zPJpxWz(this.uYRSwDm, bArr, i10, i11);
        } else {
            zPJpxWz(this.uYRSwDm, bArr, i10, i11);
            Lr.LNd998w.uYRSwDm(bArr, i10, bArr3, 0, i11);
        }
        System.arraycopy(bArr, i10, bArr2, i12, i11);
        this.oyaOvpOs += (long) i11;
    }

    public final void zDWsfFRp() {
        if (this.ivfTYNl) {
            return;
        }
        if (!this.zDWsfFRp) {
            throw new IllegalStateException("GCM cipher needs to be initialised");
        }
        throw new IllegalStateException("GCM cipher cannot be reused for encryption");
    }

    public final void zPJpxWz(byte[] bArr, byte[] bArr2, int i10, int i11) {
        Lr.LNd998w.jAM6dcNA(bArr, bArr2, i10, i11);
        this.aXYSYCVY.aXYSYCVY(bArr);
    }

    public NUIvmoc(org.bouncycastle.crypto.N1vNRFSd n1vNRFSd, Lr.RFQ3AA8 rfq3aa8) {
        if (n1vNRFSd.eszJ2B0a() != 16) {
            throw new IllegalArgumentException("cipher required with a block size of 16.");
        }
        rfq3aa8 = rfq3aa8 == null ? new Lr.N1vNRFSd() : rfq3aa8;
        this.eszJ2B0a = n1vNRFSd;
        this.aXYSYCVY = rfq3aa8;
    }
}
