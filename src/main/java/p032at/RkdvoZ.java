package p032at;

import wt.N1vNRFSd;
import wt.SFMiYa;

/* JADX INFO: loaded from: classes5.dex */
public final class RkdvoZ extends VI3TfJlk implements N1vNRFSd {
    public final byte[] fdmP9GD;
    public final H8UuVVi gmzPK;
    public final byte[] xINpNt2d;
    public final int zYD7SXW6;

    public static class AAnYcst {
        public final H8UuVVi eszJ2B0a;
        public byte[] aXYSYCVY = null;
        public byte[] eLbhX59K = null;
        public byte[] zDWsfFRp = null;

        public AAnYcst(H8UuVVi h8UuVVi) {
            this.eszJ2B0a = h8UuVVi;
        }

        public AAnYcst dUI84(byte[] bArr) {
            this.eLbhX59K = IMpOqqn.eLbhX59K(bArr);
            return this;
        }

        public RkdvoZ ivfTYNl() {
            return new RkdvoZ(this);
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

    public RkdvoZ(AAnYcst aAnYcst) {
        super(false, aAnYcst.eszJ2B0a.osx7Pl0E());
        H8UuVVi h8UuVVi = aAnYcst.eszJ2B0a;
        this.gmzPK = h8UuVVi;
        if (h8UuVVi == null) {
            throw new NullPointerException("params == null");
        }
        int iOZ7qYn = h8UuVVi.oZ7qYn();
        byte[] bArr = aAnYcst.zDWsfFRp;
        if (bArr != null) {
            if (bArr.length == iOZ7qYn + iOZ7qYn) {
                this.zYD7SXW6 = 0;
                this.xINpNt2d = IMpOqqn.dUI84(bArr, 0, iOZ7qYn);
                this.fdmP9GD = IMpOqqn.dUI84(bArr, iOZ7qYn, iOZ7qYn);
                return;
            } else {
                if (bArr.length != iOZ7qYn + 4 + iOZ7qYn) {
                    throw new IllegalArgumentException("public key has wrong size");
                }
                this.zYD7SXW6 = SFMiYa.eszJ2B0a(bArr, 0);
                this.xINpNt2d = IMpOqqn.dUI84(bArr, 4, iOZ7qYn);
                this.fdmP9GD = IMpOqqn.dUI84(bArr, 4 + iOZ7qYn, iOZ7qYn);
                return;
            }
        }
        if (h8UuVVi.ivfTYNl() != null) {
            this.zYD7SXW6 = h8UuVVi.ivfTYNl().eszJ2B0a();
        } else {
            this.zYD7SXW6 = 0;
        }
        byte[] bArr2 = aAnYcst.aXYSYCVY;
        if (bArr2 == null) {
            this.xINpNt2d = new byte[iOZ7qYn];
        } else {
            if (bArr2.length != iOZ7qYn) {
                throw new IllegalArgumentException("length of root must be equal to length of digest");
            }
            this.xINpNt2d = bArr2;
        }
        byte[] bArr3 = aAnYcst.eLbhX59K;
        if (bArr3 == null) {
            this.fdmP9GD = new byte[iOZ7qYn];
        } else {
            if (bArr3.length != iOZ7qYn) {
                throw new IllegalArgumentException("length of publicSeed must be equal to length of digest");
            }
            this.fdmP9GD = bArr3;
        }
    }

    public H8UuVVi eLbhX59K() {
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
        int iOZ7qYn = this.gmzPK.oZ7qYn();
        int i10 = this.zYD7SXW6;
        int i11 = 0;
        if (i10 != 0) {
            bArr = new byte[iOZ7qYn + 4 + iOZ7qYn];
            SFMiYa.dUI84(i10, bArr, 0);
            i11 = 4;
        } else {
            bArr = new byte[iOZ7qYn + iOZ7qYn];
        }
        IMpOqqn.ivfTYNl(bArr, this.xINpNt2d, i11);
        IMpOqqn.ivfTYNl(bArr, this.fdmP9GD, i11 + iOZ7qYn);
        return bArr;
    }

    public byte[] zDWsfFRp() {
        return IMpOqqn.eLbhX59K(this.fdmP9GD);
    }
}
