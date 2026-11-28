package p486pr;

import java.math.BigInteger;
import p211gr.AliKj1I;
import p211gr.BcXKTU;
import p211gr.FjjWA4N;
import p211gr.Jg4Z0Io9;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.VI3TfJlk;
import p211gr.W7Cnq5;
import p211gr.XbU7b;

/* JADX INFO: loaded from: classes5.dex */
public class Gyx10a extends O5Z56VT6 {
    public VI3TfJlk njNibPNp;
    public Jg4Z0Io9 vo5p9AUA;

    public Gyx10a(int i10, byte[] bArr) {
        this.njNibPNp = new VI3TfJlk(i10);
        this.vo5p9AUA = new BcXKTU(bArr);
    }

    public static Gyx10a ivfTYNl(Object obj) {
        if (obj instanceof Gyx10a) {
            return (Gyx10a) obj;
        }
        if (obj != null) {
            return new Gyx10a(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public BigInteger dUI84() {
        VI3TfJlk vI3TfJlk = this.njNibPNp;
        if (vI3TfJlk == null) {
            return null;
        }
        return vI3TfJlk.ceTXybVl();
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(2);
        VI3TfJlk vI3TfJlk = this.njNibPNp;
        if (vI3TfJlk != null) {
            w7Cnq5.eszJ2B0a(vI3TfJlk);
        }
        w7Cnq5.eszJ2B0a(this.vo5p9AUA);
        return new FjjWA4N(w7Cnq5);
    }

    public byte[] zDWsfFRp() {
        return this.vo5p9AUA.egsKh();
    }

    public Gyx10a(AliKj1I aliKj1I) {
        XbU7b xbU7bCeTXybVl;
        if (aliKj1I.size() == 1) {
            this.njNibPNp = null;
            xbU7bCeTXybVl = aliKj1I.ceTXybVl(0);
        } else {
            this.njNibPNp = (VI3TfJlk) aliKj1I.ceTXybVl(0);
            xbU7bCeTXybVl = aliKj1I.ceTXybVl(1);
        }
        this.vo5p9AUA = (Jg4Z0Io9) xbU7bCeTXybVl;
    }

    public Gyx10a(byte[] bArr) {
        this.njNibPNp = null;
        this.vo5p9AUA = new BcXKTU(bArr);
    }
}
