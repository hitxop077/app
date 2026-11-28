package Or;

/* JADX INFO: loaded from: classes5.dex */
public abstract class N1vNRFSd extends LNd998w {
    public static boolean dUI84(byte[] bArr, int i10) {
        boolean z10 = false;
        for (int i11 = i10; i11 != i10 + 8; i11++) {
            if (bArr[i11] != bArr[i11 + 8]) {
                z10 = true;
            }
        }
        return z10;
    }

    public static boolean oZ7qYn(byte[] bArr, int i10) {
        int i11 = i10;
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        while (true) {
            boolean z13 = true;
            if (i11 == i10 + 8) {
                break;
            }
            byte b10 = bArr[i11];
            byte b11 = bArr[i11 + 8];
            z10 |= b10 != b11;
            byte b12 = bArr[i11 + 16];
            z11 |= b10 != b12;
            if (b11 == b12) {
                z13 = false;
            }
            z12 |= z13;
            i11++;
        }
        return z10 && z11 && z12;
    }

    public static boolean rjljd6i(byte[] bArr, int i10) {
        return bArr.length == 16 ? dUI84(bArr, i10) : oZ7qYn(bArr, i10);
    }

    public static boolean zPJpxWz(byte[] bArr, int i10, int i11) {
        while (i10 < i11) {
            if (LNd998w.ivfTYNl(bArr, i10)) {
                return true;
            }
            i10 += 8;
        }
        return false;
    }
}
