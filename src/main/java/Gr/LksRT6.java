package Gr;

import kotlin.UByte;
import net.one97.storefront.customviews.PriceRangeSeekBar;

/* JADX INFO: loaded from: classes5.dex */
public class LksRT6 implements org.bouncycastle.crypto.BgOcqi {
    public byte[] aXYSYCVY;
    public byte[] eLbhX59K;
    public byte[] eszJ2B0a;
    public int[] ivfTYNl;
    public int osx7Pl0E;
    public int[] zDWsfFRp;
    public int dUI84 = 4;
    public boolean oZ7qYn = false;

    private void oZ7qYn(byte[] bArr, byte[] bArr2) {
        bArr2[12] = -1;
        bArr2[13] = -1;
        bArr2[14] = -1;
        bArr2[15] = -1;
        this.eszJ2B0a = bArr;
        this.aXYSYCVY = bArr2;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int[] iArr = this.ivfTYNl;
            if (i10 >= iArr.length) {
                return;
            }
            byte[] bArr3 = this.eszJ2B0a;
            int i12 = i11 + 3;
            int i13 = i11 + 2;
            int i14 = i11 + 1;
            iArr[i10] = (bArr3[i11] & UByte.MAX_VALUE) | (bArr3[i12] << 24) | ((bArr3[i13] << 16) & 16711680) | ((bArr3[i14] << 8) & PriceRangeSeekBar.ACTION_POINTER_INDEX_MASK);
            int[] iArr2 = this.zDWsfFRp;
            byte[] bArr4 = this.aXYSYCVY;
            iArr2[i10] = (bArr4[i11] & UByte.MAX_VALUE) | (bArr4[i12] << 24) | ((bArr4[i13] << 16) & 16711680) | ((bArr4[i14] << 8) & PriceRangeSeekBar.ACTION_POINTER_INDEX_MASK);
            i11 += 4;
            i10++;
        }
    }

    public final int aXYSYCVY() {
        int[] iArr = this.ivfTYNl;
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = (i10 >>> 2) | (i11 << 30);
        int i13 = (i10 >>> 12) | (i11 << 20);
        int i14 = (i10 >>> 15) | (i11 << 17);
        int i15 = iArr[2];
        int i16 = (i11 >>> 4) | (i15 << 28);
        int i17 = (i11 >>> 13) | (i15 << 19);
        int i18 = iArr[3];
        int i19 = (i15 >>> 9) | (i18 << 23);
        int i20 = (i15 >>> 25) | (i18 << 7);
        int i21 = (i18 << 1) | (i15 >>> 31);
        int[] iArr2 = this.zDWsfFRp;
        int i22 = iArr2[0];
        int i23 = iArr2[1];
        int i24 = (i22 >>> 8) | (i23 << 24);
        int i25 = (i22 >>> 13) | (i23 << 19);
        int i26 = (i22 >>> 20) | (i23 << 12);
        int i27 = iArr2[2];
        int i28 = iArr2[3];
        int i29 = i25 & i26;
        return ((((((((((i21 & i13) & ((i28 << 1) | (i27 >>> 31))) ^ (((i29 ^ (i13 & i24)) ^ (i21 & ((i23 >>> 10) | (i27 << 22)))) ^ (((i23 >>> 28) | (i27 << 4)) & ((i27 >>> 15) | (i28 << 17))))) ^ ((i27 >>> 29) | (i28 << 3))) ^ i12) ^ i14) ^ i16) ^ i17) ^ i15) ^ i19) ^ i20;
    }

    public final void dUI84() {
        int iAXYSYCVY = aXYSYCVY();
        this.osx7Pl0E = iAXYSYCVY;
        byte[] bArr = this.eLbhX59K;
        bArr[0] = (byte) iAXYSYCVY;
        bArr[1] = (byte) (iAXYSYCVY >> 8);
        bArr[2] = (byte) (iAXYSYCVY >> 16);
        bArr[3] = (byte) (iAXYSYCVY >> 24);
        this.ivfTYNl = rjljd6i(this.ivfTYNl, zDWsfFRp() ^ this.zDWsfFRp[0]);
        this.zDWsfFRp = rjljd6i(this.zDWsfFRp, eLbhX59K());
    }

    public final int eLbhX59K() {
        int[] iArr = this.zDWsfFRp;
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = (i10 >>> 7) | (i11 << 25);
        int i13 = iArr[2];
        int i14 = iArr[3];
        int i15 = (i13 >>> 6) | (i14 << 26);
        return i14 ^ ((((i10 ^ i12) ^ ((i11 >>> 6) | (i13 << 26))) ^ i15) ^ ((i13 >>> 17) | (i14 << 15)));
    }

    public final byte eszJ2B0a() {
        if (this.dUI84 > 3) {
            dUI84();
            this.dUI84 = 0;
        }
        byte[] bArr = this.eLbhX59K;
        int i10 = this.dUI84;
        this.dUI84 = i10 + 1;
        return bArr[i10];
    }

    @Override // org.bouncycastle.crypto.BgOcqi
    public String getAlgorithmName() {
        return "Grain-128";
    }

    @Override // org.bouncycastle.crypto.BgOcqi
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        if (!(jqavh instanceof Or.Db8eU7XV)) {
            throw new IllegalArgumentException("Grain-128 Init parameters must include an IV");
        }
        Or.Db8eU7XV db8eU7XV = (Or.Db8eU7XV) jqavh;
        byte[] bArrEszJ2B0a = db8eU7XV.eszJ2B0a();
        if (bArrEszJ2B0a == null || bArrEszJ2B0a.length != 12) {
            throw new IllegalArgumentException("Grain-128 requires exactly 12 bytes of IV");
        }
        if (!(db8eU7XV.aXYSYCVY() instanceof Or.VX4rr)) {
            throw new IllegalArgumentException("Grain-128 init parameters must include a key");
        }
        byte[] bArrAXYSYCVY = ((Or.VX4rr) db8eU7XV.aXYSYCVY()).aXYSYCVY();
        if (bArrAXYSYCVY.length != 16) {
            throw new IllegalArgumentException("Grain-128 key must be 128 bits long");
        }
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(new Dr.AAnYcst(getAlgorithmName(), 128, jqavh, TPlO3.eszJ2B0a(z10)));
        byte[] bArr = new byte[bArrAXYSYCVY.length];
        this.aXYSYCVY = bArr;
        this.eszJ2B0a = new byte[bArrAXYSYCVY.length];
        this.zDWsfFRp = new int[4];
        this.ivfTYNl = new int[4];
        this.eLbhX59K = new byte[4];
        System.arraycopy(bArrEszJ2B0a, 0, bArr, 0, bArrEszJ2B0a.length);
        System.arraycopy(bArrAXYSYCVY, 0, this.eszJ2B0a, 0, bArrAXYSYCVY.length);
        reset();
    }

    @Override // org.bouncycastle.crypto.BgOcqi
    public byte ivfTYNl(byte b10) {
        if (this.oZ7qYn) {
            return (byte) (b10 ^ eszJ2B0a());
        }
        throw new IllegalStateException(getAlgorithmName() + " not initialised");
    }

    public final void osx7Pl0E() {
        for (int i10 = 0; i10 < 8; i10++) {
            this.osx7Pl0E = aXYSYCVY();
            this.ivfTYNl = rjljd6i(this.ivfTYNl, (zDWsfFRp() ^ this.zDWsfFRp[0]) ^ this.osx7Pl0E);
            this.zDWsfFRp = rjljd6i(this.zDWsfFRp, eLbhX59K() ^ this.osx7Pl0E);
        }
        this.oZ7qYn = true;
    }

    @Override // org.bouncycastle.crypto.BgOcqi
    public int processBytes(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        if (!this.oZ7qYn) {
            throw new IllegalStateException(getAlgorithmName() + " not initialised");
        }
        if (i10 + i11 > bArr.length) {
            throw new org.bouncycastle.crypto.AXWzg4r("input buffer too short");
        }
        if (i12 + i11 > bArr2.length) {
            throw new org.bouncycastle.crypto.AfGFIA("output buffer too short");
        }
        for (int i13 = 0; i13 < i11; i13++) {
            bArr2[i12 + i13] = (byte) (bArr[i10 + i13] ^ eszJ2B0a());
        }
        return i11;
    }

    @Override // org.bouncycastle.crypto.BgOcqi
    public void reset() {
        this.dUI84 = 4;
        oZ7qYn(this.eszJ2B0a, this.aXYSYCVY);
        osx7Pl0E();
    }

    public final int[] rjljd6i(int[] iArr, int i10) {
        iArr[0] = iArr[1];
        iArr[1] = iArr[2];
        iArr[2] = iArr[3];
        iArr[3] = i10;
        return iArr;
    }

    public final int zDWsfFRp() {
        int[] iArr = this.ivfTYNl;
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = (i10 >>> 3) | (i11 << 29);
        int i13 = (i10 >>> 11) | (i11 << 21);
        int i14 = (i10 >>> 13) | (i11 << 19);
        int i15 = (i10 >>> 17) | (i11 << 15);
        int i16 = (i10 >>> 18) | (i11 << 14);
        int i17 = (i10 >>> 26) | (i11 << 6);
        int i18 = (i10 >>> 27) | (i11 << 5);
        int i19 = iArr[2];
        int i20 = (i11 >>> 8) | (i19 << 24);
        int i21 = (i11 >>> 16) | (i19 << 16);
        int i22 = (i11 >>> 24) | (i19 << 8);
        int i23 = (i11 >>> 27) | (i19 << 5);
        int i24 = (i11 >>> 29) | (i19 << 3);
        int i25 = iArr[3];
        return (((((((i25 ^ (((i10 ^ i17) ^ i22) ^ ((i19 >>> 27) | (i25 << 5)))) ^ (i12 & ((i19 >>> 3) | (i25 << 29)))) ^ (i13 & i14)) ^ (i15 & i16)) ^ (i18 & i23)) ^ (i20 & i21)) ^ (i24 & ((i19 >>> 1) | (i25 << 31)))) ^ (((i19 >>> 4) | (i25 << 28)) & ((i19 >>> 20) | (i25 << 12)));
    }
}
