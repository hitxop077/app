package Kr;

import Or.Db8eU7XV;
import kotlin.UByte;
import org.bouncycastle.crypto.AfGFIA;
import org.bouncycastle.crypto.CWlPQz9u;

/* JADX INFO: loaded from: classes5.dex */
public class ItX6BnZf extends CWlPQz9u implements HicDZW {
    public final org.bouncycastle.crypto.N1vNRFSd aXYSYCVY;
    public int dUI84;
    public final int eLbhX59K;
    public byte[] ivfTYNl;
    public byte[] osx7Pl0E;
    public byte[] zDWsfFRp;

    public ItX6BnZf(org.bouncycastle.crypto.N1vNRFSd n1vNRFSd) {
        super(n1vNRFSd);
        this.aXYSYCVY = n1vNRFSd;
        int iEszJ2B0a = n1vNRFSd.eszJ2B0a();
        this.eLbhX59K = iEszJ2B0a;
        this.zDWsfFRp = new byte[iEszJ2B0a];
        this.ivfTYNl = new byte[iEszJ2B0a];
        this.osx7Pl0E = new byte[iEszJ2B0a];
        this.dUI84 = 0;
    }

    private void oZ7qYn() {
        byte[] bArr = this.zDWsfFRp;
        if (bArr.length < this.eLbhX59K) {
            for (int length = bArr.length - 1; length >= 0; length--) {
                if (this.ivfTYNl[length] != this.zDWsfFRp[length]) {
                    throw new IllegalStateException("Counter in CTR/SIC mode out of range.");
                }
            }
        }
    }

    private void uYRSwDm(int i10) {
        byte b10;
        int length = this.ivfTYNl.length - i10;
        do {
            length--;
            if (length < 0) {
                return;
            }
            byte[] bArr = this.ivfTYNl;
            b10 = (byte) (bArr[length] + 1);
            bArr[length] = b10;
        } while (b10 == 0);
    }

    public static HicDZW yxejkub(org.bouncycastle.crypto.N1vNRFSd n1vNRFSd) {
        return new ItX6BnZf(n1vNRFSd);
    }

    public final void dUI84(long j10) {
        int i10 = 5;
        if (j10 >= 0) {
            long j11 = (((long) this.dUI84) + j10) / ((long) this.eLbhX59K);
            long j12 = j11;
            if (j11 > 255) {
                while (i10 >= 1) {
                    long j13 = 1 << (i10 * 8);
                    while (j12 >= j13) {
                        uYRSwDm(i10);
                        j12 -= j13;
                    }
                    i10--;
                }
            }
            uTIfLNK0((int) j12);
            this.dUI84 = (int) ((j10 + ((long) this.dUI84)) - (((long) this.eLbhX59K) * j11));
            return;
        }
        long j14 = ((-j10) - ((long) this.dUI84)) / ((long) this.eLbhX59K);
        long j15 = j14;
        if (j14 > 255) {
            while (i10 >= 1) {
                long j16 = 1 << (i10 * 8);
                while (j15 > j16) {
                    qLLw0g(i10);
                    j15 -= j16;
                }
                i10--;
            }
        }
        for (long j17 = 0; j17 != j15; j17++) {
            qLLw0g(0);
        }
        int i11 = (int) (((long) this.dUI84) + j10 + (((long) this.eLbhX59K) * j14));
        if (i11 >= 0) {
            this.dUI84 = 0;
        } else {
            qLLw0g(0);
            this.dUI84 = this.eLbhX59K + i11;
        }
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eLbhX59K(byte[] bArr, int i10, byte[] bArr2, int i11) {
        ItX6BnZf itX6BnZf;
        if (this.dUI84 != 0) {
            itX6BnZf = this;
            itX6BnZf.processBytes(bArr, i10, this.eLbhX59K, bArr2, i11);
        } else {
            itX6BnZf = this;
            int i12 = itX6BnZf.eLbhX59K;
            if (i10 + i12 > bArr.length) {
                throw new org.bouncycastle.crypto.AXWzg4r("input buffer too small");
            }
            if (i11 + i12 > bArr2.length) {
                throw new AfGFIA("output buffer too short");
            }
            itX6BnZf.aXYSYCVY.eLbhX59K(itX6BnZf.ivfTYNl, 0, itX6BnZf.osx7Pl0E, 0);
            for (int i13 = 0; i13 < itX6BnZf.eLbhX59K; i13++) {
                bArr2[i11 + i13] = (byte) (bArr[i10 + i13] ^ itX6BnZf.osx7Pl0E[i13]);
            }
            q1ORKN();
        }
        return itX6BnZf.eLbhX59K;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eszJ2B0a() {
        return this.aXYSYCVY.eszJ2B0a();
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public String getAlgorithmName() {
        return this.aXYSYCVY.getAlgorithmName() + "/SIC";
    }

    @Override // org.bouncycastle.crypto.YcaGN
    public long getPosition() {
        byte[] bArr = this.ivfTYNl;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        int i10 = length - 1;
        while (i10 >= 1) {
            byte[] bArr3 = this.zDWsfFRp;
            int i11 = i10 < bArr3.length ? (bArr2[i10] & UByte.MAX_VALUE) - (bArr3[i10] & UByte.MAX_VALUE) : bArr2[i10] & UByte.MAX_VALUE;
            if (i11 < 0) {
                int i12 = i10 - 1;
                bArr2[i12] = (byte) (bArr2[i12] - 1);
                i11 += 256;
            }
            bArr2[i10] = (byte) i11;
            i10--;
        }
        return (wt.SFMiYa.eLbhX59K(bArr2, length - 8) * ((long) this.eLbhX59K)) + ((long) this.dUI84);
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        if (!(jqavh instanceof Db8eU7XV)) {
            throw new IllegalArgumentException("CTR/SIC mode requires ParametersWithIV");
        }
        Db8eU7XV db8eU7XV = (Db8eU7XV) jqavh;
        byte[] bArrOZ7qYn = wt.MY3jR.oZ7qYn(db8eU7XV.eszJ2B0a());
        this.zDWsfFRp = bArrOZ7qYn;
        int i10 = this.eLbhX59K;
        if (i10 < bArrOZ7qYn.length) {
            throw new IllegalArgumentException("CTR/SIC mode requires IV no greater than: " + this.eLbhX59K + " bytes.");
        }
        int i11 = 8 > i10 / 2 ? i10 / 2 : 8;
        if (i10 - bArrOZ7qYn.length <= i11) {
            if (db8eU7XV.aXYSYCVY() != null) {
                this.aXYSYCVY.init(true, db8eU7XV.aXYSYCVY());
            }
            reset();
        } else {
            throw new IllegalArgumentException("CTR/SIC mode requires IV of at least: " + (this.eLbhX59K - i11) + " bytes.");
        }
    }

    @Override // org.bouncycastle.crypto.CWlPQz9u
    public byte osx7Pl0E(byte b10) {
        int i10 = this.dUI84;
        if (i10 == 0) {
            zPJpxWz();
            this.aXYSYCVY.eLbhX59K(this.ivfTYNl, 0, this.osx7Pl0E, 0);
            byte[] bArr = this.osx7Pl0E;
            int i11 = this.dUI84;
            this.dUI84 = i11 + 1;
            return (byte) (b10 ^ bArr[i11]);
        }
        byte[] bArr2 = this.osx7Pl0E;
        int i12 = i10 + 1;
        this.dUI84 = i12;
        byte b11 = (byte) (b10 ^ bArr2[i10]);
        if (i12 == this.ivfTYNl.length) {
            this.dUI84 = 0;
            q1ORKN();
        }
        return b11;
    }

    @Override // org.bouncycastle.crypto.CWlPQz9u, org.bouncycastle.crypto.BgOcqi
    public int processBytes(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        byte b10;
        if (i10 + i11 > bArr.length) {
            throw new org.bouncycastle.crypto.AXWzg4r("input buffer too small");
        }
        if (i12 + i11 > bArr2.length) {
            throw new AfGFIA("output buffer too short");
        }
        for (int i13 = 0; i13 < i11; i13++) {
            int i14 = this.dUI84;
            if (i14 == 0) {
                zPJpxWz();
                this.aXYSYCVY.eLbhX59K(this.ivfTYNl, 0, this.osx7Pl0E, 0);
                byte b11 = bArr[i10 + i13];
                byte[] bArr3 = this.osx7Pl0E;
                int i15 = this.dUI84;
                this.dUI84 = i15 + 1;
                b10 = (byte) (b11 ^ bArr3[i15]);
            } else {
                byte b12 = bArr[i10 + i13];
                byte[] bArr4 = this.osx7Pl0E;
                int i16 = i14 + 1;
                this.dUI84 = i16;
                b10 = (byte) (bArr4[i14] ^ b12);
                if (i16 == this.ivfTYNl.length) {
                    this.dUI84 = 0;
                    q1ORKN();
                }
            }
            bArr2[i12 + i13] = b10;
        }
        return i11;
    }

    public final void q1ORKN() {
        byte b10;
        int length = this.ivfTYNl.length;
        do {
            length--;
            if (length < 0) {
                return;
            }
            byte[] bArr = this.ivfTYNl;
            b10 = (byte) (bArr[length] + 1);
            bArr[length] = b10;
        } while (b10 == 0);
    }

    public final void qLLw0g(int i10) {
        byte b10;
        int length = this.ivfTYNl.length - i10;
        do {
            length--;
            if (length < 0) {
                return;
            }
            byte[] bArr = this.ivfTYNl;
            b10 = (byte) (bArr[length] - 1);
            bArr[length] = b10;
        } while (b10 == -1);
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void reset() {
        wt.MY3jR.mK94T(this.ivfTYNl, (byte) 0);
        byte[] bArr = this.zDWsfFRp;
        System.arraycopy(bArr, 0, this.ivfTYNl, 0, bArr.length);
        this.aXYSYCVY.reset();
        this.dUI84 = 0;
    }

    @Override // org.bouncycastle.crypto.YcaGN
    public long rjljd6i(long j10) {
        reset();
        return skip(j10);
    }

    @Override // org.bouncycastle.crypto.YcaGN
    public long skip(long j10) {
        dUI84(j10);
        oZ7qYn();
        this.aXYSYCVY.eLbhX59K(this.ivfTYNl, 0, this.osx7Pl0E, 0);
        return j10;
    }

    public final void uTIfLNK0(int i10) {
        byte[] bArr = this.ivfTYNl;
        byte b10 = bArr[bArr.length - 1];
        int length = bArr.length - 1;
        bArr[length] = (byte) (bArr[length] + i10);
        if (b10 == 0 || bArr[bArr.length - 1] >= b10) {
            return;
        }
        uYRSwDm(1);
    }

    public final void zPJpxWz() {
        byte[] bArr = this.zDWsfFRp;
        if (bArr.length < this.eLbhX59K && this.ivfTYNl[bArr.length - 1] != bArr[bArr.length - 1]) {
            throw new IllegalStateException("Counter in CTR/SIC mode out of range.");
        }
    }
}
