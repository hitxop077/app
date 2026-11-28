package p696wr;

import p211gr.AliKj1I;
import p211gr.FjjWA4N;
import p211gr.JmXmcSi;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.W7Cnq5;

/* JADX INFO: loaded from: classes5.dex */
public class MY3jR extends O5Z56VT6 {
    public static final JmXmcSi gmzPK = new JmXmcSi("1.3.6.1.5.5.7.48.2");
    public static final JmXmcSi zYD7SXW6 = new JmXmcSi("1.3.6.1.5.5.7.48.1");
    public JmXmcSi njNibPNp;
    public H8UuVVi vo5p9AUA;

    public MY3jR(AliKj1I aliKj1I) {
        this.njNibPNp = null;
        this.vo5p9AUA = null;
        if (aliKj1I.size() != 2) {
            throw new IllegalArgumentException("wrong number of elements in sequence");
        }
        this.njNibPNp = JmXmcSi.sgXstV(aliKj1I.ceTXybVl(0));
        this.vo5p9AUA = H8UuVVi.ivfTYNl(aliKj1I.ceTXybVl(1));
    }

    public static MY3jR dUI84(Object obj) {
        if (obj instanceof MY3jR) {
            return (MY3jR) obj;
        }
        if (obj != null) {
            return new MY3jR(AliKj1I.egsKh(obj));
        }
        return null;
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

    public String toString() {
        return "AccessDescription: Oid(" + this.njNibPNp.d3penA() + ")";
    }

    public H8UuVVi zDWsfFRp() {
        return this.vo5p9AUA;
    }
}
