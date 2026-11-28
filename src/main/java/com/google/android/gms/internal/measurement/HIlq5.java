package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class HIlq5 {
    public static final JRn7sZ eszJ2B0a = new PIpdEzP();

    public static void aNB31q(int i10, List list, MGkQJbs mGkQJbs, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        mGkQJbs.mK94T(i10, list, z10);
    }

    public static int aXYSYCVY(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZgyCN88q = size * EknO3.zgyCN88q(i10);
        for (int i11 = 0; i11 < list.size(); i11++) {
            iZgyCN88q += EknO3.eTQUrp((QYn9P) list.get(i11));
        }
        return iZgyCN88q;
    }

    public static void bsO5Vo(int i10, List list, MGkQJbs mGkQJbs, GJMKnq gJMKnq) {
        if (list == null || list.isEmpty()) {
            return;
        }
        mGkQJbs.z3luKc(i10, list, gJMKnq);
    }

    public static void bzHsCEa(int i10, List list, MGkQJbs mGkQJbs, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        mGkQJbs.aXYSYCVY(i10, list, z10);
    }

    public static int c1pvtY(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * EknO3.oFBLnx7(i10, 0);
    }

    public static void ceTXybVl(int i10, List list, MGkQJbs mGkQJbs, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        mGkQJbs.gA0EO(i10, list, z10);
    }

    public static int d3penA(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return f4bPf(list) + (size * EknO3.zgyCN88q(i10));
    }

    public static Object dUI84(Object obj, int i10, int i11, Object obj2, JRn7sZ jRn7sZ) {
        if (obj2 == null) {
            obj2 = jRn7sZ.rjljd6i(obj);
        }
        jRn7sZ.osx7Pl0E(obj2, i10, i11);
        return obj2;
    }

    public static int eImdmIyv(List list) {
        return list.size() << 2;
    }

    public static int eLbhX59K(int i10, List list, GJMKnq gJMKnq) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iC1pvtY = 0;
        for (int i11 = 0; i11 < size; i11++) {
            iC1pvtY += EknO3.c1pvtY(i10, (Si68Zh) list.get(i11), gJMKnq);
        }
        return iC1pvtY;
    }

    public static int eTQUrp(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * EknO3.fIz14cTt(i10, 0L);
    }

    public static int egsKh(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof RnbdIhH)) {
            int iAkPTh9t = 0;
            while (i10 < size) {
                iAkPTh9t += EknO3.akPTh9t(((Long) list.get(i10)).longValue());
                i10++;
            }
            return iAkPTh9t;
        }
        RnbdIhH rnbdIhH = (RnbdIhH) list;
        int iAkPTh9t2 = 0;
        while (i10 < size) {
            iAkPTh9t2 += EknO3.akPTh9t(rnbdIhH.rjljd6i(i10));
            i10++;
        }
        return iAkPTh9t2;
    }

    public static int eszJ2B0a(int i10, Object obj, GJMKnq gJMKnq) {
        return EknO3.m7KrVcu(i10, (Si68Zh) obj, gJMKnq);
    }

    public static int f4bPf(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof RImouE)) {
            int iYRhi0ouT = 0;
            while (i10 < size) {
                iYRhi0ouT += EknO3.yRhi0ouT(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iYRhi0ouT;
        }
        RImouE rImouE = (RImouE) list;
        int iYRhi0ouT2 = 0;
        while (i10 < size) {
            iYRhi0ouT2 += EknO3.yRhi0ouT(rImouE.eLbhX59K(i10));
            i10++;
        }
        return iYRhi0ouT2;
    }

    public static int fIz14cTt(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return sVizei(list) + (size * EknO3.zgyCN88q(i10));
    }

    public static void fk0tr(int i10, List list, MGkQJbs mGkQJbs, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        mGkQJbs.wtGiK9b(i10, list, z10);
    }

    public static int gA0EO(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof RImouE)) {
            int iZlPyDfl = 0;
            while (i10 < size) {
                iZlPyDfl += EknO3.zlPyDfl(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iZlPyDfl;
        }
        RImouE rImouE = (RImouE) list;
        int iZlPyDfl2 = 0;
        while (i10 < size) {
            iZlPyDfl2 += EknO3.zlPyDfl(rImouE.eLbhX59K(i10));
            i10++;
        }
        return iZlPyDfl2;
    }

    public static void gOqrBax(int i10, List list, MGkQJbs mGkQJbs, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        mGkQJbs.nyeBEo(i10, list, z10);
    }

    public static int hOK23P5(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof RnbdIhH)) {
            int iAjI4U = 0;
            while (i10 < size) {
                iAjI4U += EknO3.ajI4U(((Long) list.get(i10)).longValue());
                i10++;
            }
            return iAjI4U;
        }
        RnbdIhH rnbdIhH = (RnbdIhH) list;
        int iAjI4U2 = 0;
        while (i10 < size) {
            iAjI4U2 += EknO3.ajI4U(rnbdIhH.rjljd6i(i10));
            i10++;
        }
        return iAjI4U2;
    }

    public static int ivfTYNl(List list) {
        return list.size();
    }

    public static int jAM6dcNA(int i10, List list, GJMKnq gJMKnq) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZgyCN88q = EknO3.zgyCN88q(i10) * size;
        for (int i11 = 0; i11 < size; i11++) {
            iZgyCN88q += EknO3.dUI84((Si68Zh) list.get(i11), gJMKnq);
        }
        return iZgyCN88q;
    }

    public static void jNLC3lHE(int i10, List list, MGkQJbs mGkQJbs, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        mGkQJbs.f4bPf(i10, list, z10);
    }

    public static int jdF33N(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return gA0EO(list) + (size * EknO3.zgyCN88q(i10));
    }

    public static void kOOHmYh(int i10, List list, MGkQJbs mGkQJbs, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        mGkQJbs.ivfTYNl(i10, list, z10);
    }

    public static void m7KrVcu(int i10, List list, MGkQJbs mGkQJbs, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        mGkQJbs.eImdmIyv(i10, list, z10);
    }

    public static void mK94T(int i10, List list, MGkQJbs mGkQJbs, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        mGkQJbs.eszJ2B0a(i10, list, z10);
    }

    public static boolean mTWLV(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void myMyVU(int i10, List list, MGkQJbs mGkQJbs, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        mGkQJbs.zDWsfFRp(i10, list, z10);
    }

    public static void n84TFkA9(int i10, List list, MGkQJbs mGkQJbs) {
        if (list == null || list.isEmpty()) {
            return;
        }
        mGkQJbs.myMyVU(i10, list);
    }

    public static int nyeBEo(List list) {
        return list.size() << 3;
    }

    public static Object oZ7qYn(Object obj, int i10, List list, KvB4f kvB4f, Object obj2, JRn7sZ jRn7sZ) {
        if (kvB4f == null) {
            return obj2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                int iIntValue = ((Integer) it2.next()).intValue();
                if (!kvB4f.osx7Pl0E(iIntValue)) {
                    obj2 = dUI84(obj, i10, iIntValue, obj2, jRn7sZ);
                    it2.remove();
                }
            }
            return obj2;
        }
        int size = list.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            Integer num = (Integer) list.get(i12);
            int iIntValue2 = num.intValue();
            if (kvB4f.osx7Pl0E(iIntValue2)) {
                if (i12 != i11) {
                    list.set(i11, num);
                }
                i11++;
            } else {
                obj2 = dUI84(obj, i10, iIntValue2, obj2, jRn7sZ);
            }
        }
        if (i11 != size) {
            list.subList(i11, size).clear();
        }
        return obj2;
    }

    public static JRn7sZ osx7Pl0E() {
        return eszJ2B0a;
    }

    public static int oyaOvpOs(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof RImouE)) {
            int iJNLC3lHE = 0;
            while (i10 < size) {
                iJNLC3lHE += EknO3.jNLC3lHE(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iJNLC3lHE;
        }
        RImouE rImouE = (RImouE) list;
        int iJNLC3lHE2 = 0;
        while (i10 < size) {
            iJNLC3lHE2 += EknO3.jNLC3lHE(rImouE.eLbhX59K(i10));
            i10++;
        }
        return iJNLC3lHE2;
    }

    public static void q1ORKN(M9pTPo m9pTPo, Object obj, Object obj2) {
        FKpFo fKpFoAXYSYCVY = m9pTPo.aXYSYCVY(obj2);
        if (fKpFoAXYSYCVY.eszJ2B0a.isEmpty()) {
            return;
        }
        m9pTPo.ivfTYNl(obj).osx7Pl0E(fKpFoAXYSYCVY);
    }

    public static void qLLw0g(int i10, List list, MGkQJbs mGkQJbs, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        mGkQJbs.qLLw0g(i10, list, z10);
    }

    public static int rJCQt16(int i10, List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        int iZgyCN88q = EknO3.zgyCN88q(i10) * size;
        if (!(list instanceof UqxrpY)) {
            while (i11 < size) {
                Object obj = list.get(i11);
                iZgyCN88q += obj instanceof QYn9P ? EknO3.eTQUrp((QYn9P) obj) : EknO3.wtGiK9b((String) obj);
                i11++;
            }
            return iZgyCN88q;
        }
        UqxrpY uqxrpY = (UqxrpY) list;
        while (i11 < size) {
            Object objOsx7Pl0E = uqxrpY.osx7Pl0E(i11);
            iZgyCN88q += objOsx7Pl0E instanceof QYn9P ? EknO3.eTQUrp((QYn9P) objOsx7Pl0E) : EknO3.wtGiK9b((String) objOsx7Pl0E);
            i11++;
        }
        return iZgyCN88q;
    }

    public static void rjljd6i(int i10, List list, MGkQJbs mGkQJbs) {
        if (list == null || list.isEmpty()) {
            return;
        }
        mGkQJbs.sgXstV(i10, list);
    }

    public static int rrOpSI(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return hOK23P5(list) + (size * EknO3.zgyCN88q(i10));
    }

    public static int rtsRj(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return oyaOvpOs(list) + (size * EknO3.zgyCN88q(i10));
    }

    public static void sMxPLer(int i10, List list, MGkQJbs mGkQJbs, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        mGkQJbs.yxejkub(i10, list, z10);
    }

    public static int sVizei(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof RImouE)) {
            int iK1RnCK1W = 0;
            while (i10 < size) {
                iK1RnCK1W += EknO3.k1RnCK1W(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iK1RnCK1W;
        }
        RImouE rImouE = (RImouE) list;
        int iK1RnCK1W2 = 0;
        while (i10 < size) {
            iK1RnCK1W2 += EknO3.k1RnCK1W(rImouE.eLbhX59K(i10));
            i10++;
        }
        return iK1RnCK1W2;
    }

    public static int sgXstV(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return ydGaB1bU(list) + (size * EknO3.zgyCN88q(i10));
    }

    public static void uTIfLNK0(LWoSaCGL lWoSaCGL, Object obj, Object obj2, long j10) {
        A7mylo.zPJpxWz(obj, j10, lWoSaCGL.eLbhX59K(A7mylo.nyeBEo(obj, j10), A7mylo.nyeBEo(obj2, j10)));
    }

    public static void uYRSwDm(JRn7sZ jRn7sZ, Object obj, Object obj2) {
        jRn7sZ.zPJpxWz(obj, jRn7sZ.aXYSYCVY(jRn7sZ.qLLw0g(obj), jRn7sZ.qLLw0g(obj2)));
    }

    public static void wtGiK9b(int i10, List list, MGkQJbs mGkQJbs, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        mGkQJbs.jdF33N(i10, list, z10);
    }

    public static int ydGaB1bU(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof RnbdIhH)) {
            int iSupclA = 0;
            while (i10 < size) {
                iSupclA += EknO3.supclA(((Long) list.get(i10)).longValue());
                i10++;
            }
            return iSupclA;
        }
        RnbdIhH rnbdIhH = (RnbdIhH) list;
        int iSupclA2 = 0;
        while (i10 < size) {
            iSupclA2 += EknO3.supclA(rnbdIhH.rjljd6i(i10));
            i10++;
        }
        return iSupclA2;
    }

    public static void yiLiUsMh(int i10, List list, MGkQJbs mGkQJbs, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        mGkQJbs.eLbhX59K(i10, list, z10);
    }

    public static void yxejkub(Class cls) {
        XxnYoM8.class.isAssignableFrom(cls);
    }

    public static int z3luKc(int i10, List list, boolean z10) {
        if (list.size() == 0) {
            return 0;
        }
        return egsKh(list) + (list.size() * EknO3.zgyCN88q(i10));
    }

    public static int zDWsfFRp(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * EknO3.mK94T(i10, true);
    }

    public static void zPJpxWz(int i10, List list, MGkQJbs mGkQJbs, GJMKnq gJMKnq) {
        if (list == null || list.isEmpty()) {
            return;
        }
        mGkQJbs.ceTXybVl(i10, list, gJMKnq);
    }
}
