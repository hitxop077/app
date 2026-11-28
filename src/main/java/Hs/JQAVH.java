package Hs;

import p211gr.AliKj1I;
import p211gr.BcXKTU;
import p211gr.FjjWA4N;
import p211gr.Jg4Z0Io9;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;

/* JADX INFO: loaded from: classes5.dex */
public class JQAVH extends O5Z56VT6 {
    public byte[] gmzPK;
    public int njNibPNp;
    public byte[] vo5p9AUA;
    public Lx1jI zYD7SXW6;

    public JQAVH(AliKj1I aliKj1I) {
        int iANB31q = p211gr.VI3TfJlk.fk0tr(aliKj1I.ceTXybVl(0)).aNB31q();
        this.njNibPNp = iANB31q;
        if (iANB31q != 0) {
            throw new IllegalArgumentException("unrecognized version");
        }
        this.vo5p9AUA = wt.MY3jR.oZ7qYn(Jg4Z0Io9.fk0tr(aliKj1I.ceTXybVl(1)).egsKh());
        this.gmzPK = wt.MY3jR.oZ7qYn(Jg4Z0Io9.fk0tr(aliKj1I.ceTXybVl(2)).egsKh());
        if (aliKj1I.size() == 4) {
            this.zYD7SXW6 = Lx1jI.zDWsfFRp(aliKj1I.ceTXybVl(3));
        }
    }

    public static JQAVH zDWsfFRp(Object obj) {
        if (obj instanceof JQAVH) {
            return (JQAVH) obj;
        }
        if (obj != null) {
            return new JQAVH(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public byte[] dUI84() {
        return wt.MY3jR.oZ7qYn(this.gmzPK);
    }

    public Lx1jI ivfTYNl() {
        return this.zYD7SXW6;
    }

    public byte[] qLLw0g() {
        return wt.MY3jR.oZ7qYn(this.vo5p9AUA);
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        p211gr.W7Cnq5 w7Cnq5 = new p211gr.W7Cnq5();
        w7Cnq5.eszJ2B0a(new p211gr.VI3TfJlk(this.njNibPNp));
        w7Cnq5.eszJ2B0a(new BcXKTU(this.vo5p9AUA));
        w7Cnq5.eszJ2B0a(new BcXKTU(this.gmzPK));
        Lx1jI lx1jI = this.zYD7SXW6;
        if (lx1jI != null) {
            w7Cnq5.eszJ2B0a(new Lx1jI(lx1jI.dUI84(), this.zYD7SXW6.ivfTYNl()));
        }
        return new FjjWA4N(w7Cnq5);
    }
}
