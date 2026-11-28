package p272ir;

import p211gr.AliKj1I;
import p211gr.BcXKTU;
import p211gr.FjjWA4N;
import p211gr.Jg4Z0Io9;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.W7Cnq5;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class AAnYcst extends O5Z56VT6 {
    public final p696wr.AAnYcst njNibPNp;
    public final Jg4Z0Io9 vo5p9AUA;

    public AAnYcst(AliKj1I aliKj1I) {
        this.njNibPNp = p696wr.AAnYcst.dUI84(aliKj1I.ceTXybVl(0));
        this.vo5p9AUA = Jg4Z0Io9.fk0tr(aliKj1I.ceTXybVl(1));
    }

    public static AAnYcst dUI84(Object obj) {
        if (obj instanceof AAnYcst) {
            return (AAnYcst) obj;
        }
        if (obj != null) {
            return new AAnYcst(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public p696wr.AAnYcst ivfTYNl() {
        return this.njNibPNp;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(2);
        w7Cnq5.eszJ2B0a(this.njNibPNp);
        w7Cnq5.eszJ2B0a(this.vo5p9AUA);
        return new FjjWA4N(w7Cnq5);
    }

    public Jg4Z0Io9 zDWsfFRp() {
        return this.vo5p9AUA;
    }

    public AAnYcst(p696wr.AAnYcst aAnYcst, byte[] bArr) {
        this.njNibPNp = aAnYcst;
        this.vo5p9AUA = new BcXKTU(MY3jR.oZ7qYn(bArr));
    }
}
