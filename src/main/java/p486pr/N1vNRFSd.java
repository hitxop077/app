package p486pr;

import p211gr.AfGFIA;
import p211gr.AliKj1I;
import p211gr.DrXCNOo9;
import p211gr.Jg4Z0Io9;
import p211gr.JmXmcSi;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.VI3TfJlk;
import p211gr.W7Cnq5;
import p211gr.XbU7b;
import p211gr.ZQB7k;
import p696wr.AAnYcst;

/* JADX INFO: loaded from: classes5.dex */
public class N1vNRFSd extends O5Z56VT6 {
    public AliKj1I njNibPNp;

    public N1vNRFSd(JmXmcSi jmXmcSi, AAnYcst aAnYcst, XbU7b xbU7b) {
        W7Cnq5 w7Cnq5 = new W7Cnq5(3);
        w7Cnq5.eszJ2B0a(jmXmcSi);
        w7Cnq5.eszJ2B0a(aAnYcst.toASN1Primitive());
        w7Cnq5.eszJ2B0a(new DrXCNOo9(false, 0, xbU7b));
        this.njNibPNp = new ZQB7k(w7Cnq5);
    }

    public static N1vNRFSd dUI84(Object obj) {
        if (obj instanceof N1vNRFSd) {
            return (N1vNRFSd) obj;
        }
        if (obj != null) {
            return new N1vNRFSd(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public AAnYcst ivfTYNl() {
        return AAnYcst.dUI84(this.njNibPNp.ceTXybVl(1));
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(2);
        w7Cnq5.eszJ2B0a(new VI3TfJlk(0L));
        w7Cnq5.eszJ2B0a(this.njNibPNp);
        return new ZQB7k(w7Cnq5);
    }

    public Jg4Z0Io9 zDWsfFRp() {
        if (this.njNibPNp.size() == 3) {
            return Jg4Z0Io9.wtGiK9b(AfGFIA.hOK23P5(this.njNibPNp.ceTXybVl(2)), false);
        }
        return null;
    }

    public N1vNRFSd(AliKj1I aliKj1I) {
        if (!((VI3TfJlk) aliKj1I.ceTXybVl(0)).d3penA(0)) {
            throw new IllegalArgumentException("sequence not version 0");
        }
        this.njNibPNp = AliKj1I.egsKh(aliKj1I.ceTXybVl(1));
    }
}
