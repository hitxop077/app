package com.google.android.material.carousel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import y5za1.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class RFQ3AA8 {
    public final List aXYSYCVY;
    public final float dUI84;
    public final List eLbhX59K;
    public final AAnYcst eszJ2B0a;
    public final float[] ivfTYNl;
    public final float osx7Pl0E;
    public final float[] zDWsfFRp;

    public RFQ3AA8(AAnYcst aAnYcst, List list, List list2) {
        this.eszJ2B0a = aAnYcst;
        this.aXYSYCVY = Collections.unmodifiableList(list);
        this.eLbhX59K = Collections.unmodifiableList(list2);
        float f10 = ((AAnYcst) list.get(list.size() - 1)).eLbhX59K().eszJ2B0a - aAnYcst.eLbhX59K().eszJ2B0a;
        this.osx7Pl0E = f10;
        float f11 = aAnYcst.zPJpxWz().eszJ2B0a - ((AAnYcst) list2.get(list2.size() - 1)).zPJpxWz().eszJ2B0a;
        this.dUI84 = f11;
        this.zDWsfFRp = uTIfLNK0(f10, list, true);
        this.ivfTYNl = uTIfLNK0(f11, list2, false);
    }

    public static int aXYSYCVY(AAnYcst aAnYcst, float f10) {
        for (int iRjljd6i = aAnYcst.rjljd6i(); iRjljd6i < aAnYcst.dUI84().size(); iRjljd6i++) {
            if (f10 == ((AAnYcst.RFQ3AA8) aAnYcst.dUI84().get(iRjljd6i)).eLbhX59K) {
                return iRjljd6i;
            }
        }
        return aAnYcst.dUI84().size() - 1;
    }

    public static AAnYcst bsO5Vo(AAnYcst aAnYcst, float f10, float f11) {
        return oyaOvpOs(aAnYcst, 0, 0, f10, aAnYcst.aXYSYCVY(), aAnYcst.rjljd6i(), f11);
    }

    public static int eLbhX59K(AAnYcst aAnYcst) {
        for (int i10 = 0; i10 < aAnYcst.dUI84().size(); i10++) {
            if (!((AAnYcst.RFQ3AA8) aAnYcst.dUI84().get(i10)).ivfTYNl) {
                return i10;
            }
        }
        return -1;
    }

    public static int ivfTYNl(AAnYcst aAnYcst) {
        for (int size = aAnYcst.dUI84().size() - 1; size >= 0; size--) {
            if (!((AAnYcst.RFQ3AA8) aAnYcst.dUI84().get(size)).ivfTYNl) {
                return size;
            }
        }
        return -1;
    }

    public static boolean jAM6dcNA(y5za1.AAnYcst aAnYcst, AAnYcst aAnYcst2) {
        int iEszJ2B0a = aAnYcst.eszJ2B0a();
        if (aAnYcst.zDWsfFRp()) {
            iEszJ2B0a = aAnYcst.rjljd6i();
        }
        return aAnYcst2.oZ7qYn().aXYSYCVY + (aAnYcst2.oZ7qYn().zDWsfFRp / 2.0f) <= ((float) iEszJ2B0a) && aAnYcst2.oZ7qYn() == aAnYcst2.qLLw0g();
    }

    public static List mTWLV(y5za1.AAnYcst aAnYcst, AAnYcst aAnYcst2, float f10, float f11) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(aAnYcst2);
        int iELbhX59K = eLbhX59K(aAnYcst2);
        float fRjljd6i = aAnYcst.zDWsfFRp() ? aAnYcst.rjljd6i() : aAnYcst.eszJ2B0a();
        if (!rJCQt16(aAnYcst2) && iELbhX59K != -1) {
            int iAXYSYCVY = aAnYcst2.aXYSYCVY() - iELbhX59K;
            float f12 = aAnYcst2.eLbhX59K().aXYSYCVY - (aAnYcst2.eLbhX59K().zDWsfFRp / 2.0f);
            if (iAXYSYCVY <= 0 && aAnYcst2.eszJ2B0a().osx7Pl0E > 0.0f) {
                arrayList.add(bsO5Vo(aAnYcst2, f12 + aAnYcst2.eszJ2B0a().osx7Pl0E, fRjljd6i));
                return arrayList;
            }
            int i10 = 0;
            float f13 = 0.0f;
            while (i10 < iAXYSYCVY) {
                AAnYcst aAnYcst3 = (AAnYcst) arrayList.get(arrayList.size() - 1);
                int i11 = iELbhX59K + i10;
                int size = aAnYcst2.dUI84().size() - 1;
                float f14 = f13 + ((AAnYcst.RFQ3AA8) aAnYcst2.dUI84().get(i11)).osx7Pl0E;
                int i12 = i11 - 1;
                if (i12 >= 0) {
                    size = aXYSYCVY(aAnYcst3, ((AAnYcst.RFQ3AA8) aAnYcst2.dUI84().get(i12)).eLbhX59K) - 1;
                }
                AAnYcst aAnYcstOyaOvpOs = oyaOvpOs(aAnYcst3, iELbhX59K, size, f12 + f14, (aAnYcst2.aXYSYCVY() - i10) - 1, (aAnYcst2.rjljd6i() - i10) - 1, fRjljd6i);
                if (i10 == iAXYSYCVY - 1 && f11 > 0.0f) {
                    aAnYcstOyaOvpOs = n84TFkA9(aAnYcstOyaOvpOs, f11, fRjljd6i, true, f10);
                }
                arrayList.add(aAnYcstOyaOvpOs);
                i10++;
                f13 = f14;
            }
        } else if (f11 > 0.0f) {
            arrayList.add(n84TFkA9(aAnYcst2, f11, fRjljd6i, true, f10));
        }
        return arrayList;
    }

    public static AAnYcst n84TFkA9(AAnYcst aAnYcst, float f10, float f11, boolean z10, float f12) {
        ArrayList arrayList = new ArrayList(aAnYcst.dUI84());
        AAnYcst.C0851AAnYcst c0851AAnYcst = new AAnYcst.C0851AAnYcst(aAnYcst.osx7Pl0E(), f11);
        float fQ1ORKN = f10 / aAnYcst.q1ORKN();
        float f13 = z10 ? f10 : 0.0f;
        int i10 = 0;
        while (i10 < arrayList.size()) {
            AAnYcst.RFQ3AA8 rfq3aa8 = (AAnYcst.RFQ3AA8) arrayList.get(i10);
            if (rfq3aa8.ivfTYNl) {
                c0851AAnYcst.ivfTYNl(rfq3aa8.aXYSYCVY, rfq3aa8.eLbhX59K, rfq3aa8.zDWsfFRp, false, true, rfq3aa8.osx7Pl0E);
            } else {
                boolean z11 = i10 >= aAnYcst.aXYSYCVY() && i10 <= aAnYcst.rjljd6i();
                float f14 = rfq3aa8.zDWsfFRp - fQ1ORKN;
                float fAXYSYCVY = XbU7b.aXYSYCVY(f14, aAnYcst.osx7Pl0E(), f12);
                float f15 = (f14 / 2.0f) + f13;
                float f16 = f15 - rfq3aa8.aXYSYCVY;
                c0851AAnYcst.osx7Pl0E(f15, fAXYSYCVY, f14, z11, false, rfq3aa8.osx7Pl0E, z10 ? f16 : 0.0f, z10 ? 0.0f : f16);
                f13 += f14;
            }
            i10++;
        }
        return c0851AAnYcst.rjljd6i();
    }

    public static RFQ3AA8 osx7Pl0E(y5za1.AAnYcst aAnYcst, AAnYcst aAnYcst2, float f10, float f11, float f12) {
        return new RFQ3AA8(aAnYcst2, mTWLV(aAnYcst, aAnYcst2, f10, f11), uYRSwDm(aAnYcst, aAnYcst2, f10, f12));
    }

    public static AAnYcst oyaOvpOs(AAnYcst aAnYcst, int i10, int i11, float f10, int i12, int i13, float f11) {
        ArrayList arrayList = new ArrayList(aAnYcst.dUI84());
        arrayList.add(i11, (AAnYcst.RFQ3AA8) arrayList.remove(i10));
        AAnYcst.C0851AAnYcst c0851AAnYcst = new AAnYcst.C0851AAnYcst(aAnYcst.osx7Pl0E(), f11);
        int i14 = 0;
        while (i14 < arrayList.size()) {
            AAnYcst.RFQ3AA8 rfq3aa8 = (AAnYcst.RFQ3AA8) arrayList.get(i14);
            float f12 = rfq3aa8.zDWsfFRp;
            c0851AAnYcst.ivfTYNl(f10 + (f12 / 2.0f), rfq3aa8.eLbhX59K, f12, i14 >= i12 && i14 <= i13, rfq3aa8.ivfTYNl, rfq3aa8.osx7Pl0E);
            f10 += rfq3aa8.zDWsfFRp;
            i14++;
        }
        return c0851AAnYcst.rjljd6i();
    }

    public static boolean rJCQt16(AAnYcst aAnYcst) {
        return aAnYcst.eszJ2B0a().aXYSYCVY - (aAnYcst.eszJ2B0a().zDWsfFRp / 2.0f) >= 0.0f && aAnYcst.eszJ2B0a() == aAnYcst.zDWsfFRp();
    }

    public static AAnYcst rtsRj(List list, float f10, float[] fArr) {
        float[] fArrYxejkub = yxejkub(list, f10, fArr);
        return AAnYcst.uTIfLNK0((AAnYcst) list.get((int) fArrYxejkub[1]), (AAnYcst) list.get((int) fArrYxejkub[2]), fArrYxejkub[0]);
    }

    public static float[] uTIfLNK0(float f10, List list, boolean z10) {
        int size = list.size();
        float[] fArr = new float[size];
        int i10 = 1;
        while (i10 < size) {
            int i11 = i10 - 1;
            AAnYcst aAnYcst = (AAnYcst) list.get(i11);
            AAnYcst aAnYcst2 = (AAnYcst) list.get(i10);
            fArr[i10] = i10 == size + (-1) ? 1.0f : fArr[i11] + ((z10 ? aAnYcst2.eLbhX59K().eszJ2B0a - aAnYcst.eLbhX59K().eszJ2B0a : aAnYcst.zPJpxWz().eszJ2B0a - aAnYcst2.zPJpxWz().eszJ2B0a) / f10);
            i10++;
        }
        return fArr;
    }

    public static List uYRSwDm(y5za1.AAnYcst aAnYcst, AAnYcst aAnYcst2, float f10, float f11) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(aAnYcst2);
        int iIvfTYNl = ivfTYNl(aAnYcst2);
        float fRjljd6i = aAnYcst.zDWsfFRp() ? aAnYcst.rjljd6i() : aAnYcst.eszJ2B0a();
        if (!jAM6dcNA(aAnYcst, aAnYcst2) && iIvfTYNl != -1) {
            int iRjljd6i = iIvfTYNl - aAnYcst2.rjljd6i();
            float f12 = aAnYcst2.eLbhX59K().aXYSYCVY - (aAnYcst2.eLbhX59K().zDWsfFRp / 2.0f);
            if (iRjljd6i <= 0 && aAnYcst2.oZ7qYn().osx7Pl0E > 0.0f) {
                arrayList.add(bsO5Vo(aAnYcst2, f12 - aAnYcst2.oZ7qYn().osx7Pl0E, fRjljd6i));
                return arrayList;
            }
            int i10 = 0;
            float f13 = 0.0f;
            while (i10 < iRjljd6i) {
                AAnYcst aAnYcst3 = (AAnYcst) arrayList.get(arrayList.size() - 1);
                int i11 = iIvfTYNl - i10;
                float f14 = f13 + ((AAnYcst.RFQ3AA8) aAnYcst2.dUI84().get(i11)).osx7Pl0E;
                int i12 = i11 + 1;
                AAnYcst aAnYcstOyaOvpOs = oyaOvpOs(aAnYcst3, iIvfTYNl, i12 < aAnYcst2.dUI84().size() ? zDWsfFRp(aAnYcst3, ((AAnYcst.RFQ3AA8) aAnYcst2.dUI84().get(i12)).eLbhX59K) + 1 : 0, f12 - f14, aAnYcst2.aXYSYCVY() + i10 + 1, aAnYcst2.rjljd6i() + i10 + 1, fRjljd6i);
                if (i10 == iRjljd6i - 1 && f11 > 0.0f) {
                    aAnYcstOyaOvpOs = n84TFkA9(aAnYcstOyaOvpOs, f11, fRjljd6i, false, f10);
                }
                arrayList.add(aAnYcstOyaOvpOs);
                i10++;
                f13 = f14;
            }
        } else if (f11 > 0.0f) {
            arrayList.add(n84TFkA9(aAnYcst2, f11, fRjljd6i, false, f10));
        }
        return arrayList;
    }

    public static float[] yxejkub(List list, float f10, float[] fArr) {
        int size = list.size();
        float f11 = fArr[0];
        int i10 = 1;
        while (i10 < size) {
            float f12 = fArr[i10];
            if (f10 <= f12) {
                return new float[]{dkax3h0.MY3jR.aXYSYCVY(0.0f, 1.0f, f11, f12, f10), i10 - 1, i10};
            }
            i10++;
            f11 = f12;
        }
        return new float[]{0.0f, 0.0f, 0.0f};
    }

    public static int zDWsfFRp(AAnYcst aAnYcst, float f10) {
        for (int iAXYSYCVY = aAnYcst.aXYSYCVY() - 1; iAXYSYCVY >= 0; iAXYSYCVY--) {
            if (f10 == ((AAnYcst.RFQ3AA8) aAnYcst.dUI84().get(iAXYSYCVY)).eLbhX59K) {
                return iAXYSYCVY;
            }
        }
        return 0;
    }

    public AAnYcst dUI84() {
        return this.eszJ2B0a;
    }

    public final AAnYcst eszJ2B0a(List list, float f10, float[] fArr) {
        float[] fArrYxejkub = yxejkub(list, f10, fArr);
        return fArrYxejkub[0] >= 0.5f ? (AAnYcst) list.get((int) fArrYxejkub[2]) : (AAnYcst) list.get((int) fArrYxejkub[1]);
    }

    public AAnYcst oZ7qYn() {
        List list = this.eLbhX59K;
        return (AAnYcst) list.get(list.size() - 1);
    }

    public AAnYcst q1ORKN() {
        List list = this.aXYSYCVY;
        return (AAnYcst) list.get(list.size() - 1);
    }

    public AAnYcst qLLw0g(float f10, float f11, float f12, boolean z10) {
        float fAXYSYCVY;
        List list;
        float[] fArr;
        float f13 = this.osx7Pl0E + f11;
        float f14 = f12 - this.dUI84;
        float f15 = q1ORKN().eszJ2B0a().dUI84;
        float f16 = oZ7qYn().oZ7qYn().oZ7qYn;
        if (this.osx7Pl0E == f15) {
            f13 += f15;
        }
        if (this.dUI84 == f16) {
            f14 -= f16;
        }
        if (f10 < f13) {
            fAXYSYCVY = dkax3h0.MY3jR.aXYSYCVY(1.0f, 0.0f, f11, f13, f10);
            list = this.aXYSYCVY;
            fArr = this.zDWsfFRp;
        } else {
            if (f10 <= f14) {
                return this.eszJ2B0a;
            }
            fAXYSYCVY = dkax3h0.MY3jR.aXYSYCVY(0.0f, 1.0f, f14, f12, f10);
            list = this.eLbhX59K;
            fArr = this.ivfTYNl;
        }
        return z10 ? eszJ2B0a(list, fAXYSYCVY, fArr) : rtsRj(list, fAXYSYCVY, fArr);
    }

    public Map rjljd6i(int i10, int i11, int i12, boolean z10) {
        float fOsx7Pl0E = this.eszJ2B0a.osx7Pl0E();
        HashMap map = new HashMap();
        int i13 = 0;
        int i14 = 0;
        while (true) {
            if (i13 >= i10) {
                break;
            }
            int i15 = z10 ? (i10 - i13) - 1 : i13;
            if (i15 * fOsx7Pl0E * (z10 ? -1 : 1) > i12 - this.dUI84 || i13 >= i10 - this.eLbhX59K.size()) {
                Integer numValueOf = Integer.valueOf(i15);
                List list = this.eLbhX59K;
                map.put(numValueOf, (AAnYcst) list.get(znp7wap.MY3jR.eLbhX59K(i14, 0, list.size() - 1)));
                i14++;
            }
            i13++;
        }
        int i16 = 0;
        for (int i17 = i10 - 1; i17 >= 0; i17--) {
            int i18 = z10 ? (i10 - i17) - 1 : i17;
            if (i18 * fOsx7Pl0E * (z10 ? -1 : 1) < i11 + this.osx7Pl0E || i17 < this.aXYSYCVY.size()) {
                Integer numValueOf2 = Integer.valueOf(i18);
                List list2 = this.aXYSYCVY;
                map.put(numValueOf2, (AAnYcst) list2.get(znp7wap.MY3jR.eLbhX59K(i16, 0, list2.size() - 1)));
                i16++;
            }
        }
        return map;
    }

    public AAnYcst zPJpxWz(float f10, float f11, float f12) {
        return qLLw0g(f10, f11, f12, false);
    }
}
