package Kr;

import Or.Db8eU7XV;
import org.bouncycastle.crypto.CWlPQz9u;

/* JADX INFO: loaded from: classes5.dex */
public class IMpOqqn extends CWlPQz9u {
    public int aXYSYCVY;
    public final org.bouncycastle.crypto.N1vNRFSd dUI84;
    public byte[] eLbhX59K;
    public byte[] ivfTYNl;
    public final int osx7Pl0E;
    public byte[] zDWsfFRp;

    public IMpOqqn(org.bouncycastle.crypto.N1vNRFSd n1vNRFSd, int i10) {
        super(n1vNRFSd);
        if (i10 > n1vNRFSd.eszJ2B0a() * 8 || i10 < 8 || i10 % 8 != 0) {
            throw new IllegalArgumentException("0FB" + i10 + " not supported");
        }
        this.dUI84 = n1vNRFSd;
        this.osx7Pl0E = i10 / 8;
        this.eLbhX59K = new byte[n1vNRFSd.eszJ2B0a()];
        this.zDWsfFRp = new byte[n1vNRFSd.eszJ2B0a()];
        this.ivfTYNl = new byte[n1vNRFSd.eszJ2B0a()];
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eLbhX59K(byte[] bArr, int i10, byte[] bArr2, int i11) {
        processBytes(bArr, i10, this.osx7Pl0E, bArr2, i11);
        return this.osx7Pl0E;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eszJ2B0a() {
        return this.osx7Pl0E;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public String getAlgorithmName() {
        return this.dUI84.getAlgorithmName() + "/OFB" + (this.osx7Pl0E * 8);
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        org.bouncycastle.crypto.N1vNRFSd n1vNRFSd;
        if (jqavh instanceof Db8eU7XV) {
            Db8eU7XV db8eU7XV = (Db8eU7XV) jqavh;
            byte[] bArrEszJ2B0a = db8eU7XV.eszJ2B0a();
            int length = bArrEszJ2B0a.length;
            byte[] bArr = this.eLbhX59K;
            if (length < bArr.length) {
                System.arraycopy(bArrEszJ2B0a, 0, bArr, bArr.length - bArrEszJ2B0a.length, bArrEszJ2B0a.length);
                int i10 = 0;
                while (true) {
                    byte[] bArr2 = this.eLbhX59K;
                    if (i10 >= bArr2.length - bArrEszJ2B0a.length) {
                        break;
                    }
                    bArr2[i10] = 0;
                    i10++;
                }
            } else {
                System.arraycopy(bArrEszJ2B0a, 0, bArr, 0, bArr.length);
            }
            reset();
            if (db8eU7XV.aXYSYCVY() == null) {
                return;
            }
            n1vNRFSd = this.dUI84;
            jqavh = db8eU7XV.aXYSYCVY();
        } else {
            reset();
            if (jqavh == null) {
                return;
            } else {
                n1vNRFSd = this.dUI84;
            }
        }
        n1vNRFSd.init(true, jqavh);
    }

    @Override // org.bouncycastle.crypto.CWlPQz9u
    public byte osx7Pl0E(byte b10) {
        if (this.aXYSYCVY == 0) {
            this.dUI84.eLbhX59K(this.zDWsfFRp, 0, this.ivfTYNl, 0);
        }
        byte[] bArr = this.ivfTYNl;
        int i10 = this.aXYSYCVY;
        int i11 = i10 + 1;
        this.aXYSYCVY = i11;
        byte b11 = (byte) (b10 ^ bArr[i10]);
        int i12 = this.osx7Pl0E;
        if (i11 == i12) {
            this.aXYSYCVY = 0;
            byte[] bArr2 = this.zDWsfFRp;
            System.arraycopy(bArr2, i12, bArr2, 0, bArr2.length - i12);
            byte[] bArr3 = this.ivfTYNl;
            byte[] bArr4 = this.zDWsfFRp;
            int length = bArr4.length;
            int i13 = this.osx7Pl0E;
            System.arraycopy(bArr3, 0, bArr4, length - i13, i13);
        }
        return b11;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void reset() {
        byte[] bArr = this.eLbhX59K;
        System.arraycopy(bArr, 0, this.zDWsfFRp, 0, bArr.length);
        this.aXYSYCVY = 0;
        this.dUI84.reset();
    }
}
