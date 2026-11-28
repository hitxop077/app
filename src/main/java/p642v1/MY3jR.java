package p642v1;

import com.google.zxing.NUIvmoc;
import com.google.zxing.RFQ3AA8;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import p095d1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class MY3jR {
    public static final int[] eszJ2B0a = {0, 4, 1, 5};
    public static final int[] aXYSYCVY = {6, 2, 7, 3};
    public static final int[] eLbhX59K = {8, 1, 1, 1, 1, 1, 1, 3};
    public static final int[] zDWsfFRp = {7, 1, 1, 3, 1, 1, 1, 2, 1};

    public static List aXYSYCVY(boolean z10, AAnYcst aAnYcst) {
        int iELbhX59K;
        float fZDWsfFRp;
        ArrayList<NUIvmoc[]> arrayList = new ArrayList();
        int iMax = 0;
        int i10 = 0;
        loop0: while (true) {
            int i11 = i10;
            while (iMax < aAnYcst.rjljd6i()) {
                NUIvmoc[] nUIvmocArrOsx7Pl0E = osx7Pl0E(aAnYcst, iMax, i10);
                if (nUIvmocArrOsx7Pl0E[0] == null && nUIvmocArrOsx7Pl0E[3] == null) {
                    if (i11 == 0) {
                        break;
                    }
                    for (NUIvmoc[] nUIvmocArr : arrayList) {
                        NUIvmoc nUIvmoc = nUIvmocArr[1];
                        if (nUIvmoc != null) {
                            iMax = (int) Math.max(iMax, nUIvmoc.zDWsfFRp());
                        }
                        NUIvmoc nUIvmoc2 = nUIvmocArr[3];
                        if (nUIvmoc2 != null) {
                            iMax = Math.max(iMax, (int) nUIvmoc2.zDWsfFRp());
                        }
                    }
                    iMax += 5;
                    i10 = 0;
                } else {
                    arrayList.add(nUIvmocArrOsx7Pl0E);
                    if (!z10) {
                        break loop0;
                    }
                    NUIvmoc nUIvmoc3 = nUIvmocArrOsx7Pl0E[2];
                    if (nUIvmoc3 != null) {
                        iELbhX59K = (int) nUIvmoc3.eLbhX59K();
                        fZDWsfFRp = nUIvmocArrOsx7Pl0E[2].zDWsfFRp();
                    } else {
                        iELbhX59K = (int) nUIvmocArrOsx7Pl0E[4].eLbhX59K();
                        fZDWsfFRp = nUIvmocArrOsx7Pl0E[4].zDWsfFRp();
                    }
                    iMax = (int) fZDWsfFRp;
                    i10 = iELbhX59K;
                    i11 = 1;
                }
            }
            break loop0;
        }
        return arrayList;
    }

    public static float dUI84(int[] iArr, int[] iArr2, float f10) {
        int length = iArr.length;
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            i10 += iArr[i12];
            i11 += iArr2[i12];
        }
        if (i10 < i11) {
            return Float.POSITIVE_INFINITY;
        }
        float f11 = i10;
        float f12 = f11 / i11;
        float f13 = f10 * f12;
        float f14 = 0.0f;
        for (int i13 = 0; i13 < length; i13++) {
            int i14 = iArr[i13];
            float f15 = iArr2[i13] * f12;
            float f16 = i14;
            float f17 = f16 > f15 ? f16 - f15 : f15 - f16;
            if (f17 > f13) {
                return Float.POSITIVE_INFINITY;
            }
            f14 += f17;
        }
        return f14 / f11;
    }

    public static AAnYcst eLbhX59K(RFQ3AA8 rfq3aa8, Map map, boolean z10) {
        AAnYcst aAnYcstEszJ2B0a = rfq3aa8.eszJ2B0a();
        List listAXYSYCVY = aXYSYCVY(z10, aAnYcstEszJ2B0a);
        if (listAXYSYCVY.isEmpty()) {
            aAnYcstEszJ2B0a = aAnYcstEszJ2B0a.clone();
            aAnYcstEszJ2B0a.mTWLV();
            listAXYSYCVY = aXYSYCVY(z10, aAnYcstEszJ2B0a);
        }
        return new AAnYcst(aAnYcstEszJ2B0a, listAXYSYCVY);
    }

    public static void eszJ2B0a(NUIvmoc[] nUIvmocArr, NUIvmoc[] nUIvmocArr2, int[] iArr) {
        for (int i10 = 0; i10 < iArr.length; i10++) {
            nUIvmocArr[iArr[i10]] = nUIvmocArr2[i10];
        }
    }

    public static NUIvmoc[] ivfTYNl(AAnYcst aAnYcst, int i10, int i11, int i12, int i13, int[] iArr) {
        int i14;
        boolean z10;
        int[] iArr2;
        NUIvmoc[] nUIvmocArr = new NUIvmoc[4];
        int[] iArr3 = iArr;
        int[] iArr4 = new int[iArr3.length];
        int i15 = i12;
        while (true) {
            if (i15 >= i10) {
                i14 = i15;
                z10 = false;
                break;
            }
            int[] iArrZDWsfFRp = zDWsfFRp(aAnYcst, i13, i15, i11, false, iArr3, iArr4);
            if (iArrZDWsfFRp != null) {
                do {
                    i14 = i15;
                    iArr2 = iArrZDWsfFRp;
                    if (i14 <= 0) {
                        break;
                    }
                    i15 = i14 - 1;
                    iArrZDWsfFRp = zDWsfFRp(aAnYcst, i13, i15, i11, false, iArr, iArr4);
                } while (iArrZDWsfFRp != null);
                float f10 = i14;
                nUIvmocArr[0] = new NUIvmoc(iArr2[0], f10);
                nUIvmocArr[1] = new NUIvmoc(iArr2[1], f10);
                z10 = true;
                break;
            }
            i15 += 5;
            iArr3 = iArr;
        }
        int i16 = i14 + 1;
        if (z10) {
            int[] iArr5 = {(int) nUIvmocArr[0].eLbhX59K(), (int) nUIvmocArr[1].eLbhX59K()};
            int i17 = i16;
            int i18 = 0;
            while (i17 < i10) {
                int[] iArrZDWsfFRp2 = zDWsfFRp(aAnYcst, iArr5[0], i17, i11, false, iArr, iArr4);
                if (iArrZDWsfFRp2 != null && Math.abs(iArr5[0] - iArrZDWsfFRp2[0]) < 5 && Math.abs(iArr5[1] - iArrZDWsfFRp2[1]) < 5) {
                    iArr5 = iArrZDWsfFRp2;
                    i18 = 0;
                } else {
                    if (i18 > 25) {
                        break;
                    }
                    i18++;
                }
                i17++;
            }
            i16 = i17 - (i18 + 1);
            float f11 = i16;
            nUIvmocArr[2] = new NUIvmoc(iArr5[0], f11);
            nUIvmocArr[3] = new NUIvmoc(iArr5[1], f11);
        }
        if (i16 - i14 < 10) {
            Arrays.fill(nUIvmocArr, (Object) null);
        }
        return nUIvmocArr;
    }

    public static NUIvmoc[] osx7Pl0E(AAnYcst aAnYcst, int i10, int i11) {
        int iRjljd6i = aAnYcst.rjljd6i();
        int iUYRSwDm = aAnYcst.uYRSwDm();
        NUIvmoc[] nUIvmocArr = new NUIvmoc[8];
        int iZDWsfFRp = i10;
        int i12 = i11;
        eszJ2B0a(nUIvmocArr, ivfTYNl(aAnYcst, iRjljd6i, iUYRSwDm, iZDWsfFRp, i12, eLbhX59K), eszJ2B0a);
        NUIvmoc nUIvmoc = nUIvmocArr[4];
        if (nUIvmoc != null) {
            int iELbhX59K = (int) nUIvmoc.eLbhX59K();
            iZDWsfFRp = (int) nUIvmocArr[4].zDWsfFRp();
            i12 = iELbhX59K;
        }
        eszJ2B0a(nUIvmocArr, ivfTYNl(aAnYcst, iRjljd6i, iUYRSwDm, iZDWsfFRp, i12, zDWsfFRp), aXYSYCVY);
        return nUIvmocArr;
    }

    public static int[] zDWsfFRp(AAnYcst aAnYcst, int i10, int i11, int i12, boolean z10, int[] iArr, int[] iArr2) {
        Arrays.fill(iArr2, 0, iArr2.length, 0);
        int i13 = 0;
        while (aAnYcst.ivfTYNl(i10, i11) && i10 > 0) {
            int i14 = i13 + 1;
            if (i13 >= 3) {
                break;
            }
            i10--;
            i13 = i14;
        }
        int length = iArr.length;
        boolean z11 = z10;
        int i15 = 0;
        int i16 = i10;
        while (i10 < i12) {
            if (aAnYcst.ivfTYNl(i10, i11) != z11) {
                iArr2[i15] = iArr2[i15] + 1;
            } else {
                if (i15 != length - 1) {
                    i15++;
                } else {
                    if (dUI84(iArr2, iArr, 0.8f) < 0.42f) {
                        return new int[]{i16, i10};
                    }
                    i16 += iArr2[0] + iArr2[1];
                    int i17 = i15 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i17);
                    iArr2[i17] = 0;
                    iArr2[i15] = 0;
                    i15--;
                }
                iArr2[i15] = 1;
                z11 = !z11;
            }
            i10++;
        }
        if (i15 != length - 1 || dUI84(iArr2, iArr, 0.8f) >= 0.42f) {
            return null;
        }
        return new int[]{i16, i10 - 1};
    }
}
