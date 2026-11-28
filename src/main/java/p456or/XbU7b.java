package p456or;

import p211gr.AfGFIA;
import p211gr.AliKj1I;
import p211gr.FjjWA4N;
import p211gr.MCUSO;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.W7Cnq5;

/* JADX INFO: loaded from: classes5.dex */
public class XbU7b extends O5Z56VT6 {
    public W7Cnq5 njNibPNp;
    public JQAVH vo5p9AUA;

    public XbU7b(AliKj1I aliKj1I) {
        this.njNibPNp = W7Cnq5.zDWsfFRp(aliKj1I.ceTXybVl(0));
        if (aliKj1I.size() == 2) {
            this.vo5p9AUA = JQAVH.zDWsfFRp((AfGFIA) aliKj1I.ceTXybVl(1), true);
        }
    }

    public static XbU7b zDWsfFRp(Object obj) {
        if (obj instanceof XbU7b) {
            return (XbU7b) obj;
        }
        if (obj != null) {
            return new XbU7b(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public W7Cnq5 dUI84() {
        return this.njNibPNp;
    }

    public JQAVH ivfTYNl() {
        return this.vo5p9AUA;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(2);
        w7Cnq5.eszJ2B0a(this.njNibPNp);
        JQAVH jqavh = this.vo5p9AUA;
        if (jqavh != null) {
            w7Cnq5.eszJ2B0a(new MCUSO(true, 0, jqavh));
        }
        return new FjjWA4N(w7Cnq5);
    }
}
