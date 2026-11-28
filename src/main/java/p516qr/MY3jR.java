package p516qr;

import java.math.BigInteger;
import java.util.Enumeration;
import p211gr.AAnYcst;
import p211gr.AfGFIA;
import p211gr.AliKj1I;
import p211gr.BcXKTU;
import p211gr.FjjWA4N;
import p211gr.Jg4Z0Io9;
import p211gr.MCUSO;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.VI3TfJlk;
import p211gr.W7Cnq5;
import p211gr.XbU7b;

/* JADX INFO: loaded from: classes5.dex */
public class MY3jR extends O5Z56VT6 {
    public AliKj1I njNibPNp;

    public MY3jR(int i10, BigInteger bigInteger, AAnYcst aAnYcst, XbU7b xbU7b) {
        byte[] bArrAXYSYCVY = wt.AAnYcst.aXYSYCVY((i10 + 7) / 8, bigInteger);
        W7Cnq5 w7Cnq5 = new W7Cnq5(4);
        w7Cnq5.eszJ2B0a(new VI3TfJlk(1L));
        w7Cnq5.eszJ2B0a(new BcXKTU(bArrAXYSYCVY));
        if (xbU7b != null) {
            w7Cnq5.eszJ2B0a(new MCUSO(true, 0, xbU7b));
        }
        if (aAnYcst != null) {
            w7Cnq5.eszJ2B0a(new MCUSO(true, 1, aAnYcst));
        }
        this.njNibPNp = new FjjWA4N(w7Cnq5);
    }

    public static MY3jR zDWsfFRp(Object obj) {
        if (obj instanceof MY3jR) {
            return (MY3jR) obj;
        }
        if (obj != null) {
            return new MY3jR(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public final O5Z56VT6 dUI84(int i10, int i11) {
        Enumeration enumerationD3penA = this.njNibPNp.d3penA();
        while (enumerationD3penA.hasMoreElements()) {
            XbU7b xbU7b = (XbU7b) enumerationD3penA.nextElement();
            if (xbU7b instanceof AfGFIA) {
                AfGFIA afGFIA = (AfGFIA) xbU7b;
                if (afGFIA.akPTh9t(i10)) {
                    return i11 < 0 ? afGFIA.aNB31q().toASN1Primitive() : afGFIA.sgXstV(true, i11);
                }
            }
        }
        return null;
    }

    public BigInteger ivfTYNl() {
        return new BigInteger(1, ((Jg4Z0Io9) this.njNibPNp.ceTXybVl(1)).egsKh());
    }

    public AAnYcst q1ORKN() {
        return (AAnYcst) dUI84(1, 3);
    }

    public O5Z56VT6 qLLw0g() {
        return dUI84(0, -1);
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        return this.njNibPNp;
    }

    public MY3jR(int i10, BigInteger bigInteger, XbU7b xbU7b) {
        this(i10, bigInteger, null, xbU7b);
    }

    public MY3jR(AliKj1I aliKj1I) {
        this.njNibPNp = aliKj1I;
    }
}
