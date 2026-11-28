package Gr;

import kotlin.UByte;

/* JADX INFO: loaded from: classes5.dex */
public class RkdvoZ implements org.bouncycastle.crypto.BgOcqi {
    public byte[] aXYSYCVY;
    public byte[] eLbhX59K;
    public byte[] eszJ2B0a;
    public int[] ivfTYNl;
    public int osx7Pl0E;
    public int[] zDWsfFRp;
    public int dUI84 = 2;
    public boolean oZ7qYn = false;

    private int aXYSYCVY() {
        int[] iArr = this.ivfTYNl;
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = (i10 >>> 1) | (i11 << 15);
        int i13 = (i10 >>> 2) | (i11 << 14);
        int i14 = (i10 >>> 4) | (i11 << 12);
        int i15 = (i10 >>> 10) | (i11 << 6);
        int i16 = iArr[2];
        int i17 = (i11 >>> 15) | (i16 << 1);
        int i18 = iArr[3];
        int i19 = (i16 >>> 11) | (i18 << 5);
        int i20 = iArr[4];
        int i21 = (i18 >>> 8) | (i20 << 8);
        int i22 = (i20 << 1) | (i18 >>> 15);
        int[] iArr2 = this.zDWsfFRp;
        int i23 = iArr2[0] >>> 3;
        int i24 = iArr2[1];
        int i25 = i23 | (i24 << 13);
        int i26 = iArr2[2];
        int i27 = (i24 >>> 9) | (i26 << 7);
        int i28 = (iArr2[3] << 2) | (i26 >>> 14);
        int i29 = iArr2[4];
        int i30 = i28 & i29;
        int i31 = ((((i27 ^ i22) ^ (i25 & i29)) ^ i30) ^ (i29 & i22)) ^ ((i25 & i27) & i28);
        int i32 = i25 & i28;
        return (((((((((i22 & i30) ^ (((i32 & i22) ^ ((i29 & i32) ^ i31)) ^ ((i27 & i28) & i22))) ^ i12) ^ i13) ^ i14) ^ i15) ^ i17) ^ i19) ^ i21) & 65535;
    }

    private void dUI84() {
        int iAXYSYCVY = aXYSYCVY();
        this.osx7Pl0E = iAXYSYCVY;
        byte[] bArr = this.eLbhX59K;
        bArr[0] = (byte) iAXYSYCVY;
        bArr[1] = (byte) (iAXYSYCVY >> 8);
        this.ivfTYNl = rjljd6i(this.ivfTYNl, zDWsfFRp() ^ this.zDWsfFRp[0]);
        this.zDWsfFRp = rjljd6i(this.zDWsfFRp, eLbhX59K());
    }

    private int eLbhX59K() {
        int[] iArr = this.zDWsfFRp;
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = (i10 >>> 13) | (i11 << 3);
        int i13 = iArr[2];
        int i14 = (i11 >>> 7) | (i13 << 9);
        int i15 = iArr[3];
        int i16 = (i13 >>> 6) | (i15 << 10);
        int i17 = iArr[4];
        int i18 = (i15 >>> 3) | (i17 << 13);
        return (((i17 << 2) | (i15 >>> 14)) ^ ((((i10 ^ i12) ^ i14) ^ i16) ^ i18)) & 65535;
    }

    private byte eszJ2B0a() {
        if (this.dUI84 > 1) {
            dUI84();
            this.dUI84 = 0;
        }
        byte[] bArr = this.eLbhX59K;
        int i10 = this.dUI84;
        this.dUI84 = i10 + 1;
        return bArr[i10];
    }

    private void oZ7qYn(byte[] bArr, byte[] bArr2) {
        bArr2[8] = -1;
        bArr2[9] = -1;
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
            int i12 = i11 + 1;
            iArr[i10] = ((bArr3[i11] & UByte.MAX_VALUE) | (bArr3[i12] << 8)) & 65535;
            int[] iArr2 = this.zDWsfFRp;
            byte[] bArr4 = this.aXYSYCVY;
            iArr2[i10] = ((bArr4[i11] & UByte.MAX_VALUE) | (bArr4[i12] << 8)) & 65535;
            i11 += 2;
            i10++;
        }
    }

    private void osx7Pl0E() {
        for (int i10 = 0; i10 < 10; i10++) {
            this.osx7Pl0E = aXYSYCVY();
            this.ivfTYNl = rjljd6i(this.ivfTYNl, (zDWsfFRp() ^ this.zDWsfFRp[0]) ^ this.osx7Pl0E);
            this.zDWsfFRp = rjljd6i(this.zDWsfFRp, eLbhX59K() ^ this.osx7Pl0E);
        }
        this.oZ7qYn = true;
    }

    private int[] rjljd6i(int[] iArr, int i10) {
        iArr[0] = iArr[1];
        iArr[1] = iArr[2];
        iArr[2] = iArr[3];
        iArr[3] = iArr[4];
        iArr[4] = i10;
        return iArr;
    }

    private int zDWsfFRp() {
        int[] iArr = this.ivfTYNl;
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = (i10 >>> 9) | (i11 << 7);
        int i13 = (i10 >>> 14) | (i11 << 2);
        int i14 = (i10 >>> 15) | (i11 << 1);
        int i15 = iArr[2];
        int i16 = (i11 >>> 5) | (i15 << 11);
        int i17 = (i11 >>> 12) | (i15 << 4);
        int i18 = iArr[3];
        int i19 = (i15 >>> 1) | (i18 << 15);
        int i20 = (i15 >>> 5) | (i18 << 11);
        int i21 = (i15 >>> 13) | (i18 << 3);
        int i22 = iArr[4];
        int i23 = (i18 >>> 4) | (i22 << 12);
        int i24 = (i18 >>> 12) | (i22 << 4);
        int i25 = (i18 >>> 14) | (i22 << 2);
        int i26 = (i22 << 1) | (i18 >>> 15);
        int i27 = i26 & i24;
        int i28 = (((i10 ^ (((((((((i25 ^ i24) ^ i23) ^ i21) ^ i20) ^ i19) ^ i17) ^ i16) ^ i13) ^ i12)) ^ i27) ^ (i20 & i19)) ^ (i14 & i12);
        int i29 = i24 & i23;
        int i30 = i19 & i17 & i16;
        return (((((((((i26 & i21) & i17) & i12) ^ ((i28 ^ (i29 & i21)) ^ i30)) ^ ((i29 & i20) & i19)) ^ ((i27 & i16) & i14)) ^ (((i27 & i23) & i21) & i20)) ^ ((i30 & i14) & i12)) ^ (((((i23 & i21) & i20) & i19) & i17) & i16)) & 65535;
    }

    @Override // org.bouncycastle.crypto.BgOcqi
    public String getAlgorithmName() {
        return "Grain v1";
    }

    @Override // org.bouncycastle.crypto.BgOcqi
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        if (!(jqavh instanceof Or.Db8eU7XV)) {
            throw new IllegalArgumentException("Grain v1 init parameters must include an IV");
        }
        Or.Db8eU7XV db8eU7XV = (Or.Db8eU7XV) jqavh;
        byte[] bArrEszJ2B0a = db8eU7XV.eszJ2B0a();
        if (bArrEszJ2B0a == null || bArrEszJ2B0a.length != 8) {
            throw new IllegalArgumentException("Grain v1 requires exactly 8 bytes of IV");
        }
        if (!(db8eU7XV.aXYSYCVY() instanceof Or.VX4rr)) {
            throw new IllegalArgumentException("Grain v1 init parameters must include a key");
        }
        byte[] bArrAXYSYCVY = ((Or.VX4rr) db8eU7XV.aXYSYCVY()).aXYSYCVY();
        if (bArrAXYSYCVY.length != 10) {
            throw new IllegalArgumentException("Grain v1 key must be 80 bits long");
        }
        byte[] bArr = new byte[bArrAXYSYCVY.length];
        this.aXYSYCVY = bArr;
        this.eszJ2B0a = new byte[bArrAXYSYCVY.length];
        this.zDWsfFRp = new int[5];
        this.ivfTYNl = new int[5];
        this.eLbhX59K = new byte[2];
        System.arraycopy(bArrEszJ2B0a, 0, bArr, 0, bArrEszJ2B0a.length);
        System.arraycopy(bArrAXYSYCVY, 0, this.eszJ2B0a, 0, bArrAXYSYCVY.length);
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(new Dr.AAnYcst(getAlgorithmName(), 80, jqavh, TPlO3.eszJ2B0a(z10)));
        reset();
    }

    @Override // org.bouncycastle.crypto.BgOcqi
    public byte ivfTYNl(byte b10) {
        if (this.oZ7qYn) {
            return (byte) (b10 ^ eszJ2B0a());
        }
        throw new IllegalStateException(getAlgorithmName() + " not initialised");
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
        this.dUI84 = 2;
        oZ7qYn(this.eszJ2B0a, this.aXYSYCVY);
        osx7Pl0E();
    }
}
