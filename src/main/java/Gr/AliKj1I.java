package Gr;

import kotlin.UByte;
import net.one97.storefront.customviews.PriceRangeSeekBar;

/* JADX INFO: loaded from: classes5.dex */
public class AliKj1I implements org.bouncycastle.crypto.N1vNRFSd {
    public boolean aXYSYCVY;
    public int[] eszJ2B0a = null;

    public AliKj1I() {
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(new Dr.AAnYcst(getAlgorithmName(), 128));
    }

    private int[] oZ7qYn(boolean z10, byte[] bArr) {
        return z10 ? dUI84(bArr) : zPJpxWz(dUI84(bArr));
    }

    public final int[] dUI84(byte[] bArr) {
        int i10;
        int[] iArr = new int[52];
        int i11 = 0;
        if (bArr.length < 16) {
            byte[] bArr2 = new byte[16];
            System.arraycopy(bArr, 0, bArr2, 16 - bArr.length, bArr.length);
            bArr = bArr2;
        }
        while (true) {
            if (i11 >= 8) {
                break;
            }
            iArr[i11] = osx7Pl0E(bArr, i11 * 2);
            i11++;
        }
        for (i10 = 8; i10 < 52; i10++) {
            int i12 = i10 & 7;
            if (i12 < 6) {
                iArr[i10] = (((iArr[i10 - 7] & 127) << 9) | (iArr[i10 - 6] >> 7)) & 65535;
            } else if (i12 == 6) {
                iArr[i10] = (((iArr[i10 - 7] & 127) << 9) | (iArr[i10 - 14] >> 7)) & 65535;
            } else {
                iArr[i10] = (((iArr[i10 - 15] & 127) << 9) | (iArr[i10 - 14] >> 7)) & 65535;
            }
        }
        return iArr;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eLbhX59K(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int[] iArr = this.eszJ2B0a;
        if (iArr == null) {
            throw new IllegalStateException("IDEA engine not initialised");
        }
        if (i10 + 8 > bArr.length) {
            throw new org.bouncycastle.crypto.AXWzg4r("input buffer too short");
        }
        if (i11 + 8 > bArr2.length) {
            throw new org.bouncycastle.crypto.AfGFIA("output buffer too short");
        }
        rjljd6i(iArr, bArr, i10, bArr2, i11);
        return 8;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eszJ2B0a() {
        return 8;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public String getAlgorithmName() {
        return "IDEA";
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        if (!(jqavh instanceof Or.VX4rr)) {
            throw new IllegalArgumentException("invalid parameter passed to IDEA init - " + jqavh.getClass().getName());
        }
        byte[] bArrAXYSYCVY = ((Or.VX4rr) jqavh).aXYSYCVY();
        this.eszJ2B0a = oZ7qYn(z10, bArrAXYSYCVY);
        this.aXYSYCVY = z10;
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(new Dr.AAnYcst(getAlgorithmName(), bArrAXYSYCVY.length * 8, jqavh, TPlO3.eszJ2B0a(z10)));
    }

    public int ivfTYNl(int i10) {
        return (0 - i10) & 65535;
    }

    public final int osx7Pl0E(byte[] bArr, int i10) {
        return ((bArr[i10] << 8) & PriceRangeSeekBar.ACTION_POINTER_INDEX_MASK) + (bArr[i10 + 1] & UByte.MAX_VALUE);
    }

    public final int q1ORKN(int i10) {
        if (i10 < 2) {
            return i10;
        }
        int i11 = 65537 / i10;
        int i12 = 65537 % i10;
        int i13 = 1;
        while (i12 != 1) {
            int i14 = i10 / i12;
            i10 %= i12;
            i13 = (i13 + (i14 * i11)) & 65535;
            if (i10 == 1) {
                return i13;
            }
            int i15 = i12 / i10;
            i12 %= i10;
            i11 = (i11 + (i15 * i13)) & 65535;
        }
        return (1 - i11) & 65535;
    }

    public final int qLLw0g(int i10, int i11) {
        int i12;
        if (i10 == 0) {
            i12 = 65537 - i11;
        } else if (i11 == 0) {
            i12 = 65537 - i10;
        } else {
            int i13 = i10 * i11;
            int i14 = i13 & 65535;
            int i15 = i13 >>> 16;
            i12 = (i14 - i15) + (i14 < i15 ? 1 : 0);
        }
        return i12 & 65535;
    }

    public final void rjljd6i(int[] iArr, byte[] bArr, int i10, byte[] bArr2, int i11) {
        int iOsx7Pl0E = osx7Pl0E(bArr, i10);
        int iOsx7Pl0E2 = osx7Pl0E(bArr, i10 + 2);
        int iOsx7Pl0E3 = osx7Pl0E(bArr, i10 + 4);
        int iOsx7Pl0E4 = osx7Pl0E(bArr, i10 + 6);
        int i12 = 0;
        int i13 = iOsx7Pl0E3;
        int i14 = iOsx7Pl0E2;
        int i15 = iOsx7Pl0E;
        int i16 = 0;
        while (i12 < 8) {
            int iQLLw0g = qLLw0g(i15, iArr[i16]);
            int i17 = (i14 + iArr[i16 + 1]) & 65535;
            int i18 = (i13 + iArr[i16 + 2]) & 65535;
            int iQLLw0g2 = qLLw0g(iOsx7Pl0E4, iArr[i16 + 3]);
            int i19 = i16 + 5;
            int iQLLw0g3 = qLLw0g(i18 ^ iQLLw0g, iArr[i16 + 4]);
            i16 += 6;
            int iQLLw0g4 = qLLw0g(((i17 ^ iQLLw0g2) + iQLLw0g3) & 65535, iArr[i19]);
            int i20 = 65535 & (iQLLw0g3 + iQLLw0g4);
            i15 = iQLLw0g ^ iQLLw0g4;
            iOsx7Pl0E4 = iQLLw0g2 ^ i20;
            int i21 = i18 ^ iQLLw0g4;
            i12++;
            i13 = i17 ^ i20;
            i14 = i21;
        }
        uTIfLNK0(qLLw0g(i15, iArr[i16]), bArr2, i11);
        uTIfLNK0(i13 + iArr[i16 + 1], bArr2, i11 + 2);
        uTIfLNK0(i14 + iArr[i16 + 2], bArr2, i11 + 4);
        uTIfLNK0(qLLw0g(iOsx7Pl0E4, iArr[i16 + 3]), bArr2, i11 + 6);
    }

    public final void uTIfLNK0(int i10, byte[] bArr, int i11) {
        bArr[i11] = (byte) (i10 >>> 8);
        bArr[i11 + 1] = (byte) i10;
    }

    public final int[] zPJpxWz(int[] iArr) {
        int[] iArr2 = new int[52];
        int iQ1ORKN = q1ORKN(iArr[0]);
        int iIvfTYNl = ivfTYNl(iArr[1]);
        int iIvfTYNl2 = ivfTYNl(iArr[2]);
        iArr2[51] = q1ORKN(iArr[3]);
        iArr2[50] = iIvfTYNl2;
        iArr2[49] = iIvfTYNl;
        int i10 = 48;
        iArr2[48] = iQ1ORKN;
        int i11 = 4;
        for (int i12 = 1; i12 < 8; i12++) {
            int i13 = iArr[i11];
            iArr2[i10 - 1] = iArr[i11 + 1];
            iArr2[i10 - 2] = i13;
            int iQ1ORKN2 = q1ORKN(iArr[i11 + 2]);
            int iIvfTYNl3 = ivfTYNl(iArr[i11 + 3]);
            int i14 = i11 + 5;
            int iIvfTYNl4 = ivfTYNl(iArr[i11 + 4]);
            i11 += 6;
            iArr2[i10 - 3] = q1ORKN(iArr[i14]);
            iArr2[i10 - 4] = iIvfTYNl3;
            iArr2[i10 - 5] = iIvfTYNl4;
            i10 -= 6;
            iArr2[i10] = iQ1ORKN2;
        }
        int i15 = iArr[i11];
        iArr2[i10 - 1] = iArr[i11 + 1];
        iArr2[i10 - 2] = i15;
        int iQ1ORKN3 = q1ORKN(iArr[i11 + 2]);
        int iIvfTYNl5 = ivfTYNl(iArr[i11 + 3]);
        int iIvfTYNl6 = ivfTYNl(iArr[i11 + 4]);
        iArr2[i10 - 3] = q1ORKN(iArr[i11 + 5]);
        iArr2[i10 - 4] = iIvfTYNl6;
        iArr2[i10 - 5] = iIvfTYNl5;
        iArr2[i10 - 6] = iQ1ORKN3;
        return iArr2;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void reset() {
    }
}
