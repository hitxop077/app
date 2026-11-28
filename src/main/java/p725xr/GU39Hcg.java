package p725xr;

import java.math.BigInteger;
import p211gr.AliKj1I;
import p211gr.FjjWA4N;
import p211gr.Jg4Z0Io9;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.VI3TfJlk;
import p211gr.W7Cnq5;
import p211gr.XbU7b;
import p638us.HicDZW;
import p638us.N1vNRFSd;
import p638us.RFQ3AA8;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class GU39Hcg extends O5Z56VT6 implements SFMiYa {
    public static final BigInteger vskcqLTQ = BigInteger.valueOf(1);
    public byte[] fdmP9GD;
    public JQAVH gmzPK;
    public Bv3FS njNibPNp;
    public N1vNRFSd vo5p9AUA;
    public BigInteger xINpNt2d;
    public BigInteger zYD7SXW6;

    public GU39Hcg(AliKj1I aliKj1I) {
        if (!(aliKj1I.ceTXybVl(0) instanceof VI3TfJlk) || !((VI3TfJlk) aliKj1I.ceTXybVl(0)).d3penA(1)) {
            throw new IllegalArgumentException("bad version in X9ECParameters");
        }
        this.zYD7SXW6 = ((VI3TfJlk) aliKj1I.ceTXybVl(4)).ceTXybVl();
        if (aliKj1I.size() == 6) {
            this.xINpNt2d = ((VI3TfJlk) aliKj1I.ceTXybVl(5)).ceTXybVl();
        }
        W7Cnq5 w7Cnq5 = new W7Cnq5(Bv3FS.ivfTYNl(aliKj1I.ceTXybVl(1)), this.zYD7SXW6, this.xINpNt2d, AliKj1I.egsKh(aliKj1I.ceTXybVl(2)));
        this.vo5p9AUA = w7Cnq5.zDWsfFRp();
        XbU7b xbU7bCeTXybVl = aliKj1I.ceTXybVl(3);
        if (xbU7bCeTXybVl instanceof JQAVH) {
            this.gmzPK = (JQAVH) xbU7bCeTXybVl;
        } else {
            this.gmzPK = new JQAVH(this.vo5p9AUA, (Jg4Z0Io9) xbU7bCeTXybVl);
        }
        this.fdmP9GD = w7Cnq5.ivfTYNl();
    }

    public static GU39Hcg qLLw0g(Object obj) {
        if (obj instanceof GU39Hcg) {
            return (GU39Hcg) obj;
        }
        if (obj != null) {
            return new GU39Hcg(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public BigInteger dUI84() {
        return this.xINpNt2d;
    }

    public HicDZW ivfTYNl() {
        return this.gmzPK.zDWsfFRp();
    }

    public BigInteger q1ORKN() {
        return this.zYD7SXW6;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(6);
        w7Cnq5.eszJ2B0a(new VI3TfJlk(vskcqLTQ));
        w7Cnq5.eszJ2B0a(this.njNibPNp);
        w7Cnq5.eszJ2B0a(new W7Cnq5(this.vo5p9AUA, this.fdmP9GD));
        w7Cnq5.eszJ2B0a(this.gmzPK);
        w7Cnq5.eszJ2B0a(new VI3TfJlk(this.zYD7SXW6));
        if (this.xINpNt2d != null) {
            w7Cnq5.eszJ2B0a(new VI3TfJlk(this.xINpNt2d));
        }
        return new FjjWA4N(w7Cnq5);
    }

    public byte[] yxejkub() {
        return MY3jR.oZ7qYn(this.fdmP9GD);
    }

    public N1vNRFSd zDWsfFRp() {
        return this.vo5p9AUA;
    }

    public GU39Hcg(N1vNRFSd n1vNRFSd, JQAVH jqavh, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        Bv3FS bv3FS;
        this.vo5p9AUA = n1vNRFSd;
        this.gmzPK = jqavh;
        this.zYD7SXW6 = bigInteger;
        this.xINpNt2d = bigInteger2;
        this.fdmP9GD = MY3jR.oZ7qYn(bArr);
        if (RFQ3AA8.uYRSwDm(n1vNRFSd)) {
            bv3FS = new Bv3FS(n1vNRFSd.oyaOvpOs().aXYSYCVY());
        } else {
            if (!RFQ3AA8.q1ORKN(n1vNRFSd)) {
                throw new IllegalArgumentException("'curve' is of an unsupported type");
            }
            int[] iArrEszJ2B0a = ((Bs.XbU7b) n1vNRFSd.oyaOvpOs()).eLbhX59K().eszJ2B0a();
            if (iArrEszJ2B0a.length == 3) {
                bv3FS = new Bv3FS(iArrEszJ2B0a[2], iArrEszJ2B0a[1]);
            } else {
                if (iArrEszJ2B0a.length != 5) {
                    throw new IllegalArgumentException("Only trinomial and pentomial curves are supported");
                }
                bv3FS = new Bv3FS(iArrEszJ2B0a[4], iArrEszJ2B0a[1], iArrEszJ2B0a[2], iArrEszJ2B0a[3]);
            }
        }
        this.njNibPNp = bv3FS;
    }
}
