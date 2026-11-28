package p729y1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public enum XbU7b {
    L(1),
    M(0),
    Q(3),
    H(2);

    private static final XbU7b[] FOR_BITS;
    private final int bits;

    static {
        XbU7b xbU7b = L;
        XbU7b xbU7b2 = M;
        XbU7b xbU7b3 = Q;
        FOR_BITS = new XbU7b[]{xbU7b2, xbU7b, H, xbU7b3};
    }

    XbU7b(int i10) {
        this.bits = i10;
    }

    public static XbU7b forBits(int i10) {
        if (i10 >= 0) {
            XbU7b[] xbU7bArr = FOR_BITS;
            if (i10 < xbU7bArr.length) {
                return xbU7bArr[i10];
            }
        }
        throw new IllegalArgumentException();
    }

    public int getBits() {
        return this.bits;
    }
}
