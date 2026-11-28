package p456or;

import p211gr.AfGFIA;
import p211gr.AliKj1I;
import p211gr.Bv3FS;
import p211gr.FjjWA4N;
import p211gr.MCUSO;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.VI3TfJlk;
import p211gr.W7Cnq5;
import p696wr.XR9Xco;

/* JADX INFO: loaded from: classes5.dex */
public class Lx1jI extends O5Z56VT6 {
    public static final VI3TfJlk vskcqLTQ = new VI3TfJlk(0);
    public XR9Xco fdmP9GD;
    public HicDZW gmzPK;
    public boolean njNibPNp;
    public VI3TfJlk vo5p9AUA;
    public AliKj1I xINpNt2d;
    public Bv3FS zYD7SXW6;

    public Lx1jI(AliKj1I aliKj1I) {
        int i10 = 0;
        if ((aliKj1I.ceTXybVl(0) instanceof AfGFIA) && ((AfGFIA) aliKj1I.ceTXybVl(0)).kOOHmYh() == 0) {
            this.njNibPNp = true;
            this.vo5p9AUA = VI3TfJlk.wtGiK9b((AfGFIA) aliKj1I.ceTXybVl(0), true);
            i10 = 1;
        } else {
            this.vo5p9AUA = vskcqLTQ;
        }
        this.gmzPK = HicDZW.zDWsfFRp(aliKj1I.ceTXybVl(i10));
        int i11 = i10 + 2;
        this.zYD7SXW6 = Bv3FS.myMyVU(aliKj1I.ceTXybVl(i10 + 1));
        int i12 = i10 + 3;
        this.xINpNt2d = (AliKj1I) aliKj1I.ceTXybVl(i11);
        if (aliKj1I.size() > i12) {
            this.fdmP9GD = XR9Xco.ivfTYNl((AfGFIA) aliKj1I.ceTXybVl(i12), true);
        }
    }

    public static Lx1jI zDWsfFRp(Object obj) {
        if (obj instanceof Lx1jI) {
            return (Lx1jI) obj;
        }
        if (obj != null) {
            return new Lx1jI(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public XR9Xco dUI84() {
        return this.fdmP9GD;
    }

    public HicDZW ivfTYNl() {
        return this.gmzPK;
    }

    public AliKj1I qLLw0g() {
        return this.xINpNt2d;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(5);
        if (this.njNibPNp || !this.vo5p9AUA.mTWLV(vskcqLTQ)) {
            w7Cnq5.eszJ2B0a(new MCUSO(true, 0, this.vo5p9AUA));
        }
        w7Cnq5.eszJ2B0a(this.gmzPK);
        w7Cnq5.eszJ2B0a(this.zYD7SXW6);
        w7Cnq5.eszJ2B0a(this.xINpNt2d);
        XR9Xco xR9Xco = this.fdmP9GD;
        if (xR9Xco != null) {
            w7Cnq5.eszJ2B0a(new MCUSO(true, 1, xR9Xco));
        }
        return new FjjWA4N(w7Cnq5);
    }
}
