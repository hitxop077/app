package Kr;

import Or.Db8eU7XV;
import org.bouncycastle.crypto.AfGFIA;
import org.bouncycastle.crypto.CWlPQz9u;

/* JADX INFO: loaded from: classes5.dex */
public class H8UuVVi extends CWlPQz9u {
    public byte[] aXYSYCVY;
    public org.bouncycastle.crypto.N1vNRFSd dUI84;
    public byte[] eLbhX59K;
    public int ivfTYNl;
    public boolean osx7Pl0E;
    public byte[] zDWsfFRp;

    public H8UuVVi(org.bouncycastle.crypto.N1vNRFSd n1vNRFSd) {
        super(n1vNRFSd);
        this.dUI84 = n1vNRFSd;
        this.aXYSYCVY = new byte[n1vNRFSd.eszJ2B0a()];
        this.eLbhX59K = new byte[n1vNRFSd.eszJ2B0a()];
        this.zDWsfFRp = new byte[n1vNRFSd.eszJ2B0a()];
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eLbhX59K(byte[] bArr, int i10, byte[] bArr2, int i11) {
        if (bArr.length - i10 < eszJ2B0a()) {
            throw new org.bouncycastle.crypto.AXWzg4r("input buffer too short");
        }
        if (bArr2.length - i11 < eszJ2B0a()) {
            throw new AfGFIA("output buffer too short");
        }
        processBytes(bArr, i10, eszJ2B0a(), bArr2, i11);
        return eszJ2B0a();
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eszJ2B0a() {
        return this.dUI84.eszJ2B0a();
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public String getAlgorithmName() {
        return this.dUI84.getAlgorithmName() + "/KCTR";
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        this.osx7Pl0E = true;
        if (!(jqavh instanceof Db8eU7XV)) {
            throw new IllegalArgumentException("invalid parameter passed");
        }
        Db8eU7XV db8eU7XV = (Db8eU7XV) jqavh;
        byte[] bArrEszJ2B0a = db8eU7XV.eszJ2B0a();
        byte[] bArr = this.aXYSYCVY;
        int length = bArr.length - bArrEszJ2B0a.length;
        wt.MY3jR.mK94T(bArr, (byte) 0);
        System.arraycopy(bArrEszJ2B0a, 0, this.aXYSYCVY, length, bArrEszJ2B0a.length);
        org.bouncycastle.crypto.JQAVH jqavhAXYSYCVY = db8eU7XV.aXYSYCVY();
        if (jqavhAXYSYCVY != null) {
            this.dUI84.init(true, jqavhAXYSYCVY);
        }
        reset();
    }

    public final void oZ7qYn(int i10) {
        while (true) {
            byte[] bArr = this.eLbhX59K;
            if (i10 >= bArr.length) {
                return;
            }
            int i11 = i10 + 1;
            byte b10 = (byte) (bArr[i10] + 1);
            bArr[i10] = b10;
            if (b10 != 0) {
                return;
            } else {
                i10 = i11;
            }
        }
    }

    @Override // org.bouncycastle.crypto.CWlPQz9u
    public byte osx7Pl0E(byte b10) {
        int i10 = this.ivfTYNl;
        if (i10 == 0) {
            oZ7qYn(0);
            dUI84();
            this.dUI84.eLbhX59K(this.eLbhX59K, 0, this.zDWsfFRp, 0);
            byte[] bArr = this.zDWsfFRp;
            int i11 = this.ivfTYNl;
            this.ivfTYNl = i11 + 1;
            return (byte) (b10 ^ bArr[i11]);
        }
        byte[] bArr2 = this.zDWsfFRp;
        int i12 = i10 + 1;
        this.ivfTYNl = i12;
        byte b11 = (byte) (b10 ^ bArr2[i10]);
        if (i12 == this.eLbhX59K.length) {
            this.ivfTYNl = 0;
        }
        return b11;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void reset() {
        if (this.osx7Pl0E) {
            this.dUI84.eLbhX59K(this.aXYSYCVY, 0, this.eLbhX59K, 0);
        }
        this.dUI84.reset();
        this.ivfTYNl = 0;
    }

    public final void dUI84() {
    }
}
