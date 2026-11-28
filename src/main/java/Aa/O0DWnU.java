package Aa;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import kotlin.UShort;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class O0DWnU extends Bv3FS {
    public final Bv3FS njNibPNp;
    public final ByteOrder vo5p9AUA;

    public O0DWnU(Bv3FS bv3FS) {
        this.njNibPNp = (Bv3FS) p269io.netty.util.internal.VVpVRy.eLbhX59K(bv3FS, "buf");
        ByteOrder byteOrderOrder = bv3FS.order();
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        if (byteOrderOrder == byteOrder) {
            this.vo5p9AUA = ByteOrder.LITTLE_ENDIAN;
        } else {
            this.vo5p9AUA = byteOrder;
        }
    }

    @Override // Aa.Bv3FS
    public VVpVRy alloc() {
        return this.njNibPNp.alloc();
    }

    @Override // Aa.Bv3FS
    public byte[] array() {
        return this.njNibPNp.array();
    }

    @Override // Aa.Bv3FS
    public int arrayOffset() {
        return this.njNibPNp.arrayOffset();
    }

    @Override // Aa.Bv3FS
    public int capacity() {
        return this.njNibPNp.capacity();
    }

    @Override // Aa.Bv3FS
    public Bv3FS copy(int i10, int i11) {
        return this.njNibPNp.copy(i10, i11).order(this.vo5p9AUA);
    }

    @Override // Aa.Bv3FS
    public Bv3FS discardSomeReadBytes() {
        this.njNibPNp.discardSomeReadBytes();
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS duplicate() {
        return this.njNibPNp.duplicate().order(this.vo5p9AUA);
    }

    @Override // Aa.Bv3FS
    public boolean equals(Object obj) {
        if (obj instanceof Bv3FS) {
            return U080F.rjljd6i(this, (Bv3FS) obj);
        }
        return false;
    }

    @Override // Aa.Bv3FS
    public byte getByte(int i10) {
        return this.njNibPNp.getByte(i10);
    }

    @Override // Aa.Bv3FS
    public Bv3FS getBytes(int i10, Bv3FS bv3FS, int i11, int i12) {
        this.njNibPNp.getBytes(i10, bv3FS, i11, i12);
        return this;
    }

    @Override // Aa.Bv3FS
    public int getInt(int i10) {
        return U080F.q1ORKN(this.njNibPNp.getInt(i10));
    }

    @Override // Aa.Bv3FS
    public int getIntLE(int i10) {
        return this.njNibPNp.getIntLE(i10);
    }

    @Override // Aa.Bv3FS
    public long getLong(int i10) {
        return U080F.uTIfLNK0(this.njNibPNp.getLong(i10));
    }

    @Override // Aa.Bv3FS
    public int getMedium(int i10) {
        return U080F.uYRSwDm(this.njNibPNp.getMedium(i10));
    }

    @Override // Aa.Bv3FS
    public short getShort(int i10) {
        return U080F.yxejkub(this.njNibPNp.getShort(i10));
    }

    @Override // Aa.Bv3FS
    public short getShortLE(int i10) {
        return this.njNibPNp.getShortLE(i10);
    }

    @Override // Aa.Bv3FS
    public short getUnsignedByte(int i10) {
        return this.njNibPNp.getUnsignedByte(i10);
    }

    @Override // Aa.Bv3FS
    public long getUnsignedInt(int i10) {
        return ((long) getInt(i10)) & 4294967295L;
    }

    @Override // Aa.Bv3FS
    public long getUnsignedIntLE(int i10) {
        return ((long) getIntLE(i10)) & 4294967295L;
    }

    @Override // Aa.Bv3FS
    public int getUnsignedMedium(int i10) {
        return getMedium(i10) & 16777215;
    }

    @Override // Aa.Bv3FS
    public int getUnsignedShort(int i10) {
        return getShort(i10) & UShort.MAX_VALUE;
    }

    @Override // Aa.Bv3FS
    public boolean hasArray() {
        return this.njNibPNp.hasArray();
    }

    @Override // Aa.Bv3FS
    public boolean hasMemoryAddress() {
        return this.njNibPNp.hasMemoryAddress();
    }

    @Override // Aa.Bv3FS
    public int hashCode() {
        return this.njNibPNp.hashCode();
    }

    @Override // Aa.Bv3FS
    public ByteBuffer internalNioBuffer(int i10, int i11) {
        return nioBuffer(i10, i11);
    }

    @Override // Aa.Bv3FS
    public final boolean isAccessible() {
        return this.njNibPNp.isAccessible();
    }

    @Override // Aa.Bv3FS
    public boolean isContiguous() {
        return this.njNibPNp.isContiguous();
    }

    @Override // Aa.Bv3FS
    public boolean isDirect() {
        return this.njNibPNp.isDirect();
    }

    @Override // Aa.Bv3FS
    public boolean isReadOnly() {
        return this.njNibPNp.isReadOnly();
    }

    @Override // Aa.Bv3FS
    public boolean isReadable() {
        return this.njNibPNp.isReadable();
    }

    @Override // Aa.Bv3FS
    public Bv3FS markReaderIndex() {
        this.njNibPNp.markReaderIndex();
        return this;
    }

    @Override // Aa.Bv3FS
    public int maxCapacity() {
        return this.njNibPNp.maxCapacity();
    }

    @Override // Aa.Bv3FS
    public int maxFastWritableBytes() {
        return this.njNibPNp.maxFastWritableBytes();
    }

    @Override // Aa.Bv3FS
    public int maxWritableBytes() {
        return this.njNibPNp.maxWritableBytes();
    }

    @Override // Aa.Bv3FS
    public long memoryAddress() {
        return this.njNibPNp.memoryAddress();
    }

    @Override // Aa.Bv3FS
    public ByteBuffer nioBuffer() {
        return this.njNibPNp.nioBuffer().order(this.vo5p9AUA);
    }

    @Override // Aa.Bv3FS
    public int nioBufferCount() {
        return this.njNibPNp.nioBufferCount();
    }

    @Override // Aa.Bv3FS
    public ByteBuffer[] nioBuffers(int i10, int i11) {
        ByteBuffer[] byteBufferArrNioBuffers = this.njNibPNp.nioBuffers(i10, i11);
        for (int i12 = 0; i12 < byteBufferArrNioBuffers.length; i12++) {
            byteBufferArrNioBuffers[i12] = byteBufferArrNioBuffers[i12].order(this.vo5p9AUA);
        }
        return byteBufferArrNioBuffers;
    }

    @Override // Aa.Bv3FS
    public ByteOrder order() {
        return this.vo5p9AUA;
    }

    @Override // Aa.Bv3FS
    public int readInt() {
        return U080F.q1ORKN(this.njNibPNp.readInt());
    }

    @Override // Aa.Bv3FS
    public short readShort() {
        return U080F.yxejkub(this.njNibPNp.readShort());
    }

    @Override // Aa.Bv3FS
    public short readUnsignedByte() {
        return this.njNibPNp.readUnsignedByte();
    }

    @Override // Aa.Bv3FS
    public long readUnsignedInt() {
        return ((long) readInt()) & 4294967295L;
    }

    @Override // Aa.Bv3FS
    public int readUnsignedShort() {
        return readShort() & UShort.MAX_VALUE;
    }

    @Override // Aa.Bv3FS
    public int readableBytes() {
        return this.njNibPNp.readableBytes();
    }

    @Override // Aa.Bv3FS
    public int readerIndex() {
        return this.njNibPNp.readerIndex();
    }

    @Override // p269io.netty.util.JmXmcSi
    public int refCnt() {
        return this.njNibPNp.refCnt();
    }

    @Override // p269io.netty.util.JmXmcSi
    public boolean release() {
        return this.njNibPNp.release();
    }

    @Override // Aa.Bv3FS
    public Bv3FS resetReaderIndex() {
        this.njNibPNp.resetReaderIndex();
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS retainedDuplicate() {
        return this.njNibPNp.retainedDuplicate().order(this.vo5p9AUA);
    }

    @Override // Aa.Bv3FS
    public Bv3FS setByte(int i10, int i11) {
        this.njNibPNp.setByte(i10, i11);
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS setBytes(int i10, Bv3FS bv3FS, int i11, int i12) {
        this.njNibPNp.setBytes(i10, bv3FS, i11, i12);
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS setIndex(int i10, int i11) {
        this.njNibPNp.setIndex(i10, i11);
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS setInt(int i10, int i11) {
        this.njNibPNp.setInt(i10, U080F.q1ORKN(i11));
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS setShort(int i10, int i11) {
        this.njNibPNp.setShort(i10, U080F.yxejkub((short) i11));
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS skipBytes(int i10) {
        this.njNibPNp.skipBytes(i10);
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS slice() {
        return this.njNibPNp.slice().order(this.vo5p9AUA);
    }

    @Override // Aa.Bv3FS
    public String toString(int i10, int i11, Charset charset) {
        return this.njNibPNp.toString(i10, i11, charset);
    }

    @Override // Aa.Bv3FS
    public Bv3FS unwrap() {
        return this.njNibPNp;
    }

    @Override // Aa.Bv3FS
    public int writableBytes() {
        return this.njNibPNp.writableBytes();
    }

    @Override // Aa.Bv3FS
    public Bv3FS writeByte(int i10) {
        this.njNibPNp.writeByte(i10);
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS writeBytes(Bv3FS bv3FS) {
        this.njNibPNp.writeBytes(bv3FS);
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS writeInt(int i10) {
        this.njNibPNp.writeInt(U080F.q1ORKN(i10));
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS writeShort(int i10) {
        this.njNibPNp.writeShort(U080F.yxejkub((short) i10));
        return this;
    }

    @Override // Aa.Bv3FS
    public int writerIndex() {
        return this.njNibPNp.writerIndex();
    }

    @Override // Aa.Bv3FS
    public Bv3FS capacity(int i10) {
        this.njNibPNp.capacity(i10);
        return this;
    }

    @Override // java.lang.Comparable
    public int compareTo(Bv3FS bv3FS) {
        return U080F.aXYSYCVY(this, bv3FS);
    }

    @Override // Aa.Bv3FS
    public Bv3FS getBytes(int i10, byte[] bArr) {
        this.njNibPNp.getBytes(i10, bArr);
        return this;
    }

    @Override // Aa.Bv3FS
    public boolean isReadable(int i10) {
        return this.njNibPNp.isReadable(i10);
    }

    @Override // Aa.Bv3FS
    public ByteBuffer nioBuffer(int i10, int i11) {
        return this.njNibPNp.nioBuffer(i10, i11).order(this.vo5p9AUA);
    }

    @Override // Aa.Bv3FS
    public Bv3FS order(ByteOrder byteOrder) {
        return p269io.netty.util.internal.VVpVRy.eLbhX59K(byteOrder, "endianness") == this.vo5p9AUA ? this : this.njNibPNp;
    }

    @Override // Aa.Bv3FS
    public Bv3FS readerIndex(int i10) {
        this.njNibPNp.readerIndex(i10);
        return this;
    }

    @Override // p269io.netty.util.JmXmcSi
    public boolean release(int i10) {
        return this.njNibPNp.release(i10);
    }

    @Override // Aa.Bv3FS
    public Bv3FS setBytes(int i10, byte[] bArr, int i11, int i12) {
        this.njNibPNp.setBytes(i10, bArr, i11, i12);
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS slice(int i10, int i11) {
        return this.njNibPNp.slice(i10, i11).order(this.vo5p9AUA);
    }

    @Override // Aa.Bv3FS
    public String toString() {
        return "Swapped(" + this.njNibPNp + ')';
    }

    @Override // Aa.Bv3FS
    public Bv3FS writeBytes(Bv3FS bv3FS, int i10, int i11) {
        this.njNibPNp.writeBytes(bv3FS, i10, i11);
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS writerIndex(int i10) {
        this.njNibPNp.writerIndex(i10);
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS getBytes(int i10, byte[] bArr, int i11, int i12) {
        this.njNibPNp.getBytes(i10, bArr, i11, i12);
        return this;
    }

    @Override // p269io.netty.util.JmXmcSi
    public Bv3FS retain() {
        this.njNibPNp.retain();
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS setBytes(int i10, ByteBuffer byteBuffer) {
        this.njNibPNp.setBytes(i10, byteBuffer);
        return this;
    }

    @Override // p269io.netty.util.JmXmcSi
    public Bv3FS touch() {
        this.njNibPNp.touch();
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS writeBytes(byte[] bArr) {
        this.njNibPNp.writeBytes(bArr);
        return this;
    }

    @Override // p269io.netty.util.JmXmcSi
    public Bv3FS retain(int i10) {
        this.njNibPNp.retain(i10);
        return this;
    }

    @Override // p269io.netty.util.JmXmcSi
    public Bv3FS touch(Object obj) {
        this.njNibPNp.touch(obj);
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS writeBytes(byte[] bArr, int i10, int i11) {
        this.njNibPNp.writeBytes(bArr, i10, i11);
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS writeBytes(ByteBuffer byteBuffer) {
        this.njNibPNp.writeBytes(byteBuffer);
        return this;
    }
}
