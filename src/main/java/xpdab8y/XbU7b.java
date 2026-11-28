package xpdab8y;

import com.google.android.exoplayer2.LzHtV;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XbU7b implements VVpVRy {
    public final t3jmd7k.ZKBAd aXYSYCVY;
    public int dUI84;
    public final String eLbhX59K;
    public final t3jmd7k.GMtmhHQ eszJ2B0a;
    public l1vhbl.LksRT6 ivfTYNl;
    public boolean oZ7qYn;
    public int osx7Pl0E;
    public int q1ORKN;
    public LzHtV qLLw0g;
    public boolean rjljd6i;
    public long uTIfLNK0;
    public String zDWsfFRp;
    public long zPJpxWz;

    public XbU7b() {
        this(null);
    }

    private boolean aXYSYCVY(t3jmd7k.ZKBAd zKBAd, byte[] bArr, int i10) {
        int iMin = Math.min(zKBAd.eszJ2B0a(), i10 - this.dUI84);
        zKBAd.zPJpxWz(bArr, this.dUI84, iMin);
        int i11 = this.dUI84 + iMin;
        this.dUI84 = i11;
        return i11 == i10;
    }

    private void dUI84() {
        this.eszJ2B0a.mTWLV(0);
        q57uv07c.RFQ3AA8.AAnYcst aAnYcstZDWsfFRp = q57uv07c.RFQ3AA8.zDWsfFRp(this.eszJ2B0a);
        LzHtV lzHtV = this.qLLw0g;
        if (lzHtV == null || aAnYcstZDWsfFRp.eLbhX59K != lzHtV.c7YX1WU9 || aAnYcstZDWsfFRp.aXYSYCVY != lzHtV.unpHX || !"audio/ac4".equals(lzHtV.ca3iT)) {
            LzHtV lzHtVGA0EO = new LzHtV.AAnYcst().rrOpSI(this.zDWsfFRp).pXVfQS("audio/ac4").egsKh(aAnYcstZDWsfFRp.eLbhX59K).baBvqf(aAnYcstZDWsfFRp.aXYSYCVY).gOqrBax(this.eLbhX59K).gA0EO();
            this.qLLw0g = lzHtVGA0EO;
            this.ivfTYNl.aXYSYCVY(lzHtVGA0EO);
        }
        this.q1ORKN = aAnYcstZDWsfFRp.zDWsfFRp;
        this.zPJpxWz = (((long) aAnYcstZDWsfFRp.ivfTYNl) * 1000000) / ((long) this.qLLw0g.unpHX);
    }

    private boolean oZ7qYn(t3jmd7k.ZKBAd zKBAd) {
        while (true) {
            if (zKBAd.eszJ2B0a() <= 0) {
                return false;
            }
            if (this.oZ7qYn) {
                int iJdF33N = zKBAd.jdF33N();
                this.oZ7qYn = iJdF33N == 172;
                if (iJdF33N == 64 || iJdF33N == 65) {
                    this.rjljd6i = iJdF33N == 65;
                    return true;
                }
            } else {
                this.oZ7qYn = zKBAd.jdF33N() == 172;
            }
        }
    }

    @Override // xpdab8y.VVpVRy
    public void eLbhX59K() {
        this.osx7Pl0E = 0;
        this.dUI84 = 0;
        this.oZ7qYn = false;
        this.rjljd6i = false;
        this.uTIfLNK0 = -9223372036854775807L;
    }

    @Override // xpdab8y.VVpVRy
    public void eszJ2B0a(t3jmd7k.ZKBAd zKBAd) {
        t3jmd7k.MY3jR.oZ7qYn(this.ivfTYNl);
        while (zKBAd.eszJ2B0a() > 0) {
            int i10 = this.osx7Pl0E;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        int iMin = Math.min(zKBAd.eszJ2B0a(), this.q1ORKN - this.dUI84);
                        this.ivfTYNl.eLbhX59K(zKBAd, iMin);
                        int i11 = this.dUI84 + iMin;
                        this.dUI84 = i11;
                        int i12 = this.q1ORKN;
                        if (i11 == i12) {
                            long j10 = this.uTIfLNK0;
                            if (j10 != -9223372036854775807L) {
                                this.ivfTYNl.osx7Pl0E(j10, 1, i12, 0, null);
                                this.uTIfLNK0 += this.zPJpxWz;
                            }
                            this.osx7Pl0E = 0;
                        }
                    }
                } else if (aXYSYCVY(zKBAd, this.aXYSYCVY.zDWsfFRp(), 16)) {
                    dUI84();
                    this.aXYSYCVY.fIz14cTt(0);
                    this.ivfTYNl.eLbhX59K(this.aXYSYCVY, 16);
                    this.osx7Pl0E = 2;
                }
            } else if (oZ7qYn(zKBAd)) {
                this.osx7Pl0E = 1;
                this.aXYSYCVY.zDWsfFRp()[0] = -84;
                this.aXYSYCVY.zDWsfFRp()[1] = (byte) (this.rjljd6i ? 65 : 64);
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

    @Override // xpdab8y.VVpVRy
    public void osx7Pl0E(long j10, int i10) {
        if (j10 != -9223372036854775807L) {
            this.uTIfLNK0 = j10;
        }
    }

    public XbU7b(String str) {
        t3jmd7k.GMtmhHQ gMtmhHQ = new t3jmd7k.GMtmhHQ(new byte[16]);
        this.eszJ2B0a = gMtmhHQ;
        this.aXYSYCVY = new t3jmd7k.ZKBAd(gMtmhHQ.eszJ2B0a);
        this.osx7Pl0E = 0;
        this.dUI84 = 0;
        this.oZ7qYn = false;
        this.rjljd6i = false;
        this.uTIfLNK0 = -9223372036854775807L;
        this.eLbhX59K = str;
    }

    @Override // xpdab8y.VVpVRy
    public void zDWsfFRp() {
    }
}
