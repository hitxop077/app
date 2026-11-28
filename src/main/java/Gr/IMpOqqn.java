package Gr;

import kotlin.UByte;
import kotlin.io.ConstantsKt;

/* JADX INFO: loaded from: classes5.dex */
public class IMpOqqn implements org.bouncycastle.crypto.BgOcqi {
    public byte[] ivfTYNl;
    public boolean osx7Pl0E;
    public byte[] zDWsfFRp;
    public int[] eszJ2B0a = new int[ConstantsKt.MINIMUM_BLOCK_SIZE];
    public int[] aXYSYCVY = new int[ConstantsKt.MINIMUM_BLOCK_SIZE];
    public int eLbhX59K = 0;
    public byte[] dUI84 = new byte[4];
    public int oZ7qYn = 0;

    public static int aXYSYCVY(int i10) {
        return (i10 >>> 3) ^ (uYRSwDm(i10, 7) ^ uYRSwDm(i10, 18));
    }

    public static int eLbhX59K(int i10) {
        return (i10 >>> 10) ^ (uYRSwDm(i10, 17) ^ uYRSwDm(i10, 19));
    }

    public static int eszJ2B0a(int i10, int i11) {
        return q1ORKN(i10 - i11);
    }

    public static int q1ORKN(int i10) {
        return i10 & 511;
    }

    public static int qLLw0g(int i10) {
        return i10 & 1023;
    }

    private static int uTIfLNK0(int i10, int i11) {
        return (i10 >>> (-i11)) | (i10 << i11);
    }

    private static int uYRSwDm(int i10, int i11) {
        return (i10 << (-i11)) | (i10 >>> i11);
    }

    public final byte dUI84() {
        if (this.oZ7qYn == 0) {
            int iYxejkub = yxejkub();
            byte[] bArr = this.dUI84;
            bArr[0] = (byte) (iYxejkub & 255);
            bArr[1] = (byte) ((iYxejkub >> 8) & 255);
            bArr[2] = (byte) ((iYxejkub >> 16) & 255);
            bArr[3] = (byte) ((iYxejkub >> 24) & 255);
        }
        byte[] bArr2 = this.dUI84;
        int i10 = this.oZ7qYn;
        byte b10 = bArr2[i10];
        this.oZ7qYn = 3 & (i10 + 1);
        return b10;
    }

    @Override // org.bouncycastle.crypto.BgOcqi
    public String getAlgorithmName() {
        return "HC-128";
    }

    @Override // org.bouncycastle.crypto.BgOcqi
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        if (!(jqavh instanceof Or.Db8eU7XV)) {
            throw new IllegalArgumentException("no IV passed");
        }
        Or.Db8eU7XV db8eU7XV = (Or.Db8eU7XV) jqavh;
        this.ivfTYNl = db8eU7XV.eszJ2B0a();
        org.bouncycastle.crypto.JQAVH jqavhAXYSYCVY = db8eU7XV.aXYSYCVY();
        if (!(jqavhAXYSYCVY instanceof Or.VX4rr)) {
            throw new IllegalArgumentException("Invalid parameter passed to HC128 init - " + jqavh.getClass().getName());
        }
        this.zDWsfFRp = ((Or.VX4rr) jqavhAXYSYCVY).aXYSYCVY();
        zPJpxWz();
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(new Dr.AAnYcst(getAlgorithmName(), 128, jqavh, TPlO3.eszJ2B0a(z10)));
        this.osx7Pl0E = true;
    }

    @Override // org.bouncycastle.crypto.BgOcqi
    public byte ivfTYNl(byte b10) {
        return (byte) (b10 ^ dUI84());
    }

    public final int oZ7qYn(int i10) {
        int[] iArr = this.aXYSYCVY;
        return iArr[i10 & 255] + iArr[((i10 >> 16) & 255) + 256];
    }

    public final int osx7Pl0E(int i10, int i11, int i12) {
        return (uTIfLNK0(i10, 10) ^ uTIfLNK0(i12, 23)) + uTIfLNK0(i11, 8);
    }

    @Override // org.bouncycastle.crypto.BgOcqi
    public int processBytes(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        if (!this.osx7Pl0E) {
            throw new IllegalStateException(getAlgorithmName() + " not initialised");
        }
        if (i10 + i11 > bArr.length) {
            throw new org.bouncycastle.crypto.AXWzg4r("input buffer too short");
        }
        if (i12 + i11 > bArr2.length) {
            throw new org.bouncycastle.crypto.AfGFIA("output buffer too short");
        }
        for (int i13 = 0; i13 < i11; i13++) {
            bArr2[i12 + i13] = (byte) (bArr[i10 + i13] ^ dUI84());
        }
        return i11;
    }

    @Override // org.bouncycastle.crypto.BgOcqi
    public void reset() {
        zPJpxWz();
    }

    public final int rjljd6i(int i10) {
        int[] iArr = this.eszJ2B0a;
        return iArr[i10 & 255] + iArr[((i10 >> 16) & 255) + 256];
    }

    public final int yxejkub() {
        int iRjljd6i;
        int i10;
        int iQ1ORKN = q1ORKN(this.eLbhX59K);
        if (this.eLbhX59K < 512) {
            int[] iArr = this.eszJ2B0a;
            iArr[iQ1ORKN] = iArr[iQ1ORKN] + zDWsfFRp(iArr[eszJ2B0a(iQ1ORKN, 3)], this.eszJ2B0a[eszJ2B0a(iQ1ORKN, 10)], this.eszJ2B0a[eszJ2B0a(iQ1ORKN, 511)]);
            iRjljd6i = oZ7qYn(this.eszJ2B0a[eszJ2B0a(iQ1ORKN, 12)]);
            i10 = this.eszJ2B0a[iQ1ORKN];
        } else {
            int[] iArr2 = this.aXYSYCVY;
            iArr2[iQ1ORKN] = iArr2[iQ1ORKN] + osx7Pl0E(iArr2[eszJ2B0a(iQ1ORKN, 3)], this.aXYSYCVY[eszJ2B0a(iQ1ORKN, 10)], this.aXYSYCVY[eszJ2B0a(iQ1ORKN, 511)]);
            iRjljd6i = rjljd6i(this.aXYSYCVY[eszJ2B0a(iQ1ORKN, 12)]);
            i10 = this.aXYSYCVY[iQ1ORKN];
        }
        int i11 = i10 ^ iRjljd6i;
        this.eLbhX59K = qLLw0g(this.eLbhX59K + 1);
        return i11;
    }

    public final int zDWsfFRp(int i10, int i11, int i12) {
        return (uYRSwDm(i10, 10) ^ uYRSwDm(i12, 23)) + uYRSwDm(i11, 8);
    }

    public final void zPJpxWz() {
        if (this.zDWsfFRp.length != 16) {
            throw new IllegalArgumentException("The key must be 128 bits long");
        }
        if (this.ivfTYNl.length != 16) {
            throw new IllegalArgumentException("The IV must be 128 bits long");
        }
        this.oZ7qYn = 0;
        this.eLbhX59K = 0;
        int[] iArr = new int[1280];
        for (int i10 = 0; i10 < 16; i10++) {
            int i11 = i10 >> 2;
            iArr[i11] = ((this.zDWsfFRp[i10] & UByte.MAX_VALUE) << ((i10 & 3) * 8)) | iArr[i11];
        }
        System.arraycopy(iArr, 0, iArr, 4, 4);
        int i12 = 0;
        while (true) {
            byte[] bArr = this.ivfTYNl;
            if (i12 >= bArr.length || i12 >= 16) {
                break;
            }
            int i13 = (i12 >> 2) + 8;
            iArr[i13] = ((bArr[i12] & UByte.MAX_VALUE) << ((i12 & 3) * 8)) | iArr[i13];
            i12++;
        }
        System.arraycopy(iArr, 8, iArr, 12, 4);
        for (int i14 = 16; i14 < 1280; i14++) {
            iArr[i14] = eLbhX59K(iArr[i14 - 2]) + iArr[i14 - 7] + aXYSYCVY(iArr[i14 - 15]) + iArr[i14 - 16] + i14;
        }
        System.arraycopy(iArr, 256, this.eszJ2B0a, 0, ConstantsKt.MINIMUM_BLOCK_SIZE);
        System.arraycopy(iArr, 768, this.aXYSYCVY, 0, ConstantsKt.MINIMUM_BLOCK_SIZE);
        for (int i15 = 0; i15 < 512; i15++) {
            this.eszJ2B0a[i15] = yxejkub();
        }
        for (int i16 = 0; i16 < 512; i16++) {
            this.aXYSYCVY[i16] = yxejkub();
        }
        this.eLbhX59K = 0;
    }
}
