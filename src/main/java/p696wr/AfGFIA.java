package p696wr;

import p211gr.AliKj1I;
import p211gr.FjjWA4N;
import p211gr.JmXmcSi;
import p211gr.MCUSO;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.W7Cnq5;
import p211gr.XbU7b;

/* JADX INFO: loaded from: classes5.dex */
public class AfGFIA extends O5Z56VT6 {
    public final JmXmcSi njNibPNp;
    public final XbU7b vo5p9AUA;

    public AfGFIA(AliKj1I aliKj1I) {
        this.njNibPNp = JmXmcSi.sgXstV(aliKj1I.ceTXybVl(0));
        this.vo5p9AUA = p211gr.AfGFIA.hOK23P5(aliKj1I.ceTXybVl(1)).aNB31q();
    }

    public static AfGFIA zDWsfFRp(Object obj) {
        if (obj instanceof AfGFIA) {
            return (AfGFIA) obj;
        }
        if (obj != null) {
            return new AfGFIA(AliKj1I.egsKh(obj));
        }
        return null;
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
        w7Cnq5.eszJ2B0a(new MCUSO(true, 0, this.vo5p9AUA));
        return new FjjWA4N(w7Cnq5);
    }
}
