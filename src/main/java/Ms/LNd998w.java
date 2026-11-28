package Ms;

import org.bouncycastle.crypto.JQAVH;

/* JADX INFO: loaded from: classes5.dex */
public class LNd998w implements JQAVH {
    public final int gmzPK;
    public final String njNibPNp;
    public final int vo5p9AUA;
    public final boolean zYD7SXW6;
    public static final LNd998w xINpNt2d = new LNd998w("kyber512", 2, 256, false);
    public static final LNd998w fdmP9GD = new LNd998w("kyber768", 3, 256, false);
    public static final LNd998w vskcqLTQ = new LNd998w("kyber1024", 4, 256, false);

    public LNd998w(String str, int i10, int i11, boolean z10) {
        this.njNibPNp = str;
        this.vo5p9AUA = i10;
        this.gmzPK = i11;
        this.zYD7SXW6 = z10;
    }

    public String aXYSYCVY() {
        return this.njNibPNp;
    }

    public MY3jR eszJ2B0a() {
        return new MY3jR(this.vo5p9AUA, this.zYD7SXW6);
    }
}
