package Qs;

import org.bouncycastle.crypto.LksRT6;

/* JADX INFO: loaded from: classes5.dex */
public class Gyx10a {
    public final byte[] aXYSYCVY;
    public final LksRT6 eLbhX59K;
    public final byte[] eszJ2B0a;
    public int ivfTYNl;
    public int zDWsfFRp;

    public Gyx10a(byte[] bArr, byte[] bArr2, LksRT6 lksRT6) {
        this.eszJ2B0a = bArr;
        this.aXYSYCVY = bArr2;
        this.eLbhX59K = lksRT6;
    }

    public void aXYSYCVY(byte[] bArr, boolean z10, int i10) {
        eLbhX59K(bArr, i10);
        if (z10) {
            this.ivfTYNl++;
        }
    }

    public byte[] eLbhX59K(byte[] bArr, int i10) {
        if (bArr.length - i10 < this.eLbhX59K.getDigestSize()) {
            throw new IllegalArgumentException("target length is less than digest size.");
        }
        LksRT6 lksRT6 = this.eLbhX59K;
        byte[] bArr2 = this.eszJ2B0a;
        lksRT6.update(bArr2, 0, bArr2.length);
        this.eLbhX59K.update((byte) (this.zDWsfFRp >>> 24));
        this.eLbhX59K.update((byte) (this.zDWsfFRp >>> 16));
        this.eLbhX59K.update((byte) (this.zDWsfFRp >>> 8));
        this.eLbhX59K.update((byte) this.zDWsfFRp);
        this.eLbhX59K.update((byte) (this.ivfTYNl >>> 8));
        this.eLbhX59K.update((byte) this.ivfTYNl);
        this.eLbhX59K.update((byte) -1);
        LksRT6 lksRT7 = this.eLbhX59K;
        byte[] bArr3 = this.aXYSYCVY;
        lksRT7.update(bArr3, 0, bArr3.length);
        this.eLbhX59K.doFinal(bArr, i10);
        return bArr;
    }

    public void eszJ2B0a(byte[] bArr, boolean z10) {
        aXYSYCVY(bArr, z10, 0);
    }

    public void ivfTYNl(int i10) {
        this.zDWsfFRp = i10;
    }

    public void zDWsfFRp(int i10) {
        this.ivfTYNl = i10;
    }
}
