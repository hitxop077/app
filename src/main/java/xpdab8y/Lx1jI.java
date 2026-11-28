package xpdab8y;

import com.google.android.exoplayer2.LzHtV;
import q57uv07c.QChIE25g;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Lx1jI implements VVpVRy {
    public final String aXYSYCVY;
    public int dUI84;
    public String eLbhX59K;
    public long oZ7qYn;
    public int osx7Pl0E;
    public LzHtV rjljd6i;
    public l1vhbl.LksRT6 zDWsfFRp;
    public int zPJpxWz;
    public final t3jmd7k.ZKBAd eszJ2B0a = new t3jmd7k.ZKBAd(new byte[18]);
    public int ivfTYNl = 0;
    public long qLLw0g = -9223372036854775807L;

    public Lx1jI(String str) {
        this.aXYSYCVY = str;
    }

    private boolean aXYSYCVY(t3jmd7k.ZKBAd zKBAd, byte[] bArr, int i10) {
        int iMin = Math.min(zKBAd.eszJ2B0a(), i10 - this.osx7Pl0E);
        zKBAd.zPJpxWz(bArr, this.osx7Pl0E, iMin);
        int i11 = this.osx7Pl0E + iMin;
        this.osx7Pl0E = i11;
        return i11 == i10;
    }

    private void dUI84() {
        byte[] bArrZDWsfFRp = this.eszJ2B0a.zDWsfFRp();
        if (this.rjljd6i == null) {
            LzHtV lzHtVDUI84 = QChIE25g.dUI84(bArrZDWsfFRp, this.eLbhX59K, this.aXYSYCVY, null);
            this.rjljd6i = lzHtVDUI84;
            this.zDWsfFRp.aXYSYCVY(lzHtVDUI84);
        }
        this.zPJpxWz = QChIE25g.eszJ2B0a(bArrZDWsfFRp);
        this.oZ7qYn = (int) ((((long) QChIE25g.osx7Pl0E(bArrZDWsfFRp)) * 1000000) / ((long) this.rjljd6i.unpHX));
    }

    private boolean oZ7qYn(t3jmd7k.ZKBAd zKBAd) {
        while (zKBAd.eszJ2B0a() > 0) {
            int i10 = this.dUI84 << 8;
            this.dUI84 = i10;
            int iJdF33N = i10 | zKBAd.jdF33N();
            this.dUI84 = iJdF33N;
            if (QChIE25g.zDWsfFRp(iJdF33N)) {
                byte[] bArrZDWsfFRp = this.eszJ2B0a.zDWsfFRp();
                int i11 = this.dUI84;
                bArrZDWsfFRp[0] = (byte) ((i11 >> 24) & 255);
                bArrZDWsfFRp[1] = (byte) ((i11 >> 16) & 255);
                bArrZDWsfFRp[2] = (byte) ((i11 >> 8) & 255);
                bArrZDWsfFRp[3] = (byte) (i11 & 255);
                this.osx7Pl0E = 4;
                this.dUI84 = 0;
                return true;
            }
        }
        return false;
    }

    @Override // xpdab8y.VVpVRy
    public void eLbhX59K() {
        this.ivfTYNl = 0;
        this.osx7Pl0E = 0;
        this.dUI84 = 0;
        this.qLLw0g = -9223372036854775807L;
    }

    @Override // xpdab8y.VVpVRy
    public void eszJ2B0a(t3jmd7k.ZKBAd zKBAd) {
        t3jmd7k.MY3jR.oZ7qYn(this.zDWsfFRp);
        while (zKBAd.eszJ2B0a() > 0) {
            int i10 = this.ivfTYNl;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException();
                    }
                    int iMin = Math.min(zKBAd.eszJ2B0a(), this.zPJpxWz - this.osx7Pl0E);
                    this.zDWsfFRp.eLbhX59K(zKBAd, iMin);
                    int i11 = this.osx7Pl0E + iMin;
                    this.osx7Pl0E = i11;
                    int i12 = this.zPJpxWz;
                    if (i11 == i12) {
                        long j10 = this.qLLw0g;
                        if (j10 != -9223372036854775807L) {
                            this.zDWsfFRp.osx7Pl0E(j10, 1, i12, 0, null);
                            this.qLLw0g += this.oZ7qYn;
                        }
                        this.ivfTYNl = 0;
                    }
                } else if (aXYSYCVY(zKBAd, this.eszJ2B0a.zDWsfFRp(), 18)) {
                    dUI84();
                    this.eszJ2B0a.fIz14cTt(0);
                    this.zDWsfFRp.eLbhX59K(this.eszJ2B0a, 18);
                    this.ivfTYNl = 2;
                }
            } else if (oZ7qYn(zKBAd)) {
                this.ivfTYNl = 1;
            }
        }
    }

    @Override // xpdab8y.VVpVRy
    public void ivfTYNl(l1vhbl.JQAVH jqavh, AfGFIA.LNd998w lNd998w) {
        lNd998w.eszJ2B0a();
        this.eLbhX59K = lNd998w.aXYSYCVY();
        this.zDWsfFRp = jqavh.rJCQt16(lNd998w.eLbhX59K(), 1);
    }

    @Override // xpdab8y.VVpVRy
    public void osx7Pl0E(long j10, int i10) {
        if (j10 != -9223372036854775807L) {
            this.qLLw0g = j10;
        }
    }

    @Override // xpdab8y.VVpVRy
    public void zDWsfFRp() {
    }
}
