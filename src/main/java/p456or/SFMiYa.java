package p456or;

import p211gr.AfGFIA;
import p211gr.AliKj1I;
import p211gr.Bv3FS;
import p211gr.FjjWA4N;
import p211gr.MCUSO;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.W7Cnq5;
import p696wr.XR9Xco;

/* JADX INFO: loaded from: classes5.dex */
public class SFMiYa extends O5Z56VT6 {
    public Bv3FS gmzPK;
    public AAnYcst njNibPNp;
    public RFQ3AA8 vo5p9AUA;
    public XR9Xco xINpNt2d;
    public Bv3FS zYD7SXW6;

    public SFMiYa(AliKj1I aliKj1I) {
        this.njNibPNp = AAnYcst.ivfTYNl(aliKj1I.ceTXybVl(0));
        this.vo5p9AUA = RFQ3AA8.zDWsfFRp(aliKj1I.ceTXybVl(1));
        this.gmzPK = Bv3FS.myMyVU(aliKj1I.ceTXybVl(2));
        if (aliKj1I.size() > 4) {
            this.zYD7SXW6 = Bv3FS.d3penA((AfGFIA) aliKj1I.ceTXybVl(3), true);
            this.xINpNt2d = XR9Xco.ivfTYNl((AfGFIA) aliKj1I.ceTXybVl(4), true);
        } else if (aliKj1I.size() > 3) {
            AfGFIA afGFIA = (AfGFIA) aliKj1I.ceTXybVl(3);
            if (afGFIA.kOOHmYh() == 0) {
                this.zYD7SXW6 = Bv3FS.d3penA(afGFIA, true);
            } else {
                this.xINpNt2d = XR9Xco.ivfTYNl(afGFIA, true);
            }
        }
    }

    public static SFMiYa dUI84(Object obj) {
        if (obj instanceof SFMiYa) {
            return (SFMiYa) obj;
        }
        if (obj != null) {
            return new SFMiYa(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public RFQ3AA8 ivfTYNl() {
        return this.vo5p9AUA;
    }

    public Bv3FS qLLw0g() {
        return this.zYD7SXW6;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(5);
        w7Cnq5.eszJ2B0a(this.njNibPNp);
        w7Cnq5.eszJ2B0a(this.vo5p9AUA);
        w7Cnq5.eszJ2B0a(this.gmzPK);
        Bv3FS bv3FS = this.zYD7SXW6;
        if (bv3FS != null) {
            w7Cnq5.eszJ2B0a(new MCUSO(true, 0, bv3FS));
        }
        XR9Xco xR9Xco = this.xINpNt2d;
        if (xR9Xco != null) {
            w7Cnq5.eszJ2B0a(new MCUSO(true, 1, xR9Xco));
        }
        return new FjjWA4N(w7Cnq5);
    }

    public AAnYcst zDWsfFRp() {
        return this.njNibPNp;
    }
}
