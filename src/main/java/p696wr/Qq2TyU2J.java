package p696wr;

import p211gr.AAnYcst;
import p211gr.AfGFIA;
import p211gr.AliKj1I;
import p211gr.FjjWA4N;
import p211gr.GU39Hcg;
import p211gr.JmXmcSi;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.W7Cnq5;

/* JADX INFO: loaded from: classes5.dex */
public class Qq2TyU2J extends O5Z56VT6 {
    public AAnYcst gmzPK;
    public GU39Hcg njNibPNp;
    public JmXmcSi vo5p9AUA;
    public AAnYcst zYD7SXW6;

    public Qq2TyU2J(AliKj1I aliKj1I) {
        if (aliKj1I.size() > 4 || aliKj1I.size() < 3) {
            throw new IllegalArgumentException("Bad sequence size: " + aliKj1I.size());
        }
        int i10 = 0;
        this.njNibPNp = GU39Hcg.fk0tr(aliKj1I.ceTXybVl(0));
        if (aliKj1I.size() == 4) {
            i10 = 1;
            this.vo5p9AUA = JmXmcSi.sgXstV(aliKj1I.ceTXybVl(1));
        }
        this.gmzPK = AAnYcst.dUI84(aliKj1I.ceTXybVl(i10 + 1));
        this.zYD7SXW6 = AAnYcst.egsKh(aliKj1I.ceTXybVl(i10 + 2));
    }

    public static Qq2TyU2J dUI84(AfGFIA afGFIA, boolean z10) {
        return qLLw0g(AliKj1I.fk0tr(afGFIA, z10));
    }

    public static Qq2TyU2J qLLw0g(Object obj) {
        if (obj instanceof Qq2TyU2J) {
            return (Qq2TyU2J) obj;
        }
        if (obj != null) {
            return new Qq2TyU2J(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public GU39Hcg ivfTYNl() {
        return this.njNibPNp;
    }

    public AAnYcst q1ORKN() {
        return this.zYD7SXW6;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(4);
        w7Cnq5.eszJ2B0a(this.njNibPNp);
        JmXmcSi jmXmcSi = this.vo5p9AUA;
        if (jmXmcSi != null) {
            w7Cnq5.eszJ2B0a(jmXmcSi);
        }
        w7Cnq5.eszJ2B0a(this.gmzPK);
        w7Cnq5.eszJ2B0a(this.zYD7SXW6);
        return new FjjWA4N(w7Cnq5);
    }

    public AAnYcst zDWsfFRp() {
        return this.gmzPK;
    }
}
