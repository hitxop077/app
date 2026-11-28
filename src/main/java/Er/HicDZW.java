package Er;

/* JADX INFO: loaded from: classes5.dex */
public class HicDZW extends W7Cnq5 {
    public static final byte[] uYRSwDm = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};

    public HicDZW() {
        super(uYRSwDm, org.bouncycastle.crypto.SFMiYa.ANY);
    }

    @Override // wt.Lx1jI
    public wt.Lx1jI copy() {
        return new HicDZW(this);
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public String getAlgorithmName() {
        return "GOST3411-2012-512";
    }

    @Override // Er.W7Cnq5, org.bouncycastle.crypto.LksRT6
    public int getDigestSize() {
        return 64;
    }

    public HicDZW(HicDZW hicDZW) {
        super(uYRSwDm, hicDZW.zPJpxWz);
        eszJ2B0a(hicDZW);
    }
}
