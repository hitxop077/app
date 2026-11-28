package p032at;

import java.io.IOException;
import wt.N1vNRFSd;

/* JADX INFO: loaded from: classes5.dex */
public final class O5Z56VT6 extends Gyx10a implements N1vNRFSd {
    public volatile p032at.AAnYcst dNE3s;
    public final byte[] fdmP9GD;
    public final NUIvmoc gmzPK;
    public volatile boolean i2VlO;
    public volatile long pz7TsV;
    public final byte[] vskcqLTQ;
    public final byte[] xINpNt2d;
    public final byte[] zYD7SXW6;

    public static class AAnYcst {
        public final NUIvmoc eszJ2B0a;
        public long aXYSYCVY = 0;
        public long eLbhX59K = -1;
        public byte[] zDWsfFRp = null;
        public byte[] ivfTYNl = null;
        public byte[] osx7Pl0E = null;
        public byte[] dUI84 = null;
        public p032at.AAnYcst oZ7qYn = null;
        public byte[] rjljd6i = null;
        public H8UuVVi zPJpxWz = null;

        public AAnYcst(NUIvmoc nUIvmoc) {
            this.eszJ2B0a = nUIvmoc;
        }

        public AAnYcst jAM6dcNA(byte[] bArr) {
            this.zDWsfFRp = IMpOqqn.eLbhX59K(bArr);
            return this;
        }

        public AAnYcst mTWLV(byte[] bArr) {
            this.dUI84 = IMpOqqn.eLbhX59K(bArr);
            return this;
        }

        public AAnYcst q1ORKN(p032at.AAnYcst aAnYcst) {
            if (aAnYcst.getMaxIndex() == 0) {
                this.oZ7qYn = new p032at.AAnYcst(aAnYcst, (1 << this.eszJ2B0a.eszJ2B0a()) - 1);
                return this;
            }
            this.oZ7qYn = aAnYcst;
            return this;
        }

        public O5Z56VT6 qLLw0g() {
            return new O5Z56VT6(this);
        }

        public AAnYcst rJCQt16(byte[] bArr) {
            this.ivfTYNl = IMpOqqn.eLbhX59K(bArr);
            return this;
        }

        public AAnYcst uTIfLNK0(long j10) {
            this.aXYSYCVY = j10;
            return this;
        }

        public AAnYcst uYRSwDm(long j10) {
            this.eLbhX59K = j10;
            return this;
        }

        public AAnYcst yxejkub(byte[] bArr) {
            this.osx7Pl0E = IMpOqqn.eLbhX59K(bArr);
            return this;
        }
    }

    public O5Z56VT6(AAnYcst aAnYcst) {
        super(true, aAnYcst.eszJ2B0a.ivfTYNl());
        NUIvmoc nUIvmoc = aAnYcst.eszJ2B0a;
        this.gmzPK = nUIvmoc;
        if (nUIvmoc == null) {
            throw new NullPointerException("params == null");
        }
        int iOsx7Pl0E = nUIvmoc.osx7Pl0E();
        byte[] bArr = aAnYcst.rjljd6i;
        if (bArr != null) {
            if (aAnYcst.zPJpxWz == null) {
                throw new NullPointerException("xmss == null");
            }
            int iEszJ2B0a = nUIvmoc.eszJ2B0a();
            int i10 = (iEszJ2B0a + 7) / 8;
            this.pz7TsV = IMpOqqn.eszJ2B0a(bArr, 0, i10);
            if (!IMpOqqn.q1ORKN(iEszJ2B0a, this.pz7TsV)) {
                throw new IllegalArgumentException("index out of bounds");
            }
            this.zYD7SXW6 = IMpOqqn.dUI84(bArr, i10, iOsx7Pl0E);
            int i11 = i10 + iOsx7Pl0E;
            this.xINpNt2d = IMpOqqn.dUI84(bArr, i11, iOsx7Pl0E);
            int i12 = i11 + iOsx7Pl0E;
            this.fdmP9GD = IMpOqqn.dUI84(bArr, i12, iOsx7Pl0E);
            int i13 = i12 + iOsx7Pl0E;
            this.vskcqLTQ = IMpOqqn.dUI84(bArr, i13, iOsx7Pl0E);
            int i14 = i13 + iOsx7Pl0E;
            try {
                this.dNE3s = ((p032at.AAnYcst) IMpOqqn.osx7Pl0E(IMpOqqn.dUI84(bArr, i14, bArr.length - i14), p032at.AAnYcst.class)).withWOTSDigest(aAnYcst.zPJpxWz.dUI84());
                return;
            } catch (IOException e10) {
                throw new IllegalArgumentException(e10.getMessage(), e10);
            } catch (ClassNotFoundException e11) {
                throw new IllegalArgumentException(e11.getMessage(), e11);
            }
        }
        this.pz7TsV = aAnYcst.aXYSYCVY;
        byte[] bArr2 = aAnYcst.zDWsfFRp;
        if (bArr2 == null) {
            this.zYD7SXW6 = new byte[iOsx7Pl0E];
        } else {
            if (bArr2.length != iOsx7Pl0E) {
                throw new IllegalArgumentException("size of secretKeySeed needs to be equal size of digest");
            }
            this.zYD7SXW6 = bArr2;
        }
        byte[] bArr3 = aAnYcst.ivfTYNl;
        if (bArr3 == null) {
            this.xINpNt2d = new byte[iOsx7Pl0E];
        } else {
            if (bArr3.length != iOsx7Pl0E) {
                throw new IllegalArgumentException("size of secretKeyPRF needs to be equal size of digest");
            }
            this.xINpNt2d = bArr3;
        }
        byte[] bArr4 = aAnYcst.osx7Pl0E;
        if (bArr4 == null) {
            this.fdmP9GD = new byte[iOsx7Pl0E];
        } else {
            if (bArr4.length != iOsx7Pl0E) {
                throw new IllegalArgumentException("size of publicSeed needs to be equal size of digest");
            }
            this.fdmP9GD = bArr4;
        }
        byte[] bArr5 = aAnYcst.dUI84;
        if (bArr5 == null) {
            this.vskcqLTQ = new byte[iOsx7Pl0E];
        } else {
            if (bArr5.length != iOsx7Pl0E) {
                throw new IllegalArgumentException("size of root needs to be equal size of digest");
            }
            this.vskcqLTQ = bArr5;
        }
        p032at.AAnYcst aAnYcst2 = aAnYcst.oZ7qYn;
        if (aAnYcst2 != null) {
            this.dNE3s = aAnYcst2;
        } else {
            if (!IMpOqqn.q1ORKN(nUIvmoc.eszJ2B0a(), aAnYcst.aXYSYCVY) || bArr4 == null || bArr2 == null) {
                aAnYcst2 = new p032at.AAnYcst(aAnYcst.eLbhX59K + 1);
                this.dNE3s = aAnYcst2;
            } else {
                this.dNE3s = new p032at.AAnYcst(nUIvmoc, aAnYcst.aXYSYCVY, bArr4, bArr2);
            }
        }
        if (aAnYcst.eLbhX59K >= 0 && aAnYcst.eLbhX59K != this.dNE3s.getMaxIndex()) {
            throw new IllegalArgumentException("maxIndex set but not reflected in state");
        }
    }

    public O5Z56VT6 dUI84() {
        synchronized (this) {
            try {
                if (zDWsfFRp() < this.dNE3s.getMaxIndex()) {
                    this.dNE3s.updateState(this.gmzPK, this.pz7TsV, this.fdmP9GD, this.zYD7SXW6);
                    this.pz7TsV++;
                } else {
                    this.pz7TsV = this.dNE3s.getMaxIndex() + 1;
                    this.dNE3s = new p032at.AAnYcst(this.dNE3s.getMaxIndex());
                }
                this.i2VlO = false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return this;
    }

    public O5Z56VT6 eLbhX59K(int i10) {
        O5Z56VT6 o5z56vt6QLLw0g;
        if (i10 < 1) {
            throw new IllegalArgumentException("cannot ask for a shard with 0 keys");
        }
        synchronized (this) {
            long j10 = i10;
            try {
                if (j10 > osx7Pl0E()) {
                    throw new IllegalArgumentException("usageCount exceeds usages remaining");
                }
                o5z56vt6QLLw0g = new AAnYcst(this.gmzPK).jAM6dcNA(this.zYD7SXW6).rJCQt16(this.xINpNt2d).yxejkub(this.fdmP9GD).mTWLV(this.vskcqLTQ).uTIfLNK0(zDWsfFRp()).q1ORKN(new p032at.AAnYcst(this.dNE3s, (zDWsfFRp() + j10) - 1)).qLLw0g();
                for (int i11 = 0; i11 != i10; i11++) {
                    dUI84();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return o5z56vt6QLLw0g;
    }

    @Override // wt.N1vNRFSd
    public byte[] getEncoded() {
        byte[] bArrOZ7qYn;
        synchronized (this) {
            bArrOZ7qYn = oZ7qYn();
        }
        return bArrOZ7qYn;
    }

    public NUIvmoc ivfTYNl() {
        return this.gmzPK;
    }

    public byte[] oZ7qYn() {
        byte[] bArrMTWLV;
        synchronized (this) {
            try {
                int iOsx7Pl0E = this.gmzPK.osx7Pl0E();
                int iEszJ2B0a = (this.gmzPK.eszJ2B0a() + 7) / 8;
                byte[] bArr = new byte[iEszJ2B0a + iOsx7Pl0E + iOsx7Pl0E + iOsx7Pl0E + iOsx7Pl0E];
                IMpOqqn.ivfTYNl(bArr, IMpOqqn.rJCQt16(this.pz7TsV, iEszJ2B0a), 0);
                IMpOqqn.ivfTYNl(bArr, this.zYD7SXW6, iEszJ2B0a);
                int i10 = iEszJ2B0a + iOsx7Pl0E;
                IMpOqqn.ivfTYNl(bArr, this.xINpNt2d, i10);
                int i11 = i10 + iOsx7Pl0E;
                IMpOqqn.ivfTYNl(bArr, this.fdmP9GD, i11);
                IMpOqqn.ivfTYNl(bArr, this.vskcqLTQ, i11 + iOsx7Pl0E);
                try {
                    bArrMTWLV = wt.MY3jR.mTWLV(bArr, IMpOqqn.mTWLV(this.dNE3s));
                } catch (IOException e10) {
                    throw new IllegalStateException("error serializing bds state: " + e10.getMessage(), e10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bArrMTWLV;
    }

    public long osx7Pl0E() {
        long maxIndex;
        synchronized (this) {
            maxIndex = (this.dNE3s.getMaxIndex() - zDWsfFRp()) + 1;
        }
        return maxIndex;
    }

    public long zDWsfFRp() {
        return this.pz7TsV;
    }
}
