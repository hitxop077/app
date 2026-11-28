package p486pr;

import java.util.Enumeration;
import p211gr.AliKj1I;
import p211gr.FjjWA4N;
import p211gr.JmXmcSi;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.W7Cnq5;
import p211gr.XbU7b;

/* JADX INFO: loaded from: classes5.dex */
public class Lx1jI extends O5Z56VT6 implements SFMiYa {
    public GU39Hcg njNibPNp;
    public W7Cnq5 vo5p9AUA;

    public Lx1jI(AliKj1I aliKj1I) {
        Enumeration enumerationD3penA = aliKj1I.d3penA();
        AliKj1I aliKj1IEgsKh = AliKj1I.egsKh(((XbU7b) enumerationD3penA.nextElement()).toASN1Primitive());
        XbU7b xbU7bCeTXybVl = aliKj1IEgsKh.ceTXybVl(0);
        JmXmcSi jmXmcSi = SFMiYa.dhljW;
        if (xbU7bCeTXybVl.equals(jmXmcSi)) {
            this.njNibPNp = new GU39Hcg(jmXmcSi, Bv3FS.zDWsfFRp(aliKj1IEgsKh.ceTXybVl(1)));
        } else {
            this.njNibPNp = GU39Hcg.ivfTYNl(aliKj1IEgsKh);
        }
        this.vo5p9AUA = W7Cnq5.ivfTYNl(enumerationD3penA.nextElement());
    }

    public static Lx1jI ivfTYNl(Object obj) {
        if (obj instanceof Lx1jI) {
            return (Lx1jI) obj;
        }
        if (obj != null) {
            return new Lx1jI(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public GU39Hcg dUI84() {
        return this.njNibPNp;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(2);
        w7Cnq5.eszJ2B0a(this.njNibPNp);
        w7Cnq5.eszJ2B0a(this.vo5p9AUA);
        return new FjjWA4N(w7Cnq5);
    }

    public W7Cnq5 zDWsfFRp() {
        return this.vo5p9AUA;
    }

    public Lx1jI(GU39Hcg gU39Hcg, W7Cnq5 w7Cnq5) {
        this.njNibPNp = gU39Hcg;
        this.vo5p9AUA = w7Cnq5;
    }
}
