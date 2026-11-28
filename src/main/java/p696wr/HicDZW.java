package p696wr;

import java.util.Enumeration;
import p211gr.AfGFIA;
import p211gr.AliKj1I;
import p211gr.FjjWA4N;
import p211gr.Jg4Z0Io9;
import p211gr.MCUSO;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.VI3TfJlk;
import p211gr.W7Cnq5;
import p497q7.SFMiYa;
import xt.XbU7b;

/* JADX INFO: loaded from: classes5.dex */
public class HicDZW extends O5Z56VT6 {
    public VI3TfJlk gmzPK;
    public Jg4Z0Io9 njNibPNp;
    public LksRT6 vo5p9AUA;

    public HicDZW(AliKj1I aliKj1I) {
        this.njNibPNp = null;
        this.vo5p9AUA = null;
        this.gmzPK = null;
        Enumeration enumerationD3penA = aliKj1I.d3penA();
        while (enumerationD3penA.hasMoreElements()) {
            AfGFIA afGFIAHOK23P5 = AfGFIA.hOK23P5(enumerationD3penA.nextElement());
            int iKOOHmYh = afGFIAHOK23P5.kOOHmYh();
            if (iKOOHmYh == 0) {
                this.njNibPNp = Jg4Z0Io9.wtGiK9b(afGFIAHOK23P5, false);
            } else if (iKOOHmYh == 1) {
                this.vo5p9AUA = LksRT6.ivfTYNl(afGFIAHOK23P5, false);
            } else {
                if (iKOOHmYh != 2) {
                    throw new IllegalArgumentException("illegal tag");
                }
                this.gmzPK = VI3TfJlk.wtGiK9b(afGFIAHOK23P5, false);
            }
        }
    }

    public static HicDZW zDWsfFRp(Object obj) {
        if (obj instanceof HicDZW) {
            return (HicDZW) obj;
        }
        if (obj != null) {
            return new HicDZW(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public byte[] ivfTYNl() {
        Jg4Z0Io9 jg4Z0Io9 = this.njNibPNp;
        if (jg4Z0Io9 != null) {
            return jg4Z0Io9.egsKh();
        }
        return null;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(3);
        Jg4Z0Io9 jg4Z0Io9 = this.njNibPNp;
        if (jg4Z0Io9 != null) {
            w7Cnq5.eszJ2B0a(new MCUSO(false, 0, jg4Z0Io9));
        }
        LksRT6 lksRT6 = this.vo5p9AUA;
        if (lksRT6 != null) {
            w7Cnq5.eszJ2B0a(new MCUSO(false, 1, lksRT6));
        }
        VI3TfJlk vI3TfJlk = this.gmzPK;
        if (vI3TfJlk != null) {
            w7Cnq5.eszJ2B0a(new MCUSO(false, 2, vI3TfJlk));
        }
        return new FjjWA4N(w7Cnq5);
    }

    public String toString() {
        Jg4Z0Io9 jg4Z0Io9 = this.njNibPNp;
        return "AuthorityKeyIdentifier: KeyID(" + (jg4Z0Io9 != null ? XbU7b.osx7Pl0E(jg4Z0Io9.egsKh()) : SFMiYa.ORDER_SUMMARY_STATUS_NULL) + ")";
    }
}
