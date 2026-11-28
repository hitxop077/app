package p334kr;

import java.util.Enumeration;
import p211gr.AliKj1I;
import p211gr.BcXKTU;
import p211gr.FjjWA4N;
import p211gr.Jg4Z0Io9;
import p211gr.JmXmcSi;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.W7Cnq5;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class RFQ3AA8 extends O5Z56VT6 {
    public Jg4Z0Io9 njNibPNp;
    public JmXmcSi vo5p9AUA;

    public RFQ3AA8(AliKj1I aliKj1I) {
        Enumeration enumerationD3penA = aliKj1I.d3penA();
        this.njNibPNp = (Jg4Z0Io9) enumerationD3penA.nextElement();
        this.vo5p9AUA = (JmXmcSi) enumerationD3penA.nextElement();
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

    public byte[] ivfTYNl() {
        return MY3jR.oZ7qYn(this.njNibPNp.egsKh());
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(2);
        w7Cnq5.eszJ2B0a(this.njNibPNp);
        w7Cnq5.eszJ2B0a(this.vo5p9AUA);
        return new FjjWA4N(w7Cnq5);
    }

    public JmXmcSi zDWsfFRp() {
        return this.vo5p9AUA;
    }

    public RFQ3AA8(byte[] bArr, JmXmcSi jmXmcSi) {
        this.njNibPNp = new BcXKTU(MY3jR.oZ7qYn(bArr));
        this.vo5p9AUA = jmXmcSi;
    }
}
