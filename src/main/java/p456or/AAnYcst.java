package p456or;

import p211gr.AliKj1I;
import p211gr.FjjWA4N;
import p211gr.Jg4Z0Io9;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.VI3TfJlk;
import p211gr.W7Cnq5;

/* JADX INFO: loaded from: classes5.dex */
public class AAnYcst extends O5Z56VT6 {
    public Jg4Z0Io9 gmzPK;
    public p696wr.AAnYcst njNibPNp;
    public Jg4Z0Io9 vo5p9AUA;
    public VI3TfJlk zYD7SXW6;

    public AAnYcst(AliKj1I aliKj1I) {
        this.njNibPNp = p696wr.AAnYcst.dUI84(aliKj1I.ceTXybVl(0));
        this.vo5p9AUA = (Jg4Z0Io9) aliKj1I.ceTXybVl(1);
        this.gmzPK = (Jg4Z0Io9) aliKj1I.ceTXybVl(2);
        this.zYD7SXW6 = (VI3TfJlk) aliKj1I.ceTXybVl(3);
    }

    public static AAnYcst ivfTYNl(Object obj) {
        if (obj instanceof AAnYcst) {
            return (AAnYcst) obj;
        }
        if (obj != null) {
            return new AAnYcst(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public VI3TfJlk dUI84() {
        return this.zYD7SXW6;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(4);
        w7Cnq5.eszJ2B0a(this.njNibPNp);
        w7Cnq5.eszJ2B0a(this.vo5p9AUA);
        w7Cnq5.eszJ2B0a(this.gmzPK);
        w7Cnq5.eszJ2B0a(this.zYD7SXW6);
        return new FjjWA4N(w7Cnq5);
    }

    public p696wr.AAnYcst zDWsfFRp() {
        return this.njNibPNp;
    }

    public AAnYcst(p696wr.AAnYcst aAnYcst, Jg4Z0Io9 jg4Z0Io9, Jg4Z0Io9 jg4Z0Io10, VI3TfJlk vI3TfJlk) {
        this.njNibPNp = aAnYcst;
        this.vo5p9AUA = jg4Z0Io9;
        this.gmzPK = jg4Z0Io10;
        this.zYD7SXW6 = vI3TfJlk;
    }
}
