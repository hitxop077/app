package Er;

import java.util.Iterator;
import java.util.Stack;
import org.bouncycastle.crypto.Kuh1mAB7;

/* JADX INFO: loaded from: classes5.dex */
public class RFQ3AA8 implements org.bouncycastle.crypto.IMpOqqn, wt.Lx1jI, Kuh1mAB7 {
    public static final byte[] jAM6dcNA = {2, 6, 3, 10, 7, 0, 4, 13, 1, 11, 12, 5, 9, 14, 15, 8};
    public static final int[] rtsRj = {1779033703, -1150833019, 1013904242, -1521486534, 1359893119, -1694144372, 528734635, 1541459225};
    public final int[] aXYSYCVY;
    public final Stack dUI84;
    public final int[] eLbhX59K;
    public final byte[] eszJ2B0a;
    public final int[] ivfTYNl;
    public int mTWLV;
    public final int oZ7qYn;
    public final byte[] osx7Pl0E;
    public int q1ORKN;
    public int qLLw0g;
    public final org.bouncycastle.crypto.SFMiYa rJCQt16;
    public boolean rjljd6i;
    public int uTIfLNK0;
    public long uYRSwDm;
    public int yxejkub;
    public final int[] zDWsfFRp;
    public long zPJpxWz;

    public RFQ3AA8(int i10) {
        this(i10 <= 100 ? i10 * 8 : i10, org.bouncycastle.crypto.SFMiYa.ANY);
    }

    @Override // org.bouncycastle.crypto.Kuh1mAB7
    public int aXYSYCVY(byte[] bArr, int i10, int i11) {
        int iOZ7qYn = oZ7qYn(bArr, i10, i11);
        reset();
        return iOZ7qYn;
    }

    public final void bsO5Vo() {
        int[] iArr = this.zDWsfFRp;
        int i10 = iArr[15] | 8;
        iArr[15] = i10;
        this.q1ORKN = i10;
        this.uTIfLNK0 = iArr[14];
        this.uYRSwDm = 0L;
        this.rjljd6i = true;
        this.zPJpxWz = -1L;
        System.arraycopy(iArr, 0, this.eLbhX59K, 0, 8);
    }

    @Override // wt.Lx1jI
    public wt.Lx1jI copy() {
        return new RFQ3AA8(this);
    }

    public final void dUI84(int i10) {
        qLLw0g(i10, true);
        uTIfLNK0(this.eszJ2B0a, 0);
        ivfTYNl();
        oyaOvpOs();
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public int doFinal(byte[] bArr, int i10) {
        return aXYSYCVY(bArr, i10, getDigestSize());
    }

    public final void eLbhX59K() {
        if (!this.rjljd6i) {
            for (int i10 = 0; i10 < 8; i10++) {
                int[] iArr = this.eLbhX59K;
                int[] iArr2 = this.zDWsfFRp;
                iArr[i10] = iArr2[i10 + 8] ^ iArr2[i10];
            }
            return;
        }
        for (int i11 = 0; i11 < 8; i11++) {
            int[] iArr3 = this.zDWsfFRp;
            int i12 = i11 + 8;
            iArr3[i11] = iArr3[i11] ^ iArr3[i12];
            iArr3[i12] = iArr3[i12] ^ this.eLbhX59K[i11];
        }
        wt.SFMiYa.q1ORKN(this.zDWsfFRp, this.eszJ2B0a, 0);
        this.mTWLV = 0;
    }

    @Override // wt.Lx1jI
    public void eszJ2B0a(wt.Lx1jI lx1jI) {
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) lx1jI;
        this.uYRSwDm = rfq3aa8.uYRSwDm;
        this.yxejkub = rfq3aa8.yxejkub;
        this.qLLw0g = rfq3aa8.qLLw0g;
        this.rjljd6i = rfq3aa8.rjljd6i;
        this.zPJpxWz = rfq3aa8.zPJpxWz;
        this.q1ORKN = rfq3aa8.q1ORKN;
        this.uTIfLNK0 = rfq3aa8.uTIfLNK0;
        int[] iArr = rfq3aa8.eLbhX59K;
        int[] iArr2 = this.eLbhX59K;
        System.arraycopy(iArr, 0, iArr2, 0, iArr2.length);
        int[] iArr3 = rfq3aa8.aXYSYCVY;
        int[] iArr4 = this.aXYSYCVY;
        System.arraycopy(iArr3, 0, iArr4, 0, iArr4.length);
        int[] iArr5 = rfq3aa8.ivfTYNl;
        int[] iArr6 = this.ivfTYNl;
        System.arraycopy(iArr5, 0, iArr6, 0, iArr6.length);
        this.dUI84.clear();
        Iterator it2 = rfq3aa8.dUI84.iterator();
        while (it2.hasNext()) {
            this.dUI84.push(wt.MY3jR.qLLw0g((int[]) it2.next()));
        }
        byte[] bArr = rfq3aa8.eszJ2B0a;
        byte[] bArr2 = this.eszJ2B0a;
        System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
        this.mTWLV = rfq3aa8.mTWLV;
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public String getAlgorithmName() {
        return "BLAKE3";
    }

    @Override // org.bouncycastle.crypto.IMpOqqn
    public int getByteLength() {
        return 64;
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public int getDigestSize() {
        return this.oZ7qYn;
    }

    public final void ivfTYNl() {
        q1ORKN();
        int i10 = 0;
        while (true) {
            jAM6dcNA();
            if (i10 >= 6) {
                eLbhX59K();
                return;
            } else {
                rtsRj();
                i10++;
            }
        }
    }

    public final void jAM6dcNA() {
        mTWLV(0, 0, 4, 8, 12);
        mTWLV(1, 1, 5, 9, 13);
        mTWLV(2, 2, 6, 10, 14);
        mTWLV(3, 3, 7, 11, 15);
        mTWLV(4, 0, 5, 10, 15);
        mTWLV(5, 1, 6, 11, 12);
        mTWLV(6, 2, 7, 8, 13);
        mTWLV(7, 3, 4, 9, 14);
    }

    public final void mTWLV(int i10, int i11, int i12, int i13, int i14) {
        int i15 = i10 << 1;
        int[] iArr = this.zDWsfFRp;
        int i16 = i15 + 1;
        int i17 = iArr[i11] + iArr[i12] + this.ivfTYNl[this.osx7Pl0E[i15]];
        iArr[i11] = i17;
        iArr[i14] = wt.HicDZW.zDWsfFRp(iArr[i14] ^ i17, 16);
        int[] iArr2 = this.zDWsfFRp;
        int i18 = iArr2[i13] + iArr2[i14];
        iArr2[i13] = i18;
        iArr2[i12] = wt.HicDZW.zDWsfFRp(i18 ^ iArr2[i12], 12);
        int[] iArr3 = this.zDWsfFRp;
        int i19 = iArr3[i11] + iArr3[i12] + this.ivfTYNl[this.osx7Pl0E[i16]];
        iArr3[i11] = i19;
        iArr3[i14] = wt.HicDZW.zDWsfFRp(iArr3[i14] ^ i19, 8);
        int[] iArr4 = this.zDWsfFRp;
        int i20 = iArr4[i13] + iArr4[i14];
        iArr4[i13] = i20;
        iArr4[i12] = wt.HicDZW.zDWsfFRp(i20 ^ iArr4[i12], 7);
    }

    public final void n84TFkA9() {
        this.uYRSwDm = 0L;
        this.yxejkub = 0;
    }

    public int oZ7qYn(byte[] bArr, int i10, int i11) {
        int i12;
        if (i10 > bArr.length - i11) {
            throw new org.bouncycastle.crypto.AfGFIA("output buffer too short");
        }
        if (!this.rjljd6i) {
            dUI84(this.mTWLV);
        }
        if (i11 >= 0) {
            long j10 = this.zPJpxWz;
            if (j10 < 0 || i11 <= j10) {
                int i13 = this.mTWLV;
                if (i13 < 64) {
                    int iMin = Math.min(i11, 64 - i13);
                    System.arraycopy(this.eszJ2B0a, this.mTWLV, bArr, i10, iMin);
                    this.mTWLV += iMin;
                    i10 += iMin;
                    i12 = i11 - iMin;
                } else {
                    i12 = i11;
                }
                while (i12 > 0) {
                    rJCQt16();
                    int iMin2 = Math.min(i12, 64);
                    System.arraycopy(this.eszJ2B0a, 0, bArr, i10, iMin2);
                    this.mTWLV += iMin2;
                    i10 += iMin2;
                    i12 -= iMin2;
                }
                this.zPJpxWz -= (long) i11;
                return i11;
            }
        }
        throw new IllegalArgumentException("Insufficient bytes remaining");
    }

    public final void osx7Pl0E(byte[] bArr, int i10) {
        qLLw0g(64, false);
        uTIfLNK0(bArr, i10);
        ivfTYNl();
        if (this.yxejkub == 0) {
            zDWsfFRp();
        }
    }

    public final void oyaOvpOs() {
        while (!this.dUI84.isEmpty()) {
            System.arraycopy((int[]) this.dUI84.pop(), 0, this.ivfTYNl, 0, 8);
            System.arraycopy(this.eLbhX59K, 0, this.ivfTYNl, 8, 8);
            yxejkub();
            if (this.dUI84.isEmpty()) {
                bsO5Vo();
            }
            ivfTYNl();
        }
    }

    public final void q1ORKN() {
        byte b10 = 0;
        while (true) {
            byte[] bArr = this.osx7Pl0E;
            if (b10 >= bArr.length) {
                return;
            }
            bArr[b10] = b10;
            b10 = (byte) (b10 + 1);
        }
    }

    public final void qLLw0g(int i10, boolean z10) {
        System.arraycopy(this.yxejkub == 0 ? this.aXYSYCVY : this.eLbhX59K, 0, this.zDWsfFRp, 0, 8);
        System.arraycopy(rtsRj, 0, this.zDWsfFRp, 8, 4);
        int[] iArr = this.zDWsfFRp;
        long j10 = this.uYRSwDm;
        iArr[12] = (int) j10;
        iArr[13] = (int) (j10 >> 32);
        iArr[14] = i10;
        int i11 = this.qLLw0g;
        int i12 = this.yxejkub;
        iArr[15] = i11 + (i12 == 0 ? 1 : 0) + (z10 ? 2 : 0);
        int i13 = i12 + i10;
        this.yxejkub = i13;
        if (i13 >= 1024) {
            rjljd6i();
            int[] iArr2 = this.zDWsfFRp;
            iArr2[15] = iArr2[15] | 2;
        }
        if (z10 && this.dUI84.isEmpty()) {
            bsO5Vo();
        }
    }

    public final void rJCQt16() {
        this.uYRSwDm++;
        System.arraycopy(this.eLbhX59K, 0, this.zDWsfFRp, 0, 8);
        System.arraycopy(rtsRj, 0, this.zDWsfFRp, 8, 4);
        int[] iArr = this.zDWsfFRp;
        long j10 = this.uYRSwDm;
        iArr[12] = (int) j10;
        iArr[13] = (int) (j10 >> 32);
        iArr[14] = this.uTIfLNK0;
        iArr[15] = this.q1ORKN;
        ivfTYNl();
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public void reset() {
        n84TFkA9();
        this.mTWLV = 0;
        this.rjljd6i = false;
        wt.MY3jR.mK94T(this.eszJ2B0a, (byte) 0);
    }

    public final void rjljd6i() {
        this.uYRSwDm++;
        this.yxejkub = 0;
    }

    public final void rtsRj() {
        byte b10 = 0;
        while (true) {
            byte[] bArr = this.osx7Pl0E;
            if (b10 >= bArr.length) {
                return;
            }
            bArr[b10] = jAM6dcNA[bArr[b10]];
            b10 = (byte) (b10 + 1);
        }
    }

    public final void uTIfLNK0(byte[] bArr, int i10) {
        wt.SFMiYa.uYRSwDm(bArr, i10, this.ivfTYNl);
    }

    public final void uYRSwDm() {
        System.arraycopy(rtsRj, 0, this.aXYSYCVY, 0, 8);
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public void update(byte b10) {
        if (this.rjljd6i) {
            throw new IllegalStateException("Already outputting");
        }
        byte[] bArr = this.eszJ2B0a;
        if (bArr.length - this.mTWLV == 0) {
            osx7Pl0E(bArr, 0);
            wt.MY3jR.mK94T(this.eszJ2B0a, (byte) 0);
            this.mTWLV = 0;
        }
        byte[] bArr2 = this.eszJ2B0a;
        int i10 = this.mTWLV;
        bArr2[i10] = b10;
        this.mTWLV = i10 + 1;
    }

    public final void yxejkub() {
        System.arraycopy(this.aXYSYCVY, 0, this.zDWsfFRp, 0, 8);
        System.arraycopy(rtsRj, 0, this.zDWsfFRp, 8, 4);
        int[] iArr = this.zDWsfFRp;
        iArr[12] = 0;
        iArr[13] = 0;
        iArr[14] = 64;
        iArr[15] = this.qLLw0g | 4;
    }

    public final void zDWsfFRp() {
        for (long j10 = this.uYRSwDm; j10 > 0 && (j10 & 1) != 1; j10 >>= 1) {
            System.arraycopy((int[]) this.dUI84.pop(), 0, this.ivfTYNl, 0, 8);
            System.arraycopy(this.eLbhX59K, 0, this.ivfTYNl, 8, 8);
            yxejkub();
            ivfTYNl();
        }
        this.dUI84.push(wt.MY3jR.sMxPLer(this.eLbhX59K, 8));
    }

    public void zPJpxWz(Or.RFQ3AA8 rfq3aa8) {
        reset();
        uYRSwDm();
        this.qLLw0g = 0;
    }

    public RFQ3AA8(int i10, org.bouncycastle.crypto.SFMiYa sFMiYa) {
        this.eszJ2B0a = new byte[64];
        this.aXYSYCVY = new int[8];
        this.eLbhX59K = new int[8];
        this.zDWsfFRp = new int[16];
        this.ivfTYNl = new int[16];
        this.osx7Pl0E = new byte[16];
        this.dUI84 = new Stack();
        this.rJCQt16 = sFMiYa;
        this.oZ7qYn = i10 / 8;
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(UjGBKKw.eszJ2B0a(this, getDigestSize() * 8, sFMiYa));
        zPJpxWz(null);
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public void update(byte[] bArr, int i10, int i11) {
        int i12;
        int i13;
        if (bArr == null || i11 == 0) {
            return;
        }
        if (this.rjljd6i) {
            throw new IllegalStateException("Already outputting");
        }
        int i14 = this.mTWLV;
        if (i14 != 0) {
            i12 = 64 - i14;
            if (i12 >= i11) {
                System.arraycopy(bArr, i10, this.eszJ2B0a, i14, i11);
                i13 = this.mTWLV + i11;
            } else {
                System.arraycopy(bArr, i10, this.eszJ2B0a, i14, i12);
                osx7Pl0E(this.eszJ2B0a, 0);
                this.mTWLV = 0;
                wt.MY3jR.mK94T(this.eszJ2B0a, (byte) 0);
            }
            this.mTWLV = i13;
        }
        i12 = 0;
        int i15 = (i10 + i11) - 64;
        int i16 = i12 + i10;
        while (i16 < i15) {
            osx7Pl0E(bArr, i16);
            i16 += 64;
        }
        int i17 = i10 + (i11 - i16);
        System.arraycopy(bArr, i16, this.eszJ2B0a, 0, i17);
        i13 = this.mTWLV + i17;
        this.mTWLV = i13;
    }

    public RFQ3AA8(RFQ3AA8 rfq3aa8) {
        this.eszJ2B0a = new byte[64];
        this.aXYSYCVY = new int[8];
        this.eLbhX59K = new int[8];
        this.zDWsfFRp = new int[16];
        this.ivfTYNl = new int[16];
        this.osx7Pl0E = new byte[16];
        this.dUI84 = new Stack();
        this.oZ7qYn = rfq3aa8.oZ7qYn;
        this.rJCQt16 = rfq3aa8.rJCQt16;
        eszJ2B0a(rfq3aa8);
    }
}
