package hkpzcs0s;

import android.graphics.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class U080F implements UvR31Td {
    public int eszJ2B0a;

    public U080F(int i10) {
        this.eszJ2B0a = i10;
    }

    public static float[] ivfTYNl(float[] fArr, float[] fArr2) {
        if (fArr.length == 0) {
            return fArr2;
        }
        if (fArr2.length == 0) {
            return fArr;
        }
        int length = fArr.length + fArr2.length;
        float[] fArr3 = new float[length];
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13++) {
            float f10 = i11 < fArr.length ? fArr[i11] : Float.NaN;
            float f11 = i12 < fArr2.length ? fArr2[i12] : Float.NaN;
            if (Float.isNaN(f11) || f10 < f11) {
                fArr3[i13] = f10;
                i11++;
            } else if (Float.isNaN(f10) || f11 < f10) {
                fArr3[i13] = f11;
                i12++;
            } else {
                fArr3[i13] = f10;
                i11++;
                i12++;
                i10++;
            }
        }
        return i10 == 0 ? fArr3 : Arrays.copyOf(fArr3, length - i10);
    }

    public final gvghbx0k.LNd998w aXYSYCVY(gvghbx0k.LNd998w lNd998w, List list) {
        int i10 = this.eszJ2B0a * 4;
        if (list.size() <= i10) {
            return lNd998w;
        }
        float[] fArrIvfTYNl = lNd998w.ivfTYNl();
        int[] iArrZDWsfFRp = lNd998w.zDWsfFRp();
        int size = (list.size() - i10) / 2;
        float[] fArr = new float[size];
        float[] fArr2 = new float[size];
        int i11 = 0;
        while (i10 < list.size()) {
            if (i10 % 2 == 0) {
                fArr[i11] = ((Float) list.get(i10)).floatValue();
            } else {
                fArr2[i11] = ((Float) list.get(i10)).floatValue();
                i11++;
            }
            i10++;
        }
        float[] fArrIvfTYNl2 = ivfTYNl(lNd998w.ivfTYNl(), fArr);
        int length = fArrIvfTYNl2.length;
        int[] iArr = new int[length];
        for (int i12 = 0; i12 < length; i12++) {
            float f10 = fArrIvfTYNl2[i12];
            int iBinarySearch = Arrays.binarySearch(fArrIvfTYNl, f10);
            int iBinarySearch2 = Arrays.binarySearch(fArr, f10);
            if (iBinarySearch < 0 || iBinarySearch2 > 0) {
                if (iBinarySearch2 < 0) {
                    iBinarySearch2 = -(iBinarySearch2 + 1);
                }
                iArr[i12] = eLbhX59K(f10, fArr2[iBinarySearch2], fArrIvfTYNl, iArrZDWsfFRp);
            } else {
                iArr[i12] = zDWsfFRp(f10, iArrZDWsfFRp[iBinarySearch], fArr, fArr2);
            }
        }
        return new gvghbx0k.LNd998w(fArrIvfTYNl2, iArr);
    }

    public int eLbhX59K(float f10, float f11, float[] fArr, int[] iArr) {
        if (iArr.length < 2 || f10 == fArr[0]) {
            return iArr[0];
        }
        for (int i10 = 1; i10 < fArr.length; i10++) {
            float f12 = fArr[i10];
            if (f12 >= f10 || i10 == fArr.length - 1) {
                if (i10 == fArr.length - 1 && f10 >= f12) {
                    return Color.argb((int) (f11 * 255.0f), Color.red(iArr[i10]), Color.green(iArr[i10]), Color.blue(iArr[i10]));
                }
                int i11 = i10 - 1;
                float f13 = fArr[i11];
                int iELbhX59K = j05nfv3.LNd998w.eLbhX59K((f10 - f13) / (f12 - f13), iArr[i11], iArr[i10]);
                return Color.argb((int) (f11 * 255.0f), Color.red(iELbhX59K), Color.green(iELbhX59K), Color.blue(iELbhX59K));
            }
        }
        throw new IllegalArgumentException("Unreachable code.");
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00cf  */
    @Override // hkpzcs0s.UvR31Td
    /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
    public gvghbx0k.LNd998w eszJ2B0a(vl88n6.RFQ3AA8 rfq3aa8, float f10) {
        ArrayList arrayList = new ArrayList();
        boolean z10 = rfq3aa8.rJCQt16() == vl88n6.RFQ3AA8.AAnYcst.BEGIN_ARRAY;
        if (z10) {
            rfq3aa8.ivfTYNl();
        }
        while (rfq3aa8.rjljd6i()) {
            arrayList.add(Float.valueOf((float) rfq3aa8.qLLw0g()));
        }
        if (arrayList.size() == 4 && ((Float) arrayList.get(0)).floatValue() == 1.0f) {
            arrayList.set(0, Float.valueOf(0.0f));
            arrayList.add(Float.valueOf(1.0f));
            arrayList.add((Float) arrayList.get(1));
            arrayList.add((Float) arrayList.get(2));
            arrayList.add((Float) arrayList.get(3));
            this.eszJ2B0a = 2;
        }
        if (z10) {
            rfq3aa8.dUI84();
        }
        if (this.eszJ2B0a == -1) {
            this.eszJ2B0a = arrayList.size() / 4;
        }
        int i10 = this.eszJ2B0a;
        float[] fArr = new float[i10];
        int[] iArr = new int[i10];
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < this.eszJ2B0a * 4; i13++) {
            int i14 = i13 / 4;
            double dFloatValue = ((Float) arrayList.get(i13)).floatValue();
            int i15 = i13 % 4;
            if (i15 != 0) {
                if (i15 == 1) {
                    i11 = (int) (dFloatValue * 255.0d);
                } else if (i15 == 2) {
                    i12 = (int) (dFloatValue * 255.0d);
                } else if (i15 == 3) {
                    iArr[i14] = Color.argb(255, i11, i12, (int) (dFloatValue * 255.0d));
                }
            } else if (i14 > 0) {
                float f11 = (float) dFloatValue;
                if (fArr[i14 - 1] >= f11) {
                    fArr[i14] = f11 + 0.01f;
                } else {
                    fArr[i14] = (float) dFloatValue;
                }
            } else {
                fArr[i14] = (float) dFloatValue;
            }
        }
        return aXYSYCVY(new gvghbx0k.LNd998w(fArr, iArr), arrayList);
    }

    public final int zDWsfFRp(float f10, int i10, float[] fArr, float[] fArr2) {
        float fRjljd6i;
        if (fArr2.length < 2 || f10 <= fArr[0]) {
            return Color.argb((int) (fArr2[0] * 255.0f), Color.red(i10), Color.green(i10), Color.blue(i10));
        }
        for (int i11 = 1; i11 < fArr.length; i11++) {
            float f11 = fArr[i11];
            if (f11 >= f10 || i11 == fArr.length - 1) {
                if (f11 <= f10) {
                    fRjljd6i = fArr2[i11];
                } else {
                    int i12 = i11 - 1;
                    float f12 = fArr[i12];
                    fRjljd6i = j05nfv3.Lx1jI.rjljd6i(fArr2[i12], fArr2[i11], (f10 - f12) / (f11 - f12));
                }
                return Color.argb((int) (fRjljd6i * 255.0f), Color.red(i10), Color.green(i10), Color.blue(i10));
            }
        }
        throw new IllegalArgumentException("Unreachable code.");
    }
}
