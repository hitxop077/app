package Gr;

/* JADX INFO: loaded from: classes5.dex */
public class QChIE25g implements org.bouncycastle.crypto.FsJiNjAN {
    public static final byte[] osx7Pl0E = {-90, -90, -90, -90, -90, -90, -90, -90};
    public final boolean aXYSYCVY;
    public final byte[] eLbhX59K;
    public final org.bouncycastle.crypto.N1vNRFSd eszJ2B0a;
    public boolean ivfTYNl;
    public Or.VX4rr zDWsfFRp;

    public QChIE25g(org.bouncycastle.crypto.N1vNRFSd n1vNRFSd) {
        this(n1vNRFSd, false);
    }

    @Override // org.bouncycastle.crypto.FsJiNjAN
    public byte[] aXYSYCVY(byte[] bArr, int i10, int i11) throws org.bouncycastle.crypto.PGzD6265 {
        byte[] bArr2;
        if (this.ivfTYNl) {
            throw new IllegalStateException("not set for unwrapping");
        }
        if (i11 < 16) {
            throw new org.bouncycastle.crypto.PGzD6265("unwrap data too short");
        }
        int i12 = i11 / 8;
        if (i12 * 8 != i11) {
            throw new org.bouncycastle.crypto.PGzD6265("unwrap data must be a multiple of 8 bytes");
        }
        int i13 = 1;
        this.eszJ2B0a.init(!this.aXYSYCVY, this.zDWsfFRp);
        byte[] bArr3 = this.eLbhX59K;
        byte[] bArr4 = new byte[i11 - bArr3.length];
        byte[] bArr5 = new byte[bArr3.length];
        byte[] bArr6 = new byte[bArr3.length + 8];
        int i14 = i12 - 1;
        if (i14 == 1) {
            this.eszJ2B0a.eLbhX59K(bArr, i10, bArr6, 0);
            System.arraycopy(bArr6, 0, bArr5, 0, this.eLbhX59K.length);
            System.arraycopy(bArr6, this.eLbhX59K.length, bArr4, 0, 8);
        } else {
            System.arraycopy(bArr, i10, bArr5, 0, bArr3.length);
            byte[] bArr7 = this.eLbhX59K;
            System.arraycopy(bArr, bArr7.length + i10, bArr4, 0, i11 - bArr7.length);
            for (int i15 = 5; i15 >= 0; i15--) {
                int i16 = i14;
                while (i16 >= i13) {
                    System.arraycopy(bArr5, 0, bArr6, 0, this.eLbhX59K.length);
                    int i17 = (i16 - 1) * 8;
                    System.arraycopy(bArr4, i17, bArr6, this.eLbhX59K.length, 8);
                    int i18 = (i14 * i15) + i16;
                    int i19 = i13;
                    while (i18 != 0) {
                        int i20 = i13;
                        int length = this.eLbhX59K.length - i19;
                        bArr6[length] = (byte) (bArr6[length] ^ ((byte) i18));
                        i18 >>>= 8;
                        i19++;
                        i13 = i20;
                    }
                    this.eszJ2B0a.eLbhX59K(bArr6, 0, bArr6, 0);
                    System.arraycopy(bArr6, 0, bArr5, 0, 8);
                    System.arraycopy(bArr6, 8, bArr4, i17, 8);
                    i16--;
                    i13 = i13;
                }
            }
        }
        if (i14 != i13) {
            if (!wt.MY3jR.n84TFkA9(bArr5, this.eLbhX59K)) {
                throw new org.bouncycastle.crypto.PGzD6265("checksum failed");
            }
        } else if (!wt.MY3jR.n84TFkA9(bArr5, this.eLbhX59K)) {
            System.arraycopy(bArr, i10, bArr5, 0, this.eLbhX59K.length);
            byte[] bArr8 = this.eLbhX59K;
            System.arraycopy(bArr, i10 + bArr8.length, bArr4, 0, i11 - bArr8.length);
            int i21 = 5;
            while (true) {
                bArr2 = this.eLbhX59K;
                if (i21 < 0) {
                    break;
                }
                System.arraycopy(bArr5, 0, bArr6, 0, bArr2.length);
                System.arraycopy(bArr4, 0, bArr6, this.eLbhX59K.length, 8);
                int i22 = (i14 * i21) + 1;
                int i23 = 1;
                while (i22 != 0) {
                    int length2 = this.eLbhX59K.length - i23;
                    bArr6[length2] = (byte) (((byte) i22) ^ bArr6[length2]);
                    i22 >>>= 8;
                    i23++;
                }
                this.eszJ2B0a.eLbhX59K(bArr6, 0, bArr6, 0);
                System.arraycopy(bArr6, 0, bArr5, 0, 8);
                System.arraycopy(bArr6, 8, bArr4, 0, 8);
                i21--;
            }
            if (!wt.MY3jR.n84TFkA9(bArr5, bArr2)) {
                throw new org.bouncycastle.crypto.PGzD6265("checksum failed");
            }
        }
        return bArr4;
    }

    @Override // org.bouncycastle.crypto.FsJiNjAN
    public byte[] eszJ2B0a(byte[] bArr, int i10, int i11) {
        if (!this.ivfTYNl) {
            throw new IllegalStateException("not set for wrapping");
        }
        if (i11 < 8) {
            throw new org.bouncycastle.crypto.AXWzg4r("wrap data must be at least 8 bytes");
        }
        int i12 = i11 / 8;
        if (i12 * 8 != i11) {
            throw new org.bouncycastle.crypto.AXWzg4r("wrap data must be a multiple of 8 bytes");
        }
        this.eszJ2B0a.init(this.aXYSYCVY, this.zDWsfFRp);
        byte[] bArr2 = this.eLbhX59K;
        byte[] bArr3 = new byte[bArr2.length + i11];
        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
        System.arraycopy(bArr, i10, bArr3, this.eLbhX59K.length, i11);
        if (i12 == 1) {
            this.eszJ2B0a.eLbhX59K(bArr3, 0, bArr3, 0);
            return bArr3;
        }
        byte[] bArr4 = new byte[this.eLbhX59K.length + 8];
        for (int i13 = 0; i13 != 6; i13++) {
            for (int i14 = 1; i14 <= i12; i14++) {
                System.arraycopy(bArr3, 0, bArr4, 0, this.eLbhX59K.length);
                int i15 = i14 * 8;
                System.arraycopy(bArr3, i15, bArr4, this.eLbhX59K.length, 8);
                this.eszJ2B0a.eLbhX59K(bArr4, 0, bArr4, 0);
                int i16 = (i12 * i13) + i14;
                int i17 = 1;
                while (i16 != 0) {
                    int length = this.eLbhX59K.length - i17;
                    bArr4[length] = (byte) (((byte) i16) ^ bArr4[length]);
                    i16 >>>= 8;
                    i17++;
                }
                System.arraycopy(bArr4, 0, bArr3, 0, 8);
                System.arraycopy(bArr4, 8, bArr3, i15, 8);
            }
        }
        return bArr3;
    }

    @Override // org.bouncycastle.crypto.FsJiNjAN
    public String getAlgorithmName() {
        return this.eszJ2B0a.getAlgorithmName();
    }

    @Override // org.bouncycastle.crypto.FsJiNjAN
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        this.ivfTYNl = z10;
        if (jqavh instanceof Or.TPlO3) {
            jqavh = ((Or.TPlO3) jqavh).eszJ2B0a();
        }
        if (jqavh instanceof Or.VX4rr) {
            this.zDWsfFRp = (Or.VX4rr) jqavh;
            System.arraycopy(osx7Pl0E, 0, this.eLbhX59K, 0, 8);
        } else if (jqavh instanceof Or.Db8eU7XV) {
            Or.Db8eU7XV db8eU7XV = (Or.Db8eU7XV) jqavh;
            byte[] bArrEszJ2B0a = db8eU7XV.eszJ2B0a();
            if (bArrEszJ2B0a.length != 8) {
                throw new IllegalArgumentException("IV not equal to 8");
            }
            this.zDWsfFRp = (Or.VX4rr) db8eU7XV.aXYSYCVY();
            System.arraycopy(bArrEszJ2B0a, 0, this.eLbhX59K, 0, 8);
        }
    }

    public QChIE25g(org.bouncycastle.crypto.N1vNRFSd n1vNRFSd, boolean z10) {
        this.eLbhX59K = new byte[8];
        this.zDWsfFRp = null;
        this.ivfTYNl = true;
        this.eszJ2B0a = n1vNRFSd;
        this.aXYSYCVY = !z10;
    }
}
