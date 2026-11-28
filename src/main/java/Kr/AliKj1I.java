package Kr;

import Or.Db8eU7XV;
import org.bouncycastle.crypto.AfGFIA;

/* JADX INFO: loaded from: classes5.dex */
public class AliKj1I implements org.bouncycastle.crypto.N1vNRFSd {
    public byte[] aXYSYCVY;
    public int dUI84;
    public byte[] eLbhX59K;
    public byte[] eszJ2B0a;
    public org.bouncycastle.crypto.N1vNRFSd ivfTYNl;
    public boolean oZ7qYn;
    public int osx7Pl0E;
    public boolean rjljd6i;
    public byte[] zDWsfFRp;

    public AliKj1I(org.bouncycastle.crypto.N1vNRFSd n1vNRFSd, boolean z10) {
        this.ivfTYNl = n1vNRFSd;
        this.rjljd6i = z10;
        int iEszJ2B0a = n1vNRFSd.eszJ2B0a();
        this.dUI84 = iEszJ2B0a;
        this.eszJ2B0a = new byte[iEszJ2B0a];
        this.aXYSYCVY = new byte[iEszJ2B0a];
        this.eLbhX59K = new byte[iEszJ2B0a];
        this.zDWsfFRp = new byte[iEszJ2B0a];
    }

    private int dUI84(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int i12 = this.dUI84;
        if (i10 + i12 > bArr.length) {
            throw new org.bouncycastle.crypto.AXWzg4r("input buffer too short");
        }
        if (i12 + i11 > bArr2.length) {
            throw new AfGFIA("output buffer too short");
        }
        int i13 = 0;
        this.ivfTYNl.eLbhX59K(this.aXYSYCVY, 0, this.eLbhX59K, 0);
        for (int i14 = 0; i14 < this.dUI84; i14++) {
            bArr2[i11 + i14] = rjljd6i(bArr[i10 + i14], i14);
        }
        while (true) {
            int i15 = this.dUI84;
            if (i13 >= i15) {
                return i15;
            }
            this.aXYSYCVY[i13] = bArr2[i11 + i13];
            i13++;
        }
    }

    private int ivfTYNl(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int i12 = this.dUI84;
        if (i10 + i12 > bArr.length) {
            throw new org.bouncycastle.crypto.AXWzg4r("input buffer too short");
        }
        if (i12 + i11 > bArr2.length) {
            throw new AfGFIA("output buffer too short");
        }
        int i13 = 0;
        this.ivfTYNl.eLbhX59K(this.aXYSYCVY, 0, this.eLbhX59K, 0);
        for (int i14 = 0; i14 < this.dUI84; i14++) {
            bArr2[i11 + i14] = rjljd6i(bArr[i10 + i14], i14);
        }
        while (true) {
            int i15 = this.dUI84;
            if (i13 >= i15) {
                return i15;
            }
            this.aXYSYCVY[i13] = bArr[i10 + i13];
            i13++;
        }
    }

    private byte rjljd6i(byte b10, int i10) {
        return (byte) (b10 ^ this.eLbhX59K[i10]);
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eLbhX59K(byte[] bArr, int i10, byte[] bArr2, int i11) {
        if (this.rjljd6i) {
            return this.oZ7qYn ? oZ7qYn(bArr, i10, bArr2, i11) : osx7Pl0E(bArr, i10, bArr2, i11);
        }
        return this.oZ7qYn ? dUI84(bArr, i10, bArr2, i11) : ivfTYNl(bArr, i10, bArr2, i11);
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eszJ2B0a() {
        return this.ivfTYNl.eszJ2B0a();
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public String getAlgorithmName() {
        StringBuilder sb2;
        String str;
        if (this.rjljd6i) {
            sb2 = new StringBuilder();
            sb2.append(this.ivfTYNl.getAlgorithmName());
            str = "/PGPCFBwithIV";
        } else {
            sb2 = new StringBuilder();
            sb2.append(this.ivfTYNl.getAlgorithmName());
            str = "/PGPCFB";
        }
        sb2.append(str);
        return sb2.toString();
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        org.bouncycastle.crypto.N1vNRFSd n1vNRFSd;
        this.oZ7qYn = z10;
        if (jqavh instanceof Db8eU7XV) {
            Db8eU7XV db8eU7XV = (Db8eU7XV) jqavh;
            byte[] bArrEszJ2B0a = db8eU7XV.eszJ2B0a();
            int length = bArrEszJ2B0a.length;
            byte[] bArr = this.eszJ2B0a;
            if (length < bArr.length) {
                System.arraycopy(bArrEszJ2B0a, 0, bArr, bArr.length - bArrEszJ2B0a.length, bArrEszJ2B0a.length);
                int i10 = 0;
                while (true) {
                    byte[] bArr2 = this.eszJ2B0a;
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
            n1vNRFSd = this.ivfTYNl;
            jqavh = db8eU7XV.aXYSYCVY();
        } else {
            reset();
            n1vNRFSd = this.ivfTYNl;
        }
        n1vNRFSd.init(true, jqavh);
    }

    public final int oZ7qYn(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int i12;
        int i13;
        int i14 = this.dUI84;
        if (i10 + i14 > bArr.length) {
            throw new org.bouncycastle.crypto.AXWzg4r("input buffer too short");
        }
        int i15 = this.osx7Pl0E;
        if (i15 != 0) {
            if (i15 >= i14 + 2) {
                if (i14 + i11 > bArr2.length) {
                    throw new AfGFIA("output buffer too short");
                }
                this.ivfTYNl.eLbhX59K(this.aXYSYCVY, 0, this.eLbhX59K, 0);
                int i16 = 0;
                while (true) {
                    i12 = this.dUI84;
                    if (i16 >= i12) {
                        break;
                    }
                    bArr2[i11 + i16] = rjljd6i(bArr[i10 + i16], i16);
                    i16++;
                }
                System.arraycopy(bArr2, i11, this.aXYSYCVY, 0, i12);
            }
            return this.dUI84;
        }
        if ((i14 * 2) + i11 + 2 > bArr2.length) {
            throw new AfGFIA("output buffer too short");
        }
        this.ivfTYNl.eLbhX59K(this.aXYSYCVY, 0, this.eLbhX59K, 0);
        int i17 = 0;
        while (true) {
            i13 = this.dUI84;
            if (i17 >= i13) {
                break;
            }
            bArr2[i11 + i17] = rjljd6i(this.eszJ2B0a[i17], i17);
            i17++;
        }
        System.arraycopy(bArr2, i11, this.aXYSYCVY, 0, i13);
        this.ivfTYNl.eLbhX59K(this.aXYSYCVY, 0, this.eLbhX59K, 0);
        int i18 = this.dUI84;
        bArr2[i11 + i18] = rjljd6i(this.eszJ2B0a[i18 - 2], 0);
        int i19 = this.dUI84;
        bArr2[i11 + i19 + 1] = rjljd6i(this.eszJ2B0a[i19 - 1], 1);
        System.arraycopy(bArr2, i11 + 2, this.aXYSYCVY, 0, this.dUI84);
        this.ivfTYNl.eLbhX59K(this.aXYSYCVY, 0, this.eLbhX59K, 0);
        int i20 = 0;
        while (true) {
            int i21 = this.dUI84;
            if (i20 >= i21) {
                System.arraycopy(bArr2, i11 + i21 + 2, this.aXYSYCVY, 0, i21);
                int i22 = this.osx7Pl0E;
                int i23 = this.dUI84;
                this.osx7Pl0E = i22 + (i23 * 2) + 2;
                return (i23 * 2) + 2;
            }
            bArr2[i21 + i11 + 2 + i20] = rjljd6i(bArr[i10 + i20], i20);
            i20++;
        }
    }

    public final int osx7Pl0E(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int i12;
        int i13 = this.dUI84;
        if (i10 + i13 > bArr.length) {
            throw new org.bouncycastle.crypto.AXWzg4r("input buffer too short");
        }
        if (i11 + i13 > bArr2.length) {
            throw new AfGFIA("output buffer too short");
        }
        int i14 = this.osx7Pl0E;
        if (i14 == 0) {
            for (int i15 = 0; i15 < this.dUI84; i15++) {
                this.aXYSYCVY[i15] = bArr[i10 + i15];
            }
            this.ivfTYNl.eLbhX59K(this.aXYSYCVY, 0, this.eLbhX59K, 0);
            this.osx7Pl0E += this.dUI84;
            return 0;
        }
        if (i14 != i13) {
            if (i14 >= i13 + 2) {
                System.arraycopy(bArr, i10, this.zDWsfFRp, 0, i13);
                bArr2[i11] = rjljd6i(this.zDWsfFRp[0], this.dUI84 - 2);
                bArr2[i11 + 1] = rjljd6i(this.zDWsfFRp[1], this.dUI84 - 1);
                System.arraycopy(this.zDWsfFRp, 0, this.aXYSYCVY, this.dUI84 - 2, 2);
                this.ivfTYNl.eLbhX59K(this.aXYSYCVY, 0, this.eLbhX59K, 0);
                int i16 = 0;
                while (true) {
                    i12 = this.dUI84;
                    if (i16 >= i12 - 2) {
                        break;
                    }
                    bArr2[i11 + i16 + 2] = rjljd6i(this.zDWsfFRp[i16 + 2], i16);
                    i16++;
                }
                System.arraycopy(this.zDWsfFRp, 2, this.aXYSYCVY, 0, i12 - 2);
            }
            return this.dUI84;
        }
        System.arraycopy(bArr, i10, this.zDWsfFRp, 0, i13);
        byte[] bArr3 = this.aXYSYCVY;
        System.arraycopy(bArr3, 2, bArr3, 0, this.dUI84 - 2);
        byte[] bArr4 = this.aXYSYCVY;
        int i17 = this.dUI84;
        byte[] bArr5 = this.zDWsfFRp;
        bArr4[i17 - 2] = bArr5[0];
        bArr4[i17 - 1] = bArr5[1];
        this.ivfTYNl.eLbhX59K(bArr4, 0, this.eLbhX59K, 0);
        int i18 = 0;
        while (true) {
            int i19 = this.dUI84;
            if (i18 >= i19 - 2) {
                System.arraycopy(this.zDWsfFRp, 2, this.aXYSYCVY, 0, i19 - 2);
                this.osx7Pl0E += 2;
                return this.dUI84 - 2;
            }
            bArr2[i11 + i18] = rjljd6i(this.zDWsfFRp[i18 + 2], i18);
            i18++;
        }
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void reset() {
        this.osx7Pl0E = 0;
        int i10 = 0;
        while (true) {
            byte[] bArr = this.aXYSYCVY;
            if (i10 == bArr.length) {
                this.ivfTYNl.reset();
                return;
            }
            if (this.rjljd6i) {
                bArr[i10] = 0;
            } else {
                bArr[i10] = this.eszJ2B0a[i10];
            }
            i10++;
        }
    }
}
