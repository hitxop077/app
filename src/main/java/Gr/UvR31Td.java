package Gr;

/* JADX INFO: loaded from: classes5.dex */
public class UvR31Td implements org.bouncycastle.crypto.FsJiNjAN {
    public static final byte[] ivfTYNl = {-90, 89, 89, -90};
    public final org.bouncycastle.crypto.N1vNRFSd eszJ2B0a;
    public final byte[] aXYSYCVY = new byte[4];
    public Or.VX4rr eLbhX59K = null;
    public boolean zDWsfFRp = true;

    public UvR31Td(org.bouncycastle.crypto.N1vNRFSd n1vNRFSd) {
        this.eszJ2B0a = n1vNRFSd;
    }

    @Override // org.bouncycastle.crypto.FsJiNjAN
    public byte[] aXYSYCVY(byte[] bArr, int i10, int i11) throws org.bouncycastle.crypto.PGzD6265 {
        byte[] bArrZDWsfFRp;
        if (this.zDWsfFRp) {
            throw new IllegalStateException("not set for unwrapping");
        }
        int i12 = i11 / 8;
        if (i12 * 8 != i11) {
            throw new org.bouncycastle.crypto.PGzD6265("unwrap data must be a multiple of 8 bytes");
        }
        if (i12 <= 1) {
            throw new org.bouncycastle.crypto.PGzD6265("unwrap data must be at least 16 bytes");
        }
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        byte[] bArr3 = new byte[i11];
        byte[] bArr4 = new byte[8];
        if (i12 == 2) {
            this.eszJ2B0a.init(false, this.eLbhX59K);
            int iEszJ2B0a = this.eszJ2B0a.eszJ2B0a();
            for (int i13 = 0; i13 < i11; i13 += iEszJ2B0a) {
                this.eszJ2B0a.eLbhX59K(bArr2, i13, bArr3, i13);
            }
            System.arraycopy(bArr3, 0, bArr4, 0, 8);
            int i14 = i11 - 8;
            bArrZDWsfFRp = new byte[i14];
            System.arraycopy(bArr3, 8, bArrZDWsfFRp, 0, i14);
        } else {
            bArrZDWsfFRp = zDWsfFRp(bArr, i10, i11, bArr4);
        }
        int i15 = 4;
        byte[] bArr5 = new byte[4];
        System.arraycopy(bArr4, 0, bArr5, 0, 4);
        int iEszJ2B0a2 = wt.SFMiYa.eszJ2B0a(bArr4, 4);
        boolean zN84TFkA9 = wt.MY3jR.n84TFkA9(bArr5, this.aXYSYCVY);
        int length = bArrZDWsfFRp.length;
        if (iEszJ2B0a2 <= length - 8) {
            zN84TFkA9 = false;
        }
        if (iEszJ2B0a2 > length) {
            zN84TFkA9 = false;
        }
        int i16 = length - iEszJ2B0a2;
        if (i16 >= 8 || i16 < 0) {
            zN84TFkA9 = false;
        } else {
            i15 = i16;
        }
        byte[] bArr6 = new byte[i15];
        System.arraycopy(bArrZDWsfFRp, bArrZDWsfFRp.length - i15, bArr6, 0, i15);
        if (!wt.MY3jR.n84TFkA9(bArr6, new byte[i15])) {
            zN84TFkA9 = false;
        }
        if (!zN84TFkA9) {
            throw new org.bouncycastle.crypto.PGzD6265("checksum failed");
        }
        byte[] bArr7 = new byte[iEszJ2B0a2];
        System.arraycopy(bArrZDWsfFRp, 0, bArr7, 0, iEszJ2B0a2);
        return bArr7;
    }

    public final byte[] eLbhX59K(byte[] bArr) {
        int length = bArr.length;
        int i10 = (8 - (length % 8)) % 8;
        byte[] bArr2 = new byte[length + i10];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        if (i10 != 0) {
            System.arraycopy(new byte[i10], 0, bArr2, length, i10);
        }
        return bArr2;
    }

    @Override // org.bouncycastle.crypto.FsJiNjAN
    public byte[] eszJ2B0a(byte[] bArr, int i10, int i11) {
        if (!this.zDWsfFRp) {
            throw new IllegalStateException("not set for wrapping");
        }
        byte[] bArr2 = new byte[8];
        System.arraycopy(this.aXYSYCVY, 0, bArr2, 0, 4);
        wt.SFMiYa.dUI84(i11, bArr2, 4);
        byte[] bArr3 = new byte[i11];
        System.arraycopy(bArr, i10, bArr3, 0, i11);
        byte[] bArrELbhX59K = eLbhX59K(bArr3);
        if (bArrELbhX59K.length != 8) {
            QChIE25g qChIE25g = new QChIE25g(this.eszJ2B0a);
            qChIE25g.init(true, new Or.Db8eU7XV(this.eLbhX59K, bArr2));
            return qChIE25g.eszJ2B0a(bArrELbhX59K, 0, bArrELbhX59K.length);
        }
        int length = bArrELbhX59K.length + 8;
        byte[] bArr4 = new byte[length];
        System.arraycopy(bArr2, 0, bArr4, 0, 8);
        System.arraycopy(bArrELbhX59K, 0, bArr4, 8, bArrELbhX59K.length);
        this.eszJ2B0a.init(true, this.eLbhX59K);
        int iEszJ2B0a = this.eszJ2B0a.eszJ2B0a();
        for (int i12 = 0; i12 < length; i12 += iEszJ2B0a) {
            this.eszJ2B0a.eLbhX59K(bArr4, i12, bArr4, i12);
        }
        return bArr4;
    }

    @Override // org.bouncycastle.crypto.FsJiNjAN
    public String getAlgorithmName() {
        return this.eszJ2B0a.getAlgorithmName();
    }

    @Override // org.bouncycastle.crypto.FsJiNjAN
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        this.zDWsfFRp = z10;
        if (jqavh instanceof Or.TPlO3) {
            jqavh = ((Or.TPlO3) jqavh).eszJ2B0a();
        }
        if (jqavh instanceof Or.VX4rr) {
            this.eLbhX59K = (Or.VX4rr) jqavh;
            System.arraycopy(ivfTYNl, 0, this.aXYSYCVY, 0, 4);
        } else if (jqavh instanceof Or.Db8eU7XV) {
            Or.Db8eU7XV db8eU7XV = (Or.Db8eU7XV) jqavh;
            byte[] bArrEszJ2B0a = db8eU7XV.eszJ2B0a();
            if (bArrEszJ2B0a.length != 4) {
                throw new IllegalArgumentException("IV length not equal to 4");
            }
            this.eLbhX59K = (Or.VX4rr) db8eU7XV.aXYSYCVY();
            System.arraycopy(bArrEszJ2B0a, 0, this.aXYSYCVY, 0, 4);
        }
    }

    public final byte[] zDWsfFRp(byte[] bArr, int i10, int i11, byte[] bArr2) {
        int i12 = i11 - 8;
        byte[] bArr3 = new byte[i12];
        byte[] bArr4 = new byte[16];
        System.arraycopy(bArr, i10, bArr4, 0, 8);
        System.arraycopy(bArr, i10 + 8, bArr3, 0, i12);
        this.eszJ2B0a.init(false, this.eLbhX59K);
        int i13 = (i11 / 8) - 1;
        for (int i14 = 5; i14 >= 0; i14--) {
            for (int i15 = i13; i15 >= 1; i15--) {
                int i16 = (i15 - 1) * 8;
                System.arraycopy(bArr3, i16, bArr4, 8, 8);
                int i17 = (i13 * i14) + i15;
                int i18 = 1;
                while (i17 != 0) {
                    int i19 = 8 - i18;
                    bArr4[i19] = (byte) (bArr4[i19] ^ ((byte) i17));
                    i17 >>>= 8;
                    i18++;
                }
                this.eszJ2B0a.eLbhX59K(bArr4, 0, bArr4, 0);
                System.arraycopy(bArr4, 8, bArr3, i16, 8);
            }
        }
        System.arraycopy(bArr4, 0, bArr2, 0, 8);
        return bArr3;
    }
}
