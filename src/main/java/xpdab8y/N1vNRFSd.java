package xpdab8y;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class N1vNRFSd implements l1vhbl.GU39Hcg {
    public static final l1vhbl.VVpVRy zDWsfFRp = new l1vhbl.VVpVRy() { // from class: xpdab8y.LNd998w
        @Override // l1vhbl.VVpVRy
        public final l1vhbl.GU39Hcg[] aXYSYCVY() {
            return N1vNRFSd.eLbhX59K();
        }
    };
    public boolean eLbhX59K;
    public final XbU7b eszJ2B0a = new XbU7b();
    public final t3jmd7k.ZKBAd aXYSYCVY = new t3jmd7k.ZKBAd(p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE);

    public static /* synthetic */ l1vhbl.GU39Hcg[] eLbhX59K() {
        return new l1vhbl.GU39Hcg[]{new N1vNRFSd()};
    }

    @Override // l1vhbl.GU39Hcg
    public void aXYSYCVY(l1vhbl.JQAVH jqavh) {
        this.eszJ2B0a.ivfTYNl(jqavh, new AfGFIA.LNd998w(0, 1));
        jqavh.uYRSwDm();
        jqavh.osx7Pl0E(new l1vhbl.XR9Xco.AAnYcst(-9223372036854775807L));
    }

    @Override // l1vhbl.GU39Hcg
    public void eszJ2B0a(long j10, long j11) {
        this.eLbhX59K = false;
        this.eszJ2B0a.eLbhX59K();
    }

    @Override // l1vhbl.GU39Hcg
    public int ivfTYNl(l1vhbl.HicDZW hicDZW, l1vhbl.Jg4Z0Io9 jg4Z0Io9) {
        int i10 = hicDZW.read(this.aXYSYCVY.zDWsfFRp(), 0, p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE);
        if (i10 == -1) {
            return -1;
        }
        this.aXYSYCVY.fIz14cTt(0);
        this.aXYSYCVY.aNB31q(i10);
        if (!this.eLbhX59K) {
            this.eszJ2B0a.osx7Pl0E(0L, 4);
            this.eLbhX59K = true;
        }
        this.eszJ2B0a.eszJ2B0a(this.aXYSYCVY);
        return 0;
    }

    @Override // l1vhbl.GU39Hcg
    public boolean osx7Pl0E(l1vhbl.HicDZW hicDZW) {
        t3jmd7k.ZKBAd zKBAd = new t3jmd7k.ZKBAd(10);
        int i10 = 0;
        while (true) {
            hicDZW.oZ7qYn(zKBAd.zDWsfFRp(), 0, 10);
            zKBAd.fIz14cTt(0);
            if (zKBAd.z3luKc() != 4801587) {
                break;
            }
            zKBAd.sVizei(3);
            int iWtGiK9b = zKBAd.wtGiK9b();
            i10 += iWtGiK9b + 10;
            hicDZW.q1ORKN(iWtGiK9b);
        }
        hicDZW.zPJpxWz();
        hicDZW.q1ORKN(i10);
        int i11 = 0;
        int i12 = i10;
        while (true) {
            hicDZW.oZ7qYn(zKBAd.zDWsfFRp(), 0, 7);
            zKBAd.fIz14cTt(0);
            int iD3penA = zKBAd.d3penA();
            if (iD3penA == 44096 || iD3penA == 44097) {
                i11++;
                if (i11 >= 4) {
                    return true;
                }
                int iIvfTYNl = q57uv07c.RFQ3AA8.ivfTYNl(zKBAd.zDWsfFRp(), iD3penA);
                if (iIvfTYNl == -1) {
                    return false;
                }
                hicDZW.q1ORKN(iIvfTYNl - 7);
            } else {
                hicDZW.zPJpxWz();
                i12++;
                if (i12 - i10 >= 8192) {
                    return false;
                }
                hicDZW.q1ORKN(i12);
                i11 = 0;
            }
        }
    }

    @Override // l1vhbl.GU39Hcg
    public void release() {
    }
}
