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
public class LNd998w extends O5Z56VT6 {
    public VI3TfJlk gmzPK;
    public VI3TfJlk njNibPNp;
    public VI3TfJlk vo5p9AUA;

    public LNd998w(AliKj1I aliKj1I) {
        Enumeration enumerationD3penA = aliKj1I.d3penA();
        this.njNibPNp = VI3TfJlk.fk0tr(enumerationD3penA.nextElement());
        this.vo5p9AUA = VI3TfJlk.fk0tr(enumerationD3penA.nextElement());
        this.gmzPK = enumerationD3penA.hasMoreElements() ? (VI3TfJlk) enumerationD3penA.nextElement() : null;
    }

    public static LNd998w ivfTYNl(Object obj) {
        if (obj instanceof LNd998w) {
            return (LNd998w) obj;
        }
        if (obj != null) {
            return new LNd998w(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public BigInteger dUI84() {
        VI3TfJlk vI3TfJlk = this.gmzPK;
        if (vI3TfJlk == null) {
            return null;
        }
        return vI3TfJlk.egsKh();
    }

    public BigInteger qLLw0g() {
        return this.njNibPNp.egsKh();
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(3);
        w7Cnq5.eszJ2B0a(this.njNibPNp);
        w7Cnq5.eszJ2B0a(this.vo5p9AUA);
        if (dUI84() != null) {
            w7Cnq5.eszJ2B0a(this.gmzPK);
        }
        return new FjjWA4N(w7Cnq5);
    }

    public BigInteger zDWsfFRp() {
        return this.vo5p9AUA.egsKh();
    }

    public LNd998w(BigInteger bigInteger, BigInteger bigInteger2, int i10) {
        this.njNibPNp = new VI3TfJlk(bigInteger);
        this.vo5p9AUA = new VI3TfJlk(bigInteger2);
        this.gmzPK = i10 != 0 ? new VI3TfJlk(i10) : null;
    }
}
