package p486pr;

import java.math.BigInteger;
import java.util.Enumeration;
import p211gr.AliKj1I;
import p211gr.BcXKTU;
import p211gr.FjjWA4N;
import p211gr.Jg4Z0Io9;
import p211gr.O5Z56VT6;
import p211gr.ROakya;
import p211gr.RkdvoZ;
import p211gr.VI3TfJlk;
import p211gr.W7Cnq5;
import p696wr.AAnYcst;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class Bv3FS extends O5Z56VT6 {
    public static final AAnYcst xINpNt2d = new AAnYcst(SFMiYa.yRhi0ouT, ROakya.vo5p9AUA);
    public final VI3TfJlk gmzPK;
    public final Jg4Z0Io9 njNibPNp;
    public final VI3TfJlk vo5p9AUA;
    public final AAnYcst zYD7SXW6;

    public Bv3FS(AliKj1I aliKj1I) {
        Enumeration enumerationD3penA = aliKj1I.d3penA();
        this.njNibPNp = (Jg4Z0Io9) enumerationD3penA.nextElement();
        this.vo5p9AUA = (VI3TfJlk) enumerationD3penA.nextElement();
        if (!enumerationD3penA.hasMoreElements()) {
            this.gmzPK = null;
            this.zYD7SXW6 = null;
            return;
        }
        Object objNextElement = enumerationD3penA.nextElement();
        if (objNextElement instanceof VI3TfJlk) {
            this.gmzPK = VI3TfJlk.fk0tr(objNextElement);
            objNextElement = enumerationD3penA.hasMoreElements() ? enumerationD3penA.nextElement() : null;
        } else {
            this.gmzPK = null;
        }
        if (objNextElement != null) {
            this.zYD7SXW6 = AAnYcst.dUI84(objNextElement);
        } else {
            this.zYD7SXW6 = null;
        }
    }

    public static Bv3FS zDWsfFRp(Object obj) {
        if (obj instanceof Bv3FS) {
            return (Bv3FS) obj;
        }
        if (obj != null) {
            return new Bv3FS(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public BigInteger dUI84() {
        VI3TfJlk vI3TfJlk = this.gmzPK;
        if (vI3TfJlk != null) {
            return vI3TfJlk.ceTXybVl();
        }
        return null;
    }

    public BigInteger ivfTYNl() {
        return this.vo5p9AUA.ceTXybVl();
    }

    public byte[] q1ORKN() {
        return MY3jR.oZ7qYn(this.njNibPNp.egsKh());
    }

    public AAnYcst qLLw0g() {
        AAnYcst aAnYcst = this.zYD7SXW6;
        return aAnYcst != null ? aAnYcst : xINpNt2d;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(4);
        w7Cnq5.eszJ2B0a(this.njNibPNp);
        w7Cnq5.eszJ2B0a(this.vo5p9AUA);
        VI3TfJlk vI3TfJlk = this.gmzPK;
        if (vI3TfJlk != null) {
            w7Cnq5.eszJ2B0a(vI3TfJlk);
        }
        AAnYcst aAnYcst = this.zYD7SXW6;
        if (aAnYcst != null && !aAnYcst.equals(xINpNt2d)) {
            w7Cnq5.eszJ2B0a(this.zYD7SXW6);
        }
        return new FjjWA4N(w7Cnq5);
    }

    public boolean yxejkub() {
        AAnYcst aAnYcst = this.zYD7SXW6;
        return aAnYcst == null || aAnYcst.equals(xINpNt2d);
    }

    public Bv3FS(byte[] bArr, int i10) {
        this(bArr, i10, 0);
    }

    public Bv3FS(byte[] bArr, int i10, int i11) {
        this(bArr, i10, i11, null);
    }

    public Bv3FS(byte[] bArr, int i10, int i11, AAnYcst aAnYcst) {
        this.njNibPNp = new BcXKTU(MY3jR.oZ7qYn(bArr));
        this.vo5p9AUA = new VI3TfJlk(i10);
        this.gmzPK = i11 > 0 ? new VI3TfJlk(i11) : null;
        this.zYD7SXW6 = aAnYcst;
    }
}
