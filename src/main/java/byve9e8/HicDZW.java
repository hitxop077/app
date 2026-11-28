package byve9e8;

import com.google.android.exoplayer2.LzHtV;
import l1vhbl.Jg4Z0Io9;
import l1vhbl.LksRT6;
import l1vhbl.XR9Xco;
import t3jmd7k.YcaGN;
import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class HicDZW {
    public LksRT6 aXYSYCVY;
    public long dUI84;
    public l1vhbl.JQAVH eLbhX59K;
    public long ivfTYNl;
    public int oZ7qYn;
    public long osx7Pl0E;
    public boolean q1ORKN;
    public long qLLw0g;
    public int rjljd6i;
    public boolean uTIfLNK0;
    public W7Cnq5 zDWsfFRp;
    public final N1vNRFSd eszJ2B0a = new N1vNRFSd();
    public AAnYcst zPJpxWz = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public W7Cnq5 aXYSYCVY;
        public LzHtV eszJ2B0a;
    }

    public long aXYSYCVY(long j10) {
        return (j10 * 1000000) / ((long) this.rjljd6i);
    }

    public final int dUI84(l1vhbl.HicDZW hicDZW, Jg4Z0Io9 jg4Z0Io9) {
        eszJ2B0a();
        int i10 = this.oZ7qYn;
        if (i10 == 0) {
            return zPJpxWz(hicDZW);
        }
        if (i10 == 1) {
            hicDZW.uTIfLNK0((int) this.osx7Pl0E);
            this.oZ7qYn = 2;
            return 0;
        }
        if (i10 == 2) {
            YcaGN.zPJpxWz(this.zDWsfFRp);
            return qLLw0g(hicDZW, jg4Z0Io9);
        }
        if (i10 == 3) {
            return -1;
        }
        throw new IllegalStateException();
    }

    public long eLbhX59K(long j10) {
        return (((long) this.rjljd6i) * j10) / 1000000;
    }

    public final void eszJ2B0a() {
        t3jmd7k.MY3jR.oZ7qYn(this.aXYSYCVY);
        YcaGN.zPJpxWz(this.eLbhX59K);
    }

    public void ivfTYNl(long j10) {
        this.dUI84 = j10;
    }

    public final boolean oZ7qYn(l1vhbl.HicDZW hicDZW) {
        while (this.eszJ2B0a.zDWsfFRp(hicDZW)) {
            this.qLLw0g = hicDZW.getPosition() - this.osx7Pl0E;
            if (!rjljd6i(this.eszJ2B0a.eLbhX59K(), this.osx7Pl0E, this.zPJpxWz)) {
                return true;
            }
            this.osx7Pl0E = hicDZW.getPosition();
        }
        this.oZ7qYn = 3;
        return false;
    }

    public abstract long osx7Pl0E(ZKBAd zKBAd);

    public void q1ORKN(boolean z10) {
        if (z10) {
            this.zPJpxWz = new AAnYcst();
            this.osx7Pl0E = 0L;
            this.oZ7qYn = 0;
        } else {
            this.oZ7qYn = 1;
        }
        this.ivfTYNl = -1L;
        this.dUI84 = 0L;
    }

    public final int qLLw0g(l1vhbl.HicDZW hicDZW, Jg4Z0Io9 jg4Z0Io9) {
        long jEszJ2B0a = this.zDWsfFRp.eszJ2B0a(hicDZW);
        if (jEszJ2B0a >= 0) {
            jg4Z0Io9.eszJ2B0a = jEszJ2B0a;
            return 1;
        }
        if (jEszJ2B0a < -1) {
            ivfTYNl(-(jEszJ2B0a + 2));
        }
        if (!this.q1ORKN) {
            this.eLbhX59K.osx7Pl0E((XR9Xco) t3jmd7k.MY3jR.oZ7qYn(this.zDWsfFRp.aXYSYCVY()));
            this.q1ORKN = true;
        }
        if (this.qLLw0g <= 0 && !this.eszJ2B0a.zDWsfFRp(hicDZW)) {
            this.oZ7qYn = 3;
            return -1;
        }
        this.qLLw0g = 0L;
        ZKBAd zKBAdELbhX59K = this.eszJ2B0a.eLbhX59K();
        long jOsx7Pl0E = osx7Pl0E(zKBAdELbhX59K);
        if (jOsx7Pl0E >= 0) {
            long j10 = this.dUI84;
            if (j10 + jOsx7Pl0E >= this.ivfTYNl) {
                long jAXYSYCVY = aXYSYCVY(j10);
                this.aXYSYCVY.eLbhX59K(zKBAdELbhX59K, zKBAdELbhX59K.osx7Pl0E());
                this.aXYSYCVY.osx7Pl0E(jAXYSYCVY, 1, zKBAdELbhX59K.osx7Pl0E(), 0, null);
                this.ivfTYNl = -1L;
            }
        }
        this.dUI84 += jOsx7Pl0E;
        return 0;
    }

    public abstract boolean rjljd6i(ZKBAd zKBAd, long j10, AAnYcst aAnYcst);

    public final void uTIfLNK0(long j10, long j11) {
        this.eszJ2B0a.ivfTYNl();
        if (j10 == 0) {
            q1ORKN(!this.q1ORKN);
        } else if (this.oZ7qYn != 0) {
            this.ivfTYNl = eLbhX59K(j11);
            ((W7Cnq5) YcaGN.zPJpxWz(this.zDWsfFRp)).eLbhX59K(this.ivfTYNl);
            this.oZ7qYn = 2;
        }
    }

    public void zDWsfFRp(l1vhbl.JQAVH jqavh, LksRT6 lksRT6) {
        this.eLbhX59K = jqavh;
        this.aXYSYCVY = lksRT6;
        q1ORKN(true);
    }

    public final int zPJpxWz(l1vhbl.HicDZW hicDZW) {
        if (!oZ7qYn(hicDZW)) {
            return -1;
        }
        LzHtV lzHtV = this.zPJpxWz.eszJ2B0a;
        this.rjljd6i = lzHtV.unpHX;
        if (!this.uTIfLNK0) {
            this.aXYSYCVY.aXYSYCVY(lzHtV);
            this.uTIfLNK0 = true;
        }
        W7Cnq5 w7Cnq5 = this.zPJpxWz.aXYSYCVY;
        if (w7Cnq5 != null) {
            this.zDWsfFRp = w7Cnq5;
        } else if (hicDZW.getLength() == -1) {
            this.zDWsfFRp = new RFQ3AA8();
        } else {
            XbU7b xbU7bAXYSYCVY = this.eszJ2B0a.aXYSYCVY();
            this.zDWsfFRp = new byve9e8.MY3jR(this, this.osx7Pl0E, hicDZW.getLength(), xbU7bAXYSYCVY.oZ7qYn + xbU7bAXYSYCVY.rjljd6i, xbU7bAXYSYCVY.eLbhX59K, (xbU7bAXYSYCVY.aXYSYCVY & 4) != 0);
        }
        this.oZ7qYn = 2;
        this.eszJ2B0a.osx7Pl0E();
        return 0;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements W7Cnq5 {
        public RFQ3AA8() {
        }

        @Override // byve9e8.W7Cnq5
        public XR9Xco aXYSYCVY() {
            return new XR9Xco.AAnYcst(-9223372036854775807L);
        }

        @Override // byve9e8.W7Cnq5
        public long eszJ2B0a(l1vhbl.HicDZW hicDZW) {
            return -1L;
        }

        @Override // byve9e8.W7Cnq5
        public void eLbhX59K(long j10) {
        }
    }
}
