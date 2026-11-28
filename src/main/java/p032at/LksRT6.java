package p032at;

import java.io.IOException;
import wt.N1vNRFSd;
import wt.SFMiYa;

/* JADX INFO: loaded from: classes5.dex */
public final class LksRT6 extends VI3TfJlk implements N1vNRFSd {
    public final byte[] fdmP9GD;
    public final H8UuVVi gmzPK;
    public volatile p032at.MY3jR pz7TsV;
    public final byte[] vskcqLTQ;
    public final byte[] xINpNt2d;
    public final byte[] zYD7SXW6;

    public static class AAnYcst {
        public final H8UuVVi eszJ2B0a;
        public int aXYSYCVY = 0;
        public int eLbhX59K = -1;
        public byte[] zDWsfFRp = null;
        public byte[] ivfTYNl = null;
        public byte[] osx7Pl0E = null;
        public byte[] dUI84 = null;
        public p032at.MY3jR oZ7qYn = null;
        public byte[] rjljd6i = null;

        public AAnYcst(H8UuVVi h8UuVVi) {
            this.eszJ2B0a = h8UuVVi;
        }

        public AAnYcst mTWLV(byte[] bArr) {
            this.ivfTYNl = IMpOqqn.eLbhX59K(bArr);
            return this;
        }

        public AAnYcst q1ORKN(int i10) {
            this.aXYSYCVY = i10;
            return this;
        }

        public AAnYcst qLLw0g(p032at.MY3jR mY3jR) {
            this.oZ7qYn = mY3jR;
            return this;
        }

        public AAnYcst rJCQt16(byte[] bArr) {
            this.zDWsfFRp = IMpOqqn.eLbhX59K(bArr);
            return this;
        }

        public AAnYcst uTIfLNK0(int i10) {
            this.eLbhX59K = i10;
            return this;
        }

        public AAnYcst uYRSwDm(byte[] bArr) {
            this.osx7Pl0E = IMpOqqn.eLbhX59K(bArr);
            return this;
        }

        public AAnYcst yxejkub(byte[] bArr) {
            this.dUI84 = IMpOqqn.eLbhX59K(bArr);
            return this;
        }

        public LksRT6 zPJpxWz() {
            return new LksRT6(this);
        }
    }

    public LksRT6(AAnYcst aAnYcst) {
        super(true, aAnYcst.eszJ2B0a.osx7Pl0E());
        H8UuVVi h8UuVVi = aAnYcst.eszJ2B0a;
        this.gmzPK = h8UuVVi;
        if (h8UuVVi == null) {
            throw new NullPointerException("params == null");
        }
        int iOZ7qYn = h8UuVVi.oZ7qYn();
        byte[] bArr = aAnYcst.rjljd6i;
        if (bArr != null) {
            int iAXYSYCVY = h8UuVVi.aXYSYCVY();
            int iEszJ2B0a = SFMiYa.eszJ2B0a(bArr, 0);
            if (!IMpOqqn.q1ORKN(iAXYSYCVY, iEszJ2B0a)) {
                throw new IllegalArgumentException("index out of bounds");
            }
            this.zYD7SXW6 = IMpOqqn.dUI84(bArr, 4, iOZ7qYn);
            int i10 = 4 + iOZ7qYn;
            this.xINpNt2d = IMpOqqn.dUI84(bArr, i10, iOZ7qYn);
            int i11 = i10 + iOZ7qYn;
            this.fdmP9GD = IMpOqqn.dUI84(bArr, i11, iOZ7qYn);
            int i12 = i11 + iOZ7qYn;
            this.vskcqLTQ = IMpOqqn.dUI84(bArr, i12, iOZ7qYn);
            int i13 = i12 + iOZ7qYn;
            try {
                p032at.MY3jR mY3jR = (p032at.MY3jR) IMpOqqn.osx7Pl0E(IMpOqqn.dUI84(bArr, i13, bArr.length - i13), p032at.MY3jR.class);
                if (mY3jR.getIndex() != iEszJ2B0a) {
                    throw new IllegalStateException("serialized BDS has wrong index");
                }
                this.pz7TsV = mY3jR.withWOTSDigest(aAnYcst.eszJ2B0a.dUI84());
                return;
            } catch (IOException e10) {
                throw new IllegalArgumentException(e10.getMessage(), e10);
            } catch (ClassNotFoundException e11) {
                throw new IllegalArgumentException(e11.getMessage(), e11);
            }
        }
        byte[] bArr2 = aAnYcst.zDWsfFRp;
        if (bArr2 == null) {
            this.zYD7SXW6 = new byte[iOZ7qYn];
        } else {
            if (bArr2.length != iOZ7qYn) {
                throw new IllegalArgumentException("size of secretKeySeed needs to be equal size of digest");
            }
            this.zYD7SXW6 = bArr2;
        }
        byte[] bArr3 = aAnYcst.ivfTYNl;
        if (bArr3 == null) {
            this.xINpNt2d = new byte[iOZ7qYn];
        } else {
            if (bArr3.length != iOZ7qYn) {
                throw new IllegalArgumentException("size of secretKeyPRF needs to be equal size of digest");
            }
            this.xINpNt2d = bArr3;
        }
        byte[] bArr4 = aAnYcst.osx7Pl0E;
        if (bArr4 == null) {
            this.fdmP9GD = new byte[iOZ7qYn];
        } else {
            if (bArr4.length != iOZ7qYn) {
                throw new IllegalArgumentException("size of publicSeed needs to be equal size of digest");
            }
            this.fdmP9GD = bArr4;
        }
        byte[] bArr5 = aAnYcst.dUI84;
        if (bArr5 == null) {
            this.vskcqLTQ = new byte[iOZ7qYn];
        } else {
            if (bArr5.length != iOZ7qYn) {
                throw new IllegalArgumentException("size of root needs to be equal size of digest");
            }
            this.vskcqLTQ = bArr5;
        }
        p032at.MY3jR mY3jR2 = aAnYcst.oZ7qYn;
        if (mY3jR2 != null) {
            this.pz7TsV = mY3jR2;
        } else if (aAnYcst.aXYSYCVY >= (1 << h8UuVVi.aXYSYCVY()) - 2 || bArr4 == null || bArr2 == null) {
            mY3jR2 = new p032at.MY3jR(h8UuVVi, (1 << h8UuVVi.aXYSYCVY()) - 1, aAnYcst.aXYSYCVY);
            this.pz7TsV = mY3jR2;
        } else {
            this.pz7TsV = new p032at.MY3jR(h8UuVVi, bArr4, bArr2, (JQAVH) new JQAVH.AAnYcst().q1ORKN(), aAnYcst.aXYSYCVY);
        }
        if (aAnYcst.eLbhX59K >= 0 && aAnYcst.eLbhX59K != this.pz7TsV.getMaxIndex()) {
            throw new IllegalArgumentException("maxIndex set but not reflected in state");
        }
    }

    public byte[] dUI84() {
        byte[] bArrMTWLV;
        synchronized (this) {
            try {
                int iOZ7qYn = this.gmzPK.oZ7qYn();
                byte[] bArr = new byte[iOZ7qYn + 4 + iOZ7qYn + iOZ7qYn + iOZ7qYn];
                SFMiYa.dUI84(this.pz7TsV.getIndex(), bArr, 0);
                IMpOqqn.ivfTYNl(bArr, this.zYD7SXW6, 4);
                int i10 = 4 + iOZ7qYn;
                IMpOqqn.ivfTYNl(bArr, this.xINpNt2d, i10);
                int i11 = i10 + iOZ7qYn;
                IMpOqqn.ivfTYNl(bArr, this.fdmP9GD, i11);
                IMpOqqn.ivfTYNl(bArr, this.vskcqLTQ, i11 + iOZ7qYn);
                try {
                    bArrMTWLV = wt.MY3jR.mTWLV(bArr, IMpOqqn.mTWLV(this.pz7TsV));
                } catch (IOException e10) {
                    throw new RuntimeException("error serializing bds state: " + e10.getMessage());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bArrMTWLV;
    }

    public LksRT6 eLbhX59K(int i10) {
        LksRT6 lksRT6ZPJpxWz;
        if (i10 < 1) {
            throw new IllegalArgumentException("cannot ask for a shard with 0 keys");
        }
        synchronized (this) {
            long j10 = i10;
            try {
                if (j10 > osx7Pl0E()) {
                    throw new IllegalArgumentException("usageCount exceeds usages remaining");
                }
                lksRT6ZPJpxWz = new AAnYcst(this.gmzPK).rJCQt16(this.zYD7SXW6).mTWLV(this.xINpNt2d).uYRSwDm(this.fdmP9GD).yxejkub(this.vskcqLTQ).q1ORKN(zDWsfFRp()).qLLw0g(this.pz7TsV.withMaxIndex((this.pz7TsV.getIndex() + i10) - 1, this.gmzPK.dUI84())).zPJpxWz();
                if (j10 == osx7Pl0E()) {
                    this.pz7TsV = new p032at.MY3jR(this.gmzPK, this.pz7TsV.getMaxIndex(), zDWsfFRp() + i10);
                } else {
                    JQAVH jqavh = (JQAVH) new JQAVH.AAnYcst().q1ORKN();
                    for (int i11 = 0; i11 != i10; i11++) {
                        this.pz7TsV = this.pz7TsV.getNextState(this.fdmP9GD, this.zYD7SXW6, jqavh);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return lksRT6ZPJpxWz;
    }

    @Override // wt.N1vNRFSd
    public byte[] getEncoded() {
        byte[] bArrDUI84;
        synchronized (this) {
            bArrDUI84 = dUI84();
        }
        return bArrDUI84;
    }

    public H8UuVVi ivfTYNl() {
        return this.gmzPK;
    }

    public long osx7Pl0E() {
        long maxIndex;
        synchronized (this) {
            maxIndex = (this.pz7TsV.getMaxIndex() - zDWsfFRp()) + 1;
        }
        return maxIndex;
    }

    public int zDWsfFRp() {
        return this.pz7TsV.getIndex();
    }
}
