package Kr;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Jg4Z0Io9 {
    public static byte[] aXYSYCVY(byte[] bArr, int i10) {
        return wt.MY3jR.bsO5Vo(bArr, i10);
    }

    public static byte[] eLbhX59K(byte[] bArr, int i10, int i11) {
        if (bArr.length < i10 + i11) {
            i10 = bArr.length - i11;
        }
        byte[] bArr2 = new byte[i10];
        System.arraycopy(bArr, i11, bArr2, 0, i10);
        return bArr2;
    }

    public static byte[] eszJ2B0a(byte[] bArr, int i10) {
        byte[] bArr2 = new byte[i10];
        System.arraycopy(bArr, bArr.length - i10, bArr2, 0, i10);
        return bArr2;
    }

    public static byte[] zDWsfFRp(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length];
        for (int i10 = 0; i10 < bArr.length; i10++) {
            bArr3[i10] = (byte) (bArr[i10] ^ bArr2[i10]);
        }
        return bArr3;
    }
}
