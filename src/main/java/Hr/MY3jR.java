package Hr;

import Or.O0DWnU;
import org.bouncycastle.crypto.JQAVH;
import org.bouncycastle.crypto.N1vNRFSd;
import wt.SFMiYa;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MY3jR {
    public boolean aXYSYCVY;
    public O0DWnU eLbhX59K;
    public final N1vNRFSd eszJ2B0a;

    public MY3jR(N1vNRFSd n1vNRFSd) {
        this.eszJ2B0a = n1vNRFSd;
    }

    public static short[] dUI84(byte[] bArr) {
        if ((bArr.length & 1) != 0) {
            throw new IllegalArgumentException("data must be an even number of bytes for a wide radix");
        }
        int length = bArr.length / 2;
        short[] sArr = new short[length];
        for (int i10 = 0; i10 != length; i10++) {
            sArr[i10] = SFMiYa.osx7Pl0E(bArr, i10 * 2);
        }
        return sArr;
    }

    public static byte[] osx7Pl0E(short[] sArr) {
        byte[] bArr = new byte[sArr.length * 2];
        for (int i10 = 0; i10 != sArr.length; i10++) {
            SFMiYa.wtGiK9b(sArr[i10], bArr, i10 * 2);
        }
        return bArr;
    }

    public abstract int aXYSYCVY(byte[] bArr, int i10, int i11, byte[] bArr2, int i12);

    public abstract String eLbhX59K();

    public abstract int eszJ2B0a(byte[] bArr, int i10, int i11, byte[] bArr2, int i12);

    public int ivfTYNl(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        throw new IllegalStateException("FPE engine not initialized");
    }

    public abstract void zDWsfFRp(boolean z10, JQAVH jqavh);
}
