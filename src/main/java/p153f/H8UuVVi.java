package p153f;

import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class H8UuVVi extends HicDZW {
    public H8UuVVi(byte[] bArr, int i10) {
        super(bArr, i10);
    }

    public static int[] uYRSwDm(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[16];
        HicDZW.qLLw0g(iArr3, iArr);
        iArr3[12] = iArr2[0];
        iArr3[13] = iArr2[1];
        iArr3[14] = iArr2[2];
        iArr3[15] = iArr2[3];
        HicDZW.q1ORKN(iArr3);
        iArr3[4] = iArr3[12];
        iArr3[5] = iArr3[13];
        iArr3[6] = iArr3[14];
        iArr3[7] = iArr3[15];
        return Arrays.copyOf(iArr3, 8);
    }

    @Override // p153f.HicDZW
    public int dUI84() {
        return 24;
    }

    @Override // p153f.HicDZW
    public int[] zDWsfFRp(int[] iArr, int i10) {
        if (iArr.length != dUI84() / 4) {
            throw new IllegalArgumentException(String.format("XChaCha20 uses 192-bit nonces, but got a %d-bit nonce", Integer.valueOf(iArr.length * 32)));
        }
        int[] iArr2 = new int[16];
        HicDZW.qLLw0g(iArr2, uYRSwDm(this.eszJ2B0a, iArr));
        iArr2[12] = i10;
        iArr2[13] = 0;
        iArr2[14] = iArr[4];
        iArr2[15] = iArr[5];
        return iArr2;
    }
}
