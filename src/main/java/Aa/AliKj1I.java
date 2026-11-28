package Aa;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AliKj1I extends N1vNRFSd {
    public VVpVRy aunfN;
    public XR9Xco cOkM2;
    public ByteBuffer gzG2nSGx;
    public int kEFka3;
    public int lw3QOa;
    public PGzD6265 nhkrxQ;
    public int qLTwSRg;
    public long sRtu3PUY;
    public final io.netty.util.AXWzg4r.N1vNRFSd xnFvJEz;
    public Object ytgMq;

    public AliKj1I(io.netty.util.internal.Bv3FS.MY3jR mY3jR, int i10) {
        super(i10);
        this.xnFvJEz = (io.netty.util.AXWzg4r.N1vNRFSd) mY3jR;
    }

    @Override // Aa.Bv3FS
    public final VVpVRy alloc() {
        return this.aunfN;
    }

    @Override // Aa.Bv3FS
    public final int capacity() {
        return this.qLTwSRg;
    }

    public final void e0iijGfH(int i10) {
        oG3PNj(i10);
        rxiMtKDl();
        cSo0B(0, 0);
        aB0u11();
    }

    public abstract ByteBuffer g6RGH0(Object obj);

    @Override // Aa.Bv3FS
    public final ByteBuffer internalNioBuffer(int i10, int i11) {
        qCP0O(i10, i11);
        return jQ1un5PA(i10, i11, false);
    }

    @Override // Aa.Bv3FS
    public final boolean isContiguous() {
        return true;
    }

    public void ixFdeR(XR9Xco xR9Xco, ByteBuffer byteBuffer, long j10, int i10, int i11, int i12, PGzD6265 pGzD6265) {
        yeAakhkZ(xR9Xco, byteBuffer, j10, i10, i11, i12, pGzD6265);
    }

    public final ByteBuffer jQ1un5PA(int i10, int i11, boolean z10) {
        int iPjLCAo = pjLCAo(i10);
        ByteBuffer byteBufferG6RGH0 = z10 ? g6RGH0(this.ytgMq) : wzitIAJ8();
        byteBufferG6RGH0.limit(i11 + iPjLCAo).position(iPjLCAo);
        return byteBufferG6RGH0;
    }

    public ByteBuffer k85yoboL(int i10, int i11) {
        qCP0O(i10, i11);
        return jQ1un5PA(i10, i11, true);
    }

    @Override // Aa.Bv3FS
    public int maxFastWritableBytes() {
        return Math.min(this.kEFka3, maxCapacity()) - this.vo5p9AUA;
    }

    public void nCkWf(XR9Xco xR9Xco, int i10) {
        yeAakhkZ(xR9Xco, null, 0L, 0, i10, i10, null);
    }

    @Override // Aa.Bv3FS
    public final ByteBuffer nioBuffer(int i10, int i11) {
        return k85yoboL(i10, i11).slice();
    }

    @Override // Aa.Bv3FS
    public final int nioBufferCount() {
        return 1;
    }

    @Override // Aa.Bv3FS
    public final ByteBuffer[] nioBuffers(int i10, int i11) {
        return new ByteBuffer[]{nioBuffer(i10, i11)};
    }

    @Override // Aa.Bv3FS
    public final ByteOrder order() {
        return ByteOrder.BIG_ENDIAN;
    }

    public final int pjLCAo(int i10) {
        return this.lw3QOa + i10;
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public final Bv3FS retainedDuplicate() {
        return EY5bX.yeAakhkZ(this, this, readerIndex(), writerIndex());
    }

    @Override // Aa.N1vNRFSd
    public final void tV9jQB5() {
        long j10 = this.sRtu3PUY;
        if (j10 >= 0) {
            this.sRtu3PUY = -1L;
            this.ytgMq = null;
            XR9Xco xR9Xco = this.cOkM2;
            xR9Xco.eszJ2B0a.zPJpxWz(xR9Xco, this.gzG2nSGx, j10, this.kEFka3, this.nhkrxQ);
            this.gzG2nSGx = null;
            this.cOkM2 = null;
            this.nhkrxQ = null;
            this.xnFvJEz.eszJ2B0a(this);
        }
    }

    @Override // Aa.Bv3FS
    public final Bv3FS unwrap() {
        return null;
    }

    public final ByteBuffer wzitIAJ8() {
        ByteBuffer byteBuffer = this.gzG2nSGx;
        if (byteBuffer != null) {
            byteBuffer.clear();
            return byteBuffer;
        }
        ByteBuffer byteBufferG6RGH0 = g6RGH0(this.ytgMq);
        this.gzG2nSGx = byteBufferG6RGH0;
        return byteBufferG6RGH0;
    }

    public final void yeAakhkZ(XR9Xco xR9Xco, ByteBuffer byteBuffer, long j10, int i10, int i11, int i12, PGzD6265 pGzD6265) {
        xR9Xco.uYRSwDm(i12);
        this.cOkM2 = xR9Xco;
        this.ytgMq = xR9Xco.eLbhX59K;
        this.gzG2nSGx = byteBuffer;
        this.aunfN = xR9Xco.eszJ2B0a.eszJ2B0a;
        this.nhkrxQ = pGzD6265;
        this.sRtu3PUY = j10;
        this.lw3QOa = i10;
        this.qLTwSRg = i11;
        this.kEFka3 = i12;
    }

    @Override // Aa.Bv3FS
    public final Bv3FS capacity(int i10) {
        if (i10 == this.qLTwSRg) {
            sgCXktTD();
            return this;
        }
        rCZ0V(i10);
        XR9Xco xR9Xco = this.cOkM2;
        if (!xR9Xco.zDWsfFRp) {
            if (i10 <= this.qLTwSRg) {
                int i11 = this.kEFka3;
                if (i10 > (i11 >>> 1) && (i11 > 512 || i10 > i11 - 16)) {
                    this.qLTwSRg = i10;
                    bJd1xA(i10);
                    return this;
                }
            } else if (i10 <= this.kEFka3) {
                this.qLTwSRg = i10;
                return this;
            }
        }
        xR9Xco.eszJ2B0a.bsO5Vo(this, i10);
        return this;
    }
}
