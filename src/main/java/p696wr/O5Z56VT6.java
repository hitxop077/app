package p696wr;

import p211gr.AAnYcst;
import p211gr.AfGFIA;
import p211gr.AliKj1I;
import p211gr.FjjWA4N;
import p211gr.MCUSO;
import p211gr.RkdvoZ;
import p211gr.W7Cnq5;
import p497q7.SFMiYa;
import wt.AXWzg4r;

/* JADX INFO: loaded from: classes5.dex */
public class O5Z56VT6 extends p211gr.O5Z56VT6 {
    public LksRT6 gmzPK;
    public AXWzg4r njNibPNp;
    public QChIE25g vo5p9AUA;

    public O5Z56VT6(AliKj1I aliKj1I) {
        for (int i10 = 0; i10 != aliKj1I.size(); i10++) {
            AfGFIA afGFIAHOK23P5 = AfGFIA.hOK23P5(aliKj1I.ceTXybVl(i10));
            int iKOOHmYh = afGFIAHOK23P5.kOOHmYh();
            if (iKOOHmYh == 0) {
                this.njNibPNp = AXWzg4r.ivfTYNl(afGFIAHOK23P5, true);
            } else if (iKOOHmYh == 1) {
                this.vo5p9AUA = new QChIE25g(AAnYcst.fk0tr(afGFIAHOK23P5, false));
            } else {
                if (iKOOHmYh != 2) {
                    throw new IllegalArgumentException("Unknown tag encountered in structure: " + afGFIAHOK23P5.kOOHmYh());
                }
                this.gmzPK = LksRT6.ivfTYNl(afGFIAHOK23P5, false);
            }
        }
    }

    public static O5Z56VT6 qLLw0g(Object obj) {
        if (obj == null || (obj instanceof O5Z56VT6)) {
            return (O5Z56VT6) obj;
        }
        if (obj instanceof AliKj1I) {
            return new O5Z56VT6((AliKj1I) obj);
        }
        throw new IllegalArgumentException("Invalid DistributionPoint: " + obj.getClass().getName());
    }

    public AXWzg4r dUI84() {
        return this.njNibPNp;
    }

    public LksRT6 ivfTYNl() {
        return this.gmzPK;
    }

    public QChIE25g q1ORKN() {
        return this.vo5p9AUA;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(3);
        AXWzg4r aXWzg4r = this.njNibPNp;
        if (aXWzg4r != null) {
            w7Cnq5.eszJ2B0a(new MCUSO(0, aXWzg4r));
        }
        QChIE25g qChIE25g = this.vo5p9AUA;
        if (qChIE25g != null) {
            w7Cnq5.eszJ2B0a(new MCUSO(false, 1, qChIE25g));
        }
        LksRT6 lksRT6 = this.gmzPK;
        if (lksRT6 != null) {
            w7Cnq5.eszJ2B0a(new MCUSO(false, 2, lksRT6));
        }
        return new FjjWA4N(w7Cnq5);
    }

    public String toString() {
        String strZDWsfFRp = AXWzg4r.zDWsfFRp();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("DistributionPoint: [");
        stringBuffer.append(strZDWsfFRp);
        AXWzg4r aXWzg4r = this.njNibPNp;
        if (aXWzg4r != null) {
            zDWsfFRp(stringBuffer, strZDWsfFRp, "distributionPoint", aXWzg4r.toString());
        }
        QChIE25g qChIE25g = this.vo5p9AUA;
        if (qChIE25g != null) {
            zDWsfFRp(stringBuffer, strZDWsfFRp, "reasons", qChIE25g.toString());
        }
        LksRT6 lksRT6 = this.gmzPK;
        if (lksRT6 != null) {
            zDWsfFRp(stringBuffer, strZDWsfFRp, "cRLIssuer", lksRT6.toString());
        }
        stringBuffer.append("]");
        stringBuffer.append(strZDWsfFRp);
        return stringBuffer.toString();
    }

    public final void zDWsfFRp(StringBuffer stringBuffer, String str, String str2, String str3) {
        stringBuffer.append("    ");
        stringBuffer.append(str2);
        stringBuffer.append(SFMiYa.COLON);
        stringBuffer.append(str);
        stringBuffer.append("    ");
        stringBuffer.append("    ");
        stringBuffer.append(str3);
        stringBuffer.append(str);
    }

    public O5Z56VT6(AXWzg4r aXWzg4r, QChIE25g qChIE25g, LksRT6 lksRT6) {
        this.njNibPNp = aXWzg4r;
        this.vo5p9AUA = qChIE25g;
        this.gmzPK = lksRT6;
    }
}
