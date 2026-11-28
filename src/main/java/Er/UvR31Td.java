package Er;

/* JADX INFO: loaded from: classes5.dex */
public abstract class UvR31Td {
    public static byte[] aXYSYCVY(byte[] bArr, int i10, int i11) {
        return bArr.length == i11 ? wt.MY3jR.mTWLV(eLbhX59K(i11 * 8), bArr) : wt.MY3jR.mTWLV(eLbhX59K(i11 * 8), wt.MY3jR.c1pvtY(bArr, i10, i11 + i10));
    }

    public static byte[] eLbhX59K(long j10) {
        long j11 = j10;
        byte b10 = 1;
        while (true) {
            j11 >>= 8;
            if (j11 == 0) {
                break;
            }
            b10 = (byte) (b10 + 1);
        }
        byte[] bArr = new byte[b10 + 1];
        bArr[0] = b10;
        for (int i10 = 1; i10 <= b10; i10++) {
            bArr[i10] = (byte) (j10 >> ((b10 - i10) * 8));
        }
        return bArr;
    }

    public static byte[] eszJ2B0a(byte b10) {
        return wt.MY3jR.mTWLV(eLbhX59K(8L), new byte[]{b10});
    }

    public static byte[] zDWsfFRp(long j10) {
        long j11 = j10;
        byte b10 = 1;
        while (true) {
            j11 >>= 8;
            if (j11 == 0) {
                break;
            }
            b10 = (byte) (b10 + 1);
        }
        byte[] bArr = new byte[b10 + 1];
        bArr[b10] = b10;
        for (int i10 = 0; i10 < b10; i10++) {
            bArr[i10] = (byte) (j10 >> (((b10 - i10) - 1) * 8));
        }
        return bArr;
    }
}
