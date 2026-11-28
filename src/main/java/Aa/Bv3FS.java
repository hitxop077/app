package Aa;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class Bv3FS implements p269io.netty.util.JmXmcSi, Comparable {
    public abstract VVpVRy alloc();

    public abstract byte[] array();

    public abstract int arrayOffset();

    public abstract int capacity();

    public abstract Bv3FS capacity(int i10);

    public abstract int compareTo(Bv3FS bv3FS);

    public abstract Bv3FS copy(int i10, int i11);

    public abstract Bv3FS discardSomeReadBytes();

    public abstract Bv3FS duplicate();

    public abstract boolean equals(Object obj);

    public abstract byte getByte(int i10);

    public abstract Bv3FS getBytes(int i10, Bv3FS bv3FS, int i11, int i12);

    public abstract Bv3FS getBytes(int i10, byte[] bArr);

    public abstract Bv3FS getBytes(int i10, byte[] bArr, int i11, int i12);

    public abstract int getInt(int i10);

    public abstract int getIntLE(int i10);

    public abstract long getLong(int i10);

    public abstract int getMedium(int i10);

    public abstract short getShort(int i10);

    public abstract short getShortLE(int i10);

    public abstract short getUnsignedByte(int i10);

    public abstract long getUnsignedInt(int i10);

    public abstract long getUnsignedIntLE(int i10);

    public abstract int getUnsignedMedium(int i10);

    public abstract int getUnsignedShort(int i10);

    public abstract boolean hasArray();

    public abstract boolean hasMemoryAddress();

    public abstract int hashCode();

    public abstract ByteBuffer internalNioBuffer(int i10, int i11);

    public boolean isAccessible() {
        return refCnt() != 0;
    }

    public boolean isContiguous() {
        return false;
    }

    public abstract boolean isDirect();

    public abstract boolean isReadOnly();

    public abstract boolean isReadable();

    public abstract boolean isReadable(int i10);

    public abstract Bv3FS markReaderIndex();

    public abstract int maxCapacity();

    public int maxFastWritableBytes() {
        return writableBytes();
    }

    public abstract int maxWritableBytes();

    public abstract long memoryAddress();

    public abstract ByteBuffer nioBuffer();

    public abstract ByteBuffer nioBuffer(int i10, int i11);

    public abstract int nioBufferCount();

    public abstract ByteBuffer[] nioBuffers(int i10, int i11);

    public abstract Bv3FS order(ByteOrder byteOrder);

    public abstract ByteOrder order();

    public abstract int readInt();

    public abstract short readShort();

    public abstract short readUnsignedByte();

    public abstract long readUnsignedInt();

    public abstract int readUnsignedShort();

    public abstract int readableBytes();

    public abstract int readerIndex();

    public abstract Bv3FS readerIndex(int i10);

    public abstract Bv3FS resetReaderIndex();

    @Override // p269io.netty.util.JmXmcSi
    public abstract Bv3FS retain();

    @Override // p269io.netty.util.JmXmcSi
    public abstract Bv3FS retain(int i10);

    public abstract Bv3FS retainedDuplicate();

    public abstract Bv3FS setByte(int i10, int i11);

    public abstract Bv3FS setBytes(int i10, Bv3FS bv3FS, int i11, int i12);

    public abstract Bv3FS setBytes(int i10, ByteBuffer byteBuffer);

    public abstract Bv3FS setBytes(int i10, byte[] bArr, int i11, int i12);

    public abstract Bv3FS setIndex(int i10, int i11);

    public abstract Bv3FS setInt(int i10, int i11);

    public abstract Bv3FS setShort(int i10, int i11);

    public abstract Bv3FS skipBytes(int i10);

    public abstract Bv3FS slice();

    public abstract Bv3FS slice(int i10, int i11);

    public abstract String toString();

    public abstract String toString(int i10, int i11, Charset charset);

    @Override // p269io.netty.util.JmXmcSi
    public abstract Bv3FS touch();

    @Override // p269io.netty.util.JmXmcSi
    public abstract Bv3FS touch(Object obj);

    public abstract Bv3FS unwrap();

    public abstract int writableBytes();

    public abstract Bv3FS writeByte(int i10);

    public abstract Bv3FS writeBytes(Bv3FS bv3FS);

    public abstract Bv3FS writeBytes(Bv3FS bv3FS, int i10, int i11);

    public abstract Bv3FS writeBytes(ByteBuffer byteBuffer);

    public abstract Bv3FS writeBytes(byte[] bArr);

    public abstract Bv3FS writeBytes(byte[] bArr, int i10, int i11);

    public abstract Bv3FS writeInt(int i10);

    public abstract Bv3FS writeShort(int i10);

    public abstract int writerIndex();

    public abstract Bv3FS writerIndex(int i10);
}
