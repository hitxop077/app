package Ks;

/* JADX INFO: loaded from: classes5.dex */
public class XbU7b implements org.bouncycastle.crypto.JQAVH {
    public static final XbU7b bBHqyf;
    public static int[] pz7TsV;
    public static final XbU7b xnFvJEz;
    public final int fdmP9GD;
    public final int gmzPK;
    public final String njNibPNp;
    public final int vo5p9AUA;
    public final LNd998w vskcqLTQ;
    public final boolean xINpNt2d;
    public final int zYD7SXW6;
    public static int[] dNE3s = {10, 9, 6, 0};
    public static int[] i2VlO = {7, 2, 1, 0};
    public static int[] zigsCJW = {8, 0};
    public static int[] ca3iT = {7, 2, 1, 0};
    public static final XbU7b cOkM2 = new XbU7b("mceliece460896", 13, 4608, 96, dNE3s, false, 192);
    public static final XbU7b sRtu3PUY = new XbU7b("mceliece460896f", 13, 4608, 96, dNE3s, true, 192);
    public static final XbU7b ytgMq = new XbU7b("mceliece6688128", 13, 6688, 128, i2VlO, false, 256);
    public static final XbU7b lw3QOa = new XbU7b("mceliece6688128f", 13, 6688, 128, i2VlO, true, 256);
    public static final XbU7b qLTwSRg = new XbU7b("mceliece6960119", 13, 6960, 119, zigsCJW, false, 256);
    public static final XbU7b kEFka3 = new XbU7b("mceliece6960119f", 13, 6960, 119, zigsCJW, true, 256);
    public static final XbU7b nhkrxQ = new XbU7b("mceliece8192128", 13, 8192, 128, ca3iT, false, 256);
    public static final XbU7b gzG2nSGx = new XbU7b("mceliece8192128f", 13, 8192, 128, ca3iT, true, 256);

    static {
        int[] iArr = {3, 1, 0};
        pz7TsV = iArr;
        bBHqyf = new XbU7b("mceliece348864", 12, 3488, 64, iArr, false, 128);
        xnFvJEz = new XbU7b("mceliece348864f", 12, 3488, 64, pz7TsV, true, 128);
    }

    public XbU7b(String str, int i10, int i11, int i12, int[] iArr, boolean z10, int i13) {
        this.njNibPNp = str;
        this.vo5p9AUA = i10;
        this.gmzPK = i11;
        this.zYD7SXW6 = i12;
        this.xINpNt2d = z10;
        this.fdmP9GD = i13;
        this.vskcqLTQ = new LNd998w(i10, i11, i12, iArr, z10, i13);
    }

    public String aXYSYCVY() {
        return this.njNibPNp;
    }

    public int eLbhX59K() {
        return this.zYD7SXW6;
    }

    public LNd998w eszJ2B0a() {
        return this.vskcqLTQ;
    }
}
