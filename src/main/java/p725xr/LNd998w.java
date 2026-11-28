package p725xr;

import java.math.BigInteger;
import p211gr.AAnYcst;
import p211gr.AliKj1I;
import p211gr.CuakH3s9;
import p211gr.FjjWA4N;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.VI3TfJlk;
import p211gr.W7Cnq5;

/* JADX INFO: loaded from: classes5.dex */
public class LNd998w extends O5Z56VT6 {
    public AAnYcst njNibPNp;
    public VI3TfJlk vo5p9AUA;

    public LNd998w(AliKj1I aliKj1I) {
        if (aliKj1I.size() == 2) {
            this.njNibPNp = AAnYcst.egsKh(aliKj1I.ceTXybVl(0));
            this.vo5p9AUA = VI3TfJlk.fk0tr(aliKj1I.ceTXybVl(1));
        } else {
            throw new IllegalArgumentException("Bad sequence size: " + aliKj1I.size());
        }
    }

    public static LNd998w zDWsfFRp(Object obj) {
        if (obj instanceof LNd998w) {
            return (LNd998w) obj;
        }
        if (obj != null) {
            return new LNd998w(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public byte[] dUI84() {
        return this.njNibPNp.wtGiK9b();
    }

    public BigInteger ivfTYNl() {
        return this.vo5p9AUA.egsKh();
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(2);
        w7Cnq5.eszJ2B0a(this.njNibPNp);
        w7Cnq5.eszJ2B0a(this.vo5p9AUA);
        return new FjjWA4N(w7Cnq5);
    }

    public LNd998w(byte[] bArr, int i10) {
        if (bArr == null) {
            throw new IllegalArgumentException("'seed' cannot be null");
        }
        this.njNibPNp = new CuakH3s9(bArr);
        this.vo5p9AUA = new VI3TfJlk(i10);
    }
}
