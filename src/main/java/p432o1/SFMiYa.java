package p432o1;

import com.google.zxing.Bv3FS;
import com.google.zxing.GU39Hcg;
import com.google.zxing.N1vNRFSd;
import com.google.zxing.NUIvmoc;
import com.google.zxing.VI3TfJlk;
import java.util.Map;
import p095d1.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class SFMiYa extends NUIvmoc {
    public int eszJ2B0a = -1;
    public static final int[] aXYSYCVY = {6, 8, 10, 12, 14};
    public static final int[] eLbhX59K = {1, 1, 1, 1};
    public static final int[][] zDWsfFRp = {new int[]{1, 1, 2}, new int[]{1, 1, 3}};
    public static final int[][] ivfTYNl = {new int[]{1, 1, 2, 2, 1}, new int[]{2, 1, 1, 1, 2}, new int[]{1, 2, 1, 1, 2}, new int[]{2, 2, 1, 1, 1}, new int[]{1, 1, 2, 1, 2}, new int[]{2, 1, 2, 1, 1}, new int[]{1, 2, 2, 1, 1}, new int[]{1, 1, 1, 2, 2}, new int[]{2, 1, 1, 2, 1}, new int[]{1, 2, 1, 2, 1}, new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};

    public static int dUI84(int[] iArr) throws Bv3FS {
        int length = ivfTYNl.length;
        float f10 = 0.38f;
        int i10 = -1;
        for (int i11 = 0; i11 < length; i11++) {
            float fZDWsfFRp = NUIvmoc.zDWsfFRp(iArr, ivfTYNl[i11], 0.5f);
            if (fZDWsfFRp < f10) {
                i10 = i11;
                f10 = fZDWsfFRp;
            } else if (fZDWsfFRp == f10) {
                i10 = -1;
            }
        }
        if (i10 >= 0) {
            return i10 % 10;
        }
        throw Bv3FS.getNotFoundInstance();
    }

    public static int q1ORKN(MY3jR mY3jR) throws Bv3FS {
        int iUYRSwDm = mY3jR.uYRSwDm();
        int iZPJpxWz = mY3jR.zPJpxWz(0);
        if (iZPJpxWz != iUYRSwDm) {
            return iZPJpxWz;
        }
        throw Bv3FS.getNotFoundInstance();
    }

    public static int[] qLLw0g(MY3jR mY3jR, int i10, int[] iArr) throws Bv3FS {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        int iUYRSwDm = mY3jR.uYRSwDm();
        int i11 = i10;
        boolean z10 = false;
        int i12 = 0;
        while (i10 < iUYRSwDm) {
            if (mY3jR.oZ7qYn(i10) != z10) {
                iArr2[i12] = iArr2[i12] + 1;
            } else {
                if (i12 != length - 1) {
                    i12++;
                } else {
                    if (NUIvmoc.zDWsfFRp(iArr2, iArr, 0.5f) < 0.38f) {
                        return new int[]{i11, i10};
                    }
                    i11 += iArr2[0] + iArr2[1];
                    int i13 = i12 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i13);
                    iArr2[i13] = 0;
                    iArr2[i12] = 0;
                    i12--;
                }
                iArr2[i12] = 1;
                z10 = !z10;
            }
            i10++;
        }
        throw Bv3FS.getNotFoundInstance();
    }

    public static void rjljd6i(MY3jR mY3jR, int i10, int i11, StringBuilder sb2) throws Bv3FS {
        int[] iArr = new int[10];
        int[] iArr2 = new int[5];
        int[] iArr3 = new int[5];
        while (i10 < i11) {
            NUIvmoc.ivfTYNl(mY3jR, i10, iArr);
            for (int i12 = 0; i12 < 5; i12++) {
                int i13 = i12 * 2;
                iArr2[i12] = iArr[i13];
                iArr3[i12] = iArr[i13 + 1];
            }
            sb2.append((char) (dUI84(iArr2) + 48));
            sb2.append((char) (dUI84(iArr3) + 48));
            for (int i14 = 0; i14 < 10; i14++) {
                i10 += iArr[i14];
            }
        }
    }

    @Override // p432o1.NUIvmoc
    public VI3TfJlk aXYSYCVY(int i10, MY3jR mY3jR, Map map) throws GU39Hcg, Bv3FS {
        boolean z10;
        int[] iArrZPJpxWz = zPJpxWz(mY3jR);
        int[] iArrOZ7qYn = oZ7qYn(mY3jR);
        StringBuilder sb2 = new StringBuilder(20);
        rjljd6i(mY3jR, iArrZPJpxWz[1], iArrOZ7qYn[0], sb2);
        String string = sb2.toString();
        int[] iArr = map != null ? (int[]) map.get(N1vNRFSd.ALLOWED_LENGTHS) : null;
        if (iArr == null) {
            iArr = aXYSYCVY;
        }
        int length = string.length();
        int length2 = iArr.length;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (i11 >= length2) {
                z10 = false;
                break;
            }
            int i13 = iArr[i11];
            if (length == i13) {
                z10 = true;
                break;
            }
            if (i13 > i12) {
                i12 = i13;
            }
            i11++;
        }
        if (!z10 && length > i12) {
            z10 = true;
        }
        if (!z10) {
            throw GU39Hcg.getFormatInstance();
        }
        float f10 = i10;
        return new VI3TfJlk(string, null, new NUIvmoc[]{new NUIvmoc(iArrZPJpxWz[1], f10), new NUIvmoc(iArrOZ7qYn[0], f10)}, com.google.zxing.MY3jR.ITF);
    }

    public final int[] oZ7qYn(MY3jR mY3jR) {
        int[] iArrQLLw0g;
        mY3jR.rtsRj();
        try {
            int iQ1ORKN = q1ORKN(mY3jR);
            try {
                iArrQLLw0g = qLLw0g(mY3jR, iQ1ORKN, zDWsfFRp[0]);
            } catch (Bv3FS unused) {
                iArrQLLw0g = qLLw0g(mY3jR, iQ1ORKN, zDWsfFRp[1]);
            }
            uTIfLNK0(mY3jR, iArrQLLw0g[0]);
            int i10 = iArrQLLw0g[0];
            iArrQLLw0g[0] = mY3jR.uYRSwDm() - iArrQLLw0g[1];
            iArrQLLw0g[1] = mY3jR.uYRSwDm() - i10;
            mY3jR.rtsRj();
            return iArrQLLw0g;
        } catch (Throwable th2) {
            mY3jR.rtsRj();
            throw th2;
        }
    }

    public final void uTIfLNK0(MY3jR mY3jR, int i10) throws Bv3FS {
        int i11 = this.eszJ2B0a * 10;
        if (i11 >= i10) {
            i11 = i10;
        }
        for (int i12 = i10 - 1; i11 > 0 && i12 >= 0 && !mY3jR.oZ7qYn(i12); i12--) {
            i11--;
        }
        if (i11 != 0) {
            throw Bv3FS.getNotFoundInstance();
        }
    }

    public final int[] zPJpxWz(MY3jR mY3jR) throws Bv3FS {
        int[] iArrQLLw0g = qLLw0g(mY3jR, q1ORKN(mY3jR), eLbhX59K);
        int i10 = iArrQLLw0g[1];
        int i11 = iArrQLLw0g[0];
        this.eszJ2B0a = (i10 - i11) / 4;
        uTIfLNK0(mY3jR, i11);
        return iArrQLLw0g;
    }
}
