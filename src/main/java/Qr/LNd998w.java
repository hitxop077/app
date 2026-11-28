package Qr;

/* JADX INFO: loaded from: classes5.dex */
public abstract class LNd998w {
    public static byte[] eszJ2B0a(AAnYcst aAnYcst, int i10) {
        byte[] bArr = new byte[i10];
        if (i10 * 8 <= aAnYcst.entropySize()) {
            System.arraycopy(aAnYcst.getEntropy(), 0, bArr, 0, i10);
            return bArr;
        }
        int iEntropySize = aAnYcst.entropySize() / 8;
        for (int i11 = 0; i11 < i10; i11 += iEntropySize) {
            byte[] entropy = aAnYcst.getEntropy();
            int i12 = i10 - i11;
            if (entropy.length <= i12) {
                System.arraycopy(entropy, 0, bArr, i11, entropy.length);
            } else {
                System.arraycopy(entropy, 0, bArr, i11, i12);
            }
        }
        return bArr;
    }
}
