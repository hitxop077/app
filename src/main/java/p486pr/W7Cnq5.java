package p486pr;

import p211gr.AliKj1I;
import p211gr.JmXmcSi;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.XbU7b;
import p696wr.AAnYcst;

/* JADX INFO: loaded from: classes5.dex */
public class W7Cnq5 extends O5Z56VT6 {
    public AAnYcst njNibPNp;

    public W7Cnq5(JmXmcSi jmXmcSi) {
        this.njNibPNp = new AAnYcst(jmXmcSi);
    }

    public static W7Cnq5 ivfTYNl(Object obj) {
        if (obj instanceof W7Cnq5) {
            return (W7Cnq5) obj;
        }
        if (obj != null) {
            return new W7Cnq5(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public XbU7b dUI84() {
        return this.njNibPNp.qLLw0g();
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        return this.njNibPNp.toASN1Primitive();
    }

    public JmXmcSi zDWsfFRp() {
        return this.njNibPNp.zDWsfFRp();
    }

    public W7Cnq5(JmXmcSi jmXmcSi, XbU7b xbU7b) {
        this.njNibPNp = new AAnYcst(jmXmcSi, xbU7b);
    }

    public W7Cnq5(AliKj1I aliKj1I) {
        this.njNibPNp = AAnYcst.dUI84(aliKj1I);
    }
}
