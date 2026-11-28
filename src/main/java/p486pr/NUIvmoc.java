package p486pr;

import p211gr.AfGFIA;
import p211gr.AliKj1I;
import p211gr.BcXKTU;
import p211gr.FjjWA4N;
import p211gr.MCUSO;
import p211gr.O5Z56VT6;
import p211gr.ROakya;
import p211gr.RkdvoZ;
import p211gr.W7Cnq5;
import p696wr.AAnYcst;

/* JADX INFO: loaded from: classes5.dex */
public class NUIvmoc extends O5Z56VT6 {
    public static final AAnYcst fdmP9GD;
    public static final AAnYcst xINpNt2d;
    public static final AAnYcst zYD7SXW6;
    public AAnYcst gmzPK;
    public AAnYcst njNibPNp;
    public AAnYcst vo5p9AUA;

    static {
        AAnYcst aAnYcst = new AAnYcst(p273is.AAnYcst.rjljd6i, ROakya.vo5p9AUA);
        zYD7SXW6 = aAnYcst;
        xINpNt2d = new AAnYcst(SFMiYa.myMyVU, aAnYcst);
        fdmP9GD = new AAnYcst(SFMiYa.sgXstV, new BcXKTU(new byte[0]));
    }

    public NUIvmoc(AliKj1I aliKj1I) {
        this.njNibPNp = zYD7SXW6;
        this.vo5p9AUA = xINpNt2d;
        this.gmzPK = fdmP9GD;
        for (int i10 = 0; i10 != aliKj1I.size(); i10++) {
            AfGFIA afGFIA = (AfGFIA) aliKj1I.ceTXybVl(i10);
            int iKOOHmYh = afGFIA.kOOHmYh();
            if (iKOOHmYh == 0) {
                this.njNibPNp = AAnYcst.ivfTYNl(afGFIA, true);
            } else if (iKOOHmYh == 1) {
                this.vo5p9AUA = AAnYcst.ivfTYNl(afGFIA, true);
            } else {
                if (iKOOHmYh != 2) {
                    throw new IllegalArgumentException("unknown tag");
                }
                this.gmzPK = AAnYcst.ivfTYNl(afGFIA, true);
            }
        }
    }

    public static NUIvmoc ivfTYNl(Object obj) {
        if (obj instanceof NUIvmoc) {
            return (NUIvmoc) obj;
        }
        if (obj != null) {
            return new NUIvmoc(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public AAnYcst dUI84() {
        return this.vo5p9AUA;
    }

    public AAnYcst qLLw0g() {
        return this.gmzPK;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(3);
        if (!this.njNibPNp.equals(zYD7SXW6)) {
            w7Cnq5.eszJ2B0a(new MCUSO(true, 0, this.njNibPNp));
        }
        if (!this.vo5p9AUA.equals(xINpNt2d)) {
            w7Cnq5.eszJ2B0a(new MCUSO(true, 1, this.vo5p9AUA));
        }
        if (!this.gmzPK.equals(fdmP9GD)) {
            w7Cnq5.eszJ2B0a(new MCUSO(true, 2, this.gmzPK));
        }
        return new FjjWA4N(w7Cnq5);
    }

    public AAnYcst zDWsfFRp() {
        return this.njNibPNp;
    }

    public NUIvmoc(AAnYcst aAnYcst, AAnYcst aAnYcst2, AAnYcst aAnYcst3) {
        this.njNibPNp = aAnYcst;
        this.vo5p9AUA = aAnYcst2;
        this.gmzPK = aAnYcst3;
    }
}
