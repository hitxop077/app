package p696wr;

import p211gr.AAnYcst;
import p211gr.AliKj1I;
import p211gr.FjjWA4N;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.W7Cnq5;

/* JADX INFO: loaded from: classes5.dex */
public class XbU7b extends O5Z56VT6 {
    public AAnYcst gmzPK;
    public W7Cnq5 njNibPNp;
    public AAnYcst vo5p9AUA;

    public XbU7b(AliKj1I aliKj1I) {
        if (aliKj1I.size() == 3) {
            this.njNibPNp = W7Cnq5.q1ORKN(aliKj1I.ceTXybVl(0));
            this.vo5p9AUA = AAnYcst.dUI84(aliKj1I.ceTXybVl(1));
            this.gmzPK = AAnYcst.egsKh(aliKj1I.ceTXybVl(2));
        } else {
            throw new IllegalArgumentException("Bad sequence size: " + aliKj1I.size());
        }
    }

    public static XbU7b ivfTYNl(Object obj) {
        if (obj instanceof XbU7b) {
            return (XbU7b) obj;
        }
        if (obj != null) {
            return new XbU7b(AliKj1I.egsKh(obj));
        }
        return null;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(3);
        w7Cnq5.eszJ2B0a(this.njNibPNp);
        w7Cnq5.eszJ2B0a(this.vo5p9AUA);
        w7Cnq5.eszJ2B0a(this.gmzPK);
        return new FjjWA4N(w7Cnq5);
    }

    public W7Cnq5 zDWsfFRp() {
        return this.njNibPNp;
    }
}
