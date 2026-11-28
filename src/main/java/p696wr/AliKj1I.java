package p696wr;

import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p211gr.AAnYcst;
import p211gr.AfGFIA;
import p211gr.LNd998w;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p497q7.SFMiYa;
import wt.AXWzg4r;

/* JADX INFO: loaded from: classes5.dex */
public class AliKj1I extends O5Z56VT6 {
    public boolean fdmP9GD;
    public boolean gmzPK;
    public AXWzg4r njNibPNp;
    public boolean vo5p9AUA;
    public p211gr.AliKj1I vskcqLTQ;
    public boolean xINpNt2d;
    public QChIE25g zYD7SXW6;

    public AliKj1I(p211gr.AliKj1I aliKj1I) {
        this.vskcqLTQ = aliKj1I;
        for (int i10 = 0; i10 != aliKj1I.size(); i10++) {
            AfGFIA afGFIAHOK23P5 = AfGFIA.hOK23P5(aliKj1I.ceTXybVl(i10));
            int iKOOHmYh = afGFIAHOK23P5.kOOHmYh();
            if (iKOOHmYh == 0) {
                this.njNibPNp = AXWzg4r.ivfTYNl(afGFIAHOK23P5, true);
            } else if (iKOOHmYh == 1) {
                this.vo5p9AUA = LNd998w.wtGiK9b(afGFIAHOK23P5, false).ceTXybVl();
            } else if (iKOOHmYh == 2) {
                this.gmzPK = LNd998w.wtGiK9b(afGFIAHOK23P5, false).ceTXybVl();
            } else if (iKOOHmYh == 3) {
                this.zYD7SXW6 = new QChIE25g(AAnYcst.fk0tr(afGFIAHOK23P5, false));
            } else if (iKOOHmYh == 4) {
                this.xINpNt2d = LNd998w.wtGiK9b(afGFIAHOK23P5, false).ceTXybVl();
            } else {
                if (iKOOHmYh != 5) {
                    throw new IllegalArgumentException("unknown tag in IssuingDistributionPoint");
                }
                this.fdmP9GD = LNd998w.wtGiK9b(afGFIAHOK23P5, false).ceTXybVl();
            }
        }
    }

    public static AliKj1I qLLw0g(Object obj) {
        if (obj instanceof AliKj1I) {
            return (AliKj1I) obj;
        }
        if (obj != null) {
            return new AliKj1I(p211gr.AliKj1I.egsKh(obj));
        }
        return null;
    }

    private void zDWsfFRp(StringBuffer stringBuffer, String str, String str2, String str3) {
        stringBuffer.append("    ");
        stringBuffer.append(str2);
        stringBuffer.append(SFMiYa.COLON);
        stringBuffer.append(str);
        stringBuffer.append("    ");
        stringBuffer.append("    ");
        stringBuffer.append(str3);
        stringBuffer.append(str);
    }

    public boolean c1pvtY() {
        return this.vo5p9AUA;
    }

    public AXWzg4r dUI84() {
        return this.njNibPNp;
    }

    public final String ivfTYNl(boolean z10) {
        return z10 ? "true" : SDKConstants.FALSE;
    }

    public boolean mTWLV() {
        return this.fdmP9GD;
    }

    public QChIE25g q1ORKN() {
        return this.zYD7SXW6;
    }

    public boolean sMxPLer() {
        return this.gmzPK;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        return this.vskcqLTQ;
    }

    public String toString() {
        String strZDWsfFRp = AXWzg4r.zDWsfFRp();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("IssuingDistributionPoint: [");
        stringBuffer.append(strZDWsfFRp);
        AXWzg4r aXWzg4r = this.njNibPNp;
        if (aXWzg4r != null) {
            zDWsfFRp(stringBuffer, strZDWsfFRp, "distributionPoint", aXWzg4r.toString());
        }
        boolean z10 = this.vo5p9AUA;
        if (z10) {
            zDWsfFRp(stringBuffer, strZDWsfFRp, "onlyContainsUserCerts", ivfTYNl(z10));
        }
        boolean z11 = this.gmzPK;
        if (z11) {
            zDWsfFRp(stringBuffer, strZDWsfFRp, "onlyContainsCACerts", ivfTYNl(z11));
        }
        QChIE25g qChIE25g = this.zYD7SXW6;
        if (qChIE25g != null) {
            zDWsfFRp(stringBuffer, strZDWsfFRp, "onlySomeReasons", qChIE25g.toString());
        }
        boolean z12 = this.fdmP9GD;
        if (z12) {
            zDWsfFRp(stringBuffer, strZDWsfFRp, "onlyContainsAttributeCerts", ivfTYNl(z12));
        }
        boolean z13 = this.xINpNt2d;
        if (z13) {
            zDWsfFRp(stringBuffer, strZDWsfFRp, "indirectCRL", ivfTYNl(z13));
        }
        stringBuffer.append("]");
        stringBuffer.append(strZDWsfFRp);
        return stringBuffer.toString();
    }

    public boolean yxejkub() {
        return this.xINpNt2d;
    }
}
