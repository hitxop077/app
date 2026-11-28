package p696wr;

import p211gr.AAnYcst;
import p211gr.AfGFIA;
import p211gr.AliKj1I;
import p211gr.FjjWA4N;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.VI3TfJlk;
import p211gr.W7Cnq5;

/* JADX INFO: loaded from: classes5.dex */
public class PGzD6265 extends O5Z56VT6 {
    public AAnYcst gmzPK;
    public LksRT6 njNibPNp;
    public VI3TfJlk vo5p9AUA;

    public PGzD6265(AliKj1I aliKj1I) {
        if (aliKj1I.size() != 2 && aliKj1I.size() != 3) {
            throw new IllegalArgumentException("Bad sequence size: " + aliKj1I.size());
        }
        this.njNibPNp = LksRT6.dUI84(aliKj1I.ceTXybVl(0));
        this.vo5p9AUA = VI3TfJlk.fk0tr(aliKj1I.ceTXybVl(1));
        if (aliKj1I.size() == 3) {
            this.gmzPK = AAnYcst.egsKh(aliKj1I.ceTXybVl(2));
        }
    }

    public static PGzD6265 ivfTYNl(Object obj) {
        if (obj instanceof PGzD6265) {
            return (PGzD6265) obj;
        }
        if (obj != null) {
            return new PGzD6265(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public static PGzD6265 zDWsfFRp(AfGFIA afGFIA, boolean z10) {
        return ivfTYNl(AliKj1I.fk0tr(afGFIA, z10));
    }

    public LksRT6 dUI84() {
        return this.njNibPNp;
    }

    public VI3TfJlk qLLw0g() {
        return this.vo5p9AUA;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(3);
        w7Cnq5.eszJ2B0a(this.njNibPNp);
        w7Cnq5.eszJ2B0a(this.vo5p9AUA);
        AAnYcst aAnYcst = this.gmzPK;
        if (aAnYcst != null) {
            w7Cnq5.eszJ2B0a(aAnYcst);
        }
        return new FjjWA4N(w7Cnq5);
    }
}
