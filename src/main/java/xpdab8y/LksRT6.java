package xpdab8y;

import kotlin.UByte;
import t3jmd7k.QChIE25g;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LksRT6 {
    public boolean eLbhX59K;
    public boolean ivfTYNl;
    public boolean zDWsfFRp;
    public final QChIE25g eszJ2B0a = new QChIE25g(0);
    public long osx7Pl0E = -9223372036854775807L;
    public long dUI84 = -9223372036854775807L;
    public long oZ7qYn = -9223372036854775807L;
    public final t3jmd7k.ZKBAd aXYSYCVY = new t3jmd7k.ZKBAd();

    public static boolean eszJ2B0a(byte[] bArr) {
        return (bArr[0] & 196) == 68 && (bArr[2] & 4) == 4 && (bArr[4] & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3;
    }

    public static long q1ORKN(t3jmd7k.ZKBAd zKBAd) {
        int iIvfTYNl = zKBAd.ivfTYNl();
        if (zKBAd.eszJ2B0a() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        zKBAd.zPJpxWz(bArr, 0, 9);
        zKBAd.fIz14cTt(iIvfTYNl);
        if (eszJ2B0a(bArr)) {
            return uTIfLNK0(bArr);
        }
        return -9223372036854775807L;
    }

    public static long uTIfLNK0(byte[] bArr) {
        byte b10 = bArr[0];
        long j10 = (((((long) b10) & 56) >> 3) << 30) | ((((long) b10) & 3) << 28) | ((((long) bArr[1]) & 255) << 20);
        byte b11 = bArr[2];
        return j10 | (((((long) b11) & 248) >> 3) << 15) | ((((long) b11) & 3) << 13) | ((((long) bArr[3]) & 255) << 5) | ((((long) bArr[4]) & 248) >> 3);
    }

    public final int aXYSYCVY(l1vhbl.HicDZW hicDZW) {
        this.aXYSYCVY.sgXstV(YcaGN.osx7Pl0E);
        this.eLbhX59K = true;
        hicDZW.zPJpxWz();
        return 0;
    }

    public int dUI84(l1vhbl.HicDZW hicDZW, l1vhbl.Jg4Z0Io9 jg4Z0Io9) {
        if (!this.ivfTYNl) {
            return zPJpxWz(hicDZW, jg4Z0Io9);
        }
        if (this.dUI84 == -9223372036854775807L) {
            return aXYSYCVY(hicDZW);
        }
        if (!this.zDWsfFRp) {
            return oZ7qYn(hicDZW, jg4Z0Io9);
        }
        long j10 = this.osx7Pl0E;
        if (j10 == -9223372036854775807L) {
            return aXYSYCVY(hicDZW);
        }
        long jAXYSYCVY = this.eszJ2B0a.aXYSYCVY(this.dUI84) - this.eszJ2B0a.aXYSYCVY(j10);
        this.oZ7qYn = jAXYSYCVY;
        if (jAXYSYCVY < 0) {
            StringBuilder sb2 = new StringBuilder(65);
            sb2.append("Invalid duration: ");
            sb2.append(jAXYSYCVY);
            sb2.append(". Using TIME_UNSET instead.");
            t3jmd7k.O5Z56VT6.rjljd6i("PsDurationReader", sb2.toString());
            this.oZ7qYn = -9223372036854775807L;
        }
        return aXYSYCVY(hicDZW);
    }

    public long eLbhX59K() {
        return this.oZ7qYn;
    }

    public boolean ivfTYNl() {
        return this.eLbhX59K;
    }

    public final int oZ7qYn(l1vhbl.HicDZW hicDZW, l1vhbl.Jg4Z0Io9 jg4Z0Io9) {
        int iMin = (int) Math.min(20000L, hicDZW.getLength());
        long j10 = 0;
        if (hicDZW.getPosition() != j10) {
            jg4Z0Io9.eszJ2B0a = j10;
            return 1;
        }
        this.aXYSYCVY.myMyVU(iMin);
        hicDZW.zPJpxWz();
        hicDZW.oZ7qYn(this.aXYSYCVY.zDWsfFRp(), 0, iMin);
        this.osx7Pl0E = rjljd6i(this.aXYSYCVY);
        this.zDWsfFRp = true;
        return 0;
    }

    public final int osx7Pl0E(byte[] bArr, int i10) {
        return (bArr[i10 + 3] & UByte.MAX_VALUE) | ((bArr[i10] & UByte.MAX_VALUE) << 24) | ((bArr[i10 + 1] & UByte.MAX_VALUE) << 16) | ((bArr[i10 + 2] & UByte.MAX_VALUE) << 8);
    }

    public final long qLLw0g(t3jmd7k.ZKBAd zKBAd) {
        int iIvfTYNl = zKBAd.ivfTYNl();
        for (int iOsx7Pl0E = zKBAd.osx7Pl0E() - 4; iOsx7Pl0E >= iIvfTYNl; iOsx7Pl0E--) {
            if (osx7Pl0E(zKBAd.zDWsfFRp(), iOsx7Pl0E) == 442) {
                zKBAd.fIz14cTt(iOsx7Pl0E + 4);
                long jQ1ORKN = q1ORKN(zKBAd);
                if (jQ1ORKN != -9223372036854775807L) {
                    return jQ1ORKN;
                }
            }
        }
        return -9223372036854775807L;
    }

    public final long rjljd6i(t3jmd7k.ZKBAd zKBAd) {
        int iOsx7Pl0E = zKBAd.osx7Pl0E();
        for (int iIvfTYNl = zKBAd.ivfTYNl(); iIvfTYNl < iOsx7Pl0E - 3; iIvfTYNl++) {
            if (osx7Pl0E(zKBAd.zDWsfFRp(), iIvfTYNl) == 442) {
                zKBAd.fIz14cTt(iIvfTYNl + 4);
                long jQ1ORKN = q1ORKN(zKBAd);
                if (jQ1ORKN != -9223372036854775807L) {
                    return jQ1ORKN;
                }
            }
        }
        return -9223372036854775807L;
    }

    public QChIE25g zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public final int zPJpxWz(l1vhbl.HicDZW hicDZW, l1vhbl.Jg4Z0Io9 jg4Z0Io9) {
        long length = hicDZW.getLength();
        int iMin = (int) Math.min(20000L, length);
        long j10 = length - ((long) iMin);
        if (hicDZW.getPosition() != j10) {
            jg4Z0Io9.eszJ2B0a = j10;
            return 1;
        }
        this.aXYSYCVY.myMyVU(iMin);
        hicDZW.zPJpxWz();
        hicDZW.oZ7qYn(this.aXYSYCVY.zDWsfFRp(), 0, iMin);
        this.dUI84 = qLLw0g(this.aXYSYCVY);
        this.ivfTYNl = true;
        return 0;
    }
}
