package Kr;

import Or.Db8eU7XV;
import org.bouncycastle.crypto.AfGFIA;
import org.bouncycastle.crypto.ZKBAd;

/* JADX INFO: loaded from: classes5.dex */
public class Bv3FS implements MY3jR {
    public boolean aXYSYCVY;
    public byte[] dUI84;
    public int eLbhX59K;
    public HicDZW eszJ2B0a;
    public byte[] ivfTYNl;
    public int oZ7qYn;
    public byte[] osx7Pl0E;
    public byte[] q1ORKN;
    public boolean qLLw0g;
    public byte[] rjljd6i;
    public ZKBAd zDWsfFRp;
    public int zPJpxWz;

    public Bv3FS(org.bouncycastle.crypto.N1vNRFSd n1vNRFSd) {
        this.eLbhX59K = n1vNRFSd.eszJ2B0a();
        Jr.RFQ3AA8 rfq3aa8 = new Jr.RFQ3AA8(n1vNRFSd);
        this.zDWsfFRp = rfq3aa8;
        this.dUI84 = new byte[this.eLbhX59K];
        this.osx7Pl0E = new byte[rfq3aa8.getMacSize()];
        this.ivfTYNl = new byte[this.zDWsfFRp.getMacSize()];
        this.eszJ2B0a = ItX6BnZf.yxejkub(n1vNRFSd);
    }

    private void dUI84(boolean z10) {
        this.eszJ2B0a.reset();
        this.zDWsfFRp.reset();
        this.zPJpxWz = 0;
        wt.MY3jR.mK94T(this.rjljd6i, (byte) 0);
        if (z10) {
            wt.MY3jR.mK94T(this.dUI84, (byte) 0);
        }
        int i10 = this.eLbhX59K;
        byte[] bArr = new byte[i10];
        bArr[i10 - 1] = 1;
        this.zDWsfFRp.update(bArr, 0, i10);
        this.qLLw0g = false;
        byte[] bArr2 = this.q1ORKN;
        if (bArr2 != null) {
            aXYSYCVY(bArr2, 0, bArr2.length);
        }
    }

    @Override // Kr.AAnYcst
    public void aXYSYCVY(byte[] bArr, int i10, int i11) {
        if (this.qLLw0g) {
            throw new IllegalStateException("AAD data cannot be added after encryption/decryption processing has begun.");
        }
        this.zDWsfFRp.update(bArr, i10, i11);
    }

    @Override // Kr.AAnYcst
    public int doFinal(byte[] bArr, int i10) throws org.bouncycastle.crypto.PGzD6265 {
        ivfTYNl();
        int i11 = this.zPJpxWz;
        byte[] bArr2 = this.rjljd6i;
        byte[] bArr3 = new byte[bArr2.length];
        this.zPJpxWz = 0;
        if (this.aXYSYCVY) {
            int i12 = i10 + i11;
            if (bArr.length < this.oZ7qYn + i12) {
                throw new AfGFIA("Output buffer too short");
            }
            this.eszJ2B0a.eLbhX59K(bArr2, 0, bArr3, 0);
            System.arraycopy(bArr3, 0, bArr, i10, i11);
            this.zDWsfFRp.update(bArr3, 0, i11);
            zDWsfFRp();
            System.arraycopy(this.dUI84, 0, bArr, i12, this.oZ7qYn);
            dUI84(false);
            return i11 + this.oZ7qYn;
        }
        int i13 = this.oZ7qYn;
        if (i11 < i13) {
            throw new org.bouncycastle.crypto.PGzD6265("data too short");
        }
        if (bArr.length < (i10 + i11) - i13) {
            throw new AfGFIA("Output buffer too short");
        }
        if (i11 > i13) {
            this.zDWsfFRp.update(bArr2, 0, i11 - i13);
            this.eszJ2B0a.eLbhX59K(this.rjljd6i, 0, bArr3, 0);
            System.arraycopy(bArr3, 0, bArr, i10, i11 - this.oZ7qYn);
        }
        zDWsfFRp();
        if (!oZ7qYn(this.rjljd6i, i11 - this.oZ7qYn)) {
            throw new org.bouncycastle.crypto.PGzD6265("mac check in EAX failed");
        }
        dUI84(false);
        return i11 - this.oZ7qYn;
    }

    @Override // Kr.AAnYcst
    public byte[] eszJ2B0a() {
        int i10 = this.oZ7qYn;
        byte[] bArr = new byte[i10];
        System.arraycopy(this.dUI84, 0, bArr, 0, i10);
        return bArr;
    }

    @Override // Kr.AAnYcst
    public String getAlgorithmName() {
        return this.eszJ2B0a.getUnderlyingCipher().getAlgorithmName() + "/EAX";
    }

    @Override // Kr.AAnYcst
    public int getOutputSize(int i10) {
        int i11 = i10 + this.zPJpxWz;
        if (this.aXYSYCVY) {
            return i11 + this.oZ7qYn;
        }
        int i12 = this.oZ7qYn;
        if (i11 < i12) {
            return 0;
        }
        return i11 - i12;
    }

    @Override // Kr.MY3jR
    public org.bouncycastle.crypto.N1vNRFSd getUnderlyingCipher() {
        return this.eszJ2B0a.getUnderlyingCipher();
    }

    @Override // Kr.AAnYcst
    public int getUpdateOutputSize(int i10) {
        int i11 = i10 + this.zPJpxWz;
        if (!this.aXYSYCVY) {
            int i12 = this.oZ7qYn;
            if (i11 < i12) {
                return 0;
            }
            i11 -= i12;
        }
        return i11 - (i11 % this.eLbhX59K);
    }

    @Override // Kr.AAnYcst
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        byte[] bArrEszJ2B0a;
        org.bouncycastle.crypto.JQAVH jqavhAXYSYCVY;
        this.aXYSYCVY = z10;
        if (jqavh instanceof Or.MY3jR) {
            Or.MY3jR mY3jR = (Or.MY3jR) jqavh;
            bArrEszJ2B0a = mY3jR.zDWsfFRp();
            this.q1ORKN = mY3jR.eszJ2B0a();
            this.oZ7qYn = mY3jR.eLbhX59K() / 8;
            jqavhAXYSYCVY = mY3jR.aXYSYCVY();
        } else {
            if (!(jqavh instanceof Db8eU7XV)) {
                throw new IllegalArgumentException("invalid parameters passed to EAX");
            }
            Db8eU7XV db8eU7XV = (Db8eU7XV) jqavh;
            bArrEszJ2B0a = db8eU7XV.eszJ2B0a();
            this.q1ORKN = null;
            this.oZ7qYn = this.zDWsfFRp.getMacSize() / 2;
            jqavhAXYSYCVY = db8eU7XV.aXYSYCVY();
        }
        this.rjljd6i = new byte[z10 ? this.eLbhX59K : this.eLbhX59K + this.oZ7qYn];
        byte[] bArr = new byte[this.eLbhX59K];
        this.zDWsfFRp.init(jqavhAXYSYCVY);
        int i10 = this.eLbhX59K;
        bArr[i10 - 1] = 0;
        this.zDWsfFRp.update(bArr, 0, i10);
        this.zDWsfFRp.update(bArrEszJ2B0a, 0, bArrEszJ2B0a.length);
        this.zDWsfFRp.doFinal(this.ivfTYNl, 0);
        this.eszJ2B0a.init(true, new Db8eU7XV(jqavhAXYSYCVY, this.ivfTYNl));
        reset();
    }

    public final void ivfTYNl() {
        if (this.qLLw0g) {
            return;
        }
        this.qLLw0g = true;
        this.zDWsfFRp.doFinal(this.osx7Pl0E, 0);
        int i10 = this.eLbhX59K;
        byte[] bArr = new byte[i10];
        bArr[i10 - 1] = 2;
        this.zDWsfFRp.update(bArr, 0, i10);
    }

    public final boolean oZ7qYn(byte[] bArr, int i10) {
        int i11 = 0;
        for (int i12 = 0; i12 < this.oZ7qYn; i12++) {
            i11 |= this.dUI84[i12] ^ bArr[i10 + i12];
        }
        return i11 == 0;
    }

    public final int osx7Pl0E(byte b10, byte[] bArr, int i10) {
        int iELbhX59K;
        byte[] bArr2 = this.rjljd6i;
        int i11 = this.zPJpxWz;
        int i12 = i11 + 1;
        this.zPJpxWz = i12;
        bArr2[i11] = b10;
        if (i12 != bArr2.length) {
            return 0;
        }
        int length = bArr.length;
        int i13 = this.eLbhX59K;
        if (length < i10 + i13) {
            throw new AfGFIA("Output buffer is too short");
        }
        if (this.aXYSYCVY) {
            iELbhX59K = this.eszJ2B0a.eLbhX59K(bArr2, 0, bArr, i10);
            this.zDWsfFRp.update(bArr, i10, this.eLbhX59K);
        } else {
            this.zDWsfFRp.update(bArr2, 0, i13);
            iELbhX59K = this.eszJ2B0a.eLbhX59K(this.rjljd6i, 0, bArr, i10);
        }
        this.zPJpxWz = 0;
        if (!this.aXYSYCVY) {
            byte[] bArr3 = this.rjljd6i;
            System.arraycopy(bArr3, this.eLbhX59K, bArr3, 0, this.oZ7qYn);
            this.zPJpxWz = this.oZ7qYn;
        }
        return iELbhX59K;
    }

    @Override // Kr.AAnYcst
    public int processByte(byte b10, byte[] bArr, int i10) {
        ivfTYNl();
        return osx7Pl0E(b10, bArr, i10);
    }

    @Override // Kr.AAnYcst
    public int processBytes(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        ivfTYNl();
        if (bArr.length < i10 + i11) {
            throw new org.bouncycastle.crypto.AXWzg4r("Input buffer too short");
        }
        int iOsx7Pl0E = 0;
        for (int i13 = 0; i13 != i11; i13++) {
            iOsx7Pl0E += osx7Pl0E(bArr[i10 + i13], bArr2, i12 + iOsx7Pl0E);
        }
        return iOsx7Pl0E;
    }

    @Override // Kr.AAnYcst
    public void reset() {
        dUI84(true);
    }

    public final void zDWsfFRp() {
        byte[] bArr = new byte[this.eLbhX59K];
        int i10 = 0;
        this.zDWsfFRp.doFinal(bArr, 0);
        while (true) {
            byte[] bArr2 = this.dUI84;
            if (i10 >= bArr2.length) {
                return;
            }
            bArr2[i10] = (byte) ((this.ivfTYNl[i10] ^ this.osx7Pl0E[i10]) ^ bArr[i10]);
            i10++;
        }
    }
}
