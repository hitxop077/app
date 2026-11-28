package Kr;

import Or.Db8eU7XV;
import Or.VX4rr;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import org.bouncycastle.crypto.AfGFIA;

/* JADX INFO: loaded from: classes5.dex */
public class LksRT6 implements Kr.MY3jR {
    public org.bouncycastle.crypto.W7Cnq5 aXYSYCVY;
    public byte[] dUI84;
    public org.bouncycastle.crypto.N1vNRFSd eszJ2B0a;
    public byte[] ivfTYNl;
    public Mr.MY3jR oZ7qYn;
    public byte[] osx7Pl0E;
    public long[] rjljd6i;
    public boolean zDWsfFRp;
    public final int zPJpxWz;
    public MY3jR qLLw0g = new MY3jR();
    public MY3jR q1ORKN = new MY3jR();
    public int eLbhX59K = -1;

    public static class MY3jR extends ByteArrayOutputStream {
        public byte[] eszJ2B0a() {
            return ((ByteArrayOutputStream) this).buf;
        }
    }

    public LksRT6(org.bouncycastle.crypto.N1vNRFSd n1vNRFSd) {
        this.eszJ2B0a = n1vNRFSd;
        this.aXYSYCVY = new org.bouncycastle.crypto.W7Cnq5(new H8UuVVi(n1vNRFSd));
        int iEszJ2B0a = this.eszJ2B0a.eszJ2B0a();
        this.zPJpxWz = iEszJ2B0a;
        this.ivfTYNl = new byte[iEszJ2B0a];
        this.dUI84 = new byte[iEszJ2B0a];
        this.oZ7qYn = ivfTYNl(iEszJ2B0a);
        this.rjljd6i = new long[iEszJ2B0a >>> 3];
        this.osx7Pl0E = null;
    }

    public static void dUI84(long[] jArr, byte[] bArr, int i10) {
        for (int i11 = 0; i11 < jArr.length; i11++) {
            jArr[i11] = jArr[i11] ^ wt.SFMiYa.rJCQt16(bArr, i10);
            i10 += 8;
        }
    }

    public static Mr.MY3jR ivfTYNl(int i10) {
        if (i10 == 16) {
            return new Mr.XbU7b();
        }
        if (i10 == 32) {
            return new Mr.W7Cnq5();
        }
        if (i10 == 64) {
            return new Mr.N1vNRFSd();
        }
        throw new IllegalArgumentException("Only 128, 256, and 512 -bit block sizes supported");
    }

    @Override // Kr.AAnYcst
    public void aXYSYCVY(byte[] bArr, int i10, int i11) throws IOException {
        this.qLLw0g.write(bArr, i10, i11);
    }

    @Override // Kr.AAnYcst
    public int doFinal(byte[] bArr, int i10) throws IOException, org.bouncycastle.crypto.PGzD6265 {
        int i11;
        int iEszJ2B0a;
        int size = this.q1ORKN.size();
        if (!this.zDWsfFRp && size < this.eLbhX59K) {
            throw new org.bouncycastle.crypto.PGzD6265("data too short");
        }
        byte[] bArr2 = new byte[this.zPJpxWz];
        this.eszJ2B0a.eLbhX59K(bArr2, 0, bArr2, 0);
        long[] jArr = new long[this.zPJpxWz >>> 3];
        wt.SFMiYa.jAM6dcNA(bArr2, 0, jArr);
        this.oZ7qYn.eszJ2B0a(jArr);
        wt.MY3jR.mK94T(bArr2, (byte) 0);
        wt.MY3jR.jdF33N(jArr, 0L);
        int size2 = this.qLLw0g.size();
        if (size2 > 0) {
            osx7Pl0E(this.qLLw0g.eszJ2B0a(), 0, size2);
        }
        if (!this.zDWsfFRp) {
            i11 = size;
            int i12 = i11 - this.eLbhX59K;
            if (bArr.length - i10 < i12) {
                throw new AfGFIA("Output buffer too short");
            }
            zDWsfFRp(this.q1ORKN.eszJ2B0a(), 0, i12, size2);
            int iOZ7qYn = this.aXYSYCVY.oZ7qYn(this.q1ORKN.eszJ2B0a(), 0, i12, bArr, i10);
            iEszJ2B0a = iOZ7qYn + this.aXYSYCVY.eszJ2B0a(bArr, i10 + iOZ7qYn);
        } else {
            if ((bArr.length - i10) - this.eLbhX59K < size) {
                throw new AfGFIA("Output buffer too short");
            }
            int iOZ7qYn2 = this.aXYSYCVY.oZ7qYn(this.q1ORKN.eszJ2B0a(), 0, size, bArr, i10);
            i11 = size;
            iEszJ2B0a = iOZ7qYn2 + this.aXYSYCVY.eszJ2B0a(bArr, i10 + iOZ7qYn2);
            zDWsfFRp(bArr, i10, i11, size2);
        }
        byte[] bArr3 = this.osx7Pl0E;
        if (bArr3 == null) {
            throw new IllegalStateException("mac is not calculated");
        }
        if (this.zDWsfFRp) {
            System.arraycopy(bArr3, 0, bArr, i10 + iEszJ2B0a, this.eLbhX59K);
            reset();
            return iEszJ2B0a + this.eLbhX59K;
        }
        byte[] bArr4 = new byte[this.eLbhX59K];
        byte[] bArrEszJ2B0a = this.q1ORKN.eszJ2B0a();
        int i13 = this.eLbhX59K;
        System.arraycopy(bArrEszJ2B0a, i11 - i13, bArr4, 0, i13);
        int i14 = this.eLbhX59K;
        byte[] bArr5 = new byte[i14];
        System.arraycopy(this.osx7Pl0E, 0, bArr5, 0, i14);
        if (!wt.MY3jR.n84TFkA9(bArr4, bArr5)) {
            throw new org.bouncycastle.crypto.PGzD6265("mac verification failed");
        }
        reset();
        return iEszJ2B0a;
    }

    @Override // Kr.AAnYcst
    public void eLbhX59K(byte b10) throws IOException {
        this.qLLw0g.write(b10);
    }

    @Override // Kr.AAnYcst
    public byte[] eszJ2B0a() {
        int i10 = this.eLbhX59K;
        byte[] bArr = new byte[i10];
        System.arraycopy(this.osx7Pl0E, 0, bArr, 0, i10);
        return bArr;
    }

    @Override // Kr.AAnYcst
    public String getAlgorithmName() {
        return this.eszJ2B0a.getAlgorithmName() + "/KGCM";
    }

    @Override // Kr.AAnYcst
    public int getOutputSize(int i10) {
        int size = i10 + this.q1ORKN.size();
        if (this.zDWsfFRp) {
            return size + this.eLbhX59K;
        }
        int i11 = this.eLbhX59K;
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
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) throws IOException {
        VX4rr vX4rrAXYSYCVY;
        this.zDWsfFRp = z10;
        if (jqavh instanceof Or.MY3jR) {
            Or.MY3jR mY3jR = (Or.MY3jR) jqavh;
            byte[] bArrZDWsfFRp = mY3jR.zDWsfFRp();
            byte[] bArr = this.dUI84;
            int length = bArr.length - bArrZDWsfFRp.length;
            wt.MY3jR.mK94T(bArr, (byte) 0);
            System.arraycopy(bArrZDWsfFRp, 0, this.dUI84, length, bArrZDWsfFRp.length);
            this.ivfTYNl = mY3jR.eszJ2B0a();
            int iELbhX59K = mY3jR.eLbhX59K();
            if (iELbhX59K < 64 || iELbhX59K > (this.zPJpxWz << 3) || (iELbhX59K & 7) != 0) {
                throw new IllegalArgumentException("Invalid value for MAC size: " + iELbhX59K);
            }
            this.eLbhX59K = iELbhX59K >>> 3;
            vX4rrAXYSYCVY = mY3jR.aXYSYCVY();
            byte[] bArr2 = this.ivfTYNl;
            if (bArr2 != null) {
                aXYSYCVY(bArr2, 0, bArr2.length);
            }
        } else {
            if (!(jqavh instanceof Db8eU7XV)) {
                throw new IllegalArgumentException("Invalid parameter passed");
            }
            Db8eU7XV db8eU7XV = (Db8eU7XV) jqavh;
            byte[] bArrEszJ2B0a = db8eU7XV.eszJ2B0a();
            byte[] bArr3 = this.dUI84;
            int length2 = bArr3.length - bArrEszJ2B0a.length;
            wt.MY3jR.mK94T(bArr3, (byte) 0);
            System.arraycopy(bArrEszJ2B0a, 0, this.dUI84, length2, bArrEszJ2B0a.length);
            this.ivfTYNl = null;
            this.eLbhX59K = this.zPJpxWz;
            vX4rrAXYSYCVY = (VX4rr) db8eU7XV.aXYSYCVY();
        }
        this.osx7Pl0E = new byte[this.zPJpxWz];
        this.aXYSYCVY.osx7Pl0E(true, new Db8eU7XV(vX4rrAXYSYCVY, this.dUI84));
        this.eszJ2B0a.init(true, vX4rrAXYSYCVY);
    }

    public final void osx7Pl0E(byte[] bArr, int i10, int i11) {
        int i12 = i11 + i10;
        while (i10 < i12) {
            dUI84(this.rjljd6i, bArr, i10);
            this.oZ7qYn.aXYSYCVY(this.rjljd6i);
            i10 += this.zPJpxWz;
        }
    }

    @Override // Kr.AAnYcst
    public int processByte(byte b10, byte[] bArr, int i10) throws IOException {
        this.q1ORKN.write(b10);
        return 0;
    }

    @Override // Kr.AAnYcst
    public int processBytes(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws IOException {
        if (bArr.length < i10 + i11) {
            throw new org.bouncycastle.crypto.AXWzg4r("input buffer too short");
        }
        this.q1ORKN.write(bArr, i10, i11);
        return 0;
    }

    @Override // Kr.AAnYcst
    public void reset() throws IOException {
        wt.MY3jR.jdF33N(this.rjljd6i, 0L);
        this.eszJ2B0a.reset();
        this.q1ORKN.reset();
        this.qLLw0g.reset();
        byte[] bArr = this.ivfTYNl;
        if (bArr != null) {
            aXYSYCVY(bArr, 0, bArr.length);
        }
    }

    public final void zDWsfFRp(byte[] bArr, int i10, int i11, int i12) {
        int i13 = i10 + i11;
        while (i10 < i13) {
            dUI84(this.rjljd6i, bArr, i10);
            this.oZ7qYn.aXYSYCVY(this.rjljd6i);
            i10 += this.zPJpxWz;
        }
        long[] jArr = this.rjljd6i;
        jArr[0] = ((((long) i12) & 4294967295L) << 3) ^ jArr[0];
        int i14 = this.zPJpxWz >>> 4;
        jArr[i14] = jArr[i14] ^ ((4294967295L & ((long) i11)) << 3);
        byte[] bArrNyeBEo = wt.SFMiYa.nyeBEo(jArr);
        this.osx7Pl0E = bArrNyeBEo;
        this.eszJ2B0a.eLbhX59K(bArrNyeBEo, 0, bArrNyeBEo, 0);
    }
}
