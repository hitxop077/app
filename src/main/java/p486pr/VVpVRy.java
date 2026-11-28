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

/* JADX INFO: loaded from: classes5.dex */
public class VVpVRy extends O5Z56VT6 {
    public VI3TfJlk njNibPNp;
    public Jg4Z0Io9 vo5p9AUA;

    public VVpVRy(AliKj1I aliKj1I) {
        this.vo5p9AUA = (Jg4Z0Io9) aliKj1I.ceTXybVl(0);
        this.njNibPNp = VI3TfJlk.fk0tr(aliKj1I.ceTXybVl(1));
    }

    public static VVpVRy ivfTYNl(Object obj) {
        if (obj instanceof VVpVRy) {
            return (VVpVRy) obj;
        }
        if (obj != null) {
            return new VVpVRy(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public BigInteger dUI84() {
        return this.njNibPNp.ceTXybVl();
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(2);
        w7Cnq5.eszJ2B0a(this.vo5p9AUA);
        w7Cnq5.eszJ2B0a(this.njNibPNp);
        return new FjjWA4N(w7Cnq5);
    }

    public byte[] zDWsfFRp() {
        return this.vo5p9AUA.egsKh();
    }

    public VVpVRy(byte[] bArr, int i10) {
        this.vo5p9AUA = new BcXKTU(bArr);
        this.njNibPNp = new VI3TfJlk(i10);
    }
}
