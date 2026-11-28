package p725xr;

import java.math.BigInteger;
import java.util.Enumeration;
import p211gr.AliKj1I;
import p211gr.FjjWA4N;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.VI3TfJlk;
import p211gr.W7Cnq5;
import p211gr.XbU7b;

/* JADX INFO: loaded from: classes5.dex */
public class AAnYcst extends O5Z56VT6 {
    public final VI3TfJlk gmzPK;
    public final VI3TfJlk njNibPNp;
    public final VI3TfJlk vo5p9AUA;
    public final LNd998w xINpNt2d;
    public final VI3TfJlk zYD7SXW6;

    public AAnYcst(AliKj1I aliKj1I) {
        if (aliKj1I.size() < 3 || aliKj1I.size() > 5) {
            throw new IllegalArgumentException("Bad sequence size: " + aliKj1I.size());
        }
        Enumeration enumerationD3penA = aliKj1I.d3penA();
        this.njNibPNp = VI3TfJlk.fk0tr(enumerationD3penA.nextElement());
        this.vo5p9AUA = VI3TfJlk.fk0tr(enumerationD3penA.nextElement());
        this.gmzPK = VI3TfJlk.fk0tr(enumerationD3penA.nextElement());
        XbU7b xbU7bQLLw0g = qLLw0g(enumerationD3penA);
        if (xbU7bQLLw0g == null || !(xbU7bQLLw0g instanceof VI3TfJlk)) {
            this.zYD7SXW6 = null;
        } else {
            this.zYD7SXW6 = VI3TfJlk.fk0tr(xbU7bQLLw0g);
            xbU7bQLLw0g = qLLw0g(enumerationD3penA);
        }
        if (xbU7bQLLw0g != null) {
            this.xINpNt2d = LNd998w.zDWsfFRp(xbU7bQLLw0g.toASN1Primitive());
        } else {
            this.xINpNt2d = null;
        }
    }

    public static AAnYcst ivfTYNl(Object obj) {
        if (obj instanceof AAnYcst) {
            return (AAnYcst) obj;
        }
        if (obj != null) {
            return new AAnYcst(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public static XbU7b qLLw0g(Enumeration enumeration) {
        if (enumeration.hasMoreElements()) {
            return (XbU7b) enumeration.nextElement();
        }
        return null;
    }

    public BigInteger dUI84() {
        VI3TfJlk vI3TfJlk = this.zYD7SXW6;
        if (vI3TfJlk == null) {
            return null;
        }
        return vI3TfJlk.egsKh();
    }

    public LNd998w mTWLV() {
        return this.xINpNt2d;
    }

    public BigInteger q1ORKN() {
        return this.njNibPNp.egsKh();
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(5);
        w7Cnq5.eszJ2B0a(this.njNibPNp);
        w7Cnq5.eszJ2B0a(this.vo5p9AUA);
        w7Cnq5.eszJ2B0a(this.gmzPK);
        VI3TfJlk vI3TfJlk = this.zYD7SXW6;
        if (vI3TfJlk != null) {
            w7Cnq5.eszJ2B0a(vI3TfJlk);
        }
        LNd998w lNd998w = this.xINpNt2d;
        if (lNd998w != null) {
            w7Cnq5.eszJ2B0a(lNd998w);
        }
        return new FjjWA4N(w7Cnq5);
    }

    public BigInteger yxejkub() {
        return this.gmzPK.egsKh();
    }

    public BigInteger zDWsfFRp() {
        return this.vo5p9AUA.egsKh();
    }

    public AAnYcst(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, LNd998w lNd998w) {
        if (bigInteger == null) {
            throw new IllegalArgumentException("'p' cannot be null");
        }
        if (bigInteger2 == null) {
            throw new IllegalArgumentException("'g' cannot be null");
        }
        if (bigInteger3 == null) {
            throw new IllegalArgumentException("'q' cannot be null");
        }
        this.njNibPNp = new VI3TfJlk(bigInteger);
        this.vo5p9AUA = new VI3TfJlk(bigInteger2);
        this.gmzPK = new VI3TfJlk(bigInteger3);
        this.zYD7SXW6 = bigInteger4 != null ? new VI3TfJlk(bigInteger4) : null;
        this.xINpNt2d = lNd998w;
    }
}
