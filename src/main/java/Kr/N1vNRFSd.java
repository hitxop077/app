package Kr;

import Or.Db8eU7XV;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import org.bouncycastle.crypto.AfGFIA;

/* JADX INFO: loaded from: classes5.dex */
public class N1vNRFSd implements XbU7b {
    public int aXYSYCVY;
    public org.bouncycastle.crypto.JQAVH dUI84;
    public boolean eLbhX59K;
    public org.bouncycastle.crypto.N1vNRFSd eszJ2B0a;
    public byte[] ivfTYNl;
    public byte[] oZ7qYn;
    public int osx7Pl0E;
    public byte[] zDWsfFRp;
    public MY3jR rjljd6i = new MY3jR();
    public MY3jR zPJpxWz = new MY3jR();

    public static class MY3jR extends ByteArrayOutputStream {
        public byte[] eszJ2B0a() {
            return ((ByteArrayOutputStream) this).buf;
        }
    }

    public N1vNRFSd(org.bouncycastle.crypto.N1vNRFSd n1vNRFSd) {
        this.eszJ2B0a = n1vNRFSd;
        int iEszJ2B0a = n1vNRFSd.eszJ2B0a();
        this.aXYSYCVY = iEszJ2B0a;
        this.oZ7qYn = new byte[iEszJ2B0a];
        if (iEszJ2B0a != 16) {
            throw new IllegalArgumentException("cipher required with a block size of 16.");
        }
    }

    public static XbU7b oZ7qYn(org.bouncycastle.crypto.N1vNRFSd n1vNRFSd) {
        return new N1vNRFSd(n1vNRFSd);
    }

    @Override // Kr.AAnYcst
    public void aXYSYCVY(byte[] bArr, int i10, int i11) throws IOException {
        this.rjljd6i.write(bArr, i10, i11);
    }

    public final boolean dUI84() {
        return ivfTYNl() > 0;
    }

    @Override // Kr.AAnYcst
    public int doFinal(byte[] bArr, int i10) throws org.bouncycastle.crypto.PGzD6265 {
        int iRjljd6i = rjljd6i(this.zPJpxWz.eszJ2B0a(), 0, this.zPJpxWz.size(), bArr, i10);
        reset();
        return iRjljd6i;
    }

    @Override // Kr.AAnYcst
    public void eLbhX59K(byte b10) throws IOException {
        this.rjljd6i.write(b10);
    }

    @Override // Kr.AAnYcst
    public byte[] eszJ2B0a() {
        int i10 = this.osx7Pl0E;
        byte[] bArr = new byte[i10];
        System.arraycopy(this.oZ7qYn, 0, bArr, 0, i10);
        return bArr;
    }

    @Override // Kr.AAnYcst
    public String getAlgorithmName() {
        return this.eszJ2B0a.getAlgorithmName() + "/CCM";
    }

    @Override // Kr.AAnYcst
    public int getOutputSize(int i10) {
        int size = i10 + this.zPJpxWz.size();
        if (this.eLbhX59K) {
            return size + this.osx7Pl0E;
        }
        int i11 = this.osx7Pl0E;
        if (size < i11) {
            return 0;
        }
        return size - i11;
    }

    @Override // Kr.MY3jR
    public org.bouncycastle.crypto.N1vNRFSd getUnderlyingCipher() {
        return this.eszJ2B0a;
    }

    @Override // Kr.AAnYcst
    public int getUpdateOutputSize(int i10) {
        return 0;
    }

    @Override // Kr.AAnYcst
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        org.bouncycastle.crypto.JQAVH jqavhAXYSYCVY;
        this.eLbhX59K = z10;
        if (jqavh instanceof Or.MY3jR) {
            Or.MY3jR mY3jR = (Or.MY3jR) jqavh;
            this.zDWsfFRp = mY3jR.zDWsfFRp();
            this.ivfTYNl = mY3jR.eszJ2B0a();
            this.osx7Pl0E = osx7Pl0E(z10, mY3jR.eLbhX59K());
            jqavhAXYSYCVY = mY3jR.aXYSYCVY();
        } else {
            if (!(jqavh instanceof Db8eU7XV)) {
                throw new IllegalArgumentException("invalid parameters passed to CCM: " + jqavh.getClass().getName());
            }
            Db8eU7XV db8eU7XV = (Db8eU7XV) jqavh;
            this.zDWsfFRp = db8eU7XV.eszJ2B0a();
            this.ivfTYNl = null;
            this.osx7Pl0E = osx7Pl0E(z10, 64);
            jqavhAXYSYCVY = db8eU7XV.aXYSYCVY();
        }
        if (jqavhAXYSYCVY != null) {
            this.dUI84 = jqavhAXYSYCVY;
        }
        byte[] bArr = this.zDWsfFRp;
        if (bArr == null || bArr.length < 7 || bArr.length > 13) {
            throw new IllegalArgumentException("nonce must have length from 7 to 13 octets");
        }
        reset();
    }

    public final int ivfTYNl() {
        int size = this.rjljd6i.size();
        byte[] bArr = this.ivfTYNl;
        return size + (bArr == null ? 0 : bArr.length);
    }

    public final int osx7Pl0E(boolean z10, int i10) {
        if (!z10 || (i10 >= 32 && i10 <= 128 && (i10 & 15) == 0)) {
            return i10 >>> 3;
        }
        throw new IllegalArgumentException("tag length in octets must be one of {4,6,8,10,12,14,16}");
    }

    @Override // Kr.AAnYcst
    public int processByte(byte b10, byte[] bArr, int i10) throws IOException {
        this.zPJpxWz.write(b10);
        return 0;
    }

    @Override // Kr.AAnYcst
    public int processBytes(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws IOException {
        if (bArr.length < i10 + i11) {
            throw new org.bouncycastle.crypto.AXWzg4r("Input buffer too short");
        }
        this.zPJpxWz.write(bArr, i10, i11);
        return 0;
    }

    @Override // Kr.AAnYcst
    public void reset() {
        this.eszJ2B0a.reset();
        this.rjljd6i.reset();
        this.zPJpxWz.reset();
    }

    public int rjljd6i(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws org.bouncycastle.crypto.PGzD6265 {
        int i13;
        if (this.dUI84 == null) {
            throw new IllegalStateException("CCM cipher unitialized.");
        }
        byte[] bArr3 = this.zDWsfFRp;
        int length = bArr3.length;
        int i14 = 15 - length;
        if (i14 < 4) {
            if (i11 - (!this.eLbhX59K ? 16 : 0) >= (1 << (i14 * 8))) {
                throw new IllegalStateException("CCM packet too large for choice of q");
            }
        }
        byte[] bArr4 = new byte[this.aXYSYCVY];
        bArr4[0] = (byte) ((14 - length) & 7);
        System.arraycopy(bArr3, 0, bArr4, 1, bArr3.length);
        HicDZW hicDZWYxejkub = ItX6BnZf.yxejkub(this.eszJ2B0a);
        hicDZWYxejkub.init(this.eLbhX59K, new Db8eU7XV(this.dUI84, bArr4));
        if (!this.eLbhX59K) {
            int i15 = this.osx7Pl0E;
            if (i11 < i15) {
                throw new org.bouncycastle.crypto.PGzD6265("data too short");
            }
            int i16 = i11 - i15;
            if (bArr2.length < i16 + i12) {
                throw new AfGFIA("Output buffer too short.");
            }
            int i17 = i10 + i16;
            System.arraycopy(bArr, i17, this.oZ7qYn, 0, i15);
            byte[] bArr5 = this.oZ7qYn;
            hicDZWYxejkub.eLbhX59K(bArr5, 0, bArr5, 0);
            int i18 = this.osx7Pl0E;
            while (true) {
                byte[] bArr6 = this.oZ7qYn;
                if (i18 == bArr6.length) {
                    break;
                }
                bArr6[i18] = 0;
                i18++;
            }
            int i19 = i10;
            int i20 = i12;
            while (true) {
                i13 = this.aXYSYCVY;
                if (i19 >= i17 - i13) {
                    break;
                }
                hicDZWYxejkub.eLbhX59K(bArr, i19, bArr2, i20);
                int i21 = this.aXYSYCVY;
                i20 += i21;
                i19 += i21;
            }
            byte[] bArr7 = new byte[i13];
            int i22 = i16 - (i19 - i10);
            System.arraycopy(bArr, i19, bArr7, 0, i22);
            hicDZWYxejkub.eLbhX59K(bArr7, 0, bArr7, 0);
            System.arraycopy(bArr7, 0, bArr2, i20, i22);
            byte[] bArr8 = new byte[this.aXYSYCVY];
            zDWsfFRp(bArr2, i12, i16, bArr8);
            if (wt.MY3jR.n84TFkA9(this.oZ7qYn, bArr8)) {
                return i16;
            }
            throw new org.bouncycastle.crypto.PGzD6265("mac check in CCM failed");
        }
        int i23 = this.osx7Pl0E + i11;
        if (bArr2.length < i23 + i12) {
            throw new AfGFIA("Output buffer too short.");
        }
        zDWsfFRp(bArr, i10, i11, this.oZ7qYn);
        byte[] bArr9 = new byte[this.aXYSYCVY];
        hicDZWYxejkub.eLbhX59K(this.oZ7qYn, 0, bArr9, 0);
        int i24 = i10;
        int i25 = i12;
        while (true) {
            int i26 = i10 + i11;
            int i27 = this.aXYSYCVY;
            if (i24 >= i26 - i27) {
                byte[] bArr10 = new byte[i27];
                int i28 = i26 - i24;
                System.arraycopy(bArr, i24, bArr10, 0, i28);
                hicDZWYxejkub.eLbhX59K(bArr10, 0, bArr10, 0);
                System.arraycopy(bArr10, 0, bArr2, i25, i28);
                System.arraycopy(bArr9, 0, bArr2, i12 + i11, this.osx7Pl0E);
                return i23;
            }
            hicDZWYxejkub.eLbhX59K(bArr, i24, bArr2, i25);
            int i29 = this.aXYSYCVY;
            i25 += i29;
            i24 += i29;
        }
    }

    public final int zDWsfFRp(byte[] bArr, int i10, int i11, byte[] bArr2) {
        Jr.MY3jR mY3jR = new Jr.MY3jR(this.eszJ2B0a, this.osx7Pl0E * 8);
        mY3jR.init(this.dUI84);
        byte[] bArr3 = new byte[16];
        if (dUI84()) {
            bArr3[0] = (byte) (bArr3[0] | 64);
        }
        int i12 = 2;
        byte macSize = (byte) (bArr3[0] | ((((mY3jR.getMacSize() - 2) / 2) & 7) << 3));
        bArr3[0] = macSize;
        byte[] bArr4 = this.zDWsfFRp;
        bArr3[0] = (byte) (macSize | ((14 - bArr4.length) & 7));
        System.arraycopy(bArr4, 0, bArr3, 1, bArr4.length);
        int i13 = i11;
        int i14 = 1;
        while (i13 > 0) {
            bArr3[16 - i14] = (byte) (i13 & 255);
            i13 >>>= 8;
            i14++;
        }
        mY3jR.update(bArr3, 0, 16);
        if (dUI84()) {
            int iIvfTYNl = ivfTYNl();
            if (iIvfTYNl < 65280) {
                mY3jR.update((byte) (iIvfTYNl >> 8));
                mY3jR.update((byte) iIvfTYNl);
            } else {
                mY3jR.update((byte) -1);
                mY3jR.update((byte) -2);
                mY3jR.update((byte) (iIvfTYNl >> 24));
                mY3jR.update((byte) (iIvfTYNl >> 16));
                mY3jR.update((byte) (iIvfTYNl >> 8));
                mY3jR.update((byte) iIvfTYNl);
                i12 = 6;
            }
            byte[] bArr5 = this.ivfTYNl;
            if (bArr5 != null) {
                mY3jR.update(bArr5, 0, bArr5.length);
            }
            if (this.rjljd6i.size() > 0) {
                mY3jR.update(this.rjljd6i.eszJ2B0a(), 0, this.rjljd6i.size());
            }
            int i15 = (i12 + iIvfTYNl) % 16;
            if (i15 != 0) {
                while (i15 != 16) {
                    mY3jR.update((byte) 0);
                    i15++;
                }
            }
        }
        mY3jR.update(bArr, i10, i11);
        return mY3jR.doFinal(bArr2, 0);
    }
}
