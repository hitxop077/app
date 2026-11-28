package byve9e8;

import com.google.android.exoplayer2.IGWlX;
import l1vhbl.Jg4Z0Io9;
import l1vhbl.LksRT6;
import l1vhbl.VVpVRy;
import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class LNd998w implements l1vhbl.GU39Hcg {
    public static final VVpVRy zDWsfFRp = new VVpVRy() { // from class: byve9e8.RFQ3AA8
        @Override // l1vhbl.VVpVRy
        public final l1vhbl.GU39Hcg[] aXYSYCVY() {
            return LNd998w.eLbhX59K();
        }
    };
    public HicDZW aXYSYCVY;
    public boolean eLbhX59K;
    public l1vhbl.JQAVH eszJ2B0a;

    public static /* synthetic */ l1vhbl.GU39Hcg[] eLbhX59K() {
        return new l1vhbl.GU39Hcg[]{new LNd998w()};
    }

    public static ZKBAd zDWsfFRp(ZKBAd zKBAd) {
        zKBAd.fIz14cTt(0);
        return zKBAd;
    }

    @Override // l1vhbl.GU39Hcg
    public void aXYSYCVY(l1vhbl.JQAVH jqavh) {
        this.eszJ2B0a = jqavh;
    }

    public final boolean dUI84(l1vhbl.HicDZW hicDZW) {
        XbU7b xbU7b = new XbU7b();
        if (xbU7b.eszJ2B0a(hicDZW, true) && (xbU7b.aXYSYCVY & 2) == 2) {
            int iMin = Math.min(xbU7b.rjljd6i, 8);
            ZKBAd zKBAd = new ZKBAd(iMin);
            hicDZW.oZ7qYn(zKBAd.zDWsfFRp(), 0, iMin);
            if (AAnYcst.mTWLV(zDWsfFRp(zKBAd))) {
                this.aXYSYCVY = new AAnYcst();
            } else if (JQAVH.jAM6dcNA(zDWsfFRp(zKBAd))) {
                this.aXYSYCVY = new JQAVH();
            } else if (GU39Hcg.mTWLV(zDWsfFRp(zKBAd))) {
                this.aXYSYCVY = new GU39Hcg();
            }
            return true;
        }
        return false;
    }

    @Override // l1vhbl.GU39Hcg
    public void eszJ2B0a(long j10, long j11) {
        HicDZW hicDZW = this.aXYSYCVY;
        if (hicDZW != null) {
            hicDZW.uTIfLNK0(j10, j11);
        }
    }

    @Override // l1vhbl.GU39Hcg
    public int ivfTYNl(l1vhbl.HicDZW hicDZW, Jg4Z0Io9 jg4Z0Io9) throws IGWlX {
        t3jmd7k.MY3jR.oZ7qYn(this.eszJ2B0a);
        if (this.aXYSYCVY == null) {
            if (!dUI84(hicDZW)) {
                throw IGWlX.createForMalformedContainer("Failed to determine bitstream type", null);
            }
            hicDZW.zPJpxWz();
        }
        if (!this.eLbhX59K) {
            LksRT6 lksRT6RJCQt16 = this.eszJ2B0a.rJCQt16(0, 1);
            this.eszJ2B0a.uYRSwDm();
            this.aXYSYCVY.zDWsfFRp(this.eszJ2B0a, lksRT6RJCQt16);
            this.eLbhX59K = true;
        }
        return this.aXYSYCVY.dUI84(hicDZW, jg4Z0Io9);
    }

    @Override // l1vhbl.GU39Hcg
    public boolean osx7Pl0E(l1vhbl.HicDZW hicDZW) {
        try {
            return dUI84(hicDZW);
        } catch (IGWlX unused) {
            return false;
        }
    }

    @Override // l1vhbl.GU39Hcg
    public void release() {
    }
}
