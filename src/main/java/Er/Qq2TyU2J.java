package Er;

import Or.VaiTyLF;

/* JADX INFO: loaded from: classes5.dex */
public class Qq2TyU2J implements org.bouncycastle.crypto.IMpOqqn, wt.Lx1jI {
    public AfGFIA aXYSYCVY;
    public final org.bouncycastle.crypto.SFMiYa eszJ2B0a;

    public Qq2TyU2J(int i10, int i11) {
        this(i10, i11, org.bouncycastle.crypto.SFMiYa.ANY);
    }

    @Override // wt.Lx1jI
    public wt.Lx1jI copy() {
        return new Qq2TyU2J(this);
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public int doFinal(byte[] bArr, int i10) {
        return this.aXYSYCVY.osx7Pl0E(bArr, i10);
    }

    public void eLbhX59K(VaiTyLF vaiTyLF) {
        this.aXYSYCVY.rjljd6i(vaiTyLF);
    }

    @Override // wt.Lx1jI
    public void eszJ2B0a(wt.Lx1jI lx1jI) {
        this.aXYSYCVY.eszJ2B0a(((Qq2TyU2J) lx1jI).aXYSYCVY);
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public String getAlgorithmName() {
        return "Skein-" + (this.aXYSYCVY.dUI84() * 8) + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + (this.aXYSYCVY.oZ7qYn() * 8);
    }

    @Override // org.bouncycastle.crypto.IMpOqqn
    public int getByteLength() {
        return this.aXYSYCVY.dUI84();
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public int getDigestSize() {
        return this.aXYSYCVY.oZ7qYn();
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public void reset() {
        this.aXYSYCVY.uTIfLNK0();
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public void update(byte b10) {
        this.aXYSYCVY.jAM6dcNA(b10);
    }

    public Qq2TyU2J(int i10, int i11, org.bouncycastle.crypto.SFMiYa sFMiYa) {
        this.aXYSYCVY = new AfGFIA(i10, i11);
        this.eszJ2B0a = sFMiYa;
        eLbhX59K(null);
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(UjGBKKw.eszJ2B0a(this, getDigestSize() * 4, sFMiYa));
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public void update(byte[] bArr, int i10, int i11) {
        this.aXYSYCVY.rtsRj(bArr, i10, i11);
    }

    public Qq2TyU2J(Qq2TyU2J qq2TyU2J) {
        this.aXYSYCVY = new AfGFIA(qq2TyU2J.aXYSYCVY);
        org.bouncycastle.crypto.SFMiYa sFMiYa = qq2TyU2J.eszJ2B0a;
        this.eszJ2B0a = sFMiYa;
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(UjGBKKw.eszJ2B0a(this, qq2TyU2J.getDigestSize() * 4, sFMiYa));
    }
}
