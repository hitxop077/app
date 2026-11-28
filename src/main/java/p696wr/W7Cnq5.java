package p696wr;

import p211gr.AAnYcst;
import p211gr.AliKj1I;
import p211gr.FjjWA4N;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.VI3TfJlk;
import p211gr.XbU7b;

/* JADX INFO: loaded from: classes5.dex */
public class W7Cnq5 extends O5Z56VT6 {
    public XR9Xco dNE3s;
    public LNd998w fdmP9GD;
    public RFQ3AA8 gmzPK;
    public VI3TfJlk njNibPNp;
    public AAnYcst pz7TsV;
    public IMpOqqn vo5p9AUA;
    public AliKj1I vskcqLTQ;
    public VI3TfJlk xINpNt2d;
    public AAnYcst zYD7SXW6;

    public W7Cnq5(AliKj1I aliKj1I) {
        if (aliKj1I.size() < 6 || aliKj1I.size() > 9) {
            throw new IllegalArgumentException("Bad sequence size: " + aliKj1I.size());
        }
        int i10 = 0;
        if (aliKj1I.ceTXybVl(0) instanceof VI3TfJlk) {
            this.njNibPNp = VI3TfJlk.fk0tr(aliKj1I.ceTXybVl(0));
            i10 = 1;
        } else {
            this.njNibPNp = new VI3TfJlk(0L);
        }
        this.vo5p9AUA = IMpOqqn.dUI84(aliKj1I.ceTXybVl(i10));
        this.gmzPK = RFQ3AA8.zDWsfFRp(aliKj1I.ceTXybVl(i10 + 1));
        this.zYD7SXW6 = AAnYcst.dUI84(aliKj1I.ceTXybVl(i10 + 2));
        this.xINpNt2d = VI3TfJlk.fk0tr(aliKj1I.ceTXybVl(i10 + 3));
        this.fdmP9GD = LNd998w.zDWsfFRp(aliKj1I.ceTXybVl(i10 + 4));
        this.vskcqLTQ = AliKj1I.egsKh(aliKj1I.ceTXybVl(i10 + 5));
        for (int i11 = i10 + 6; i11 < aliKj1I.size(); i11++) {
            XbU7b xbU7bCeTXybVl = aliKj1I.ceTXybVl(i11);
            if (xbU7bCeTXybVl instanceof AAnYcst) {
                this.pz7TsV = AAnYcst.egsKh(aliKj1I.ceTXybVl(i11));
            } else if ((xbU7bCeTXybVl instanceof AliKj1I) || (xbU7bCeTXybVl instanceof XR9Xco)) {
                this.dNE3s = XR9Xco.dUI84(aliKj1I.ceTXybVl(i11));
            }
        }
    }

    public static W7Cnq5 q1ORKN(Object obj) {
        if (obj instanceof W7Cnq5) {
            return (W7Cnq5) obj;
        }
        if (obj != null) {
            return new W7Cnq5(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public XR9Xco dUI84() {
        return this.dNE3s;
    }

    public AliKj1I ivfTYNl() {
        return this.vskcqLTQ;
    }

    public IMpOqqn qLLw0g() {
        return this.vo5p9AUA;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        p211gr.W7Cnq5 w7Cnq5 = new p211gr.W7Cnq5(9);
        if (!this.njNibPNp.d3penA(0)) {
            w7Cnq5.eszJ2B0a(this.njNibPNp);
        }
        w7Cnq5.eszJ2B0a(this.vo5p9AUA);
        w7Cnq5.eszJ2B0a(this.gmzPK);
        w7Cnq5.eszJ2B0a(this.zYD7SXW6);
        w7Cnq5.eszJ2B0a(this.xINpNt2d);
        w7Cnq5.eszJ2B0a(this.fdmP9GD);
        w7Cnq5.eszJ2B0a(this.vskcqLTQ);
        AAnYcst aAnYcst = this.pz7TsV;
        if (aAnYcst != null) {
            w7Cnq5.eszJ2B0a(aAnYcst);
        }
        XR9Xco xR9Xco = this.dNE3s;
        if (xR9Xco != null) {
            w7Cnq5.eszJ2B0a(xR9Xco);
        }
        return new FjjWA4N(w7Cnq5);
    }

    public RFQ3AA8 yxejkub() {
        return this.gmzPK;
    }

    public LNd998w zDWsfFRp() {
        return this.fdmP9GD;
    }
}
