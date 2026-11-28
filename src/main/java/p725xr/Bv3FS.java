package p725xr;

import java.math.BigInteger;
import p211gr.AliKj1I;
import p211gr.FjjWA4N;
import p211gr.JmXmcSi;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.VI3TfJlk;
import p211gr.W7Cnq5;

/* JADX INFO: loaded from: classes5.dex */
public class Bv3FS extends O5Z56VT6 implements SFMiYa {
    public JmXmcSi njNibPNp;
    public RkdvoZ vo5p9AUA;

    public Bv3FS(int i10, int i11) {
        this(i10, i11, 0, 0);
    }

    public static Bv3FS ivfTYNl(Object obj) {
        if (obj instanceof Bv3FS) {
            return (Bv3FS) obj;
        }
        if (obj != null) {
            return new Bv3FS(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public RkdvoZ dUI84() {
        return this.vo5p9AUA;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(2);
        w7Cnq5.eszJ2B0a(this.njNibPNp);
        w7Cnq5.eszJ2B0a(this.vo5p9AUA);
        return new FjjWA4N(w7Cnq5);
    }

    public JmXmcSi zDWsfFRp() {
        return this.njNibPNp;
    }

    public Bv3FS(int i10, int i11, int i12, int i13) {
        this.njNibPNp = SFMiYa.l7N8t;
        W7Cnq5 w7Cnq5 = new W7Cnq5(3);
        w7Cnq5.eszJ2B0a(new VI3TfJlk(i10));
        if (i12 == 0) {
            if (i13 != 0) {
                throw new IllegalArgumentException("inconsistent k values");
            }
            w7Cnq5.eszJ2B0a(SFMiYa.p9kPGd);
            w7Cnq5.eszJ2B0a(new VI3TfJlk(i11));
        } else {
            if (i12 <= i11 || i13 <= i12) {
                throw new IllegalArgumentException("inconsistent k values");
            }
            w7Cnq5.eszJ2B0a(SFMiYa.mVyDwN);
            W7Cnq5 w7Cnq6 = new W7Cnq5(3);
            w7Cnq6.eszJ2B0a(new VI3TfJlk(i11));
            w7Cnq6.eszJ2B0a(new VI3TfJlk(i12));
            w7Cnq6.eszJ2B0a(new VI3TfJlk(i13));
            w7Cnq5.eszJ2B0a(new FjjWA4N(w7Cnq6));
        }
        this.vo5p9AUA = new FjjWA4N(w7Cnq5);
    }

    public Bv3FS(AliKj1I aliKj1I) {
        this.njNibPNp = JmXmcSi.sgXstV(aliKj1I.ceTXybVl(0));
        this.vo5p9AUA = aliKj1I.ceTXybVl(1).toASN1Primitive();
    }

    public Bv3FS(BigInteger bigInteger) {
        this.njNibPNp = SFMiYa.sgsBv;
        this.vo5p9AUA = new VI3TfJlk(bigInteger);
    }
}
