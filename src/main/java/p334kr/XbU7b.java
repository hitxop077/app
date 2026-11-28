package p334kr;

import p211gr.AliKj1I;
import p211gr.FjjWA4N;
import p211gr.JmXmcSi;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.W7Cnq5;
import p304js.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class XbU7b extends O5Z56VT6 {
    public JmXmcSi gmzPK;
    public JmXmcSi njNibPNp;
    public JmXmcSi vo5p9AUA;

    public XbU7b(JmXmcSi jmXmcSi, JmXmcSi jmXmcSi2) {
        this.njNibPNp = jmXmcSi;
        this.vo5p9AUA = jmXmcSi2;
        this.gmzPK = null;
    }

    public static XbU7b dUI84(Object obj) {
        if (obj instanceof XbU7b) {
            return (XbU7b) obj;
        }
        if (obj != null) {
            return new XbU7b(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public JmXmcSi ivfTYNl() {
        return this.gmzPK;
    }

    public JmXmcSi qLLw0g() {
        return this.njNibPNp;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(3);
        w7Cnq5.eszJ2B0a(this.njNibPNp);
        JmXmcSi jmXmcSi = this.vo5p9AUA;
        if (jmXmcSi != null) {
            w7Cnq5.eszJ2B0a(jmXmcSi);
        }
        JmXmcSi jmXmcSi2 = this.gmzPK;
        if (jmXmcSi2 != null) {
            w7Cnq5.eszJ2B0a(jmXmcSi2);
        }
        return new FjjWA4N(w7Cnq5);
    }

    public JmXmcSi zDWsfFRp() {
        return this.vo5p9AUA;
    }

    public XbU7b(JmXmcSi jmXmcSi, JmXmcSi jmXmcSi2, JmXmcSi jmXmcSi3) {
        this.njNibPNp = jmXmcSi;
        this.vo5p9AUA = jmXmcSi2;
        this.gmzPK = jmXmcSi3;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x001d  */
    public XbU7b(AliKj1I aliKj1I) {
        JmXmcSi jmXmcSiSgXstV = JmXmcSi.sgXstV(aliKj1I.ceTXybVl(0));
        this.njNibPNp = jmXmcSiSgXstV;
        if (jmXmcSiSgXstV.mTWLV(MY3jR.yxejkub)) {
            if (aliKj1I.size() > 1) {
                this.vo5p9AUA = JmXmcSi.sgXstV(aliKj1I.ceTXybVl(1));
            }
        } else if (this.njNibPNp.mTWLV(MY3jR.mTWLV) || this.njNibPNp.mTWLV(MY3jR.rJCQt16) || this.njNibPNp.mTWLV(MY3jR.jAM6dcNA)) {
            if (aliKj1I.size() > 1) {
                throw new IllegalArgumentException("digestParamSet expected to be absent");
            }
        } else if (aliKj1I.size() > 1) {
            this.vo5p9AUA = JmXmcSi.sgXstV(aliKj1I.ceTXybVl(1));
        }
        if (aliKj1I.size() > 2) {
            this.gmzPK = (JmXmcSi) aliKj1I.ceTXybVl(2);
        }
    }
}
