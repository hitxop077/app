package l1vhbl;

import com.google.android.exoplayer2.IGWlX;
import kotlin.UByte;
import t3jmd7k.YcaGN;
import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class SFMiYa {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public long eszJ2B0a;
    }

    public static boolean aXYSYCVY(ZKBAd zKBAd, int i10) {
        return zKBAd.jdF33N() == YcaGN.rtsRj(zKBAd.zDWsfFRp(), i10, zKBAd.ivfTYNl() - 1, 0);
    }

    public static boolean dUI84(int i10, Gyx10a gyx10a) {
        if (i10 <= 7) {
            return i10 == gyx10a.dUI84 - 1;
        }
        return i10 <= 10 && gyx10a.dUI84 == 2;
    }

    public static boolean eLbhX59K(ZKBAd zKBAd, Gyx10a gyx10a, boolean z10, MY3jR mY3jR) {
        try {
            long jF4bPf = zKBAd.f4bPf();
            if (!z10) {
                jF4bPf *= (long) gyx10a.aXYSYCVY;
            }
            mY3jR.eszJ2B0a = jF4bPf;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static boolean eszJ2B0a(ZKBAd zKBAd, Gyx10a gyx10a, int i10) {
        int iZPJpxWz = zPJpxWz(zKBAd, i10);
        return iZPJpxWz != -1 && iZPJpxWz <= gyx10a.aXYSYCVY;
    }

    public static boolean ivfTYNl(ZKBAd zKBAd, Gyx10a gyx10a, int i10) {
        int i11 = gyx10a.ivfTYNl;
        if (i10 == 0) {
            return true;
        }
        if (i10 <= 11) {
            return i10 == gyx10a.osx7Pl0E;
        }
        if (i10 == 12) {
            return zKBAd.jdF33N() * 1000 == i11;
        }
        if (i10 <= 14) {
            int iD3penA = zKBAd.d3penA();
            if (i10 == 14) {
                iD3penA *= 10;
            }
            if (iD3penA == i11) {
                return true;
            }
        }
        return false;
    }

    public static boolean oZ7qYn(HicDZW hicDZW, Gyx10a gyx10a, int i10, MY3jR mY3jR) {
        long jQLLw0g = hicDZW.qLLw0g();
        byte[] bArr = new byte[2];
        hicDZW.oZ7qYn(bArr, 0, 2);
        if ((((bArr[0] & UByte.MAX_VALUE) << 8) | (bArr[1] & UByte.MAX_VALUE)) != i10) {
            hicDZW.zPJpxWz();
            hicDZW.q1ORKN((int) (jQLLw0g - hicDZW.getPosition()));
            return false;
        }
        ZKBAd zKBAd = new ZKBAd(16);
        System.arraycopy(bArr, 0, zKBAd.zDWsfFRp(), 0, 2);
        zKBAd.aNB31q(Lx1jI.eLbhX59K(hicDZW, zKBAd.zDWsfFRp(), 2, 14));
        hicDZW.zPJpxWz();
        hicDZW.q1ORKN((int) (jQLLw0g - hicDZW.getPosition()));
        return zDWsfFRp(zKBAd, gyx10a, i10, mY3jR);
    }

    public static boolean osx7Pl0E(int i10, Gyx10a gyx10a) {
        return i10 == 0 || i10 == gyx10a.rjljd6i;
    }

    public static long rjljd6i(HicDZW hicDZW, Gyx10a gyx10a) throws IGWlX {
        hicDZW.zPJpxWz();
        hicDZW.q1ORKN(1);
        byte[] bArr = new byte[1];
        hicDZW.oZ7qYn(bArr, 0, 1);
        boolean z10 = (bArr[0] & 1) == 1;
        hicDZW.q1ORKN(2);
        int i10 = z10 ? 7 : 6;
        ZKBAd zKBAd = new ZKBAd(i10);
        zKBAd.aNB31q(Lx1jI.eLbhX59K(hicDZW, zKBAd.zDWsfFRp(), 0, i10));
        hicDZW.zPJpxWz();
        MY3jR mY3jR = new MY3jR();
        if (eLbhX59K(zKBAd, gyx10a, z10, mY3jR)) {
            return mY3jR.eszJ2B0a;
        }
        throw IGWlX.createForMalformedContainer(null, null);
    }

    public static boolean zDWsfFRp(ZKBAd zKBAd, Gyx10a gyx10a, int i10, MY3jR mY3jR) {
        int iIvfTYNl = zKBAd.ivfTYNl();
        long jFk0tr = zKBAd.fk0tr();
        long j10 = jFk0tr >>> 16;
        if (j10 != i10) {
            return false;
        }
        return dUI84((int) ((jFk0tr >> 4) & 15), gyx10a) && osx7Pl0E((int) ((jFk0tr >> 1) & 7), gyx10a) && !(((jFk0tr & 1) > 1L ? 1 : ((jFk0tr & 1) == 1L ? 0 : -1)) == 0) && eLbhX59K(zKBAd, gyx10a, ((j10 & 1) > 1L ? 1 : ((j10 & 1) == 1L ? 0 : -1)) == 0, mY3jR) && eszJ2B0a(zKBAd, gyx10a, (int) ((jFk0tr >> 12) & 15)) && ivfTYNl(zKBAd, gyx10a, (int) ((jFk0tr >> 8) & 15)) && aXYSYCVY(zKBAd, iIvfTYNl);
    }

    public static int zPJpxWz(ZKBAd zKBAd, int i10) {
        switch (i10) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i10 - 2);
            case 6:
                return zKBAd.jdF33N() + 1;
            case 7:
                return zKBAd.d3penA() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i10 - 8);
            default:
                return -1;
        }
    }
}
