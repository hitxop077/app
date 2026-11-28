package p696wr;

import java.util.Enumeration;
import p211gr.AAnYcst;
import p211gr.AliKj1I;
import p211gr.FjjWA4N;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.W7Cnq5;
import p637ur.RFQ3AA8;

/* JADX INFO: loaded from: classes5.dex */
public class U080F extends O5Z56VT6 {
    public AAnYcst gmzPK;
    public QLaNltKD njNibPNp;
    public AAnYcst vo5p9AUA;
    public int xINpNt2d;
    public boolean zYD7SXW6 = false;

    public U080F(AliKj1I aliKj1I) {
        if (aliKj1I.size() != 3) {
            throw new IllegalArgumentException("sequence wrong size for CertificateList");
        }
        this.njNibPNp = QLaNltKD.ivfTYNl(aliKj1I.ceTXybVl(0));
        this.vo5p9AUA = AAnYcst.dUI84(aliKj1I.ceTXybVl(1));
        this.gmzPK = AAnYcst.egsKh(aliKj1I.ceTXybVl(2));
    }

    public static U080F zDWsfFRp(Object obj) {
        if (obj instanceof U080F) {
            return (U080F) obj;
        }
        if (obj != null) {
            return new U080F(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public int c1pvtY() {
        return this.njNibPNp.sMxPLer();
    }

    public FsJiNjAN dUI84() {
        return this.njNibPNp.qLLw0g();
    }

    @Override // p211gr.O5Z56VT6
    public int hashCode() {
        if (!this.zYD7SXW6) {
            this.xINpNt2d = super.hashCode();
            this.zYD7SXW6 = true;
        }
        return this.xINpNt2d;
    }

    public RFQ3AA8 ivfTYNl() {
        return this.njNibPNp.dUI84();
    }

    public QLaNltKD mTWLV() {
        return this.njNibPNp;
    }

    public AAnYcst q1ORKN() {
        return this.gmzPK;
    }

    public Enumeration qLLw0g() {
        return this.njNibPNp.q1ORKN();
    }

    public FsJiNjAN sMxPLer() {
        return this.njNibPNp.mTWLV();
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(3);
        w7Cnq5.eszJ2B0a(this.njNibPNp);
        w7Cnq5.eszJ2B0a(this.vo5p9AUA);
        w7Cnq5.eszJ2B0a(this.gmzPK);
        return new FjjWA4N(w7Cnq5);
    }

    public AAnYcst yxejkub() {
        return this.vo5p9AUA;
    }
}
