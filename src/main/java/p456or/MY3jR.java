package p456or;

import p211gr.AfGFIA;
import p211gr.AliKj1I;
import p211gr.CuakH3s9;
import p211gr.FjjWA4N;
import p211gr.MCUSO;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.W7Cnq5;
import p696wr.AAnYcst;

/* JADX INFO: loaded from: classes5.dex */
public class MY3jR extends O5Z56VT6 {
    public CuakH3s9 gmzPK;
    public Lx1jI njNibPNp;
    public AAnYcst vo5p9AUA;
    public AliKj1I zYD7SXW6;

    public MY3jR(AliKj1I aliKj1I) {
        this.njNibPNp = Lx1jI.zDWsfFRp(aliKj1I.ceTXybVl(0));
        this.vo5p9AUA = AAnYcst.dUI84(aliKj1I.ceTXybVl(1));
        this.gmzPK = (CuakH3s9) aliKj1I.ceTXybVl(2);
        if (aliKj1I.size() > 3) {
            this.zYD7SXW6 = AliKj1I.fk0tr((AfGFIA) aliKj1I.ceTXybVl(3), true);
        }
    }

    public static MY3jR ivfTYNl(Object obj) {
        if (obj instanceof MY3jR) {
            return (MY3jR) obj;
        }
        if (obj != null) {
            return new MY3jR(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public CuakH3s9 dUI84() {
        return this.gmzPK;
    }

    public Lx1jI q1ORKN() {
        return this.njNibPNp;
    }

    public AAnYcst qLLw0g() {
        return this.vo5p9AUA;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(4);
        w7Cnq5.eszJ2B0a(this.njNibPNp);
        w7Cnq5.eszJ2B0a(this.vo5p9AUA);
        w7Cnq5.eszJ2B0a(this.gmzPK);
        AliKj1I aliKj1I = this.zYD7SXW6;
        if (aliKj1I != null) {
            w7Cnq5.eszJ2B0a(new MCUSO(true, 0, aliKj1I));
        }
        return new FjjWA4N(w7Cnq5);
    }

    public AliKj1I zDWsfFRp() {
        return this.zYD7SXW6;
    }
}
