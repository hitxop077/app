package xpdab8y;

import com.google.android.exoplayer2.LzHtV;
import kotlin.UByte;
import q57uv07c.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AXWzg4r implements VVpVRy {
    public final QLaNltKD.MY3jR aXYSYCVY;
    public int dUI84;
    public final String eLbhX59K;
    public final t3jmd7k.ZKBAd eszJ2B0a;
    public String ivfTYNl;
    public boolean oZ7qYn;
    public int osx7Pl0E;
    public long q1ORKN;
    public int qLLw0g;
    public boolean rjljd6i;
    public l1vhbl.LksRT6 zDWsfFRp;
    public long zPJpxWz;

    public AXWzg4r() {
        this(null);
    }

    public final void aXYSYCVY(t3jmd7k.ZKBAd zKBAd) {
        byte[] bArrZDWsfFRp = zKBAd.zDWsfFRp();
        int iOsx7Pl0E = zKBAd.osx7Pl0E();
        for (int iIvfTYNl = zKBAd.ivfTYNl(); iIvfTYNl < iOsx7Pl0E; iIvfTYNl++) {
            byte b10 = bArrZDWsfFRp[iIvfTYNl];
            boolean z10 = (b10 & UByte.MAX_VALUE) == 255;
            boolean z11 = this.rjljd6i && (b10 & 224) == 224;
            this.rjljd6i = z10;
            if (z11) {
                zKBAd.fIz14cTt(iIvfTYNl + 1);
                this.rjljd6i = false;
                this.eszJ2B0a.zDWsfFRp()[1] = bArrZDWsfFRp[iIvfTYNl];
                this.dUI84 = 2;
                this.osx7Pl0E = 1;
                return;
            }
        }
        zKBAd.fIz14cTt(iOsx7Pl0E);
    }

    public final void dUI84(t3jmd7k.ZKBAd zKBAd) {
        int iMin = Math.min(zKBAd.eszJ2B0a(), this.qLLw0g - this.dUI84);
        this.zDWsfFRp.eLbhX59K(zKBAd, iMin);
        int i10 = this.dUI84 + iMin;
        this.dUI84 = i10;
        int i11 = this.qLLw0g;
        if (i10 < i11) {
            return;
        }
        long j10 = this.q1ORKN;
        if (j10 != -9223372036854775807L) {
            this.zDWsfFRp.osx7Pl0E(j10, 1, i11, 0, null);
            this.q1ORKN += this.zPJpxWz;
        }
        this.dUI84 = 0;
        this.osx7Pl0E = 0;
    }

    @Override // xpdab8y.VVpVRy
    public void eLbhX59K() {
        this.osx7Pl0E = 0;
        this.dUI84 = 0;
        this.rjljd6i = false;
        this.q1ORKN = -9223372036854775807L;
    }

    @Override // xpdab8y.VVpVRy
    public void eszJ2B0a(t3jmd7k.ZKBAd zKBAd) {
        t3jmd7k.MY3jR.oZ7qYn(this.zDWsfFRp);
        while (zKBAd.eszJ2B0a() > 0) {
            int i10 = this.osx7Pl0E;
            if (i10 == 0) {
                aXYSYCVY(zKBAd);
            } else if (i10 == 1) {
                oZ7qYn(zKBAd);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException();
                }
                dUI84(zKBAd);
            }
        }
    }

    @Override // xpdab8y.VVpVRy
    public void ivfTYNl(l1vhbl.JQAVH jqavh, AfGFIA.LNd998w lNd998w) {
        lNd998w.eszJ2B0a();
        this.ivfTYNl = lNd998w.aXYSYCVY();
        this.zDWsfFRp = jqavh.rJCQt16(lNd998w.eLbhX59K(), 1);
    }

    public final void oZ7qYn(t3jmd7k.ZKBAd zKBAd) {
        int iMin = Math.min(zKBAd.eszJ2B0a(), 4 - this.dUI84);
        zKBAd.zPJpxWz(this.eszJ2B0a.zDWsfFRp(), this.dUI84, iMin);
        int i10 = this.dUI84 + iMin;
        this.dUI84 = i10;
        if (i10 < 4) {
            return;
        }
        this.eszJ2B0a.fIz14cTt(0);
        if (!this.aXYSYCVY.eszJ2B0a(this.eszJ2B0a.uYRSwDm())) {
            this.dUI84 = 0;
            this.osx7Pl0E = 1;
            return;
        }
        QLaNltKD.MY3jR mY3jR = this.aXYSYCVY;
        this.qLLw0g = mY3jR.eLbhX59K;
        if (!this.oZ7qYn) {
            this.zPJpxWz = (((long) mY3jR.dUI84) * 1000000) / ((long) mY3jR.zDWsfFRp);
            this.zDWsfFRp.aXYSYCVY(new LzHtV.AAnYcst().rrOpSI(this.ivfTYNl).pXVfQS(this.aXYSYCVY.aXYSYCVY).bzHsCEa(4096).egsKh(this.aXYSYCVY.ivfTYNl).baBvqf(this.aXYSYCVY.zDWsfFRp).gOqrBax(this.eLbhX59K).gA0EO());
            this.oZ7qYn = true;
        }
        this.eszJ2B0a.fIz14cTt(0);
        this.zDWsfFRp.eLbhX59K(this.eszJ2B0a, 4);
        this.osx7Pl0E = 2;
    }

    @Override // xpdab8y.VVpVRy
    public void osx7Pl0E(long j10, int i10) {
        if (j10 != -9223372036854775807L) {
            this.q1ORKN = j10;
        }
    }

    public AXWzg4r(String str) {
        this.osx7Pl0E = 0;
        t3jmd7k.ZKBAd zKBAd = new t3jmd7k.ZKBAd(4);
        this.eszJ2B0a = zKBAd;
        zKBAd.zDWsfFRp()[0] = -1;
        this.aXYSYCVY = new QLaNltKD.MY3jR();
        this.q1ORKN = -9223372036854775807L;
        this.eLbhX59K = str;
    }

    @Override // xpdab8y.VVpVRy
    public void zDWsfFRp() {
    }
}
