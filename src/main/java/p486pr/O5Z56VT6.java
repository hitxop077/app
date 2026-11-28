package p486pr;

import java.math.BigInteger;
import java.util.Enumeration;
import p211gr.AliKj1I;
import p211gr.FjjWA4N;
import p211gr.RkdvoZ;
import p211gr.VI3TfJlk;
import p211gr.W7Cnq5;

/* JADX INFO: loaded from: classes5.dex */
public class O5Z56VT6 extends p211gr.O5Z56VT6 {
    public BigInteger dNE3s;
    public BigInteger fdmP9GD;
    public BigInteger gmzPK;
    public AliKj1I i2VlO;
    public BigInteger njNibPNp;
    public BigInteger pz7TsV;
    public BigInteger vo5p9AUA;
    public BigInteger vskcqLTQ;
    public BigInteger xINpNt2d;
    public BigInteger zYD7SXW6;

    public O5Z56VT6(AliKj1I aliKj1I) {
        this.i2VlO = null;
        Enumeration enumerationD3penA = aliKj1I.d3penA();
        VI3TfJlk vI3TfJlk = (VI3TfJlk) enumerationD3penA.nextElement();
        int iANB31q = vI3TfJlk.aNB31q();
        if (iANB31q < 0 || iANB31q > 1) {
            throw new IllegalArgumentException("wrong version for RSA private key");
        }
        this.njNibPNp = vI3TfJlk.ceTXybVl();
        this.vo5p9AUA = ((VI3TfJlk) enumerationD3penA.nextElement()).ceTXybVl();
        this.gmzPK = ((VI3TfJlk) enumerationD3penA.nextElement()).ceTXybVl();
        this.zYD7SXW6 = ((VI3TfJlk) enumerationD3penA.nextElement()).ceTXybVl();
        this.xINpNt2d = ((VI3TfJlk) enumerationD3penA.nextElement()).ceTXybVl();
        this.fdmP9GD = ((VI3TfJlk) enumerationD3penA.nextElement()).ceTXybVl();
        this.vskcqLTQ = ((VI3TfJlk) enumerationD3penA.nextElement()).ceTXybVl();
        this.pz7TsV = ((VI3TfJlk) enumerationD3penA.nextElement()).ceTXybVl();
        this.dNE3s = ((VI3TfJlk) enumerationD3penA.nextElement()).ceTXybVl();
        if (enumerationD3penA.hasMoreElements()) {
            this.i2VlO = (AliKj1I) enumerationD3penA.nextElement();
        }
    }

    public static O5Z56VT6 qLLw0g(Object obj) {
        if (obj instanceof O5Z56VT6) {
            return (O5Z56VT6) obj;
        }
        if (obj != null) {
            return new O5Z56VT6(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public BigInteger c1pvtY() {
        return this.gmzPK;
    }

    public BigInteger dUI84() {
        return this.pz7TsV;
    }

    public BigInteger ivfTYNl() {
        return this.vskcqLTQ;
    }

    public BigInteger mTWLV() {
        return this.fdmP9GD;
    }

    public BigInteger q1ORKN() {
        return this.vo5p9AUA;
    }

    public BigInteger sMxPLer() {
        return this.zYD7SXW6;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(10);
        w7Cnq5.eszJ2B0a(new VI3TfJlk(this.njNibPNp));
        w7Cnq5.eszJ2B0a(new VI3TfJlk(q1ORKN()));
        w7Cnq5.eszJ2B0a(new VI3TfJlk(c1pvtY()));
        w7Cnq5.eszJ2B0a(new VI3TfJlk(sMxPLer()));
        w7Cnq5.eszJ2B0a(new VI3TfJlk(yxejkub()));
        w7Cnq5.eszJ2B0a(new VI3TfJlk(mTWLV()));
        w7Cnq5.eszJ2B0a(new VI3TfJlk(ivfTYNl()));
        w7Cnq5.eszJ2B0a(new VI3TfJlk(dUI84()));
        w7Cnq5.eszJ2B0a(new VI3TfJlk(zDWsfFRp()));
        AliKj1I aliKj1I = this.i2VlO;
        if (aliKj1I != null) {
            w7Cnq5.eszJ2B0a(aliKj1I);
        }
        return new FjjWA4N(w7Cnq5);
    }

    public BigInteger yxejkub() {
        return this.xINpNt2d;
    }

    public BigInteger zDWsfFRp() {
        return this.dNE3s;
    }

    public O5Z56VT6(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger bigInteger5, BigInteger bigInteger6, BigInteger bigInteger7, BigInteger bigInteger8) {
        this.i2VlO = null;
        this.njNibPNp = BigInteger.valueOf(0L);
        this.vo5p9AUA = bigInteger;
        this.gmzPK = bigInteger2;
        this.zYD7SXW6 = bigInteger3;
        this.xINpNt2d = bigInteger4;
        this.fdmP9GD = bigInteger5;
        this.vskcqLTQ = bigInteger6;
        this.pz7TsV = bigInteger7;
        this.dNE3s = bigInteger8;
    }
}
