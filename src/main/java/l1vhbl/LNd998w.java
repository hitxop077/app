package l1vhbl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class LNd998w implements XR9Xco {
    public final long aXYSYCVY;
    public final boolean dUI84;
    public final int eLbhX59K;
    public final long eszJ2B0a;
    public final int ivfTYNl;
    public final long osx7Pl0E;
    public final long zDWsfFRp;

    public LNd998w(long j10, long j11, int i10, int i11, boolean z10) {
        this.eszJ2B0a = j10;
        this.aXYSYCVY = j11;
        this.eLbhX59K = i11 == -1 ? 1 : i11;
        this.ivfTYNl = i10;
        this.dUI84 = z10;
        if (j10 == -1) {
            this.zDWsfFRp = -1L;
            this.osx7Pl0E = -9223372036854775807L;
        } else {
            this.zDWsfFRp = j10 - j11;
            this.osx7Pl0E = ivfTYNl(j10, j11, i10);
        }
    }

    public static long ivfTYNl(long j10, long j11, int i10) {
        return (Math.max(0L, j10 - j11) * 8000000) / ((long) i10);
    }

    public long aXYSYCVY(long j10) {
        return ivfTYNl(j10, this.aXYSYCVY, this.ivfTYNl);
    }

    @Override // l1vhbl.XR9Xco
    public XR9Xco.MY3jR eLbhX59K(long j10) {
        if (this.zDWsfFRp == -1 && !this.dUI84) {
            return new XR9Xco.MY3jR(new H8UuVVi(0L, this.aXYSYCVY));
        }
        long jEszJ2B0a = eszJ2B0a(j10);
        long jAXYSYCVY = aXYSYCVY(jEszJ2B0a);
        H8UuVVi h8UuVVi = new H8UuVVi(jAXYSYCVY, jEszJ2B0a);
        if (this.zDWsfFRp != -1 && jAXYSYCVY < j10) {
            int i10 = this.eLbhX59K;
            if (((long) i10) + jEszJ2B0a < this.eszJ2B0a) {
                long j11 = jEszJ2B0a + ((long) i10);
                return new XR9Xco.MY3jR(h8UuVVi, new H8UuVVi(aXYSYCVY(j11), j11));
            }
        }
        return new XR9Xco.MY3jR(h8UuVVi);
    }

    public final long eszJ2B0a(long j10) {
        long j11 = (j10 * ((long) this.ivfTYNl)) / 8000000;
        int i10 = this.eLbhX59K;
        long jMin = (j11 / ((long) i10)) * ((long) i10);
        long j12 = this.zDWsfFRp;
        if (j12 != -1) {
            jMin = Math.min(jMin, j12 - ((long) i10));
        }
        return this.aXYSYCVY + Math.max(jMin, 0L);
    }

    @Override // l1vhbl.XR9Xco
    public long rjljd6i() {
        return this.osx7Pl0E;
    }

    @Override // l1vhbl.XR9Xco
    public boolean zDWsfFRp() {
        return this.zDWsfFRp != -1 || this.dUI84;
    }
}
