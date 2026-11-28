package p696wr;

import p211gr.AfGFIA;
import p211gr.AliKj1I;
import p211gr.FjjWA4N;
import p211gr.MCUSO;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.W7Cnq5;

/* JADX INFO: loaded from: classes5.dex */
public class IMpOqqn extends O5Z56VT6 {
    public Qq2TyU2J gmzPK;
    public PGzD6265 njNibPNp;
    public LksRT6 vo5p9AUA;
    public int zYD7SXW6;

    public IMpOqqn(AliKj1I aliKj1I) {
        this.zYD7SXW6 = 1;
        if (aliKj1I.size() > 3) {
            throw new IllegalArgumentException("Bad sequence size: " + aliKj1I.size());
        }
        for (int i10 = 0; i10 != aliKj1I.size(); i10++) {
            AfGFIA afGFIAHOK23P5 = AfGFIA.hOK23P5(aliKj1I.ceTXybVl(i10));
            int iKOOHmYh = afGFIAHOK23P5.kOOHmYh();
            if (iKOOHmYh == 0) {
                this.njNibPNp = PGzD6265.zDWsfFRp(afGFIAHOK23P5, false);
            } else if (iKOOHmYh == 1) {
                this.vo5p9AUA = LksRT6.ivfTYNl(afGFIAHOK23P5, false);
            } else {
                if (iKOOHmYh != 2) {
                    throw new IllegalArgumentException("unknown tag in Holder");
                }
                this.gmzPK = Qq2TyU2J.dUI84(afGFIAHOK23P5, false);
            }
        }
        this.zYD7SXW6 = 1;
    }

    public static IMpOqqn dUI84(Object obj) {
        if (obj instanceof IMpOqqn) {
            return (IMpOqqn) obj;
        }
        if (obj instanceof AfGFIA) {
            return new IMpOqqn(AfGFIA.hOK23P5(obj));
        }
        if (obj != null) {
            return new IMpOqqn(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public LksRT6 ivfTYNl() {
        return this.vo5p9AUA;
    }

    public Qq2TyU2J qLLw0g() {
        return this.gmzPK;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        if (this.zYD7SXW6 != 1) {
            LksRT6 lksRT6 = this.vo5p9AUA;
            return lksRT6 != null ? new MCUSO(true, 1, lksRT6) : new MCUSO(true, 0, this.njNibPNp);
        }
        W7Cnq5 w7Cnq5 = new W7Cnq5(3);
        PGzD6265 pGzD6265 = this.njNibPNp;
        if (pGzD6265 != null) {
            w7Cnq5.eszJ2B0a(new MCUSO(false, 0, pGzD6265));
        }
        LksRT6 lksRT7 = this.vo5p9AUA;
        if (lksRT7 != null) {
            w7Cnq5.eszJ2B0a(new MCUSO(false, 1, lksRT7));
        }
        Qq2TyU2J qq2TyU2J = this.gmzPK;
        if (qq2TyU2J != null) {
            w7Cnq5.eszJ2B0a(new MCUSO(false, 2, qq2TyU2J));
        }
        return new FjjWA4N(w7Cnq5);
    }

    public PGzD6265 zDWsfFRp() {
        return this.njNibPNp;
    }

    public IMpOqqn(AfGFIA afGFIA) {
        this.zYD7SXW6 = 1;
        int iKOOHmYh = afGFIA.kOOHmYh();
        if (iKOOHmYh == 0) {
            this.njNibPNp = PGzD6265.zDWsfFRp(afGFIA, true);
        } else {
            if (iKOOHmYh != 1) {
                throw new IllegalArgumentException("unknown tag in Holder");
            }
            this.vo5p9AUA = LksRT6.ivfTYNl(afGFIA, true);
        }
        this.zYD7SXW6 = 0;
    }
}
