package Er;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes5.dex */
public class Bv3FS extends VVpVRy {
    public final byte[] eLbhX59K;
    public final org.bouncycastle.crypto.SFMiYa ivfTYNl;
    public int zDWsfFRp;

    public Bv3FS() {
        this(org.bouncycastle.crypto.SFMiYa.ANY);
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public int doFinal(byte[] bArr, int i10) {
        if (this.zDWsfFRp != 64) {
            throw new IllegalStateException("input must be exactly 64 bytes");
        }
        if (bArr.length - i10 < 32) {
            throw new IllegalArgumentException("output too short to receive digest");
        }
        int iOZ7qYn = oZ7qYn(this.eLbhX59K, bArr, i10);
        reset();
        return iOZ7qYn;
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public String getAlgorithmName() {
        return "Haraka-512";
    }

    public final int oZ7qYn(byte[] bArr, byte[] bArr2, int i10) {
        Class cls = Byte.TYPE;
        byte[][] bArr3 = (byte[][]) Array.newInstance((Class<?>) cls, 4, 16);
        byte[][] bArr4 = (byte[][]) Array.newInstance((Class<?>) cls, 4, 16);
        System.arraycopy(bArr, 0, bArr3[0], 0, 16);
        System.arraycopy(bArr, 16, bArr3[1], 0, 16);
        System.arraycopy(bArr, 32, bArr3[2], 0, 16);
        System.arraycopy(bArr, 48, bArr3[3], 0, 16);
        byte[] bArr5 = bArr3[0];
        byte[][] bArr6 = VVpVRy.eszJ2B0a;
        bArr3[0] = VVpVRy.eszJ2B0a(bArr5, bArr6[0]);
        bArr3[1] = VVpVRy.eszJ2B0a(bArr3[1], bArr6[1]);
        bArr3[2] = VVpVRy.eszJ2B0a(bArr3[2], bArr6[2]);
        bArr3[3] = VVpVRy.eszJ2B0a(bArr3[3], bArr6[3]);
        bArr3[0] = VVpVRy.eszJ2B0a(bArr3[0], bArr6[4]);
        bArr3[1] = VVpVRy.eszJ2B0a(bArr3[1], bArr6[5]);
        bArr3[2] = VVpVRy.eszJ2B0a(bArr3[2], bArr6[6]);
        bArr3[3] = VVpVRy.eszJ2B0a(bArr3[3], bArr6[7]);
        rjljd6i(bArr3, bArr4);
        bArr3[0] = VVpVRy.eszJ2B0a(bArr4[0], bArr6[8]);
        bArr3[1] = VVpVRy.eszJ2B0a(bArr4[1], bArr6[9]);
        bArr3[2] = VVpVRy.eszJ2B0a(bArr4[2], bArr6[10]);
        bArr3[3] = VVpVRy.eszJ2B0a(bArr4[3], bArr6[11]);
        bArr3[0] = VVpVRy.eszJ2B0a(bArr3[0], bArr6[12]);
        bArr3[1] = VVpVRy.eszJ2B0a(bArr3[1], bArr6[13]);
        bArr3[2] = VVpVRy.eszJ2B0a(bArr3[2], bArr6[14]);
        bArr3[3] = VVpVRy.eszJ2B0a(bArr3[3], bArr6[15]);
        rjljd6i(bArr3, bArr4);
        bArr3[0] = VVpVRy.eszJ2B0a(bArr4[0], bArr6[16]);
        bArr3[1] = VVpVRy.eszJ2B0a(bArr4[1], bArr6[17]);
        bArr3[2] = VVpVRy.eszJ2B0a(bArr4[2], bArr6[18]);
        bArr3[3] = VVpVRy.eszJ2B0a(bArr4[3], bArr6[19]);
        bArr3[0] = VVpVRy.eszJ2B0a(bArr3[0], bArr6[20]);
        bArr3[1] = VVpVRy.eszJ2B0a(bArr3[1], bArr6[21]);
        bArr3[2] = VVpVRy.eszJ2B0a(bArr3[2], bArr6[22]);
        bArr3[3] = VVpVRy.eszJ2B0a(bArr3[3], bArr6[23]);
        rjljd6i(bArr3, bArr4);
        bArr3[0] = VVpVRy.eszJ2B0a(bArr4[0], bArr6[24]);
        bArr3[1] = VVpVRy.eszJ2B0a(bArr4[1], bArr6[25]);
        bArr3[2] = VVpVRy.eszJ2B0a(bArr4[2], bArr6[26]);
        bArr3[3] = VVpVRy.eszJ2B0a(bArr4[3], bArr6[27]);
        bArr3[0] = VVpVRy.eszJ2B0a(bArr3[0], bArr6[28]);
        bArr3[1] = VVpVRy.eszJ2B0a(bArr3[1], bArr6[29]);
        bArr3[2] = VVpVRy.eszJ2B0a(bArr3[2], bArr6[30]);
        bArr3[3] = VVpVRy.eszJ2B0a(bArr3[3], bArr6[31]);
        rjljd6i(bArr3, bArr4);
        bArr3[0] = VVpVRy.eszJ2B0a(bArr4[0], bArr6[32]);
        bArr3[1] = VVpVRy.eszJ2B0a(bArr4[1], bArr6[33]);
        bArr3[2] = VVpVRy.eszJ2B0a(bArr4[2], bArr6[34]);
        bArr3[3] = VVpVRy.eszJ2B0a(bArr4[3], bArr6[35]);
        bArr3[0] = VVpVRy.eszJ2B0a(bArr3[0], bArr6[36]);
        bArr3[1] = VVpVRy.eszJ2B0a(bArr3[1], bArr6[37]);
        bArr3[2] = VVpVRy.eszJ2B0a(bArr3[2], bArr6[38]);
        bArr3[3] = VVpVRy.eszJ2B0a(bArr3[3], bArr6[39]);
        rjljd6i(bArr3, bArr4);
        wt.RFQ3AA8.eszJ2B0a(16, bArr4[0], 0, bArr, 0, bArr3[0], 0);
        wt.RFQ3AA8.eszJ2B0a(16, bArr4[1], 0, bArr, 16, bArr3[1], 0);
        wt.RFQ3AA8.eszJ2B0a(16, bArr4[2], 0, bArr, 32, bArr3[2], 0);
        wt.RFQ3AA8.eszJ2B0a(16, bArr4[3], 0, bArr, 48, bArr3[3], 0);
        System.arraycopy(bArr3[0], 8, bArr2, i10, 8);
        System.arraycopy(bArr3[1], 8, bArr2, i10 + 8, 8);
        System.arraycopy(bArr3[2], 0, bArr2, i10 + 16, 8);
        System.arraycopy(bArr3[3], 0, bArr2, i10 + 24, 8);
        return 32;
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public void reset() {
        this.zDWsfFRp = 0;
        wt.MY3jR.dUI84(this.eLbhX59K);
    }

    public final void rjljd6i(byte[][] bArr, byte[][] bArr2) {
        System.arraycopy(bArr[0], 12, bArr2[0], 0, 4);
        System.arraycopy(bArr[2], 12, bArr2[0], 4, 4);
        System.arraycopy(bArr[1], 12, bArr2[0], 8, 4);
        System.arraycopy(bArr[3], 12, bArr2[0], 12, 4);
        System.arraycopy(bArr[2], 0, bArr2[1], 0, 4);
        System.arraycopy(bArr[0], 0, bArr2[1], 4, 4);
        System.arraycopy(bArr[3], 0, bArr2[1], 8, 4);
        System.arraycopy(bArr[1], 0, bArr2[1], 12, 4);
        System.arraycopy(bArr[2], 4, bArr2[2], 0, 4);
        System.arraycopy(bArr[0], 4, bArr2[2], 4, 4);
        System.arraycopy(bArr[3], 4, bArr2[2], 8, 4);
        System.arraycopy(bArr[1], 4, bArr2[2], 12, 4);
        System.arraycopy(bArr[0], 8, bArr2[3], 0, 4);
        System.arraycopy(bArr[2], 8, bArr2[3], 4, 4);
        System.arraycopy(bArr[1], 8, bArr2[3], 8, 4);
        System.arraycopy(bArr[3], 8, bArr2[3], 12, 4);
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public void update(byte b10) {
        int i10 = this.zDWsfFRp;
        if (i10 > 63) {
            throw new IllegalArgumentException("total input cannot be more than 64 bytes");
        }
        byte[] bArr = this.eLbhX59K;
        this.zDWsfFRp = i10 + 1;
        bArr[i10] = b10;
    }

    public Bv3FS(Bv3FS bv3FS) {
        this.ivfTYNl = bv3FS.ivfTYNl;
        this.eLbhX59K = wt.MY3jR.oZ7qYn(bv3FS.eLbhX59K);
        this.zDWsfFRp = bv3FS.zDWsfFRp;
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public void update(byte[] bArr, int i10, int i11) {
        int i12 = this.zDWsfFRp;
        if (i12 > 64 - i11) {
            throw new IllegalArgumentException("total input cannot be more than 64 bytes");
        }
        System.arraycopy(bArr, i10, this.eLbhX59K, i12, i11);
        this.zDWsfFRp += i11;
    }

    public Bv3FS(org.bouncycastle.crypto.SFMiYa sFMiYa) {
        this.ivfTYNl = sFMiYa;
        this.eLbhX59K = new byte[64];
    }
}
