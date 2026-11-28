package xpdab8y;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class RNKsLmd {
    public static boolean aXYSYCVY(byte[] bArr, int i10, int i11, int i12) {
        int i13 = 0;
        for (int i14 = -4; i14 <= 4; i14++) {
            int i15 = (i14 * 188) + i12;
            if (i15 < i10 || i15 >= i11 || bArr[i15] != 71) {
                i13 = 0;
            } else {
                i13++;
                if (i13 == 5) {
                    return true;
                }
            }
        }
        return false;
    }

    public static long eLbhX59K(t3jmd7k.ZKBAd zKBAd, int i10, int i11) {
        zKBAd.fIz14cTt(i10);
        if (zKBAd.eszJ2B0a() < 5) {
            return -9223372036854775807L;
        }
        int iUYRSwDm = zKBAd.uYRSwDm();
        if ((8388608 & iUYRSwDm) != 0 || ((2096896 & iUYRSwDm) >> 8) != i11 || (iUYRSwDm & 32) == 0 || zKBAd.jdF33N() < 7 || zKBAd.eszJ2B0a() < 7 || (zKBAd.jdF33N() & 16) != 16) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[6];
        zKBAd.zPJpxWz(bArr, 0, 6);
        return zDWsfFRp(bArr);
    }

    public static int eszJ2B0a(byte[] bArr, int i10, int i11) {
        while (i10 < i11 && bArr[i10] != 71) {
            i10++;
        }
        return i10;
    }

    public static long zDWsfFRp(byte[] bArr) {
        return ((((long) bArr[0]) & 255) << 25) | ((((long) bArr[1]) & 255) << 17) | ((((long) bArr[2]) & 255) << 9) | ((((long) bArr[3]) & 255) << 1) | ((255 & ((long) bArr[4])) >> 7);
    }
}
