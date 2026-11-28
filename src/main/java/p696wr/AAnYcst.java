package p696wr;

import p211gr.AfGFIA;
import p211gr.AliKj1I;
import p211gr.FjjWA4N;
import p211gr.JmXmcSi;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.W7Cnq5;
import p211gr.XbU7b;

/* JADX INFO: loaded from: classes5.dex */
public class AAnYcst extends O5Z56VT6 {
    public JmXmcSi njNibPNp;
    public XbU7b vo5p9AUA;

    public AAnYcst(JmXmcSi jmXmcSi) {
        this.njNibPNp = jmXmcSi;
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

    public static AAnYcst ivfTYNl(AfGFIA afGFIA, boolean z10) {
        return dUI84(AliKj1I.fk0tr(afGFIA, z10));
    }

    public XbU7b qLLw0g() {
        return this.vo5p9AUA;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(2);
        w7Cnq5.eszJ2B0a(this.njNibPNp);
        XbU7b xbU7b = this.vo5p9AUA;
        if (xbU7b != null) {
            w7Cnq5.eszJ2B0a(xbU7b);
        }
        return new FjjWA4N(w7Cnq5);
    }

    public JmXmcSi zDWsfFRp() {
        return this.njNibPNp;
    }

    public AAnYcst(JmXmcSi jmXmcSi, XbU7b xbU7b) {
        this.njNibPNp = jmXmcSi;
        this.vo5p9AUA = xbU7b;
    }

    public AAnYcst(AliKj1I aliKj1I) {
        if (aliKj1I.size() >= 1 && aliKj1I.size() <= 2) {
            this.njNibPNp = JmXmcSi.sgXstV(aliKj1I.ceTXybVl(0));
            this.vo5p9AUA = aliKj1I.size() == 2 ? aliKj1I.ceTXybVl(1) : null;
        } else {
            throw new IllegalArgumentException("Bad sequence size: " + aliKj1I.size());
        }
    }
}
