package p639ut;

/* JADX INFO: loaded from: classes5.dex */
public abstract class JQAVH {
    public static int aXYSYCVY(int i10, int i11) {
        while (true) {
            int i12 = i11;
            int i13 = i10;
            i10 = i12;
            if (i10 == 0) {
                return i13;
            }
            i11 = ivfTYNl(i13, i10);
        }
    }

    public static boolean eLbhX59K(int i10) {
        if (i10 == 0) {
            return false;
        }
        int iEszJ2B0a = eszJ2B0a(i10) >>> 1;
        int iZDWsfFRp = 2;
        for (int i11 = 0; i11 < iEszJ2B0a; i11++) {
            iZDWsfFRp = zDWsfFRp(iZDWsfFRp, iZDWsfFRp, i10);
            if (aXYSYCVY(iZDWsfFRp ^ 2, i10) != 1) {
                return false;
            }
        }
        return true;
    }

    public static int eszJ2B0a(int i10) {
        int i11 = -1;
        while (i10 != 0) {
            i11++;
            i10 >>>= 1;
        }
        return i11;
    }

    public static int ivfTYNl(int i10, int i11) {
        if (i11 == 0) {
            System.err.getClass();
            return 0;
        }
        while (eszJ2B0a(i10) >= eszJ2B0a(i11)) {
            i10 ^= i11 << (eszJ2B0a(i10) - eszJ2B0a(i11));
        }
        return i10;
    }

    public static int zDWsfFRp(int i10, int i11, int i12) {
        int iIvfTYNl = ivfTYNl(i10, i12);
        int iIvfTYNl2 = ivfTYNl(i11, i12);
        int i13 = 0;
        if (iIvfTYNl2 != 0) {
            int iEszJ2B0a = 1 << eszJ2B0a(i12);
            while (iIvfTYNl != 0) {
                if (((byte) (iIvfTYNl & 1)) == 1) {
                    i13 ^= iIvfTYNl2;
                }
                iIvfTYNl >>>= 1;
                iIvfTYNl2 <<= 1;
                if (iIvfTYNl2 >= iEszJ2B0a) {
                    iIvfTYNl2 ^= i12;
                }
            }
        }
        return i13;
    }
}
