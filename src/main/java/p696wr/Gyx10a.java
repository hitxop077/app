package p696wr;

import java.math.BigInteger;
import java.util.Enumeration;
import p211gr.AliKj1I;
import p211gr.FjjWA4N;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.VI3TfJlk;
import p211gr.W7Cnq5;

/* JADX INFO: loaded from: classes5.dex */
public class Gyx10a extends O5Z56VT6 {
    public VI3TfJlk gmzPK;
    public VI3TfJlk njNibPNp;
    public VI3TfJlk vo5p9AUA;

    public Gyx10a(AliKj1I aliKj1I) {
        if (aliKj1I.size() != 3) {
            throw new IllegalArgumentException("Bad sequence size: " + aliKj1I.size());
        }
        Enumeration enumerationD3penA = aliKj1I.d3penA();
        this.njNibPNp = VI3TfJlk.fk0tr(enumerationD3penA.nextElement());
        this.vo5p9AUA = VI3TfJlk.fk0tr(enumerationD3penA.nextElement());
        this.gmzPK = VI3TfJlk.fk0tr(enumerationD3penA.nextElement());
    }

    public static Gyx10a ivfTYNl(Object obj) {
        if (obj instanceof Gyx10a) {
            return (Gyx10a) obj;
        }
        if (obj != null) {
            return new Gyx10a(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public BigInteger dUI84() {
        return this.njNibPNp.egsKh();
    }

    public BigInteger qLLw0g() {
        return this.vo5p9AUA.egsKh();
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(3);
        w7Cnq5.eszJ2B0a(this.njNibPNp);
        w7Cnq5.eszJ2B0a(this.vo5p9AUA);
        w7Cnq5.eszJ2B0a(this.gmzPK);
        return new FjjWA4N(w7Cnq5);
    }

    public BigInteger zDWsfFRp() {
        return this.gmzPK.egsKh();
    }

    public Gyx10a(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.njNibPNp = new VI3TfJlk(bigInteger);
        this.vo5p9AUA = new VI3TfJlk(bigInteger2);
        this.gmzPK = new VI3TfJlk(bigInteger3);
    }
}
