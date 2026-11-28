package p637ur;

import p211gr.AfGFIA;
import p211gr.AliKj1I;
import p211gr.FjjWA4N;
import p211gr.JmXmcSi;
import p211gr.N1vNRFSd;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.XbU7b;

/* JADX INFO: loaded from: classes5.dex */
public class RFQ3AA8 extends O5Z56VT6 implements N1vNRFSd {
    public static N1vNRFSd fdmP9GD = p667vr.RFQ3AA8.hOK23P5;
    public N1vNRFSd gmzPK;
    public boolean njNibPNp;
    public int vo5p9AUA;
    public FjjWA4N xINpNt2d;
    public AAnYcst[] zYD7SXW6;

    public RFQ3AA8(AliKj1I aliKj1I) {
        this(fdmP9GD, aliKj1I);
    }

    public static RFQ3AA8 dUI84(N1vNRFSd n1vNRFSd, Object obj) {
        if (obj instanceof RFQ3AA8) {
            return new RFQ3AA8(n1vNRFSd, (RFQ3AA8) obj);
        }
        if (obj != null) {
            return new RFQ3AA8(n1vNRFSd, AliKj1I.egsKh(obj));
        }
        return null;
    }

    public static RFQ3AA8 ivfTYNl(Object obj) {
        if (obj instanceof RFQ3AA8) {
            return (RFQ3AA8) obj;
        }
        if (obj != null) {
            return new RFQ3AA8(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public static RFQ3AA8 zDWsfFRp(AfGFIA afGFIA, boolean z10) {
        return ivfTYNl(AliKj1I.fk0tr(afGFIA, true));
    }

    @Override // p211gr.O5Z56VT6
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RFQ3AA8) && !(obj instanceof AliKj1I)) {
            return false;
        }
        if (toASN1Primitive().mTWLV(((XbU7b) obj).toASN1Primitive())) {
            return true;
        }
        try {
            return this.gmzPK.aXYSYCVY(this, ivfTYNl(obj));
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // p211gr.O5Z56VT6
    public int hashCode() {
        if (this.njNibPNp) {
            return this.vo5p9AUA;
        }
        this.njNibPNp = true;
        int iELbhX59K = this.gmzPK.eLbhX59K(this);
        this.vo5p9AUA = iELbhX59K;
        return iELbhX59K;
    }

    public AAnYcst[] q1ORKN(JmXmcSi jmXmcSi) {
        int length = this.zYD7SXW6.length;
        AAnYcst[] aAnYcstArr = new AAnYcst[length];
        int i10 = 0;
        int i11 = 0;
        while (true) {
            AAnYcst[] aAnYcstArr2 = this.zYD7SXW6;
            if (i10 == aAnYcstArr2.length) {
                break;
            }
            AAnYcst aAnYcst = aAnYcstArr2[i10];
            if (aAnYcst.zDWsfFRp(jmXmcSi)) {
                aAnYcstArr[i11] = aAnYcst;
                i11++;
            }
            i10++;
        }
        if (i11 >= length) {
            return aAnYcstArr;
        }
        AAnYcst[] aAnYcstArr3 = new AAnYcst[i11];
        System.arraycopy(aAnYcstArr, 0, aAnYcstArr3, 0, i11);
        return aAnYcstArr3;
    }

    public AAnYcst[] qLLw0g() {
        return (AAnYcst[]) this.zYD7SXW6.clone();
    }

    public int size() {
        return this.zYD7SXW6.length;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        return this.xINpNt2d;
    }

    public String toString() {
        return this.gmzPK.osx7Pl0E(this);
    }

    public RFQ3AA8(String str) {
        this(fdmP9GD, str);
    }

    public RFQ3AA8(N1vNRFSd n1vNRFSd, AliKj1I aliKj1I) {
        int size = aliKj1I.size();
        this.gmzPK = n1vNRFSd;
        this.zYD7SXW6 = new AAnYcst[size];
        boolean z10 = true;
        for (int i10 = 0; i10 < size; i10++) {
            XbU7b xbU7bCeTXybVl = aliKj1I.ceTXybVl(i10);
            AAnYcst aAnYcstDUI84 = AAnYcst.dUI84(xbU7bCeTXybVl);
            z10 &= aAnYcstDUI84 == xbU7bCeTXybVl;
            this.zYD7SXW6[i10] = aAnYcstDUI84;
        }
        this.xINpNt2d = z10 ? FjjWA4N.sVizei(aliKj1I) : new FjjWA4N(this.zYD7SXW6);
    }

    public RFQ3AA8(N1vNRFSd n1vNRFSd, String str) {
        this(n1vNRFSd.eszJ2B0a(str));
        this.gmzPK = n1vNRFSd;
    }

    public RFQ3AA8(N1vNRFSd n1vNRFSd, RFQ3AA8 rfq3aa8) {
        this.gmzPK = n1vNRFSd;
        this.zYD7SXW6 = rfq3aa8.zYD7SXW6;
        this.xINpNt2d = rfq3aa8.xINpNt2d;
    }

    public RFQ3AA8(N1vNRFSd n1vNRFSd, AAnYcst[] aAnYcstArr) {
        this.gmzPK = n1vNRFSd;
        this.zYD7SXW6 = (AAnYcst[]) aAnYcstArr.clone();
        this.xINpNt2d = new FjjWA4N(this.zYD7SXW6);
    }

    public RFQ3AA8(AAnYcst[] aAnYcstArr) {
        this(fdmP9GD, aAnYcstArr);
    }
}
