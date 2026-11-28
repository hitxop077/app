package p550s0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class W7Cnq5 extends XbU7b {
    public static String aXYSYCVY(byte[] bArr, int i10, int i11) {
        if ((i10 | i11 | ((bArr.length - i10) - i11)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i10), Integer.valueOf(i11)));
        }
        int i12 = i10 + i11;
        char[] cArr = new char[i11];
        int i13 = 0;
        while (i10 < i12) {
            byte b10 = bArr[i10];
            if (!XbU7b.MY3jR.dUI84(b10)) {
                break;
            }
            i10++;
            XbU7b.MY3jR.aXYSYCVY(b10, cArr, i13);
            i13++;
        }
        int i14 = i13;
        while (i10 < i12) {
            int i15 = i10 + 1;
            byte b11 = bArr[i10];
            if (XbU7b.MY3jR.dUI84(b11)) {
                int i16 = i14 + 1;
                XbU7b.MY3jR.aXYSYCVY(b11, cArr, i14);
                int i17 = i15;
                while (i17 < i12) {
                    byte b12 = bArr[i17];
                    if (!XbU7b.MY3jR.dUI84(b12)) {
                        break;
                    }
                    i17++;
                    XbU7b.MY3jR.aXYSYCVY(b12, cArr, i16);
                    i16++;
                }
                i14 = i16;
                i10 = i17;
            } else if (XbU7b.MY3jR.rjljd6i(b11)) {
                if (i15 >= i12) {
                    throw new IllegalArgumentException("Invalid UTF-8");
                }
                i10 += 2;
                XbU7b.MY3jR.zDWsfFRp(b11, bArr[i15], cArr, i14);
                i14++;
            } else if (XbU7b.MY3jR.oZ7qYn(b11)) {
                if (i15 >= i12 - 1) {
                    throw new IllegalArgumentException("Invalid UTF-8");
                }
                int i18 = i10 + 2;
                i10 += 3;
                XbU7b.MY3jR.eLbhX59K(b11, bArr[i15], bArr[i18], cArr, i14);
                i14++;
            } else {
                if (i15 >= i12 - 2) {
                    throw new IllegalArgumentException("Invalid UTF-8");
                }
                byte b13 = bArr[i15];
                int i19 = i10 + 3;
                byte b14 = bArr[i10 + 2];
                i10 += 4;
                XbU7b.MY3jR.eszJ2B0a(b11, b13, b14, bArr[i19], cArr, i14);
                i14 += 2;
            }
        }
        return new String(cArr, 0, i14);
    }
}
