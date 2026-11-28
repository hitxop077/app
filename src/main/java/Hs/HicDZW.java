package Hs;

import p211gr.AliKj1I;
import p211gr.FjjWA4N;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;

/* JADX INFO: loaded from: classes5.dex */
public class HicDZW extends O5Z56VT6 {
    public final p211gr.VI3TfJlk njNibPNp;
    public final p696wr.AAnYcst vo5p9AUA;

    public HicDZW(AliKj1I aliKj1I) {
        this.njNibPNp = p211gr.VI3TfJlk.fk0tr(aliKj1I.ceTXybVl(0));
        this.vo5p9AUA = p696wr.AAnYcst.dUI84(aliKj1I.ceTXybVl(1));
    }

    public static final HicDZW zDWsfFRp(Object obj) {
        if (obj instanceof HicDZW) {
            return (HicDZW) obj;
        }
        if (obj != null) {
            return new HicDZW(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public p696wr.AAnYcst ivfTYNl() {
        return this.vo5p9AUA;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        p211gr.W7Cnq5 w7Cnq5 = new p211gr.W7Cnq5();
        w7Cnq5.eszJ2B0a(this.njNibPNp);
        w7Cnq5.eszJ2B0a(this.vo5p9AUA);
        return new FjjWA4N(w7Cnq5);
    }

    public HicDZW(p696wr.AAnYcst aAnYcst) {
        this.njNibPNp = new p211gr.VI3TfJlk(0L);
        this.vo5p9AUA = aAnYcst;
    }
}
