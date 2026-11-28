package Gr;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
public class NUIvmoc implements org.bouncycastle.crypto.FsJiNjAN {
    public static final byte[] oZ7qYn = {74, -35, -94, 44, 121, -24, 33, 5};
    public Or.VX4rr aXYSYCVY;
    public Or.Db8eU7XV eLbhX59K;
    public Kr.RFQ3AA8 eszJ2B0a;
    public boolean ivfTYNl;
    public byte[] zDWsfFRp;
    public org.bouncycastle.crypto.LksRT6 osx7Pl0E = Tr.MY3jR.eLbhX59K();
    public byte[] dUI84 = new byte[20];

    @Override // org.bouncycastle.crypto.FsJiNjAN
    public byte[] aXYSYCVY(byte[] bArr, int i10, int i11) throws org.bouncycastle.crypto.PGzD6265 {
        if (this.ivfTYNl) {
            throw new IllegalStateException("Not set for unwrapping");
        }
        if (bArr == null) {
            throw new org.bouncycastle.crypto.PGzD6265("Null pointer as ciphertext");
        }
        int iEszJ2B0a = this.eszJ2B0a.eszJ2B0a();
        if (i11 % iEszJ2B0a != 0) {
            throw new org.bouncycastle.crypto.PGzD6265("Ciphertext not multiple of " + iEszJ2B0a);
        }
        this.eszJ2B0a.init(false, new Or.Db8eU7XV(this.aXYSYCVY, oZ7qYn));
        byte[] bArr2 = new byte[i11];
        for (int i12 = 0; i12 != i11; i12 += iEszJ2B0a) {
            this.eszJ2B0a.eLbhX59K(bArr, i10 + i12, bArr2, i12);
        }
        wt.MY3jR.rrOpSI(bArr2);
        byte[] bArr3 = new byte[8];
        this.zDWsfFRp = bArr3;
        int i13 = i11 - 8;
        byte[] bArr4 = new byte[i13];
        System.arraycopy(bArr2, 0, bArr3, 0, 8);
        System.arraycopy(bArr2, 8, bArr4, 0, i13);
        Or.Db8eU7XV db8eU7XV = new Or.Db8eU7XV(this.aXYSYCVY, this.zDWsfFRp);
        this.eLbhX59K = db8eU7XV;
        this.eszJ2B0a.init(false, db8eU7XV);
        byte[] bArr5 = new byte[i13];
        for (int i14 = 0; i14 != i13; i14 += iEszJ2B0a) {
            this.eszJ2B0a.eLbhX59K(bArr4, i14, bArr5, i14);
        }
        int i15 = i11 - 16;
        byte[] bArr6 = new byte[i15];
        byte[] bArr7 = new byte[8];
        System.arraycopy(bArr5, 0, bArr6, 0, i15);
        System.arraycopy(bArr5, i15, bArr7, 0, 8);
        if (zDWsfFRp(bArr6, bArr7)) {
            return bArr6;
        }
        throw new org.bouncycastle.crypto.PGzD6265("Checksum inside ciphertext is corrupted");
    }

    public final byte[] eLbhX59K(byte[] bArr) {
        byte[] bArr2 = new byte[8];
        this.osx7Pl0E.update(bArr, 0, bArr.length);
        this.osx7Pl0E.doFinal(this.dUI84, 0);
        System.arraycopy(this.dUI84, 0, bArr2, 0, 8);
        return bArr2;
    }

    @Override // org.bouncycastle.crypto.FsJiNjAN
    public byte[] eszJ2B0a(byte[] bArr, int i10, int i11) {
        if (!this.ivfTYNl) {
            throw new IllegalStateException("Not initialized for wrapping");
        }
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        byte[] bArrELbhX59K = eLbhX59K(bArr2);
        int length = bArrELbhX59K.length + i11;
        byte[] bArr3 = new byte[length];
        System.arraycopy(bArr2, 0, bArr3, 0, i11);
        System.arraycopy(bArrELbhX59K, 0, bArr3, i11, bArrELbhX59K.length);
        int iEszJ2B0a = this.eszJ2B0a.eszJ2B0a();
        if (length % iEszJ2B0a != 0) {
            throw new IllegalStateException("Not multiple of block length");
        }
        this.eszJ2B0a.init(true, this.eLbhX59K);
        byte[] bArr4 = new byte[length];
        for (int i12 = 0; i12 != length; i12 += iEszJ2B0a) {
            this.eszJ2B0a.eLbhX59K(bArr3, i12, bArr4, i12);
        }
        byte[] bArr5 = this.zDWsfFRp;
        int length2 = bArr5.length + length;
        byte[] bArr6 = new byte[length2];
        System.arraycopy(bArr5, 0, bArr6, 0, bArr5.length);
        System.arraycopy(bArr4, 0, bArr6, this.zDWsfFRp.length, length);
        wt.MY3jR.rrOpSI(bArr6);
        this.eszJ2B0a.init(true, new Or.Db8eU7XV(this.aXYSYCVY, oZ7qYn));
        for (int i13 = 0; i13 != length2; i13 += iEszJ2B0a) {
            this.eszJ2B0a.eLbhX59K(bArr6, i13, bArr6, i13);
        }
        return bArr6;
    }

    @Override // org.bouncycastle.crypto.FsJiNjAN
    public String getAlgorithmName() {
        return "DESede";
    }

    @Override // org.bouncycastle.crypto.FsJiNjAN
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        SecureRandom secureRandomZDWsfFRp;
        this.ivfTYNl = z10;
        this.eszJ2B0a = new Kr.RFQ3AA8(new Gyx10a());
        if (jqavh instanceof Or.TPlO3) {
            Or.TPlO3 tPlO3 = (Or.TPlO3) jqavh;
            org.bouncycastle.crypto.JQAVH jqavhEszJ2B0a = tPlO3.eszJ2B0a();
            SecureRandom secureRandomAXYSYCVY = tPlO3.aXYSYCVY();
            jqavh = jqavhEszJ2B0a;
            secureRandomZDWsfFRp = secureRandomAXYSYCVY;
        } else {
            secureRandomZDWsfFRp = org.bouncycastle.crypto.Gyx10a.zDWsfFRp();
        }
        if (jqavh instanceof Or.VX4rr) {
            this.aXYSYCVY = (Or.VX4rr) jqavh;
            if (this.ivfTYNl) {
                byte[] bArr = new byte[8];
                this.zDWsfFRp = bArr;
                secureRandomZDWsfFRp.nextBytes(bArr);
                this.eLbhX59K = new Or.Db8eU7XV(this.aXYSYCVY, this.zDWsfFRp);
                return;
            }
            return;
        }
        if (jqavh instanceof Or.Db8eU7XV) {
            Or.Db8eU7XV db8eU7XV = (Or.Db8eU7XV) jqavh;
            this.eLbhX59K = db8eU7XV;
            this.zDWsfFRp = db8eU7XV.eszJ2B0a();
            this.aXYSYCVY = (Or.VX4rr) this.eLbhX59K.aXYSYCVY();
            if (!this.ivfTYNl) {
                throw new IllegalArgumentException("You should not supply an IV for unwrapping");
            }
            byte[] bArr2 = this.zDWsfFRp;
            if (bArr2 == null || bArr2.length != 8) {
                throw new IllegalArgumentException("IV is not 8 octets");
            }
        }
    }

    public final boolean zDWsfFRp(byte[] bArr, byte[] bArr2) {
        return wt.MY3jR.n84TFkA9(eLbhX59K(bArr), bArr2);
    }
}
