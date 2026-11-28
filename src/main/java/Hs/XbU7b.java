package Hs;

import p211gr.AliKj1I;
import p211gr.BcXKTU;
import p211gr.FjjWA4N;
import p211gr.Jg4Z0Io9;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;

/* JADX INFO: loaded from: classes5.dex */
public class XbU7b extends O5Z56VT6 {
    public p696wr.AAnYcst fdmP9GD;
    public byte[] gmzPK;
    public int njNibPNp;
    public int vo5p9AUA;
    public byte[] xINpNt2d;
    public byte[] zYD7SXW6;

    public XbU7b(int i10, int i11, p639ut.AAnYcst aAnYcst, p639ut.HicDZW hicDZW, p639ut.GU39Hcg gU39Hcg, p696wr.AAnYcst aAnYcst2) {
        this.njNibPNp = i10;
        this.vo5p9AUA = i11;
        this.gmzPK = aAnYcst.ivfTYNl();
        this.zYD7SXW6 = hicDZW.oZ7qYn();
        this.xINpNt2d = gU39Hcg.eszJ2B0a();
        this.fdmP9GD = aAnYcst2;
    }

    public static XbU7b qLLw0g(Object obj) {
        if (obj instanceof XbU7b) {
            return (XbU7b) obj;
        }
        if (obj != null) {
            return new XbU7b(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public p639ut.HicDZW dUI84() {
        return new p639ut.HicDZW(ivfTYNl(), this.zYD7SXW6);
    }

    public p639ut.AAnYcst ivfTYNl() {
        return new p639ut.AAnYcst(this.gmzPK);
    }

    public p639ut.GU39Hcg mTWLV() {
        return new p639ut.GU39Hcg(this.xINpNt2d);
    }

    public int q1ORKN() {
        return this.vo5p9AUA;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        p211gr.W7Cnq5 w7Cnq5 = new p211gr.W7Cnq5();
        w7Cnq5.eszJ2B0a(new p211gr.VI3TfJlk(this.njNibPNp));
        w7Cnq5.eszJ2B0a(new p211gr.VI3TfJlk(this.vo5p9AUA));
        w7Cnq5.eszJ2B0a(new BcXKTU(this.gmzPK));
        w7Cnq5.eszJ2B0a(new BcXKTU(this.zYD7SXW6));
        w7Cnq5.eszJ2B0a(new BcXKTU(this.xINpNt2d));
        w7Cnq5.eszJ2B0a(this.fdmP9GD);
        return new FjjWA4N(w7Cnq5);
    }

    public int yxejkub() {
        return this.njNibPNp;
    }

    public p696wr.AAnYcst zDWsfFRp() {
        return this.fdmP9GD;
    }

    public XbU7b(AliKj1I aliKj1I) {
        this.njNibPNp = ((p211gr.VI3TfJlk) aliKj1I.ceTXybVl(0)).aNB31q();
        this.vo5p9AUA = ((p211gr.VI3TfJlk) aliKj1I.ceTXybVl(1)).aNB31q();
        this.gmzPK = ((Jg4Z0Io9) aliKj1I.ceTXybVl(2)).egsKh();
        this.zYD7SXW6 = ((Jg4Z0Io9) aliKj1I.ceTXybVl(3)).egsKh();
        this.xINpNt2d = ((Jg4Z0Io9) aliKj1I.ceTXybVl(4)).egsKh();
        this.fdmP9GD = p696wr.AAnYcst.dUI84(aliKj1I.ceTXybVl(5));
    }
}
