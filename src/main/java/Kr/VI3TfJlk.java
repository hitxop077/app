package Kr;

import Or.Db8eU7XV;
import org.bouncycastle.crypto.CWlPQz9u;

/* JADX INFO: loaded from: classes5.dex */
public class VI3TfJlk extends CWlPQz9u {
    public int aXYSYCVY;
    public org.bouncycastle.crypto.N1vNRFSd dUI84;
    public int eLbhX59K;
    public byte[] ivfTYNl;
    public int oZ7qYn;
    public byte[] osx7Pl0E;
    public boolean rjljd6i;
    public byte[] zDWsfFRp;

    public VI3TfJlk(org.bouncycastle.crypto.N1vNRFSd n1vNRFSd) {
        super(n1vNRFSd);
        this.rjljd6i = false;
        int iEszJ2B0a = n1vNRFSd.eszJ2B0a();
        this.eLbhX59K = iEszJ2B0a;
        this.dUI84 = n1vNRFSd;
        this.osx7Pl0E = new byte[iEszJ2B0a];
    }

    private void qLLw0g() {
        this.aXYSYCVY = this.eLbhX59K * 2;
    }

    private void zPJpxWz() {
        int i10 = this.aXYSYCVY;
        this.zDWsfFRp = new byte[i10];
        this.ivfTYNl = new byte[i10];
    }

    public final void dUI84() {
        byte[] bArrEszJ2B0a = Jg4Z0Io9.eszJ2B0a(this.zDWsfFRp, this.aXYSYCVY - this.eLbhX59K);
        System.arraycopy(bArrEszJ2B0a, 0, this.zDWsfFRp, 0, bArrEszJ2B0a.length);
        System.arraycopy(this.osx7Pl0E, 0, this.zDWsfFRp, bArrEszJ2B0a.length, this.aXYSYCVY - bArrEszJ2B0a.length);
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eLbhX59K(byte[] bArr, int i10, byte[] bArr2, int i11) {
        processBytes(bArr, i10, this.eLbhX59K, bArr2, i11);
        return this.eLbhX59K;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eszJ2B0a() {
        return this.eLbhX59K;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public String getAlgorithmName() {
        return this.dUI84.getAlgorithmName() + "/OFB";
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        org.bouncycastle.crypto.N1vNRFSd n1vNRFSd;
        if (jqavh instanceof Db8eU7XV) {
            Db8eU7XV db8eU7XV = (Db8eU7XV) jqavh;
            byte[] bArrEszJ2B0a = db8eU7XV.eszJ2B0a();
            if (bArrEszJ2B0a.length < this.eLbhX59K) {
                throw new IllegalArgumentException("Parameter m must blockSize <= m");
            }
            this.aXYSYCVY = bArrEszJ2B0a.length;
            zPJpxWz();
            byte[] bArrOZ7qYn = wt.MY3jR.oZ7qYn(bArrEszJ2B0a);
            this.ivfTYNl = bArrOZ7qYn;
            System.arraycopy(bArrOZ7qYn, 0, this.zDWsfFRp, 0, bArrOZ7qYn.length);
            if (db8eU7XV.aXYSYCVY() != null) {
                n1vNRFSd = this.dUI84;
                jqavh = db8eU7XV.aXYSYCVY();
                n1vNRFSd.init(true, jqavh);
            }
        } else {
            qLLw0g();
            zPJpxWz();
            byte[] bArr = this.ivfTYNl;
            System.arraycopy(bArr, 0, this.zDWsfFRp, 0, bArr.length);
            if (jqavh != null) {
                n1vNRFSd = this.dUI84;
                n1vNRFSd.init(true, jqavh);
            }
        }
        this.rjljd6i = true;
    }

    public final void oZ7qYn() {
        this.dUI84.eLbhX59K(Jg4Z0Io9.aXYSYCVY(this.zDWsfFRp, this.eLbhX59K), 0, this.osx7Pl0E, 0);
    }

    @Override // org.bouncycastle.crypto.CWlPQz9u
    public byte osx7Pl0E(byte b10) {
        if (this.oZ7qYn == 0) {
            oZ7qYn();
        }
        byte[] bArr = this.osx7Pl0E;
        int i10 = this.oZ7qYn;
        byte b11 = (byte) (b10 ^ bArr[i10]);
        int i11 = i10 + 1;
        this.oZ7qYn = i11;
        if (i11 == eszJ2B0a()) {
            this.oZ7qYn = 0;
            dUI84();
        }
        return b11;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void reset() {
        if (this.rjljd6i) {
            byte[] bArr = this.ivfTYNl;
            System.arraycopy(bArr, 0, this.zDWsfFRp, 0, bArr.length);
            wt.MY3jR.dUI84(this.osx7Pl0E);
            this.oZ7qYn = 0;
            this.dUI84.reset();
        }
    }
}
