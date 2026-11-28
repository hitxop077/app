package p696wr;

import java.math.BigInteger;
import p211gr.AfGFIA;
import p211gr.AliKj1I;
import p211gr.FjjWA4N;
import p211gr.MCUSO;
import p211gr.O5Z56VT6;
import p211gr.VI3TfJlk;
import p211gr.W7Cnq5;

/* JADX INFO: loaded from: classes5.dex */
public class RkdvoZ extends O5Z56VT6 {
    public static final BigInteger zYD7SXW6 = BigInteger.valueOf(0);
    public VI3TfJlk gmzPK;
    public H8UuVVi njNibPNp;
    public VI3TfJlk vo5p9AUA;

    public RkdvoZ(AliKj1I aliKj1I) {
        this.njNibPNp = H8UuVVi.ivfTYNl(aliKj1I.ceTXybVl(0));
        int size = aliKj1I.size();
        if (size != 1) {
            if (size == 2) {
                AfGFIA afGFIAHOK23P5 = AfGFIA.hOK23P5(aliKj1I.ceTXybVl(1));
                int iKOOHmYh = afGFIAHOK23P5.kOOHmYh();
                if (iKOOHmYh == 0) {
                    this.vo5p9AUA = VI3TfJlk.wtGiK9b(afGFIAHOK23P5, false);
                    return;
                } else {
                    if (iKOOHmYh == 1) {
                        this.gmzPK = VI3TfJlk.wtGiK9b(afGFIAHOK23P5, false);
                        return;
                    }
                    throw new IllegalArgumentException("Bad tag number: " + afGFIAHOK23P5.kOOHmYh());
                }
            }
            if (size != 3) {
                throw new IllegalArgumentException("Bad sequence size: " + aliKj1I.size());
            }
            AfGFIA afGFIAHOK23P6 = AfGFIA.hOK23P5(aliKj1I.ceTXybVl(1));
            if (afGFIAHOK23P6.kOOHmYh() != 0) {
                throw new IllegalArgumentException("Bad tag number for 'minimum': " + afGFIAHOK23P6.kOOHmYh());
            }
            this.vo5p9AUA = VI3TfJlk.wtGiK9b(afGFIAHOK23P6, false);
            AfGFIA afGFIAHOK23P7 = AfGFIA.hOK23P5(aliKj1I.ceTXybVl(2));
            if (afGFIAHOK23P7.kOOHmYh() == 1) {
                this.gmzPK = VI3TfJlk.wtGiK9b(afGFIAHOK23P7, false);
                return;
            }
            throw new IllegalArgumentException("Bad tag number for 'maximum': " + afGFIAHOK23P7.kOOHmYh());
        }
    }

    public static RkdvoZ ivfTYNl(Object obj) {
        if (obj == null) {
            return null;
        }
        return obj instanceof RkdvoZ ? (RkdvoZ) obj : new RkdvoZ(AliKj1I.egsKh(obj));
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public p211gr.RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(3);
        w7Cnq5.eszJ2B0a(this.njNibPNp);
        VI3TfJlk vI3TfJlk = this.vo5p9AUA;
        if (vI3TfJlk != null && !vI3TfJlk.d3penA(0)) {
            w7Cnq5.eszJ2B0a(new MCUSO(false, 0, this.vo5p9AUA));
        }
        VI3TfJlk vI3TfJlk2 = this.gmzPK;
        if (vI3TfJlk2 != null) {
            w7Cnq5.eszJ2B0a(new MCUSO(false, 1, vI3TfJlk2));
        }
        return new FjjWA4N(w7Cnq5);
    }

    public H8UuVVi zDWsfFRp() {
        return this.njNibPNp;
    }
}
