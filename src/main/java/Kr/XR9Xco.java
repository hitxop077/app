package Kr;

import Or.Db8eU7XV;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import org.bouncycastle.crypto.AfGFIA;

/* JADX INFO: loaded from: classes5.dex */
public class XR9Xco implements Kr.MY3jR {
    public int aXYSYCVY;
    public byte[] dUI84;
    public boolean eLbhX59K;
    public org.bouncycastle.crypto.N1vNRFSd eszJ2B0a;
    public byte[] ivfTYNl;
    public byte[] oZ7qYn;
    public byte[] osx7Pl0E;
    public MY3jR q1ORKN;
    public byte[] qLLw0g;
    public byte[] rjljd6i;
    public MY3jR uTIfLNK0;
    public int uYRSwDm;
    public byte[] zDWsfFRp;
    public byte[] zPJpxWz;

    public static class MY3jR extends ByteArrayOutputStream {
        public byte[] eszJ2B0a() {
            return ((ByteArrayOutputStream) this).buf;
        }
    }

    public XR9Xco(org.bouncycastle.crypto.N1vNRFSd n1vNRFSd) {
        this(n1vNRFSd, 4);
    }

    @Override // Kr.AAnYcst
    public void aXYSYCVY(byte[] bArr, int i10, int i11) throws IOException {
        this.q1ORKN.write(bArr, i10, i11);
    }

    public final void dUI84(int i10, byte[] bArr, int i11) {
        bArr[i11 + 3] = (byte) (i10 >> 24);
        bArr[i11 + 2] = (byte) (i10 >> 16);
        bArr[i11 + 1] = (byte) (i10 >> 8);
        bArr[i11] = (byte) i10;
    }

    @Override // Kr.AAnYcst
    public int doFinal(byte[] bArr, int i10) throws IOException, org.bouncycastle.crypto.PGzD6265 {
        int iRjljd6i = rjljd6i(this.uTIfLNK0.eszJ2B0a(), 0, this.uTIfLNK0.size(), bArr, i10);
        reset();
        return iRjljd6i;
    }

    @Override // Kr.AAnYcst
    public byte[] eszJ2B0a() {
        return wt.MY3jR.oZ7qYn(this.ivfTYNl);
    }

    @Override // Kr.AAnYcst
    public String getAlgorithmName() {
        return this.eszJ2B0a.getAlgorithmName() + "/KCCM";
    }

    @Override // Kr.AAnYcst
    public int getOutputSize(int i10) {
        return i10 + this.aXYSYCVY;
    }

    @Override // Kr.MY3jR
    public org.bouncycastle.crypto.N1vNRFSd getUnderlyingCipher() {
        return this.eszJ2B0a;
    }

    @Override // Kr.AAnYcst
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) throws IOException {
        org.bouncycastle.crypto.JQAVH jqavhAXYSYCVY;
        if (jqavh instanceof Or.MY3jR) {
            Or.MY3jR mY3jR = (Or.MY3jR) jqavh;
            if (mY3jR.eLbhX59K() > 512 || mY3jR.eLbhX59K() < 64 || mY3jR.eLbhX59K() % 8 != 0) {
                throw new IllegalArgumentException("Invalid mac size specified");
            }
            this.dUI84 = mY3jR.zDWsfFRp();
            this.aXYSYCVY = mY3jR.eLbhX59K() / 8;
            this.zDWsfFRp = mY3jR.eszJ2B0a();
            jqavhAXYSYCVY = mY3jR.aXYSYCVY();
        } else {
            if (!(jqavh instanceof Db8eU7XV)) {
                throw new IllegalArgumentException("Invalid parameters specified");
            }
            Db8eU7XV db8eU7XV = (Db8eU7XV) jqavh;
            this.dUI84 = db8eU7XV.eszJ2B0a();
            this.aXYSYCVY = this.eszJ2B0a.eszJ2B0a();
            this.zDWsfFRp = null;
            jqavhAXYSYCVY = db8eU7XV.aXYSYCVY();
        }
        this.ivfTYNl = new byte[this.aXYSYCVY];
        this.eLbhX59K = z10;
        this.eszJ2B0a.init(true, jqavhAXYSYCVY);
        this.qLLw0g[0] = 1;
        byte[] bArr = this.zDWsfFRp;
        if (bArr != null) {
            aXYSYCVY(bArr, 0, bArr.length);
        }
    }

    public final void ivfTYNl(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        int i13 = 0;
        while (true) {
            byte[] bArr3 = this.qLLw0g;
            if (i13 >= bArr3.length) {
                break;
            }
            byte[] bArr4 = this.zPJpxWz;
            bArr4[i13] = (byte) (bArr4[i13] + bArr3[i13]);
            i13++;
        }
        this.eszJ2B0a.eLbhX59K(this.zPJpxWz, 0, this.rjljd6i, 0);
        for (int i14 = 0; i14 < this.eszJ2B0a.eszJ2B0a(); i14++) {
            bArr2[i12 + i14] = (byte) (this.rjljd6i[i14] ^ bArr[i10 + i14]);
        }
    }

    public final void oZ7qYn(byte[] bArr, int i10, int i11, int i12) {
        if (i11 - i10 < this.eszJ2B0a.eszJ2B0a()) {
            throw new IllegalArgumentException("authText buffer too short");
        }
        if (i11 % this.eszJ2B0a.eszJ2B0a() != 0) {
            throw new IllegalArgumentException("padding not supported");
        }
        byte[] bArr2 = this.dUI84;
        System.arraycopy(bArr2, 0, this.oZ7qYn, 0, (bArr2.length - this.uYRSwDm) - 1);
        dUI84(i12, this.rjljd6i, 0);
        System.arraycopy(this.rjljd6i, 0, this.oZ7qYn, (this.dUI84.length - this.uYRSwDm) - 1, 4);
        byte[] bArr3 = this.oZ7qYn;
        bArr3[bArr3.length - 1] = osx7Pl0E(true, this.aXYSYCVY);
        this.eszJ2B0a.eLbhX59K(this.oZ7qYn, 0, this.osx7Pl0E, 0);
        dUI84(i11, this.rjljd6i, 0);
        if (i11 <= this.eszJ2B0a.eszJ2B0a() - this.uYRSwDm) {
            for (int i13 = 0; i13 < i11; i13++) {
                byte[] bArr4 = this.rjljd6i;
                int i14 = this.uYRSwDm + i13;
                bArr4[i14] = (byte) (bArr4[i14] ^ bArr[i10 + i13]);
            }
            for (int i15 = 0; i15 < this.eszJ2B0a.eszJ2B0a(); i15++) {
                byte[] bArr5 = this.osx7Pl0E;
                bArr5[i15] = (byte) (bArr5[i15] ^ this.rjljd6i[i15]);
            }
            org.bouncycastle.crypto.N1vNRFSd n1vNRFSd = this.eszJ2B0a;
            byte[] bArr6 = this.osx7Pl0E;
            n1vNRFSd.eLbhX59K(bArr6, 0, bArr6, 0);
            return;
        }
        for (int i16 = 0; i16 < this.eszJ2B0a.eszJ2B0a(); i16++) {
            byte[] bArr7 = this.osx7Pl0E;
            bArr7[i16] = (byte) (bArr7[i16] ^ this.rjljd6i[i16]);
        }
        org.bouncycastle.crypto.N1vNRFSd n1vNRFSd2 = this.eszJ2B0a;
        byte[] bArr8 = this.osx7Pl0E;
        n1vNRFSd2.eLbhX59K(bArr8, 0, bArr8, 0);
        while (i11 != 0) {
            for (int i17 = 0; i17 < this.eszJ2B0a.eszJ2B0a(); i17++) {
                byte[] bArr9 = this.osx7Pl0E;
                bArr9[i17] = (byte) (bArr9[i17] ^ bArr[i17 + i10]);
            }
            org.bouncycastle.crypto.N1vNRFSd n1vNRFSd3 = this.eszJ2B0a;
            byte[] bArr10 = this.osx7Pl0E;
            n1vNRFSd3.eLbhX59K(bArr10, 0, bArr10, 0);
            i10 += this.eszJ2B0a.eszJ2B0a();
            i11 -= this.eszJ2B0a.eszJ2B0a();
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0048 A[LOOP:0: B:24:0x0041->B:26:0x0048, LOOP_END] */
    public final byte osx7Pl0E(boolean z10, int i10) {
        String str;
        String binaryString;
        StringBuffer stringBuffer = new StringBuffer();
        if (z10) {
            stringBuffer.append("1");
        } else {
            stringBuffer.append("0");
        }
        if (i10 == 8) {
            str = "010";
        } else if (i10 == 16) {
            str = "011";
        } else if (i10 == 32) {
            str = "100";
        } else {
            if (i10 != 48) {
                if (i10 == 64) {
                    str = "110";
                }
                binaryString = Integer.toBinaryString(this.uYRSwDm - 1);
                while (binaryString.length() < 4) {
                    binaryString = new StringBuffer(binaryString).insert(0, "0").toString();
                }
                stringBuffer.append(binaryString);
                return (byte) Integer.parseInt(stringBuffer.toString(), 2);
            }
            str = "101";
        }
        stringBuffer.append(str);
        binaryString = Integer.toBinaryString(this.uYRSwDm - 1);
        while (binaryString.length() < 4) {
            binaryString = new StringBuffer(binaryString).insert(0, "0").toString();
        }
        stringBuffer.append(binaryString);
        return (byte) Integer.parseInt(stringBuffer.toString(), 2);
    }

    @Override // Kr.AAnYcst
    public int processByte(byte b10, byte[] bArr, int i10) throws IOException {
        this.uTIfLNK0.write(b10);
        return 0;
    }

    @Override // Kr.AAnYcst
    public int processBytes(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws IOException {
        if (bArr.length < i10 + i11) {
            throw new org.bouncycastle.crypto.AXWzg4r("input buffer too short");
        }
        this.uTIfLNK0.write(bArr, i10, i11);
        return 0;
    }

    @Override // Kr.AAnYcst
    public void reset() throws IOException {
        wt.MY3jR.mK94T(this.oZ7qYn, (byte) 0);
        wt.MY3jR.mK94T(this.rjljd6i, (byte) 0);
        wt.MY3jR.mK94T(this.qLLw0g, (byte) 0);
        wt.MY3jR.mK94T(this.osx7Pl0E, (byte) 0);
        this.qLLw0g[0] = 1;
        this.uTIfLNK0.reset();
        this.q1ORKN.reset();
        byte[] bArr = this.zDWsfFRp;
        if (bArr != null) {
            aXYSYCVY(bArr, 0, bArr.length);
        }
    }

    public int rjljd6i(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws IOException, org.bouncycastle.crypto.PGzD6265 {
        int i13;
        if (bArr.length - i10 < i11) {
            throw new org.bouncycastle.crypto.AXWzg4r("input buffer too short");
        }
        if (bArr2.length - i12 < i11) {
            throw new AfGFIA("output buffer too short");
        }
        if (this.q1ORKN.size() > 0) {
            if (this.eLbhX59K) {
                oZ7qYn(this.q1ORKN.eszJ2B0a(), 0, this.q1ORKN.size(), this.uTIfLNK0.size());
            } else {
                oZ7qYn(this.q1ORKN.eszJ2B0a(), 0, this.q1ORKN.size(), this.uTIfLNK0.size() - this.aXYSYCVY);
            }
        }
        if (!this.eLbhX59K) {
            if ((i11 - this.aXYSYCVY) % this.eszJ2B0a.eszJ2B0a() != 0) {
                throw new org.bouncycastle.crypto.AXWzg4r("partial blocks not supported");
            }
            this.eszJ2B0a.eLbhX59K(this.dUI84, 0, this.zPJpxWz, 0);
            int iEszJ2B0a = i11 / this.eszJ2B0a.eszJ2B0a();
            int iEszJ2B0a2 = i10;
            int iEszJ2B0a3 = i12;
            for (int i14 = 0; i14 < iEszJ2B0a; i14++) {
                ivfTYNl(bArr, iEszJ2B0a2, i11, bArr2, iEszJ2B0a3);
                iEszJ2B0a2 += this.eszJ2B0a.eszJ2B0a();
                iEszJ2B0a3 += this.eszJ2B0a.eszJ2B0a();
            }
            if (i11 > iEszJ2B0a2) {
                int i15 = 0;
                while (true) {
                    byte[] bArr3 = this.qLLw0g;
                    if (i15 >= bArr3.length) {
                        break;
                    }
                    byte[] bArr4 = this.zPJpxWz;
                    bArr4[i15] = (byte) (bArr4[i15] + bArr3[i15]);
                    i15++;
                }
                this.eszJ2B0a.eLbhX59K(this.zPJpxWz, 0, this.rjljd6i, 0);
                int i16 = 0;
                while (true) {
                    i13 = this.aXYSYCVY;
                    if (i16 >= i13) {
                        break;
                    }
                    bArr2[iEszJ2B0a3 + i16] = (byte) (this.rjljd6i[i16] ^ bArr[iEszJ2B0a2 + i16]);
                    i16++;
                }
                iEszJ2B0a3 += i13;
            }
            int i17 = 0;
            while (true) {
                byte[] bArr5 = this.qLLw0g;
                if (i17 >= bArr5.length) {
                    break;
                }
                byte[] bArr6 = this.zPJpxWz;
                bArr6[i17] = (byte) (bArr6[i17] + bArr5[i17]);
                i17++;
            }
            this.eszJ2B0a.eLbhX59K(this.zPJpxWz, 0, this.rjljd6i, 0);
            int i18 = this.aXYSYCVY;
            System.arraycopy(bArr2, iEszJ2B0a3 - i18, this.rjljd6i, 0, i18);
            zDWsfFRp(bArr2, 0, iEszJ2B0a3 - this.aXYSYCVY);
            System.arraycopy(this.osx7Pl0E, 0, this.ivfTYNl, 0, this.aXYSYCVY);
            int i19 = this.aXYSYCVY;
            byte[] bArr7 = new byte[i19];
            System.arraycopy(this.rjljd6i, 0, bArr7, 0, i19);
            if (!wt.MY3jR.n84TFkA9(this.ivfTYNl, bArr7)) {
                throw new org.bouncycastle.crypto.PGzD6265("mac check failed");
            }
            reset();
            return i11 - this.aXYSYCVY;
        }
        if (i11 % this.eszJ2B0a.eszJ2B0a() != 0) {
            throw new org.bouncycastle.crypto.AXWzg4r("partial blocks not supported");
        }
        zDWsfFRp(bArr, i10, i11);
        this.eszJ2B0a.eLbhX59K(this.dUI84, 0, this.zPJpxWz, 0);
        int iEszJ2B0a4 = i10;
        int iEszJ2B0a5 = i11;
        int iEszJ2B0a6 = i12;
        while (iEszJ2B0a5 > 0) {
            ivfTYNl(bArr, iEszJ2B0a4, i11, bArr2, iEszJ2B0a6);
            iEszJ2B0a5 -= this.eszJ2B0a.eszJ2B0a();
            iEszJ2B0a4 += this.eszJ2B0a.eszJ2B0a();
            iEszJ2B0a6 += this.eszJ2B0a.eszJ2B0a();
        }
        int i20 = 0;
        while (true) {
            byte[] bArr8 = this.qLLw0g;
            if (i20 >= bArr8.length) {
                break;
            }
            byte[] bArr9 = this.zPJpxWz;
            bArr9[i20] = (byte) (bArr9[i20] + bArr8[i20]);
            i20++;
        }
        this.eszJ2B0a.eLbhX59K(this.zPJpxWz, 0, this.rjljd6i, 0);
        int i21 = 0;
        while (true) {
            int i22 = this.aXYSYCVY;
            if (i21 >= i22) {
                System.arraycopy(this.osx7Pl0E, 0, this.ivfTYNl, 0, i22);
                reset();
                return this.aXYSYCVY + i11;
            }
            bArr2[iEszJ2B0a6 + i21] = (byte) (this.rjljd6i[i21] ^ this.osx7Pl0E[i21]);
            i21++;
        }
    }

    public final void zDWsfFRp(byte[] bArr, int i10, int i11) {
        while (i11 > 0) {
            for (int i12 = 0; i12 < this.eszJ2B0a.eszJ2B0a(); i12++) {
                byte[] bArr2 = this.osx7Pl0E;
                bArr2[i12] = (byte) (bArr2[i12] ^ bArr[i10 + i12]);
            }
            org.bouncycastle.crypto.N1vNRFSd n1vNRFSd = this.eszJ2B0a;
            byte[] bArr3 = this.osx7Pl0E;
            n1vNRFSd.eLbhX59K(bArr3, 0, bArr3, 0);
            i11 -= this.eszJ2B0a.eszJ2B0a();
            i10 += this.eszJ2B0a.eszJ2B0a();
        }
    }

    public final void zPJpxWz(int i10) {
        if (i10 != 4 && i10 != 6 && i10 != 8) {
            throw new IllegalArgumentException("Nb = 4 is recommended by DSTU7624 but can be changed to only 6 or 8 in this implementation");
        }
        this.uYRSwDm = i10;
    }

    public XR9Xco(org.bouncycastle.crypto.N1vNRFSd n1vNRFSd, int i10) {
        this.q1ORKN = new MY3jR();
        this.uTIfLNK0 = new MY3jR();
        this.uYRSwDm = 4;
        this.eszJ2B0a = n1vNRFSd;
        this.aXYSYCVY = n1vNRFSd.eszJ2B0a();
        this.dUI84 = new byte[n1vNRFSd.eszJ2B0a()];
        this.zDWsfFRp = new byte[n1vNRFSd.eszJ2B0a()];
        this.ivfTYNl = new byte[n1vNRFSd.eszJ2B0a()];
        this.osx7Pl0E = new byte[n1vNRFSd.eszJ2B0a()];
        this.oZ7qYn = new byte[n1vNRFSd.eszJ2B0a()];
        this.rjljd6i = new byte[n1vNRFSd.eszJ2B0a()];
        this.zPJpxWz = new byte[n1vNRFSd.eszJ2B0a()];
        this.qLLw0g = new byte[n1vNRFSd.eszJ2B0a()];
        zPJpxWz(i10);
    }

    @Override // Kr.AAnYcst
    public int getUpdateOutputSize(int i10) {
        return i10;
    }
}
