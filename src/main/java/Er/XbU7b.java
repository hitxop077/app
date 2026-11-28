package Er;

import Or.Q5YIo;
import Or.VX4rr;
import java.lang.reflect.Array;
import kotlin.UByte;
import net.one97.storefront.customviews.PriceRangeSeekBar;

/* JADX INFO: loaded from: classes5.dex */
public class XbU7b implements org.bouncycastle.crypto.IMpOqqn, wt.Lx1jI {
    public static final byte[] oyaOvpOs = {0, -1, 0, -1, 0, -1, 0, -1, -1, 0, -1, 0, -1, 0, -1, 0, 0, -1, -1, 0, -1, 0, 0, -1, -1, 0, 0, 0, -1, -1, 0, -1};
    public byte[] aXYSYCVY;
    public byte[] dUI84;
    public byte[] eLbhX59K;
    public final org.bouncycastle.crypto.SFMiYa eszJ2B0a;
    public byte[] ivfTYNl;
    public byte[] jAM6dcNA;
    public byte[] mTWLV;
    public int oZ7qYn;
    public byte[][] osx7Pl0E;
    public byte[] q1ORKN;
    public byte[] qLLw0g;
    public byte[] rJCQt16;
    public long rjljd6i;
    public byte[] rtsRj;
    public byte[] uTIfLNK0;
    public short[] uYRSwDm;
    public short[] yxejkub;
    public byte[] zDWsfFRp;
    public org.bouncycastle.crypto.N1vNRFSd zPJpxWz;

    public XbU7b() {
        this(org.bouncycastle.crypto.SFMiYa.ANY);
    }

    private void rjljd6i() {
        wt.SFMiYa.c1pvtY(this.rjljd6i * 8, this.eLbhX59K, 0);
        while (this.oZ7qYn != 0) {
            update((byte) 0);
        }
        qLLw0g(this.eLbhX59K, 0);
        qLLw0g(this.ivfTYNl, 0);
    }

    @Override // wt.Lx1jI
    public wt.Lx1jI copy() {
        return new XbU7b(this);
    }

    public final void dUI84(short[] sArr, byte[] bArr) {
        for (int i10 = 0; i10 < bArr.length / 2; i10++) {
            int i11 = i10 * 2;
            short s10 = sArr[i10];
            bArr[i11 + 1] = (byte) (s10 >> 8);
            bArr[i11] = (byte) s10;
        }
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public int doFinal(byte[] bArr, int i10) {
        rjljd6i();
        byte[] bArr2 = this.aXYSYCVY;
        System.arraycopy(bArr2, 0, bArr, i10, bArr2.length);
        reset();
        return 32;
    }

    public final byte[] eLbhX59K(byte[] bArr) {
        for (int i10 = 0; i10 < 8; i10++) {
            this.uTIfLNK0[i10] = (byte) (bArr[i10] ^ bArr[i10 + 8]);
        }
        System.arraycopy(bArr, 8, bArr, 0, 24);
        System.arraycopy(this.uTIfLNK0, 0, bArr, 24, 8);
        return bArr;
    }

    @Override // wt.Lx1jI
    public void eszJ2B0a(wt.Lx1jI lx1jI) {
        XbU7b xbU7b = (XbU7b) lx1jI;
        byte[] bArr = xbU7b.qLLw0g;
        this.qLLw0g = bArr;
        this.zPJpxWz.init(true, new Q5YIo(null, bArr));
        reset();
        byte[] bArr2 = xbU7b.aXYSYCVY;
        System.arraycopy(bArr2, 0, this.aXYSYCVY, 0, bArr2.length);
        byte[] bArr3 = xbU7b.eLbhX59K;
        System.arraycopy(bArr3, 0, this.eLbhX59K, 0, bArr3.length);
        byte[] bArr4 = xbU7b.zDWsfFRp;
        System.arraycopy(bArr4, 0, this.zDWsfFRp, 0, bArr4.length);
        byte[] bArr5 = xbU7b.ivfTYNl;
        System.arraycopy(bArr5, 0, this.ivfTYNl, 0, bArr5.length);
        byte[] bArr6 = xbU7b.osx7Pl0E[1];
        System.arraycopy(bArr6, 0, this.osx7Pl0E[1], 0, bArr6.length);
        byte[] bArr7 = xbU7b.osx7Pl0E[2];
        System.arraycopy(bArr7, 0, this.osx7Pl0E[2], 0, bArr7.length);
        byte[] bArr8 = xbU7b.osx7Pl0E[3];
        System.arraycopy(bArr8, 0, this.osx7Pl0E[3], 0, bArr8.length);
        byte[] bArr9 = xbU7b.dUI84;
        System.arraycopy(bArr9, 0, this.dUI84, 0, bArr9.length);
        this.oZ7qYn = xbU7b.oZ7qYn;
        this.rjljd6i = xbU7b.rjljd6i;
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public String getAlgorithmName() {
        return "GOST3411";
    }

    @Override // org.bouncycastle.crypto.IMpOqqn
    public int getByteLength() {
        return 32;
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public int getDigestSize() {
        return 32;
    }

    public final byte[] ivfTYNl(byte[] bArr) {
        for (int i10 = 0; i10 < 8; i10++) {
            byte[] bArr2 = this.q1ORKN;
            int i11 = i10 * 4;
            bArr2[i11] = bArr[i10];
            bArr2[i11 + 1] = bArr[i10 + 8];
            bArr2[i11 + 2] = bArr[i10 + 16];
            bArr2[i11 + 3] = bArr[i10 + 24];
        }
        return this.q1ORKN;
    }

    public org.bouncycastle.crypto.VVpVRy oZ7qYn() {
        return UjGBKKw.eszJ2B0a(this, 256, this.eszJ2B0a);
    }

    public final void osx7Pl0E(byte[] bArr, short[] sArr) {
        for (int i10 = 0; i10 < bArr.length / 2; i10++) {
            int i11 = i10 * 2;
            sArr[i10] = (short) ((bArr[i11] & UByte.MAX_VALUE) | ((bArr[i11 + 1] << 8) & PriceRangeSeekBar.ACTION_POINTER_INDEX_MASK));
        }
    }

    public final void q1ORKN(byte[] bArr) {
        int i10 = 0;
        int i11 = 0;
        while (true) {
            byte[] bArr2 = this.ivfTYNl;
            if (i10 == bArr2.length) {
                return;
            }
            int i12 = (bArr2[i10] & UByte.MAX_VALUE) + (bArr[i10] & UByte.MAX_VALUE) + i11;
            bArr2[i10] = (byte) i12;
            i11 = i12 >>> 8;
            i10++;
        }
    }

    public void qLLw0g(byte[] bArr, int i10) {
        System.arraycopy(bArr, i10, this.zDWsfFRp, 0, 32);
        System.arraycopy(this.aXYSYCVY, 0, this.rJCQt16, 0, 32);
        System.arraycopy(this.zDWsfFRp, 0, this.jAM6dcNA, 0, 32);
        for (int i11 = 0; i11 < 32; i11++) {
            this.rtsRj[i11] = (byte) (this.rJCQt16[i11] ^ this.jAM6dcNA[i11]);
        }
        zDWsfFRp(ivfTYNl(this.rtsRj), this.mTWLV, 0, this.aXYSYCVY, 0);
        for (int i12 = 1; i12 < 4; i12++) {
            byte[] bArrELbhX59K = eLbhX59K(this.rJCQt16);
            for (int i13 = 0; i13 < 32; i13++) {
                this.rJCQt16[i13] = (byte) (bArrELbhX59K[i13] ^ this.osx7Pl0E[i12][i13]);
            }
            this.jAM6dcNA = eLbhX59K(eLbhX59K(this.jAM6dcNA));
            for (int i14 = 0; i14 < 32; i14++) {
                this.rtsRj[i14] = (byte) (this.rJCQt16[i14] ^ this.jAM6dcNA[i14]);
            }
            int i15 = i12 * 8;
            zDWsfFRp(ivfTYNl(this.rtsRj), this.mTWLV, i15, this.aXYSYCVY, i15);
        }
        for (int i16 = 0; i16 < 12; i16++) {
            zPJpxWz(this.mTWLV);
        }
        for (int i17 = 0; i17 < 32; i17++) {
            byte[] bArr2 = this.mTWLV;
            bArr2[i17] = (byte) (bArr2[i17] ^ this.zDWsfFRp[i17]);
        }
        zPJpxWz(this.mTWLV);
        for (int i18 = 0; i18 < 32; i18++) {
            byte[] bArr3 = this.mTWLV;
            bArr3[i18] = (byte) (this.aXYSYCVY[i18] ^ bArr3[i18]);
        }
        for (int i19 = 0; i19 < 61; i19++) {
            zPJpxWz(this.mTWLV);
        }
        byte[] bArr4 = this.mTWLV;
        byte[] bArr5 = this.aXYSYCVY;
        System.arraycopy(bArr4, 0, bArr5, 0, bArr5.length);
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public void reset() {
        this.rjljd6i = 0L;
        this.oZ7qYn = 0;
        int i10 = 0;
        while (true) {
            byte[] bArr = this.aXYSYCVY;
            if (i10 >= bArr.length) {
                break;
            }
            bArr[i10] = 0;
            i10++;
        }
        int i11 = 0;
        while (true) {
            byte[] bArr2 = this.eLbhX59K;
            if (i11 >= bArr2.length) {
                break;
            }
            bArr2[i11] = 0;
            i11++;
        }
        int i12 = 0;
        while (true) {
            byte[] bArr3 = this.zDWsfFRp;
            if (i12 >= bArr3.length) {
                break;
            }
            bArr3[i12] = 0;
            i12++;
        }
        int i13 = 0;
        while (true) {
            byte[] bArr4 = this.osx7Pl0E[1];
            if (i13 >= bArr4.length) {
                break;
            }
            bArr4[i13] = 0;
            i13++;
        }
        int i14 = 0;
        while (true) {
            byte[] bArr5 = this.osx7Pl0E[3];
            if (i14 >= bArr5.length) {
                break;
            }
            bArr5[i14] = 0;
            i14++;
        }
        int i15 = 0;
        while (true) {
            byte[] bArr6 = this.ivfTYNl;
            if (i15 >= bArr6.length) {
                break;
            }
            bArr6[i15] = 0;
            i15++;
        }
        int i16 = 0;
        while (true) {
            byte[] bArr7 = this.dUI84;
            if (i16 >= bArr7.length) {
                byte[] bArr8 = oyaOvpOs;
                System.arraycopy(bArr8, 0, this.osx7Pl0E[2], 0, bArr8.length);
                return;
            } else {
                bArr7[i16] = 0;
                i16++;
            }
        }
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public void update(byte b10) {
        byte[] bArr = this.dUI84;
        int i10 = this.oZ7qYn;
        int i11 = i10 + 1;
        this.oZ7qYn = i11;
        bArr[i10] = b10;
        if (i11 == bArr.length) {
            q1ORKN(bArr);
            qLLw0g(this.dUI84, 0);
            this.oZ7qYn = 0;
        }
        this.rjljd6i++;
    }

    public final void zDWsfFRp(byte[] bArr, byte[] bArr2, int i10, byte[] bArr3, int i11) {
        this.zPJpxWz.init(true, new VX4rr(bArr));
        this.zPJpxWz.eLbhX59K(bArr3, i11, bArr2, i10);
    }

    public final void zPJpxWz(byte[] bArr) {
        osx7Pl0E(bArr, this.uYRSwDm);
        short[] sArr = this.yxejkub;
        short[] sArr2 = this.uYRSwDm;
        sArr[15] = (short) (((((sArr2[0] ^ sArr2[1]) ^ sArr2[2]) ^ sArr2[3]) ^ sArr2[12]) ^ sArr2[15]);
        System.arraycopy(sArr2, 1, sArr, 0, 15);
        dUI84(this.yxejkub, bArr);
    }

    public XbU7b(XbU7b xbU7b) {
        this.aXYSYCVY = new byte[32];
        this.eLbhX59K = new byte[32];
        this.zDWsfFRp = new byte[32];
        this.ivfTYNl = new byte[32];
        this.osx7Pl0E = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, 4, 32);
        this.dUI84 = new byte[32];
        this.zPJpxWz = new Gr.Jg4Z0Io9();
        this.q1ORKN = new byte[32];
        this.uTIfLNK0 = new byte[8];
        this.uYRSwDm = new short[16];
        this.yxejkub = new short[16];
        this.mTWLV = new byte[32];
        this.rJCQt16 = new byte[32];
        this.jAM6dcNA = new byte[32];
        this.rtsRj = new byte[32];
        this.eszJ2B0a = xbU7b.eszJ2B0a;
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(oZ7qYn());
        eszJ2B0a(xbU7b);
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public void update(byte[] bArr, int i10, int i11) {
        while (this.oZ7qYn != 0 && i11 > 0) {
            update(bArr[i10]);
            i10++;
            i11--;
        }
        while (true) {
            byte[] bArr2 = this.dUI84;
            if (i11 < bArr2.length) {
                break;
            }
            System.arraycopy(bArr, i10, bArr2, 0, bArr2.length);
            q1ORKN(this.dUI84);
            qLLw0g(this.dUI84, 0);
            byte[] bArr3 = this.dUI84;
            i10 += bArr3.length;
            i11 -= bArr3.length;
            this.rjljd6i += (long) bArr3.length;
        }
        while (i11 > 0) {
            update(bArr[i10]);
            i10++;
            i11--;
        }
    }

    public XbU7b(org.bouncycastle.crypto.SFMiYa sFMiYa) {
        this.aXYSYCVY = new byte[32];
        this.eLbhX59K = new byte[32];
        this.zDWsfFRp = new byte[32];
        this.ivfTYNl = new byte[32];
        this.osx7Pl0E = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, 4, 32);
        this.dUI84 = new byte[32];
        this.zPJpxWz = new Gr.Jg4Z0Io9();
        this.q1ORKN = new byte[32];
        this.uTIfLNK0 = new byte[8];
        this.uYRSwDm = new short[16];
        this.yxejkub = new short[16];
        this.mTWLV = new byte[32];
        this.rJCQt16 = new byte[32];
        this.jAM6dcNA = new byte[32];
        this.rtsRj = new byte[32];
        this.eszJ2B0a = sFMiYa;
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(oZ7qYn());
        byte[] bArrZPJpxWz = Gr.Jg4Z0Io9.zPJpxWz("D-A");
        this.qLLw0g = bArrZPJpxWz;
        this.zPJpxWz.init(true, new Q5YIo(null, bArrZPJpxWz));
        reset();
    }

    public XbU7b(byte[] bArr) {
        this(bArr, org.bouncycastle.crypto.SFMiYa.ANY);
    }

    public XbU7b(byte[] bArr, org.bouncycastle.crypto.SFMiYa sFMiYa) {
        this.aXYSYCVY = new byte[32];
        this.eLbhX59K = new byte[32];
        this.zDWsfFRp = new byte[32];
        this.ivfTYNl = new byte[32];
        this.osx7Pl0E = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, 4, 32);
        this.dUI84 = new byte[32];
        this.zPJpxWz = new Gr.Jg4Z0Io9();
        this.q1ORKN = new byte[32];
        this.uTIfLNK0 = new byte[8];
        this.uYRSwDm = new short[16];
        this.yxejkub = new short[16];
        this.mTWLV = new byte[32];
        this.rJCQt16 = new byte[32];
        this.jAM6dcNA = new byte[32];
        this.rtsRj = new byte[32];
        this.eszJ2B0a = sFMiYa;
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(oZ7qYn());
        byte[] bArrOZ7qYn = wt.MY3jR.oZ7qYn(bArr);
        this.qLLw0g = bArrOZ7qYn;
        this.zPJpxWz.init(true, new Q5YIo(null, bArrOZ7qYn));
        reset();
    }
}
