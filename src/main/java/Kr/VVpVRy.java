package Kr;

import Or.Db8eU7XV;

/* JADX INFO: loaded from: classes5.dex */
public class VVpVRy implements org.bouncycastle.crypto.N1vNRFSd {
    public int aXYSYCVY;
    public boolean dUI84;
    public byte[] eLbhX59K;
    public int eszJ2B0a;
    public org.bouncycastle.crypto.N1vNRFSd ivfTYNl;
    public boolean osx7Pl0E = false;
    public byte[] zDWsfFRp;

    public VVpVRy(org.bouncycastle.crypto.N1vNRFSd n1vNRFSd) {
        this.aXYSYCVY = n1vNRFSd.eszJ2B0a();
        this.ivfTYNl = n1vNRFSd;
    }

    private void dUI84(byte[] bArr) {
        byte[] bArrEszJ2B0a = Jg4Z0Io9.eszJ2B0a(this.eLbhX59K, this.eszJ2B0a - this.aXYSYCVY);
        System.arraycopy(bArrEszJ2B0a, 0, this.eLbhX59K, 0, bArrEszJ2B0a.length);
        System.arraycopy(bArr, 0, this.eLbhX59K, bArrEszJ2B0a.length, this.eszJ2B0a - bArrEszJ2B0a.length);
    }

    private void oZ7qYn() {
        int i10 = this.eszJ2B0a;
        this.eLbhX59K = new byte[i10];
        this.zDWsfFRp = new byte[i10];
    }

    private void rjljd6i() {
        this.eszJ2B0a = this.aXYSYCVY;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eLbhX59K(byte[] bArr, int i10, byte[] bArr2, int i11) {
        return this.dUI84 ? osx7Pl0E(bArr, i10, bArr2, i11) : ivfTYNl(bArr, i10, bArr2, i11);
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eszJ2B0a() {
        return this.aXYSYCVY;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public String getAlgorithmName() {
        return this.ivfTYNl.getAlgorithmName() + "/CBC";
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        org.bouncycastle.crypto.N1vNRFSd n1vNRFSd;
        this.dUI84 = z10;
        if (jqavh instanceof Db8eU7XV) {
            Db8eU7XV db8eU7XV = (Db8eU7XV) jqavh;
            byte[] bArrEszJ2B0a = db8eU7XV.eszJ2B0a();
            if (bArrEszJ2B0a.length < this.aXYSYCVY) {
                throw new IllegalArgumentException("Parameter m must blockSize <= m");
            }
            this.eszJ2B0a = bArrEszJ2B0a.length;
            oZ7qYn();
            byte[] bArrOZ7qYn = wt.MY3jR.oZ7qYn(bArrEszJ2B0a);
            this.zDWsfFRp = bArrOZ7qYn;
            System.arraycopy(bArrOZ7qYn, 0, this.eLbhX59K, 0, bArrOZ7qYn.length);
            if (db8eU7XV.aXYSYCVY() != null) {
                n1vNRFSd = this.ivfTYNl;
                jqavh = db8eU7XV.aXYSYCVY();
                n1vNRFSd.init(z10, jqavh);
            }
        } else {
            rjljd6i();
            oZ7qYn();
            byte[] bArr = this.zDWsfFRp;
            System.arraycopy(bArr, 0, this.eLbhX59K, 0, bArr.length);
            if (jqavh != null) {
                n1vNRFSd = this.ivfTYNl;
                n1vNRFSd.init(z10, jqavh);
            }
        }
        this.osx7Pl0E = true;
    }

    public final int ivfTYNl(byte[] bArr, int i10, byte[] bArr2, int i11) {
        byte[] bArrAXYSYCVY = Jg4Z0Io9.aXYSYCVY(this.eLbhX59K, this.aXYSYCVY);
        byte[] bArrELbhX59K = Jg4Z0Io9.eLbhX59K(bArr, this.aXYSYCVY, i10);
        byte[] bArr3 = new byte[bArrELbhX59K.length];
        this.ivfTYNl.eLbhX59K(bArrELbhX59K, 0, bArr3, 0);
        byte[] bArrZDWsfFRp = Jg4Z0Io9.zDWsfFRp(bArr3, bArrAXYSYCVY);
        System.arraycopy(bArrZDWsfFRp, 0, bArr2, i11, bArrZDWsfFRp.length);
        if (bArr2.length > i11 + bArrZDWsfFRp.length) {
            dUI84(bArrELbhX59K);
        }
        return bArrZDWsfFRp.length;
    }

    public final int osx7Pl0E(byte[] bArr, int i10, byte[] bArr2, int i11) {
        byte[] bArrZDWsfFRp = Jg4Z0Io9.zDWsfFRp(Jg4Z0Io9.eLbhX59K(bArr, this.aXYSYCVY, i10), Jg4Z0Io9.aXYSYCVY(this.eLbhX59K, this.aXYSYCVY));
        int length = bArrZDWsfFRp.length;
        byte[] bArr3 = new byte[length];
        this.ivfTYNl.eLbhX59K(bArrZDWsfFRp, 0, bArr3, 0);
        System.arraycopy(bArr3, 0, bArr2, i11, length);
        if (bArr2.length > i11 + bArrZDWsfFRp.length) {
            dUI84(bArr3);
        }
        return length;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void reset() {
        if (this.osx7Pl0E) {
            byte[] bArr = this.zDWsfFRp;
            System.arraycopy(bArr, 0, this.eLbhX59K, 0, bArr.length);
            this.ivfTYNl.reset();
        }
    }
}
