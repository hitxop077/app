package p273is;

import java.math.BigInteger;
import java.util.Enumeration;
import p211gr.AliKj1I;
import p211gr.FjjWA4N;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.VI3TfJlk;
import p211gr.W7Cnq5;

/* JADX INFO: loaded from: classes5.dex */
public class MY3jR extends O5Z56VT6 {
    public VI3TfJlk njNibPNp;
    public VI3TfJlk vo5p9AUA;

    public MY3jR(AliKj1I aliKj1I) {
        Enumeration enumerationD3penA = aliKj1I.d3penA();
        this.njNibPNp = (VI3TfJlk) enumerationD3penA.nextElement();
        this.vo5p9AUA = (VI3TfJlk) enumerationD3penA.nextElement();
    }

    public static MY3jR ivfTYNl(Object obj) {
        if (obj instanceof MY3jR) {
            return (MY3jR) obj;
        }
        if (obj != null) {
            return new MY3jR(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public BigInteger dUI84() {
        return this.njNibPNp.egsKh();
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(2);
        w7Cnq5.eszJ2B0a(this.njNibPNp);
        w7Cnq5.eszJ2B0a(this.vo5p9AUA);
        return new FjjWA4N(w7Cnq5);
    }

    public BigInteger zDWsfFRp() {
        return this.vo5p9AUA.egsKh();
    }

    public MY3jR(BigInteger bigInteger, BigInteger bigInteger2) {
        this.njNibPNp = new VI3TfJlk(bigInteger);
        this.vo5p9AUA = new VI3TfJlk(bigInteger2);
    }
}
