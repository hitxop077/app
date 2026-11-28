package Aa;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class DrXCNOo9 extends Bv3FS {
    protected final Bv3FS buf;

    public DrXCNOo9(Bv3FS bv3FS) {
        this.buf = (Bv3FS) p269io.netty.util.internal.VVpVRy.eLbhX59K(bv3FS, "buf");
    }

    @Override // Aa.Bv3FS
    public final VVpVRy alloc() {
        return this.buf.alloc();
    }

    @Override // Aa.Bv3FS
    public byte[] array() {
        return this.buf.array();
    }

    @Override // Aa.Bv3FS
    public int arrayOffset() {
        return this.buf.arrayOffset();
    }

    @Override // Aa.Bv3FS
    public final int capacity() {
        return this.buf.capacity();
    }

    @Override // Aa.Bv3FS
    public Bv3FS copy(int i10, int i11) {
        return this.buf.copy(i10, i11);
    }

    @Override // Aa.Bv3FS
    public Bv3FS discardSomeReadBytes() {
        this.buf.discardSomeReadBytes();
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS duplicate() {
        return this.buf.duplicate();
    }

    @Override // Aa.Bv3FS
    public boolean equals(Object obj) {
        return this.buf.equals(obj);
    }

    @Override // Aa.Bv3FS
    public byte getByte(int i10) {
        return this.buf.getByte(i10);
    }

    @Override // Aa.Bv3FS
    public Bv3FS getBytes(int i10, Bv3FS bv3FS, int i11, int i12) {
        this.buf.getBytes(i10, bv3FS, i11, i12);
        return this;
    }

    @Override // Aa.Bv3FS
    public int getInt(int i10) {
        return this.buf.getInt(i10);
    }

    @Override // Aa.Bv3FS
    public int getIntLE(int i10) {
        return this.buf.getIntLE(i10);
    }

    @Override // Aa.Bv3FS
    public long getLong(int i10) {
        return this.buf.getLong(i10);
    }

    @Override // Aa.Bv3FS
    public int getMedium(int i10) {
        return this.buf.getMedium(i10);
    }

    @Override // Aa.Bv3FS
    public short getShort(int i10) {
        return this.buf.getShort(i10);
    }

    @Override // Aa.Bv3FS
    public short getShortLE(int i10) {
        return this.buf.getShortLE(i10);
    }

    @Override // Aa.Bv3FS
    public short getUnsignedByte(int i10) {
        return this.buf.getUnsignedByte(i10);
    }

    @Override // Aa.Bv3FS
    public long getUnsignedInt(int i10) {
        return this.buf.getUnsignedInt(i10);
    }

    @Override // Aa.Bv3FS
    public long getUnsignedIntLE(int i10) {
        return this.buf.getUnsignedIntLE(i10);
    }

    @Override // Aa.Bv3FS
    public int getUnsignedMedium(int i10) {
        return this.buf.getUnsignedMedium(i10);
    }

    @Override // Aa.Bv3FS
    public int getUnsignedShort(int i10) {
        return this.buf.getUnsignedShort(i10);
    }

    @Override // Aa.Bv3FS
    public boolean hasArray() {
        return this.buf.hasArray();
    }

    @Override // Aa.Bv3FS
    public final boolean hasMemoryAddress() {
        return this.buf.hasMemoryAddress();
    }

    @Override // Aa.Bv3FS
    public int hashCode() {
        return this.buf.hashCode();
    }

    @Override // Aa.Bv3FS
    public ByteBuffer internalNioBuffer(int i10, int i11) {
        return this.buf.internalNioBuffer(i10, i11);
    }

    @Override // Aa.Bv3FS
    public final boolean isAccessible() {
        return this.buf.isAccessible();
    }

    @Override // Aa.Bv3FS
    public boolean isContiguous() {
        return this.buf.isContiguous();
    }

    @Override // Aa.Bv3FS
    public final boolean isDirect() {
        return this.buf.isDirect();
    }

    @Override // Aa.Bv3FS
    public boolean isReadOnly() {
        return this.buf.isReadOnly();
    }

    @Override // Aa.Bv3FS
    public final boolean isReadable() {
        return this.buf.isReadable();
    }

    @Override // Aa.Bv3FS
    public final Bv3FS markReaderIndex() {
        this.buf.markReaderIndex();
        return this;
    }

    @Override // Aa.Bv3FS
    public final int maxCapacity() {
        return this.buf.maxCapacity();
    }

    @Override // Aa.Bv3FS
    public int maxFastWritableBytes() {
        return this.buf.maxFastWritableBytes();
    }

    @Override // Aa.Bv3FS
    public final int maxWritableBytes() {
        return this.buf.maxWritableBytes();
    }

    @Override // Aa.Bv3FS
    public final long memoryAddress() {
        return this.buf.memoryAddress();
    }

    @Override // Aa.Bv3FS
    public ByteBuffer nioBuffer() {
        return this.buf.nioBuffer();
    }

    @Override // Aa.Bv3FS
    public int nioBufferCount() {
        return this.buf.nioBufferCount();
    }

    @Override // Aa.Bv3FS
    public ByteBuffer[] nioBuffers(int i10, int i11) {
        return this.buf.nioBuffers(i10, i11);
    }

    @Override // Aa.Bv3FS
    public final ByteOrder order() {
        return this.buf.order();
    }

    @Override // Aa.Bv3FS
    public int readInt() {
        return this.buf.readInt();
    }

    @Override // Aa.Bv3FS
    public short readShort() {
        return this.buf.readShort();
    }

    @Override // Aa.Bv3FS
    public short readUnsignedByte() {
        return this.buf.readUnsignedByte();
    }

    @Override // Aa.Bv3FS
    public long readUnsignedInt() {
        return this.buf.readUnsignedInt();
    }

    @Override // Aa.Bv3FS
    public int readUnsignedShort() {
        return this.buf.readUnsignedShort();
    }

    @Override // Aa.Bv3FS
    public final int readableBytes() {
        return this.buf.readableBytes();
    }

    @Override // Aa.Bv3FS
    public final int readerIndex() {
        return this.buf.readerIndex();
    }

    @Override // p269io.netty.util.JmXmcSi
    public final int refCnt() {
        return this.buf.refCnt();
    }

    @Override // p269io.netty.util.JmXmcSi
    public boolean release() {
        return this.buf.release();
    }

    @Override // Aa.Bv3FS
    public final Bv3FS resetReaderIndex() {
        this.buf.resetReaderIndex();
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS retainedDuplicate() {
        return this.buf.retainedDuplicate();
    }

    @Override // Aa.Bv3FS
    public Bv3FS setByte(int i10, int i11) {
        this.buf.setByte(i10, i11);
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS setBytes(int i10, Bv3FS bv3FS, int i11, int i12) {
        this.buf.setBytes(i10, bv3FS, i11, i12);
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS setIndex(int i10, int i11) {
        this.buf.setIndex(i10, i11);
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS setInt(int i10, int i11) {
        this.buf.setInt(i10, i11);
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS setShort(int i10, int i11) {
        this.buf.setShort(i10, i11);
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS skipBytes(int i10) {
        this.buf.skipBytes(i10);
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS slice() {
        return this.buf.slice();
    }

    @Override // Aa.Bv3FS
    public String toString(int i10, int i11, Charset charset) {
        return this.buf.toString(i10, i11, charset);
    }

    @Override // Aa.Bv3FS
    public final Bv3FS unwrap() {
        return this.buf;
    }

    @Override // Aa.Bv3FS
    public final int writableBytes() {
        return this.buf.writableBytes();
    }

    @Override // Aa.Bv3FS
    public Bv3FS writeByte(int i10) {
        this.buf.writeByte(i10);
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS writeBytes(Bv3FS bv3FS) {
        this.buf.writeBytes(bv3FS);
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS writeInt(int i10) {
        this.buf.writeInt(i10);
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS writeShort(int i10) {
        this.buf.writeShort(i10);
        return this;
    }

    @Override // Aa.Bv3FS
    public final int writerIndex() {
        return this.buf.writerIndex();
    }

    @Override // Aa.Bv3FS
    public Bv3FS capacity(int i10) {
        this.buf.capacity(i10);
        return this;
    }

    @Override // java.lang.Comparable
    public int compareTo(Bv3FS bv3FS) {
        return this.buf.compareTo(bv3FS);
    }

    @Override // Aa.Bv3FS
    public Bv3FS getBytes(int i10, byte[] bArr) {
        this.buf.getBytes(i10, bArr);
        return this;
    }

    @Override // Aa.Bv3FS
    public final boolean isReadable(int i10) {
        return this.buf.isReadable(i10);
    }

    @Override // Aa.Bv3FS
    public ByteBuffer nioBuffer(int i10, int i11) {
        return this.buf.nioBuffer(i10, i11);
    }

    @Override // Aa.Bv3FS
    public Bv3FS order(ByteOrder byteOrder) {
        return this.buf.order(byteOrder);
    }

    @Override // Aa.Bv3FS
    public final Bv3FS readerIndex(int i10) {
        this.buf.readerIndex(i10);
        return this;
    }

    @Override // p269io.netty.util.JmXmcSi
    public boolean release(int i10) {
        return this.buf.release(i10);
    }

    @Override // Aa.Bv3FS
    public Bv3FS setBytes(int i10, byte[] bArr, int i11, int i12) {
        this.buf.setBytes(i10, bArr, i11, i12);
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS slice(int i10, int i11) {
        return this.buf.slice(i10, i11);
    }

    @Override // Aa.Bv3FS
    public String toString() {
        return p269io.netty.util.internal.H8UuVVi.rjljd6i(this) + '(' + this.buf.toString() + ')';
    }

    @Override // Aa.Bv3FS
    public Bv3FS writeBytes(Bv3FS bv3FS, int i10, int i11) {
        this.buf.writeBytes(bv3FS, i10, i11);
        return this;
    }

    @Override // Aa.Bv3FS
    public final Bv3FS writerIndex(int i10) {
        this.buf.writerIndex(i10);
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS getBytes(int i10, byte[] bArr, int i11, int i12) {
        this.buf.getBytes(i10, bArr, i11, i12);
        return this;
    }

    @Override // p269io.netty.util.JmXmcSi
    public Bv3FS retain(int i10) {
        this.buf.retain(i10);
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS setBytes(int i10, ByteBuffer byteBuffer) {
        this.buf.setBytes(i10, byteBuffer);
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS writeBytes(byte[] bArr) {
        this.buf.writeBytes(bArr);
        return this;
    }

    @Override // p269io.netty.util.JmXmcSi
    public Bv3FS retain() {
        this.buf.retain();
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS writeBytes(byte[] bArr, int i10, int i11) {
        this.buf.writeBytes(bArr, i10, i11);
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS writeBytes(ByteBuffer byteBuffer) {
        this.buf.writeBytes(byteBuffer);
        return this;
    }
}
