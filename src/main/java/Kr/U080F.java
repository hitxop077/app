package Kr;

import Or.Db8eU7XV;
import org.bouncycastle.crypto.CWlPQz9u;

/* JADX INFO: loaded from: classes5.dex */
public class U080F extends CWlPQz9u {
    public final int aXYSYCVY;
    public final org.bouncycastle.crypto.N1vNRFSd dUI84;
    public byte[] eLbhX59K;
    public byte[] ivfTYNl;
    public int oZ7qYn;
    public final int osx7Pl0E;
    public boolean rjljd6i;
    public byte[] zDWsfFRp;

    public U080F(org.bouncycastle.crypto.N1vNRFSd n1vNRFSd) {
        this(n1vNRFSd, n1vNRFSd.eszJ2B0a() * 8);
    }

    private void zPJpxWz() {
        int i10 = this.osx7Pl0E;
        this.zDWsfFRp = new byte[i10 / 2];
        this.eLbhX59K = new byte[i10];
        this.ivfTYNl = new byte[this.aXYSYCVY];
    }

    public final byte[] dUI84() {
        byte[] bArr = this.eLbhX59K;
        byte[] bArr2 = new byte[bArr.length];
        this.dUI84.eLbhX59K(bArr, 0, bArr2, 0);
        return Jg4Z0Io9.aXYSYCVY(bArr2, this.aXYSYCVY);
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eLbhX59K(byte[] bArr, int i10, byte[] bArr2, int i11) {
        processBytes(bArr, i10, this.aXYSYCVY, bArr2, i11);
        return this.aXYSYCVY;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eszJ2B0a() {
        return this.aXYSYCVY;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public String getAlgorithmName() {
        return this.dUI84.getAlgorithmName() + "/GCTR";
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        org.bouncycastle.crypto.N1vNRFSd n1vNRFSd;
        if (jqavh instanceof Db8eU7XV) {
            Db8eU7XV db8eU7XV = (Db8eU7XV) jqavh;
            zPJpxWz();
            byte[] bArrOZ7qYn = wt.MY3jR.oZ7qYn(db8eU7XV.eszJ2B0a());
            this.zDWsfFRp = bArrOZ7qYn;
            if (bArrOZ7qYn.length != this.osx7Pl0E / 2) {
                throw new IllegalArgumentException("Parameter IV length must be == blockSize/2");
            }
            System.arraycopy(bArrOZ7qYn, 0, this.eLbhX59K, 0, bArrOZ7qYn.length);
            for (int length = this.zDWsfFRp.length; length < this.osx7Pl0E; length++) {
                this.eLbhX59K[length] = 0;
            }
            if (db8eU7XV.aXYSYCVY() != null) {
                n1vNRFSd = this.dUI84;
                jqavh = db8eU7XV.aXYSYCVY();
                n1vNRFSd.init(true, jqavh);
            }
        } else {
            zPJpxWz();
            if (jqavh != null) {
                n1vNRFSd = this.dUI84;
                n1vNRFSd.init(true, jqavh);
            }
        }
        this.rjljd6i = true;
    }

    public final void oZ7qYn() {
        byte[] bArr = this.eLbhX59K;
        int length = bArr.length - 1;
        bArr[length] = (byte) (bArr[length] + 1);
    }

    @Override // org.bouncycastle.crypto.CWlPQz9u
    public byte osx7Pl0E(byte b10) {
        if (this.oZ7qYn == 0) {
            this.ivfTYNl = dUI84();
        }
        byte[] bArr = this.ivfTYNl;
        int i10 = this.oZ7qYn;
        byte b11 = (byte) (b10 ^ bArr[i10]);
        int i11 = i10 + 1;
        this.oZ7qYn = i11;
        if (i11 == this.aXYSYCVY) {
            this.oZ7qYn = 0;
            oZ7qYn();
        }
        return b11;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void reset() {
        if (this.rjljd6i) {
            byte[] bArr = this.zDWsfFRp;
            System.arraycopy(bArr, 0, this.eLbhX59K, 0, bArr.length);
            for (int length = this.zDWsfFRp.length; length < this.osx7Pl0E; length++) {
                this.eLbhX59K[length] = 0;
            }
            this.oZ7qYn = 0;
            this.dUI84.reset();
        }
    }

    public U080F(org.bouncycastle.crypto.N1vNRFSd n1vNRFSd, int i10) {
        super(n1vNRFSd);
        this.oZ7qYn = 0;
        if (i10 < 0 || i10 > n1vNRFSd.eszJ2B0a() * 8) {
            throw new IllegalArgumentException("Parameter bitBlockSize must be in range 0 < bitBlockSize <= " + (n1vNRFSd.eszJ2B0a() * 8));
        }
        this.dUI84 = n1vNRFSd;
        int iEszJ2B0a = n1vNRFSd.eszJ2B0a();
        this.osx7Pl0E = iEszJ2B0a;
        this.aXYSYCVY = i10 / 8;
        this.eLbhX59K = new byte[iEszJ2B0a];
    }
}
