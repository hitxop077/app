package p486pr;

import java.util.Enumeration;
import p211gr.AfGFIA;
import p211gr.AliKj1I;
import p211gr.ItX6BnZf;
import p211gr.MCUSO;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.VI3TfJlk;
import p211gr.W7Cnq5;
import p211gr.ZQB7k;

/* JADX INFO: loaded from: classes5.dex */
public class XR9Xco extends O5Z56VT6 implements SFMiYa {
    public ItX6BnZf fdmP9GD;
    public RFQ3AA8 gmzPK;
    public VI3TfJlk njNibPNp;
    public ItX6BnZf vo5p9AUA;
    public ItX6BnZf xINpNt2d;
    public ItX6BnZf zYD7SXW6;

    public XR9Xco(VI3TfJlk vI3TfJlk, ItX6BnZf itX6BnZf, RFQ3AA8 rfq3aa8, ItX6BnZf itX6BnZf2, ItX6BnZf itX6BnZf3, ItX6BnZf itX6BnZf4) {
        this.njNibPNp = vI3TfJlk;
        this.vo5p9AUA = itX6BnZf;
        this.gmzPK = rfq3aa8;
        this.zYD7SXW6 = itX6BnZf2;
        this.xINpNt2d = itX6BnZf3;
        this.fdmP9GD = itX6BnZf4;
    }

    public static XR9Xco dUI84(Object obj) {
        if (obj instanceof XR9Xco) {
            return (XR9Xco) obj;
        }
        if (obj != null) {
            return new XR9Xco(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public ItX6BnZf ivfTYNl() {
        return this.zYD7SXW6;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(6);
        w7Cnq5.eszJ2B0a(this.njNibPNp);
        w7Cnq5.eszJ2B0a(this.vo5p9AUA);
        w7Cnq5.eszJ2B0a(this.gmzPK);
        ItX6BnZf itX6BnZf = this.zYD7SXW6;
        if (itX6BnZf != null) {
            w7Cnq5.eszJ2B0a(new MCUSO(false, 0, itX6BnZf));
        }
        ItX6BnZf itX6BnZf2 = this.xINpNt2d;
        if (itX6BnZf2 != null) {
            w7Cnq5.eszJ2B0a(new MCUSO(false, 1, itX6BnZf2));
        }
        w7Cnq5.eszJ2B0a(this.fdmP9GD);
        return new ZQB7k(w7Cnq5);
    }

    public ItX6BnZf zDWsfFRp() {
        return this.xINpNt2d;
    }

    public XR9Xco(AliKj1I aliKj1I) {
        Enumeration enumerationD3penA = aliKj1I.d3penA();
        this.njNibPNp = (VI3TfJlk) enumerationD3penA.nextElement();
        this.vo5p9AUA = (ItX6BnZf) enumerationD3penA.nextElement();
        this.gmzPK = RFQ3AA8.dUI84(enumerationD3penA.nextElement());
        while (enumerationD3penA.hasMoreElements()) {
            RkdvoZ rkdvoZ = (RkdvoZ) enumerationD3penA.nextElement();
            if (rkdvoZ instanceof AfGFIA) {
                AfGFIA afGFIA = (AfGFIA) rkdvoZ;
                int iKOOHmYh = afGFIA.kOOHmYh();
                if (iKOOHmYh == 0) {
                    this.zYD7SXW6 = ItX6BnZf.wtGiK9b(afGFIA, false);
                } else {
                    if (iKOOHmYh != 1) {
                        throw new IllegalArgumentException("unknown tag value " + afGFIA.kOOHmYh());
                    }
                    this.xINpNt2d = ItX6BnZf.wtGiK9b(afGFIA, false);
                }
            } else {
                this.fdmP9GD = (ItX6BnZf) rkdvoZ;
            }
        }
    }
}
