package com.google.crypto.tink.shaded.protobuf;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class D4KLUvX {
    public static final Class eszJ2B0a = eTQUrp();
    public static final VaiTyLF aXYSYCVY = nyeBEo(false);
    public static final VaiTyLF eLbhX59K = nyeBEo(true);
    public static final VaiTyLF zDWsfFRp = new CPitRVD();

    public static void aNB31q(int i10, List list, FjjWA4N fjjWA4N, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fjjWA4N.oyaOvpOs(i10, list, z10);
    }

    public static int aXYSYCVY(List list) {
        return list.size();
    }

    public static void akPTh9t(int i10, List list, FjjWA4N fjjWA4N, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fjjWA4N.c1pvtY(i10, list, z10);
    }

    public static int bsO5Vo(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iSMxPLer = sMxPLer(list);
        return z10 ? Bv3FS.sgXstV(i10) + Bv3FS.eImdmIyv(iSMxPLer) : iSMxPLer + (size * Bv3FS.sgXstV(i10));
    }

    public static void bzHsCEa(int i10, List list, FjjWA4N fjjWA4N, CuakH3s9 cuakH3s9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fjjWA4N.myMyVU(i10, list, cuakH3s9);
    }

    public static int c1pvtY(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iEImdmIyv = eImdmIyv(list);
        return z10 ? Bv3FS.sgXstV(i10) + Bv3FS.eImdmIyv(iEImdmIyv) : iEImdmIyv + (size * Bv3FS.sgXstV(i10));
    }

    public static void ceTXybVl(Class cls) {
        Class cls2;
        if (!LksRT6.class.isAssignableFrom(cls) && (cls2 = eszJ2B0a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    public static boolean d3penA(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int dUI84(List list) {
        return list.size() * 4;
    }

    public static void dhljW(int i10, List list, FjjWA4N fjjWA4N, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fjjWA4N.q1ORKN(i10, list, z10);
    }

    public static int eImdmIyv(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof EY5bX)) {
            int iSVizei = 0;
            while (i10 < size) {
                iSVizei += Bv3FS.sVizei(((Long) list.get(i10)).longValue());
                i10++;
            }
            return iSVizei;
        }
        EY5bX eY5bX = (EY5bX) list;
        int iSVizei2 = 0;
        while (i10 < size) {
            iSVizei2 += Bv3FS.sVizei(eY5bX.zDWsfFRp(i10));
            i10++;
        }
        return iSVizei2;
    }

    public static int eLbhX59K(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iSgXstV = size * Bv3FS.sgXstV(i10);
        for (int i11 = 0; i11 < list.size(); i11++) {
            iSgXstV += Bv3FS.oZ7qYn((HicDZW) list.get(i11));
        }
        return iSgXstV;
    }

    public static Class eTQUrp() {
        try {
            return Class.forName("com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            return null;
        }
    }

    public static VaiTyLF egsKh() {
        return eLbhX59K;
    }

    public static int eszJ2B0a(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z10 ? Bv3FS.sgXstV(i10) + Bv3FS.eImdmIyv(size) : size * Bv3FS.ivfTYNl(i10, true);
    }

    public static Object f4bPf(int i10, int i11, Object obj, VaiTyLF vaiTyLF) {
        if (obj == null) {
            obj = vaiTyLF.uYRSwDm();
        }
        vaiTyLF.ivfTYNl(obj, i10, i11);
        return obj;
    }

    public static void fIz14cTt(int i10, List list, FjjWA4N fjjWA4N, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fjjWA4N.eImdmIyv(i10, list, z10);
    }

    public static void fk0tr(VaiTyLF vaiTyLF, Object obj, Object obj2) {
        vaiTyLF.mTWLV(obj, vaiTyLF.qLLw0g(vaiTyLF.dUI84(obj), vaiTyLF.dUI84(obj2)));
    }

    public static void gA0EO(I1KGSb0S i1KGSb0S, Object obj, Object obj2, long j10) {
        AjKBk.hOK23P5(obj, j10, i1KGSb0S.eszJ2B0a(AjKBk.gA0EO(obj, j10), AjKBk.gA0EO(obj2, j10)));
    }

    public static void gOqrBax(int i10, List list, FjjWA4N fjjWA4N, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fjjWA4N.egsKh(i10, list, z10);
    }

    public static void hOK23P5(int i10, List list, FjjWA4N fjjWA4N, CuakH3s9 cuakH3s9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fjjWA4N.ydGaB1bU(i10, list, cuakH3s9);
    }

    public static void htsFy(int i10, List list, FjjWA4N fjjWA4N, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fjjWA4N.rjljd6i(i10, list, z10);
    }

    public static int ivfTYNl(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof RkdvoZ)) {
            int iQ1ORKN = 0;
            while (i10 < size) {
                iQ1ORKN += Bv3FS.q1ORKN(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iQ1ORKN;
        }
        RkdvoZ rkdvoZ = (RkdvoZ) list;
        int iQ1ORKN2 = 0;
        while (i10 < size) {
            iQ1ORKN2 += Bv3FS.q1ORKN(rkdvoZ.getInt(i10));
            i10++;
        }
        return iQ1ORKN2;
    }

    public static int jAM6dcNA(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof RkdvoZ)) {
            int iEgsKh = 0;
            while (i10 < size) {
                iEgsKh += Bv3FS.egsKh(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iEgsKh;
        }
        RkdvoZ rkdvoZ = (RkdvoZ) list;
        int iEgsKh2 = 0;
        while (i10 < size) {
            iEgsKh2 += Bv3FS.egsKh(rkdvoZ.getInt(i10));
            i10++;
        }
        return iEgsKh2;
    }

    public static void jNLC3lHE(int i10, List list, FjjWA4N fjjWA4N, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fjjWA4N.jdF33N(i10, list, z10);
    }

    public static void jdF33N(NUIvmoc nUIvmoc, Object obj, Object obj2) {
        JmXmcSi jmXmcSiELbhX59K = nUIvmoc.eLbhX59K(obj2);
        if (jmXmcSiELbhX59K.zDWsfFRp()) {
            return;
        }
        nUIvmoc.zDWsfFRp(obj).oZ7qYn(jmXmcSiELbhX59K);
    }

    public static void kOOHmYh(int i10, List list, FjjWA4N fjjWA4N, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fjjWA4N.eTQUrp(i10, list, z10);
    }

    public static void m7KrVcu(int i10, List list, FjjWA4N fjjWA4N, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fjjWA4N.rJCQt16(i10, list, z10);
    }

    public static Object mK94T(int i10, List list, IMpOqqn.RFQ3AA8 rfq3aa8, Object obj, VaiTyLF vaiTyLF) {
        if (rfq3aa8 == null) {
            return obj;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                int iIntValue = ((Integer) it2.next()).intValue();
                if (!rfq3aa8.eszJ2B0a(iIntValue)) {
                    obj = f4bPf(i10, iIntValue, obj, vaiTyLF);
                    it2.remove();
                }
            }
            return obj;
        }
        int size = list.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            Integer num = (Integer) list.get(i12);
            int iIntValue2 = num.intValue();
            if (rfq3aa8.eszJ2B0a(iIntValue2)) {
                if (i12 != i11) {
                    list.set(i11, num);
                }
                i11++;
            } else {
                obj = f4bPf(i10, iIntValue2, obj, vaiTyLF);
            }
        }
        if (i11 != size) {
            list.subList(i11, size).clear();
        }
        return obj;
    }

    public static int mTWLV(int i10, List list, CuakH3s9 cuakH3s9) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iSgXstV = Bv3FS.sgXstV(i10) * size;
        for (int i11 = 0; i11 < size; i11++) {
            iSgXstV += Bv3FS.eTQUrp((QLaNltKD) list.get(i11), cuakH3s9);
        }
        return iSgXstV;
    }

    public static VaiTyLF myMyVU() {
        return zDWsfFRp;
    }

    public static int n84TFkA9(int i10, List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        int iSgXstV = Bv3FS.sgXstV(i10) * size;
        if (!(list instanceof GMtmhHQ)) {
            while (i11 < size) {
                Object obj = list.get(i11);
                iSgXstV += obj instanceof HicDZW ? Bv3FS.oZ7qYn((HicDZW) obj) : Bv3FS.myMyVU((String) obj);
                i11++;
            }
            return iSgXstV;
        }
        GMtmhHQ gMtmhHQ = (GMtmhHQ) list;
        while (i11 < size) {
            Object objJAM6dcNA = gMtmhHQ.jAM6dcNA(i11);
            iSgXstV += objJAM6dcNA instanceof HicDZW ? Bv3FS.oZ7qYn((HicDZW) objJAM6dcNA) : Bv3FS.myMyVU((String) objJAM6dcNA);
            i11++;
        }
        return iSgXstV;
    }

    public static VaiTyLF nyeBEo(boolean z10) {
        try {
            Class clsWtGiK9b = wtGiK9b();
            if (clsWtGiK9b == null) {
                return null;
            }
            return (VaiTyLF) clsWtGiK9b.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z10));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static int oZ7qYn(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z10 ? Bv3FS.sgXstV(i10) + Bv3FS.eImdmIyv(size * 8) : size * Bv3FS.yxejkub(i10, 0L);
    }

    public static void oqgjooY(int i10, List list, FjjWA4N fjjWA4N) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fjjWA4N.bsO5Vo(i10, list);
    }

    public static int osx7Pl0E(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z10 ? Bv3FS.sgXstV(i10) + Bv3FS.eImdmIyv(size * 4) : size * Bv3FS.uTIfLNK0(i10, 0);
    }

    public static int oyaOvpOs(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof EY5bX)) {
            int iD3penA = 0;
            while (i10 < size) {
                iD3penA += Bv3FS.d3penA(((Long) list.get(i10)).longValue());
                i10++;
            }
            return iD3penA;
        }
        EY5bX eY5bX = (EY5bX) list;
        int iD3penA2 = 0;
        while (i10 < size) {
            iD3penA2 += Bv3FS.d3penA(eY5bX.zDWsfFRp(i10));
            i10++;
        }
        return iD3penA2;
    }

    public static int q1ORKN(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof RkdvoZ)) {
            int iBsO5Vo = 0;
            while (i10 < size) {
                iBsO5Vo += Bv3FS.bsO5Vo(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iBsO5Vo;
        }
        RkdvoZ rkdvoZ = (RkdvoZ) list;
        int iBsO5Vo2 = 0;
        while (i10 < size) {
            iBsO5Vo2 += Bv3FS.bsO5Vo(rkdvoZ.getInt(i10));
            i10++;
        }
        return iBsO5Vo2;
    }

    public static int qLLw0g(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iQ1ORKN = q1ORKN(list);
        return z10 ? Bv3FS.sgXstV(i10) + Bv3FS.eImdmIyv(iQ1ORKN) : iQ1ORKN + (size * Bv3FS.sgXstV(i10));
    }

    public static int rJCQt16(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iJAM6dcNA = jAM6dcNA(list);
        return z10 ? Bv3FS.sgXstV(i10) + Bv3FS.eImdmIyv(iJAM6dcNA) : iJAM6dcNA + (size * Bv3FS.sgXstV(i10));
    }

    public static int rjljd6i(List list) {
        return list.size() * 8;
    }

    public static void rrOpSI(int i10, List list, FjjWA4N fjjWA4N, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fjjWA4N.eszJ2B0a(i10, list, z10);
    }

    public static int rtsRj(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iOyaOvpOs = oyaOvpOs(list);
        return z10 ? Bv3FS.sgXstV(i10) + Bv3FS.eImdmIyv(iOyaOvpOs) : iOyaOvpOs + (size * Bv3FS.sgXstV(i10));
    }

    public static int sMxPLer(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof RkdvoZ)) {
            int iANB31q = 0;
            while (i10 < size) {
                iANB31q += Bv3FS.aNB31q(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iANB31q;
        }
        RkdvoZ rkdvoZ = (RkdvoZ) list;
        int iANB31q2 = 0;
        while (i10 < size) {
            iANB31q2 += Bv3FS.aNB31q(rkdvoZ.getInt(i10));
            i10++;
        }
        return iANB31q2;
    }

    public static void sVizei(int i10, List list, FjjWA4N fjjWA4N, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fjjWA4N.oZ7qYn(i10, list, z10);
    }

    public static void sgXstV(int i10, List list, FjjWA4N fjjWA4N, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fjjWA4N.gA0EO(i10, list, z10);
    }

    public static int uTIfLNK0(int i10, List list, boolean z10) {
        if (list.size() == 0) {
            return 0;
        }
        int iUYRSwDm = uYRSwDm(list);
        return z10 ? Bv3FS.sgXstV(i10) + Bv3FS.eImdmIyv(iUYRSwDm) : iUYRSwDm + (list.size() * Bv3FS.sgXstV(i10));
    }

    public static int uYRSwDm(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof EY5bX)) {
            int iC1pvtY = 0;
            while (i10 < size) {
                iC1pvtY += Bv3FS.c1pvtY(((Long) list.get(i10)).longValue());
                i10++;
            }
            return iC1pvtY;
        }
        EY5bX eY5bX = (EY5bX) list;
        int iC1pvtY2 = 0;
        while (i10 < size) {
            iC1pvtY2 += Bv3FS.c1pvtY(eY5bX.zDWsfFRp(i10));
            i10++;
        }
        return iC1pvtY2;
    }

    public static void wZvYQ(int i10, List list, FjjWA4N fjjWA4N, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fjjWA4N.rtsRj(i10, list, z10);
    }

    public static Class wtGiK9b() {
        try {
            return Class.forName("com.google.crypto.tink.shaded.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void ydGaB1bU(int i10, List list, FjjWA4N fjjWA4N) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fjjWA4N.n84TFkA9(i10, list);
    }

    public static void yiLiUsMh(int i10, List list, FjjWA4N fjjWA4N, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fjjWA4N.osx7Pl0E(i10, list, z10);
    }

    public static int yxejkub(int i10, Object obj, CuakH3s9 cuakH3s9) {
        return Bv3FS.mK94T(i10, (QLaNltKD) obj, cuakH3s9);
    }

    public static VaiTyLF z3luKc() {
        return aXYSYCVY;
    }

    public static int zDWsfFRp(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iIvfTYNl = ivfTYNl(list);
        return z10 ? Bv3FS.sgXstV(i10) + Bv3FS.eImdmIyv(iIvfTYNl) : iIvfTYNl + (size * Bv3FS.sgXstV(i10));
    }

    public static int zPJpxWz(int i10, List list, CuakH3s9 cuakH3s9) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iRtsRj = 0;
        for (int i11 = 0; i11 < size; i11++) {
            iRtsRj += Bv3FS.rtsRj(i10, (QLaNltKD) list.get(i11), cuakH3s9);
        }
        return iRtsRj;
    }
}
