package p272ir;

import p211gr.AliKj1I;
import p211gr.BcXKTU;
import p211gr.FjjWA4N;
import p211gr.Jg4Z0Io9;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.W7Cnq5;
import p211gr.XbU7b;
import p696wr.AAnYcst;
import p696wr.H8UuVVi;
import p696wr.LksRT6;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class N1vNRFSd extends O5Z56VT6 {
    public final byte[] gmzPK;
    public final LksRT6 njNibPNp;
    public final AAnYcst vo5p9AUA;

    public N1vNRFSd(AliKj1I aliKj1I) {
        if (aliKj1I.size() != 3) {
            throw new IllegalArgumentException("unknown sequence");
        }
        this.njNibPNp = LksRT6.dUI84(aliKj1I.ceTXybVl(0));
        this.vo5p9AUA = AAnYcst.dUI84(aliKj1I.ceTXybVl(1));
        boolean z10 = aliKj1I.ceTXybVl(2) instanceof p211gr.AAnYcst;
        XbU7b xbU7bCeTXybVl = aliKj1I.ceTXybVl(2);
        if (z10) {
            this.gmzPK = p211gr.AAnYcst.egsKh(xbU7bCeTXybVl).ceTXybVl();
        } else {
            this.gmzPK = Jg4Z0Io9.fk0tr(xbU7bCeTXybVl).egsKh();
        }
    }

    public static N1vNRFSd dUI84(Object obj) {
        if (obj instanceof N1vNRFSd) {
            return (N1vNRFSd) obj;
        }
        if (obj != null) {
            return new N1vNRFSd(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public byte[] ivfTYNl() {
        return MY3jR.oZ7qYn(this.gmzPK);
    }

    public H8UuVVi qLLw0g() {
        return this.njNibPNp.qLLw0g()[0];
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5();
        w7Cnq5.eszJ2B0a(this.njNibPNp);
        w7Cnq5.eszJ2B0a(this.vo5p9AUA);
        w7Cnq5.eszJ2B0a(new BcXKTU(this.gmzPK));
        return new FjjWA4N(w7Cnq5);
    }

    public AAnYcst zDWsfFRp() {
        return this.vo5p9AUA;
    }

    public N1vNRFSd(H8UuVVi h8UuVVi, AAnYcst aAnYcst, byte[] bArr) {
        this.njNibPNp = new LksRT6(h8UuVVi);
        this.vo5p9AUA = aAnYcst;
        this.gmzPK = MY3jR.oZ7qYn(bArr);
    }
}
