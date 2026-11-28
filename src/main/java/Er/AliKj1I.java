package Er;

/* JADX INFO: loaded from: classes5.dex */
public class AliKj1I extends SFMiYa {
    public AliKj1I(int i10) {
        super(uTIfLNK0(i10), org.bouncycastle.crypto.SFMiYa.ANY);
    }

    private static int uTIfLNK0(int i10) {
        if (i10 == 224 || i10 == 256 || i10 == 384 || i10 == 512) {
            return i10;
        }
        throw new IllegalArgumentException("'bitLength' " + i10 + " not supported for SHA-3");
    }

    @Override // Er.SFMiYa, org.bouncycastle.crypto.LksRT6
    public int doFinal(byte[] bArr, int i10) {
        dUI84(2, 2);
        return super.doFinal(bArr, i10);
    }

    @Override // Er.SFMiYa, org.bouncycastle.crypto.LksRT6
    public String getAlgorithmName() {
        return "SHA3-" + this.osx7Pl0E;
    }

    public AliKj1I(int i10, org.bouncycastle.crypto.SFMiYa sFMiYa) {
        super(uTIfLNK0(i10), sFMiYa);
    }

    public AliKj1I(AliKj1I aliKj1I) {
        super(aliKj1I);
    }
}
