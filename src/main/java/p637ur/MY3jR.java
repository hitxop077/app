package p637ur;

import p211gr.AliKj1I;
import p211gr.FjjWA4N;
import p211gr.JmXmcSi;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.W7Cnq5;
import p211gr.XbU7b;

/* JADX INFO: loaded from: classes5.dex */
public class MY3jR extends O5Z56VT6 {
    public JmXmcSi njNibPNp;
    public XbU7b vo5p9AUA;

    public MY3jR(JmXmcSi jmXmcSi, XbU7b xbU7b) {
        this.njNibPNp = jmXmcSi;
        this.vo5p9AUA = xbU7b;
    }

    public static MY3jR zDWsfFRp(Object obj) {
        if (obj instanceof MY3jR) {
            return (MY3jR) obj;
        }
        if (obj != null) {
            return new MY3jR(AliKj1I.egsKh(obj));
        }
        throw new IllegalArgumentException("null value in getInstance()");
    }

    public XbU7b dUI84() {
        return this.vo5p9AUA;
    }

    public JmXmcSi ivfTYNl() {
        return this.njNibPNp;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(2);
        w7Cnq5.eszJ2B0a(this.njNibPNp);
        w7Cnq5.eszJ2B0a(this.vo5p9AUA);
        return new FjjWA4N(w7Cnq5);
    }

    public MY3jR(AliKj1I aliKj1I) {
        this.njNibPNp = (JmXmcSi) aliKj1I.ceTXybVl(0);
        this.vo5p9AUA = aliKj1I.ceTXybVl(1);
    }
}
