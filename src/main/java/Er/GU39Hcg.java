package Er;

/* JADX INFO: loaded from: classes5.dex */
public final class GU39Hcg extends W7Cnq5 {
    public static final byte[] uYRSwDm = {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1};

    public GU39Hcg() {
        super(uYRSwDm, org.bouncycastle.crypto.SFMiYa.ANY);
    }

    @Override // wt.Lx1jI
    public wt.Lx1jI copy() {
        return new GU39Hcg(this);
    }

    @Override // Er.W7Cnq5, org.bouncycastle.crypto.LksRT6
    public int doFinal(byte[] bArr, int i10) {
        byte[] bArr2 = new byte[64];
        super.doFinal(bArr2, 0);
        System.arraycopy(bArr2, 32, bArr, i10, 32);
        return 32;
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public String getAlgorithmName() {
        return "GOST3411-2012-256";
    }

    @Override // Er.W7Cnq5, org.bouncycastle.crypto.LksRT6
    public int getDigestSize() {
        return 32;
    }

    public GU39Hcg(GU39Hcg gU39Hcg) {
        super(uYRSwDm, gU39Hcg.zPJpxWz);
        eszJ2B0a(gU39Hcg);
    }
}
