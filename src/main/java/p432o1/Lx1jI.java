package p432o1;

import com.google.zxing.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Lx1jI extends LksRT6 {
    public final int[] rjljd6i = new int[4];

    @Override // p432o1.LksRT6
    public MY3jR mTWLV() {
        return MY3jR.EAN_8;
    }

    @Override // p432o1.LksRT6
    public int qLLw0g(p095d1.MY3jR mY3jR, int[] iArr, StringBuilder sb2) {
        int[] iArr2 = this.rjljd6i;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iUYRSwDm = mY3jR.uYRSwDm();
        int i10 = iArr[1];
        for (int i11 = 0; i11 < 4 && i10 < iUYRSwDm; i11++) {
            sb2.append((char) (LksRT6.rjljd6i(mY3jR, iArr2, i10, LksRT6.dUI84) + 48));
            for (int i12 : iArr2) {
                i10 += i12;
            }
        }
        int i13 = LksRT6.uTIfLNK0(mY3jR, i10, true, LksRT6.ivfTYNl)[1];
        for (int i14 = 0; i14 < 4 && i13 < iUYRSwDm; i14++) {
            sb2.append((char) (LksRT6.rjljd6i(mY3jR, iArr2, i13, LksRT6.dUI84) + 48));
            for (int i15 : iArr2) {
                i13 += i15;
            }
        }
        return i13;
    }
}
