package cnsuy;

import l1vhbl.GU39Hcg;
import l1vhbl.HicDZW;
import l1vhbl.JQAVH;
import l1vhbl.Jg4Z0Io9;
import l1vhbl.JmXmcSi;
import l1vhbl.VVpVRy;
import l1vhbl.XR9Xco;
import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 implements GU39Hcg {
    public static final VVpVRy rJCQt16 = new VVpVRy() { // from class: cnsuy.AAnYcst
        @Override // l1vhbl.VVpVRy
        public final GU39Hcg[] aXYSYCVY() {
            return RFQ3AA8.eLbhX59K();
        }
    };
    public XbU7b mTWLV;
    public boolean oZ7qYn;
    public JQAVH osx7Pl0E;
    public int q1ORKN;
    public int qLLw0g;
    public long rjljd6i;
    public long uTIfLNK0;
    public boolean uYRSwDm;
    public MY3jR yxejkub;
    public int zPJpxWz;
    public final ZKBAd eszJ2B0a = new ZKBAd(4);
    public final ZKBAd aXYSYCVY = new ZKBAd(9);
    public final ZKBAd eLbhX59K = new ZKBAd(11);
    public final ZKBAd zDWsfFRp = new ZKBAd();
    public final LNd998w ivfTYNl = new LNd998w();
    public int dUI84 = 1;

    public static /* synthetic */ GU39Hcg[] eLbhX59K() {
        return new GU39Hcg[]{new RFQ3AA8()};
    }

    @Override // l1vhbl.GU39Hcg
    public void aXYSYCVY(JQAVH jqavh) {
        this.osx7Pl0E = jqavh;
    }

    public final long dUI84() {
        if (this.oZ7qYn) {
            return this.rjljd6i + this.uTIfLNK0;
        }
        if (this.ivfTYNl.zDWsfFRp() == -9223372036854775807L) {
            return 0L;
        }
        return this.uTIfLNK0;
    }

    @Override // l1vhbl.GU39Hcg
    public void eszJ2B0a(long j10, long j11) {
        if (j10 == 0) {
            this.dUI84 = 1;
            this.oZ7qYn = false;
        } else {
            this.dUI84 = 3;
        }
        this.zPJpxWz = 0;
    }

    @Override // l1vhbl.GU39Hcg
    public int ivfTYNl(HicDZW hicDZW, Jg4Z0Io9 jg4Z0Io9) {
        t3jmd7k.MY3jR.oZ7qYn(this.osx7Pl0E);
        while (true) {
            int i10 = this.dUI84;
            if (i10 != 1) {
                if (i10 == 2) {
                    q1ORKN(hicDZW);
                } else if (i10 != 3) {
                    if (i10 != 4) {
                        throw new IllegalStateException();
                    }
                    if (zPJpxWz(hicDZW)) {
                        return 0;
                    }
                } else if (!qLLw0g(hicDZW)) {
                    return -1;
                }
            } else if (!rjljd6i(hicDZW)) {
                return -1;
            }
        }
    }

    public final ZKBAd oZ7qYn(HicDZW hicDZW) {
        if (this.q1ORKN > this.zDWsfFRp.aXYSYCVY()) {
            ZKBAd zKBAd = this.zDWsfFRp;
            zKBAd.ydGaB1bU(new byte[Math.max(zKBAd.aXYSYCVY() * 2, this.q1ORKN)], 0);
        } else {
            this.zDWsfFRp.fIz14cTt(0);
        }
        this.zDWsfFRp.aNB31q(this.q1ORKN);
        hicDZW.readFully(this.zDWsfFRp.zDWsfFRp(), 0, this.q1ORKN);
        return this.zDWsfFRp;
    }

    @Override // l1vhbl.GU39Hcg
    public boolean osx7Pl0E(HicDZW hicDZW) {
        hicDZW.oZ7qYn(this.eszJ2B0a.zDWsfFRp(), 0, 3);
        this.eszJ2B0a.fIz14cTt(0);
        if (this.eszJ2B0a.z3luKc() != 4607062) {
            return false;
        }
        hicDZW.oZ7qYn(this.eszJ2B0a.zDWsfFRp(), 0, 2);
        this.eszJ2B0a.fIz14cTt(0);
        if ((this.eszJ2B0a.d3penA() & 250) != 0) {
            return false;
        }
        hicDZW.oZ7qYn(this.eszJ2B0a.zDWsfFRp(), 0, 4);
        this.eszJ2B0a.fIz14cTt(0);
        int iUYRSwDm = this.eszJ2B0a.uYRSwDm();
        hicDZW.zPJpxWz();
        hicDZW.q1ORKN(iUYRSwDm);
        hicDZW.oZ7qYn(this.eszJ2B0a.zDWsfFRp(), 0, 4);
        this.eszJ2B0a.fIz14cTt(0);
        return this.eszJ2B0a.uYRSwDm() == 0;
    }

    public final void q1ORKN(HicDZW hicDZW) {
        hicDZW.uTIfLNK0(this.zPJpxWz);
        this.zPJpxWz = 0;
        this.dUI84 = 3;
    }

    public final boolean qLLw0g(HicDZW hicDZW) {
        if (!hicDZW.ivfTYNl(this.eLbhX59K.zDWsfFRp(), 0, 11, true)) {
            return false;
        }
        this.eLbhX59K.fIz14cTt(0);
        this.qLLw0g = this.eLbhX59K.jdF33N();
        this.q1ORKN = this.eLbhX59K.z3luKc();
        this.uTIfLNK0 = this.eLbhX59K.z3luKc();
        this.uTIfLNK0 = (((long) (this.eLbhX59K.jdF33N() << 24)) | this.uTIfLNK0) * 1000;
        this.eLbhX59K.sVizei(3);
        this.dUI84 = 4;
        return true;
    }

    public final boolean rjljd6i(HicDZW hicDZW) {
        if (!hicDZW.ivfTYNl(this.aXYSYCVY.zDWsfFRp(), 0, 9, true)) {
            return false;
        }
        this.aXYSYCVY.fIz14cTt(0);
        this.aXYSYCVY.sVizei(4);
        int iJdF33N = this.aXYSYCVY.jdF33N();
        boolean z10 = (iJdF33N & 4) != 0;
        boolean z11 = (iJdF33N & 1) != 0;
        if (z10 && this.yxejkub == null) {
            this.yxejkub = new MY3jR(this.osx7Pl0E.rJCQt16(8, 1));
        }
        if (z11 && this.mTWLV == null) {
            this.mTWLV = new XbU7b(this.osx7Pl0E.rJCQt16(9, 2));
        }
        this.osx7Pl0E.uYRSwDm();
        this.zPJpxWz = this.aXYSYCVY.uYRSwDm() - 5;
        this.dUI84 = 2;
        return true;
    }

    public final void zDWsfFRp() {
        if (this.uYRSwDm) {
            return;
        }
        this.osx7Pl0E.osx7Pl0E(new XR9Xco.AAnYcst(-9223372036854775807L));
        this.uYRSwDm = true;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0087  */
    /* JADX WARN: Code duplicated, block: B:27:0x008b  */
    public final boolean zPJpxWz(HicDZW hicDZW) {
        boolean zEszJ2B0a;
        boolean z10;
        long j10;
        long jDUI84 = dUI84();
        int i10 = this.qLLw0g;
        if (i10 == 8 && this.yxejkub != null) {
            zDWsfFRp();
            zEszJ2B0a = this.yxejkub.eszJ2B0a(oZ7qYn(hicDZW), jDUI84);
        } else {
            if (i10 != 9 || this.mTWLV == null) {
                if (i10 != 18 || this.uYRSwDm) {
                    hicDZW.uTIfLNK0(this.q1ORKN);
                    zEszJ2B0a = false;
                    z10 = false;
                } else {
                    zEszJ2B0a = this.ivfTYNl.eszJ2B0a(oZ7qYn(hicDZW), jDUI84);
                    long jZDWsfFRp = this.ivfTYNl.zDWsfFRp();
                    if (jZDWsfFRp != -9223372036854775807L) {
                        this.osx7Pl0E.osx7Pl0E(new JmXmcSi(this.ivfTYNl.ivfTYNl(), this.ivfTYNl.osx7Pl0E(), jZDWsfFRp));
                        this.uYRSwDm = true;
                    }
                }
                if (!this.oZ7qYn && zEszJ2B0a) {
                    this.oZ7qYn = true;
                    if (this.ivfTYNl.zDWsfFRp() == -9223372036854775807L) {
                        j10 = -this.uTIfLNK0;
                    } else {
                        j10 = 0;
                    }
                    this.rjljd6i = j10;
                }
                this.zPJpxWz = 4;
                this.dUI84 = 2;
                return z10;
            }
            zDWsfFRp();
            zEszJ2B0a = this.mTWLV.eszJ2B0a(oZ7qYn(hicDZW), jDUI84);
        }
        z10 = true;
        if (!this.oZ7qYn) {
            this.oZ7qYn = true;
            if (this.ivfTYNl.zDWsfFRp() == -9223372036854775807L) {
                j10 = -this.uTIfLNK0;
            } else {
                j10 = 0;
            }
            this.rjljd6i = j10;
        }
        this.zPJpxWz = 4;
        this.dUI84 = 2;
        return z10;
    }

    @Override // l1vhbl.GU39Hcg
    public void release() {
    }
}
