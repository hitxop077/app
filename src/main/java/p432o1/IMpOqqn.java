package p432o1;

import com.google.zxing.Bv3FS;
import com.google.zxing.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class IMpOqqn extends LksRT6 {
    public final int[] rjljd6i = new int[4];
    public static final int[] zPJpxWz = {1, 1, 1, 1, 1, 1};
    public static final int[][] qLLw0g = {new int[]{56, 52, 50, 49, 44, 38, 35, 42, 41, 37}, new int[]{7, 11, 13, 14, 19, 25, 28, 21, 22, 26}};

    public static String jAM6dcNA(String str) {
        char[] cArr = new char[6];
        str.getChars(1, 7, cArr, 0);
        StringBuilder sb2 = new StringBuilder(12);
        sb2.append(str.charAt(0));
        char c10 = cArr[5];
        switch (c10) {
            case '0':
            case '1':
            case '2':
                sb2.append(cArr, 0, 2);
                sb2.append(c10);
                sb2.append("0000");
                sb2.append(cArr, 2, 3);
                break;
            case '3':
                sb2.append(cArr, 0, 3);
                sb2.append("00000");
                sb2.append(cArr, 3, 2);
                break;
            case '4':
                sb2.append(cArr, 0, 4);
                sb2.append("00000");
                sb2.append(cArr[4]);
                break;
            default:
                sb2.append(cArr, 0, 5);
                sb2.append("0000");
                sb2.append(c10);
                break;
        }
        if (str.length() >= 8) {
            sb2.append(str.charAt(7));
        }
        return sb2.toString();
    }

    public static void rtsRj(StringBuilder sb2, int i10) throws Bv3FS {
        for (int i11 = 0; i11 <= 1; i11++) {
            for (int i12 = 0; i12 < 10; i12++) {
                if (i10 == qLLw0g[i11][i12]) {
                    sb2.insert(0, (char) (i11 + 48));
                    sb2.append((char) (i12 + 48));
                    return;
                }
            }
        }
        throw Bv3FS.getNotFoundInstance();
    }

    @Override // p432o1.LksRT6
    public boolean dUI84(String str) {
        return super.dUI84(jAM6dcNA(str));
    }

    @Override // p432o1.LksRT6
    public MY3jR mTWLV() {
        return MY3jR.UPC_E;
    }

    @Override // p432o1.LksRT6
    public int qLLw0g(p095d1.MY3jR mY3jR, int[] iArr, StringBuilder sb2) throws Bv3FS {
        int[] iArr2 = this.rjljd6i;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iUYRSwDm = mY3jR.uYRSwDm();
        int i10 = iArr[1];
        int i11 = 0;
        for (int i12 = 0; i12 < 6 && i10 < iUYRSwDm; i12++) {
            int iRjljd6i = LksRT6.rjljd6i(mY3jR, iArr2, i10, LksRT6.oZ7qYn);
            sb2.append((char) ((iRjljd6i % 10) + 48));
            for (int i13 : iArr2) {
                i10 += i13;
            }
            if (iRjljd6i >= 10) {
                i11 |= 1 << (5 - i12);
            }
        }
        rtsRj(sb2, i11);
        return i10;
    }

    @Override // p432o1.LksRT6
    public int[] zPJpxWz(p095d1.MY3jR mY3jR, int i10) {
        return LksRT6.uTIfLNK0(mY3jR, i10, true, zPJpxWz);
    }
}
