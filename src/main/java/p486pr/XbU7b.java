package p486pr;

import java.util.Enumeration;
import p211gr.AliKj1I;
import p211gr.BcXKTU;
import p211gr.FjjWA4N;
import p211gr.Jg4Z0Io9;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.W7Cnq5;
import p696wr.AAnYcst;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class XbU7b extends O5Z56VT6 {
    public AAnYcst njNibPNp;
    public Jg4Z0Io9 vo5p9AUA;

    public XbU7b(AliKj1I aliKj1I) {
        Enumeration enumerationD3penA = aliKj1I.d3penA();
        this.njNibPNp = AAnYcst.dUI84(enumerationD3penA.nextElement());
        this.vo5p9AUA = Jg4Z0Io9.fk0tr(enumerationD3penA.nextElement());
    }

    public static XbU7b dUI84(Object obj) {
        if (obj instanceof XbU7b) {
            return (XbU7b) obj;
        }
        if (obj != null) {
            return new XbU7b(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public AAnYcst ivfTYNl() {
        return this.njNibPNp;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(2);
        w7Cnq5.eszJ2B0a(this.njNibPNp);
        w7Cnq5.eszJ2B0a(this.vo5p9AUA);
        return new FjjWA4N(w7Cnq5);
    }

    public byte[] zDWsfFRp() {
        return MY3jR.oZ7qYn(this.vo5p9AUA.egsKh());
    }

    public XbU7b(AAnYcst aAnYcst, byte[] bArr) {
        this.njNibPNp = aAnYcst;
        this.vo5p9AUA = new BcXKTU(MY3jR.oZ7qYn(bArr));
    }
}
