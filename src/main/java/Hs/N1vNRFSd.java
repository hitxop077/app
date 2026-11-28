package Hs;

import p211gr.AliKj1I;
import p211gr.BcXKTU;
import p211gr.FjjWA4N;
import p211gr.Jg4Z0Io9;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;

/* JADX INFO: loaded from: classes5.dex */
public class N1vNRFSd extends O5Z56VT6 {
    public byte[] njNibPNp;
    public byte[] vo5p9AUA;

    public N1vNRFSd(AliKj1I aliKj1I) {
        this.njNibPNp = wt.MY3jR.oZ7qYn(Jg4Z0Io9.fk0tr(aliKj1I.ceTXybVl(0)).egsKh());
        this.vo5p9AUA = wt.MY3jR.oZ7qYn(Jg4Z0Io9.fk0tr(aliKj1I.ceTXybVl(1)).egsKh());
    }

    public static N1vNRFSd zDWsfFRp(Object obj) {
        if (obj instanceof N1vNRFSd) {
            return (N1vNRFSd) obj;
        }
        if (obj != null) {
            return new N1vNRFSd(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public byte[] dUI84() {
        return wt.MY3jR.oZ7qYn(this.njNibPNp);
    }

    public byte[] ivfTYNl() {
        return wt.MY3jR.oZ7qYn(this.vo5p9AUA);
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        p211gr.W7Cnq5 w7Cnq5 = new p211gr.W7Cnq5();
        w7Cnq5.eszJ2B0a(new BcXKTU(this.njNibPNp));
        w7Cnq5.eszJ2B0a(new BcXKTU(this.vo5p9AUA));
        return new FjjWA4N(w7Cnq5);
    }
}
