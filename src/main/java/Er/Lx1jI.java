package Er;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes5.dex */
public class Lx1jI extends VVpVRy {
    public final byte[] eLbhX59K;
    public final org.bouncycastle.crypto.SFMiYa ivfTYNl;
    public int zDWsfFRp;

    public Lx1jI() {
        this(org.bouncycastle.crypto.SFMiYa.ANY);
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public int doFinal(byte[] bArr, int i10) {
        if (this.zDWsfFRp != 32) {
            throw new IllegalStateException("input must be exactly 32 bytes");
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
        return "Haraka-256";
    }

    public final int oZ7qYn(byte[] bArr, byte[] bArr2, int i10) {
        Class cls = Byte.TYPE;
        byte[][] bArr3 = (byte[][]) Array.newInstance((Class<?>) cls, 2, 16);
        byte[][] bArr4 = (byte[][]) Array.newInstance((Class<?>) cls, 2, 16);
        System.arraycopy(bArr, 0, bArr3[0], 0, 16);
        System.arraycopy(bArr, 16, bArr3[1], 0, 16);
        byte[] bArr5 = bArr3[0];
        byte[][] bArr6 = VVpVRy.eszJ2B0a;
        bArr3[0] = VVpVRy.eszJ2B0a(bArr5, bArr6[0]);
        bArr3[1] = VVpVRy.eszJ2B0a(bArr3[1], bArr6[1]);
        bArr3[0] = VVpVRy.eszJ2B0a(bArr3[0], bArr6[2]);
        bArr3[1] = VVpVRy.eszJ2B0a(bArr3[1], bArr6[3]);
        rjljd6i(bArr3, bArr4);
        bArr3[0] = VVpVRy.eszJ2B0a(bArr4[0], bArr6[4]);
        bArr3[1] = VVpVRy.eszJ2B0a(bArr4[1], bArr6[5]);
        bArr3[0] = VVpVRy.eszJ2B0a(bArr3[0], bArr6[6]);
        bArr3[1] = VVpVRy.eszJ2B0a(bArr3[1], bArr6[7]);
        rjljd6i(bArr3, bArr4);
        bArr3[0] = VVpVRy.eszJ2B0a(bArr4[0], bArr6[8]);
        bArr3[1] = VVpVRy.eszJ2B0a(bArr4[1], bArr6[9]);
        bArr3[0] = VVpVRy.eszJ2B0a(bArr3[0], bArr6[10]);
        bArr3[1] = VVpVRy.eszJ2B0a(bArr3[1], bArr6[11]);
        rjljd6i(bArr3, bArr4);
        bArr3[0] = VVpVRy.eszJ2B0a(bArr4[0], bArr6[12]);
        bArr3[1] = VVpVRy.eszJ2B0a(bArr4[1], bArr6[13]);
        bArr3[0] = VVpVRy.eszJ2B0a(bArr3[0], bArr6[14]);
        bArr3[1] = VVpVRy.eszJ2B0a(bArr3[1], bArr6[15]);
        rjljd6i(bArr3, bArr4);
        bArr3[0] = VVpVRy.eszJ2B0a(bArr4[0], bArr6[16]);
        bArr3[1] = VVpVRy.eszJ2B0a(bArr4[1], bArr6[17]);
        bArr3[0] = VVpVRy.eszJ2B0a(bArr3[0], bArr6[18]);
        bArr3[1] = VVpVRy.eszJ2B0a(bArr3[1], bArr6[19]);
        rjljd6i(bArr3, bArr4);
        wt.RFQ3AA8.eszJ2B0a(16, bArr4[0], 0, bArr, 0, bArr2, i10);
        wt.RFQ3AA8.eszJ2B0a(16, bArr4[1], 0, bArr, 16, bArr2, i10 + 16);
        return 32;
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public void reset() {
        this.zDWsfFRp = 0;
        wt.MY3jR.dUI84(this.eLbhX59K);
    }

    public final void rjljd6i(byte[][] bArr, byte[][] bArr2) {
        System.arraycopy(bArr[0], 0, bArr2[0], 0, 4);
        System.arraycopy(bArr[1], 0, bArr2[0], 4, 4);
        System.arraycopy(bArr[0], 4, bArr2[0], 8, 4);
        System.arraycopy(bArr[1], 4, bArr2[0], 12, 4);
        System.arraycopy(bArr[0], 8, bArr2[1], 0, 4);
        System.arraycopy(bArr[1], 8, bArr2[1], 4, 4);
        System.arraycopy(bArr[0], 12, bArr2[1], 8, 4);
        System.arraycopy(bArr[1], 12, bArr2[1], 12, 4);
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public void update(byte b10) {
        int i10 = this.zDWsfFRp;
        if (i10 > 31) {
            throw new IllegalArgumentException("total input cannot be more than 32 bytes");
        }
        byte[] bArr = this.eLbhX59K;
        this.zDWsfFRp = i10 + 1;
        bArr[i10] = b10;
    }

    public Lx1jI(Lx1jI lx1jI) {
        org.bouncycastle.crypto.SFMiYa sFMiYa = lx1jI.ivfTYNl;
        this.ivfTYNl = sFMiYa;
        this.eLbhX59K = wt.MY3jR.oZ7qYn(lx1jI.eLbhX59K);
        this.zDWsfFRp = lx1jI.zDWsfFRp;
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(UjGBKKw.eszJ2B0a(this, getDigestSize() * 4, sFMiYa));
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public void update(byte[] bArr, int i10, int i11) {
        int i12 = this.zDWsfFRp;
        if (i12 > 32 - i11) {
            throw new IllegalArgumentException("total input cannot be more than 32 bytes");
        }
        System.arraycopy(bArr, i10, this.eLbhX59K, i12, i11);
        this.zDWsfFRp += i11;
    }

    public Lx1jI(org.bouncycastle.crypto.SFMiYa sFMiYa) {
        this.ivfTYNl = sFMiYa;
        this.eLbhX59K = new byte[32];
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(UjGBKKw.eszJ2B0a(this, getDigestSize() * 4, sFMiYa));
    }
}
