package p696wr;

import java.util.Enumeration;
import p211gr.AAnYcst;
import p211gr.AliKj1I;
import p211gr.CuakH3s9;
import p211gr.FjjWA4N;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.W7Cnq5;
import p211gr.XbU7b;

/* JADX INFO: loaded from: classes5.dex */
public class O0DWnU extends O5Z56VT6 {
    public AAnYcst njNibPNp;
    public AAnYcst vo5p9AUA;

    public O0DWnU(AliKj1I aliKj1I) {
        if (aliKj1I.size() == 2) {
            Enumeration enumerationD3penA = aliKj1I.d3penA();
            this.njNibPNp = AAnYcst.dUI84(enumerationD3penA.nextElement());
            this.vo5p9AUA = AAnYcst.egsKh(enumerationD3penA.nextElement());
        } else {
            throw new IllegalArgumentException("Bad sequence size: " + aliKj1I.size());
        }
    }

    public static O0DWnU ivfTYNl(Object obj) {
        if (obj instanceof O0DWnU) {
            return (O0DWnU) obj;
        }
        if (obj != null) {
            return new O0DWnU(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public AAnYcst dUI84() {
        return this.vo5p9AUA;
    }

    public RkdvoZ qLLw0g() {
        return RkdvoZ.sMxPLer(this.vo5p9AUA.ceTXybVl());
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(2);
        w7Cnq5.eszJ2B0a(this.njNibPNp);
        w7Cnq5.eszJ2B0a(this.vo5p9AUA);
        return new FjjWA4N(w7Cnq5);
    }

    public AAnYcst zDWsfFRp() {
        return this.njNibPNp;
    }

    public O0DWnU(AAnYcst aAnYcst, AAnYcst aAnYcst2) {
        this.vo5p9AUA = aAnYcst2;
        this.njNibPNp = aAnYcst;
    }

    public O0DWnU(AAnYcst aAnYcst, XbU7b xbU7b) {
        this.vo5p9AUA = new CuakH3s9(xbU7b);
        this.njNibPNp = aAnYcst;
    }

    public O0DWnU(AAnYcst aAnYcst, byte[] bArr) {
        this.vo5p9AUA = new CuakH3s9(bArr);
        this.njNibPNp = aAnYcst;
    }
}
