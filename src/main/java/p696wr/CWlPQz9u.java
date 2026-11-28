package p696wr;

import p211gr.AAnYcst;
import p211gr.AfGFIA;
import p211gr.AliKj1I;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.VI3TfJlk;
import p486pr.SFMiYa;
import p637ur.RFQ3AA8;

/* JADX INFO: loaded from: classes5.dex */
public class CWlPQz9u extends O5Z56VT6 implements AL02fFI, SFMiYa {
    public ZTkvew3 ca3iT;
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

    public CWlPQz9u(AliKj1I aliKj1I) {
        int i10;
        this.njNibPNp = aliKj1I;
        if (aliKj1I.ceTXybVl(0) instanceof AfGFIA) {
            this.vo5p9AUA = VI3TfJlk.wtGiK9b((AfGFIA) aliKj1I.ceTXybVl(0), true);
            i10 = 0;
        } else {
            this.vo5p9AUA = new VI3TfJlk(0L);
            i10 = -1;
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
        for (int size = (aliKj1I.size() - i11) - 1; size > 0; size--) {
            AfGFIA afGFIAHOK23P5 = AfGFIA.hOK23P5(aliKj1I.ceTXybVl(i11 + size));
            int iKOOHmYh = afGFIAHOK23P5.kOOHmYh();
            if (iKOOHmYh == 1) {
                this.i2VlO = AAnYcst.fk0tr(afGFIAHOK23P5, false);
            } else if (iKOOHmYh == 2) {
                this.zigsCJW = AAnYcst.fk0tr(afGFIAHOK23P5, false);
            } else if (iKOOHmYh == 3) {
                this.ca3iT = ZTkvew3.zDWsfFRp(afGFIAHOK23P5);
            }
        }
    }

    public static CWlPQz9u zDWsfFRp(Object obj) {
        if (obj instanceof CWlPQz9u) {
            return (CWlPQz9u) obj;
        }
        if (obj != null) {
            return new CWlPQz9u(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public RFQ3AA8 dUI84() {
        return this.pz7TsV;
    }

    public RFQ3AA8 ivfTYNl() {
        return this.xINpNt2d;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        return this.njNibPNp;
    }
}
