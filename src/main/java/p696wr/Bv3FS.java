package p696wr;

import java.math.BigInteger;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.VI3TfJlk;
import wt.AAnYcst;

/* JADX INFO: loaded from: classes5.dex */
public class Bv3FS extends O5Z56VT6 {
    public BigInteger njNibPNp;

    public Bv3FS(BigInteger bigInteger) {
        if (AAnYcst.eszJ2B0a.compareTo(bigInteger) > 0) {
            throw new IllegalArgumentException("Invalid CRL number : not in (0..MAX)");
        }
        this.njNibPNp = bigInteger;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        return new VI3TfJlk(this.njNibPNp);
    }

    public String toString() {
        return "CRLNumber: " + zDWsfFRp();
    }

    public BigInteger zDWsfFRp() {
        return this.njNibPNp;
    }
}
