package Qs;

import org.bouncycastle.crypto.LksRT6;

/* JADX INFO: loaded from: classes5.dex */
public class HicDZW implements LksRT6 {
    public final XbU7b aXYSYCVY;
    public final SFMiYa eLbhX59K;
    public final byte[] eszJ2B0a;
    public final Object ivfTYNl = null;
    public volatile LksRT6 osx7Pl0E;
    public final byte[][] zDWsfFRp;

    public HicDZW(XbU7b xbU7b, SFMiYa sFMiYa, LksRT6 lksRT6, byte[] bArr, byte[][] bArr2) {
        this.aXYSYCVY = xbU7b;
        this.eLbhX59K = sFMiYa;
        this.osx7Pl0E = lksRT6;
        this.eszJ2B0a = bArr;
        this.zDWsfFRp = bArr2;
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public int doFinal(byte[] bArr, int i10) {
        return this.osx7Pl0E.doFinal(bArr, i10);
    }

    public byte[][] eLbhX59K() {
        return this.zDWsfFRp;
    }

    public byte[] eszJ2B0a() {
        return this.eszJ2B0a;
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public String getAlgorithmName() {
        return this.osx7Pl0E.getAlgorithmName();
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public int getDigestSize() {
        return this.osx7Pl0E.getDigestSize();
    }

    public byte[] ivfTYNl() {
        byte[] bArr = new byte[34];
        this.osx7Pl0E.doFinal(bArr, 0);
        this.osx7Pl0E = null;
        return bArr;
    }

    public SFMiYa osx7Pl0E() {
        return this.eLbhX59K;
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public void reset() {
        this.osx7Pl0E.reset();
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public void update(byte b10) {
        this.osx7Pl0E.update(b10);
    }

    public XbU7b zDWsfFRp() {
        return this.aXYSYCVY;
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public void update(byte[] bArr, int i10, int i11) {
        this.osx7Pl0E.update(bArr, i10, i11);
    }
}
