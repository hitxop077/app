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
import p696wr.NUIvmoc;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class HicDZW extends O5Z56VT6 {
    public static final BigInteger zYD7SXW6 = BigInteger.valueOf(1);
    public BigInteger gmzPK;
    public NUIvmoc njNibPNp;
    public byte[] vo5p9AUA;

    public HicDZW(AliKj1I aliKj1I) {
        this.njNibPNp = NUIvmoc.dUI84(aliKj1I.ceTXybVl(0));
        this.vo5p9AUA = MY3jR.oZ7qYn(Jg4Z0Io9.fk0tr(aliKj1I.ceTXybVl(1)).egsKh());
        this.gmzPK = aliKj1I.size() == 3 ? VI3TfJlk.fk0tr(aliKj1I.ceTXybVl(2)).ceTXybVl() : zYD7SXW6;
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

    public NUIvmoc dUI84() {
        return this.njNibPNp;
    }

    public BigInteger ivfTYNl() {
        return this.gmzPK;
    }

    public byte[] qLLw0g() {
        return MY3jR.oZ7qYn(this.vo5p9AUA);
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(3);
        w7Cnq5.eszJ2B0a(this.njNibPNp);
        w7Cnq5.eszJ2B0a(new BcXKTU(this.vo5p9AUA));
        if (!this.gmzPK.equals(zYD7SXW6)) {
            w7Cnq5.eszJ2B0a(new VI3TfJlk(this.gmzPK));
        }
        return new FjjWA4N(w7Cnq5);
    }

    public HicDZW(NUIvmoc nUIvmoc, byte[] bArr, int i10) {
        this.njNibPNp = nUIvmoc;
        this.vo5p9AUA = MY3jR.oZ7qYn(bArr);
        this.gmzPK = BigInteger.valueOf(i10);
    }
}
