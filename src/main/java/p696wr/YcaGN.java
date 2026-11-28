package p696wr;

import p211gr.AAnYcst;
import p211gr.AfGFIA;
import p211gr.AliKj1I;
import p211gr.FjjWA4N;
import p211gr.MCUSO;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.VI3TfJlk;
import p211gr.W7Cnq5;
import p211gr.XbU7b;
import p637ur.RFQ3AA8;
import wt.U080F;

/* JADX INFO: loaded from: classes5.dex */
public class YcaGN extends O5Z56VT6 {
    public XR9Xco ca3iT;
    public O0DWnU dNE3s;
    public FsJiNjAN fdmP9GD;
    public VI3TfJlk gmzPK;
    public AAnYcst i2VlO;
    public AliKj1I njNibPNp;
    public RFQ3AA8 pz7TsV;
    public VI3TfJlk vo5p9AUA;
    public FsJiNjAN vskcqLTQ;
    public RFQ3AA8 xINpNt2d;
    public AAnYcst zYD7SXW6;
    public AAnYcst zigsCJW;

    public YcaGN(AliKj1I aliKj1I) {
        int i10;
        boolean z10;
        boolean z11;
        this.njNibPNp = aliKj1I;
        if (aliKj1I.ceTXybVl(0) instanceof AfGFIA) {
            this.vo5p9AUA = VI3TfJlk.wtGiK9b((AfGFIA) aliKj1I.ceTXybVl(0), true);
            i10 = 0;
        } else {
            this.vo5p9AUA = new VI3TfJlk(0L);
            i10 = -1;
        }
        if (this.vo5p9AUA.d3penA(0)) {
            z11 = false;
            z10 = true;
        } else if (this.vo5p9AUA.d3penA(1)) {
            z10 = false;
            z11 = true;
        } else {
            if (!this.vo5p9AUA.d3penA(2)) {
                throw new IllegalArgumentException("version number not recognised");
            }
            z10 = false;
            z11 = false;
        }
        this.gmzPK = VI3TfJlk.fk0tr(aliKj1I.ceTXybVl(i10 + 1));
        this.zYD7SXW6 = AAnYcst.dUI84(aliKj1I.ceTXybVl(i10 + 2));
        this.xINpNt2d = RFQ3AA8.ivfTYNl(aliKj1I.ceTXybVl(i10 + 3));
        AliKj1I aliKj1I2 = (AliKj1I) aliKj1I.ceTXybVl(i10 + 4);
        this.fdmP9GD = FsJiNjAN.ivfTYNl(aliKj1I2.ceTXybVl(0));
        this.vskcqLTQ = FsJiNjAN.ivfTYNl(aliKj1I2.ceTXybVl(1));
        this.pz7TsV = RFQ3AA8.ivfTYNl(aliKj1I.ceTXybVl(i10 + 5));
        int i11 = i10 + 6;
        this.dNE3s = O0DWnU.ivfTYNl(aliKj1I.ceTXybVl(i11));
        int size = (aliKj1I.size() - i11) - 1;
        if (size != 0 && z10) {
            throw new IllegalArgumentException("version 1 certificate contains extra data");
        }
        while (size > 0) {
            AfGFIA afGFIA = (AfGFIA) aliKj1I.ceTXybVl(i11 + size);
            int iKOOHmYh = afGFIA.kOOHmYh();
            if (iKOOHmYh == 1) {
                this.i2VlO = AAnYcst.fk0tr(afGFIA, false);
            } else if (iKOOHmYh == 2) {
                this.zigsCJW = AAnYcst.fk0tr(afGFIA, false);
            } else {
                if (iKOOHmYh != 3) {
                    throw new IllegalArgumentException("Unknown tag encountered in structure: " + afGFIA.kOOHmYh());
                }
                if (z11) {
                    throw new IllegalArgumentException("version 2 certificate cannot contain extensions");
                }
                this.ca3iT = XR9Xco.dUI84(AliKj1I.fk0tr(afGFIA, true));
            }
            size--;
        }
    }

    public static YcaGN dUI84(Object obj) {
        if (obj instanceof YcaGN) {
            return (YcaGN) obj;
        }
        if (obj != null) {
            return new YcaGN(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public RFQ3AA8 c1pvtY() {
        return this.pz7TsV;
    }

    public O0DWnU eImdmIyv() {
        return this.dNE3s;
    }

    public XR9Xco ivfTYNl() {
        return this.ca3iT;
    }

    public AAnYcst mTWLV() {
        return this.zYD7SXW6;
    }

    public AAnYcst nyeBEo() {
        return this.zigsCJW;
    }

    public AAnYcst q1ORKN() {
        return this.i2VlO;
    }

    public RFQ3AA8 qLLw0g() {
        return this.xINpNt2d;
    }

    public FsJiNjAN sMxPLer() {
        return this.fdmP9GD;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        if (U080F.eLbhX59K("org.bouncycastle.x509.allow_non-der_tbscert") == null) {
            return this.njNibPNp;
        }
        if (U080F.zDWsfFRp("org.bouncycastle.x509.allow_non-der_tbscert")) {
            return this.njNibPNp;
        }
        W7Cnq5 w7Cnq5 = new W7Cnq5();
        if (!this.vo5p9AUA.d3penA(0)) {
            w7Cnq5.eszJ2B0a(new MCUSO(true, 0, this.vo5p9AUA));
        }
        w7Cnq5.eszJ2B0a(this.gmzPK);
        w7Cnq5.eszJ2B0a(this.zYD7SXW6);
        w7Cnq5.eszJ2B0a(this.xINpNt2d);
        W7Cnq5 w7Cnq6 = new W7Cnq5(2);
        w7Cnq6.eszJ2B0a(this.fdmP9GD);
        w7Cnq6.eszJ2B0a(this.vskcqLTQ);
        w7Cnq5.eszJ2B0a(new FjjWA4N(w7Cnq6));
        XbU7b fjjWA4N = this.pz7TsV;
        if (fjjWA4N == null) {
            fjjWA4N = new FjjWA4N();
        }
        w7Cnq5.eszJ2B0a(fjjWA4N);
        w7Cnq5.eszJ2B0a(this.dNE3s);
        AAnYcst aAnYcst = this.i2VlO;
        if (aAnYcst != null) {
            w7Cnq5.eszJ2B0a(new MCUSO(false, 1, aAnYcst));
        }
        AAnYcst aAnYcst2 = this.zigsCJW;
        if (aAnYcst2 != null) {
            w7Cnq5.eszJ2B0a(new MCUSO(false, 2, aAnYcst2));
        }
        XR9Xco xR9Xco = this.ca3iT;
        if (xR9Xco != null) {
            w7Cnq5.eszJ2B0a(new MCUSO(true, 3, xR9Xco));
        }
        return new FjjWA4N(w7Cnq5);
    }

    public int wtGiK9b() {
        return this.vo5p9AUA.aNB31q() + 1;
    }

    public VI3TfJlk yxejkub() {
        return this.gmzPK;
    }

    public FsJiNjAN zDWsfFRp() {
        return this.vskcqLTQ;
    }
}
