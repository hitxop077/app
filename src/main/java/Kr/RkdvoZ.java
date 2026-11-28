package Kr;

import Or.Db8eU7XV;
import Or.VX4rr;
import java.util.Vector;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;
import org.bouncycastle.crypto.AfGFIA;

/* JADX INFO: loaded from: classes5.dex */
public class RkdvoZ implements MY3jR {
    public org.bouncycastle.crypto.N1vNRFSd aXYSYCVY;
    public byte[] bsO5Vo;
    public byte[] dUI84;
    public boolean eLbhX59K;
    public org.bouncycastle.crypto.N1vNRFSd eszJ2B0a;
    public byte[] ivfTYNl;
    public byte[] jAM6dcNA;
    public long mTWLV;
    public byte[] n84TFkA9;
    public byte[] oZ7qYn;
    public Vector osx7Pl0E;
    public byte[] q1ORKN;
    public long rJCQt16;
    public byte[] rtsRj;
    public byte[] uTIfLNK0;
    public int uYRSwDm;
    public int yxejkub;
    public int zDWsfFRp;
    public byte[] rjljd6i = null;
    public byte[] zPJpxWz = new byte[24];
    public byte[] qLLw0g = new byte[16];
    public byte[] oyaOvpOs = new byte[16];

    public RkdvoZ(org.bouncycastle.crypto.N1vNRFSd n1vNRFSd, org.bouncycastle.crypto.N1vNRFSd n1vNRFSd2) {
        if (n1vNRFSd == null) {
            throw new IllegalArgumentException("'hashCipher' cannot be null");
        }
        if (n1vNRFSd.eszJ2B0a() != 16) {
            throw new IllegalArgumentException("'hashCipher' must have a block size of 16");
        }
        if (n1vNRFSd2 == null) {
            throw new IllegalArgumentException("'mainCipher' cannot be null");
        }
        if (n1vNRFSd2.eszJ2B0a() != 16) {
            throw new IllegalArgumentException("'mainCipher' must have a block size of 16");
        }
        if (!n1vNRFSd.getAlgorithmName().equals(n1vNRFSd2.getAlgorithmName())) {
            throw new IllegalArgumentException("'hashCipher' and 'mainCipher' must be the same algorithm");
        }
        this.eszJ2B0a = n1vNRFSd;
        this.aXYSYCVY = n1vNRFSd2;
    }

    public static void ivfTYNl(byte[] bArr, int i10) {
        bArr[i10] = ByteCompanionObject.MIN_VALUE;
        while (true) {
            i10++;
            if (i10 >= 16) {
                return;
            } else {
                bArr[i10] = 0;
            }
        }
    }

    public static int osx7Pl0E(long j10) {
        return wt.JQAVH.eszJ2B0a(j10);
    }

    public static int uTIfLNK0(byte[] bArr, byte[] bArr2) {
        int i10 = 16;
        int i11 = 0;
        while (true) {
            i10--;
            if (i10 < 0) {
                return i11;
            }
            int i12 = bArr[i10] & UByte.MAX_VALUE;
            bArr2[i10] = (byte) (i11 | (i12 << 1));
            i11 = (i12 >>> 7) & 1;
        }
    }

    public static void yxejkub(byte[] bArr, byte[] bArr2) {
        wt.RFQ3AA8.eLbhX59K(16, bArr2, bArr);
    }

    public static byte[] zDWsfFRp(byte[] bArr) {
        byte[] bArr2 = new byte[16];
        bArr2[15] = (byte) ((135 >>> ((1 - uTIfLNK0(bArr, bArr2)) << 3)) ^ bArr2[15]);
        return bArr2;
    }

    @Override // Kr.AAnYcst
    public void aXYSYCVY(byte[] bArr, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            byte[] bArr2 = this.q1ORKN;
            int i13 = this.uYRSwDm;
            bArr2[i13] = bArr[i10 + i12];
            int i14 = i13 + 1;
            this.uYRSwDm = i14;
            if (i14 == bArr2.length) {
                rjljd6i();
            }
        }
    }

    public void dUI84(byte[] bArr) {
        if (bArr != null) {
            wt.MY3jR.mK94T(bArr, (byte) 0);
        }
    }

    @Override // Kr.AAnYcst
    public int doFinal(byte[] bArr, int i10) throws org.bouncycastle.crypto.PGzD6265 {
        byte[] bArr2;
        if (this.eLbhX59K) {
            bArr2 = null;
        } else {
            int i11 = this.yxejkub;
            int i12 = this.zDWsfFRp;
            if (i11 < i12) {
                throw new org.bouncycastle.crypto.PGzD6265("data too short");
            }
            int i13 = i11 - i12;
            this.yxejkub = i13;
            bArr2 = new byte[i12];
            System.arraycopy(this.uTIfLNK0, i13, bArr2, 0, i12);
        }
        int i14 = this.uYRSwDm;
        if (i14 > 0) {
            ivfTYNl(this.q1ORKN, i14);
            uYRSwDm(this.dUI84);
        }
        int i15 = this.yxejkub;
        if (i15 > 0) {
            if (this.eLbhX59K) {
                ivfTYNl(this.uTIfLNK0, i15);
                yxejkub(this.n84TFkA9, this.uTIfLNK0);
            }
            yxejkub(this.oyaOvpOs, this.dUI84);
            byte[] bArr3 = new byte[16];
            this.eszJ2B0a.eLbhX59K(this.oyaOvpOs, 0, bArr3, 0);
            yxejkub(this.uTIfLNK0, bArr3);
            int length = bArr.length;
            int i16 = this.yxejkub;
            if (length < i10 + i16) {
                throw new AfGFIA("Output buffer too short");
            }
            System.arraycopy(this.uTIfLNK0, 0, bArr, i10, i16);
            if (!this.eLbhX59K) {
                ivfTYNl(this.uTIfLNK0, this.yxejkub);
                yxejkub(this.n84TFkA9, this.uTIfLNK0);
            }
        }
        yxejkub(this.n84TFkA9, this.oyaOvpOs);
        yxejkub(this.n84TFkA9, this.oZ7qYn);
        org.bouncycastle.crypto.N1vNRFSd n1vNRFSd = this.eszJ2B0a;
        byte[] bArr4 = this.n84TFkA9;
        n1vNRFSd.eLbhX59K(bArr4, 0, bArr4, 0);
        yxejkub(this.n84TFkA9, this.rtsRj);
        int i17 = this.zDWsfFRp;
        byte[] bArr5 = new byte[i17];
        this.bsO5Vo = bArr5;
        System.arraycopy(this.n84TFkA9, 0, bArr5, 0, i17);
        int i18 = this.yxejkub;
        if (this.eLbhX59K) {
            int length2 = bArr.length;
            int i19 = i10 + i18;
            int i20 = this.zDWsfFRp;
            if (length2 < i19 + i20) {
                throw new AfGFIA("Output buffer too short");
            }
            System.arraycopy(this.bsO5Vo, 0, bArr, i19, i20);
            i18 += this.zDWsfFRp;
        } else if (!wt.MY3jR.n84TFkA9(this.bsO5Vo, bArr2)) {
            throw new org.bouncycastle.crypto.PGzD6265("mac check in OCB failed");
        }
        q1ORKN(false);
        return i18;
    }

    @Override // Kr.AAnYcst
    public byte[] eszJ2B0a() {
        byte[] bArr = this.bsO5Vo;
        return bArr == null ? new byte[this.zDWsfFRp] : wt.MY3jR.oZ7qYn(bArr);
    }

    @Override // Kr.AAnYcst
    public String getAlgorithmName() {
        return this.aXYSYCVY.getAlgorithmName() + "/OCB";
    }

    @Override // Kr.AAnYcst
    public int getOutputSize(int i10) {
        int i11 = i10 + this.yxejkub;
        if (this.eLbhX59K) {
            return i11 + this.zDWsfFRp;
        }
        int i12 = this.zDWsfFRp;
        if (i11 < i12) {
            return 0;
        }
        return i11 - i12;
    }

    @Override // Kr.MY3jR
    public org.bouncycastle.crypto.N1vNRFSd getUnderlyingCipher() {
        return this.aXYSYCVY;
    }

    @Override // Kr.AAnYcst
    public int getUpdateOutputSize(int i10) {
        int i11 = i10 + this.yxejkub;
        if (!this.eLbhX59K) {
            int i12 = this.zDWsfFRp;
            if (i11 < i12) {
                return 0;
            }
            i11 -= i12;
        }
        return i11 - (i11 % 16);
    }

    @Override // Kr.AAnYcst
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        byte[] bArrEszJ2B0a;
        VX4rr vX4rrAXYSYCVY;
        boolean z11 = this.eLbhX59K;
        this.eLbhX59K = z10;
        this.bsO5Vo = null;
        if (jqavh instanceof Or.MY3jR) {
            Or.MY3jR mY3jR = (Or.MY3jR) jqavh;
            bArrEszJ2B0a = mY3jR.zDWsfFRp();
            this.ivfTYNl = mY3jR.eszJ2B0a();
            int iELbhX59K = mY3jR.eLbhX59K();
            if (iELbhX59K < 64 || iELbhX59K > 128 || iELbhX59K % 8 != 0) {
                throw new IllegalArgumentException("Invalid value for MAC size: " + iELbhX59K);
            }
            this.zDWsfFRp = iELbhX59K / 8;
            vX4rrAXYSYCVY = mY3jR.aXYSYCVY();
        } else {
            if (!(jqavh instanceof Db8eU7XV)) {
                throw new IllegalArgumentException("invalid parameters passed to OCB");
            }
            Db8eU7XV db8eU7XV = (Db8eU7XV) jqavh;
            bArrEszJ2B0a = db8eU7XV.eszJ2B0a();
            this.ivfTYNl = null;
            this.zDWsfFRp = 16;
            vX4rrAXYSYCVY = (VX4rr) db8eU7XV.aXYSYCVY();
        }
        this.q1ORKN = new byte[16];
        this.uTIfLNK0 = new byte[z10 ? 16 : this.zDWsfFRp + 16];
        if (bArrEszJ2B0a == null) {
            bArrEszJ2B0a = new byte[0];
        }
        if (bArrEszJ2B0a.length > 15) {
            throw new IllegalArgumentException("IV must be no more than 15 bytes");
        }
        if (vX4rrAXYSYCVY != null) {
            this.eszJ2B0a.init(true, vX4rrAXYSYCVY);
            this.aXYSYCVY.init(z10, vX4rrAXYSYCVY);
            this.rjljd6i = null;
        } else if (z11 != z10) {
            throw new IllegalArgumentException("cannot change encrypting state without providing key.");
        }
        byte[] bArr = new byte[16];
        this.dUI84 = bArr;
        this.eszJ2B0a.eLbhX59K(bArr, 0, bArr, 0);
        this.oZ7qYn = zDWsfFRp(this.dUI84);
        Vector vector = new Vector();
        this.osx7Pl0E = vector;
        vector.addElement(zDWsfFRp(this.oZ7qYn));
        int iQLLw0g = qLLw0g(bArrEszJ2B0a);
        int i10 = iQLLw0g % 8;
        int i11 = iQLLw0g / 8;
        if (i10 == 0) {
            System.arraycopy(this.zPJpxWz, i11, this.qLLw0g, 0, 16);
        } else {
            for (int i12 = 0; i12 < 16; i12++) {
                byte[] bArr2 = this.zPJpxWz;
                int i13 = bArr2[i11] & UByte.MAX_VALUE;
                i11++;
                this.qLLw0g[i12] = (byte) (((bArr2[i11] & UByte.MAX_VALUE) >>> (8 - i10)) | (i13 << i10));
            }
        }
        this.uYRSwDm = 0;
        this.yxejkub = 0;
        this.mTWLV = 0L;
        this.rJCQt16 = 0L;
        this.jAM6dcNA = new byte[16];
        this.rtsRj = new byte[16];
        System.arraycopy(this.qLLw0g, 0, this.oyaOvpOs, 0, 16);
        this.n84TFkA9 = new byte[16];
        byte[] bArr3 = this.ivfTYNl;
        if (bArr3 != null) {
            aXYSYCVY(bArr3, 0, bArr3.length);
        }
    }

    public byte[] oZ7qYn(int i10) {
        while (i10 >= this.osx7Pl0E.size()) {
            Vector vector = this.osx7Pl0E;
            vector.addElement(zDWsfFRp((byte[]) vector.lastElement()));
        }
        return (byte[]) this.osx7Pl0E.elementAt(i10);
    }

    @Override // Kr.AAnYcst
    public int processByte(byte b10, byte[] bArr, int i10) {
        byte[] bArr2 = this.uTIfLNK0;
        int i11 = this.yxejkub;
        bArr2[i11] = b10;
        int i12 = i11 + 1;
        this.yxejkub = i12;
        if (i12 != bArr2.length) {
            return 0;
        }
        zPJpxWz(bArr, i10);
        return 16;
    }

    @Override // Kr.AAnYcst
    public int processBytes(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        if (bArr.length < i10 + i11) {
            throw new org.bouncycastle.crypto.AXWzg4r("Input buffer too short");
        }
        int i13 = 0;
        for (int i14 = 0; i14 < i11; i14++) {
            byte[] bArr3 = this.uTIfLNK0;
            int i15 = this.yxejkub;
            bArr3[i15] = bArr[i10 + i14];
            int i16 = i15 + 1;
            this.yxejkub = i16;
            if (i16 == bArr3.length) {
                zPJpxWz(bArr2, i12 + i13);
                i13 += 16;
            }
        }
        return i13;
    }

    public void q1ORKN(boolean z10) {
        this.eszJ2B0a.reset();
        this.aXYSYCVY.reset();
        dUI84(this.q1ORKN);
        dUI84(this.uTIfLNK0);
        this.uYRSwDm = 0;
        this.yxejkub = 0;
        this.mTWLV = 0L;
        this.rJCQt16 = 0L;
        dUI84(this.jAM6dcNA);
        dUI84(this.rtsRj);
        System.arraycopy(this.qLLw0g, 0, this.oyaOvpOs, 0, 16);
        dUI84(this.n84TFkA9);
        if (z10) {
            this.bsO5Vo = null;
        }
        byte[] bArr = this.ivfTYNl;
        if (bArr != null) {
            aXYSYCVY(bArr, 0, bArr.length);
        }
    }

    public int qLLw0g(byte[] bArr) {
        byte[] bArr2 = new byte[16];
        int i10 = 0;
        System.arraycopy(bArr, 0, bArr2, 16 - bArr.length, bArr.length);
        bArr2[0] = (byte) (this.zDWsfFRp << 4);
        int length = 15 - bArr.length;
        bArr2[length] = (byte) (bArr2[length] | 1);
        byte b10 = bArr2[15];
        int i11 = b10 & 63;
        bArr2[15] = (byte) (b10 & 192);
        byte[] bArr3 = this.rjljd6i;
        if (bArr3 == null || !wt.MY3jR.eLbhX59K(bArr2, bArr3)) {
            byte[] bArr4 = new byte[16];
            this.rjljd6i = bArr2;
            this.eszJ2B0a.eLbhX59K(bArr2, 0, bArr4, 0);
            System.arraycopy(bArr4, 0, this.zPJpxWz, 0, 16);
            while (i10 < 8) {
                byte[] bArr5 = this.zPJpxWz;
                int i12 = i10 + 16;
                byte b11 = bArr4[i10];
                i10++;
                bArr5[i12] = (byte) (b11 ^ bArr4[i10]);
            }
        }
        return i11;
    }

    public void rjljd6i() {
        long j10 = this.mTWLV + 1;
        this.mTWLV = j10;
        uYRSwDm(oZ7qYn(osx7Pl0E(j10)));
        this.uYRSwDm = 0;
    }

    public void uYRSwDm(byte[] bArr) {
        yxejkub(this.jAM6dcNA, bArr);
        yxejkub(this.q1ORKN, this.jAM6dcNA);
        org.bouncycastle.crypto.N1vNRFSd n1vNRFSd = this.eszJ2B0a;
        byte[] bArr2 = this.q1ORKN;
        n1vNRFSd.eLbhX59K(bArr2, 0, bArr2, 0);
        yxejkub(this.rtsRj, this.q1ORKN);
    }

    public void zPJpxWz(byte[] bArr, int i10) {
        if (bArr.length < i10 + 16) {
            throw new AfGFIA("Output buffer too short");
        }
        if (this.eLbhX59K) {
            yxejkub(this.n84TFkA9, this.uTIfLNK0);
            this.yxejkub = 0;
        }
        byte[] bArr2 = this.oyaOvpOs;
        long j10 = this.rJCQt16 + 1;
        this.rJCQt16 = j10;
        yxejkub(bArr2, oZ7qYn(osx7Pl0E(j10)));
        yxejkub(this.uTIfLNK0, this.oyaOvpOs);
        org.bouncycastle.crypto.N1vNRFSd n1vNRFSd = this.aXYSYCVY;
        byte[] bArr3 = this.uTIfLNK0;
        n1vNRFSd.eLbhX59K(bArr3, 0, bArr3, 0);
        yxejkub(this.uTIfLNK0, this.oyaOvpOs);
        System.arraycopy(this.uTIfLNK0, 0, bArr, i10, 16);
        if (this.eLbhX59K) {
            return;
        }
        yxejkub(this.n84TFkA9, this.uTIfLNK0);
        byte[] bArr4 = this.uTIfLNK0;
        System.arraycopy(bArr4, 16, bArr4, 0, this.zDWsfFRp);
        this.yxejkub = this.zDWsfFRp;
    }
}
