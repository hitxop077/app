package com.google.protobuf;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class PNhZ1c {
    public static final Class eszJ2B0a = eTQUrp();
    public static final AjKBk aXYSYCVY = nyeBEo(false);
    public static final AjKBk eLbhX59K = nyeBEo(true);
    public static final AjKBk zDWsfFRp = new ZIAa4n();

    public static void aNB31q(int i10, List list, HUwff hUwff, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hUwff.oyaOvpOs(i10, list, z10);
    }

    public static int aXYSYCVY(List list) {
        return list.size();
    }

    public static void akPTh9t(int i10, List list, HUwff hUwff, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hUwff.c1pvtY(i10, list, z10);
    }

    public static int bsO5Vo(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iSMxPLer = sMxPLer(list);
        return z10 ? Lx1jI.fIz14cTt(i10) + Lx1jI.eTQUrp(iSMxPLer) : iSMxPLer + (size * Lx1jI.fIz14cTt(i10));
    }

    public static void bzHsCEa(int i10, List list, HUwff hUwff, KpPYc30 kpPYc30) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hUwff.myMyVU(i10, list, kpPYc30);
    }

    public static int c1pvtY(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iEImdmIyv = eImdmIyv(list);
        return z10 ? Lx1jI.fIz14cTt(i10) + Lx1jI.eTQUrp(iEImdmIyv) : iEImdmIyv + (size * Lx1jI.fIz14cTt(i10));
    }

    public static void ceTXybVl(Class cls) {
        Class cls2;
        if (!H8UuVVi.class.isAssignableFrom(cls) && (cls2 = eszJ2B0a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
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

    public static void dhljW(int i10, List list, HUwff hUwff, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hUwff.q1ORKN(i10, list, z10);
    }

    public static int eImdmIyv(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof RNKsLmd) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int iHOK23P5 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iHOK23P5 += Lx1jI.hOK23P5(((Long) list.get(i10)).longValue());
        }
        return iHOK23P5;
    }

    public static int eLbhX59K(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iFIz14cTt = size * Lx1jI.fIz14cTt(i10);
        for (int i11 = 0; i11 < list.size(); i11++) {
            iFIz14cTt += Lx1jI.rjljd6i((GU39Hcg) list.get(i11));
        }
        return iFIz14cTt;
    }

    public static Class eTQUrp() {
        try {
            return Class.forName("com.google.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            return null;
        }
    }

    public static AjKBk egsKh() {
        return eLbhX59K;
    }

    public static int eszJ2B0a(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z10 ? Lx1jI.fIz14cTt(i10) + Lx1jI.eTQUrp(size) : size * Lx1jI.ivfTYNl(i10, true);
    }

    public static Object f4bPf(Object obj, int i10, int i11, Object obj2, AjKBk ajKBk) {
        if (obj2 == null) {
            obj2 = ajKBk.osx7Pl0E(obj);
        }
        ajKBk.ivfTYNl(obj2, i10, i11);
        return obj2;
    }

    public static void fIz14cTt(int i10, List list, HUwff hUwff, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hUwff.eImdmIyv(i10, list, z10);
    }

    public static void fk0tr(AjKBk ajKBk, Object obj, Object obj2) {
        ajKBk.mTWLV(obj, ajKBk.qLLw0g(ajKBk.dUI84(obj), ajKBk.dUI84(obj2)));
    }

    public static void gA0EO(UvR31Td uvR31Td, Object obj, Object obj2, long j10) {
        Ctz0A.bzHsCEa(obj, j10, uvR31Td.eszJ2B0a(Ctz0A.z3luKc(obj, j10), Ctz0A.z3luKc(obj2, j10)));
    }

    public static void gOqrBax(int i10, List list, HUwff hUwff, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hUwff.egsKh(i10, list, z10);
    }

    public static void hOK23P5(int i10, List list, HUwff hUwff, KpPYc30 kpPYc30) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hUwff.ydGaB1bU(i10, list, kpPYc30);
    }

    public static void htsFy(int i10, List list, HUwff hUwff, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hUwff.rjljd6i(i10, list, z10);
    }

    public static int ivfTYNl(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof LksRT6)) {
            int iUTIfLNK0 = 0;
            while (i10 < size) {
                iUTIfLNK0 += Lx1jI.uTIfLNK0(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iUTIfLNK0;
        }
        LksRT6 lksRT6 = (LksRT6) list;
        int iUTIfLNK1 = 0;
        while (i10 < size) {
            iUTIfLNK1 += Lx1jI.uTIfLNK0(lksRT6.getInt(i10));
            i10++;
        }
        return iUTIfLNK1;
    }

    public static int jAM6dcNA(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof LksRT6)) {
            int iF4bPf = 0;
            while (i10 < size) {
                iF4bPf += Lx1jI.f4bPf(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iF4bPf;
        }
        LksRT6 lksRT6 = (LksRT6) list;
        int iF4bPf2 = 0;
        while (i10 < size) {
            iF4bPf2 += Lx1jI.f4bPf(lksRT6.getInt(i10));
            i10++;
        }
        return iF4bPf2;
    }

    public static void jNLC3lHE(int i10, List list, HUwff hUwff, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hUwff.jdF33N(i10, list, z10);
    }

    public static void jdF33N(Gyx10a gyx10a, Object obj, Object obj2) {
        AXWzg4r aXWzg4rELbhX59K = gyx10a.eLbhX59K(obj2);
        if (aXWzg4rELbhX59K.zPJpxWz()) {
            return;
        }
        gyx10a.zDWsfFRp(obj).mTWLV(aXWzg4rELbhX59K);
    }

    public static void kOOHmYh(int i10, List list, HUwff hUwff, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hUwff.eTQUrp(i10, list, z10);
    }

    public static void m7KrVcu(int i10, List list, HUwff hUwff, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hUwff.rJCQt16(i10, list, z10);
    }

    public static Object mK94T(Object obj, int i10, List list, RkdvoZ.RFQ3AA8 rfq3aa8, Object obj2, AjKBk ajKBk) {
        if (rfq3aa8 == null) {
            return obj2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                int iIntValue = ((Integer) it2.next()).intValue();
                if (!rfq3aa8.eszJ2B0a(iIntValue)) {
                    obj2 = f4bPf(obj, i10, iIntValue, obj2, ajKBk);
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
            if (rfq3aa8.eszJ2B0a(iIntValue2)) {
                if (i12 != i11) {
                    list.set(i11, num);
                }
                i11++;
            } else {
                obj2 = f4bPf(obj, i10, iIntValue2, obj2, ajKBk);
            }
        }
        if (i11 != size) {
            list.subList(i11, size).clear();
        }
        return obj2;
    }

    public static int mTWLV(int i10, List list, KpPYc30 kpPYc30) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iFIz14cTt = Lx1jI.fIz14cTt(i10) * size;
        for (int i11 = 0; i11 < size; i11++) {
            iFIz14cTt += Lx1jI.jdF33N((BgOcqi) list.get(i11), kpPYc30);
        }
        return iFIz14cTt;
    }

    public static AjKBk myMyVU() {
        return zDWsfFRp;
    }

    public static int n84TFkA9(int i10, List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        int iFIz14cTt = Lx1jI.fIz14cTt(i10) * size;
        if (!(list instanceof Qq2TyU2J)) {
            while (i11 < size) {
                Object obj = list.get(i11);
                iFIz14cTt += obj instanceof GU39Hcg ? Lx1jI.rjljd6i((GU39Hcg) obj) : Lx1jI.aNB31q((String) obj);
                i11++;
            }
            return iFIz14cTt;
        }
        Qq2TyU2J qq2TyU2J = (Qq2TyU2J) list;
        while (i11 < size) {
            Object objJAM6dcNA = qq2TyU2J.jAM6dcNA(i11);
            iFIz14cTt += objJAM6dcNA instanceof GU39Hcg ? Lx1jI.rjljd6i((GU39Hcg) objJAM6dcNA) : Lx1jI.aNB31q((String) objJAM6dcNA);
            i11++;
        }
        return iFIz14cTt;
    }

    public static AjKBk nyeBEo(boolean z10) {
        try {
            Class clsWtGiK9b = wtGiK9b();
            if (clsWtGiK9b == null) {
                return null;
            }
            return (AjKBk) clsWtGiK9b.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z10));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static int oZ7qYn(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z10 ? Lx1jI.fIz14cTt(i10) + Lx1jI.eTQUrp(size * 8) : size * Lx1jI.mTWLV(i10, 0L);
    }

    public static void oqgjooY(int i10, List list, HUwff hUwff) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hUwff.bsO5Vo(i10, list);
    }

    public static int osx7Pl0E(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z10 ? Lx1jI.fIz14cTt(i10) + Lx1jI.eTQUrp(size * 4) : size * Lx1jI.uYRSwDm(i10, 0);
    }

    public static int oyaOvpOs(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof RNKsLmd) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int iSgXstV = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iSgXstV += Lx1jI.sgXstV(((Long) list.get(i10)).longValue());
        }
        return iSgXstV;
    }

    public static int q1ORKN(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof LksRT6)) {
            int iC1pvtY = 0;
            while (i10 < size) {
                iC1pvtY += Lx1jI.c1pvtY(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iC1pvtY;
        }
        LksRT6 lksRT6 = (LksRT6) list;
        int iC1pvtY2 = 0;
        while (i10 < size) {
            iC1pvtY2 += Lx1jI.c1pvtY(lksRT6.getInt(i10));
            i10++;
        }
        return iC1pvtY2;
    }

    public static int qLLw0g(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iQ1ORKN = q1ORKN(list);
        return z10 ? Lx1jI.fIz14cTt(i10) + Lx1jI.eTQUrp(iQ1ORKN) : iQ1ORKN + (size * Lx1jI.fIz14cTt(i10));
    }

    public static int rJCQt16(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iJAM6dcNA = jAM6dcNA(list);
        return z10 ? Lx1jI.fIz14cTt(i10) + Lx1jI.eTQUrp(iJAM6dcNA) : iJAM6dcNA + (size * Lx1jI.fIz14cTt(i10));
    }

    public static int rjljd6i(List list) {
        return list.size() * 8;
    }

    public static void rrOpSI(int i10, List list, HUwff hUwff, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hUwff.eszJ2B0a(i10, list, z10);
    }

    public static int rtsRj(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iOyaOvpOs = oyaOvpOs(list);
        return z10 ? Lx1jI.fIz14cTt(i10) + Lx1jI.eTQUrp(iOyaOvpOs) : iOyaOvpOs + (size * Lx1jI.fIz14cTt(i10));
    }

    public static int sMxPLer(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof LksRT6)) {
            int iM7KrVcu = 0;
            while (i10 < size) {
                iM7KrVcu += Lx1jI.m7KrVcu(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iM7KrVcu;
        }
        LksRT6 lksRT6 = (LksRT6) list;
        int iM7KrVcu2 = 0;
        while (i10 < size) {
            iM7KrVcu2 += Lx1jI.m7KrVcu(lksRT6.getInt(i10));
            i10++;
        }
        return iM7KrVcu2;
    }

    public static void sVizei(int i10, List list, HUwff hUwff, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hUwff.oZ7qYn(i10, list, z10);
    }

    public static void sgXstV(int i10, List list, HUwff hUwff, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hUwff.gA0EO(i10, list, z10);
    }

    public static int uTIfLNK0(int i10, List list, boolean z10) {
        if (list.size() == 0) {
            return 0;
        }
        int iUYRSwDm = uYRSwDm(list);
        return z10 ? Lx1jI.fIz14cTt(i10) + Lx1jI.eTQUrp(iUYRSwDm) : iUYRSwDm + (list.size() * Lx1jI.fIz14cTt(i10));
    }

    public static int uYRSwDm(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof RNKsLmd) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int iMK94T = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iMK94T += Lx1jI.mK94T(((Long) list.get(i10)).longValue());
        }
        return iMK94T;
    }

    public static void wZvYQ(int i10, List list, HUwff hUwff, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hUwff.rtsRj(i10, list, z10);
    }

    public static Class wtGiK9b() {
        try {
            return Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void ydGaB1bU(int i10, List list, HUwff hUwff) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hUwff.n84TFkA9(i10, list);
    }

    public static void yiLiUsMh(int i10, List list, HUwff hUwff, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hUwff.osx7Pl0E(i10, list, z10);
    }

    public static int yxejkub(int i10, Object obj, KpPYc30 kpPYc30) {
        return Lx1jI.nyeBEo(i10, (BgOcqi) obj, kpPYc30);
    }

    public static AjKBk z3luKc() {
        return aXYSYCVY;
    }

    public static int zDWsfFRp(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iIvfTYNl = ivfTYNl(list);
        return z10 ? Lx1jI.fIz14cTt(i10) + Lx1jI.eTQUrp(iIvfTYNl) : iIvfTYNl + (size * Lx1jI.fIz14cTt(i10));
    }

    public static int zPJpxWz(int i10, List list, KpPYc30 kpPYc30) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iOyaOvpOs = 0;
        for (int i11 = 0; i11 < size; i11++) {
            iOyaOvpOs += Lx1jI.oyaOvpOs(i10, (BgOcqi) list.get(i11), kpPYc30);
        }
        return iOyaOvpOs;
    }
}
