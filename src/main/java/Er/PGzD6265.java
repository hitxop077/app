package Er;

/* JADX INFO: loaded from: classes5.dex */
public class PGzD6265 extends U080F {
    public PGzD6265() {
        this(org.bouncycastle.crypto.SFMiYa.ANY);
    }

    @Override // wt.Lx1jI
    public wt.Lx1jI copy() {
        return new PGzD6265(this);
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public int doFinal(byte[] bArr, int i10) {
        qLLw0g();
        wt.SFMiYa.oyaOvpOs(this.osx7Pl0E, bArr, i10);
        wt.SFMiYa.oyaOvpOs(this.dUI84, bArr, i10 + 8);
        wt.SFMiYa.oyaOvpOs(this.oZ7qYn, bArr, i10 + 16);
        wt.SFMiYa.oyaOvpOs(this.rjljd6i, bArr, i10 + 24);
        wt.SFMiYa.oyaOvpOs(this.zPJpxWz, bArr, i10 + 32);
        wt.SFMiYa.oyaOvpOs(this.qLLw0g, bArr, i10 + 40);
        reset();
        return 48;
    }

    @Override // wt.Lx1jI
    public void eszJ2B0a(wt.Lx1jI lx1jI) {
        super.zPJpxWz((PGzD6265) lx1jI);
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public String getAlgorithmName() {
        return "SHA-384";
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public int getDigestSize() {
        return 48;
    }

    @Override // Er.U080F, org.bouncycastle.crypto.LksRT6
    public void reset() {
        super.reset();
        this.osx7Pl0E = -3766243637369397544L;
        this.dUI84 = 7105036623409894663L;
        this.oZ7qYn = -7973340178411365097L;
        this.rjljd6i = 1526699215303891257L;
        this.zPJpxWz = 7436329637833083697L;
        this.qLLw0g = -8163818279084223215L;
        this.q1ORKN = -2662702644619276377L;
        this.uTIfLNK0 = 5167115440072839076L;
    }

    public org.bouncycastle.crypto.VVpVRy yxejkub() {
        return UjGBKKw.eszJ2B0a(this, 256, this.eszJ2B0a);
    }

    public PGzD6265(PGzD6265 pGzD6265) {
        super(pGzD6265);
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(yxejkub());
    }

    public PGzD6265(org.bouncycastle.crypto.SFMiYa sFMiYa) {
        super(sFMiYa);
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(yxejkub());
        reset();
    }
}
