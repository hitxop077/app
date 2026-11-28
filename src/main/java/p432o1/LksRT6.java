package p432o1;

import com.google.zxing.Bv3FS;
import com.google.zxing.GU39Hcg;
import com.google.zxing.Gyx10a;
import com.google.zxing.LNd998w;
import com.google.zxing.N1vNRFSd;
import com.google.zxing.NUIvmoc;
import com.google.zxing.O5Z56VT6;
import com.google.zxing.U080F;
import com.google.zxing.VI3TfJlk;
import java.util.Arrays;
import java.util.Map;
import p095d1.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class LksRT6 extends NUIvmoc {
    public static final int[][] dUI84;
    public static final int[][] oZ7qYn;
    public static final int[] zDWsfFRp = {1, 1, 1};
    public static final int[] ivfTYNl = {1, 1, 1, 1, 1};
    public static final int[] osx7Pl0E = {1, 1, 1, 1, 1, 1};
    public final StringBuilder eszJ2B0a = new StringBuilder(20);
    public final H8UuVVi aXYSYCVY = new H8UuVVi();
    public final VVpVRy eLbhX59K = new VVpVRy();

    static {
        int[][] iArr = {new int[]{3, 2, 1, 1}, new int[]{2, 2, 2, 1}, new int[]{2, 1, 2, 2}, new int[]{1, 4, 1, 1}, new int[]{1, 1, 3, 2}, new int[]{1, 2, 3, 1}, new int[]{1, 1, 1, 4}, new int[]{1, 3, 1, 2}, new int[]{1, 2, 1, 3}, new int[]{3, 1, 1, 2}};
        dUI84 = iArr;
        int[][] iArr2 = new int[20][];
        oZ7qYn = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, 10);
        for (int i10 = 10; i10 < 20; i10++) {
            int[] iArr3 = dUI84[i10 - 10];
            int[] iArr4 = new int[iArr3.length];
            for (int i11 = 0; i11 < iArr3.length; i11++) {
                iArr4[i11] = iArr3[(iArr3.length - i11) - 1];
            }
            oZ7qYn[i10] = iArr4;
        }
    }

    public static boolean oZ7qYn(CharSequence charSequence) {
        int length = charSequence.length();
        if (length == 0) {
            return false;
        }
        int i10 = length - 1;
        return rJCQt16(charSequence.subSequence(0, i10)) == Character.digit(charSequence.charAt(i10), 10);
    }

    public static int rJCQt16(CharSequence charSequence) throws GU39Hcg {
        int length = charSequence.length();
        int i10 = 0;
        for (int i11 = length - 1; i11 >= 0; i11 -= 2) {
            int iCharAt = charSequence.charAt(i11) - '0';
            if (iCharAt < 0 || iCharAt > 9) {
                throw GU39Hcg.getFormatInstance();
            }
            i10 += iCharAt;
        }
        int i12 = i10 * 3;
        for (int i13 = length - 2; i13 >= 0; i13 -= 2) {
            int iCharAt2 = charSequence.charAt(i13) - '0';
            if (iCharAt2 < 0 || iCharAt2 > 9) {
                throw GU39Hcg.getFormatInstance();
            }
            i12 += iCharAt2;
        }
        return (1000 - i12) % 10;
    }

    public static int rjljd6i(MY3jR mY3jR, int[] iArr, int i10, int[][] iArr2) {
        NUIvmoc.ivfTYNl(mY3jR, i10, iArr);
        int length = iArr2.length;
        float f10 = 0.48f;
        int i11 = -1;
        for (int i12 = 0; i12 < length; i12++) {
            float fZDWsfFRp = NUIvmoc.zDWsfFRp(iArr, iArr2[i12], 0.7f);
            if (fZDWsfFRp < f10) {
                i11 = i12;
                f10 = fZDWsfFRp;
            }
        }
        if (i11 >= 0) {
            return i11;
        }
        throw Bv3FS.getNotFoundInstance();
    }

    public static int[] uTIfLNK0(MY3jR mY3jR, int i10, boolean z10, int[] iArr) {
        return uYRSwDm(mY3jR, i10, z10, iArr, new int[iArr.length]);
    }

    public static int[] uYRSwDm(MY3jR mY3jR, int i10, boolean z10, int[] iArr, int[] iArr2) throws Bv3FS {
        int iUYRSwDm = mY3jR.uYRSwDm();
        int iUTIfLNK0 = z10 ? mY3jR.uTIfLNK0(i10) : mY3jR.zPJpxWz(i10);
        int length = iArr.length;
        boolean z11 = z10;
        int i11 = 0;
        int i12 = iUTIfLNK0;
        while (iUTIfLNK0 < iUYRSwDm) {
            if (mY3jR.oZ7qYn(iUTIfLNK0) != z11) {
                iArr2[i11] = iArr2[i11] + 1;
            } else {
                if (i11 != length - 1) {
                    i11++;
                } else {
                    if (NUIvmoc.zDWsfFRp(iArr2, iArr, 0.7f) < 0.48f) {
                        return new int[]{i12, iUTIfLNK0};
                    }
                    i12 += iArr2[0] + iArr2[1];
                    int i13 = i11 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i13);
                    iArr2[i13] = 0;
                    iArr2[i11] = 0;
                    i11--;
                }
                iArr2[i11] = 1;
                z11 = !z11;
            }
            iUTIfLNK0++;
        }
        throw Bv3FS.getNotFoundInstance();
    }

    public static int[] yxejkub(MY3jR mY3jR) throws Bv3FS {
        int[] iArr = new int[zDWsfFRp.length];
        int[] iArrUYRSwDm = null;
        boolean zRJCQt16 = false;
        int i10 = 0;
        while (!zRJCQt16) {
            int[] iArr2 = zDWsfFRp;
            Arrays.fill(iArr, 0, iArr2.length, 0);
            iArrUYRSwDm = uYRSwDm(mY3jR, i10, false, iArr2, iArr);
            int i11 = iArrUYRSwDm[0];
            int i12 = iArrUYRSwDm[1];
            int i13 = i11 - (i12 - i11);
            if (i13 >= 0) {
                zRJCQt16 = mY3jR.rJCQt16(i13, i11, false);
            }
            i10 = i12;
        }
        return iArrUYRSwDm;
    }

    @Override // p432o1.NUIvmoc
    public VI3TfJlk aXYSYCVY(int i10, MY3jR mY3jR, Map map) {
        return q1ORKN(i10, mY3jR, yxejkub(mY3jR), map);
    }

    public boolean dUI84(String str) {
        return oZ7qYn(str);
    }

    public abstract com.google.zxing.MY3jR mTWLV();

    public VI3TfJlk q1ORKN(int i10, MY3jR mY3jR, int[] iArr, Map map) throws GU39Hcg, LNd998w, Bv3FS {
        int length;
        String strELbhX59K;
        O5Z56VT6 o5z56vt6 = map == null ? null : (O5Z56VT6) map.get(N1vNRFSd.NEED_RESULT_POINT_CALLBACK);
        int i11 = 0;
        if (o5z56vt6 != null) {
            o5z56vt6.eszJ2B0a(new NUIvmoc((iArr[0] + iArr[1]) / 2.0f, i10));
        }
        StringBuilder sb2 = this.eszJ2B0a;
        sb2.setLength(0);
        int iQLLw0g = qLLw0g(mY3jR, iArr, sb2);
        if (o5z56vt6 != null) {
            o5z56vt6.eszJ2B0a(new NUIvmoc(iQLLw0g, i10));
        }
        int[] iArrZPJpxWz = zPJpxWz(mY3jR, iQLLw0g);
        if (o5z56vt6 != null) {
            o5z56vt6.eszJ2B0a(new NUIvmoc((iArrZPJpxWz[0] + iArrZPJpxWz[1]) / 2.0f, i10));
        }
        int i12 = iArrZPJpxWz[1];
        int i13 = (i12 - iArrZPJpxWz[0]) + i12;
        if (i13 >= mY3jR.uYRSwDm() || !mY3jR.rJCQt16(i12, i13, false)) {
            throw Bv3FS.getNotFoundInstance();
        }
        String string = sb2.toString();
        if (string.length() < 8) {
            throw GU39Hcg.getFormatInstance();
        }
        if (!dUI84(string)) {
            throw LNd998w.getChecksumInstance();
        }
        float f10 = (iArr[1] + iArr[0]) / 2.0f;
        float f11 = (iArrZPJpxWz[1] + iArrZPJpxWz[0]) / 2.0f;
        com.google.zxing.MY3jR mY3jRMTWLV = mTWLV();
        float f12 = i10;
        VI3TfJlk vI3TfJlk = new VI3TfJlk(string, null, new NUIvmoc[]{new NUIvmoc(f10, f12), new NUIvmoc(f11, f12)}, mY3jRMTWLV);
        try {
            VI3TfJlk vI3TfJlkEszJ2B0a = this.aXYSYCVY.eszJ2B0a(i10, mY3jR, iArrZPJpxWz[1]);
            vI3TfJlk.oZ7qYn(Gyx10a.UPC_EAN_EXTENSION, vI3TfJlkEszJ2B0a.osx7Pl0E());
            vI3TfJlk.dUI84(vI3TfJlkEszJ2B0a.zDWsfFRp());
            vI3TfJlk.eszJ2B0a(vI3TfJlkEszJ2B0a.ivfTYNl());
            length = vI3TfJlkEszJ2B0a.osx7Pl0E().length();
        } catch (U080F unused) {
            length = 0;
        }
        int[] iArr2 = map != null ? (int[]) map.get(N1vNRFSd.ALLOWED_EAN_EXTENSIONS) : null;
        if (iArr2 != null) {
            int length2 = iArr2.length;
            while (true) {
                if (i11 >= length2) {
                    throw Bv3FS.getNotFoundInstance();
                }
                if (length == iArr2[i11]) {
                    break;
                }
                i11++;
            }
        }
        if ((mY3jRMTWLV == com.google.zxing.MY3jR.EAN_13 || mY3jRMTWLV == com.google.zxing.MY3jR.UPC_A) && (strELbhX59K = this.eLbhX59K.eLbhX59K(string)) != null) {
            vI3TfJlk.oZ7qYn(Gyx10a.POSSIBLE_COUNTRY, strELbhX59K);
        }
        return vI3TfJlk;
    }

    public abstract int qLLw0g(MY3jR mY3jR, int[] iArr, StringBuilder sb2);

    public int[] zPJpxWz(MY3jR mY3jR, int i10) {
        return uTIfLNK0(mY3jR, i10, false, zDWsfFRp);
    }
}
