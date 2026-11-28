package p334kr;

import java.math.BigInteger;
import p211gr.FjjWA4N;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.VI3TfJlk;
import p211gr.W7Cnq5;

/* JADX INFO: loaded from: classes5.dex */
public class N1vNRFSd extends O5Z56VT6 {
    public VI3TfJlk gmzPK;
    public int njNibPNp;
    public VI3TfJlk vo5p9AUA;
    public VI3TfJlk zYD7SXW6;

    public N1vNRFSd(int i10, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.njNibPNp = i10;
        this.vo5p9AUA = new VI3TfJlk(bigInteger);
        this.gmzPK = new VI3TfJlk(bigInteger2);
        this.zYD7SXW6 = new VI3TfJlk(bigInteger3);
    }

    public BigInteger dUI84() {
        return this.gmzPK.egsKh();
    }

    public BigInteger ivfTYNl() {
        return this.vo5p9AUA.egsKh();
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(4);
        w7Cnq5.eszJ2B0a(new VI3TfJlk(this.njNibPNp));
        w7Cnq5.eszJ2B0a(this.vo5p9AUA);
        w7Cnq5.eszJ2B0a(this.gmzPK);
        w7Cnq5.eszJ2B0a(this.zYD7SXW6);
        return new FjjWA4N(w7Cnq5);
    }

    public BigInteger zDWsfFRp() {
        return this.zYD7SXW6.egsKh();
    }
}
