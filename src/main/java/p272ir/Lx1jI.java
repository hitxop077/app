package p272ir;

import p211gr.AliKj1I;
import p211gr.BcXKTU;
import p211gr.FjjWA4N;
import p211gr.Jg4Z0Io9;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.W7Cnq5;
import p486pr.GU39Hcg;
import p696wr.AAnYcst;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class Lx1jI extends O5Z56VT6 {
    public final Jg4Z0Io9 gmzPK;
    public final AAnYcst njNibPNp;
    public final GU39Hcg vo5p9AUA;

    public Lx1jI(AliKj1I aliKj1I) {
        this.njNibPNp = AAnYcst.dUI84(aliKj1I.ceTXybVl(0));
        this.vo5p9AUA = GU39Hcg.ivfTYNl(aliKj1I.ceTXybVl(1));
        this.gmzPK = Jg4Z0Io9.fk0tr(aliKj1I.ceTXybVl(2));
    }

    public static Lx1jI zDWsfFRp(Object obj) {
        if (obj instanceof Lx1jI) {
            return (Lx1jI) obj;
        }
        if (obj != null) {
            return new Lx1jI(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public AAnYcst dUI84() {
        return this.njNibPNp;
    }

    public byte[] ivfTYNl() {
        return MY3jR.oZ7qYn(this.gmzPK.egsKh());
    }

    public GU39Hcg qLLw0g() {
        return this.vo5p9AUA;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(3);
        w7Cnq5.eszJ2B0a(this.njNibPNp);
        w7Cnq5.eszJ2B0a(this.vo5p9AUA);
        w7Cnq5.eszJ2B0a(this.gmzPK);
        return new FjjWA4N(w7Cnq5);
    }

    public Lx1jI(AAnYcst aAnYcst, GU39Hcg gU39Hcg, byte[] bArr) {
        this.njNibPNp = aAnYcst;
        this.vo5p9AUA = gU39Hcg;
        this.gmzPK = new BcXKTU(MY3jR.oZ7qYn(bArr));
    }
}
