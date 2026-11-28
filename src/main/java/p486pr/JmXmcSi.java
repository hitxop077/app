package p486pr;

import java.math.BigInteger;
import p211gr.AfGFIA;
import p211gr.AliKj1I;
import p211gr.FjjWA4N;
import p211gr.MCUSO;
import p211gr.O5Z56VT6;
import p211gr.ROakya;
import p211gr.RkdvoZ;
import p211gr.VI3TfJlk;
import p211gr.W7Cnq5;
import p696wr.AAnYcst;

/* JADX INFO: loaded from: classes5.dex */
public class JmXmcSi extends O5Z56VT6 {
    public static final AAnYcst fdmP9GD;
    public static final VI3TfJlk pz7TsV;
    public static final VI3TfJlk vskcqLTQ;
    public static final AAnYcst xINpNt2d;
    public VI3TfJlk gmzPK;
    public AAnYcst njNibPNp;
    public AAnYcst vo5p9AUA;
    public VI3TfJlk zYD7SXW6;

    static {
        AAnYcst aAnYcst = new AAnYcst(p273is.AAnYcst.rjljd6i, ROakya.vo5p9AUA);
        xINpNt2d = aAnYcst;
        fdmP9GD = new AAnYcst(SFMiYa.myMyVU, aAnYcst);
        vskcqLTQ = new VI3TfJlk(20L);
        pz7TsV = new VI3TfJlk(1L);
    }

    public JmXmcSi(AliKj1I aliKj1I) {
        this.njNibPNp = xINpNt2d;
        this.vo5p9AUA = fdmP9GD;
        this.gmzPK = vskcqLTQ;
        this.zYD7SXW6 = pz7TsV;
        for (int i10 = 0; i10 != aliKj1I.size(); i10++) {
            AfGFIA afGFIA = (AfGFIA) aliKj1I.ceTXybVl(i10);
            int iKOOHmYh = afGFIA.kOOHmYh();
            if (iKOOHmYh == 0) {
                this.njNibPNp = AAnYcst.ivfTYNl(afGFIA, true);
            } else if (iKOOHmYh == 1) {
                this.vo5p9AUA = AAnYcst.ivfTYNl(afGFIA, true);
            } else if (iKOOHmYh == 2) {
                this.gmzPK = VI3TfJlk.wtGiK9b(afGFIA, true);
            } else {
                if (iKOOHmYh != 3) {
                    throw new IllegalArgumentException("unknown tag");
                }
                this.zYD7SXW6 = VI3TfJlk.wtGiK9b(afGFIA, true);
            }
        }
    }

    public static JmXmcSi ivfTYNl(Object obj) {
        if (obj instanceof JmXmcSi) {
            return (JmXmcSi) obj;
        }
        if (obj != null) {
            return new JmXmcSi(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public AAnYcst dUI84() {
        return this.vo5p9AUA;
    }

    public BigInteger q1ORKN() {
        return this.zYD7SXW6.ceTXybVl();
    }

    public BigInteger qLLw0g() {
        return this.gmzPK.ceTXybVl();
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(4);
        if (!this.njNibPNp.equals(xINpNt2d)) {
            w7Cnq5.eszJ2B0a(new MCUSO(true, 0, this.njNibPNp));
        }
        if (!this.vo5p9AUA.equals(fdmP9GD)) {
            w7Cnq5.eszJ2B0a(new MCUSO(true, 1, this.vo5p9AUA));
        }
        if (!this.gmzPK.mTWLV(vskcqLTQ)) {
            w7Cnq5.eszJ2B0a(new MCUSO(true, 2, this.gmzPK));
        }
        if (!this.zYD7SXW6.mTWLV(pz7TsV)) {
            w7Cnq5.eszJ2B0a(new MCUSO(true, 3, this.zYD7SXW6));
        }
        return new FjjWA4N(w7Cnq5);
    }

    public AAnYcst zDWsfFRp() {
        return this.njNibPNp;
    }

    public JmXmcSi(AAnYcst aAnYcst, AAnYcst aAnYcst2, VI3TfJlk vI3TfJlk, VI3TfJlk vI3TfJlk2) {
        this.njNibPNp = aAnYcst;
        this.vo5p9AUA = aAnYcst2;
        this.gmzPK = vI3TfJlk;
        this.zYD7SXW6 = vI3TfJlk2;
    }
}
