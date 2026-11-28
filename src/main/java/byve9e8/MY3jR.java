package byve9e8;

import com.google.android.exoplayer2.IGWlX;
import java.io.EOFException;
import java.io.IOException;
import l1vhbl.H8UuVVi;
import l1vhbl.Lx1jI;
import l1vhbl.XR9Xco;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR implements W7Cnq5 {
    public final long aXYSYCVY;
    public long dUI84;
    public final long eLbhX59K;
    public final XbU7b eszJ2B0a;
    public int ivfTYNl;
    public long oZ7qYn;
    public long osx7Pl0E;
    public long q1ORKN;
    public long qLLw0g;
    public long rjljd6i;
    public final HicDZW zDWsfFRp;
    public long zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst implements XR9Xco {
        public AAnYcst() {
        }

        @Override // l1vhbl.XR9Xco
        public XR9Xco.MY3jR eLbhX59K(long j10) {
            return new XR9Xco.MY3jR(new H8UuVVi(j10, YcaGN.rJCQt16((MY3jR.this.aXYSYCVY + ((MY3jR.this.zDWsfFRp.eLbhX59K(j10) * (MY3jR.this.eLbhX59K - MY3jR.this.aXYSYCVY)) / MY3jR.this.osx7Pl0E)) - 30000, MY3jR.this.aXYSYCVY, MY3jR.this.eLbhX59K - 1)));
        }

        @Override // l1vhbl.XR9Xco
        public long rjljd6i() {
            return MY3jR.this.zDWsfFRp.aXYSYCVY(MY3jR.this.osx7Pl0E);
        }

        @Override // l1vhbl.XR9Xco
        public boolean zDWsfFRp() {
            return true;
        }
    }

    public MY3jR(HicDZW hicDZW, long j10, long j11, long j12, long j13, boolean z10) {
        t3jmd7k.MY3jR.eszJ2B0a(j10 >= 0 && j11 > j10);
        this.zDWsfFRp = hicDZW;
        this.aXYSYCVY = j10;
        this.eLbhX59K = j11;
        if (j12 == j11 - j10 || z10) {
            this.osx7Pl0E = j13;
            this.ivfTYNl = 4;
        } else {
            this.ivfTYNl = 0;
        }
        this.eszJ2B0a = new XbU7b();
    }

    @Override // byve9e8.W7Cnq5
    public void eLbhX59K(long j10) {
        this.oZ7qYn = YcaGN.rJCQt16(j10, 0L, this.osx7Pl0E - 1);
        this.ivfTYNl = 2;
        this.rjljd6i = this.aXYSYCVY;
        this.zPJpxWz = this.eLbhX59K;
        this.qLLw0g = 0L;
        this.q1ORKN = this.osx7Pl0E;
    }

    @Override // byve9e8.W7Cnq5
    public long eszJ2B0a(l1vhbl.HicDZW hicDZW) throws IOException {
        int i10 = this.ivfTYNl;
        if (i10 == 0) {
            long position = hicDZW.getPosition();
            this.dUI84 = position;
            this.ivfTYNl = 1;
            long j10 = this.eLbhX59K - 65307;
            if (j10 > position) {
                return j10;
            }
        } else if (i10 != 1) {
            if (i10 == 2) {
                long jRjljd6i = rjljd6i(hicDZW);
                if (jRjljd6i != -1) {
                    return jRjljd6i;
                }
                this.ivfTYNl = 3;
            } else if (i10 != 3) {
                if (i10 == 4) {
                    return -1L;
                }
                throw new IllegalStateException();
            }
            qLLw0g(hicDZW);
            this.ivfTYNl = 4;
            return -(this.qLLw0g + 2);
        }
        this.osx7Pl0E = zPJpxWz(hicDZW);
        this.ivfTYNl = 4;
        return this.dUI84;
    }

    @Override // byve9e8.W7Cnq5
    /* JADX INFO: renamed from: oZ7qYn, reason: merged with bridge method [inline-methods] */
    public AAnYcst aXYSYCVY() {
        if (this.osx7Pl0E != 0) {
            return new AAnYcst();
        }
        return null;
    }

    public final void qLLw0g(l1vhbl.HicDZW hicDZW) throws IGWlX {
        while (true) {
            this.eszJ2B0a.eLbhX59K(hicDZW);
            this.eszJ2B0a.eszJ2B0a(hicDZW, false);
            XbU7b xbU7b = this.eszJ2B0a;
            if (xbU7b.eLbhX59K > this.oZ7qYn) {
                hicDZW.zPJpxWz();
                return;
            } else {
                hicDZW.uTIfLNK0(xbU7b.oZ7qYn + xbU7b.rjljd6i);
                this.rjljd6i = hicDZW.getPosition();
                this.qLLw0g = this.eszJ2B0a.eLbhX59K;
            }
        }
    }

    public final long rjljd6i(l1vhbl.HicDZW hicDZW) throws IOException {
        if (this.rjljd6i == this.zPJpxWz) {
            return -1L;
        }
        long position = hicDZW.getPosition();
        if (!this.eszJ2B0a.zDWsfFRp(hicDZW, this.zPJpxWz)) {
            long j10 = this.rjljd6i;
            if (j10 != position) {
                return j10;
            }
            throw new IOException("No ogg page can be found.");
        }
        this.eszJ2B0a.eszJ2B0a(hicDZW, false);
        hicDZW.zPJpxWz();
        long j11 = this.oZ7qYn;
        XbU7b xbU7b = this.eszJ2B0a;
        long j12 = xbU7b.eLbhX59K;
        long j13 = j11 - j12;
        int i10 = xbU7b.oZ7qYn + xbU7b.rjljd6i;
        if (0 <= j13 && j13 < 72000) {
            return -1L;
        }
        if (j13 < 0) {
            this.zPJpxWz = position;
            this.q1ORKN = j12;
        } else {
            this.rjljd6i = hicDZW.getPosition() + ((long) i10);
            this.qLLw0g = this.eszJ2B0a.eLbhX59K;
        }
        long j14 = this.zPJpxWz;
        long j15 = this.rjljd6i;
        if (j14 - j15 < 100000) {
            this.zPJpxWz = j15;
            return j15;
        }
        long position2 = hicDZW.getPosition() - (((long) i10) * (j13 <= 0 ? 2L : 1L));
        long j16 = this.zPJpxWz;
        long j17 = this.rjljd6i;
        return YcaGN.rJCQt16(position2 + ((j13 * (j16 - j17)) / (this.q1ORKN - this.qLLw0g)), j17, j16 - 1);
    }

    public long zPJpxWz(l1vhbl.HicDZW hicDZW) throws IGWlX, EOFException {
        this.eszJ2B0a.aXYSYCVY();
        if (!this.eszJ2B0a.eLbhX59K(hicDZW)) {
            throw new EOFException();
        }
        this.eszJ2B0a.eszJ2B0a(hicDZW, false);
        XbU7b xbU7b = this.eszJ2B0a;
        hicDZW.uTIfLNK0(xbU7b.oZ7qYn + xbU7b.rjljd6i);
        long j10 = this.eszJ2B0a.eLbhX59K;
        while (true) {
            XbU7b xbU7b2 = this.eszJ2B0a;
            if ((xbU7b2.aXYSYCVY & 4) == 4 || !xbU7b2.eLbhX59K(hicDZW) || hicDZW.getPosition() >= this.eLbhX59K || !this.eszJ2B0a.eszJ2B0a(hicDZW, true)) {
                break;
            }
            XbU7b xbU7b3 = this.eszJ2B0a;
            if (!Lx1jI.ivfTYNl(hicDZW, xbU7b3.oZ7qYn + xbU7b3.rjljd6i)) {
                break;
            }
            j10 = this.eszJ2B0a.eLbhX59K;
        }
        return j10;
    }
}
