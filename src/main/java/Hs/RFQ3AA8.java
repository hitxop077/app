package Hs;

import p211gr.AliKj1I;
import p211gr.BcXKTU;
import p211gr.FjjWA4N;
import p211gr.Jg4Z0Io9;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;

/* JADX INFO: loaded from: classes5.dex */
public class RFQ3AA8 extends O5Z56VT6 {
    public byte[] gmzPK;
    public int njNibPNp;
    public byte[] vo5p9AUA;
    public LNd998w xINpNt2d;
    public byte[] zYD7SXW6;

    public RFQ3AA8(int i10, byte[] bArr, byte[] bArr2, byte[] bArr3, LNd998w lNd998w) {
        this.njNibPNp = i10;
        this.vo5p9AUA = bArr;
        this.gmzPK = bArr2;
        this.zYD7SXW6 = bArr3;
        this.xINpNt2d = lNd998w;
    }

    public static RFQ3AA8 dUI84(Object obj) {
        if (obj instanceof RFQ3AA8) {
            return (RFQ3AA8) obj;
        }
        if (obj != null) {
            return new RFQ3AA8(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public byte[] ivfTYNl() {
        return wt.MY3jR.oZ7qYn(this.gmzPK);
    }

    public byte[] q1ORKN() {
        return wt.MY3jR.oZ7qYn(this.vo5p9AUA);
    }

    public LNd998w qLLw0g() {
        return this.xINpNt2d;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        p211gr.W7Cnq5 w7Cnq5 = new p211gr.W7Cnq5();
        w7Cnq5.eszJ2B0a(new p211gr.VI3TfJlk(this.njNibPNp));
        w7Cnq5.eszJ2B0a(new BcXKTU(this.vo5p9AUA));
        w7Cnq5.eszJ2B0a(new BcXKTU(this.gmzPK));
        w7Cnq5.eszJ2B0a(new BcXKTU(this.zYD7SXW6));
        LNd998w lNd998w = this.xINpNt2d;
        if (lNd998w != null) {
            w7Cnq5.eszJ2B0a(new LNd998w(lNd998w.zDWsfFRp()));
        }
        return new FjjWA4N(w7Cnq5);
    }

    public byte[] zDWsfFRp() {
        return wt.MY3jR.oZ7qYn(this.zYD7SXW6);
    }

    public RFQ3AA8(AliKj1I aliKj1I) {
        int iANB31q = p211gr.VI3TfJlk.fk0tr(aliKj1I.ceTXybVl(0)).aNB31q();
        this.njNibPNp = iANB31q;
        if (iANB31q != 0) {
            throw new IllegalArgumentException("unrecognized version");
        }
        this.vo5p9AUA = wt.MY3jR.oZ7qYn(Jg4Z0Io9.fk0tr(aliKj1I.ceTXybVl(1)).egsKh());
        this.gmzPK = wt.MY3jR.oZ7qYn(Jg4Z0Io9.fk0tr(aliKj1I.ceTXybVl(2)).egsKh());
        this.zYD7SXW6 = wt.MY3jR.oZ7qYn(Jg4Z0Io9.fk0tr(aliKj1I.ceTXybVl(3)).egsKh());
        if (aliKj1I.size() == 5) {
            this.xINpNt2d = LNd998w.ivfTYNl(aliKj1I.ceTXybVl(4));
        }
    }
}
