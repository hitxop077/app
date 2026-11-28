package Es;

/* JADX INFO: loaded from: classes5.dex */
public abstract class U080F {
    public static byte[] aXYSYCVY(byte[] bArr) throws org.bouncycastle.openpgp.XbU7b {
        int length = bArr.length;
        int i10 = bArr[length - 1];
        int i11 = length - (i10 & 255);
        int i12 = i11 - 1;
        int i13 = 0;
        for (int i14 = 0; i14 < length; i14++) {
            i13 |= ((i12 - i14) >> 31) & (bArr[i14] ^ i10);
        }
        if ((((40 - length) >> 31) | (length & 7) | i13) != 0) {
            throw new org.bouncycastle.openpgp.XbU7b("bad padding found in session data");
        }
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, 0, bArr2, 0, i11);
        return bArr2;
    }

    public static byte[] eszJ2B0a(byte[] bArr, boolean z10) {
        int length = bArr.length;
        int iMax = ((length >>> 3) + 1) << 3;
        if (z10) {
            iMax = Math.max(40, iMax);
        }
        byte b10 = (byte) (iMax - length);
        byte[] bArr2 = new byte[iMax];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        while (length < iMax) {
            bArr2[length] = b10;
            length++;
        }
        return bArr2;
    }
}
