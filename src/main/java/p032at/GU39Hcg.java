package p032at;

import org.bouncycastle.crypto.Kuh1mAB7;
import org.bouncycastle.crypto.LksRT6;
import p211gr.JmXmcSi;

/* JADX INFO: loaded from: classes5.dex */
public final class GU39Hcg {
    public final int aXYSYCVY;
    public final LksRT6 eszJ2B0a;

    public GU39Hcg(JmXmcSi jmXmcSi, int i10) {
        if (jmXmcSi == null) {
            throw new NullPointerException("digest == null");
        }
        this.eszJ2B0a = XbU7b.eszJ2B0a(jmXmcSi);
        this.aXYSYCVY = i10;
    }

    public byte[] aXYSYCVY(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int i10 = this.aXYSYCVY;
        if (length != i10) {
            throw new IllegalArgumentException("wrong key length");
        }
        if (bArr2.length == i10 * 2) {
            return zDWsfFRp(1, bArr, bArr2);
        }
        throw new IllegalArgumentException("wrong in length");
    }

    public byte[] eLbhX59K(byte[] bArr, byte[] bArr2) {
        if (bArr.length != this.aXYSYCVY) {
            throw new IllegalArgumentException("wrong key length");
        }
        if (bArr2.length == 32) {
            return zDWsfFRp(3, bArr, bArr2);
        }
        throw new IllegalArgumentException("wrong address length");
    }

    public byte[] eszJ2B0a(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int i10 = this.aXYSYCVY;
        if (length != i10) {
            throw new IllegalArgumentException("wrong key length");
        }
        if (bArr2.length == i10) {
            return zDWsfFRp(0, bArr, bArr2);
        }
        throw new IllegalArgumentException("wrong in length");
    }

    public final byte[] zDWsfFRp(int i10, byte[] bArr, byte[] bArr2) {
        byte[] bArrRJCQt16 = IMpOqqn.rJCQt16(i10, this.aXYSYCVY);
        this.eszJ2B0a.update(bArrRJCQt16, 0, bArrRJCQt16.length);
        this.eszJ2B0a.update(bArr, 0, bArr.length);
        this.eszJ2B0a.update(bArr2, 0, bArr2.length);
        int i11 = this.aXYSYCVY;
        byte[] bArr3 = new byte[i11];
        LksRT6 lksRT6 = this.eszJ2B0a;
        if (lksRT6 instanceof Kuh1mAB7) {
            ((Kuh1mAB7) lksRT6).aXYSYCVY(bArr3, 0, i11);
            return bArr3;
        }
        lksRT6.doFinal(bArr3, 0);
        return bArr3;
    }
}
