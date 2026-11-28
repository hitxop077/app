package Gr;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
public class UjGBKKw implements org.bouncycastle.crypto.FsJiNjAN {
    public Or.Db8eU7XV aXYSYCVY;
    public boolean eLbhX59K;
    public Kr.RFQ3AA8 eszJ2B0a;
    public SecureRandom zDWsfFRp;

    public UjGBKKw(org.bouncycastle.crypto.N1vNRFSd n1vNRFSd) {
        this.eszJ2B0a = new Kr.RFQ3AA8(n1vNRFSd);
    }

    @Override // org.bouncycastle.crypto.FsJiNjAN
    public byte[] aXYSYCVY(byte[] bArr, int i10, int i11) throws org.bouncycastle.crypto.PGzD6265 {
        if (this.eLbhX59K) {
            throw new IllegalStateException("not set for unwrapping");
        }
        int iEszJ2B0a = this.eszJ2B0a.eszJ2B0a();
        if (i11 < iEszJ2B0a * 2) {
            throw new org.bouncycastle.crypto.PGzD6265("input too short");
        }
        byte[] bArr2 = new byte[i11];
        byte[] bArr3 = new byte[iEszJ2B0a];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        System.arraycopy(bArr, i10, bArr3, 0, iEszJ2B0a);
        this.eszJ2B0a.init(false, new Or.Db8eU7XV(this.aXYSYCVY.aXYSYCVY(), bArr3));
        for (int i12 = iEszJ2B0a; i12 < i11; i12 += iEszJ2B0a) {
            this.eszJ2B0a.eLbhX59K(bArr2, i12, bArr2, i12);
        }
        System.arraycopy(bArr2, i11 - iEszJ2B0a, bArr3, 0, iEszJ2B0a);
        this.eszJ2B0a.init(false, new Or.Db8eU7XV(this.aXYSYCVY.aXYSYCVY(), bArr3));
        this.eszJ2B0a.eLbhX59K(bArr2, 0, bArr2, 0);
        this.eszJ2B0a.init(false, this.aXYSYCVY);
        for (int i13 = 0; i13 < i11; i13 += iEszJ2B0a) {
            this.eszJ2B0a.eLbhX59K(bArr2, i13, bArr2, i13);
        }
        int i14 = bArr2[0];
        int i15 = i11 - 4;
        boolean z10 = (i14 & 255) > i15;
        byte[] bArr4 = z10 ? new byte[i15] : new byte[i14 & 255];
        System.arraycopy(bArr2, 4, bArr4, 0, bArr4.length);
        int i16 = 0;
        int i17 = 0;
        while (i16 != 3) {
            int i18 = i16 + 1;
            i17 |= bArr2[i16 + 4] ^ ((byte) (~bArr2[i18]));
            i16 = i18;
        }
        wt.MY3jR.dUI84(bArr2);
        if (!z10 && !(i17 != 0)) {
            return bArr4;
        }
        throw new org.bouncycastle.crypto.PGzD6265("wrapped key corrupted");
    }

    @Override // org.bouncycastle.crypto.FsJiNjAN
    public byte[] eszJ2B0a(byte[] bArr, int i10, int i11) {
        if (!this.eLbhX59K) {
            throw new IllegalStateException("not set for wrapping");
        }
        if (i11 > 255 || i11 < 0) {
            throw new IllegalArgumentException("input must be from 0 to 255 bytes");
        }
        this.eszJ2B0a.init(true, this.aXYSYCVY);
        int iEszJ2B0a = this.eszJ2B0a.eszJ2B0a();
        int i12 = i11 + 4;
        int i13 = iEszJ2B0a * 2;
        if (i12 >= i13) {
            i13 = i12 % iEszJ2B0a == 0 ? i12 : ((i12 / iEszJ2B0a) + 1) * iEszJ2B0a;
        }
        byte[] bArr2 = new byte[i13];
        bArr2[0] = (byte) i11;
        System.arraycopy(bArr, i10, bArr2, 4, i11);
        int length = bArr2.length - i12;
        byte[] bArr3 = new byte[length];
        this.zDWsfFRp.nextBytes(bArr3);
        System.arraycopy(bArr3, 0, bArr2, i12, length);
        bArr2[1] = (byte) (~bArr2[4]);
        bArr2[2] = (byte) (~bArr2[5]);
        bArr2[3] = (byte) (~bArr2[6]);
        for (int i14 = 0; i14 < bArr2.length; i14 += iEszJ2B0a) {
            this.eszJ2B0a.eLbhX59K(bArr2, i14, bArr2, i14);
        }
        for (int i15 = 0; i15 < bArr2.length; i15 += iEszJ2B0a) {
            this.eszJ2B0a.eLbhX59K(bArr2, i15, bArr2, i15);
        }
        return bArr2;
    }

    @Override // org.bouncycastle.crypto.FsJiNjAN
    public String getAlgorithmName() {
        return this.eszJ2B0a.getUnderlyingCipher().getAlgorithmName() + "/RFC3211Wrap";
    }

    @Override // org.bouncycastle.crypto.FsJiNjAN
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        this.eLbhX59K = z10;
        if (jqavh instanceof Or.TPlO3) {
            Or.TPlO3 tPlO3 = (Or.TPlO3) jqavh;
            this.zDWsfFRp = tPlO3.aXYSYCVY();
            if (!(tPlO3.eszJ2B0a() instanceof Or.Db8eU7XV)) {
                throw new IllegalArgumentException("RFC3211Wrap requires an IV");
            }
            this.aXYSYCVY = (Or.Db8eU7XV) tPlO3.eszJ2B0a();
            return;
        }
        if (z10) {
            this.zDWsfFRp = org.bouncycastle.crypto.Gyx10a.zDWsfFRp();
        }
        if (!(jqavh instanceof Or.Db8eU7XV)) {
            throw new IllegalArgumentException("RFC3211Wrap requires an IV");
        }
        this.aXYSYCVY = (Or.Db8eU7XV) jqavh;
    }
}
