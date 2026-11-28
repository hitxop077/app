package l1vhbl;

import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class MY3jR {
    public final XbU7b aXYSYCVY;
    public RFQ3AA8 eLbhX59K;
    public final C1534MY3jR eszJ2B0a;
    public final int zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public interface LNd998w {
        long eszJ2B0a(long j10);
    }

    /* JADX INFO: renamed from: l1vhbl.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C1534MY3jR implements XR9Xco {
        public final long aXYSYCVY;
        public final long dUI84;
        public final long eLbhX59K;
        public final LNd998w eszJ2B0a;
        public final long ivfTYNl;
        public final long osx7Pl0E;
        public final long zDWsfFRp;

        public C1534MY3jR(LNd998w lNd998w, long j10, long j11, long j12, long j13, long j14, long j15) {
            this.eszJ2B0a = lNd998w;
            this.aXYSYCVY = j10;
            this.eLbhX59K = j11;
            this.zDWsfFRp = j12;
            this.ivfTYNl = j13;
            this.osx7Pl0E = j14;
            this.dUI84 = j15;
        }

        @Override // l1vhbl.XR9Xco
        public XR9Xco.MY3jR eLbhX59K(long j10) {
            return new XR9Xco.MY3jR(new H8UuVVi(j10, RFQ3AA8.oZ7qYn(this.eszJ2B0a.eszJ2B0a(j10), this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, this.dUI84)));
        }

        public long qLLw0g(long j10) {
            return this.eszJ2B0a.eszJ2B0a(j10);
        }

        @Override // l1vhbl.XR9Xco
        public long rjljd6i() {
            return this.aXYSYCVY;
        }

        @Override // l1vhbl.XR9Xco
        public boolean zDWsfFRp() {
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd {
        public static final N1vNRFSd zDWsfFRp = new N1vNRFSd(-3, -9223372036854775807L, -1);
        public final long aXYSYCVY;
        public final long eLbhX59K;
        public final int eszJ2B0a;

        public N1vNRFSd(int i10, long j10, long j11) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = j10;
            this.eLbhX59K = j11;
        }

        public static N1vNRFSd ivfTYNl(long j10) {
            return new N1vNRFSd(0, -9223372036854775807L, j10);
        }

        public static N1vNRFSd osx7Pl0E(long j10, long j11) {
            return new N1vNRFSd(-2, j10, j11);
        }

        public static N1vNRFSd zDWsfFRp(long j10, long j11) {
            return new N1vNRFSd(-1, j10, j11);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 {
        public final long aXYSYCVY;
        public long dUI84;
        public final long eLbhX59K;
        public final long eszJ2B0a;
        public long ivfTYNl;
        public long oZ7qYn;
        public long osx7Pl0E;
        public long zDWsfFRp;

        public RFQ3AA8(long j10, long j11, long j12, long j13, long j14, long j15, long j16) {
            this.eszJ2B0a = j10;
            this.aXYSYCVY = j11;
            this.zDWsfFRp = j12;
            this.ivfTYNl = j13;
            this.osx7Pl0E = j14;
            this.dUI84 = j15;
            this.eLbhX59K = j16;
            this.oZ7qYn = oZ7qYn(j11, j12, j13, j14, j15, j16);
        }

        public static long oZ7qYn(long j10, long j11, long j12, long j13, long j14, long j15) {
            if (j13 + 1 >= j14 || j11 + 1 >= j12) {
                return j13;
            }
            long j16 = (long) ((j10 - j11) * ((j14 - j13) / (j12 - j11)));
            return YcaGN.rJCQt16(((j16 + j13) - j15) - (j16 / 20), j13, j14 - 1);
        }

        public final void mTWLV(long j10, long j11) {
            this.zDWsfFRp = j10;
            this.osx7Pl0E = j11;
            uYRSwDm();
        }

        public final long q1ORKN() {
            return this.eszJ2B0a;
        }

        public final long qLLw0g() {
            return this.oZ7qYn;
        }

        public final long rjljd6i() {
            return this.dUI84;
        }

        public final long uTIfLNK0() {
            return this.aXYSYCVY;
        }

        public final void uYRSwDm() {
            this.oZ7qYn = oZ7qYn(this.aXYSYCVY, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, this.dUI84, this.eLbhX59K);
        }

        public final void yxejkub(long j10, long j11) {
            this.ivfTYNl = j10;
            this.dUI84 = j11;
            uYRSwDm();
        }

        public final long zPJpxWz() {
            return this.osx7Pl0E;
        }
    }

    public MY3jR(LNd998w lNd998w, XbU7b xbU7b, long j10, long j11, long j12, long j13, long j14, long j15, int i10) {
        this.aXYSYCVY = xbU7b;
        this.zDWsfFRp = i10;
        this.eszJ2B0a = new C1534MY3jR(lNd998w, j10, j11, j12, j13, j14, j15);
    }

    public final XR9Xco aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final int dUI84(HicDZW hicDZW, long j10, Jg4Z0Io9 jg4Z0Io9) {
        if (j10 == hicDZW.getPosition()) {
            return 0;
        }
        jg4Z0Io9.eszJ2B0a = j10;
        return 1;
    }

    public int eLbhX59K(HicDZW hicDZW, Jg4Z0Io9 jg4Z0Io9) {
        while (true) {
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) t3jmd7k.MY3jR.oZ7qYn(this.eLbhX59K);
            long jZPJpxWz = rfq3aa8.zPJpxWz();
            long jRjljd6i = rfq3aa8.rjljd6i();
            long jQLLw0g = rfq3aa8.qLLw0g();
            if (jRjljd6i - jZPJpxWz <= this.zDWsfFRp) {
                ivfTYNl(false, jZPJpxWz);
                return dUI84(hicDZW, jZPJpxWz, jg4Z0Io9);
            }
            if (!rjljd6i(hicDZW, jQLLw0g)) {
                return dUI84(hicDZW, jQLLw0g, jg4Z0Io9);
            }
            hicDZW.zPJpxWz();
            N1vNRFSd n1vNRFSdEszJ2B0a = this.aXYSYCVY.eszJ2B0a(hicDZW, rfq3aa8.uTIfLNK0());
            int i10 = n1vNRFSdEszJ2B0a.eszJ2B0a;
            if (i10 == -3) {
                ivfTYNl(false, jQLLw0g);
                return dUI84(hicDZW, jQLLw0g, jg4Z0Io9);
            }
            if (i10 == -2) {
                rfq3aa8.mTWLV(n1vNRFSdEszJ2B0a.aXYSYCVY, n1vNRFSdEszJ2B0a.eLbhX59K);
            } else {
                if (i10 != -1) {
                    if (i10 != 0) {
                        throw new IllegalStateException("Invalid case");
                    }
                    rjljd6i(hicDZW, n1vNRFSdEszJ2B0a.eLbhX59K);
                    ivfTYNl(true, n1vNRFSdEszJ2B0a.eLbhX59K);
                    return dUI84(hicDZW, n1vNRFSdEszJ2B0a.eLbhX59K, jg4Z0Io9);
                }
                rfq3aa8.yxejkub(n1vNRFSdEszJ2B0a.aXYSYCVY, n1vNRFSdEszJ2B0a.eLbhX59K);
            }
        }
    }

    public RFQ3AA8 eszJ2B0a(long j10) {
        return new RFQ3AA8(j10, this.eszJ2B0a.qLLw0g(j10), this.eszJ2B0a.eLbhX59K, this.eszJ2B0a.zDWsfFRp, this.eszJ2B0a.ivfTYNl, this.eszJ2B0a.osx7Pl0E, this.eszJ2B0a.dUI84);
    }

    public final void ivfTYNl(boolean z10, long j10) {
        this.eLbhX59K = null;
        this.aXYSYCVY.aXYSYCVY();
        osx7Pl0E(z10, j10);
    }

    public final void oZ7qYn(long j10) {
        RFQ3AA8 rfq3aa8 = this.eLbhX59K;
        if (rfq3aa8 == null || rfq3aa8.q1ORKN() != j10) {
            this.eLbhX59K = eszJ2B0a(j10);
        }
    }

    public final boolean rjljd6i(HicDZW hicDZW, long j10) {
        long position = j10 - hicDZW.getPosition();
        if (position < 0 || position > 262144) {
            return false;
        }
        hicDZW.uTIfLNK0((int) position);
        return true;
    }

    public final boolean zDWsfFRp() {
        return this.eLbhX59K != null;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface XbU7b {
        N1vNRFSd eszJ2B0a(HicDZW hicDZW, long j10);

        default void aXYSYCVY() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements LNd998w {
        @Override // l1vhbl.MY3jR.LNd998w
        public long eszJ2B0a(long j10) {
            return j10;
        }
    }

    public void osx7Pl0E(boolean z10, long j10) {
    }
}
