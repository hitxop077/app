package p696wr;

import p211gr.AliKj1I;
import p211gr.FjjWA4N;
import p211gr.ItX6BnZf;
import p211gr.JmXmcSi;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.W7Cnq5;

/* JADX INFO: loaded from: classes5.dex */
public class N1vNRFSd extends O5Z56VT6 {
    public JmXmcSi njNibPNp;
    public ItX6BnZf vo5p9AUA;

    public N1vNRFSd(AliKj1I aliKj1I) {
        if (aliKj1I.size() == 2) {
            this.njNibPNp = JmXmcSi.sgXstV(aliKj1I.ceTXybVl(0));
            this.vo5p9AUA = ItX6BnZf.fk0tr(aliKj1I.ceTXybVl(1));
        } else {
            throw new IllegalArgumentException("Bad sequence size: " + aliKj1I.size());
        }
    }

    public static N1vNRFSd ivfTYNl(Object obj) {
        if (obj instanceof N1vNRFSd) {
            return (N1vNRFSd) obj;
        }
        if (obj != null) {
            return new N1vNRFSd(AliKj1I.egsKh(obj));
        }
        return null;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(2);
        w7Cnq5.eszJ2B0a(this.njNibPNp);
        w7Cnq5.eszJ2B0a(this.vo5p9AUA);
        return new FjjWA4N(w7Cnq5);
    }

    public JmXmcSi zDWsfFRp() {
        return new JmXmcSi(this.njNibPNp.d3penA());
    }
}
