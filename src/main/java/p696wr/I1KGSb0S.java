package p696wr;

import p211gr.AliKj1I;
import p211gr.FjjWA4N;
import p211gr.JmXmcSi;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.W7Cnq5;

/* JADX INFO: loaded from: classes5.dex */
public class I1KGSb0S extends O5Z56VT6 {
    public JmXmcSi njNibPNp;
    public AliKj1I vo5p9AUA;

    public I1KGSb0S(AliKj1I aliKj1I) {
        if (aliKj1I.size() < 1 || aliKj1I.size() > 2) {
            throw new IllegalArgumentException("Bad sequence size: " + aliKj1I.size());
        }
        this.njNibPNp = JmXmcSi.sgXstV(aliKj1I.ceTXybVl(0));
        if (aliKj1I.size() > 1) {
            this.vo5p9AUA = AliKj1I.egsKh(aliKj1I.ceTXybVl(1));
        }
    }

    public static I1KGSb0S zDWsfFRp(Object obj) {
        return (obj == null || (obj instanceof I1KGSb0S)) ? (I1KGSb0S) obj : new I1KGSb0S(AliKj1I.egsKh(obj));
    }

    public AliKj1I dUI84() {
        return this.vo5p9AUA;
    }

    public JmXmcSi ivfTYNl() {
        return this.njNibPNp;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(2);
        w7Cnq5.eszJ2B0a(this.njNibPNp);
        AliKj1I aliKj1I = this.vo5p9AUA;
        if (aliKj1I != null) {
            w7Cnq5.eszJ2B0a(aliKj1I);
        }
        return new FjjWA4N(w7Cnq5);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Policy information: ");
        stringBuffer.append(this.njNibPNp);
        if (this.vo5p9AUA != null) {
            StringBuffer stringBuffer2 = new StringBuffer();
            for (int i10 = 0; i10 < this.vo5p9AUA.size(); i10++) {
                if (stringBuffer2.length() != 0) {
                    stringBuffer2.append(", ");
                }
                stringBuffer2.append(UjGBKKw.zDWsfFRp(this.vo5p9AUA.ceTXybVl(i10)));
            }
            stringBuffer.append("[");
            stringBuffer.append(stringBuffer2);
            stringBuffer.append("]");
        }
        return stringBuffer.toString();
    }
}
