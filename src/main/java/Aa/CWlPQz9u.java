package Aa;

import Oa.zP.COsHXoE;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.UByte;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CWlPQz9u extends N1vNRFSd {
    public ByteBuffer cOkM2;
    public boolean lw3QOa;
    public final boolean qLTwSRg;
    public ByteBuffer sRtu3PUY;
    public final VVpVRy xnFvJEz;
    public int ytgMq;

    public CWlPQz9u(VVpVRy vVpVRy, int i10, int i11) {
        this(vVpVRy, i10, i11, true);
    }

    private ByteBuffer nCkWf() {
        ByteBuffer byteBuffer = this.sRtu3PUY;
        if (byteBuffer != null) {
            return byteBuffer;
        }
        ByteBuffer byteBufferDuplicate = this.cOkM2.duplicate();
        this.sRtu3PUY = byteBufferDuplicate;
        return byteBufferDuplicate;
    }

    @Override // Aa.MY3jR
    public long akPTh9t(int i10) {
        return this.cOkM2.getLong(i10);
    }

    @Override // Aa.Bv3FS
    public VVpVRy alloc() {
        return this.xnFvJEz;
    }

    @Override // Aa.Bv3FS
    public byte[] array() {
        throw new UnsupportedOperationException("direct buffer");
    }

    @Override // Aa.Bv3FS
    public int arrayOffset() {
        throw new UnsupportedOperationException("direct buffer");
    }

    @Override // Aa.MY3jR
    public void baBvqf(int i10, int i11) {
        this.cOkM2.put(i10, (byte) i11);
    }

    @Override // Aa.MY3jR
    public byte bzHsCEa(int i10) {
        return this.cOkM2.get(i10);
    }

    @Override // Aa.Bv3FS
    public int capacity() {
        return this.ytgMq;
    }

    @Override // Aa.Bv3FS
    public Bv3FS copy(int i10, int i11) {
        sgCXktTD();
        try {
            return alloc().directBuffer(i11, maxCapacity()).writeBytes((ByteBuffer) this.cOkM2.duplicate().clear().position(i10).limit(i10 + i11));
        } catch (IllegalArgumentException unused) {
            throw new IndexOutOfBoundsException("Too many bytes to read - Need " + (i10 + i11));
        }
    }

    @Override // Aa.MY3jR
    public short dhljW(int i10) {
        return U080F.yxejkub(this.cOkM2.getShort(i10));
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public byte getByte(int i10) {
        sgCXktTD();
        return bzHsCEa(i10);
    }

    @Override // Aa.Bv3FS
    public Bv3FS getBytes(int i10, Bv3FS bv3FS, int i11, int i12) {
        supclA(i10, i12, i11, bv3FS.capacity());
        if (bv3FS.hasArray()) {
            getBytes(i10, bv3FS.array(), bv3FS.arrayOffset() + i11, i12);
            return this;
        }
        if (bv3FS.nioBufferCount() <= 0) {
            bv3FS.setBytes(i11, this, i10, i12);
            return this;
        }
        ByteBuffer[] byteBufferArrNioBuffers = bv3FS.nioBuffers(i11, i12);
        for (ByteBuffer byteBuffer : byteBufferArrNioBuffers) {
            int iRemaining = byteBuffer.remaining();
            pjLCAo(i10, byteBuffer);
            i10 += iRemaining;
        }
        return this;
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public int getInt(int i10) {
        sgCXktTD();
        return kOOHmYh(i10);
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public long getLong(int i10) {
        sgCXktTD();
        return akPTh9t(i10);
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public short getShort(int i10) {
        sgCXktTD();
        return oqgjooY(i10);
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public int getUnsignedMedium(int i10) {
        sgCXktTD();
        return pXVfQS(i10);
    }

    @Override // Aa.Bv3FS
    public boolean hasArray() {
        return false;
    }

    @Override // Aa.Bv3FS
    public boolean hasMemoryAddress() {
        return false;
    }

    @Override // Aa.Bv3FS
    public ByteBuffer internalNioBuffer(int i10, int i11) {
        qCP0O(i10, i11);
        if (this.qLTwSRg) {
            return (ByteBuffer) nCkWf().clear().position(i10).limit(i10 + i11);
        }
        throw new UnsupportedOperationException("Bug: unsafe access to shared internal chunk buffer");
    }

    @Override // Aa.Bv3FS
    public final boolean isContiguous() {
        return true;
    }

    @Override // Aa.Bv3FS
    public boolean isDirect() {
        return true;
    }

    public void ixFdeR(int i10, ByteBuffer byteBuffer, boolean z10) {
        qCP0O(i10, byteBuffer.remaining());
        byteBuffer.put(z10 ? internalNioBuffer(i10, byteBuffer.remaining()) : (ByteBuffer) this.cOkM2.duplicate().clear().position(i10).limit(i10 + byteBuffer.remaining()));
    }

    public ByteBuffer jQ1un5PA(int i10) {
        return ByteBuffer.allocateDirect(i10);
    }

    public void k85yoboL(ByteBuffer byteBuffer) {
        p269io.netty.util.internal.U080F.c1pvtY(byteBuffer);
    }

    @Override // Aa.MY3jR
    public int kOOHmYh(int i10) {
        return this.cOkM2.getInt(i10);
    }

    @Override // Aa.Bv3FS
    public long memoryAddress() {
        throw new UnsupportedOperationException();
    }

    @Override // Aa.Bv3FS
    public ByteBuffer nioBuffer(int i10, int i11) {
        qCP0O(i10, i11);
        return ((ByteBuffer) this.cOkM2.duplicate().position(i10).limit(i10 + i11)).slice();
    }

    @Override // Aa.Bv3FS
    public int nioBufferCount() {
        return 1;
    }

    @Override // Aa.Bv3FS
    public ByteBuffer[] nioBuffers(int i10, int i11) {
        return new ByteBuffer[]{nioBuffer(i10, i11)};
    }

    @Override // Aa.MY3jR
    public void oFBLnx7(int i10, int i11) {
        this.cOkM2.putShort(i10, (short) i11);
    }

    @Override // Aa.MY3jR
    public short oqgjooY(int i10) {
        return this.cOkM2.getShort(i10);
    }

    @Override // Aa.Bv3FS
    public ByteOrder order() {
        return ByteOrder.BIG_ENDIAN;
    }

    @Override // Aa.MY3jR
    public int pXVfQS(int i10) {
        return (getByte(i10 + 2) & UByte.MAX_VALUE) | ((getByte(i10) & UByte.MAX_VALUE) << 16) | ((getByte(i10 + 1) & UByte.MAX_VALUE) << 8);
    }

    public Bv3FS pjLCAo(int i10, ByteBuffer byteBuffer) {
        ixFdeR(i10, byteBuffer, false);
        return this;
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public Bv3FS setByte(int i10, int i11) {
        sgCXktTD();
        baBvqf(i10, i11);
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS setBytes(int i10, Bv3FS bv3FS, int i11, int i12) {
        cNOKsX(i10, i12, i11, bv3FS.capacity());
        if (bv3FS.nioBufferCount() <= 0) {
            bv3FS.getBytes(i11, this, i10, i12);
            return this;
        }
        ByteBuffer[] byteBufferArrNioBuffers = bv3FS.nioBuffers(i11, i12);
        for (ByteBuffer byteBuffer : byteBufferArrNioBuffers) {
            int iRemaining = byteBuffer.remaining();
            setBytes(i10, byteBuffer);
            i10 += iRemaining;
        }
        return this;
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public Bv3FS setInt(int i10, int i11) {
        sgCXktTD();
        zlPyDfl(i10, i11);
        return this;
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public Bv3FS setShort(int i10, int i11) {
        sgCXktTD();
        oFBLnx7(i10, i11);
        return this;
    }

    @Override // Aa.N1vNRFSd
    public void tV9jQB5() {
        ByteBuffer byteBuffer = this.cOkM2;
        if (byteBuffer == null) {
            return;
        }
        this.cOkM2 = null;
        if (this.lw3QOa) {
            return;
        }
        k85yoboL(byteBuffer);
    }

    @Override // Aa.Bv3FS
    public Bv3FS unwrap() {
        return null;
    }

    @Override // Aa.MY3jR
    public int wZvYQ(int i10) {
        return U080F.q1ORKN(this.cOkM2.getInt(i10));
    }

    public void wzitIAJ8(ByteBuffer byteBuffer, boolean z10) {
        ByteBuffer byteBuffer2;
        if (z10 && (byteBuffer2 = this.cOkM2) != null) {
            if (this.lw3QOa) {
                this.lw3QOa = false;
            } else {
                k85yoboL(byteBuffer2);
            }
        }
        this.cOkM2 = byteBuffer;
        this.sRtu3PUY = null;
        this.ytgMq = byteBuffer.remaining();
    }

    public void yeAakhkZ(int i10, byte[] bArr, int i11, int i12, boolean z10) {
        supclA(i10, i12, i11, bArr.length);
        (z10 ? internalNioBuffer(i10, i12) : (ByteBuffer) this.cOkM2.duplicate().clear().position(i10).limit(i10 + i12)).get(bArr, i11, i12);
    }

    @Override // Aa.MY3jR
    public void zlPyDfl(int i10, int i11) {
        this.cOkM2.putInt(i10, i11);
    }

    public CWlPQz9u(VVpVRy vVpVRy, int i10, int i11, boolean z10) {
        super(i11);
        p269io.netty.util.internal.VVpVRy.eLbhX59K(vVpVRy, "alloc");
        p269io.netty.util.internal.VVpVRy.oZ7qYn(i10, COsHXoE.ztUqGveCPfEk);
        p269io.netty.util.internal.VVpVRy.oZ7qYn(i11, "maxCapacity");
        if (i10 > i11) {
            throw new IllegalArgumentException(String.format("initialCapacity(%d) > maxCapacity(%d)", Integer.valueOf(i10), Integer.valueOf(i11)));
        }
        this.xnFvJEz = vVpVRy;
        wzitIAJ8(jQ1un5PA(i10), false);
        this.qLTwSRg = z10;
    }

    @Override // Aa.Bv3FS
    public Bv3FS capacity(int i10) {
        rCZ0V(i10);
        int i11 = this.ytgMq;
        if (i10 == i11) {
            return this;
        }
        if (i10 <= i11) {
            bJd1xA(i10);
            i11 = i10;
        }
        ByteBuffer byteBuffer = this.cOkM2;
        ByteBuffer byteBufferJQ1un5PA = jQ1un5PA(i10);
        byteBuffer.position(0).limit(i11);
        byteBufferJQ1un5PA.position(0).limit(i11);
        byteBufferJQ1un5PA.put(byteBuffer).clear();
        wzitIAJ8(byteBufferJQ1un5PA, true);
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS setBytes(int i10, byte[] bArr, int i11, int i12) {
        cNOKsX(i10, i12, i11, bArr.length);
        internalNioBuffer(i10, i12).put(bArr, i11, i12);
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS getBytes(int i10, byte[] bArr, int i11, int i12) {
        yeAakhkZ(i10, bArr, i11, i12, false);
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS setBytes(int i10, ByteBuffer byteBuffer) {
        sgCXktTD();
        if (byteBuffer == this.sRtu3PUY) {
            byteBuffer = byteBuffer.duplicate();
        }
        internalNioBuffer(i10, byteBuffer.remaining()).put(byteBuffer);
        return this;
    }
}
