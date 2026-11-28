package w29v20;

import com.google.android.exoplayer2.IGWlX;
import com.google.android.exoplayer2.metadata.Metadata;
import l1vhbl.GU39Hcg;
import l1vhbl.Gyx10a;
import l1vhbl.HicDZW;
import l1vhbl.JQAVH;
import l1vhbl.Jg4Z0Io9;
import l1vhbl.LksRT6;
import l1vhbl.SFMiYa;
import l1vhbl.U080F;
import l1vhbl.VI3TfJlk;
import l1vhbl.VVpVRy;
import l1vhbl.XR9Xco;
import t3jmd7k.YcaGN;
import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w implements GU39Hcg {
    public static final VVpVRy yxejkub = new VVpVRy() { // from class: w29v20.RFQ3AA8
        @Override // l1vhbl.VVpVRy
        public final GU39Hcg[] aXYSYCVY() {
            return LNd998w.eLbhX59K();
        }
    };
    public final ZKBAd aXYSYCVY;
    public int dUI84;
    public final boolean eLbhX59K;
    public final byte[] eszJ2B0a;
    public JQAVH ivfTYNl;
    public Metadata oZ7qYn;
    public LksRT6 osx7Pl0E;
    public AAnYcst q1ORKN;
    public int qLLw0g;
    public Gyx10a rjljd6i;
    public int uTIfLNK0;
    public long uYRSwDm;
    public final SFMiYa.MY3jR zDWsfFRp;
    public int zPJpxWz;

    public LNd998w() {
        this(0);
    }

    public static /* synthetic */ GU39Hcg[] eLbhX59K() {
        return new GU39Hcg[]{new LNd998w()};
    }

    @Override // l1vhbl.GU39Hcg
    public void aXYSYCVY(JQAVH jqavh) {
        this.ivfTYNl = jqavh;
        this.osx7Pl0E = jqavh.rJCQt16(0, 1);
        jqavh.uYRSwDm();
    }

    public final void dUI84(HicDZW hicDZW) {
        this.qLLw0g = U080F.aXYSYCVY(hicDZW);
        ((JQAVH) YcaGN.zPJpxWz(this.ivfTYNl)).osx7Pl0E(oZ7qYn(hicDZW.getPosition(), hicDZW.getLength()));
        this.dUI84 = 5;
    }

    @Override // l1vhbl.GU39Hcg
    public void eszJ2B0a(long j10, long j11) {
        if (j10 == 0) {
            this.dUI84 = 0;
        } else {
            AAnYcst aAnYcst = this.q1ORKN;
            if (aAnYcst != null) {
                aAnYcst.oZ7qYn(j11);
            }
        }
        this.uYRSwDm = j11 != 0 ? -1L : 0L;
        this.uTIfLNK0 = 0;
        this.aXYSYCVY.myMyVU(0);
    }

    @Override // l1vhbl.GU39Hcg
    public int ivfTYNl(HicDZW hicDZW, Jg4Z0Io9 jg4Z0Io9) throws IGWlX {
        int i10 = this.dUI84;
        if (i10 == 0) {
            q1ORKN(hicDZW);
            return 0;
        }
        if (i10 == 1) {
            rjljd6i(hicDZW);
            return 0;
        }
        if (i10 == 2) {
            uYRSwDm(hicDZW);
            return 0;
        }
        if (i10 == 3) {
            uTIfLNK0(hicDZW);
            return 0;
        }
        if (i10 == 4) {
            dUI84(hicDZW);
            return 0;
        }
        if (i10 == 5) {
            return qLLw0g(hicDZW, jg4Z0Io9);
        }
        throw new IllegalStateException();
    }

    public final XR9Xco oZ7qYn(long j10, long j11) {
        t3jmd7k.MY3jR.ivfTYNl(this.rjljd6i);
        Gyx10a gyx10a = this.rjljd6i;
        if (gyx10a.qLLw0g != null) {
            return new VI3TfJlk(gyx10a, j10);
        }
        if (j11 == -1 || gyx10a.zPJpxWz <= 0) {
            return new XR9Xco.AAnYcst(gyx10a.osx7Pl0E());
        }
        AAnYcst aAnYcst = new AAnYcst(gyx10a, this.qLLw0g, j10, j11);
        this.q1ORKN = aAnYcst;
        return aAnYcst.aXYSYCVY();
    }

    @Override // l1vhbl.GU39Hcg
    public boolean osx7Pl0E(HicDZW hicDZW) throws Throwable {
        U080F.eLbhX59K(hicDZW, false);
        return U080F.eszJ2B0a(hicDZW);
    }

    public final void q1ORKN(HicDZW hicDZW) {
        this.oZ7qYn = U080F.zDWsfFRp(hicDZW, !this.eLbhX59K);
        this.dUI84 = 1;
    }

    public final int qLLw0g(HicDZW hicDZW, Jg4Z0Io9 jg4Z0Io9) {
        boolean z10;
        t3jmd7k.MY3jR.ivfTYNl(this.osx7Pl0E);
        t3jmd7k.MY3jR.ivfTYNl(this.rjljd6i);
        AAnYcst aAnYcst = this.q1ORKN;
        if (aAnYcst != null && aAnYcst.zDWsfFRp()) {
            return this.q1ORKN.eLbhX59K(hicDZW, jg4Z0Io9);
        }
        if (this.uYRSwDm == -1) {
            this.uYRSwDm = SFMiYa.rjljd6i(hicDZW, this.rjljd6i);
            return 0;
        }
        int iOsx7Pl0E = this.aXYSYCVY.osx7Pl0E();
        if (iOsx7Pl0E < 32768) {
            int i10 = hicDZW.read(this.aXYSYCVY.zDWsfFRp(), iOsx7Pl0E, p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE - iOsx7Pl0E);
            z10 = i10 == -1;
            if (!z10) {
                this.aXYSYCVY.aNB31q(iOsx7Pl0E + i10);
            } else if (this.aXYSYCVY.eszJ2B0a() == 0) {
                zPJpxWz();
                return -1;
            }
        } else {
            z10 = false;
        }
        int iIvfTYNl = this.aXYSYCVY.ivfTYNl();
        int i11 = this.uTIfLNK0;
        int i12 = this.zPJpxWz;
        if (i11 < i12) {
            ZKBAd zKBAd = this.aXYSYCVY;
            zKBAd.sVizei(Math.min(i12 - i11, zKBAd.eszJ2B0a()));
        }
        long jZDWsfFRp = zDWsfFRp(this.aXYSYCVY, z10);
        int iIvfTYNl2 = this.aXYSYCVY.ivfTYNl() - iIvfTYNl;
        this.aXYSYCVY.fIz14cTt(iIvfTYNl);
        this.osx7Pl0E.eLbhX59K(this.aXYSYCVY, iIvfTYNl2);
        this.uTIfLNK0 += iIvfTYNl2;
        if (jZDWsfFRp != -1) {
            zPJpxWz();
            this.uTIfLNK0 = 0;
            this.uYRSwDm = jZDWsfFRp;
        }
        if (this.aXYSYCVY.eszJ2B0a() < 16) {
            int iEszJ2B0a = this.aXYSYCVY.eszJ2B0a();
            System.arraycopy(this.aXYSYCVY.zDWsfFRp(), this.aXYSYCVY.ivfTYNl(), this.aXYSYCVY.zDWsfFRp(), 0, iEszJ2B0a);
            this.aXYSYCVY.fIz14cTt(0);
            this.aXYSYCVY.aNB31q(iEszJ2B0a);
        }
        return 0;
    }

    public final void rjljd6i(HicDZW hicDZW) {
        byte[] bArr = this.eszJ2B0a;
        hicDZW.oZ7qYn(bArr, 0, bArr.length);
        hicDZW.zPJpxWz();
        this.dUI84 = 2;
    }

    public final void uTIfLNK0(HicDZW hicDZW) {
        U080F.MY3jR mY3jR = new U080F.MY3jR(this.rjljd6i);
        boolean zIvfTYNl = false;
        while (!zIvfTYNl) {
            zIvfTYNl = U080F.ivfTYNl(hicDZW, mY3jR);
            this.rjljd6i = (Gyx10a) YcaGN.zPJpxWz(mY3jR.eszJ2B0a);
        }
        t3jmd7k.MY3jR.ivfTYNl(this.rjljd6i);
        this.zPJpxWz = Math.max(this.rjljd6i.eLbhX59K, 6);
        ((LksRT6) YcaGN.zPJpxWz(this.osx7Pl0E)).aXYSYCVY(this.rjljd6i.dUI84(this.eszJ2B0a, this.oZ7qYn));
        this.dUI84 = 4;
    }

    public final void uYRSwDm(HicDZW hicDZW) throws IGWlX {
        U080F.rjljd6i(hicDZW);
        this.dUI84 = 3;
    }

    public final long zDWsfFRp(ZKBAd zKBAd, boolean z10) {
        boolean zZDWsfFRp;
        t3jmd7k.MY3jR.ivfTYNl(this.rjljd6i);
        int iIvfTYNl = zKBAd.ivfTYNl();
        while (iIvfTYNl <= zKBAd.osx7Pl0E() - 16) {
            zKBAd.fIz14cTt(iIvfTYNl);
            if (SFMiYa.zDWsfFRp(zKBAd, this.rjljd6i, this.qLLw0g, this.zDWsfFRp)) {
                zKBAd.fIz14cTt(iIvfTYNl);
                return this.zDWsfFRp.eszJ2B0a;
            }
            iIvfTYNl++;
        }
        if (!z10) {
            zKBAd.fIz14cTt(iIvfTYNl);
            return -1L;
        }
        while (iIvfTYNl <= zKBAd.osx7Pl0E() - this.zPJpxWz) {
            zKBAd.fIz14cTt(iIvfTYNl);
            try {
                zZDWsfFRp = SFMiYa.zDWsfFRp(zKBAd, this.rjljd6i, this.qLLw0g, this.zDWsfFRp);
            } catch (IndexOutOfBoundsException unused) {
                zZDWsfFRp = false;
            }
            if (zKBAd.ivfTYNl() <= zKBAd.osx7Pl0E() ? zZDWsfFRp : false) {
                zKBAd.fIz14cTt(iIvfTYNl);
                return this.zDWsfFRp.eszJ2B0a;
            }
            iIvfTYNl++;
        }
        zKBAd.fIz14cTt(zKBAd.osx7Pl0E());
        return -1L;
    }

    public final void zPJpxWz() {
        ((LksRT6) YcaGN.zPJpxWz(this.osx7Pl0E)).osx7Pl0E((this.uYRSwDm * 1000000) / ((long) ((Gyx10a) YcaGN.zPJpxWz(this.rjljd6i)).ivfTYNl), 1, this.uTIfLNK0, 0, null);
    }

    public LNd998w(int i10) {
        this.eszJ2B0a = new byte[42];
        this.aXYSYCVY = new ZKBAd(new byte[p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE], 0);
        this.eLbhX59K = (i10 & 1) != 0;
        this.zDWsfFRp = new SFMiYa.MY3jR();
        this.dUI84 = 0;
    }

    @Override // l1vhbl.GU39Hcg
    public void release() {
    }
}
