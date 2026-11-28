package xpdab8y;

import com.google.android.exoplayer2.IGWlX;
import java.io.EOFException;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GU39Hcg implements l1vhbl.GU39Hcg {
    public static final l1vhbl.VVpVRy uTIfLNK0 = new l1vhbl.VVpVRy() { // from class: xpdab8y.W7Cnq5
        @Override // l1vhbl.VVpVRy
        public final l1vhbl.GU39Hcg[] aXYSYCVY() {
            return GU39Hcg.eLbhX59K();
        }
    };
    public final HicDZW aXYSYCVY;
    public long dUI84;
    public final t3jmd7k.ZKBAd eLbhX59K;
    public final int eszJ2B0a;
    public final t3jmd7k.GMtmhHQ ivfTYNl;
    public long oZ7qYn;
    public l1vhbl.JQAVH osx7Pl0E;
    public boolean q1ORKN;
    public boolean qLLw0g;
    public int rjljd6i;
    public final t3jmd7k.ZKBAd zDWsfFRp;
    public boolean zPJpxWz;

    public GU39Hcg() {
        this(0);
    }

    private static int dUI84(int i10, long j10) {
        return (int) ((((long) (i10 * 8)) * 1000000) / j10);
    }

    public static /* synthetic */ l1vhbl.GU39Hcg[] eLbhX59K() {
        return new l1vhbl.GU39Hcg[]{new GU39Hcg()};
    }

    private l1vhbl.XR9Xco oZ7qYn(long j10, boolean z10) {
        return new l1vhbl.LNd998w(j10, this.oZ7qYn, dUI84(this.rjljd6i, this.aXYSYCVY.qLLw0g()), this.rjljd6i, z10);
    }

    @Override // l1vhbl.GU39Hcg
    public void aXYSYCVY(l1vhbl.JQAVH jqavh) {
        this.osx7Pl0E = jqavh;
        this.aXYSYCVY.ivfTYNl(jqavh, new AfGFIA.LNd998w(0, 1));
        jqavh.uYRSwDm();
    }

    @Override // l1vhbl.GU39Hcg
    public void eszJ2B0a(long j10, long j11) {
        this.qLLw0g = false;
        this.aXYSYCVY.eLbhX59K();
        this.dUI84 = j11;
    }

    @Override // l1vhbl.GU39Hcg
    public int ivfTYNl(l1vhbl.HicDZW hicDZW, l1vhbl.Jg4Z0Io9 jg4Z0Io9) throws IGWlX {
        t3jmd7k.MY3jR.oZ7qYn(this.osx7Pl0E);
        long length = hicDZW.getLength();
        int i10 = this.eszJ2B0a;
        if ((i10 & 2) != 0 || ((i10 & 1) != 0 && length != -1)) {
            zDWsfFRp(hicDZW);
        }
        int i11 = hicDZW.read(this.eLbhX59K.zDWsfFRp(), 0, EmiUtil.EMI_PLAN_REQUEST_CODE);
        boolean z10 = i11 == -1;
        rjljd6i(length, z10);
        if (z10) {
            return -1;
        }
        this.eLbhX59K.fIz14cTt(0);
        this.eLbhX59K.aNB31q(i11);
        if (!this.qLLw0g) {
            this.aXYSYCVY.osx7Pl0E(this.dUI84, 4);
            this.qLLw0g = true;
        }
        this.aXYSYCVY.eszJ2B0a(this.eLbhX59K);
        return 0;
    }

    @Override // l1vhbl.GU39Hcg
    public boolean osx7Pl0E(l1vhbl.HicDZW hicDZW) {
        int iZPJpxWz = zPJpxWz(hicDZW);
        int i10 = iZPJpxWz;
        int i11 = 0;
        int i12 = 0;
        do {
            hicDZW.oZ7qYn(this.zDWsfFRp.zDWsfFRp(), 0, 2);
            this.zDWsfFRp.fIz14cTt(0);
            if (HicDZW.uTIfLNK0(this.zDWsfFRp.d3penA())) {
                i11++;
                if (i11 >= 4 && i12 > 188) {
                    return true;
                }
                hicDZW.oZ7qYn(this.zDWsfFRp.zDWsfFRp(), 0, 4);
                this.ivfTYNl.mTWLV(14);
                int iOZ7qYn = this.ivfTYNl.oZ7qYn(13);
                if (iOZ7qYn <= 6) {
                    i10++;
                    hicDZW.zPJpxWz();
                    hicDZW.q1ORKN(i10);
                } else {
                    hicDZW.q1ORKN(iOZ7qYn - 6);
                    i12 += iOZ7qYn;
                }
            } else {
                i10++;
                hicDZW.zPJpxWz();
                hicDZW.q1ORKN(i10);
            }
            i11 = 0;
            i12 = 0;
        } while (i10 - iZPJpxWz < 8192);
        return false;
    }

    public final void rjljd6i(long j10, boolean z10) {
        if (this.q1ORKN) {
            return;
        }
        boolean z11 = (this.eszJ2B0a & 1) != 0 && this.rjljd6i > 0;
        if (z11 && this.aXYSYCVY.qLLw0g() == -9223372036854775807L && !z10) {
            return;
        }
        if (!z11 || this.aXYSYCVY.qLLw0g() == -9223372036854775807L) {
            this.osx7Pl0E.osx7Pl0E(new l1vhbl.XR9Xco.AAnYcst(-9223372036854775807L));
        } else {
            this.osx7Pl0E.osx7Pl0E(oZ7qYn(j10, (this.eszJ2B0a & 2) != 0));
        }
        this.q1ORKN = true;
    }

    public final void zDWsfFRp(l1vhbl.HicDZW hicDZW) throws IGWlX {
        if (this.zPJpxWz) {
            return;
        }
        this.rjljd6i = -1;
        hicDZW.zPJpxWz();
        long j10 = 0;
        if (hicDZW.getPosition() == 0) {
            zPJpxWz(hicDZW);
        }
        int i10 = 0;
        int i11 = 0;
        while (true) {
            try {
                if (hicDZW.rjljd6i(this.zDWsfFRp.zDWsfFRp(), 0, 2, true)) {
                    this.zDWsfFRp.fIz14cTt(0);
                    if (!HicDZW.uTIfLNK0(this.zDWsfFRp.d3penA())) {
                        break;
                    }
                    if (hicDZW.rjljd6i(this.zDWsfFRp.zDWsfFRp(), 0, 4, true)) {
                        this.ivfTYNl.mTWLV(14);
                        int iOZ7qYn = this.ivfTYNl.oZ7qYn(13);
                        if (iOZ7qYn <= 6) {
                            this.zPJpxWz = true;
                            throw IGWlX.createForMalformedContainer("Malformed ADTS stream", null);
                        }
                        j10 += (long) iOZ7qYn;
                        i11++;
                        if (i11 != 1000 && hicDZW.uYRSwDm(iOZ7qYn - 6, true)) {
                        }
                    }
                }
            } catch (EOFException unused) {
            }
            i10 = i11;
            break;
        }
        hicDZW.zPJpxWz();
        if (i10 > 0) {
            this.rjljd6i = (int) (j10 / ((long) i10));
        } else {
            this.rjljd6i = -1;
        }
        this.zPJpxWz = true;
    }

    public final int zPJpxWz(l1vhbl.HicDZW hicDZW) {
        int i10 = 0;
        while (true) {
            hicDZW.oZ7qYn(this.zDWsfFRp.zDWsfFRp(), 0, 10);
            this.zDWsfFRp.fIz14cTt(0);
            if (this.zDWsfFRp.z3luKc() != 4801587) {
                break;
            }
            this.zDWsfFRp.sVizei(3);
            int iWtGiK9b = this.zDWsfFRp.wtGiK9b();
            i10 += iWtGiK9b + 10;
            hicDZW.q1ORKN(iWtGiK9b);
        }
        hicDZW.zPJpxWz();
        hicDZW.q1ORKN(i10);
        if (this.oZ7qYn == -1) {
            this.oZ7qYn = i10;
        }
        return i10;
    }

    public GU39Hcg(int i10) {
        this.eszJ2B0a = (i10 & 2) != 0 ? i10 | 1 : i10;
        this.aXYSYCVY = new HicDZW(true);
        this.eLbhX59K = new t3jmd7k.ZKBAd(EmiUtil.EMI_PLAN_REQUEST_CODE);
        this.rjljd6i = -1;
        this.oZ7qYn = -1L;
        t3jmd7k.ZKBAd zKBAd = new t3jmd7k.ZKBAd(10);
        this.zDWsfFRp = zKBAd;
        this.ivfTYNl = new t3jmd7k.GMtmhHQ(zKBAd.zDWsfFRp());
    }

    @Override // l1vhbl.GU39Hcg
    public void release() {
    }
}
