package p486pr;

import java.util.Enumeration;
import p211gr.AfGFIA;
import p211gr.AliKj1I;
import p211gr.BcXKTU;
import p211gr.CuakH3s9;
import p211gr.FjjWA4N;
import p211gr.ItX6BnZf;
import p211gr.Jg4Z0Io9;
import p211gr.MCUSO;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.W7Cnq5;
import p211gr.XbU7b;
import p696wr.AAnYcst;

/* JADX INFO: loaded from: classes5.dex */
public class VI3TfJlk extends O5Z56VT6 {
    public Jg4Z0Io9 gmzPK;
    public p211gr.VI3TfJlk njNibPNp;
    public AAnYcst vo5p9AUA;
    public p211gr.AAnYcst xINpNt2d;
    public ItX6BnZf zYD7SXW6;

    public VI3TfJlk(AliKj1I aliKj1I) {
        Enumeration enumerationD3penA = aliKj1I.d3penA();
        p211gr.VI3TfJlk vI3TfJlkFk0tr = p211gr.VI3TfJlk.fk0tr(enumerationD3penA.nextElement());
        this.njNibPNp = vI3TfJlkFk0tr;
        int iMTWLV = mTWLV(vI3TfJlkFk0tr);
        this.vo5p9AUA = AAnYcst.dUI84(enumerationD3penA.nextElement());
        this.gmzPK = Jg4Z0Io9.fk0tr(enumerationD3penA.nextElement());
        int i10 = -1;
        while (enumerationD3penA.hasMoreElements()) {
            AfGFIA afGFIA = (AfGFIA) enumerationD3penA.nextElement();
            int iKOOHmYh = afGFIA.kOOHmYh();
            if (iKOOHmYh <= i10) {
                throw new IllegalArgumentException("invalid optional field in private key info");
            }
            if (iKOOHmYh == 0) {
                this.zYD7SXW6 = ItX6BnZf.wtGiK9b(afGFIA, false);
            } else {
                if (iKOOHmYh != 1) {
                    throw new IllegalArgumentException("unknown optional field in private key info");
                }
                if (iMTWLV < 1) {
                    throw new IllegalArgumentException("'publicKey' requires version v2(1) or later");
                }
                this.xINpNt2d = p211gr.AAnYcst.fk0tr(afGFIA, false);
            }
            i10 = iKOOHmYh;
        }
    }

    public static VI3TfJlk ivfTYNl(Object obj) {
        if (obj instanceof VI3TfJlk) {
            return (VI3TfJlk) obj;
        }
        if (obj != null) {
            return new VI3TfJlk(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public static int mTWLV(p211gr.VI3TfJlk vI3TfJlk) {
        int iANB31q = vI3TfJlk.aNB31q();
        if (iANB31q < 0 || iANB31q > 1) {
            throw new IllegalArgumentException("invalid version for private key info");
        }
        return iANB31q;
    }

    public XbU7b c1pvtY() {
        return RkdvoZ.sMxPLer(this.gmzPK.egsKh());
    }

    public Jg4Z0Io9 dUI84() {
        return new BcXKTU(this.gmzPK.egsKh());
    }

    public int q1ORKN() {
        return this.gmzPK.ceTXybVl();
    }

    public AAnYcst qLLw0g() {
        return this.vo5p9AUA;
    }

    public boolean sMxPLer() {
        return this.xINpNt2d != null;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(5);
        w7Cnq5.eszJ2B0a(this.njNibPNp);
        w7Cnq5.eszJ2B0a(this.vo5p9AUA);
        w7Cnq5.eszJ2B0a(this.gmzPK);
        ItX6BnZf itX6BnZf = this.zYD7SXW6;
        if (itX6BnZf != null) {
            w7Cnq5.eszJ2B0a(new MCUSO(false, 0, itX6BnZf));
        }
        p211gr.AAnYcst aAnYcst = this.xINpNt2d;
        if (aAnYcst != null) {
            w7Cnq5.eszJ2B0a(new MCUSO(false, 1, aAnYcst));
        }
        return new FjjWA4N(w7Cnq5);
    }

    public p211gr.AAnYcst yxejkub() {
        return this.xINpNt2d;
    }

    public ItX6BnZf zDWsfFRp() {
        return this.zYD7SXW6;
    }

    public VI3TfJlk(AAnYcst aAnYcst, XbU7b xbU7b) {
        this(aAnYcst, xbU7b, null, null);
    }

    public VI3TfJlk(AAnYcst aAnYcst, XbU7b xbU7b, ItX6BnZf itX6BnZf) {
        this(aAnYcst, xbU7b, itX6BnZf, null);
    }

    public VI3TfJlk(AAnYcst aAnYcst, XbU7b xbU7b, ItX6BnZf itX6BnZf, byte[] bArr) {
        this.njNibPNp = new p211gr.VI3TfJlk(bArr != null ? wt.AAnYcst.aXYSYCVY : wt.AAnYcst.eszJ2B0a);
        this.vo5p9AUA = aAnYcst;
        this.gmzPK = new BcXKTU(xbU7b);
        this.zYD7SXW6 = itX6BnZf;
        this.xINpNt2d = bArr == null ? null : new CuakH3s9(bArr);
    }
}
