package Er;

import org.bouncycastle.crypto.Kuh1mAB7;

/* JADX INFO: loaded from: classes5.dex */
public class ZKBAd extends SFMiYa implements Kuh1mAB7 {
    public ZKBAd(int i10) {
        super(uTIfLNK0(i10), org.bouncycastle.crypto.SFMiYa.ANY);
    }

    public static int uTIfLNK0(int i10) {
        if (i10 == 128 || i10 == 256) {
            return i10;
        }
        throw new IllegalArgumentException("'bitStrength' " + i10 + " not supported for SHAKE");
    }

    @Override // org.bouncycastle.crypto.Kuh1mAB7
    public int aXYSYCVY(byte[] bArr, int i10, int i11) {
        int iUYRSwDm = uYRSwDm(bArr, i10, i11);
        reset();
        return iUYRSwDm;
    }

    @Override // Er.SFMiYa, org.bouncycastle.crypto.LksRT6
    public int doFinal(byte[] bArr, int i10) {
        return aXYSYCVY(bArr, i10, getDigestSize());
    }

    @Override // Er.SFMiYa, org.bouncycastle.crypto.LksRT6
    public String getAlgorithmName() {
        return "SHAKE" + this.osx7Pl0E;
    }

    @Override // Er.SFMiYa, org.bouncycastle.crypto.LksRT6
    public int getDigestSize() {
        return this.osx7Pl0E / 4;
    }

    @Override // Er.SFMiYa
    public org.bouncycastle.crypto.VVpVRy oZ7qYn() {
        return UjGBKKw.aXYSYCVY(this, this.eszJ2B0a);
    }

    public int uYRSwDm(byte[] bArr, int i10, int i11) {
        if (!this.dUI84) {
            dUI84(15, 4);
        }
        q1ORKN(bArr, i10, ((long) i11) * 8);
        return i11;
    }

    public ZKBAd(int i10, org.bouncycastle.crypto.SFMiYa sFMiYa) {
        super(uTIfLNK0(i10), sFMiYa);
    }

    public ZKBAd(ZKBAd zKBAd) {
        super(zKBAd);
    }
}
