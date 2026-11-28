package com.google.common.collect;

import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Rdh1Vb {
    public final Comparator aXYSYCVY;
    public final Object[] eLbhX59K;
    public final int eszJ2B0a;
    public Object ivfTYNl;
    public int zDWsfFRp;

    public Rdh1Vb(Comparator comparator, int i10) {
        this.aXYSYCVY = (Comparator) com.google.common.base.O5Z56VT6.yxejkub(comparator, "comparator");
        this.eszJ2B0a = i10;
        com.google.common.base.O5Z56VT6.dUI84(i10 >= 0, "k (%s) must be >= 0", i10);
        com.google.common.base.O5Z56VT6.dUI84(i10 <= 1073741823, "k (%s) must be <= Integer.MAX_VALUE / 2", i10);
        this.eLbhX59K = new Object[lv5gyuq.MY3jR.eszJ2B0a(i10, 2)];
        this.zDWsfFRp = 0;
        this.ivfTYNl = null;
    }

    public static Rdh1Vb eszJ2B0a(int i10, Comparator comparator) {
        return new Rdh1Vb(comparator, i10);
    }

    public void aXYSYCVY(Object obj) {
        int i10 = this.eszJ2B0a;
        if (i10 == 0) {
            return;
        }
        int i11 = this.zDWsfFRp;
        if (i11 == 0) {
            this.eLbhX59K[0] = obj;
            this.ivfTYNl = obj;
            this.zDWsfFRp = 1;
            return;
        }
        if (i11 < i10) {
            Object[] objArr = this.eLbhX59K;
            this.zDWsfFRp = i11 + 1;
            objArr[i11] = obj;
            if (this.aXYSYCVY.compare(obj, PUGL0nwi.eszJ2B0a(this.ivfTYNl)) > 0) {
                this.ivfTYNl = obj;
                return;
            }
            return;
        }
        if (this.aXYSYCVY.compare(obj, PUGL0nwi.eszJ2B0a(this.ivfTYNl)) < 0) {
            Object[] objArr2 = this.eLbhX59K;
            int i12 = this.zDWsfFRp;
            int i13 = i12 + 1;
            this.zDWsfFRp = i13;
            objArr2[i12] = obj;
            if (i13 == this.eszJ2B0a * 2) {
                dUI84();
            }
        }
    }

    public final void dUI84() {
        int i10 = (this.eszJ2B0a * 2) - 1;
        int iIvfTYNl = lv5gyuq.MY3jR.ivfTYNl(i10, RoundingMode.CEILING) * 3;
        int iMax = 0;
        int i11 = 0;
        int i12 = 0;
        while (iMax < i10) {
            int iZDWsfFRp = zDWsfFRp(iMax, i10, ((iMax + i10) + 1) >>> 1);
            int i13 = this.eszJ2B0a;
            if (iZDWsfFRp <= i13) {
                if (iZDWsfFRp >= i13) {
                    break;
                }
                iMax = Math.max(iZDWsfFRp, iMax + 1);
                i12 = iZDWsfFRp;
            } else {
                i10 = iZDWsfFRp - 1;
            }
            i11++;
            if (i11 >= iIvfTYNl) {
                Arrays.sort(this.eLbhX59K, iMax, i10 + 1, this.aXYSYCVY);
                break;
            }
        }
        this.zDWsfFRp = this.eszJ2B0a;
        this.ivfTYNl = PUGL0nwi.eszJ2B0a(this.eLbhX59K[i12]);
        while (true) {
            i12++;
            if (i12 >= this.eszJ2B0a) {
                return;
            }
            if (this.aXYSYCVY.compare(PUGL0nwi.eszJ2B0a(this.eLbhX59K[i12]), PUGL0nwi.eszJ2B0a(this.ivfTYNl)) > 0) {
                this.ivfTYNl = this.eLbhX59K[i12];
            }
        }
    }

    public void eLbhX59K(Iterator it2) {
        while (it2.hasNext()) {
            aXYSYCVY(it2.next());
        }
    }

    public final void ivfTYNl(int i10, int i11) {
        Object[] objArr = this.eLbhX59K;
        Object obj = objArr[i10];
        objArr[i10] = objArr[i11];
        objArr[i11] = obj;
    }

    public List osx7Pl0E() {
        Object[] objArr = this.eLbhX59K;
        Arrays.sort(objArr, 0, this.zDWsfFRp, this.aXYSYCVY);
        int i10 = this.zDWsfFRp;
        int i11 = this.eszJ2B0a;
        if (i10 > i11) {
            Object[] objArr2 = this.eLbhX59K;
            Arrays.fill(objArr2, i11, objArr2.length, (Object) null);
            int i12 = this.eszJ2B0a;
            this.zDWsfFRp = i12;
            this.ivfTYNl = this.eLbhX59K[i12 - 1];
        }
        return Collections.unmodifiableList(Arrays.asList(Arrays.copyOf(objArr, this.zDWsfFRp)));
    }

    public final int zDWsfFRp(int i10, int i11, int i12) {
        Object objEszJ2B0a = PUGL0nwi.eszJ2B0a(this.eLbhX59K[i12]);
        Object[] objArr = this.eLbhX59K;
        objArr[i12] = objArr[i11];
        int i13 = i10;
        while (i10 < i11) {
            if (this.aXYSYCVY.compare(PUGL0nwi.eszJ2B0a(this.eLbhX59K[i10]), objEszJ2B0a) < 0) {
                ivfTYNl(i13, i10);
                i13++;
            }
            i10++;
        }
        Object[] objArr2 = this.eLbhX59K;
        objArr2[i11] = objArr2[i13];
        objArr2[i13] = objEszJ2B0a;
        return i13;
    }
}
