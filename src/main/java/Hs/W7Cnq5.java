package Hs;

import p211gr.AliKj1I;
import p211gr.BcXKTU;
import p211gr.FjjWA4N;
import p211gr.Jg4Z0Io9;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;

/* JADX INFO: loaded from: classes5.dex */
public class W7Cnq5 extends O5Z56VT6 {
    public final p639ut.MY3jR gmzPK;
    public final int njNibPNp;
    public final int vo5p9AUA;
    public final p696wr.AAnYcst zYD7SXW6;

    public W7Cnq5(int i10, int i11, p639ut.MY3jR mY3jR, p696wr.AAnYcst aAnYcst) {
        this.njNibPNp = i10;
        this.vo5p9AUA = i11;
        this.gmzPK = new p639ut.MY3jR(mY3jR.eLbhX59K());
        this.zYD7SXW6 = aAnYcst;
    }

    public static W7Cnq5 dUI84(Object obj) {
        if (obj instanceof W7Cnq5) {
            return (W7Cnq5) obj;
        }
        if (obj != null) {
            return new W7Cnq5(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public p639ut.MY3jR ivfTYNl() {
        return this.gmzPK;
    }

    public int q1ORKN() {
        return this.vo5p9AUA;
    }

    public int qLLw0g() {
        return this.njNibPNp;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        p211gr.W7Cnq5 w7Cnq5 = new p211gr.W7Cnq5();
        w7Cnq5.eszJ2B0a(new p211gr.VI3TfJlk(this.njNibPNp));
        w7Cnq5.eszJ2B0a(new p211gr.VI3TfJlk(this.vo5p9AUA));
        w7Cnq5.eszJ2B0a(new BcXKTU(this.gmzPK.eLbhX59K()));
        w7Cnq5.eszJ2B0a(this.zYD7SXW6);
        return new FjjWA4N(w7Cnq5);
    }

    public p696wr.AAnYcst zDWsfFRp() {
        return this.zYD7SXW6;
    }

    public W7Cnq5(AliKj1I aliKj1I) {
        this.njNibPNp = ((p211gr.VI3TfJlk) aliKj1I.ceTXybVl(0)).aNB31q();
        this.vo5p9AUA = ((p211gr.VI3TfJlk) aliKj1I.ceTXybVl(1)).aNB31q();
        this.gmzPK = new p639ut.MY3jR(((Jg4Z0Io9) aliKj1I.ceTXybVl(2)).egsKh());
        this.zYD7SXW6 = p696wr.AAnYcst.dUI84(aliKj1I.ceTXybVl(3));
    }
}
