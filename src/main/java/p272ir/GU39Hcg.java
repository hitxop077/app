package p272ir;

import p211gr.AliKj1I;
import p211gr.FjjWA4N;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.W7Cnq5;
import p211gr.XbU7b;

/* JADX INFO: loaded from: classes5.dex */
public class GU39Hcg extends O5Z56VT6 {
    public final XbU7b njNibPNp;
    public final JQAVH vo5p9AUA;

    public GU39Hcg(AliKj1I aliKj1I) {
        if (aliKj1I.size() != 2) {
            throw new IllegalArgumentException("malformed sequence");
        }
        XbU7b xbU7bCeTXybVl = aliKj1I.ceTXybVl(0);
        if (!(xbU7bCeTXybVl instanceof AAnYcst) && !(xbU7bCeTXybVl instanceof HicDZW)) {
            AliKj1I aliKj1IEgsKh = AliKj1I.egsKh(xbU7bCeTXybVl);
            xbU7bCeTXybVl = aliKj1IEgsKh.size() == 2 ? AAnYcst.dUI84(aliKj1IEgsKh) : HicDZW.ivfTYNl(aliKj1IEgsKh);
        }
        this.njNibPNp = xbU7bCeTXybVl;
        this.vo5p9AUA = JQAVH.zDWsfFRp(aliKj1I.ceTXybVl(1));
    }

    public static GU39Hcg zDWsfFRp(Object obj) {
        if (obj instanceof GU39Hcg) {
            return (GU39Hcg) obj;
        }
        if (obj != null) {
            return new GU39Hcg(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public XbU7b dUI84() {
        return this.njNibPNp;
    }

    public JQAVH ivfTYNl() {
        return this.vo5p9AUA;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(2);
        w7Cnq5.eszJ2B0a(this.njNibPNp);
        w7Cnq5.eszJ2B0a(this.vo5p9AUA);
        return new FjjWA4N(w7Cnq5);
    }

    public GU39Hcg(AAnYcst aAnYcst, JQAVH jqavh) {
        this.njNibPNp = aAnYcst;
        this.vo5p9AUA = jqavh;
    }
}
