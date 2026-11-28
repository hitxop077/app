package p696wr;

import p211gr.AfGFIA;
import p211gr.AliKj1I;
import p211gr.FjjWA4N;
import p211gr.MCUSO;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.W7Cnq5;

/* JADX INFO: loaded from: classes5.dex */
public class Kuh1mAB7 extends O5Z56VT6 {
    public Qq2TyU2J gmzPK;
    public LksRT6 njNibPNp;
    public PGzD6265 vo5p9AUA;

    public Kuh1mAB7(AliKj1I aliKj1I) {
        int i10;
        if (aliKj1I.size() > 3) {
            throw new IllegalArgumentException("Bad sequence size: " + aliKj1I.size());
        }
        if (aliKj1I.ceTXybVl(0) instanceof AfGFIA) {
            i10 = 0;
        } else {
            this.njNibPNp = LksRT6.dUI84(aliKj1I.ceTXybVl(0));
            i10 = 1;
        }
        while (i10 != aliKj1I.size()) {
            AfGFIA afGFIAHOK23P5 = AfGFIA.hOK23P5(aliKj1I.ceTXybVl(i10));
            if (afGFIAHOK23P5.kOOHmYh() == 0) {
                this.vo5p9AUA = PGzD6265.zDWsfFRp(afGFIAHOK23P5, false);
            } else {
                if (afGFIAHOK23P5.kOOHmYh() != 1) {
                    throw new IllegalArgumentException("Bad tag number: " + afGFIAHOK23P5.kOOHmYh());
                }
                this.gmzPK = Qq2TyU2J.dUI84(afGFIAHOK23P5, false);
            }
            i10++;
        }
    }

    public static Kuh1mAB7 dUI84(Object obj) {
        if (obj instanceof Kuh1mAB7) {
            return (Kuh1mAB7) obj;
        }
        if (obj != null) {
            return new Kuh1mAB7(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public static Kuh1mAB7 ivfTYNl(AfGFIA afGFIA, boolean z10) {
        return dUI84(AliKj1I.fk0tr(afGFIA, z10));
    }

    public LksRT6 qLLw0g() {
        return this.njNibPNp;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(3);
        LksRT6 lksRT6 = this.njNibPNp;
        if (lksRT6 != null) {
            w7Cnq5.eszJ2B0a(lksRT6);
        }
        PGzD6265 pGzD6265 = this.vo5p9AUA;
        if (pGzD6265 != null) {
            w7Cnq5.eszJ2B0a(new MCUSO(false, 0, pGzD6265));
        }
        Qq2TyU2J qq2TyU2J = this.gmzPK;
        if (qq2TyU2J != null) {
            w7Cnq5.eszJ2B0a(new MCUSO(false, 1, qq2TyU2J));
        }
        return new FjjWA4N(w7Cnq5);
    }

    public PGzD6265 zDWsfFRp() {
        return this.vo5p9AUA;
    }
}
