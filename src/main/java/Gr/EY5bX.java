package Gr;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
public class EY5bX implements org.bouncycastle.crypto.FsJiNjAN {
    public static final byte[] rjljd6i = {74, -35, -94, 44, 121, -24, 33, 5};
    public org.bouncycastle.crypto.JQAVH aXYSYCVY;
    public Or.Db8eU7XV eLbhX59K;
    public Kr.RFQ3AA8 eszJ2B0a;
    public boolean ivfTYNl;
    public SecureRandom osx7Pl0E;
    public byte[] zDWsfFRp;
    public org.bouncycastle.crypto.LksRT6 dUI84 = Tr.MY3jR.eLbhX59K();
    public byte[] oZ7qYn = new byte[20];

    private byte[] eLbhX59K(byte[] bArr) {
        byte[] bArr2 = new byte[8];
        this.dUI84.update(bArr, 0, bArr.length);
        this.dUI84.doFinal(this.oZ7qYn, 0);
        System.arraycopy(this.oZ7qYn, 0, bArr2, 0, 8);
        return bArr2;
    }

    private boolean zDWsfFRp(byte[] bArr, byte[] bArr2) {
        return wt.MY3jR.n84TFkA9(eLbhX59K(bArr), bArr2);
    }

    @Override // org.bouncycastle.crypto.FsJiNjAN
    public byte[] aXYSYCVY(byte[] bArr, int i10, int i11) throws org.bouncycastle.crypto.PGzD6265 {
        if (this.ivfTYNl) {
            throw new IllegalStateException("Not set for unwrapping");
        }
        if (bArr == null) {
            throw new org.bouncycastle.crypto.PGzD6265("Null pointer as ciphertext");
        }
        if (i11 % this.eszJ2B0a.eszJ2B0a() != 0) {
            throw new org.bouncycastle.crypto.PGzD6265("Ciphertext not multiple of " + this.eszJ2B0a.eszJ2B0a());
        }
        this.eszJ2B0a.init(false, new Or.Db8eU7XV(this.aXYSYCVY, rjljd6i));
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        for (int i12 = 0; i12 < i11 / this.eszJ2B0a.eszJ2B0a(); i12++) {
            int iEszJ2B0a = this.eszJ2B0a.eszJ2B0a() * i12;
            this.eszJ2B0a.eLbhX59K(bArr2, iEszJ2B0a, bArr2, iEszJ2B0a);
        }
        byte[] bArr3 = new byte[i11];
        int i13 = 0;
        while (i13 < i11) {
            int i14 = i13 + 1;
            bArr3[i13] = bArr2[i11 - i14];
            i13 = i14;
        }
        byte[] bArr4 = new byte[8];
        this.zDWsfFRp = bArr4;
        int i15 = i11 - 8;
        byte[] bArr5 = new byte[i15];
        System.arraycopy(bArr3, 0, bArr4, 0, 8);
        System.arraycopy(bArr3, 8, bArr5, 0, i15);
        Or.Db8eU7XV db8eU7XV = new Or.Db8eU7XV(this.aXYSYCVY, this.zDWsfFRp);
        this.eLbhX59K = db8eU7XV;
        this.eszJ2B0a.init(false, db8eU7XV);
        byte[] bArr6 = new byte[i15];
        System.arraycopy(bArr5, 0, bArr6, 0, i15);
        for (int i16 = 0; i16 < i15 / this.eszJ2B0a.eszJ2B0a(); i16++) {
            int iEszJ2B0a2 = this.eszJ2B0a.eszJ2B0a() * i16;
            this.eszJ2B0a.eLbhX59K(bArr6, iEszJ2B0a2, bArr6, iEszJ2B0a2);
        }
        int i17 = i11 - 16;
        byte[] bArr7 = new byte[i17];
        byte[] bArr8 = new byte[8];
        System.arraycopy(bArr6, 0, bArr7, 0, i17);
        System.arraycopy(bArr6, i17, bArr8, 0, 8);
        if (!zDWsfFRp(bArr7, bArr8)) {
            throw new org.bouncycastle.crypto.PGzD6265("Checksum inside ciphertext is corrupted");
        }
        int i18 = bArr7[0];
        if (i17 - ((i18 & 255) + 1) <= 7) {
            byte[] bArr9 = new byte[i18];
            System.arraycopy(bArr7, 1, bArr9, 0, i18);
            return bArr9;
        }
        throw new org.bouncycastle.crypto.PGzD6265("too many pad bytes (" + (i17 - ((bArr7[0] & 255) + 1)) + ")");
    }

    @Override // org.bouncycastle.crypto.FsJiNjAN
    public byte[] eszJ2B0a(byte[] bArr, int i10, int i11) {
        if (!this.ivfTYNl) {
            throw new IllegalStateException("Not initialized for wrapping");
        }
        int i12 = i11 + 1;
        int i13 = i12 % 8;
        int i14 = i13 != 0 ? (8 - i13) + i12 : i12;
        byte[] bArr2 = new byte[i14];
        bArr2[0] = (byte) i11;
        System.arraycopy(bArr, i10, bArr2, 1, i11);
        int i15 = (i14 - i11) - 1;
        byte[] bArr3 = new byte[i15];
        if (i15 > 0) {
            this.osx7Pl0E.nextBytes(bArr3);
            System.arraycopy(bArr3, 0, bArr2, i12, i15);
        }
        byte[] bArrELbhX59K = eLbhX59K(bArr2);
        int length = bArrELbhX59K.length + i14;
        byte[] bArr4 = new byte[length];
        System.arraycopy(bArr2, 0, bArr4, 0, i14);
        System.arraycopy(bArrELbhX59K, 0, bArr4, i14, bArrELbhX59K.length);
        byte[] bArr5 = new byte[length];
        System.arraycopy(bArr4, 0, bArr5, 0, length);
        int iEszJ2B0a = length / this.eszJ2B0a.eszJ2B0a();
        if (length % this.eszJ2B0a.eszJ2B0a() != 0) {
            throw new IllegalStateException("Not multiple of block length");
        }
        this.eszJ2B0a.init(true, this.eLbhX59K);
        for (int i16 = 0; i16 < iEszJ2B0a; i16++) {
            int iEszJ2B0a2 = this.eszJ2B0a.eszJ2B0a() * i16;
            this.eszJ2B0a.eLbhX59K(bArr5, iEszJ2B0a2, bArr5, iEszJ2B0a2);
        }
        byte[] bArr6 = this.zDWsfFRp;
        int length2 = bArr6.length + length;
        byte[] bArr7 = new byte[length2];
        System.arraycopy(bArr6, 0, bArr7, 0, bArr6.length);
        System.arraycopy(bArr5, 0, bArr7, this.zDWsfFRp.length, length);
        byte[] bArr8 = new byte[length2];
        int i17 = 0;
        while (i17 < length2) {
            int i18 = i17 + 1;
            bArr8[i17] = bArr7[length2 - i18];
            i17 = i18;
        }
        this.eszJ2B0a.init(true, new Or.Db8eU7XV(this.aXYSYCVY, rjljd6i));
        for (int i19 = 0; i19 < iEszJ2B0a + 1; i19++) {
            int iEszJ2B0a3 = this.eszJ2B0a.eszJ2B0a() * i19;
            this.eszJ2B0a.eLbhX59K(bArr8, iEszJ2B0a3, bArr8, iEszJ2B0a3);
        }
        return bArr8;
    }

    @Override // org.bouncycastle.crypto.FsJiNjAN
    public String getAlgorithmName() {
        return "RC2";
    }

    @Override // org.bouncycastle.crypto.FsJiNjAN
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        this.ivfTYNl = z10;
        this.eszJ2B0a = new Kr.RFQ3AA8(new ZKBAd());
        if (jqavh instanceof Or.TPlO3) {
            Or.TPlO3 tPlO3 = (Or.TPlO3) jqavh;
            this.osx7Pl0E = tPlO3.aXYSYCVY();
            jqavh = tPlO3.eszJ2B0a();
        } else {
            this.osx7Pl0E = org.bouncycastle.crypto.Gyx10a.zDWsfFRp();
        }
        if (!(jqavh instanceof Or.Db8eU7XV)) {
            this.aXYSYCVY = jqavh;
            if (this.ivfTYNl) {
                byte[] bArr = new byte[8];
                this.zDWsfFRp = bArr;
                this.osx7Pl0E.nextBytes(bArr);
                this.eLbhX59K = new Or.Db8eU7XV(this.aXYSYCVY, this.zDWsfFRp);
                return;
            }
            return;
        }
        Or.Db8eU7XV db8eU7XV = (Or.Db8eU7XV) jqavh;
        this.eLbhX59K = db8eU7XV;
        this.zDWsfFRp = db8eU7XV.eszJ2B0a();
        this.aXYSYCVY = this.eLbhX59K.aXYSYCVY();
        if (!this.ivfTYNl) {
            throw new IllegalArgumentException("You should not supply an IV for unwrapping");
        }
        byte[] bArr2 = this.zDWsfFRp;
        if (bArr2 == null || bArr2.length != 8) {
            throw new IllegalArgumentException("IV is not 8 octets");
        }
    }
}
