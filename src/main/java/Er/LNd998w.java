package Er;

/* JADX INFO: loaded from: classes5.dex */
public class LNd998w extends ZKBAd {
    public static final byte[] zPJpxWz = new byte[100];
    public final byte[] rjljd6i;

    public LNd998w(int i10, org.bouncycastle.crypto.SFMiYa sFMiYa, byte[] bArr, byte[] bArr2) {
        super(i10, sFMiYa);
        if ((bArr == null || bArr.length == 0) && (bArr2 == null || bArr2.length == 0)) {
            this.rjljd6i = null;
        } else {
            this.rjljd6i = wt.MY3jR.rJCQt16(UvR31Td.eLbhX59K(this.zDWsfFRp / 8), mTWLV(bArr), mTWLV(bArr2));
            yxejkub();
        }
    }

    @Override // Er.ZKBAd, Er.SFMiYa, org.bouncycastle.crypto.LksRT6
    public String getAlgorithmName() {
        return "CSHAKE" + this.osx7Pl0E;
    }

    public final byte[] mTWLV(byte[] bArr) {
        return (bArr == null || bArr.length == 0) ? UvR31Td.eLbhX59K(0L) : wt.MY3jR.mTWLV(UvR31Td.eLbhX59K(((long) bArr.length) * 8), bArr);
    }

    @Override // Er.SFMiYa, org.bouncycastle.crypto.LksRT6
    public void reset() {
        super.reset();
        if (this.rjljd6i != null) {
            yxejkub();
        }
    }

    @Override // Er.ZKBAd
    public int uYRSwDm(byte[] bArr, int i10, int i11) {
        if (this.rjljd6i == null) {
            return super.uYRSwDm(bArr, i10, i11);
        }
        if (!this.dUI84) {
            dUI84(0, 2);
        }
        q1ORKN(bArr, i10, ((long) i11) * 8);
        return i11;
    }

    public final void yxejkub() {
        int i10 = this.zDWsfFRp / 8;
        byte[] bArr = this.rjljd6i;
        osx7Pl0E(bArr, 0, bArr.length);
        int length = this.rjljd6i.length % i10;
        if (length == 0) {
            return;
        }
        while (true) {
            i10 -= length;
            byte[] bArr2 = zPJpxWz;
            if (i10 <= bArr2.length) {
                osx7Pl0E(bArr2, 0, i10);
                return;
            } else {
                osx7Pl0E(bArr2, 0, bArr2.length);
                length = bArr2.length;
            }
        }
    }

    public LNd998w(int i10, byte[] bArr, byte[] bArr2) {
        this(i10, org.bouncycastle.crypto.SFMiYa.ANY, bArr, bArr2);
    }

    public LNd998w(LNd998w lNd998w) {
        super(lNd998w);
        this.rjljd6i = wt.MY3jR.oZ7qYn(lNd998w.rjljd6i);
    }
}
