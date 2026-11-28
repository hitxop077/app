package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AM305 {
    public static final NrgHOGN eszJ2B0a;

    static {
        JyjRhy jyjRhy = JyjRhy.eLbhX59K;
        eszJ2B0a = new TeLT1();
    }

    public static void aXYSYCVY(int i10, List list, H2DWl h2DWl, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        h2DWl.sMxPLer(i10, list, z10);
    }

    public static void bsO5Vo(int i10, List list, H2DWl h2DWl, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        h2DWl.eszJ2B0a(i10, list, z10);
    }

    public static void c1pvtY(int i10, List list, H2DWl h2DWl, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        h2DWl.eLbhX59K(i10, list, z10);
    }

    public static int dUI84(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (MCUSO.eszJ2B0a(i10 << 3) + 4);
    }

    public static void eImdmIyv(int i10, List list, H2DWl h2DWl, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        h2DWl.aXYSYCVY(i10, list, z10);
    }

    public static void eLbhX59K(int i10, List list, H2DWl h2DWl, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        h2DWl.jAM6dcNA(i10, list, z10);
    }

    public static void eTQUrp(int i10, List list, H2DWl h2DWl, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        h2DWl.z3luKc(i10, list, z10);
    }

    public static void eszJ2B0a(int i10, List list, H2DWl h2DWl, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        h2DWl.oyaOvpOs(i10, list, z10);
    }

    public static void gA0EO(int i10, List list, H2DWl h2DWl, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        h2DWl.rjljd6i(i10, list, z10);
    }

    public static boolean ivfTYNl(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static NrgHOGN jAM6dcNA() {
        return eszJ2B0a;
    }

    public static void jdF33N(int i10, List list, H2DWl h2DWl, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        h2DWl.egsKh(i10, list, z10);
    }

    public static void mK94T(int i10, List list, H2DWl h2DWl, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        h2DWl.ivfTYNl(i10, list, z10);
    }

    public static int mTWLV(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof B7jyquGm)) {
            int iEszJ2B0a = 0;
            while (i10 < size) {
                iEszJ2B0a += MCUSO.eszJ2B0a(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iEszJ2B0a;
        }
        B7jyquGm b7jyquGm = (B7jyquGm) list;
        int iEszJ2B0a2 = 0;
        while (i10 < size) {
            iEszJ2B0a2 += MCUSO.eszJ2B0a(b7jyquGm.eLbhX59K(i10));
            i10++;
        }
        return iEszJ2B0a2;
    }

    public static void n84TFkA9(NrgHOGN nrgHOGN, Object obj, Object obj2) {
        MkXy0K3 mkXy0K3 = (MkXy0K3) obj;
        IWl30kg iWl30kgIvfTYNl = mkXy0K3.zzc;
        IWl30kg iWl30kg = ((MkXy0K3) obj2).zzc;
        if (!IWl30kg.eLbhX59K().equals(iWl30kg)) {
            if (IWl30kg.eLbhX59K().equals(iWl30kgIvfTYNl)) {
                iWl30kgIvfTYNl = IWl30kg.ivfTYNl(iWl30kgIvfTYNl, iWl30kg);
            } else {
                iWl30kgIvfTYNl.zDWsfFRp(iWl30kg);
            }
        }
        mkXy0K3.zzc = iWl30kgIvfTYNl;
    }

    public static void nyeBEo(int i10, List list, H2DWl h2DWl, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        h2DWl.wtGiK9b(i10, list, z10);
    }

    public static int oZ7qYn(List list) {
        return list.size() * 4;
    }

    public static int osx7Pl0E(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof B7jyquGm)) {
            int iAXYSYCVY = 0;
            while (i10 < size) {
                iAXYSYCVY += MCUSO.aXYSYCVY(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iAXYSYCVY;
        }
        B7jyquGm b7jyquGm = (B7jyquGm) list;
        int iAXYSYCVY2 = 0;
        while (i10 < size) {
            iAXYSYCVY2 += MCUSO.aXYSYCVY(b7jyquGm.eLbhX59K(i10));
            i10++;
        }
        return iAXYSYCVY2;
    }

    public static void oyaOvpOs(IDClkQ0 iDClkQ0, Object obj, Object obj2) {
        HUx1xD hUx1xD = ((XaeRKn) obj2).zzb;
        if (hUx1xD.eszJ2B0a.isEmpty()) {
            return;
        }
        ((XaeRKn) obj).egsKh().oZ7qYn(hUx1xD);
    }

    public static int q1ORKN(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof KPH7ZX6) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int iAXYSYCVY = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iAXYSYCVY += MCUSO.aXYSYCVY(((Long) list.get(i10)).longValue());
        }
        return iAXYSYCVY;
    }

    public static int qLLw0g(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof B7jyquGm)) {
            int iAXYSYCVY = 0;
            while (i10 < size) {
                iAXYSYCVY += MCUSO.aXYSYCVY(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iAXYSYCVY;
        }
        B7jyquGm b7jyquGm = (B7jyquGm) list;
        int iAXYSYCVY2 = 0;
        while (i10 < size) {
            iAXYSYCVY2 += MCUSO.aXYSYCVY(b7jyquGm.eLbhX59K(i10));
            i10++;
        }
        return iAXYSYCVY2;
    }

    public static int rJCQt16(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof KPH7ZX6) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int iAXYSYCVY = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iAXYSYCVY += MCUSO.aXYSYCVY(((Long) list.get(i10)).longValue());
        }
        return iAXYSYCVY;
    }

    public static int rjljd6i(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (MCUSO.eszJ2B0a(i10 << 3) + 8);
    }

    public static Object rtsRj(Object obj, int i10, int i11, Object obj2, NrgHOGN nrgHOGN) {
        Object obj3 = obj2;
        if (obj2 == null) {
            MkXy0K3 mkXy0K3 = (MkXy0K3) obj;
            IWl30kg iWl30kg = mkXy0K3.zzc;
            obj3 = iWl30kg;
            if (iWl30kg == IWl30kg.eLbhX59K()) {
                IWl30kg iWl30kgOsx7Pl0E = IWl30kg.osx7Pl0E();
                mkXy0K3.zzc = iWl30kgOsx7Pl0E;
                obj3 = iWl30kgOsx7Pl0E;
            }
        }
        ((IWl30kg) obj3).zPJpxWz(i10 << 3, Long.valueOf(i11));
        return obj3;
    }

    public static void sMxPLer(int i10, List list, H2DWl h2DWl, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        h2DWl.zDWsfFRp(i10, list, z10);
    }

    public static int uTIfLNK0(int i10, Object obj, SUkpKn2 sUkpKn2) {
        return MCUSO.eszJ2B0a(i10 << 3) + MCUSO.nyeBEo((FgkUs1) obj, sUkpKn2);
    }

    public static int uYRSwDm(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof B7jyquGm)) {
            int iEszJ2B0a = 0;
            while (i10 < size) {
                int iIntValue = ((Integer) list.get(i10)).intValue();
                iEszJ2B0a += MCUSO.eszJ2B0a((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i10++;
            }
            return iEszJ2B0a;
        }
        B7jyquGm b7jyquGm = (B7jyquGm) list;
        int iEszJ2B0a2 = 0;
        while (i10 < size) {
            int iELbhX59K = b7jyquGm.eLbhX59K(i10);
            iEszJ2B0a2 += MCUSO.eszJ2B0a((iELbhX59K >> 31) ^ (iELbhX59K + iELbhX59K));
            i10++;
        }
        return iEszJ2B0a2;
    }

    public static void wtGiK9b(int i10, List list, H2DWl h2DWl, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        h2DWl.f4bPf(i10, list, z10);
    }

    public static int yxejkub(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof KPH7ZX6) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int iAXYSYCVY = 0;
        for (int i10 = 0; i10 < size; i10++) {
            long jLongValue = ((Long) list.get(i10)).longValue();
            iAXYSYCVY += MCUSO.aXYSYCVY((jLongValue >> 63) ^ (jLongValue + jLongValue));
        }
        return iAXYSYCVY;
    }

    public static void zDWsfFRp(int i10, List list, H2DWl h2DWl, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        h2DWl.gA0EO(i10, list, z10);
    }

    public static int zPJpxWz(List list) {
        return list.size() * 8;
    }
}
