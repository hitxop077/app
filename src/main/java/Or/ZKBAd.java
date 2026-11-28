package Or;

/* JADX INFO: loaded from: classes5.dex */
public final class ZKBAd extends AAnYcst {
    public final As.AAnYcst.GU39Hcg vo5p9AUA;

    public ZKBAd(As.AAnYcst.GU39Hcg gU39Hcg) {
        super(false);
        if (gU39Hcg == null) {
            throw new NullPointerException("'publicPoint' cannot be null");
        }
        this.vo5p9AUA = gU39Hcg;
    }

    public static As.AAnYcst.GU39Hcg eLbhX59K(byte[] bArr, int i10) {
        As.AAnYcst.GU39Hcg gU39HcgRrOpSI = As.AAnYcst.rrOpSI(bArr, i10);
        if (gU39HcgRrOpSI != null) {
            return gU39HcgRrOpSI;
        }
        throw new IllegalArgumentException("invalid public key");
    }

    private static byte[] zDWsfFRp(byte[] bArr) {
        if (bArr.length == 32) {
            return bArr;
        }
        throw new IllegalArgumentException("'buf' must have length 32");
    }

    public void aXYSYCVY(byte[] bArr, int i10) {
        As.AAnYcst.q1ORKN(this.vo5p9AUA, bArr, i10);
    }

    public byte[] getEncoded() {
        byte[] bArr = new byte[32];
        aXYSYCVY(bArr, 0);
        return bArr;
    }

    public boolean ivfTYNl(int i10, byte[] bArr, byte[] bArr2, int i11, int i12, byte[] bArr3, int i13) {
        if (i10 == 0) {
            if (bArr == null) {
                return As.AAnYcst.hOK23P5(bArr3, i13, this.vo5p9AUA, bArr2, i11, i12);
            }
            throw new IllegalArgumentException("ctx");
        }
        if (i10 == 1) {
            if (bArr == null) {
                throw new NullPointerException("'ctx' cannot be null");
            }
            if (bArr.length <= 255) {
                return As.AAnYcst.yiLiUsMh(bArr3, i13, this.vo5p9AUA, bArr, bArr2, i11, i12);
            }
            throw new IllegalArgumentException("ctx");
        }
        if (i10 != 2) {
            throw new IllegalArgumentException("algorithm");
        }
        if (bArr == null) {
            throw new NullPointerException("'ctx' cannot be null");
        }
        if (bArr.length > 255) {
            throw new IllegalArgumentException("ctx");
        }
        if (64 == i12) {
            return As.AAnYcst.gOqrBax(bArr3, i13, this.vo5p9AUA, bArr, bArr2, i11);
        }
        throw new IllegalArgumentException("msgLen");
    }

    public ZKBAd(byte[] bArr) {
        this(zDWsfFRp(bArr), 0);
    }

    public ZKBAd(byte[] bArr, int i10) {
        super(false);
        this.vo5p9AUA = eLbhX59K(bArr, i10);
    }
}
