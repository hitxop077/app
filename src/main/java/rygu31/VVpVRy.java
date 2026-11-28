package rygu31;

import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class VVpVRy {
    public static int oZ7qYn;
    public int dUI84;
    public VI3TfJlk eLbhX59K;
    public int osx7Pl0E;
    public VI3TfJlk zDWsfFRp;
    public int eszJ2B0a = 0;
    public boolean aXYSYCVY = false;
    public ArrayList ivfTYNl = new ArrayList();

    public VVpVRy(VI3TfJlk vI3TfJlk, int i10) {
        this.eLbhX59K = null;
        this.zDWsfFRp = null;
        int i11 = oZ7qYn;
        this.osx7Pl0E = i11;
        oZ7qYn = i11 + 1;
        this.eLbhX59K = vI3TfJlk;
        this.zDWsfFRp = vI3TfJlk;
        this.dUI84 = i10;
    }

    public long aXYSYCVY(nxhfvpq.XbU7b xbU7b, int i10) {
        long jZPJpxWz;
        int i11;
        VI3TfJlk vI3TfJlk = this.eLbhX59K;
        if (vI3TfJlk instanceof RFQ3AA8) {
            if (((RFQ3AA8) vI3TfJlk).osx7Pl0E != i10) {
                return 0L;
            }
        } else if (i10 == 0) {
            if (!(vI3TfJlk instanceof Bv3FS)) {
                return 0L;
            }
        } else if (!(vI3TfJlk instanceof SFMiYa)) {
            return 0L;
        }
        XbU7b xbU7b2 = (i10 == 0 ? xbU7b.ivfTYNl : xbU7b.osx7Pl0E).oZ7qYn;
        XbU7b xbU7b3 = (i10 == 0 ? xbU7b.ivfTYNl : xbU7b.osx7Pl0E).rjljd6i;
        boolean zContains = vI3TfJlk.oZ7qYn.q1ORKN.contains(xbU7b2);
        boolean zContains2 = this.eLbhX59K.rjljd6i.q1ORKN.contains(xbU7b3);
        long jZPJpxWz2 = this.eLbhX59K.zPJpxWz();
        if (zContains && zContains2) {
            long jZDWsfFRp = zDWsfFRp(this.eLbhX59K.oZ7qYn, 0L);
            long jELbhX59K = eLbhX59K(this.eLbhX59K.rjljd6i, 0L);
            long j10 = jZDWsfFRp - jZPJpxWz2;
            VI3TfJlk vI3TfJlk2 = this.eLbhX59K;
            int i12 = vI3TfJlk2.rjljd6i.osx7Pl0E;
            if (j10 >= (-i12)) {
                j10 += (long) i12;
            }
            int i13 = vI3TfJlk2.oZ7qYn.osx7Pl0E;
            long j11 = ((-jELbhX59K) - jZPJpxWz2) - ((long) i13);
            if (j11 >= i13) {
                j11 -= (long) i13;
            }
            float fRtsRj = vI3TfJlk2.aXYSYCVY.rtsRj(i10);
            float f10 = fRtsRj > 0.0f ? (long) ((j11 / fRtsRj) + (j10 / (1.0f - fRtsRj))) : 0L;
            long j12 = ((long) ((f10 * fRtsRj) + 0.5f)) + jZPJpxWz2 + ((long) ((f10 * (1.0f - fRtsRj)) + 0.5f));
            VI3TfJlk vI3TfJlk3 = this.eLbhX59K;
            jZPJpxWz = ((long) vI3TfJlk3.oZ7qYn.osx7Pl0E) + j12;
            i11 = vI3TfJlk3.rjljd6i.osx7Pl0E;
        } else {
            if (zContains) {
                XbU7b xbU7b4 = this.eLbhX59K.oZ7qYn;
                return Math.max(zDWsfFRp(xbU7b4, xbU7b4.osx7Pl0E), ((long) this.eLbhX59K.oZ7qYn.osx7Pl0E) + jZPJpxWz2);
            }
            if (zContains2) {
                XbU7b xbU7b5 = this.eLbhX59K.rjljd6i;
                return Math.max(-eLbhX59K(xbU7b5, xbU7b5.osx7Pl0E), ((long) (-this.eLbhX59K.rjljd6i.osx7Pl0E)) + jZPJpxWz2);
            }
            VI3TfJlk vI3TfJlk4 = this.eLbhX59K;
            jZPJpxWz = ((long) vI3TfJlk4.oZ7qYn.osx7Pl0E) + vI3TfJlk4.zPJpxWz();
            i11 = this.eLbhX59K.rjljd6i.osx7Pl0E;
        }
        return jZPJpxWz - ((long) i11);
    }

    public final long eLbhX59K(XbU7b xbU7b, long j10) {
        VI3TfJlk vI3TfJlk = xbU7b.zDWsfFRp;
        if (vI3TfJlk instanceof Lx1jI) {
            return j10;
        }
        int size = xbU7b.qLLw0g.size();
        long jMin = j10;
        for (int i10 = 0; i10 < size; i10++) {
            LNd998w lNd998w = (LNd998w) xbU7b.qLLw0g.get(i10);
            if (lNd998w instanceof XbU7b) {
                XbU7b xbU7b2 = (XbU7b) lNd998w;
                if (xbU7b2.zDWsfFRp != vI3TfJlk) {
                    jMin = Math.min(jMin, eLbhX59K(xbU7b2, ((long) xbU7b2.osx7Pl0E) + j10));
                }
            }
        }
        if (xbU7b != vI3TfJlk.rjljd6i) {
            return jMin;
        }
        long jZPJpxWz = j10 - vI3TfJlk.zPJpxWz();
        return Math.min(Math.min(jMin, eLbhX59K(vI3TfJlk.oZ7qYn, jZPJpxWz)), jZPJpxWz - ((long) vI3TfJlk.oZ7qYn.osx7Pl0E));
    }

    public void eszJ2B0a(VI3TfJlk vI3TfJlk) {
        this.ivfTYNl.add(vI3TfJlk);
        this.zDWsfFRp = vI3TfJlk;
    }

    public final long zDWsfFRp(XbU7b xbU7b, long j10) {
        VI3TfJlk vI3TfJlk = xbU7b.zDWsfFRp;
        if (vI3TfJlk instanceof Lx1jI) {
            return j10;
        }
        int size = xbU7b.qLLw0g.size();
        long jMax = j10;
        for (int i10 = 0; i10 < size; i10++) {
            LNd998w lNd998w = (LNd998w) xbU7b.qLLw0g.get(i10);
            if (lNd998w instanceof XbU7b) {
                XbU7b xbU7b2 = (XbU7b) lNd998w;
                if (xbU7b2.zDWsfFRp != vI3TfJlk) {
                    jMax = Math.max(jMax, zDWsfFRp(xbU7b2, ((long) xbU7b2.osx7Pl0E) + j10));
                }
            }
        }
        if (xbU7b != vI3TfJlk.oZ7qYn) {
            return jMax;
        }
        long jZPJpxWz = j10 + vI3TfJlk.zPJpxWz();
        return Math.max(Math.max(jMax, zDWsfFRp(vI3TfJlk.rjljd6i, jZPJpxWz)), jZPJpxWz - ((long) vI3TfJlk.rjljd6i.osx7Pl0E));
    }
}
