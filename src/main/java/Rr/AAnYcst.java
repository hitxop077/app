package Rr;

import java.util.Hashtable;
import kotlin.UByte;
import org.bouncycastle.crypto.LksRT6;
import wt.HicDZW;

/* JADX INFO: loaded from: classes5.dex */
public class AAnYcst implements RFQ3AA8 {
    public static final byte[] oZ7qYn = {1};
    public static final Hashtable rjljd6i;
    public byte[] aXYSYCVY;
    public int dUI84;
    public byte[] eLbhX59K;
    public LksRT6 eszJ2B0a;
    public Qr.AAnYcst ivfTYNl;
    public int osx7Pl0E;
    public long zDWsfFRp;

    static {
        Hashtable hashtable = new Hashtable();
        rjljd6i = hashtable;
        hashtable.put("SHA-1", HicDZW.ivfTYNl(440));
        hashtable.put("SHA-224", HicDZW.ivfTYNl(440));
        hashtable.put("SHA-256", HicDZW.ivfTYNl(440));
        hashtable.put("SHA-512/256", HicDZW.ivfTYNl(440));
        hashtable.put("SHA-512/224", HicDZW.ivfTYNl(440));
        hashtable.put("SHA-384", HicDZW.ivfTYNl(888));
        hashtable.put("SHA-512", HicDZW.ivfTYNl(888));
    }

    public AAnYcst(LksRT6 lksRT6, int i10, Qr.AAnYcst aAnYcst, byte[] bArr, byte[] bArr2) {
        if (i10 > LNd998w.eszJ2B0a(lksRT6)) {
            throw new IllegalArgumentException("Requested security strength is not supported by the derivation function");
        }
        if (aAnYcst.entropySize() < i10) {
            throw new IllegalArgumentException("Not enough entropy for security strength required");
        }
        this.eszJ2B0a = lksRT6;
        this.ivfTYNl = aAnYcst;
        this.osx7Pl0E = i10;
        this.dUI84 = ((Integer) rjljd6i.get(lksRT6.getAlgorithmName())).intValue();
        byte[] bArrELbhX59K = LNd998w.eLbhX59K(this.eszJ2B0a, wt.MY3jR.rJCQt16(ivfTYNl(), bArr2, bArr), this.dUI84);
        this.aXYSYCVY = bArrELbhX59K;
        byte[] bArr3 = new byte[bArrELbhX59K.length + 1];
        System.arraycopy(bArrELbhX59K, 0, bArr3, 1, bArrELbhX59K.length);
        this.eLbhX59K = LNd998w.eLbhX59K(this.eszJ2B0a, bArr3, this.dUI84);
        this.zDWsfFRp = 1L;
    }

    private byte[] ivfTYNl() {
        byte[] entropy = this.ivfTYNl.getEntropy();
        if (entropy.length >= (this.osx7Pl0E + 7) / 8) {
            return entropy;
        }
        throw new IllegalStateException("Insufficient entropy provided by entropy source");
    }

    @Override // Rr.RFQ3AA8
    public void aXYSYCVY(byte[] bArr) {
        byte[] bArrELbhX59K = LNd998w.eLbhX59K(this.eszJ2B0a, wt.MY3jR.jAM6dcNA(oZ7qYn, this.aXYSYCVY, ivfTYNl(), bArr), this.dUI84);
        this.aXYSYCVY = bArrELbhX59K;
        byte[] bArr2 = new byte[bArrELbhX59K.length + 1];
        bArr2[0] = 0;
        System.arraycopy(bArrELbhX59K, 0, bArr2, 1, bArrELbhX59K.length);
        this.eLbhX59K = LNd998w.eLbhX59K(this.eszJ2B0a, bArr2, this.dUI84);
        this.zDWsfFRp = 1L;
    }

    public final byte[] dUI84(byte[] bArr, int i10) {
        int i11 = i10 / 8;
        int digestSize = i11 / this.eszJ2B0a.getDigestSize();
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        byte[] bArr3 = new byte[i11];
        int digestSize2 = this.eszJ2B0a.getDigestSize();
        byte[] bArr4 = new byte[digestSize2];
        for (int i12 = 0; i12 <= digestSize; i12++) {
            zDWsfFRp(bArr2, bArr4);
            int i13 = i12 * digestSize2;
            int i14 = i11 - i13;
            if (i14 > digestSize2) {
                i14 = digestSize2;
            }
            System.arraycopy(bArr4, 0, bArr3, i13, i14);
            eLbhX59K(bArr2, oZ7qYn);
        }
        return bArr3;
    }

    public final void eLbhX59K(byte[] bArr, byte[] bArr2) {
        int i10 = 0;
        for (int i11 = 1; i11 <= bArr2.length; i11++) {
            int i12 = (bArr[bArr.length - i11] & UByte.MAX_VALUE) + (bArr2[bArr2.length - i11] & UByte.MAX_VALUE) + i10;
            i10 = i12 > 255 ? 1 : 0;
            bArr[bArr.length - i11] = (byte) i12;
        }
        for (int length = bArr2.length + 1; length <= bArr.length; length++) {
            int i13 = (bArr[bArr.length - length] & UByte.MAX_VALUE) + i10;
            i10 = i13 > 255 ? 1 : 0;
            bArr[bArr.length - length] = (byte) i13;
        }
    }

    @Override // Rr.RFQ3AA8
    public int eszJ2B0a(byte[] bArr, byte[] bArr2, boolean z10) {
        int length = bArr.length * 8;
        if (length > 262144) {
            throw new IllegalArgumentException("Number of bits per request limited to 262144");
        }
        if (this.zDWsfFRp > 140737488355328L) {
            return -1;
        }
        if (z10) {
            aXYSYCVY(bArr2);
            bArr2 = null;
        }
        if (bArr2 != null) {
            byte[] bArr3 = this.aXYSYCVY;
            byte[] bArr4 = new byte[bArr3.length + 1 + bArr2.length];
            bArr4[0] = 2;
            System.arraycopy(bArr3, 0, bArr4, 1, bArr3.length);
            System.arraycopy(bArr2, 0, bArr4, this.aXYSYCVY.length + 1, bArr2.length);
            eLbhX59K(this.aXYSYCVY, osx7Pl0E(bArr4));
        }
        byte[] bArrDUI84 = dUI84(this.aXYSYCVY, length);
        byte[] bArr5 = this.aXYSYCVY;
        byte[] bArr6 = new byte[bArr5.length + 1];
        System.arraycopy(bArr5, 0, bArr6, 1, bArr5.length);
        bArr6[0] = 3;
        eLbhX59K(this.aXYSYCVY, osx7Pl0E(bArr6));
        eLbhX59K(this.aXYSYCVY, this.eLbhX59K);
        long j10 = this.zDWsfFRp;
        eLbhX59K(this.aXYSYCVY, new byte[]{(byte) (j10 >> 24), (byte) (j10 >> 16), (byte) (j10 >> 8), (byte) j10});
        this.zDWsfFRp++;
        System.arraycopy(bArrDUI84, 0, bArr, 0, bArr.length);
        return length;
    }

    public final byte[] osx7Pl0E(byte[] bArr) {
        byte[] bArr2 = new byte[this.eszJ2B0a.getDigestSize()];
        zDWsfFRp(bArr, bArr2);
        return bArr2;
    }

    public final void zDWsfFRp(byte[] bArr, byte[] bArr2) {
        this.eszJ2B0a.update(bArr, 0, bArr.length);
        this.eszJ2B0a.doFinal(bArr2, 0);
    }
}
