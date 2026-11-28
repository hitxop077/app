package Kr;

import Or.Db8eU7XV;
import org.bouncycastle.crypto.CWlPQz9u;

/* JADX INFO: loaded from: classes5.dex */
public class SFMiYa extends CWlPQz9u {
    public final int aXYSYCVY;
    public org.bouncycastle.crypto.N1vNRFSd dUI84;
    public int eLbhX59K;
    public byte[] ivfTYNl;
    public boolean oZ7qYn;
    public byte[] osx7Pl0E;
    public int q1ORKN;
    public byte[] qLLw0g;
    public boolean rjljd6i;
    public int zDWsfFRp;
    public byte[] zPJpxWz;

    public SFMiYa(org.bouncycastle.crypto.N1vNRFSd n1vNRFSd) {
        this(n1vNRFSd, n1vNRFSd.eszJ2B0a() * 8);
    }

    public byte[] dUI84() {
        byte[] bArrAXYSYCVY = Jg4Z0Io9.aXYSYCVY(this.ivfTYNl, this.zDWsfFRp);
        byte[] bArr = new byte[bArrAXYSYCVY.length];
        this.dUI84.eLbhX59K(bArrAXYSYCVY, 0, bArr, 0);
        return Jg4Z0Io9.aXYSYCVY(bArr, this.aXYSYCVY);
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eLbhX59K(byte[] bArr, int i10, byte[] bArr2, int i11) {
        processBytes(bArr, i10, eszJ2B0a(), bArr2, i11);
        return eszJ2B0a();
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eszJ2B0a() {
        return this.aXYSYCVY;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public String getAlgorithmName() {
        return this.dUI84.getAlgorithmName() + "/CFB" + (this.zDWsfFRp * 8);
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        org.bouncycastle.crypto.N1vNRFSd n1vNRFSd;
        this.oZ7qYn = z10;
        if (jqavh instanceof Db8eU7XV) {
            Db8eU7XV db8eU7XV = (Db8eU7XV) jqavh;
            byte[] bArrEszJ2B0a = db8eU7XV.eszJ2B0a();
            if (bArrEszJ2B0a.length < this.zDWsfFRp) {
                throw new IllegalArgumentException("Parameter m must blockSize <= m");
            }
            this.eLbhX59K = bArrEszJ2B0a.length;
            zPJpxWz();
            byte[] bArrOZ7qYn = wt.MY3jR.oZ7qYn(bArrEszJ2B0a);
            this.osx7Pl0E = bArrOZ7qYn;
            System.arraycopy(bArrOZ7qYn, 0, this.ivfTYNl, 0, bArrOZ7qYn.length);
            if (db8eU7XV.aXYSYCVY() != null) {
                n1vNRFSd = this.dUI84;
                jqavh = db8eU7XV.aXYSYCVY();
                n1vNRFSd.init(true, jqavh);
            }
        } else {
            qLLw0g();
            zPJpxWz();
            byte[] bArr = this.osx7Pl0E;
            System.arraycopy(bArr, 0, this.ivfTYNl, 0, bArr.length);
            if (jqavh != null) {
                n1vNRFSd = this.dUI84;
                n1vNRFSd.init(true, jqavh);
            }
        }
        this.rjljd6i = true;
    }

    public void oZ7qYn(byte[] bArr) {
        byte[] bArrEszJ2B0a = Jg4Z0Io9.eszJ2B0a(this.ivfTYNl, this.eLbhX59K - this.aXYSYCVY);
        System.arraycopy(bArrEszJ2B0a, 0, this.ivfTYNl, 0, bArrEszJ2B0a.length);
        System.arraycopy(bArr, 0, this.ivfTYNl, bArrEszJ2B0a.length, this.eLbhX59K - bArrEszJ2B0a.length);
    }

    @Override // org.bouncycastle.crypto.CWlPQz9u
    public byte osx7Pl0E(byte b10) {
        if (this.q1ORKN == 0) {
            this.zPJpxWz = dUI84();
        }
        byte[] bArr = this.zPJpxWz;
        int i10 = this.q1ORKN;
        byte b11 = (byte) (bArr[i10] ^ b10);
        byte[] bArr2 = this.qLLw0g;
        int i11 = i10 + 1;
        this.q1ORKN = i11;
        if (this.oZ7qYn) {
            b10 = b11;
        }
        bArr2[i10] = b10;
        if (i11 == eszJ2B0a()) {
            this.q1ORKN = 0;
            oZ7qYn(this.qLLw0g);
        }
        return b11;
    }

    public final void qLLw0g() {
        this.eLbhX59K = this.zDWsfFRp * 2;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void reset() {
        this.q1ORKN = 0;
        wt.MY3jR.dUI84(this.qLLw0g);
        wt.MY3jR.dUI84(this.zPJpxWz);
        if (this.rjljd6i) {
            byte[] bArr = this.osx7Pl0E;
            System.arraycopy(bArr, 0, this.ivfTYNl, 0, bArr.length);
            this.dUI84.reset();
        }
    }

    public final void zPJpxWz() {
        int i10 = this.eLbhX59K;
        this.ivfTYNl = new byte[i10];
        this.osx7Pl0E = new byte[i10];
    }

    public SFMiYa(org.bouncycastle.crypto.N1vNRFSd n1vNRFSd, int i10) {
        super(n1vNRFSd);
        this.rjljd6i = false;
        if (i10 < 0 || i10 > n1vNRFSd.eszJ2B0a() * 8) {
            throw new IllegalArgumentException("Parameter bitBlockSize must be in range 0 < bitBlockSize <= " + (n1vNRFSd.eszJ2B0a() * 8));
        }
        this.zDWsfFRp = n1vNRFSd.eszJ2B0a();
        this.dUI84 = n1vNRFSd;
        this.aXYSYCVY = i10 / 8;
        this.qLLw0g = new byte[eszJ2B0a()];
    }
}
