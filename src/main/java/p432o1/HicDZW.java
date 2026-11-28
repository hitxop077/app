package p432o1;

import com.google.zxing.Bv3FS;
import com.google.zxing.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class HicDZW extends LksRT6 {
    public static final int[] zPJpxWz = {0, 11, 13, 14, 19, 25, 28, 21, 22, 26};
    public final int[] rjljd6i = new int[4];

    public static void jAM6dcNA(StringBuilder sb2, int i10) throws Bv3FS {
        for (int i11 = 0; i11 < 10; i11++) {
            if (i10 == zPJpxWz[i11]) {
                sb2.insert(0, (char) (i11 + 48));
                return;
            }
        }
        throw Bv3FS.getNotFoundInstance();
    }

    @Override // p432o1.LksRT6
    public MY3jR mTWLV() {
        return MY3jR.EAN_13;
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
        jAM6dcNA(sb2, i11);
        int i14 = LksRT6.uTIfLNK0(mY3jR, i10, true, LksRT6.ivfTYNl)[1];
        for (int i15 = 0; i15 < 6 && i14 < iUYRSwDm; i15++) {
            sb2.append((char) (LksRT6.rjljd6i(mY3jR, iArr2, i14, LksRT6.dUI84) + 48));
            for (int i16 : iArr2) {
                i14 += i16;
            }
        }
        return i14;
    }
}
