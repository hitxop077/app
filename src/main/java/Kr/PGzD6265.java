package Kr;

import org.bouncycastle.crypto.AfGFIA;

/* JADX INFO: loaded from: classes5.dex */
public class PGzD6265 implements org.bouncycastle.crypto.N1vNRFSd {
    public byte[] aXYSYCVY;
    public boolean dUI84;
    public byte[] eLbhX59K;
    public byte[] eszJ2B0a;
    public int ivfTYNl;
    public int osx7Pl0E;
    public org.bouncycastle.crypto.N1vNRFSd zDWsfFRp;

    public PGzD6265(org.bouncycastle.crypto.N1vNRFSd n1vNRFSd) {
        this.zDWsfFRp = n1vNRFSd;
        int iEszJ2B0a = n1vNRFSd.eszJ2B0a();
        this.osx7Pl0E = iEszJ2B0a;
        this.eszJ2B0a = new byte[iEszJ2B0a];
        this.aXYSYCVY = new byte[iEszJ2B0a];
        this.eLbhX59K = new byte[iEszJ2B0a];
    }

    private int ivfTYNl(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int i12;
        int i13 = this.osx7Pl0E;
        if (i10 + i13 > bArr.length) {
            throw new org.bouncycastle.crypto.AXWzg4r("input buffer too short");
        }
        if (i11 + i13 > bArr2.length) {
            throw new AfGFIA("output buffer too short");
        }
        int i14 = this.ivfTYNl;
        int i15 = 2;
        int i16 = 0;
        if (i14 > i13) {
            byte b10 = bArr[i10];
            this.aXYSYCVY[i13 - 2] = b10;
            bArr2[i11] = dUI84(b10, i13 - 2);
            byte b11 = bArr[i10 + 1];
            byte[] bArr3 = this.aXYSYCVY;
            int i17 = this.osx7Pl0E;
            bArr3[i17 - 1] = b11;
            bArr2[i11 + 1] = dUI84(b11, i17 - 1);
            this.zDWsfFRp.eLbhX59K(this.aXYSYCVY, 0, this.eLbhX59K, 0);
            while (i15 < this.osx7Pl0E) {
                byte b12 = bArr[i10 + i15];
                int i18 = i15 - 2;
                this.aXYSYCVY[i18] = b12;
                bArr2[i11 + i15] = dUI84(b12, i18);
                i15++;
            }
        } else {
            if (i14 != 0) {
                if (i14 == i13) {
                    this.zDWsfFRp.eLbhX59K(this.aXYSYCVY, 0, this.eLbhX59K, 0);
                    byte b13 = bArr[i10];
                    byte b14 = bArr[i10 + 1];
                    bArr2[i11] = dUI84(b13, 0);
                    bArr2[i11 + 1] = dUI84(b14, 1);
                    byte[] bArr4 = this.aXYSYCVY;
                    System.arraycopy(bArr4, 2, bArr4, 0, this.osx7Pl0E - 2);
                    byte[] bArr5 = this.aXYSYCVY;
                    int i19 = this.osx7Pl0E;
                    bArr5[i19 - 2] = b13;
                    bArr5[i19 - 1] = b14;
                    this.zDWsfFRp.eLbhX59K(bArr5, 0, this.eLbhX59K, 0);
                    while (true) {
                        i12 = this.osx7Pl0E;
                        if (i15 >= i12) {
                            break;
                        }
                        byte b15 = bArr[i10 + i15];
                        int i20 = i15 - 2;
                        this.aXYSYCVY[i20] = b15;
                        bArr2[i11 + i15] = dUI84(b15, i20);
                        i15++;
                    }
                }
            } else {
                this.zDWsfFRp.eLbhX59K(this.aXYSYCVY, 0, this.eLbhX59K, 0);
                while (true) {
                    i12 = this.osx7Pl0E;
                    if (i16 >= i12) {
                        break;
                    }
                    int i21 = i10 + i16;
                    this.aXYSYCVY[i16] = bArr[i21];
                    bArr2[i11 + i16] = dUI84(bArr[i21], i16);
                    i16++;
                }
            }
            this.ivfTYNl += i12;
        }
        return this.osx7Pl0E;
    }

    private int osx7Pl0E(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int i12;
        int i13 = this.osx7Pl0E;
        if (i10 + i13 > bArr.length) {
            throw new org.bouncycastle.crypto.AXWzg4r("input buffer too short");
        }
        if (i11 + i13 > bArr2.length) {
            throw new AfGFIA("output buffer too short");
        }
        int i14 = this.ivfTYNl;
        int i15 = 2;
        int i16 = 0;
        if (i14 > i13) {
            byte[] bArr3 = this.aXYSYCVY;
            int i17 = i13 - 2;
            byte bDUI84 = dUI84(bArr[i10], i13 - 2);
            bArr2[i11] = bDUI84;
            bArr3[i17] = bDUI84;
            byte[] bArr4 = this.aXYSYCVY;
            int i18 = this.osx7Pl0E;
            int i19 = i18 - 1;
            byte bDUI85 = dUI84(bArr[i10 + 1], i18 - 1);
            bArr2[i11 + 1] = bDUI85;
            bArr4[i19] = bDUI85;
            this.zDWsfFRp.eLbhX59K(this.aXYSYCVY, 0, this.eLbhX59K, 0);
            while (i15 < this.osx7Pl0E) {
                byte[] bArr5 = this.aXYSYCVY;
                int i20 = i15 - 2;
                byte bDUI86 = dUI84(bArr[i10 + i15], i20);
                bArr2[i11 + i15] = bDUI86;
                bArr5[i20] = bDUI86;
                i15++;
            }
        } else {
            if (i14 != 0) {
                if (i14 == i13) {
                    this.zDWsfFRp.eLbhX59K(this.aXYSYCVY, 0, this.eLbhX59K, 0);
                    bArr2[i11] = dUI84(bArr[i10], 0);
                    bArr2[i11 + 1] = dUI84(bArr[i10 + 1], 1);
                    byte[] bArr6 = this.aXYSYCVY;
                    System.arraycopy(bArr6, 2, bArr6, 0, this.osx7Pl0E - 2);
                    System.arraycopy(bArr2, i11, this.aXYSYCVY, this.osx7Pl0E - 2, 2);
                    this.zDWsfFRp.eLbhX59K(this.aXYSYCVY, 0, this.eLbhX59K, 0);
                    while (true) {
                        i12 = this.osx7Pl0E;
                        if (i15 >= i12) {
                            break;
                        }
                        byte[] bArr7 = this.aXYSYCVY;
                        int i21 = i15 - 2;
                        byte bDUI87 = dUI84(bArr[i10 + i15], i21);
                        bArr2[i11 + i15] = bDUI87;
                        bArr7[i21] = bDUI87;
                        i15++;
                    }
                }
            } else {
                this.zDWsfFRp.eLbhX59K(this.aXYSYCVY, 0, this.eLbhX59K, 0);
                while (true) {
                    i12 = this.osx7Pl0E;
                    if (i16 >= i12) {
                        break;
                    }
                    byte[] bArr8 = this.aXYSYCVY;
                    byte bDUI88 = dUI84(bArr[i10 + i16], i16);
                    bArr2[i11 + i16] = bDUI88;
                    bArr8[i16] = bDUI88;
                    i16++;
                }
            }
            this.ivfTYNl += i12;
        }
        return this.osx7Pl0E;
    }

    public final byte dUI84(byte b10, int i10) {
        return (byte) (b10 ^ this.eLbhX59K[i10]);
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eLbhX59K(byte[] bArr, int i10, byte[] bArr2, int i11) {
        return this.dUI84 ? osx7Pl0E(bArr, i10, bArr2, i11) : ivfTYNl(bArr, i10, bArr2, i11);
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eszJ2B0a() {
        return this.zDWsfFRp.eszJ2B0a();
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public String getAlgorithmName() {
        return this.zDWsfFRp.getAlgorithmName() + "/OpenPGPCFB";
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        this.dUI84 = z10;
        reset();
        this.zDWsfFRp.init(true, jqavh);
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void reset() {
        this.ivfTYNl = 0;
        byte[] bArr = this.eszJ2B0a;
        byte[] bArr2 = this.aXYSYCVY;
        System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
        this.zDWsfFRp.reset();
    }
}
