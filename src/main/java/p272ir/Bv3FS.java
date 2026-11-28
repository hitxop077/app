package p272ir;

import p211gr.AliKj1I;
import p211gr.BcXKTU;
import p211gr.FjjWA4N;
import p211gr.Jg4Z0Io9;
import p211gr.JmXmcSi;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.W7Cnq5;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class Bv3FS extends O5Z56VT6 {
    public final JmXmcSi njNibPNp;
    public final Jg4Z0Io9 vo5p9AUA;

    public Bv3FS(JmXmcSi jmXmcSi, byte[] bArr) {
        this.njNibPNp = jmXmcSi;
        this.vo5p9AUA = new BcXKTU(MY3jR.oZ7qYn(bArr));
    }

    public static Bv3FS zDWsfFRp(Object obj) {
        if (obj instanceof Bv3FS) {
            return (Bv3FS) obj;
        }
        if (obj != null) {
            return new Bv3FS(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public byte[] dUI84() {
        return MY3jR.oZ7qYn(this.vo5p9AUA.egsKh());
    }

    public JmXmcSi ivfTYNl() {
        return this.njNibPNp;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(2);
        w7Cnq5.eszJ2B0a(this.njNibPNp);
        w7Cnq5.eszJ2B0a(this.vo5p9AUA);
        return new FjjWA4N(w7Cnq5);
    }

    public Bv3FS(AliKj1I aliKj1I) {
        this.njNibPNp = JmXmcSi.sgXstV(aliKj1I.ceTXybVl(0));
        this.vo5p9AUA = Jg4Z0Io9.fk0tr(aliKj1I.ceTXybVl(1));
    }
}
