package p696wr;

import java.util.Enumeration;
import p211gr.AliKj1I;
import p211gr.BcXKTU;
import p211gr.FjjWA4N;
import p211gr.Jg4Z0Io9;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.W7Cnq5;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class NUIvmoc extends O5Z56VT6 {
    public byte[] njNibPNp;
    public AAnYcst vo5p9AUA;

    public NUIvmoc(AliKj1I aliKj1I) {
        Enumeration enumerationD3penA = aliKj1I.d3penA();
        this.vo5p9AUA = AAnYcst.dUI84(enumerationD3penA.nextElement());
        this.njNibPNp = Jg4Z0Io9.fk0tr(enumerationD3penA.nextElement()).egsKh();
    }

    public static NUIvmoc dUI84(Object obj) {
        if (obj instanceof NUIvmoc) {
            return (NUIvmoc) obj;
        }
        if (obj != null) {
            return new NUIvmoc(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public byte[] ivfTYNl() {
        return MY3jR.oZ7qYn(this.njNibPNp);
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(2);
        w7Cnq5.eszJ2B0a(this.vo5p9AUA);
        w7Cnq5.eszJ2B0a(new BcXKTU(this.njNibPNp));
        return new FjjWA4N(w7Cnq5);
    }

    public AAnYcst zDWsfFRp() {
        return this.vo5p9AUA;
    }

    public NUIvmoc(AAnYcst aAnYcst, byte[] bArr) {
        this.njNibPNp = MY3jR.oZ7qYn(bArr);
        this.vo5p9AUA = aAnYcst;
    }
}
