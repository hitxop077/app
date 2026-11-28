package Kr;

import Or.Db8eU7XV;
import Or.VX4rr;
import org.bouncycastle.crypto.AfGFIA;
import org.bouncycastle.crypto.ZKBAd;

/* JADX INFO: loaded from: classes5.dex */
public class Lx1jI implements AAnYcst {
    public static final byte[] q1ORKN = new byte[15];
    public final ZKBAd aXYSYCVY;
    public byte[] dUI84;
    public final byte[] eLbhX59K;
    public final Gr.Bv3FS eszJ2B0a;
    public final byte[] ivfTYNl;
    public long oZ7qYn;
    public final byte[] osx7Pl0E;
    public int qLLw0g;
    public long rjljd6i;
    public final byte[] zDWsfFRp;
    public int zPJpxWz;

    public Lx1jI() {
        this(new Jr.VVpVRy());
    }

    @Override // Kr.AAnYcst
    public void aXYSYCVY(byte[] bArr, int i10, int i11) {
        if (bArr == null) {
            throw new NullPointerException("'in' cannot be null");
        }
        if (i10 < 0) {
            throw new IllegalArgumentException("'inOff' cannot be negative");
        }
        if (i11 < 0) {
            throw new IllegalArgumentException("'len' cannot be negative");
        }
        if (i10 > bArr.length - i11) {
            throw new org.bouncycastle.crypto.AXWzg4r("Input buffer too short");
        }
        zDWsfFRp();
        if (i11 > 0) {
            this.oZ7qYn = oZ7qYn(this.oZ7qYn, i11, -1L);
            this.aXYSYCVY.update(bArr, i10, i11);
        }
    }

    public final void dUI84(int i10) {
        zPJpxWz(this.rjljd6i);
        byte[] bArr = new byte[16];
        wt.SFMiYa.c1pvtY(this.oZ7qYn, bArr, 0);
        wt.SFMiYa.c1pvtY(this.rjljd6i, bArr, 8);
        this.aXYSYCVY.update(bArr, 0, 16);
        this.aXYSYCVY.doFinal(this.osx7Pl0E, 0);
        this.zPJpxWz = i10;
    }

    @Override // Kr.AAnYcst
    public int doFinal(byte[] bArr, int i10) throws org.bouncycastle.crypto.PGzD6265 {
        int i11;
        int i12;
        if (bArr == null) {
            throw new NullPointerException("'out' cannot be null");
        }
        if (i10 < 0) {
            throw new IllegalArgumentException("'outOff' cannot be negative");
        }
        ivfTYNl();
        wt.MY3jR.dUI84(this.osx7Pl0E);
        int i13 = this.zPJpxWz;
        if (i13 == 3) {
            int i14 = this.qLLw0g;
            int i15 = i14 + 16;
            if (i10 > bArr.length - i15) {
                throw new AfGFIA("Output buffer too short");
            }
            if (i14 > 0) {
                qLLw0g(this.ivfTYNl, 0, i14, bArr, i10);
                this.aXYSYCVY.update(bArr, i10, this.qLLw0g);
            }
            dUI84(4);
            System.arraycopy(this.osx7Pl0E, 0, bArr, this.qLLw0g + i10, 16);
            i11 = i15;
        } else {
            if (i13 != 7) {
                throw new IllegalStateException();
            }
            int i16 = this.qLLw0g;
            if (i16 < 16) {
                throw new org.bouncycastle.crypto.PGzD6265("data too short");
            }
            int i17 = i16 - 16;
            if (i10 > bArr.length - i17) {
                throw new AfGFIA("Output buffer too short");
            }
            if (i17 > 0) {
                this.aXYSYCVY.update(this.ivfTYNl, 0, i17);
                i12 = i17;
                qLLw0g(this.ivfTYNl, 0, i12, bArr, i10);
            } else {
                i12 = i17;
            }
            dUI84(8);
            if (!wt.MY3jR.oyaOvpOs(16, this.osx7Pl0E, 0, this.ivfTYNl, i12)) {
                throw new org.bouncycastle.crypto.PGzD6265("mac check in ChaCha20Poly1305 failed");
            }
            i11 = i12;
        }
        q1ORKN(false, true);
        return i11;
    }

    @Override // Kr.AAnYcst
    public byte[] eszJ2B0a() {
        return wt.MY3jR.oZ7qYn(this.osx7Pl0E);
    }

    @Override // Kr.AAnYcst
    public String getAlgorithmName() {
        return "ChaCha20Poly1305";
    }

    @Override // Kr.AAnYcst
    public int getOutputSize(int i10) {
        int iMax = Math.max(0, i10) + this.qLLw0g;
        int i11 = this.zPJpxWz;
        if (i11 == 1 || i11 == 2 || i11 == 3) {
            return iMax + 16;
        }
        if (i11 == 5 || i11 == 6 || i11 == 7) {
            return Math.max(0, iMax - 16);
        }
        throw new IllegalStateException();
    }

    @Override // Kr.AAnYcst
    public int getUpdateOutputSize(int i10) {
        int iMax = Math.max(0, i10) + this.qLLw0g;
        int i11 = this.zPJpxWz;
        if (i11 != 1 && i11 != 2 && i11 != 3) {
            if (i11 != 5 && i11 != 6 && i11 != 7) {
                throw new IllegalStateException();
            }
            iMax = Math.max(0, iMax - 16);
        }
        return iMax - (iMax % 64);
    }

    @Override // Kr.AAnYcst
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        Db8eU7XV db8eU7XV;
        VX4rr vX4rrAXYSYCVY;
        byte[] bArrEszJ2B0a;
        if (jqavh instanceof Or.MY3jR) {
            Or.MY3jR mY3jR = (Or.MY3jR) jqavh;
            int iELbhX59K = mY3jR.eLbhX59K();
            if (128 != iELbhX59K) {
                throw new IllegalArgumentException("Invalid value for MAC size: " + iELbhX59K);
            }
            vX4rrAXYSYCVY = mY3jR.aXYSYCVY();
            bArrEszJ2B0a = mY3jR.zDWsfFRp();
            db8eU7XV = new Db8eU7XV(vX4rrAXYSYCVY, bArrEszJ2B0a);
            this.dUI84 = mY3jR.eszJ2B0a();
        } else {
            if (!(jqavh instanceof Db8eU7XV)) {
                throw new IllegalArgumentException("invalid parameters passed to ChaCha20Poly1305");
            }
            db8eU7XV = (Db8eU7XV) jqavh;
            vX4rrAXYSYCVY = (VX4rr) db8eU7XV.aXYSYCVY();
            bArrEszJ2B0a = db8eU7XV.eszJ2B0a();
            this.dUI84 = null;
        }
        if (vX4rrAXYSYCVY == null) {
            if (this.zPJpxWz == 0) {
                throw new IllegalArgumentException("Key must be specified in initial init");
            }
        } else if (32 != vX4rrAXYSYCVY.eLbhX59K()) {
            throw new IllegalArgumentException("Key must be 256 bits");
        }
        if (bArrEszJ2B0a == null || 12 != bArrEszJ2B0a.length) {
            throw new IllegalArgumentException("Nonce must be 96 bits");
        }
        if (this.zPJpxWz != 0 && z10 && wt.MY3jR.eLbhX59K(this.zDWsfFRp, bArrEszJ2B0a) && (vX4rrAXYSYCVY == null || wt.MY3jR.eLbhX59K(this.eLbhX59K, vX4rrAXYSYCVY.aXYSYCVY()))) {
            throw new IllegalArgumentException("cannot reuse nonce for ChaCha20Poly1305 encryption");
        }
        if (vX4rrAXYSYCVY != null) {
            vX4rrAXYSYCVY.eszJ2B0a(this.eLbhX59K, 0, 32);
        }
        System.arraycopy(bArrEszJ2B0a, 0, this.zDWsfFRp, 0, 12);
        this.eszJ2B0a.init(true, db8eU7XV);
        this.zPJpxWz = z10 ? 1 : 5;
        q1ORKN(true, false);
    }

    public final void ivfTYNl() {
        int i10;
        switch (this.zPJpxWz) {
            case 1:
            case 2:
                i10 = 3;
                break;
            case 3:
            case 7:
                return;
            case 4:
                throw new IllegalStateException("ChaCha20Poly1305 cannot be reused for encryption");
            case 5:
            case 6:
                i10 = 7;
                break;
            default:
                throw new IllegalStateException();
        }
        osx7Pl0E(i10);
    }

    public final long oZ7qYn(long j10, int i10, long j11) {
        long j12 = i10;
        if (j10 - Long.MIN_VALUE <= (j11 - j12) - Long.MIN_VALUE) {
            return j10 + j12;
        }
        throw new IllegalStateException("Limit exceeded");
    }

    public final void osx7Pl0E(int i10) {
        zPJpxWz(this.oZ7qYn);
        this.zPJpxWz = i10;
    }

    @Override // Kr.AAnYcst
    public int processByte(byte b10, byte[] bArr, int i10) {
        ivfTYNl();
        int i11 = this.zPJpxWz;
        if (i11 == 3) {
            byte[] bArr2 = this.ivfTYNl;
            int i12 = this.qLLw0g;
            bArr2[i12] = b10;
            int i13 = i12 + 1;
            this.qLLw0g = i13;
            if (i13 != 64) {
                return 0;
            }
            qLLw0g(bArr2, 0, 64, bArr, i10);
            this.aXYSYCVY.update(bArr, i10, 64);
            this.qLLw0g = 0;
            return 64;
        }
        if (i11 != 7) {
            throw new IllegalStateException();
        }
        byte[] bArr3 = this.ivfTYNl;
        int i14 = this.qLLw0g;
        bArr3[i14] = b10;
        int i15 = i14 + 1;
        this.qLLw0g = i15;
        if (i15 != bArr3.length) {
            return 0;
        }
        this.aXYSYCVY.update(bArr3, 0, 64);
        qLLw0g(this.ivfTYNl, 0, 64, bArr, i10);
        byte[] bArr4 = this.ivfTYNl;
        System.arraycopy(bArr4, 64, bArr4, 0, 16);
        this.qLLw0g = 16;
        return 64;
    }

    @Override // Kr.AAnYcst
    public int processBytes(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        int i13;
        int i14;
        if (bArr == null) {
            throw new NullPointerException("'in' cannot be null");
        }
        if (i10 < 0) {
            throw new IllegalArgumentException("'inOff' cannot be negative");
        }
        if (i11 < 0) {
            throw new IllegalArgumentException("'len' cannot be negative");
        }
        if (i10 > bArr.length - i11) {
            throw new org.bouncycastle.crypto.AXWzg4r("Input buffer too short");
        }
        if (i12 < 0) {
            throw new IllegalArgumentException("'outOff' cannot be negative");
        }
        ivfTYNl();
        int i15 = this.zPJpxWz;
        if (i15 != 3) {
            if (i15 != 7) {
                throw new IllegalStateException();
            }
            int i16 = 0;
            for (int i17 = 0; i17 < i11; i17++) {
                byte[] bArr3 = this.ivfTYNl;
                int i18 = this.qLLw0g;
                bArr3[i18] = bArr[i10 + i17];
                int i19 = i18 + 1;
                this.qLLw0g = i19;
                if (i19 == bArr3.length) {
                    this.aXYSYCVY.update(bArr3, 0, 64);
                    qLLw0g(this.ivfTYNl, 0, 64, bArr2, i12 + i16);
                    byte[] bArr4 = this.ivfTYNl;
                    System.arraycopy(bArr4, 64, bArr4, 0, 16);
                    this.qLLw0g = 16;
                    i16 += 64;
                }
            }
            return i16;
        }
        if (this.qLLw0g == 0) {
            i13 = i10;
            i14 = 0;
            break;
        }
        while (true) {
            if (i11 <= 0) {
                i13 = i10;
                i14 = 0;
                break;
            }
            i11--;
            byte[] bArr5 = this.ivfTYNl;
            int i20 = this.qLLw0g;
            int i21 = i10 + 1;
            bArr5[i20] = bArr[i10];
            int i22 = i20 + 1;
            this.qLLw0g = i22;
            if (i22 == 64) {
                qLLw0g(bArr5, 0, 64, bArr2, i12);
                this.aXYSYCVY.update(bArr2, i12, 64);
                this.qLLw0g = 0;
                i14 = 64;
                i13 = i21;
                break;
            }
            i10 = i21;
        }
        while (i11 >= 64) {
            int i23 = i12 + i14;
            qLLw0g(bArr, i13, 64, bArr2, i23);
            this.aXYSYCVY.update(bArr2, i23, 64);
            i13 += 64;
            i11 -= 64;
            i14 += 64;
        }
        if (i11 > 0) {
            System.arraycopy(bArr, i13, this.ivfTYNl, 0, i11);
            this.qLLw0g = i11;
        }
        return i14;
    }

    public final void q1ORKN(boolean z10, boolean z11) {
        wt.MY3jR.dUI84(this.ivfTYNl);
        if (z10) {
            wt.MY3jR.dUI84(this.osx7Pl0E);
        }
        this.oZ7qYn = 0L;
        this.rjljd6i = 0L;
        this.qLLw0g = 0;
        switch (this.zPJpxWz) {
            case 1:
            case 5:
                break;
            case 2:
            case 3:
            case 4:
                this.zPJpxWz = 4;
                return;
            case 6:
            case 7:
            case 8:
                this.zPJpxWz = 5;
                break;
            default:
                throw new IllegalStateException();
        }
        if (z11) {
            this.eszJ2B0a.reset();
        }
        rjljd6i();
        byte[] bArr = this.dUI84;
        if (bArr != null) {
            aXYSYCVY(bArr, 0, bArr.length);
        }
    }

    public final void qLLw0g(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        if (i12 > bArr2.length - i11) {
            throw new AfGFIA("Output buffer too short");
        }
        this.eszJ2B0a.processBytes(bArr, i10, i11, bArr2, i12);
        this.rjljd6i = oZ7qYn(this.rjljd6i, i11, 274877906880L);
    }

    public final void rjljd6i() {
        byte[] bArr = new byte[64];
        try {
            this.eszJ2B0a.processBytes(bArr, 0, 64, bArr, 0);
            this.aXYSYCVY.init(new VX4rr(bArr, 0, 32));
        } finally {
            wt.MY3jR.dUI84(bArr);
        }
    }

    public final void zDWsfFRp() {
        int i10 = this.zPJpxWz;
        if (i10 == 1) {
            this.zPJpxWz = 2;
            return;
        }
        if (i10 != 2) {
            if (i10 == 4) {
                throw new IllegalStateException("ChaCha20Poly1305 cannot be reused for encryption");
            }
            if (i10 == 5) {
                this.zPJpxWz = 6;
            } else if (i10 != 6) {
                throw new IllegalStateException();
            }
        }
    }

    public final void zPJpxWz(long j10) {
        int i10 = ((int) j10) & 15;
        if (i10 != 0) {
            this.aXYSYCVY.update(q1ORKN, 0, 16 - i10);
        }
    }

    public Lx1jI(ZKBAd zKBAd) {
        this.eLbhX59K = new byte[32];
        this.zDWsfFRp = new byte[12];
        this.ivfTYNl = new byte[80];
        this.osx7Pl0E = new byte[16];
        this.zPJpxWz = 0;
        if (zKBAd == null) {
            throw new NullPointerException("'poly1305' cannot be null");
        }
        if (16 != zKBAd.getMacSize()) {
            throw new IllegalArgumentException("'poly1305' must be a 128-bit MAC");
        }
        this.eszJ2B0a = new Gr.Bv3FS();
        this.aXYSYCVY = zKBAd;
    }
}
