package p486pr;

import java.util.Enumeration;
import p211gr.AfGFIA;
import p211gr.AliKj1I;
import p211gr.DrXCNOo9;
import p211gr.HUx1xD;
import p211gr.JmXmcSi;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.W7Cnq5;
import p211gr.XbU7b;
import p211gr.ZQB7k;

/* JADX INFO: loaded from: classes5.dex */
public class RFQ3AA8 extends O5Z56VT6 implements SFMiYa {
    public boolean gmzPK;
    public JmXmcSi njNibPNp;
    public XbU7b vo5p9AUA;

    public RFQ3AA8(JmXmcSi jmXmcSi, XbU7b xbU7b) {
        this.gmzPK = true;
        this.njNibPNp = jmXmcSi;
        this.vo5p9AUA = xbU7b;
    }

    public static RFQ3AA8 dUI84(Object obj) {
        if (obj instanceof RFQ3AA8) {
            return (RFQ3AA8) obj;
        }
        if (obj != null) {
            return new RFQ3AA8(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public JmXmcSi ivfTYNl() {
        return this.njNibPNp;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(2);
        w7Cnq5.eszJ2B0a(this.njNibPNp);
        XbU7b xbU7b = this.vo5p9AUA;
        if (xbU7b != null) {
            w7Cnq5.eszJ2B0a(new DrXCNOo9(true, 0, xbU7b));
        }
        return this.gmzPK ? new ZQB7k(w7Cnq5) : new HUx1xD(w7Cnq5);
    }

    public XbU7b zDWsfFRp() {
        return this.vo5p9AUA;
    }

    public RFQ3AA8(AliKj1I aliKj1I) {
        this.gmzPK = true;
        Enumeration enumerationD3penA = aliKj1I.d3penA();
        this.njNibPNp = (JmXmcSi) enumerationD3penA.nextElement();
        if (enumerationD3penA.hasMoreElements()) {
            this.vo5p9AUA = ((AfGFIA) enumerationD3penA.nextElement()).aNB31q();
        }
        this.gmzPK = aliKj1I instanceof ZQB7k;
    }
}
