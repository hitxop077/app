package Qs;

import org.bouncycastle.crypto.LksRT6;

/* JADX INFO: loaded from: classes5.dex */
public class XbU7b {
    public final byte[] aXYSYCVY;
    public final int eLbhX59K;
    public final N1vNRFSd eszJ2B0a;
    public final byte[] zDWsfFRp;

    public XbU7b(N1vNRFSd n1vNRFSd, byte[] bArr, int i10, byte[] bArr2) {
        this.eszJ2B0a = n1vNRFSd;
        this.aXYSYCVY = bArr;
        this.eLbhX59K = i10;
        this.zDWsfFRp = bArr2;
    }

    public byte[] aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public N1vNRFSd eLbhX59K() {
        return this.eszJ2B0a;
    }

    public Gyx10a eszJ2B0a() {
        Gyx10a gyx10a = new Gyx10a(this.aXYSYCVY, this.zDWsfFRp, AAnYcst.eLbhX59K(this.eszJ2B0a));
        gyx10a.ivfTYNl(this.eLbhX59K);
        return gyx10a;
    }

    public HicDZW ivfTYNl(SFMiYa sFMiYa, byte[][] bArr) {
        byte[] bArr2 = new byte[this.eszJ2B0a.zDWsfFRp()];
        Gyx10a gyx10aEszJ2B0a = eszJ2B0a();
        gyx10aEszJ2B0a.zDWsfFRp(-3);
        gyx10aEszJ2B0a.eszJ2B0a(bArr2, false);
        LksRT6 lksRT6ELbhX59K = AAnYcst.eLbhX59K(this.eszJ2B0a);
        VI3TfJlk.eszJ2B0a(aXYSYCVY(), lksRT6ELbhX59K);
        VI3TfJlk.eLbhX59K(zDWsfFRp(), lksRT6ELbhX59K);
        VI3TfJlk.aXYSYCVY((short) -32383, lksRT6ELbhX59K);
        VI3TfJlk.eszJ2B0a(bArr2, lksRT6ELbhX59K);
        return new HicDZW(this, sFMiYa, lksRT6ELbhX59K, bArr2, bArr);
    }

    public int zDWsfFRp() {
        return this.eLbhX59K;
    }
}
