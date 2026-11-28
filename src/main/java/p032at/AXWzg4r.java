package p032at;

import wt.N1vNRFSd;
import wt.SFMiYa;

/* JADX INFO: loaded from: classes5.dex */
public final class AXWzg4r extends Gyx10a implements N1vNRFSd {
    public final byte[] fdmP9GD;
    public final NUIvmoc gmzPK;
    public final byte[] xINpNt2d;
    public final int zYD7SXW6;

    public static class AAnYcst {
        public final NUIvmoc eszJ2B0a;
        public byte[] aXYSYCVY = null;
        public byte[] eLbhX59K = null;
        public byte[] zDWsfFRp = null;

        public AAnYcst(NUIvmoc nUIvmoc) {
            this.eszJ2B0a = nUIvmoc;
        }

        public AAnYcst dUI84(byte[] bArr) {
            this.eLbhX59K = IMpOqqn.eLbhX59K(bArr);
            return this;
        }

        public AXWzg4r ivfTYNl() {
            return new AXWzg4r(this);
        }

        public AAnYcst oZ7qYn(byte[] bArr) {
            this.aXYSYCVY = IMpOqqn.eLbhX59K(bArr);
            return this;
        }

        public AAnYcst osx7Pl0E(byte[] bArr) {
            this.zDWsfFRp = IMpOqqn.eLbhX59K(bArr);
            return this;
        }
    }

    public AXWzg4r(AAnYcst aAnYcst) {
        super(false, aAnYcst.eszJ2B0a.ivfTYNl());
        NUIvmoc nUIvmoc = aAnYcst.eszJ2B0a;
        this.gmzPK = nUIvmoc;
        if (nUIvmoc == null) {
            throw new NullPointerException("params == null");
        }
        int iOsx7Pl0E = nUIvmoc.osx7Pl0E();
        byte[] bArr = aAnYcst.zDWsfFRp;
        if (bArr != null) {
            if (bArr.length == iOsx7Pl0E + iOsx7Pl0E) {
                this.zYD7SXW6 = 0;
                this.xINpNt2d = IMpOqqn.dUI84(bArr, 0, iOsx7Pl0E);
                this.fdmP9GD = IMpOqqn.dUI84(bArr, iOsx7Pl0E, iOsx7Pl0E);
                return;
            } else {
                if (bArr.length != iOsx7Pl0E + 4 + iOsx7Pl0E) {
                    throw new IllegalArgumentException("public key has wrong size");
                }
                this.zYD7SXW6 = SFMiYa.eszJ2B0a(bArr, 0);
                this.xINpNt2d = IMpOqqn.dUI84(bArr, 4, iOsx7Pl0E);
                this.fdmP9GD = IMpOqqn.dUI84(bArr, 4 + iOsx7Pl0E, iOsx7Pl0E);
                return;
            }
        }
        if (nUIvmoc.zDWsfFRp() != null) {
            this.zYD7SXW6 = nUIvmoc.zDWsfFRp().eszJ2B0a();
        } else {
            this.zYD7SXW6 = 0;
        }
        byte[] bArr2 = aAnYcst.aXYSYCVY;
        if (bArr2 == null) {
            this.xINpNt2d = new byte[iOsx7Pl0E];
        } else {
            if (bArr2.length != iOsx7Pl0E) {
                throw new IllegalArgumentException("length of root must be equal to length of digest");
            }
            this.xINpNt2d = bArr2;
        }
        byte[] bArr3 = aAnYcst.eLbhX59K;
        if (bArr3 == null) {
            this.fdmP9GD = new byte[iOsx7Pl0E];
        } else {
            if (bArr3.length != iOsx7Pl0E) {
                throw new IllegalArgumentException("length of publicSeed must be equal to length of digest");
            }
            this.fdmP9GD = bArr3;
        }
    }

    public NUIvmoc eLbhX59K() {
        return this.gmzPK;
    }

    @Override // wt.N1vNRFSd
    public byte[] getEncoded() {
        return osx7Pl0E();
    }

    public byte[] ivfTYNl() {
        return IMpOqqn.eLbhX59K(this.xINpNt2d);
    }

    public byte[] osx7Pl0E() {
        byte[] bArr;
        int iOsx7Pl0E = this.gmzPK.osx7Pl0E();
        int i10 = this.zYD7SXW6;
        int i11 = 0;
        if (i10 != 0) {
            bArr = new byte[iOsx7Pl0E + 4 + iOsx7Pl0E];
            SFMiYa.dUI84(i10, bArr, 0);
            i11 = 4;
        } else {
            bArr = new byte[iOsx7Pl0E + iOsx7Pl0E];
        }
        IMpOqqn.ivfTYNl(bArr, this.xINpNt2d, i11);
        IMpOqqn.ivfTYNl(bArr, this.fdmP9GD, i11 + iOsx7Pl0E);
        return bArr;
    }

    public byte[] zDWsfFRp() {
        return IMpOqqn.eLbhX59K(this.fdmP9GD);
    }
}
