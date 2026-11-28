package p486pr;

import p211gr.AfGFIA;
import p211gr.AliKj1I;
import p211gr.FjjWA4N;
import p211gr.JmXmcSi;
import p211gr.MCUSO;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.W7Cnq5;
import p211gr.XbU7b;

/* JADX INFO: loaded from: classes5.dex */
public class AAnYcst extends O5Z56VT6 {
    public JmXmcSi njNibPNp;
    public XbU7b vo5p9AUA;

    public AAnYcst(JmXmcSi jmXmcSi, XbU7b xbU7b) {
        this.njNibPNp = jmXmcSi;
        this.vo5p9AUA = xbU7b;
    }

    public static AAnYcst dUI84(Object obj) {
        if (obj instanceof AAnYcst) {
            return (AAnYcst) obj;
        }
        if (obj != null) {
            return new AAnYcst(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public XbU7b ivfTYNl() {
        return this.vo5p9AUA;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(2);
        w7Cnq5.eszJ2B0a(this.njNibPNp);
        w7Cnq5.eszJ2B0a(new MCUSO(0, this.vo5p9AUA));
        return new FjjWA4N(w7Cnq5);
    }

    public JmXmcSi zDWsfFRp() {
        return this.njNibPNp;
    }

    public AAnYcst(AliKj1I aliKj1I) {
        this.njNibPNp = JmXmcSi.sgXstV(aliKj1I.ceTXybVl(0));
        this.vo5p9AUA = AfGFIA.hOK23P5(aliKj1I.ceTXybVl(1)).aNB31q();
    }
}
