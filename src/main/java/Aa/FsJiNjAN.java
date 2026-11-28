package Aa;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class FsJiNjAN extends N1vNRFSd {
    public byte[] cOkM2;
    public ByteBuffer sRtu3PUY;
    public final VVpVRy xnFvJEz;

    public FsJiNjAN(VVpVRy vVpVRy, int i10, int i11) {
        super(i11);
        if (i10 > i11) {
            throw new IllegalArgumentException(String.format("initialCapacity(%d) > maxCapacity(%d)", Integer.valueOf(i10), Integer.valueOf(i11)));
        }
        this.xnFvJEz = (VVpVRy) p269io.netty.util.internal.VVpVRy.eLbhX59K(vVpVRy, "alloc");
        ixFdeR(jQ1un5PA(i10));
        setIndex(0, 0);
    }

    private ByteBuffer pjLCAo() {
        ByteBuffer byteBuffer = this.sRtu3PUY;
        if (byteBuffer != null) {
            return byteBuffer;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(this.cOkM2);
        this.sRtu3PUY = byteBufferWrap;
        return byteBufferWrap;
    }

    @Override // Aa.MY3jR
    public long akPTh9t(int i10) {
        return O5Z56VT6.zDWsfFRp(this.cOkM2, i10);
    }

    @Override // Aa.Bv3FS
    public VVpVRy alloc() {
        return this.xnFvJEz;
    }

    @Override // Aa.Bv3FS
    public byte[] array() {
        sgCXktTD();
        return this.cOkM2;
    }

    @Override // Aa.Bv3FS
    public int arrayOffset() {
        return 0;
    }

    @Override // Aa.MY3jR
    public void baBvqf(int i10, int i11) {
        O5Z56VT6.oZ7qYn(this.cOkM2, i10, i11);
    }

    @Override // Aa.MY3jR
    public byte bzHsCEa(int i10) {
        return O5Z56VT6.eszJ2B0a(this.cOkM2, i10);
    }

    @Override // Aa.Bv3FS
    public int capacity() {
        return this.cOkM2.length;
    }

    @Override // Aa.Bv3FS
    public Bv3FS copy(int i10, int i11) {
        qCP0O(i10, i11);
        return alloc().heapBuffer(i11, maxCapacity()).writeBytes(this.cOkM2, i10, i11);
    }

    @Override // Aa.MY3jR
    public short dhljW(int i10) {
        return O5Z56VT6.osx7Pl0E(this.cOkM2, i10);
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public byte getByte(int i10) {
        sgCXktTD();
        return bzHsCEa(i10);
    }

    @Override // Aa.Bv3FS
    public Bv3FS getBytes(int i10, Bv3FS bv3FS, int i11, int i12) {
        supclA(i10, i12, i11, bv3FS.capacity());
        if (bv3FS.hasMemoryAddress() && p269io.netty.util.internal.U080F.sVizei()) {
            p269io.netty.util.internal.U080F.mTWLV(this.cOkM2, i10, bv3FS.memoryAddress() + ((long) i11), i12);
            return this;
        }
        if (bv3FS.hasArray()) {
            getBytes(i10, bv3FS.array(), bv3FS.arrayOffset() + i11, i12);
            return this;
        }
        bv3FS.setBytes(i11, this.cOkM2, i10, i12);
        return this;
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public int getInt(int i10) {
        sgCXktTD();
        return kOOHmYh(i10);
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public int getIntLE(int i10) {
        sgCXktTD();
        return wZvYQ(i10);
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
    public short getShortLE(int i10) {
        sgCXktTD();
        return dhljW(i10);
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public int getUnsignedMedium(int i10) {
        sgCXktTD();
        return pXVfQS(i10);
    }

    @Override // Aa.Bv3FS
    public boolean hasArray() {
        return true;
    }

    @Override // Aa.Bv3FS
    public boolean hasMemoryAddress() {
        return false;
    }

    @Override // Aa.Bv3FS
    public ByteBuffer internalNioBuffer(int i10, int i11) {
        qCP0O(i10, i11);
        return (ByteBuffer) pjLCAo().clear().position(i10).limit(i10 + i11);
    }

    @Override // Aa.Bv3FS
    public final boolean isContiguous() {
        return true;
    }

    @Override // Aa.Bv3FS
    public boolean isDirect() {
        return false;
    }

    public final void ixFdeR(byte[] bArr) {
        this.cOkM2 = bArr;
        this.sRtu3PUY = null;
    }

    public byte[] jQ1un5PA(int i10) {
        return new byte[i10];
    }

    @Override // Aa.MY3jR
    public int kOOHmYh(int i10) {
        return O5Z56VT6.aXYSYCVY(this.cOkM2, i10);
    }

    @Override // Aa.Bv3FS
    public long memoryAddress() {
        throw new UnsupportedOperationException();
    }

    @Override // Aa.Bv3FS
    public ByteBuffer nioBuffer(int i10, int i11) {
        sgCXktTD();
        return ByteBuffer.wrap(this.cOkM2, i10, i11).slice();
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
        O5Z56VT6.zPJpxWz(this.cOkM2, i10, i11);
    }

    @Override // Aa.MY3jR
    public short oqgjooY(int i10) {
        return O5Z56VT6.ivfTYNl(this.cOkM2, i10);
    }

    @Override // Aa.Bv3FS
    public ByteOrder order() {
        return ByteOrder.BIG_ENDIAN;
    }

    @Override // Aa.MY3jR
    public int pXVfQS(int i10) {
        return O5Z56VT6.dUI84(this.cOkM2, i10);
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
        if (bv3FS.hasMemoryAddress() && p269io.netty.util.internal.U080F.sVizei()) {
            p269io.netty.util.internal.U080F.yxejkub(bv3FS.memoryAddress() + ((long) i11), this.cOkM2, i10, i12);
            return this;
        }
        if (bv3FS.hasArray()) {
            setBytes(i10, bv3FS.array(), bv3FS.arrayOffset() + i11, i12);
            return this;
        }
        bv3FS.getBytes(i11, this.cOkM2, i10, i12);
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
        k85yoboL(this.cOkM2);
        this.cOkM2 = p269io.netty.util.internal.XbU7b.aXYSYCVY;
    }

    @Override // Aa.Bv3FS
    public Bv3FS unwrap() {
        return null;
    }

    @Override // Aa.MY3jR
    public int wZvYQ(int i10) {
        return O5Z56VT6.eLbhX59K(this.cOkM2, i10);
    }

    @Override // Aa.MY3jR
    public void zlPyDfl(int i10, int i11) {
        O5Z56VT6.rjljd6i(this.cOkM2, i10, i11);
    }

    @Override // Aa.Bv3FS
    public Bv3FS capacity(int i10) {
        rCZ0V(i10);
        byte[] bArr = this.cOkM2;
        int length = bArr.length;
        if (i10 == length) {
            return this;
        }
        if (i10 <= length) {
            bJd1xA(i10);
            length = i10;
        }
        byte[] bArrJQ1un5PA = jQ1un5PA(i10);
        System.arraycopy(bArr, 0, bArrJQ1un5PA, 0, length);
        ixFdeR(bArrJQ1un5PA);
        k85yoboL(bArr);
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS getBytes(int i10, byte[] bArr, int i11, int i12) {
        supclA(i10, i12, i11, bArr.length);
        System.arraycopy(this.cOkM2, i10, bArr, i11, i12);
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS setBytes(int i10, byte[] bArr, int i11, int i12) {
        cNOKsX(i10, i12, i11, bArr.length);
        System.arraycopy(bArr, i11, this.cOkM2, i10, i12);
        return this;
    }

    public FsJiNjAN(VVpVRy vVpVRy, byte[] bArr, int i10) {
        super(i10);
        p269io.netty.util.internal.VVpVRy.eLbhX59K(vVpVRy, "alloc");
        p269io.netty.util.internal.VVpVRy.eLbhX59K(bArr, "initialArray");
        if (bArr.length <= i10) {
            this.xnFvJEz = vVpVRy;
            ixFdeR(bArr);
            setIndex(0, bArr.length);
            return;
        }
        throw new IllegalArgumentException(String.format("initialCapacity(%d) > maxCapacity(%d)", Integer.valueOf(bArr.length), Integer.valueOf(i10)));
    }

    @Override // Aa.Bv3FS
    public Bv3FS setBytes(int i10, ByteBuffer byteBuffer) {
        sgCXktTD();
        byteBuffer.get(this.cOkM2, i10, byteBuffer.remaining());
        return this;
    }

    public void k85yoboL(byte[] bArr) {
    }
}
