package xpdab8y;

import t3jmd7k.QChIE25g;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ZKBAd {
    public final int eszJ2B0a;
    public boolean ivfTYNl;
    public boolean osx7Pl0E;
    public boolean zDWsfFRp;
    public final QChIE25g aXYSYCVY = new QChIE25g(0);
    public long dUI84 = -9223372036854775807L;
    public long oZ7qYn = -9223372036854775807L;
    public long rjljd6i = -9223372036854775807L;
    public final t3jmd7k.ZKBAd eLbhX59K = new t3jmd7k.ZKBAd();

    public ZKBAd(int i10) {
        this.eszJ2B0a = i10;
    }

    public long aXYSYCVY() {
        return this.rjljd6i;
    }

    public final long dUI84(t3jmd7k.ZKBAd zKBAd, int i10) {
        int iOsx7Pl0E = zKBAd.osx7Pl0E();
        for (int iIvfTYNl = zKBAd.ivfTYNl(); iIvfTYNl < iOsx7Pl0E; iIvfTYNl++) {
            if (zKBAd.zDWsfFRp()[iIvfTYNl] == 71) {
                long jELbhX59K = RNKsLmd.eLbhX59K(zKBAd, iIvfTYNl, i10);
                if (jELbhX59K != -9223372036854775807L) {
                    return jELbhX59K;
                }
            }
        }
        return -9223372036854775807L;
    }

    public QChIE25g eLbhX59K() {
        return this.aXYSYCVY;
    }

    public final int eszJ2B0a(l1vhbl.HicDZW hicDZW) {
        this.eLbhX59K.sgXstV(YcaGN.osx7Pl0E);
        this.zDWsfFRp = true;
        hicDZW.zPJpxWz();
        return 0;
    }

    public int ivfTYNl(l1vhbl.HicDZW hicDZW, l1vhbl.Jg4Z0Io9 jg4Z0Io9, int i10) {
        if (i10 <= 0) {
            return eszJ2B0a(hicDZW);
        }
        if (!this.osx7Pl0E) {
            return oZ7qYn(hicDZW, jg4Z0Io9, i10);
        }
        if (this.oZ7qYn == -9223372036854775807L) {
            return eszJ2B0a(hicDZW);
        }
        if (!this.ivfTYNl) {
            return osx7Pl0E(hicDZW, jg4Z0Io9, i10);
        }
        long j10 = this.dUI84;
        if (j10 == -9223372036854775807L) {
            return eszJ2B0a(hicDZW);
        }
        long jAXYSYCVY = this.aXYSYCVY.aXYSYCVY(this.oZ7qYn) - this.aXYSYCVY.aXYSYCVY(j10);
        this.rjljd6i = jAXYSYCVY;
        if (jAXYSYCVY < 0) {
            StringBuilder sb2 = new StringBuilder(65);
            sb2.append("Invalid duration: ");
            sb2.append(jAXYSYCVY);
            sb2.append(". Using TIME_UNSET instead.");
            t3jmd7k.O5Z56VT6.rjljd6i("TsDurationReader", sb2.toString());
            this.rjljd6i = -9223372036854775807L;
        }
        return eszJ2B0a(hicDZW);
    }

    public final int oZ7qYn(l1vhbl.HicDZW hicDZW, l1vhbl.Jg4Z0Io9 jg4Z0Io9, int i10) {
        long length = hicDZW.getLength();
        int iMin = (int) Math.min(this.eszJ2B0a, length);
        long j10 = length - ((long) iMin);
        if (hicDZW.getPosition() != j10) {
            jg4Z0Io9.eszJ2B0a = j10;
            return 1;
        }
        this.eLbhX59K.myMyVU(iMin);
        hicDZW.zPJpxWz();
        hicDZW.oZ7qYn(this.eLbhX59K.zDWsfFRp(), 0, iMin);
        this.oZ7qYn = rjljd6i(this.eLbhX59K, i10);
        this.osx7Pl0E = true;
        return 0;
    }

    public final int osx7Pl0E(l1vhbl.HicDZW hicDZW, l1vhbl.Jg4Z0Io9 jg4Z0Io9, int i10) {
        int iMin = (int) Math.min(this.eszJ2B0a, hicDZW.getLength());
        long j10 = 0;
        if (hicDZW.getPosition() != j10) {
            jg4Z0Io9.eszJ2B0a = j10;
            return 1;
        }
        this.eLbhX59K.myMyVU(iMin);
        hicDZW.zPJpxWz();
        hicDZW.oZ7qYn(this.eLbhX59K.zDWsfFRp(), 0, iMin);
        this.dUI84 = dUI84(this.eLbhX59K, i10);
        this.ivfTYNl = true;
        return 0;
    }

    public final long rjljd6i(t3jmd7k.ZKBAd zKBAd, int i10) {
        int iIvfTYNl = zKBAd.ivfTYNl();
        int iOsx7Pl0E = zKBAd.osx7Pl0E();
        for (int i11 = iOsx7Pl0E - 188; i11 >= iIvfTYNl; i11--) {
            if (RNKsLmd.aXYSYCVY(zKBAd.zDWsfFRp(), iIvfTYNl, iOsx7Pl0E, i11)) {
                long jELbhX59K = RNKsLmd.eLbhX59K(zKBAd, i11, i10);
                if (jELbhX59K != -9223372036854775807L) {
                    return jELbhX59K;
                }
            }
        }
        return -9223372036854775807L;
    }

    public boolean zDWsfFRp() {
        return this.zDWsfFRp;
    }
}
