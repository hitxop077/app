package p486pr;

import java.math.BigInteger;
import java.util.Enumeration;
import p211gr.AliKj1I;
import p211gr.FjjWA4N;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.VI3TfJlk;
import p211gr.W7Cnq5;

/* JADX INFO: loaded from: classes5.dex */
public class AXWzg4r extends O5Z56VT6 {
    public BigInteger njNibPNp;
    public BigInteger vo5p9AUA;

    public AXWzg4r(AliKj1I aliKj1I) {
        if (aliKj1I.size() == 2) {
            Enumeration enumerationD3penA = aliKj1I.d3penA();
            this.njNibPNp = VI3TfJlk.fk0tr(enumerationD3penA.nextElement()).egsKh();
            this.vo5p9AUA = VI3TfJlk.fk0tr(enumerationD3penA.nextElement()).egsKh();
        } else {
            throw new IllegalArgumentException("Bad sequence size: " + aliKj1I.size());
        }
    }

    public static AXWzg4r zDWsfFRp(Object obj) {
        if (obj instanceof AXWzg4r) {
            return (AXWzg4r) obj;
        }
        if (obj != null) {
            return new AXWzg4r(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public BigInteger dUI84() {
        return this.vo5p9AUA;
    }

    public BigInteger ivfTYNl() {
        return this.njNibPNp;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(2);
        w7Cnq5.eszJ2B0a(new VI3TfJlk(ivfTYNl()));
        w7Cnq5.eszJ2B0a(new VI3TfJlk(dUI84()));
        return new FjjWA4N(w7Cnq5);
    }

    public AXWzg4r(BigInteger bigInteger, BigInteger bigInteger2) {
        this.njNibPNp = bigInteger;
        this.vo5p9AUA = bigInteger2;
    }
}
