package p758z1;

import com.google.zxing.Bv3FS;
import com.google.zxing.O5Z56VT6;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst {
    public final float dUI84;
    public final int eLbhX59K;
    public final p095d1.AAnYcst eszJ2B0a;
    public final int ivfTYNl;
    public final int osx7Pl0E;
    public final O5Z56VT6 rjljd6i;
    public final int zDWsfFRp;
    public final List aXYSYCVY = new ArrayList(5);
    public final int[] oZ7qYn = new int[3];

    public AAnYcst(p095d1.AAnYcst aAnYcst, int i10, int i11, int i12, int i13, float f10, O5Z56VT6 o5z56vt6) {
        this.eszJ2B0a = aAnYcst;
        this.eLbhX59K = i10;
        this.zDWsfFRp = i11;
        this.ivfTYNl = i12;
        this.osx7Pl0E = i13;
        this.dUI84 = f10;
        this.rjljd6i = o5z56vt6;
    }

    public static float eszJ2B0a(int[] iArr, int i10) {
        return (i10 - iArr[2]) - (iArr[1] / 2.0f);
    }

    public final float aXYSYCVY(int i10, int i11, int i12, int i13) {
        p095d1.AAnYcst aAnYcst = this.eszJ2B0a;
        int iRjljd6i = aAnYcst.rjljd6i();
        int[] iArr = this.oZ7qYn;
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        int i14 = i10;
        while (i14 >= 0 && aAnYcst.ivfTYNl(i11, i14)) {
            int i15 = iArr[1];
            if (i15 > i12) {
                break;
            }
            iArr[1] = i15 + 1;
            i14--;
        }
        if (i14 >= 0 && iArr[1] <= i12) {
            while (i14 >= 0 && !aAnYcst.ivfTYNl(i11, i14)) {
                int i16 = iArr[0];
                if (i16 > i12) {
                    break;
                }
                iArr[0] = i16 + 1;
                i14--;
            }
            if (iArr[0] > i12) {
                return Float.NaN;
            }
            int i17 = i10 + 1;
            while (i17 < iRjljd6i && aAnYcst.ivfTYNl(i11, i17)) {
                int i18 = iArr[1];
                if (i18 > i12) {
                    break;
                }
                iArr[1] = i18 + 1;
                i17++;
            }
            if (i17 != iRjljd6i && iArr[1] <= i12) {
                while (i17 < iRjljd6i && !aAnYcst.ivfTYNl(i11, i17)) {
                    int i19 = iArr[2];
                    if (i19 > i12) {
                        break;
                    }
                    iArr[2] = i19 + 1;
                    i17++;
                }
                int i20 = iArr[2];
                if (i20 <= i12 && Math.abs(((iArr[0] + iArr[1]) + i20) - i13) * 5 < i13 * 2 && zDWsfFRp(iArr)) {
                    return eszJ2B0a(iArr, i17);
                }
            }
        }
        return Float.NaN;
    }

    public MY3jR eLbhX59K() throws Bv3FS {
        MY3jR mY3jRIvfTYNl;
        MY3jR mY3jRIvfTYNl2;
        int i10 = this.eLbhX59K;
        int i11 = this.osx7Pl0E;
        int i12 = this.ivfTYNl + i10;
        int i13 = this.zDWsfFRp + (i11 / 2);
        int[] iArr = new int[3];
        for (int i14 = 0; i14 < i11; i14++) {
            int i15 = ((i14 & 1) == 0 ? (i14 + 1) / 2 : -((i14 + 1) / 2)) + i13;
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            int i16 = i10;
            while (i16 < i12 && !this.eszJ2B0a.ivfTYNl(i16, i15)) {
                i16++;
            }
            int i17 = 0;
            while (i16 < i12) {
                if (!this.eszJ2B0a.ivfTYNl(i16, i15)) {
                    if (i17 == 1) {
                        i17++;
                    }
                    iArr[i17] = iArr[i17] + 1;
                } else if (i17 == 1) {
                    iArr[1] = iArr[1] + 1;
                } else if (i17 != 2) {
                    i17++;
                    iArr[i17] = iArr[i17] + 1;
                } else {
                    if (zDWsfFRp(iArr) && (mY3jRIvfTYNl2 = ivfTYNl(iArr, i15, i16)) != null) {
                        return mY3jRIvfTYNl2;
                    }
                    iArr[0] = iArr[2];
                    iArr[1] = 1;
                    iArr[2] = 0;
                    i17 = 1;
                }
                i16++;
            }
            if (zDWsfFRp(iArr) && (mY3jRIvfTYNl = ivfTYNl(iArr, i15, i12)) != null) {
                return mY3jRIvfTYNl;
            }
        }
        if (this.aXYSYCVY.isEmpty()) {
            throw Bv3FS.getNotFoundInstance();
        }
        return (MY3jR) this.aXYSYCVY.get(0);
    }

    public final MY3jR ivfTYNl(int[] iArr, int i10, int i11) {
        int i12 = iArr[0] + iArr[1] + iArr[2];
        float fEszJ2B0a = eszJ2B0a(iArr, i11);
        float fAXYSYCVY = aXYSYCVY(i10, (int) fEszJ2B0a, iArr[1] * 2, i12);
        if (Float.isNaN(fAXYSYCVY)) {
            return null;
        }
        float f10 = ((iArr[0] + iArr[1]) + iArr[2]) / 3.0f;
        for (MY3jR mY3jR : this.aXYSYCVY) {
            if (mY3jR.osx7Pl0E(f10, fAXYSYCVY, fEszJ2B0a)) {
                return mY3jR.dUI84(fAXYSYCVY, fEszJ2B0a, f10);
            }
        }
        MY3jR mY3jR2 = new MY3jR(fEszJ2B0a, fAXYSYCVY, f10);
        this.aXYSYCVY.add(mY3jR2);
        O5Z56VT6 o5z56vt6 = this.rjljd6i;
        if (o5z56vt6 == null) {
            return null;
        }
        o5z56vt6.eszJ2B0a(mY3jR2);
        return null;
    }

    public final boolean zDWsfFRp(int[] iArr) {
        float f10 = this.dUI84;
        float f11 = f10 / 2.0f;
        for (int i10 = 0; i10 < 3; i10++) {
            if (Math.abs(f10 - iArr[i10]) >= f11) {
                return false;
            }
        }
        return true;
    }
}
