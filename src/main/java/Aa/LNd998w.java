package Aa;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class LNd998w extends N1vNRFSd {
    public Aa.MY3jR cOkM2;
    public Bv3FS sRtu3PUY;
    public final io.netty.util.AXWzg4r.N1vNRFSd xnFvJEz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Kuh1mAB7 {
        public final Bv3FS ca3iT;

        public AAnYcst(Bv3FS bv3FS, Aa.MY3jR mY3jR, int i10, int i11) {
            super(mY3jR, i10, i11);
            this.ca3iT = bv3FS;
        }

        @Override // Aa.XbU7b, Aa.MY3jR, Aa.Bv3FS
        public Bv3FS duplicate() {
            sgCXktTD();
            return new MY3jR(this.ca3iT, unwrap()).setIndex(yeAakhkZ(readerIndex()), yeAakhkZ(writerIndex()));
        }

        @Override // Aa.RFQ3AA8
        public boolean elpzZmY(int i10) {
            return this.ca3iT.release(i10);
        }

        @Override // Aa.RFQ3AA8
        public boolean h50zL1N() {
            return this.ca3iT.isAccessible();
        }

        @Override // Aa.RFQ3AA8
        public Bv3FS jQ1un5PA(int i10) {
            this.ca3iT.retain(i10);
            return this;
        }

        @Override // Aa.RFQ3AA8
        public Bv3FS k85yoboL() {
            this.ca3iT.touch();
            return this;
        }

        @Override // Aa.MY3jR
        public Bv3FS o2Yc6s8(int i10, int i11) {
            return AfGFIA.nCkWf(unwrap(), this, yeAakhkZ(i10), i11);
        }

        @Override // Aa.RFQ3AA8
        public Bv3FS pjLCAo(Object obj) {
            this.ca3iT.touch(obj);
            return this;
        }

        @Override // Aa.XbU7b, Aa.MY3jR, Aa.Bv3FS
        public Bv3FS retainedDuplicate() {
            return EY5bX.yeAakhkZ(unwrap(), this, yeAakhkZ(readerIndex()), yeAakhkZ(writerIndex()));
        }

        @Override // Aa.RFQ3AA8
        public Bv3FS rxiMtKDl() {
            this.ca3iT.retain();
            return this;
        }

        @Override // Aa.XbU7b, Aa.MY3jR, Aa.Bv3FS
        public Bv3FS slice(int i10, int i11) {
            qCP0O(i10, i11);
            return new AAnYcst(this.ca3iT, unwrap(), yeAakhkZ(i10), i11);
        }

        @Override // Aa.RFQ3AA8
        public boolean tV9jQB5() {
            return this.ca3iT.release();
        }

        @Override // Aa.RFQ3AA8
        public int xAepMXB() {
            return this.ca3iT.refCnt();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends BgOcqi {
        public final Bv3FS zigsCJW;

        public MY3jR(Bv3FS bv3FS, Aa.MY3jR mY3jR) {
            super(mY3jR);
            this.zigsCJW = bv3FS;
        }

        @Override // Aa.MY3jR, Aa.Bv3FS
        public Bv3FS duplicate() {
            sgCXktTD();
            return new MY3jR(this.zigsCJW, this);
        }

        @Override // Aa.RFQ3AA8
        public boolean elpzZmY(int i10) {
            return this.zigsCJW.release(i10);
        }

        @Override // Aa.RFQ3AA8
        public boolean h50zL1N() {
            return this.zigsCJW.isAccessible();
        }

        @Override // Aa.RFQ3AA8
        public Bv3FS jQ1un5PA(int i10) {
            this.zigsCJW.retain(i10);
            return this;
        }

        @Override // Aa.RFQ3AA8
        public Bv3FS k85yoboL() {
            this.zigsCJW.touch();
            return this;
        }

        @Override // Aa.RFQ3AA8
        public Bv3FS pjLCAo(Object obj) {
            this.zigsCJW.touch(obj);
            return this;
        }

        @Override // Aa.MY3jR, Aa.Bv3FS
        public Bv3FS retainedDuplicate() {
            return EY5bX.yeAakhkZ(unwrap(), this, readerIndex(), writerIndex());
        }

        @Override // Aa.RFQ3AA8
        public Bv3FS rxiMtKDl() {
            this.zigsCJW.retain();
            return this;
        }

        @Override // Aa.Gyx10a, Aa.MY3jR, Aa.Bv3FS
        public Bv3FS slice(int i10, int i11) {
            qCP0O(i10, i11);
            return new AAnYcst(this.zigsCJW, unwrap(), i10, i11);
        }

        @Override // Aa.RFQ3AA8
        public boolean tV9jQB5() {
            return this.zigsCJW.release();
        }

        @Override // Aa.RFQ3AA8
        public int xAepMXB() {
            return this.zigsCJW.refCnt();
        }
    }

    public LNd998w(io.netty.util.internal.Bv3FS.MY3jR mY3jR) {
        super(0);
        this.xnFvJEz = (io.netty.util.AXWzg4r.N1vNRFSd) mY3jR;
    }

    @Override // Aa.Bv3FS
    public final VVpVRy alloc() {
        return unwrap().alloc();
    }

    @Override // Aa.Bv3FS
    public byte[] array() {
        return unwrap().array();
    }

    @Override // Aa.Bv3FS
    public boolean hasArray() {
        return unwrap().hasArray();
    }

    @Override // Aa.Bv3FS
    public boolean hasMemoryAddress() {
        return unwrap().hasMemoryAddress();
    }

    @Override // Aa.Bv3FS
    public final ByteBuffer internalNioBuffer(int i10, int i11) {
        return nioBuffer(i10, i11);
    }

    @Override // Aa.Bv3FS
    public boolean isContiguous() {
        return unwrap().isContiguous();
    }

    @Override // Aa.Bv3FS
    public final boolean isDirect() {
        return unwrap().isDirect();
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public boolean isReadOnly() {
        return unwrap().isReadOnly();
    }

    @Override // Aa.Bv3FS
    /* JADX INFO: renamed from: ixFdeR, reason: merged with bridge method [inline-methods] */
    public final Aa.MY3jR unwrap() {
        Aa.MY3jR mY3jR = this.cOkM2;
        if (mY3jR != null) {
            return mY3jR;
        }
        throw new p269io.netty.util.SFMiYa();
    }

    public final Bv3FS jQ1un5PA() {
        sgCXktTD();
        return new MY3jR(this, unwrap());
    }

    public final LNd998w k85yoboL(Aa.MY3jR mY3jR, Bv3FS bv3FS, int i10, int i11, int i12) {
        bv3FS.retain();
        this.sRtu3PUY = bv3FS;
        this.cOkM2 = mY3jR;
        try {
            oG3PNj(i12);
            cSo0B(i10, i11);
            rxiMtKDl();
            return this;
        } catch (Throwable th2) {
            this.cOkM2 = null;
            this.sRtu3PUY = null;
            bv3FS.release();
            throw th2;
        }
    }

    @Override // Aa.Bv3FS
    public final int nioBufferCount() {
        return unwrap().nioBufferCount();
    }

    @Override // Aa.Bv3FS
    public final ByteOrder order() {
        return unwrap().order();
    }

    public final void pjLCAo(Bv3FS bv3FS) {
        this.sRtu3PUY = bv3FS;
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public Bv3FS slice(int i10, int i11) {
        sgCXktTD();
        return new AAnYcst(this, unwrap(), i10, i11);
    }

    @Override // Aa.N1vNRFSd
    public final void tV9jQB5() {
        Bv3FS bv3FS = this.sRtu3PUY;
        this.cOkM2 = null;
        this.sRtu3PUY = null;
        this.xnFvJEz.eszJ2B0a(this);
        bv3FS.release();
    }
}
