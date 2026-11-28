package muq3905x;

import android.net.Uri;
import java.io.EOFException;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 implements RNKsLmd {
    public l1vhbl.GU39Hcg aXYSYCVY;
    public l1vhbl.HicDZW eLbhX59K;
    public final l1vhbl.VVpVRy eszJ2B0a;

    public RFQ3AA8(l1vhbl.VVpVRy vVpVRy) {
        this.eszJ2B0a = vVpVRy;
    }

    @Override // muq3905x.RNKsLmd
    public int aXYSYCVY(l1vhbl.Jg4Z0Io9 jg4Z0Io9) {
        return ((l1vhbl.GU39Hcg) t3jmd7k.MY3jR.ivfTYNl(this.aXYSYCVY)).ivfTYNl((l1vhbl.HicDZW) t3jmd7k.MY3jR.ivfTYNl(this.eLbhX59K), jg4Z0Io9);
    }

    @Override // muq3905x.RNKsLmd
    public long eLbhX59K() {
        l1vhbl.HicDZW hicDZW = this.eLbhX59K;
        if (hicDZW != null) {
            return hicDZW.getPosition();
        }
        return -1L;
    }

    @Override // muq3905x.RNKsLmd
    public void eszJ2B0a(long j10, long j11) {
        ((l1vhbl.GU39Hcg) t3jmd7k.MY3jR.ivfTYNl(this.aXYSYCVY)).eszJ2B0a(j10, j11);
    }

    @Override // muq3905x.RNKsLmd
    public void ivfTYNl() {
        l1vhbl.GU39Hcg gU39Hcg = this.aXYSYCVY;
        if (gU39Hcg instanceof j5fm6f.XbU7b) {
            ((j5fm6f.XbU7b) gU39Hcg).zPJpxWz();
        }
    }

    @Override // muq3905x.RNKsLmd
    public void release() {
        l1vhbl.GU39Hcg gU39Hcg = this.aXYSYCVY;
        if (gU39Hcg != null) {
            gU39Hcg.release();
            this.aXYSYCVY = null;
        }
        this.eLbhX59K = null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0046  */
    @Override // muq3905x.RNKsLmd
    public void zDWsfFRp(ay2txtgj.Bv3FS bv3FS, Uri uri, Map map, long j10, long j11, l1vhbl.JQAVH jqavh) throws TPlO3 {
        l1vhbl.N1vNRFSd n1vNRFSd = new l1vhbl.N1vNRFSd(bv3FS, j10, j11);
        this.eLbhX59K = n1vNRFSd;
        if (this.aXYSYCVY != null) {
            return;
        }
        l1vhbl.GU39Hcg[] gU39HcgArrEszJ2B0a = this.eszJ2B0a.eszJ2B0a(uri, map);
        if (gU39HcgArrEszJ2B0a.length == 1) {
            this.aXYSYCVY = gU39HcgArrEszJ2B0a[0];
        } else {
            for (l1vhbl.GU39Hcg gU39Hcg : gU39HcgArrEszJ2B0a) {
                try {
                    if (gU39Hcg.osx7Pl0E(n1vNRFSd)) {
                        this.aXYSYCVY = gU39Hcg;
                        t3jmd7k.MY3jR.osx7Pl0E(true);
                        n1vNRFSd.zPJpxWz();
                        break;
                    } else {
                        boolean z10 = this.aXYSYCVY != null || n1vNRFSd.getPosition() == j10;
                        t3jmd7k.MY3jR.osx7Pl0E(z10);
                        n1vNRFSd.zPJpxWz();
                    }
                } catch (EOFException unused) {
                    if (this.aXYSYCVY != null || n1vNRFSd.getPosition() == j10) {
                    }
                } catch (Throwable th2) {
                    t3jmd7k.MY3jR.osx7Pl0E(this.aXYSYCVY != null || n1vNRFSd.getPosition() == j10);
                    n1vNRFSd.zPJpxWz();
                    throw th2;
                }
                t3jmd7k.MY3jR.osx7Pl0E(z10);
                n1vNRFSd.zPJpxWz();
            }
            if (this.aXYSYCVY == null) {
                String strZ3luKc = t3jmd7k.YcaGN.z3luKc(gU39HcgArrEszJ2B0a);
                StringBuilder sb2 = new StringBuilder(String.valueOf(strZ3luKc).length() + 58);
                sb2.append("None of the available extractors (");
                sb2.append(strZ3luKc);
                sb2.append(") could read the stream.");
                throw new TPlO3(sb2.toString(), (Uri) t3jmd7k.MY3jR.ivfTYNl(uri));
            }
        }
        this.aXYSYCVY.aXYSYCVY(jqavh);
    }
}
