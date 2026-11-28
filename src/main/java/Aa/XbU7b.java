package Aa;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class XbU7b extends RFQ3AA8 {
    public final Bv3FS i2VlO;
    public final int zigsCJW;

    public XbU7b(Bv3FS bv3FS, int i10, int i11) {
        super(i11);
        ixFdeR(i10, i11, bv3FS);
        if (bv3FS instanceof XbU7b) {
            XbU7b xbU7b = (XbU7b) bv3FS;
            this.i2VlO = xbU7b.i2VlO;
            this.zigsCJW = xbU7b.zigsCJW + i10;
        } else if (bv3FS instanceof Gyx10a) {
            this.i2VlO = bv3FS.unwrap();
            this.zigsCJW = i10;
        } else {
            this.i2VlO = bv3FS;
            this.zigsCJW = i10;
        }
        nCkWf(i11);
        writerIndex(i11);
    }

    public static void ixFdeR(int i10, int i11, Bv3FS bv3FS) {
        if (p269io.netty.util.internal.Lx1jI.aXYSYCVY(i10, i11, bv3FS.capacity())) {
            throw new IndexOutOfBoundsException(bv3FS + ".slice(" + i10 + ", " + i11 + ')');
        }
    }

    @Override // Aa.Bv3FS
    public VVpVRy alloc() {
        return unwrap().alloc();
    }

    @Override // Aa.Bv3FS
    public byte[] array() {
        return unwrap().array();
    }

    @Override // Aa.Bv3FS
    public int arrayOffset() {
        return yeAakhkZ(unwrap().arrayOffset());
    }

    @Override // Aa.Bv3FS
    public Bv3FS capacity(int i10) {
        throw new UnsupportedOperationException("sliced buffer");
    }

    @Override // Aa.Bv3FS
    public Bv3FS copy(int i10, int i11) {
        e13FQ6(i10, i11);
        return unwrap().copy(yeAakhkZ(i10), i11);
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public Bv3FS duplicate() {
        return slice(0, capacity()).setIndex(readerIndex(), writerIndex());
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public byte getByte(int i10) {
        e13FQ6(i10, 1);
        return unwrap().getByte(yeAakhkZ(i10));
    }

    @Override // Aa.Bv3FS
    public Bv3FS getBytes(int i10, Bv3FS bv3FS, int i11, int i12) {
        e13FQ6(i10, i12);
        unwrap().getBytes(yeAakhkZ(i10), bv3FS, i11, i12);
        return this;
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public int getInt(int i10) {
        e13FQ6(i10, 4);
        return unwrap().getInt(yeAakhkZ(i10));
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public int getIntLE(int i10) {
        e13FQ6(i10, 4);
        return unwrap().getIntLE(yeAakhkZ(i10));
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public long getLong(int i10) {
        e13FQ6(i10, 8);
        return unwrap().getLong(yeAakhkZ(i10));
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public short getShort(int i10) {
        e13FQ6(i10, 2);
        return unwrap().getShort(yeAakhkZ(i10));
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public short getShortLE(int i10) {
        e13FQ6(i10, 2);
        return unwrap().getShortLE(yeAakhkZ(i10));
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public int getUnsignedMedium(int i10) {
        e13FQ6(i10, 3);
        return unwrap().getUnsignedMedium(yeAakhkZ(i10));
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
    public boolean isDirect() {
        return unwrap().isDirect();
    }

    @Override // Aa.Bv3FS
    public long memoryAddress() {
        return unwrap().memoryAddress() + ((long) this.zigsCJW);
    }

    @Override // Aa.RFQ3AA8, Aa.Bv3FS
    public ByteBuffer nioBuffer(int i10, int i11) {
        e13FQ6(i10, i11);
        return unwrap().nioBuffer(yeAakhkZ(i10), i11);
    }

    @Override // Aa.Bv3FS
    public int nioBufferCount() {
        return unwrap().nioBufferCount();
    }

    @Override // Aa.Bv3FS
    public ByteBuffer[] nioBuffers(int i10, int i11) {
        e13FQ6(i10, i11);
        return unwrap().nioBuffers(yeAakhkZ(i10), i11);
    }

    @Override // Aa.Bv3FS
    public ByteOrder order() {
        return unwrap().order();
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public Bv3FS retainedDuplicate() {
        return o2Yc6s8(0, capacity()).setIndex(readerIndex(), writerIndex());
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public Bv3FS setByte(int i10, int i11) {
        e13FQ6(i10, 1);
        unwrap().setByte(yeAakhkZ(i10), i11);
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS setBytes(int i10, byte[] bArr, int i11, int i12) {
        e13FQ6(i10, i12);
        unwrap().setBytes(yeAakhkZ(i10), bArr, i11, i12);
        return this;
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public Bv3FS setInt(int i10, int i11) {
        e13FQ6(i10, 4);
        unwrap().setInt(yeAakhkZ(i10), i11);
        return this;
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public Bv3FS setShort(int i10, int i11) {
        e13FQ6(i10, 2);
        unwrap().setShort(yeAakhkZ(i10), i11);
        return this;
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public Bv3FS slice(int i10, int i11) {
        e13FQ6(i10, i11);
        return unwrap().slice(yeAakhkZ(i10), i11);
    }

    @Override // Aa.Bv3FS
    public Bv3FS unwrap() {
        return this.i2VlO;
    }

    public final int yeAakhkZ(int i10) {
        return i10 + this.zigsCJW;
    }

    @Override // Aa.Bv3FS
    public Bv3FS getBytes(int i10, byte[] bArr, int i11, int i12) {
        e13FQ6(i10, i12);
        unwrap().getBytes(yeAakhkZ(i10), bArr, i11, i12);
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS setBytes(int i10, Bv3FS bv3FS, int i11, int i12) {
        e13FQ6(i10, i12);
        unwrap().setBytes(yeAakhkZ(i10), bv3FS, i11, i12);
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS setBytes(int i10, ByteBuffer byteBuffer) {
        e13FQ6(i10, byteBuffer.remaining());
        unwrap().setBytes(yeAakhkZ(i10), byteBuffer);
        return this;
    }

    public void nCkWf(int i10) {
    }
}
