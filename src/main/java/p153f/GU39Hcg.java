package p153f;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class GU39Hcg extends HicDZW {
    public GU39Hcg(byte[] bArr, int i10) {
        super(bArr, i10);
    }

    @Override // p153f.HicDZW
    public int dUI84() {
        return 12;
    }

    @Override // p153f.HicDZW
    public int[] zDWsfFRp(int[] iArr, int i10) {
        if (iArr.length != dUI84() / 4) {
            throw new IllegalArgumentException(String.format("ChaCha20 uses 96-bit nonces, but got a %d-bit nonce", Integer.valueOf(iArr.length * 32)));
        }
        int[] iArr2 = new int[16];
        HicDZW.qLLw0g(iArr2, this.eszJ2B0a);
        iArr2[12] = i10;
        System.arraycopy(iArr, 0, iArr2, 13, iArr.length);
        return iArr2;
    }
}
