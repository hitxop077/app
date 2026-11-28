package Gr;

import kotlin.UByte;

/* JADX INFO: loaded from: classes5.dex */
public class VX4rr implements org.bouncycastle.crypto.N1vNRFSd {
    public static short[] osx7Pl0E = {163, 215, 9, 131, 248, 72, 246, 244, 179, 33, 21, 120, 153, 177, 175, 249, 231, 45, 77, 138, 206, 76, 202, 46, 82, 149, 217, 30, 78, 56, 68, 40, 10, 223, 2, 160, 23, 241, 96, 104, 18, 183, 122, 195, 233, 250, 61, 83, 150, 132, 107, 186, 242, 99, 154, 25, 124, 174, 229, 245, 247, 22, 106, 162, 57, 182, 123, 15, 193, 147, 129, 27, 238, 180, 26, 234, 208, 145, 47, 184, 85, 185, 218, 133, 63, 65, 191, 224, 90, 88, 128, 95, 102, 11, 216, 144, 53, 213, 192, 167, 51, 6, 101, 105, 69, 0, 148, 86, 109, 152, 155, 118, 151, 252, 178, 194, 176, 254, 219, 32, 225, 235, 214, 228, 221, 71, 74, 29, 66, 237, 158, 110, 73, 60, 205, 67, 39, 210, 7, 212, 222, 199, 103, 24, 137, 203, 48, 31, 141, 198, 143, 170, 200, 116, 220, 201, 93, 92, 49, 164, 112, 136, 97, 44, 159, 13, 43, 135, 80, 130, 84, 100, 38, 125, 3, 64, 52, 75, 28, 115, 209, 196, 253, 59, 204, 251, 127, 171, 230, 62, 91, 165, 173, 4, 35, 156, 20, 81, 34, 240, 41, 121, 113, 126, 255, 140, 14, 226, 12, 239, 188, 114, 117, 111, 55, 161, 236, 211, 142, 98, 139, 134, 16, 232, 8, 119, 17, 190, 146, 79, 36, 197, 50, 54, 157, 207, 243, 166, 187, 172, 94, 108, 169, 19, 87, 37, 181, 227, 189, 168, 58, 1, 5, 89, 42, 70};
    public int[] aXYSYCVY;
    public int[] eLbhX59K;
    public int[] eszJ2B0a;
    public boolean ivfTYNl;
    public int[] zDWsfFRp;

    public VX4rr() {
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(new Dr.AAnYcst(getAlgorithmName(), 80));
    }

    private org.bouncycastle.crypto.SFMiYa oZ7qYn() {
        if (this.eszJ2B0a == null) {
            return org.bouncycastle.crypto.SFMiYa.ANY;
        }
        return this.ivfTYNl ? org.bouncycastle.crypto.SFMiYa.ENCRYPTION : org.bouncycastle.crypto.SFMiYa.DECRYPTION;
    }

    public final int dUI84(int i10, int i11) {
        int i12 = (i11 >> 8) & 255;
        int i13 = i11 & 255;
        short[] sArr = osx7Pl0E;
        int i14 = i12 ^ sArr[this.eszJ2B0a[i10] ^ i13];
        int i15 = i13 ^ sArr[this.aXYSYCVY[i10] ^ i14];
        int i16 = i14 ^ sArr[this.eLbhX59K[i10] ^ i15];
        return (i16 << 8) + (sArr[this.zDWsfFRp[i10] ^ i16] ^ i15);
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eLbhX59K(byte[] bArr, int i10, byte[] bArr2, int i11) {
        if (this.aXYSYCVY == null) {
            throw new IllegalStateException("SKIPJACK engine not initialised");
        }
        if (i10 + 8 > bArr.length) {
            throw new org.bouncycastle.crypto.AXWzg4r("input buffer too short");
        }
        if (i11 + 8 > bArr2.length) {
            throw new org.bouncycastle.crypto.AfGFIA("output buffer too short");
        }
        if (this.ivfTYNl) {
            osx7Pl0E(bArr, i10, bArr2, i11);
            return 8;
        }
        ivfTYNl(bArr, i10, bArr2, i11);
        return 8;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eszJ2B0a() {
        return 8;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public String getAlgorithmName() {
        return "SKIPJACK";
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        if (!(jqavh instanceof Or.VX4rr)) {
            throw new IllegalArgumentException("invalid parameter passed to SKIPJACK init - " + jqavh.getClass().getName());
        }
        byte[] bArrAXYSYCVY = ((Or.VX4rr) jqavh).aXYSYCVY();
        this.ivfTYNl = z10;
        this.eszJ2B0a = new int[32];
        this.aXYSYCVY = new int[32];
        this.eLbhX59K = new int[32];
        this.zDWsfFRp = new int[32];
        for (int i10 = 0; i10 < 32; i10++) {
            int i11 = i10 * 4;
            this.eszJ2B0a[i10] = bArrAXYSYCVY[i11 % 10] & UByte.MAX_VALUE;
            this.aXYSYCVY[i10] = bArrAXYSYCVY[(i11 + 1) % 10] & UByte.MAX_VALUE;
            this.eLbhX59K[i10] = bArrAXYSYCVY[(i11 + 2) % 10] & UByte.MAX_VALUE;
            this.zDWsfFRp[i10] = bArrAXYSYCVY[(i11 + 3) % 10] & UByte.MAX_VALUE;
        }
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(new Dr.AAnYcst(getAlgorithmName(), 80, jqavh, oZ7qYn()));
    }

    public int ivfTYNl(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int i12 = (bArr[i10] << 8) + (bArr[i10 + 1] & UByte.MAX_VALUE);
        int i13 = (bArr[i10 + 2] << 8) + (bArr[i10 + 3] & UByte.MAX_VALUE);
        int i14 = (bArr[i10 + 4] << 8) + (bArr[i10 + 5] & UByte.MAX_VALUE);
        int i15 = (bArr[i10 + 6] << 8) + (bArr[i10 + 7] & UByte.MAX_VALUE);
        int i16 = 31;
        for (int i17 = 0; i17 < 2; i17++) {
            int i18 = 0;
            while (i18 < 8) {
                int iRjljd6i = rjljd6i(i16, i13);
                int i19 = (i14 ^ iRjljd6i) ^ (i16 + 1);
                i16--;
                i18++;
                int i20 = i15;
                i15 = i12;
                i12 = iRjljd6i;
                i13 = i19;
                i14 = i20;
            }
            int i21 = 0;
            while (i21 < 8) {
                int i22 = (i12 ^ i13) ^ (i16 + 1);
                int iRjljd6i2 = rjljd6i(i16, i13);
                i16--;
                i21++;
                int i23 = i15;
                i15 = i22;
                i12 = iRjljd6i2;
                i13 = i14;
                i14 = i23;
            }
        }
        bArr2[i11] = (byte) (i12 >> 8);
        bArr2[i11 + 1] = (byte) i12;
        bArr2[i11 + 2] = (byte) (i13 >> 8);
        bArr2[i11 + 3] = (byte) i13;
        bArr2[i11 + 4] = (byte) (i14 >> 8);
        bArr2[i11 + 5] = (byte) i14;
        bArr2[i11 + 6] = (byte) (i15 >> 8);
        bArr2[i11 + 7] = (byte) i15;
        return 8;
    }

    public int osx7Pl0E(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int i12 = (bArr[i10] << 8) + (bArr[i10 + 1] & UByte.MAX_VALUE);
        int iDUI84 = (bArr[i10 + 2] << 8) + (bArr[i10 + 3] & UByte.MAX_VALUE);
        int i13 = (bArr[i10 + 4] << 8) + (bArr[i10 + 5] & UByte.MAX_VALUE);
        int i14 = (bArr[i10 + 6] << 8) + (bArr[i10 + 7] & UByte.MAX_VALUE);
        int i15 = 0;
        for (int i16 = 0; i16 < 2; i16++) {
            int i17 = 0;
            while (i17 < 8) {
                int iDUI85 = dUI84(i15, i12);
                i15++;
                i17++;
                int i18 = iDUI84;
                iDUI84 = iDUI85;
                i12 = (i14 ^ iDUI85) ^ i15;
                i14 = i13;
                i13 = i18;
            }
            int i19 = 0;
            while (i19 < 8) {
                int i20 = i15 + 1;
                int i21 = (iDUI84 ^ i12) ^ i20;
                i19++;
                iDUI84 = dUI84(i15, i12);
                i12 = i14;
                i14 = i13;
                i13 = i21;
                i15 = i20;
            }
        }
        bArr2[i11] = (byte) (i12 >> 8);
        bArr2[i11 + 1] = (byte) i12;
        bArr2[i11 + 2] = (byte) (iDUI84 >> 8);
        bArr2[i11 + 3] = (byte) iDUI84;
        bArr2[i11 + 4] = (byte) (i13 >> 8);
        bArr2[i11 + 5] = (byte) i13;
        bArr2[i11 + 6] = (byte) (i14 >> 8);
        bArr2[i11 + 7] = (byte) i14;
        return 8;
    }

    public final int rjljd6i(int i10, int i11) {
        int i12 = i11 & 255;
        int i13 = (i11 >> 8) & 255;
        short[] sArr = osx7Pl0E;
        int i14 = i12 ^ sArr[this.zDWsfFRp[i10] ^ i13];
        int i15 = i13 ^ sArr[this.eLbhX59K[i10] ^ i14];
        int i16 = i14 ^ sArr[this.aXYSYCVY[i10] ^ i15];
        return ((sArr[this.eszJ2B0a[i10] ^ i16] ^ i15) << 8) + i16;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void reset() {
    }
}
