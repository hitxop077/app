package Gr;

/* JADX INFO: loaded from: classes5.dex */
public class IJQvNt extends ECK8f {
    @Override // Gr.ECK8f, org.bouncycastle.crypto.BgOcqi
    public String getAlgorithmName() {
        return "XSalsa20";
    }

    @Override // Gr.ECK8f
    public void mTWLV(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            throw new IllegalArgumentException(getAlgorithmName() + " doesn't support re-init with null key");
        }
        if (bArr.length != 32) {
            throw new IllegalArgumentException(getAlgorithmName() + " requires a 256 bit key");
        }
        super.mTWLV(bArr, bArr2);
        wt.SFMiYa.yxejkub(bArr2, 8, this.eLbhX59K, 8, 2);
        int[] iArr = this.eLbhX59K;
        int[] iArr2 = new int[iArr.length];
        ECK8f.yxejkub(20, iArr, iArr2);
        int[] iArr3 = this.eLbhX59K;
        iArr3[1] = iArr2[0] - iArr3[0];
        iArr3[2] = iArr2[5] - iArr3[5];
        iArr3[3] = iArr2[10] - iArr3[10];
        iArr3[4] = iArr2[15] - iArr3[15];
        iArr3[11] = iArr2[6] - iArr3[6];
        iArr3[12] = iArr2[7] - iArr3[7];
        iArr3[13] = iArr2[8] - iArr3[8];
        iArr3[14] = iArr2[9] - iArr3[9];
        wt.SFMiYa.yxejkub(bArr2, 16, iArr3, 6, 2);
    }

    @Override // Gr.ECK8f
    public int osx7Pl0E() {
        return 24;
    }
}
