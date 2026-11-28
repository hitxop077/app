package Er;

import kotlin.UByte;
import kotlin.io.encoding.Base64;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: classes5.dex */
public class VI3TfJlk implements org.bouncycastle.crypto.IMpOqqn, wt.Lx1jI {
    public static final byte[] oZ7qYn = {41, 46, 67, -55, -94, -40, 124, 1, Base64.padSymbol, 54, 84, -95, -20, -16, 6, 19, 98, -89, 5, -13, -64, -57, 115, -116, -104, -109, 43, -39, -68, 76, -126, -54, 30, -101, 87, 60, -3, -44, -32, 22, 103, 66, 111, 24, -118, 23, -27, 18, -66, 78, -60, -42, -38, -98, -34, 73, -96, -5, -11, -114, -69, 47, -18, 122, -87, 104, 121, -111, 21, -78, 7, 63, -108, -62, 16, -119, 11, 34, 95, 33, ByteCompanionObject.MIN_VALUE, ByteCompanionObject.MAX_VALUE, 93, -102, 90, -112, 50, 39, 53, 62, -52, -25, -65, -9, -105, 3, -1, 25, 48, -77, 72, -91, -75, -47, -41, 94, -110, 42, -84, 86, -86, -58, 79, -72, 56, -46, -106, -92, 125, -74, 118, -4, 107, -30, -100, 116, 4, -15, 69, -99, 112, 89, 100, 113, -121, 32, -122, 91, -49, 101, -26, 45, -88, 2, 27, 96, 37, -83, -82, -80, -71, -10, 28, 70, 97, 105, 52, 64, 126, 15, 85, 71, -93, 35, -35, 81, -81, 58, -61, 92, -7, -50, -70, -59, -22, 38, 44, 83, 13, 110, -123, 40, -124, 9, -45, -33, -51, -12, 65, -127, 77, 82, 106, -36, 55, -56, 108, -63, -85, -6, 36, -31, 123, 8, 12, -67, -79, 74, 120, -120, -107, -117, -29, 99, -24, 109, -23, -53, -43, -2, 59, 0, 29, 57, -14, -17, -73, 14, 102, 88, -48, -28, -90, 119, 114, -8, -21, 117, 75, 10, 49, 68, 80, -76, -113, -19, 31, 26, -37, -103, -115, 51, -97, 17, -125, 20};
    public byte[] aXYSYCVY;
    public int dUI84;
    public int eLbhX59K;
    public final org.bouncycastle.crypto.SFMiYa eszJ2B0a;
    public int ivfTYNl;
    public byte[] osx7Pl0E;
    public byte[] zDWsfFRp;

    public VI3TfJlk() {
        this(org.bouncycastle.crypto.SFMiYa.ANY);
    }

    @Override // wt.Lx1jI
    public wt.Lx1jI copy() {
        return new VI3TfJlk(this);
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public int doFinal(byte[] bArr, int i10) {
        int length = this.zDWsfFRp.length;
        int i11 = this.ivfTYNl;
        byte b10 = (byte) (length - i11);
        while (true) {
            byte[] bArr2 = this.zDWsfFRp;
            if (i11 >= bArr2.length) {
                ivfTYNl(bArr2);
                zDWsfFRp(this.zDWsfFRp);
                zDWsfFRp(this.osx7Pl0E);
                System.arraycopy(this.aXYSYCVY, this.eLbhX59K, bArr, i10, 16);
                reset();
                return 16;
            }
            bArr2[i11] = b10;
            i11++;
        }
    }

    public final void eLbhX59K(VI3TfJlk vI3TfJlk) {
        byte[] bArr = vI3TfJlk.aXYSYCVY;
        System.arraycopy(bArr, 0, this.aXYSYCVY, 0, bArr.length);
        this.eLbhX59K = vI3TfJlk.eLbhX59K;
        byte[] bArr2 = vI3TfJlk.zDWsfFRp;
        System.arraycopy(bArr2, 0, this.zDWsfFRp, 0, bArr2.length);
        this.ivfTYNl = vI3TfJlk.ivfTYNl;
        byte[] bArr3 = vI3TfJlk.osx7Pl0E;
        System.arraycopy(bArr3, 0, this.osx7Pl0E, 0, bArr3.length);
        this.dUI84 = vI3TfJlk.dUI84;
    }

    @Override // wt.Lx1jI
    public void eszJ2B0a(wt.Lx1jI lx1jI) {
        eLbhX59K((VI3TfJlk) lx1jI);
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public String getAlgorithmName() {
        return "MD2";
    }

    @Override // org.bouncycastle.crypto.IMpOqqn
    public int getByteLength() {
        return 16;
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public int getDigestSize() {
        return 16;
    }

    public void ivfTYNl(byte[] bArr) {
        byte b10 = this.osx7Pl0E[15];
        for (int i10 = 0; i10 < 16; i10++) {
            byte[] bArr2 = this.osx7Pl0E;
            b10 = (byte) (oZ7qYn[(b10 ^ bArr[i10]) & 255] ^ bArr2[i10]);
            bArr2[i10] = b10;
        }
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public void reset() {
        this.eLbhX59K = 0;
        int i10 = 0;
        while (true) {
            byte[] bArr = this.aXYSYCVY;
            if (i10 == bArr.length) {
                break;
            }
            bArr[i10] = 0;
            i10++;
        }
        this.ivfTYNl = 0;
        int i11 = 0;
        while (true) {
            byte[] bArr2 = this.zDWsfFRp;
            if (i11 == bArr2.length) {
                break;
            }
            bArr2[i11] = 0;
            i11++;
        }
        this.dUI84 = 0;
        int i12 = 0;
        while (true) {
            byte[] bArr3 = this.osx7Pl0E;
            if (i12 == bArr3.length) {
                return;
            }
            bArr3[i12] = 0;
            i12++;
        }
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public void update(byte b10) {
        byte[] bArr = this.zDWsfFRp;
        int i10 = this.ivfTYNl;
        int i11 = i10 + 1;
        this.ivfTYNl = i11;
        bArr[i10] = b10;
        if (i11 == 16) {
            ivfTYNl(bArr);
            zDWsfFRp(this.zDWsfFRp);
            this.ivfTYNl = 0;
        }
    }

    public void zDWsfFRp(byte[] bArr) {
        for (int i10 = 0; i10 < 16; i10++) {
            byte[] bArr2 = this.aXYSYCVY;
            bArr2[i10 + 16] = bArr[i10];
            bArr2[i10 + 32] = (byte) (bArr[i10] ^ bArr2[i10]);
        }
        int i11 = 0;
        for (int i12 = 0; i12 < 18; i12++) {
            for (int i13 = 0; i13 < 48; i13++) {
                byte[] bArr3 = this.aXYSYCVY;
                byte b10 = (byte) (oZ7qYn[i11] ^ bArr3[i13]);
                bArr3[i13] = b10;
                i11 = b10 & UByte.MAX_VALUE;
            }
            i11 = (i11 + i12) % 256;
        }
    }

    public VI3TfJlk(VI3TfJlk vI3TfJlk) {
        this.aXYSYCVY = new byte[48];
        this.zDWsfFRp = new byte[16];
        this.osx7Pl0E = new byte[16];
        org.bouncycastle.crypto.SFMiYa sFMiYa = vI3TfJlk.eszJ2B0a;
        this.eszJ2B0a = sFMiYa;
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(UjGBKKw.eszJ2B0a(this, 64, sFMiYa));
        eLbhX59K(vI3TfJlk);
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public void update(byte[] bArr, int i10, int i11) {
        while (this.ivfTYNl != 0 && i11 > 0) {
            update(bArr[i10]);
            i10++;
            i11--;
        }
        while (i11 >= 16) {
            System.arraycopy(bArr, i10, this.zDWsfFRp, 0, 16);
            ivfTYNl(this.zDWsfFRp);
            zDWsfFRp(this.zDWsfFRp);
            i11 -= 16;
            i10 += 16;
        }
        while (i11 > 0) {
            update(bArr[i10]);
            i10++;
            i11--;
        }
    }

    public VI3TfJlk(org.bouncycastle.crypto.SFMiYa sFMiYa) {
        this.aXYSYCVY = new byte[48];
        this.zDWsfFRp = new byte[16];
        this.osx7Pl0E = new byte[16];
        this.eszJ2B0a = sFMiYa;
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(UjGBKKw.eszJ2B0a(this, 64, sFMiYa));
        reset();
    }
}
