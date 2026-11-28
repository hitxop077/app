package Er;

/* JADX INFO: loaded from: classes5.dex */
public class ItX6BnZf extends U080F {
    public ItX6BnZf() {
        this(org.bouncycastle.crypto.SFMiYa.ANY);
    }

    @Override // wt.Lx1jI
    public wt.Lx1jI copy() {
        return new ItX6BnZf(this);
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
        wt.SFMiYa.oyaOvpOs(this.q1ORKN, bArr, i10 + 48);
        wt.SFMiYa.oyaOvpOs(this.uTIfLNK0, bArr, i10 + 56);
        reset();
        return 64;
    }

    @Override // wt.Lx1jI
    public void eszJ2B0a(wt.Lx1jI lx1jI) {
        zPJpxWz((ItX6BnZf) lx1jI);
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public String getAlgorithmName() {
        return "SHA-512";
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public int getDigestSize() {
        return 64;
    }

    @Override // Er.U080F, org.bouncycastle.crypto.LksRT6
    public void reset() {
        super.reset();
        this.osx7Pl0E = 7640891576956012808L;
        this.dUI84 = -4942790177534073029L;
        this.oZ7qYn = 4354685564936845355L;
        this.rjljd6i = -6534734903238641935L;
        this.zPJpxWz = 5840696475078001361L;
        this.qLLw0g = -7276294671716946913L;
        this.q1ORKN = 2270897969802886507L;
        this.uTIfLNK0 = 6620516959819538809L;
    }

    public org.bouncycastle.crypto.VVpVRy yxejkub() {
        return UjGBKKw.eszJ2B0a(this, 256, this.eszJ2B0a);
    }

    public ItX6BnZf(ItX6BnZf itX6BnZf) {
        super(itX6BnZf);
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(yxejkub());
    }

    public ItX6BnZf(org.bouncycastle.crypto.SFMiYa sFMiYa) {
        super(sFMiYa);
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(yxejkub());
        reset();
    }
}
