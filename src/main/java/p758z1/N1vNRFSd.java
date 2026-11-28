package p758z1;

import com.google.zxing.Bv3FS;
import com.google.zxing.NUIvmoc;
import com.google.zxing.O5Z56VT6;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class N1vNRFSd {
    public boolean eLbhX59K;
    public final p095d1.AAnYcst eszJ2B0a;
    public final O5Z56VT6 ivfTYNl;
    public final List aXYSYCVY = new ArrayList();
    public final int[] zDWsfFRp = new int[5];

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Serializable, Comparator {
        private final float average;

        private AAnYcst(float f10) {
            this.average = f10;
        }

        @Override // java.util.Comparator
        public int compare(LNd998w lNd998w, LNd998w lNd998w2) {
            int iCompare = Integer.compare(lNd998w2.oZ7qYn(), lNd998w.oZ7qYn());
            return iCompare == 0 ? Float.compare(Math.abs(lNd998w.rjljd6i() - this.average), Math.abs(lNd998w2.rjljd6i() - this.average)) : iCompare;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Serializable, Comparator {
        private final float average;

        private RFQ3AA8(float f10) {
            this.average = f10;
        }

        @Override // java.util.Comparator
        public int compare(LNd998w lNd998w, LNd998w lNd998w2) {
            return Float.compare(Math.abs(lNd998w2.rjljd6i() - this.average), Math.abs(lNd998w.rjljd6i() - this.average));
        }
    }

    public N1vNRFSd(p095d1.AAnYcst aAnYcst, O5Z56VT6 o5z56vt6) {
        this.eszJ2B0a = aAnYcst;
        this.ivfTYNl = o5z56vt6;
    }

    public static float eszJ2B0a(int[] iArr, int i10) {
        return ((i10 - iArr[4]) - iArr[3]) - (iArr[2] / 2.0f);
    }

    public static boolean oZ7qYn(int[] iArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < 5; i11++) {
            int i12 = iArr[i11];
            if (i12 == 0) {
                return false;
            }
            i10 += i12;
        }
        if (i10 < 7) {
            return false;
        }
        float f10 = i10 / 7.0f;
        float f11 = f10 / 2.0f;
        return Math.abs(f10 - ((float) iArr[0])) < f11 && Math.abs(f10 - ((float) iArr[1])) < f11 && Math.abs((f10 * 3.0f) - ((float) iArr[2])) < 3.0f * f11 && Math.abs(f10 - ((float) iArr[3])) < f11 && Math.abs(f10 - ((float) iArr[4])) < f11;
    }

    public static boolean rjljd6i(int[] iArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < 5; i11++) {
            int i12 = iArr[i11];
            if (i12 == 0) {
                return false;
            }
            i10 += i12;
        }
        if (i10 < 7) {
            return false;
        }
        float f10 = i10 / 7.0f;
        float f11 = f10 / 1.333f;
        return Math.abs(f10 - ((float) iArr[0])) < f11 && Math.abs(f10 - ((float) iArr[1])) < f11 && Math.abs((f10 * 3.0f) - ((float) iArr[2])) < 3.0f * f11 && Math.abs(f10 - ((float) iArr[3])) < f11 && Math.abs(f10 - ((float) iArr[4])) < f11;
    }

    public final void aXYSYCVY(int[] iArr) {
        for (int i10 = 0; i10 < iArr.length; i10++) {
            iArr[i10] = 0;
        }
    }

    public final int dUI84() {
        if (this.aXYSYCVY.size() <= 1) {
            return 0;
        }
        LNd998w lNd998w = null;
        for (LNd998w lNd998w2 : this.aXYSYCVY) {
            if (lNd998w2.oZ7qYn() >= 2) {
                if (lNd998w != null) {
                    this.eLbhX59K = true;
                    return ((int) (Math.abs(lNd998w.eLbhX59K() - lNd998w2.eLbhX59K()) - Math.abs(lNd998w.zDWsfFRp() - lNd998w2.zDWsfFRp()))) / 2;
                }
                lNd998w = lNd998w2;
            }
        }
        return 0;
    }

    public final boolean eLbhX59K(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int[] iArrZPJpxWz = zPJpxWz();
        int i15 = 0;
        while (i10 >= i15 && i11 >= i15 && this.eszJ2B0a.ivfTYNl(i11 - i15, i10 - i15)) {
            iArrZPJpxWz[2] = iArrZPJpxWz[2] + 1;
            i15++;
        }
        if (iArrZPJpxWz[2] == 0) {
            return false;
        }
        while (i10 >= i15 && i11 >= i15 && !this.eszJ2B0a.ivfTYNl(i11 - i15, i10 - i15)) {
            iArrZPJpxWz[1] = iArrZPJpxWz[1] + 1;
            i15++;
        }
        if (iArrZPJpxWz[1] == 0) {
            return false;
        }
        while (i10 >= i15 && i11 >= i15 && this.eszJ2B0a.ivfTYNl(i11 - i15, i10 - i15)) {
            iArrZPJpxWz[0] = iArrZPJpxWz[0] + 1;
            i15++;
        }
        if (iArrZPJpxWz[0] == 0) {
            return false;
        }
        int iRjljd6i = this.eszJ2B0a.rjljd6i();
        int iUYRSwDm = this.eszJ2B0a.uYRSwDm();
        int i16 = 1;
        while (true) {
            int i17 = i10 + i16;
            if (i17 >= iRjljd6i || (i14 = i11 + i16) >= iUYRSwDm || !this.eszJ2B0a.ivfTYNl(i14, i17)) {
                break;
            }
            iArrZPJpxWz[2] = iArrZPJpxWz[2] + 1;
            i16++;
        }
        while (true) {
            int i18 = i10 + i16;
            if (i18 >= iRjljd6i || (i13 = i11 + i16) >= iUYRSwDm || this.eszJ2B0a.ivfTYNl(i13, i18)) {
                break;
            }
            iArrZPJpxWz[3] = iArrZPJpxWz[3] + 1;
            i16++;
        }
        if (iArrZPJpxWz[3] == 0) {
            return false;
        }
        while (true) {
            int i19 = i10 + i16;
            if (i19 >= iRjljd6i || (i12 = i11 + i16) >= iUYRSwDm || !this.eszJ2B0a.ivfTYNl(i12, i19)) {
                break;
            }
            iArrZPJpxWz[4] = iArrZPJpxWz[4] + 1;
            i16++;
        }
        if (iArrZPJpxWz[4] == 0) {
            return false;
        }
        return rjljd6i(iArrZPJpxWz);
    }

    public final float ivfTYNl(int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16;
        p095d1.AAnYcst aAnYcst = this.eszJ2B0a;
        int iRjljd6i = aAnYcst.rjljd6i();
        int[] iArrZPJpxWz = zPJpxWz();
        int i17 = i10;
        while (i17 >= 0 && aAnYcst.ivfTYNl(i11, i17)) {
            iArrZPJpxWz[2] = iArrZPJpxWz[2] + 1;
            i17--;
        }
        if (i17 < 0) {
            return Float.NaN;
        }
        while (i17 >= 0 && !aAnYcst.ivfTYNl(i11, i17)) {
            int i18 = iArrZPJpxWz[1];
            if (i18 > i12) {
                break;
            }
            iArrZPJpxWz[1] = i18 + 1;
            i17--;
        }
        if (i17 >= 0 && iArrZPJpxWz[1] <= i12) {
            while (i17 >= 0 && aAnYcst.ivfTYNl(i11, i17) && (i16 = iArrZPJpxWz[0]) <= i12) {
                iArrZPJpxWz[0] = i16 + 1;
                i17--;
            }
            if (iArrZPJpxWz[0] > i12) {
                return Float.NaN;
            }
            int i19 = i10 + 1;
            while (i19 < iRjljd6i && aAnYcst.ivfTYNl(i11, i19)) {
                iArrZPJpxWz[2] = iArrZPJpxWz[2] + 1;
                i19++;
            }
            if (i19 == iRjljd6i) {
                return Float.NaN;
            }
            while (i19 < iRjljd6i && !aAnYcst.ivfTYNl(i11, i19) && (i15 = iArrZPJpxWz[3]) < i12) {
                iArrZPJpxWz[3] = i15 + 1;
                i19++;
            }
            if (i19 != iRjljd6i && iArrZPJpxWz[3] < i12) {
                while (i19 < iRjljd6i && aAnYcst.ivfTYNl(i11, i19) && (i14 = iArrZPJpxWz[4]) < i12) {
                    iArrZPJpxWz[4] = i14 + 1;
                    i19++;
                }
                int i20 = iArrZPJpxWz[4];
                if (i20 < i12 && Math.abs(((((iArrZPJpxWz[0] + iArrZPJpxWz[1]) + iArrZPJpxWz[2]) + iArrZPJpxWz[3]) + i20) - i13) * 5 < i13 * 2 && oZ7qYn(iArrZPJpxWz)) {
                    return eszJ2B0a(iArrZPJpxWz, i19);
                }
            }
        }
        return Float.NaN;
    }

    public final void mTWLV(int[] iArr) {
        iArr[0] = iArr[2];
        iArr[1] = iArr[3];
        iArr[2] = iArr[4];
        iArr[3] = 1;
        iArr[4] = 0;
    }

    public final XbU7b osx7Pl0E(Map map) throws Bv3FS {
        boolean z10 = map != null && map.containsKey(com.google.zxing.N1vNRFSd.TRY_HARDER);
        int iRjljd6i = this.eszJ2B0a.rjljd6i();
        int iUYRSwDm = this.eszJ2B0a.uYRSwDm();
        int i10 = (iRjljd6i * 3) / 388;
        if (i10 < 3 || z10) {
            i10 = 3;
        }
        int[] iArr = new int[5];
        int i11 = i10 - 1;
        boolean zUYRSwDm = false;
        while (i11 < iRjljd6i && !zUYRSwDm) {
            aXYSYCVY(iArr);
            int i12 = 0;
            int i13 = 0;
            while (i12 < iUYRSwDm) {
                if (this.eszJ2B0a.ivfTYNl(i12, i11)) {
                    if ((i13 & 1) == 1) {
                        i13++;
                    }
                    iArr[i13] = iArr[i13] + 1;
                } else if ((i13 & 1) != 0) {
                    iArr[i13] = iArr[i13] + 1;
                } else if (i13 != 4) {
                    i13++;
                    iArr[i13] = iArr[i13] + 1;
                } else if (oZ7qYn(iArr) && uTIfLNK0(iArr, i11, i12)) {
                    if (this.eLbhX59K) {
                        zUYRSwDm = uYRSwDm();
                    } else {
                        int iDUI84 = dUI84();
                        int i14 = iArr[2];
                        if (iDUI84 > i14) {
                            i11 += (iDUI84 - i14) - 2;
                            i12 = iUYRSwDm - 1;
                        }
                    }
                    aXYSYCVY(iArr);
                    i10 = 2;
                    i13 = 0;
                } else {
                    mTWLV(iArr);
                    i13 = 3;
                }
                i12++;
            }
            if (oZ7qYn(iArr) && uTIfLNK0(iArr, i11, iUYRSwDm)) {
                i10 = iArr[0];
                if (this.eLbhX59K) {
                    zUYRSwDm = uYRSwDm();
                }
            }
            i11 += i10;
        }
        LNd998w[] lNd998wArrYxejkub = yxejkub();
        NUIvmoc.ivfTYNl(lNd998wArrYxejkub);
        return new XbU7b(lNd998wArrYxejkub);
    }

    public final List q1ORKN() {
        return this.aXYSYCVY;
    }

    public final p095d1.AAnYcst qLLw0g() {
        return this.eszJ2B0a;
    }

    public final boolean uTIfLNK0(int[] iArr, int i10, int i11) {
        int i12 = iArr[0] + iArr[1] + iArr[2] + iArr[3] + iArr[4];
        int iEszJ2B0a = (int) eszJ2B0a(iArr, i11);
        float fIvfTYNl = ivfTYNl(i10, iEszJ2B0a, iArr[2], i12);
        if (!Float.isNaN(fIvfTYNl)) {
            int i13 = (int) fIvfTYNl;
            float fZDWsfFRp = zDWsfFRp(iEszJ2B0a, i13, iArr[2], i12);
            if (!Float.isNaN(fZDWsfFRp) && eLbhX59K(i13, (int) fZDWsfFRp)) {
                float f10 = i12 / 7.0f;
                for (int i14 = 0; i14 < this.aXYSYCVY.size(); i14++) {
                    LNd998w lNd998w = (LNd998w) this.aXYSYCVY.get(i14);
                    if (lNd998w.osx7Pl0E(f10, fIvfTYNl, fZDWsfFRp)) {
                        this.aXYSYCVY.set(i14, lNd998w.dUI84(fIvfTYNl, fZDWsfFRp, f10));
                        return true;
                    }
                }
                LNd998w lNd998w2 = new LNd998w(fZDWsfFRp, fIvfTYNl, f10);
                this.aXYSYCVY.add(lNd998w2);
                O5Z56VT6 o5z56vt6 = this.ivfTYNl;
                if (o5z56vt6 != null) {
                    o5z56vt6.eszJ2B0a(lNd998w2);
                }
                return true;
            }
        }
        return false;
    }

    public final boolean uYRSwDm() {
        int size = this.aXYSYCVY.size();
        float fAbs = 0.0f;
        int i10 = 0;
        float fRjljd6i = 0.0f;
        for (LNd998w lNd998w : this.aXYSYCVY) {
            if (lNd998w.oZ7qYn() >= 2) {
                i10++;
                fRjljd6i += lNd998w.rjljd6i();
            }
        }
        if (i10 < 3) {
            return false;
        }
        float f10 = fRjljd6i / size;
        Iterator it2 = this.aXYSYCVY.iterator();
        while (it2.hasNext()) {
            fAbs += Math.abs(((LNd998w) it2.next()).rjljd6i() - f10);
        }
        return fAbs <= fRjljd6i * 0.05f;
    }

    public final LNd998w[] yxejkub() throws Bv3FS {
        int size = this.aXYSYCVY.size();
        if (size < 3) {
            throw Bv3FS.getNotFoundInstance();
        }
        float fRjljd6i = 0.0f;
        if (size > 3) {
            Iterator it2 = this.aXYSYCVY.iterator();
            float f10 = 0.0f;
            float f11 = 0.0f;
            while (it2.hasNext()) {
                float fRjljd6i2 = ((LNd998w) it2.next()).rjljd6i();
                f10 += fRjljd6i2;
                f11 += fRjljd6i2 * fRjljd6i2;
            }
            float f12 = size;
            float f13 = f10 / f12;
            float fSqrt = (float) Math.sqrt((f11 / f12) - (f13 * f13));
            Collections.sort(this.aXYSYCVY, new RFQ3AA8(f13));
            float fMax = Math.max(0.2f * f13, fSqrt);
            int i10 = 0;
            while (i10 < this.aXYSYCVY.size() && this.aXYSYCVY.size() > 3) {
                if (Math.abs(((LNd998w) this.aXYSYCVY.get(i10)).rjljd6i() - f13) > fMax) {
                    this.aXYSYCVY.remove(i10);
                    i10--;
                }
                i10++;
            }
        }
        if (this.aXYSYCVY.size() > 3) {
            Iterator it3 = this.aXYSYCVY.iterator();
            while (it3.hasNext()) {
                fRjljd6i += ((LNd998w) it3.next()).rjljd6i();
            }
            Collections.sort(this.aXYSYCVY, new AAnYcst(fRjljd6i / this.aXYSYCVY.size()));
            List list = this.aXYSYCVY;
            list.subList(3, list.size()).clear();
        }
        return new LNd998w[]{(LNd998w) this.aXYSYCVY.get(0), (LNd998w) this.aXYSYCVY.get(1), (LNd998w) this.aXYSYCVY.get(2)};
    }

    public final float zDWsfFRp(int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16;
        p095d1.AAnYcst aAnYcst = this.eszJ2B0a;
        int iUYRSwDm = aAnYcst.uYRSwDm();
        int[] iArrZPJpxWz = zPJpxWz();
        int i17 = i10;
        while (i17 >= 0 && aAnYcst.ivfTYNl(i17, i11)) {
            iArrZPJpxWz[2] = iArrZPJpxWz[2] + 1;
            i17--;
        }
        if (i17 < 0) {
            return Float.NaN;
        }
        while (i17 >= 0 && !aAnYcst.ivfTYNl(i17, i11)) {
            int i18 = iArrZPJpxWz[1];
            if (i18 > i12) {
                break;
            }
            iArrZPJpxWz[1] = i18 + 1;
            i17--;
        }
        if (i17 >= 0 && iArrZPJpxWz[1] <= i12) {
            while (i17 >= 0 && aAnYcst.ivfTYNl(i17, i11) && (i16 = iArrZPJpxWz[0]) <= i12) {
                iArrZPJpxWz[0] = i16 + 1;
                i17--;
            }
            if (iArrZPJpxWz[0] > i12) {
                return Float.NaN;
            }
            int i19 = i10 + 1;
            while (i19 < iUYRSwDm && aAnYcst.ivfTYNl(i19, i11)) {
                iArrZPJpxWz[2] = iArrZPJpxWz[2] + 1;
                i19++;
            }
            if (i19 == iUYRSwDm) {
                return Float.NaN;
            }
            while (i19 < iUYRSwDm && !aAnYcst.ivfTYNl(i19, i11) && (i15 = iArrZPJpxWz[3]) < i12) {
                iArrZPJpxWz[3] = i15 + 1;
                i19++;
            }
            if (i19 != iUYRSwDm && iArrZPJpxWz[3] < i12) {
                while (i19 < iUYRSwDm && aAnYcst.ivfTYNl(i19, i11) && (i14 = iArrZPJpxWz[4]) < i12) {
                    iArrZPJpxWz[4] = i14 + 1;
                    i19++;
                }
                int i20 = iArrZPJpxWz[4];
                if (i20 < i12 && Math.abs(((((iArrZPJpxWz[0] + iArrZPJpxWz[1]) + iArrZPJpxWz[2]) + iArrZPJpxWz[3]) + i20) - i13) * 5 < i13 && oZ7qYn(iArrZPJpxWz)) {
                    return eszJ2B0a(iArrZPJpxWz, i19);
                }
            }
        }
        return Float.NaN;
    }

    public final int[] zPJpxWz() {
        aXYSYCVY(this.zDWsfFRp);
        return this.zDWsfFRp;
    }
}
