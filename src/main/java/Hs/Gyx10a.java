package Hs;

import p211gr.AliKj1I;
import p211gr.BcXKTU;
import p211gr.FjjWA4N;
import p211gr.Jg4Z0Io9;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;

/* JADX INFO: loaded from: classes5.dex */
public class Gyx10a extends O5Z56VT6 {
    public final byte[] njNibPNp;
    public final byte[] vo5p9AUA;

    public Gyx10a(AliKj1I aliKj1I) {
        if (!p211gr.VI3TfJlk.fk0tr(aliKj1I.ceTXybVl(0)).d3penA(0)) {
            throw new IllegalArgumentException("unknown version of sequence");
        }
        this.njNibPNp = wt.MY3jR.oZ7qYn(Jg4Z0Io9.fk0tr(aliKj1I.ceTXybVl(1)).egsKh());
        this.vo5p9AUA = wt.MY3jR.oZ7qYn(Jg4Z0Io9.fk0tr(aliKj1I.ceTXybVl(2)).egsKh());
    }

    public static Gyx10a zDWsfFRp(Object obj) {
        if (obj instanceof Gyx10a) {
            return (Gyx10a) obj;
        }
        if (obj != null) {
            return new Gyx10a(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public byte[] dUI84() {
        return wt.MY3jR.oZ7qYn(this.vo5p9AUA);
    }

    public byte[] ivfTYNl() {
        return wt.MY3jR.oZ7qYn(this.njNibPNp);
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        p211gr.W7Cnq5 w7Cnq5 = new p211gr.W7Cnq5();
        w7Cnq5.eszJ2B0a(new p211gr.VI3TfJlk(0L));
        w7Cnq5.eszJ2B0a(new BcXKTU(this.njNibPNp));
        w7Cnq5.eszJ2B0a(new BcXKTU(this.vo5p9AUA));
        return new FjjWA4N(w7Cnq5);
    }

    public Gyx10a(byte[] bArr, byte[] bArr2) {
        this.njNibPNp = wt.MY3jR.oZ7qYn(bArr);
        this.vo5p9AUA = wt.MY3jR.oZ7qYn(bArr2);
    }
}
