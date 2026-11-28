package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class FtRxP0tp {
    public static final Class eszJ2B0a = eTQUrp();
    public static final BcXKTU aXYSYCVY = nyeBEo();
    public static final BcXKTU eLbhX59K = new Wg91SLQ();

    public static void aNB31q(int i10, List list, OhhnIqrf ohhnIqrf, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ohhnIqrf.eImdmIyv(i10, list, z10);
    }

    public static int aXYSYCVY(List list) {
        return list.size();
    }

    public static void akPTh9t(int i10, List list, OhhnIqrf ohhnIqrf) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ohhnIqrf.bsO5Vo(i10, list);
    }

    public static int bsO5Vo(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iSMxPLer = sMxPLer(list);
        return z10 ? Lx1jI.fIz14cTt(i10) + Lx1jI.mK94T(iSMxPLer) : iSMxPLer + (size * Lx1jI.fIz14cTt(i10));
    }

    public static void bzHsCEa(int i10, List list, OhhnIqrf ohhnIqrf, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ohhnIqrf.jdF33N(i10, list, z10);
    }

    public static int c1pvtY(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iEImdmIyv = eImdmIyv(list);
        return z10 ? Lx1jI.fIz14cTt(i10) + Lx1jI.mK94T(iEImdmIyv) : iEImdmIyv + (size * Lx1jI.fIz14cTt(i10));
    }

    public static Object ceTXybVl(Object obj, int i10, int i11, Object obj2, BcXKTU bcXKTU) {
        if (obj2 == null) {
            obj2 = bcXKTU.osx7Pl0E(obj);
        }
        bcXKTU.ivfTYNl(obj2, i10, i11);
        return obj2;
    }

    public static BcXKTU d3penA() {
        return aXYSYCVY;
    }

    public static int dUI84(List list) {
        return list.size() * 4;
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
            iFIz14cTt += Lx1jI.oZ7qYn((GU39Hcg) list.get(i11));
        }
        return iFIz14cTt;
    }

    public static Class eTQUrp() {
        if (Db8eU7XV.zDWsfFRp) {
            return null;
        }
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean egsKh(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int eszJ2B0a(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z10 ? Lx1jI.fIz14cTt(i10) + Lx1jI.mK94T(size) : size * Lx1jI.zDWsfFRp(i10, true);
    }

    public static BcXKTU f4bPf() {
        return eLbhX59K;
    }

    public static void fIz14cTt(int i10, List list, OhhnIqrf ohhnIqrf, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ohhnIqrf.oZ7qYn(i10, list, z10);
    }

    public static void fk0tr(BcXKTU bcXKTU, Object obj, Object obj2) {
        bcXKTU.mTWLV(obj, bcXKTU.qLLw0g(bcXKTU.dUI84(obj), bcXKTU.dUI84(obj2)));
    }

    public static void gA0EO(UvR31Td uvR31Td, Object obj, Object obj2, long j10) {
        ZIAa4n.bzHsCEa(obj, j10, uvR31Td.eszJ2B0a(ZIAa4n.z3luKc(obj, j10), ZIAa4n.z3luKc(obj2, j10)));
    }

    public static void gOqrBax(int i10, List list, OhhnIqrf ohhnIqrf, D4KLUvX d4KLUvX) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ohhnIqrf.aNB31q(i10, list, d4KLUvX);
    }

    public static void hOK23P5(int i10, List list, OhhnIqrf ohhnIqrf, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ohhnIqrf.osx7Pl0E(i10, list, z10);
    }

    public static void htsFy(int i10, List list, OhhnIqrf ohhnIqrf, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ohhnIqrf.q1ORKN(i10, list, z10);
    }

    public static int ivfTYNl(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof LksRT6) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int iQ1ORKN = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iQ1ORKN += Lx1jI.q1ORKN(((Integer) list.get(i10)).intValue());
        }
        return iQ1ORKN;
    }

    public static int jAM6dcNA(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof LksRT6) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int iF4bPf = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iF4bPf += Lx1jI.f4bPf(((Integer) list.get(i10)).intValue());
        }
        return iF4bPf;
    }

    public static void jNLC3lHE(int i10, List list, OhhnIqrf ohhnIqrf, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ohhnIqrf.eTQUrp(i10, list, z10);
    }

    public static void jdF33N(Gyx10a gyx10a, Object obj, Object obj2) {
        AXWzg4r aXWzg4rELbhX59K = gyx10a.eLbhX59K(obj2);
        if (aXWzg4rELbhX59K.zPJpxWz()) {
            return;
        }
        gyx10a.zDWsfFRp(obj).mTWLV(aXWzg4rELbhX59K);
    }

    public static void kOOHmYh(int i10, List list, OhhnIqrf ohhnIqrf, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ohhnIqrf.rtsRj(i10, list, z10);
    }

    public static void m7KrVcu(int i10, List list, OhhnIqrf ohhnIqrf, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ohhnIqrf.eszJ2B0a(i10, list, z10);
    }

    public static Object mK94T(Object obj, int i10, List list, RkdvoZ.MY3jR mY3jR, Object obj2, BcXKTU bcXKTU) {
        if (mY3jR == null) {
            return obj2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                int iIntValue = ((Integer) it2.next()).intValue();
                if (!mY3jR.eszJ2B0a(iIntValue)) {
                    obj2 = ceTXybVl(obj, i10, iIntValue, obj2, bcXKTU);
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
            if (mY3jR.eszJ2B0a(iIntValue2)) {
                if (i12 != i11) {
                    list.set(i11, num);
                }
                i11++;
            } else {
                obj2 = ceTXybVl(obj, i10, iIntValue2, obj2, bcXKTU);
            }
        }
        if (i11 != size) {
            list.subList(i11, size).clear();
        }
        return obj2;
    }

    public static int mTWLV(int i10, List list, D4KLUvX d4KLUvX) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iFIz14cTt = Lx1jI.fIz14cTt(i10) * size;
        for (int i11 = 0; i11 < size; i11++) {
            iFIz14cTt += Lx1jI.wtGiK9b((BgOcqi) list.get(i11), d4KLUvX);
        }
        return iFIz14cTt;
    }

    public static void myMyVU(int i10, List list, OhhnIqrf ohhnIqrf, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ohhnIqrf.gA0EO(i10, list, z10);
    }

    public static int n84TFkA9(int i10, List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        int iFIz14cTt = Lx1jI.fIz14cTt(i10) * size;
        if (!(list instanceof ZKBAd)) {
            while (i11 < size) {
                Object obj = list.get(i11);
                iFIz14cTt += obj instanceof GU39Hcg ? Lx1jI.oZ7qYn((GU39Hcg) obj) : Lx1jI.aNB31q((String) obj);
                i11++;
            }
            return iFIz14cTt;
        }
        ZKBAd zKBAd = (ZKBAd) list;
        while (i11 < size) {
            Object objJAM6dcNA = zKBAd.jAM6dcNA(i11);
            iFIz14cTt += objJAM6dcNA instanceof GU39Hcg ? Lx1jI.oZ7qYn((GU39Hcg) objJAM6dcNA) : Lx1jI.aNB31q((String) objJAM6dcNA);
            i11++;
        }
        return iFIz14cTt;
    }

    public static BcXKTU nyeBEo() {
        try {
            Class clsWtGiK9b = wtGiK9b();
            if (clsWtGiK9b == null) {
                return null;
            }
            return (BcXKTU) clsWtGiK9b.getConstructor(null).newInstance(null);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static int oZ7qYn(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z10 ? Lx1jI.fIz14cTt(i10) + Lx1jI.mK94T(size * 8) : size * Lx1jI.yxejkub(i10, 0L);
    }

    public static void oqgjooY(int i10, List list, OhhnIqrf ohhnIqrf, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ohhnIqrf.rjljd6i(i10, list, z10);
    }

    public static int osx7Pl0E(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z10 ? Lx1jI.fIz14cTt(i10) + Lx1jI.mK94T(size * 4) : size * Lx1jI.uTIfLNK0(i10, 0);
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
        if (size == 0) {
            return 0;
        }
        if (list instanceof LksRT6) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int iSMxPLer = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iSMxPLer += Lx1jI.sMxPLer(((Integer) list.get(i10)).intValue());
        }
        return iSMxPLer;
    }

    public static int qLLw0g(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iQ1ORKN = q1ORKN(list);
        return z10 ? Lx1jI.fIz14cTt(i10) + Lx1jI.mK94T(iQ1ORKN) : iQ1ORKN + (size * Lx1jI.fIz14cTt(i10));
    }

    public static int rJCQt16(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iJAM6dcNA = jAM6dcNA(list);
        return z10 ? Lx1jI.fIz14cTt(i10) + Lx1jI.mK94T(iJAM6dcNA) : iJAM6dcNA + (size * Lx1jI.fIz14cTt(i10));
    }

    public static int rjljd6i(List list) {
        return list.size() * 8;
    }

    public static void rrOpSI(int i10, List list, OhhnIqrf ohhnIqrf, D4KLUvX d4KLUvX) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ohhnIqrf.sgXstV(i10, list, d4KLUvX);
    }

    public static int rtsRj(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iOyaOvpOs = oyaOvpOs(list);
        return z10 ? Lx1jI.fIz14cTt(i10) + Lx1jI.mK94T(iOyaOvpOs) : iOyaOvpOs + (size * Lx1jI.fIz14cTt(i10));
    }

    public static int sMxPLer(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof LksRT6) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int iM7KrVcu = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iM7KrVcu += Lx1jI.m7KrVcu(((Integer) list.get(i10)).intValue());
        }
        return iM7KrVcu;
    }

    public static void sVizei(int i10, List list, OhhnIqrf ohhnIqrf, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ohhnIqrf.rJCQt16(i10, list, z10);
    }

    public static void sgXstV(int i10, List list, OhhnIqrf ohhnIqrf) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ohhnIqrf.n84TFkA9(i10, list);
    }

    public static int uTIfLNK0(int i10, List list, boolean z10) {
        if (list.size() == 0) {
            return 0;
        }
        int iUYRSwDm = uYRSwDm(list);
        return z10 ? Lx1jI.fIz14cTt(i10) + Lx1jI.mK94T(iUYRSwDm) : iUYRSwDm + (list.size() * Lx1jI.fIz14cTt(i10));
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
        int iEImdmIyv = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iEImdmIyv += Lx1jI.eImdmIyv(((Long) list.get(i10)).longValue());
        }
        return iEImdmIyv;
    }

    public static void wZvYQ(int i10, List list, OhhnIqrf ohhnIqrf, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ohhnIqrf.c1pvtY(i10, list, z10);
    }

    public static Class wtGiK9b() {
        if (Db8eU7XV.zDWsfFRp) {
            return null;
        }
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void ydGaB1bU(int i10, List list, OhhnIqrf ohhnIqrf, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ohhnIqrf.oyaOvpOs(i10, list, z10);
    }

    public static void yiLiUsMh(int i10, List list, OhhnIqrf ohhnIqrf, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ohhnIqrf.egsKh(i10, list, z10);
    }

    public static int yxejkub(int i10, Object obj, D4KLUvX d4KLUvX) {
        return Lx1jI.eTQUrp(i10, (BgOcqi) obj, d4KLUvX);
    }

    public static void z3luKc(Class cls) {
        Class cls2;
        if (!H8UuVVi.class.isAssignableFrom(cls) && !Db8eU7XV.zDWsfFRp && (cls2 = eszJ2B0a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    public static int zDWsfFRp(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iIvfTYNl = ivfTYNl(list);
        return z10 ? Lx1jI.fIz14cTt(i10) + Lx1jI.mK94T(iIvfTYNl) : iIvfTYNl + (size * Lx1jI.fIz14cTt(i10));
    }

    public static int zPJpxWz(int i10, List list, D4KLUvX d4KLUvX) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iRtsRj = 0;
        for (int i11 = 0; i11 < size; i11++) {
            iRtsRj += Lx1jI.rtsRj(i10, (BgOcqi) list.get(i11), d4KLUvX);
        }
        return iRtsRj;
    }
}
