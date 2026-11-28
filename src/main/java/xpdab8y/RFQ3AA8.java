package xpdab8y;

import com.google.android.exoplayer2.LzHtV;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 implements VVpVRy {
    public final t3jmd7k.ZKBAd aXYSYCVY;
    public int dUI84;
    public final String eLbhX59K;
    public final t3jmd7k.GMtmhHQ eszJ2B0a;
    public l1vhbl.LksRT6 ivfTYNl;
    public boolean oZ7qYn;
    public int osx7Pl0E;
    public long q1ORKN;
    public int qLLw0g;
    public long rjljd6i;
    public String zDWsfFRp;
    public LzHtV zPJpxWz;

    public RFQ3AA8() {
        this(null);
    }

    public final boolean aXYSYCVY(t3jmd7k.ZKBAd zKBAd, byte[] bArr, int i10) {
        int iMin = Math.min(zKBAd.eszJ2B0a(), i10 - this.dUI84);
        zKBAd.zPJpxWz(bArr, this.dUI84, iMin);
        int i11 = this.dUI84 + iMin;
        this.dUI84 = i11;
        return i11 == i10;
    }

    public final void dUI84() {
        this.eszJ2B0a.mTWLV(0);
        q57uv07c.AAnYcst.C2201AAnYcst c2201AAnYcstIvfTYNl = q57uv07c.AAnYcst.ivfTYNl(this.eszJ2B0a);
        LzHtV lzHtV = this.zPJpxWz;
        if (lzHtV == null || c2201AAnYcstIvfTYNl.zDWsfFRp != lzHtV.c7YX1WU9 || c2201AAnYcstIvfTYNl.eLbhX59K != lzHtV.unpHX || !YcaGN.eLbhX59K(c2201AAnYcstIvfTYNl.eszJ2B0a, lzHtV.ca3iT)) {
            LzHtV lzHtVGA0EO = new LzHtV.AAnYcst().rrOpSI(this.zDWsfFRp).pXVfQS(c2201AAnYcstIvfTYNl.eszJ2B0a).egsKh(c2201AAnYcstIvfTYNl.zDWsfFRp).baBvqf(c2201AAnYcstIvfTYNl.eLbhX59K).gOqrBax(this.eLbhX59K).gA0EO();
            this.zPJpxWz = lzHtVGA0EO;
            this.ivfTYNl.aXYSYCVY(lzHtVGA0EO);
        }
        this.qLLw0g = c2201AAnYcstIvfTYNl.ivfTYNl;
        this.rjljd6i = (((long) c2201AAnYcstIvfTYNl.osx7Pl0E) * 1000000) / ((long) this.zPJpxWz.unpHX);
    }

    @Override // xpdab8y.VVpVRy
    public void eLbhX59K() {
        this.osx7Pl0E = 0;
        this.dUI84 = 0;
        this.oZ7qYn = false;
        this.q1ORKN = -9223372036854775807L;
    }

    @Override // xpdab8y.VVpVRy
    public void eszJ2B0a(t3jmd7k.ZKBAd zKBAd) {
        t3jmd7k.MY3jR.oZ7qYn(this.ivfTYNl);
        while (zKBAd.eszJ2B0a() > 0) {
            int i10 = this.osx7Pl0E;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        int iMin = Math.min(zKBAd.eszJ2B0a(), this.qLLw0g - this.dUI84);
                        this.ivfTYNl.eLbhX59K(zKBAd, iMin);
                        int i11 = this.dUI84 + iMin;
                        this.dUI84 = i11;
                        int i12 = this.qLLw0g;
                        if (i11 == i12) {
                            long j10 = this.q1ORKN;
                            if (j10 != -9223372036854775807L) {
                                this.ivfTYNl.osx7Pl0E(j10, 1, i12, 0, null);
                                this.q1ORKN += this.rjljd6i;
                            }
                            this.osx7Pl0E = 0;
                        }
                    }
                } else if (aXYSYCVY(zKBAd, this.aXYSYCVY.zDWsfFRp(), 128)) {
                    dUI84();
                    this.aXYSYCVY.fIz14cTt(0);
                    this.ivfTYNl.eLbhX59K(this.aXYSYCVY, 128);
                    this.osx7Pl0E = 2;
                }
            } else if (oZ7qYn(zKBAd)) {
                this.osx7Pl0E = 1;
                this.aXYSYCVY.zDWsfFRp()[0] = 11;
                this.aXYSYCVY.zDWsfFRp()[1] = 119;
                this.dUI84 = 2;
            }
        }
    }

    @Override // xpdab8y.VVpVRy
    public void ivfTYNl(l1vhbl.JQAVH jqavh, AfGFIA.LNd998w lNd998w) {
        lNd998w.eszJ2B0a();
        this.zDWsfFRp = lNd998w.aXYSYCVY();
        this.ivfTYNl = jqavh.rJCQt16(lNd998w.eLbhX59K(), 1);
    }

    public final boolean oZ7qYn(t3jmd7k.ZKBAd zKBAd) {
        while (true) {
            if (zKBAd.eszJ2B0a() <= 0) {
                return false;
            }
            if (this.oZ7qYn) {
                int iJdF33N = zKBAd.jdF33N();
                if (iJdF33N == 119) {
                    this.oZ7qYn = false;
                    return true;
                }
                this.oZ7qYn = iJdF33N == 11;
            } else {
                this.oZ7qYn = zKBAd.jdF33N() == 11;
            }
        }
    }

    @Override // xpdab8y.VVpVRy
    public void osx7Pl0E(long j10, int i10) {
        if (j10 != -9223372036854775807L) {
            this.q1ORKN = j10;
        }
    }

    public RFQ3AA8(String str) {
        t3jmd7k.GMtmhHQ gMtmhHQ = new t3jmd7k.GMtmhHQ(new byte[128]);
        this.eszJ2B0a = gMtmhHQ;
        this.aXYSYCVY = new t3jmd7k.ZKBAd(gMtmhHQ.eszJ2B0a);
        this.osx7Pl0E = 0;
        this.q1ORKN = -9223372036854775807L;
        this.eLbhX59K = str;
    }

    @Override // xpdab8y.VVpVRy
    public void zDWsfFRp() {
    }
}
