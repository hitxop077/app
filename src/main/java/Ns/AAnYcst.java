package Ns;

import org.bouncycastle.crypto.JQAVH;

/* JADX INFO: loaded from: classes5.dex */
public class AAnYcst implements JQAVH {
    public final int gmzPK;
    public final String njNibPNp;
    public final int vo5p9AUA;
    public static final AAnYcst zYD7SXW6 = new AAnYcst("falcon-512", 9, 40);
    public static final AAnYcst xINpNt2d = new AAnYcst("falcon-1024", 10, 40);

    public AAnYcst(String str, int i10, int i11) {
        if (i10 < 1 || i10 > 10) {
            throw new IllegalArgumentException("Log N degree should be between 1 and 10");
        }
        this.njNibPNp = str;
        this.vo5p9AUA = i10;
        this.gmzPK = i11;
    }

    public String aXYSYCVY() {
        return this.njNibPNp;
    }

    public int eszJ2B0a() {
        return this.vo5p9AUA;
    }
}
