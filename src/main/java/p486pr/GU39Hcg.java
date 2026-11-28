package p486pr;

import p211gr.AliKj1I;
import p211gr.JmXmcSi;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.XbU7b;
import p696wr.AAnYcst;

/* JADX INFO: loaded from: classes5.dex */
public class GU39Hcg extends O5Z56VT6 {
    public AAnYcst njNibPNp;

    public GU39Hcg(JmXmcSi jmXmcSi, XbU7b xbU7b) {
        this.njNibPNp = new AAnYcst(jmXmcSi, xbU7b);
    }

    public static GU39Hcg ivfTYNl(Object obj) {
        if (obj instanceof GU39Hcg) {
            return (GU39Hcg) obj;
        }
        if (obj != null) {
            return new GU39Hcg(AliKj1I.egsKh(obj));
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

    public GU39Hcg(AliKj1I aliKj1I) {
        this.njNibPNp = AAnYcst.dUI84(aliKj1I);
    }
}
