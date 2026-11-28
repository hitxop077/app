package Aa;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class B7egvu extends VI3TfJlk {
    public final VI3TfJlk c7YX1WU9;

    public B7egvu(VI3TfJlk vI3TfJlk) {
        super(vI3TfJlk.alloc());
        this.c7YX1WU9 = vI3TfJlk;
    }

    @Override // Aa.VI3TfJlk, Aa.MY3jR
    public final long akPTh9t(int i10) {
        return this.c7YX1WU9.akPTh9t(i10);
    }

    @Override // Aa.VI3TfJlk, Aa.Bv3FS
    public final VVpVRy alloc() {
        return this.c7YX1WU9.alloc();
    }

    @Override // Aa.VI3TfJlk, Aa.Bv3FS
    public final byte[] array() {
        return this.c7YX1WU9.array();
    }

    @Override // Aa.VI3TfJlk, Aa.Bv3FS
    public final int arrayOffset() {
        return this.c7YX1WU9.arrayOffset();
    }

    @Override // Aa.VI3TfJlk, Aa.MY3jR
    public final void baBvqf(int i10, int i11) {
        this.c7YX1WU9.baBvqf(i10, i11);
    }

    @Override // Aa.VI3TfJlk, Aa.N1vNRFSd, p269io.netty.util.JmXmcSi
    /* JADX INFO: renamed from: bbHLTg0 */
    public VI3TfJlk touch(Object obj) {
        this.c7YX1WU9.touch(obj);
        return this;
    }

    @Override // Aa.VI3TfJlk, Aa.MY3jR
    public final byte bzHsCEa(int i10) {
        return this.c7YX1WU9.bzHsCEa(i10);
    }

    @Override // Aa.VI3TfJlk, Aa.Bv3FS
    public Bv3FS copy(int i10, int i11) {
        return this.c7YX1WU9.copy(i10, i11);
    }

    @Override // Aa.VI3TfJlk, Aa.MY3jR, Aa.Bv3FS
    /* JADX INFO: renamed from: dQccS3 */
    public final VI3TfJlk writerIndex(int i10) {
        this.c7YX1WU9.writerIndex(i10);
        return this;
    }

    @Override // Aa.VI3TfJlk, Aa.MY3jR
    public final short dhljW(int i10) {
        return this.c7YX1WU9.dhljW(i10);
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public Bv3FS duplicate() {
        return this.c7YX1WU9.duplicate();
    }

    @Override // Aa.VI3TfJlk, Aa.MY3jR, Aa.Bv3FS
    /* JADX INFO: renamed from: eS7gMnr */
    public VI3TfJlk getBytes(int i10, byte[] bArr) {
        this.c7YX1WU9.getBytes(i10, bArr);
        return this;
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public final boolean equals(Object obj) {
        return this.c7YX1WU9.equals(obj);
    }

    @Override // Aa.VI3TfJlk, Aa.MY3jR, Aa.Bv3FS
    /* JADX INFO: renamed from: fxjjp3L */
    public VI3TfJlk writeBytes(Bv3FS bv3FS, int i10, int i11) {
        this.c7YX1WU9.writeBytes(bv3FS, i10, i11);
        return this;
    }

    @Override // Aa.MY3jR
    public O0DWnU gGesuy64() {
        return this.c7YX1WU9.gGesuy64();
    }

    @Override // Aa.VI3TfJlk, Aa.MY3jR, Aa.Bv3FS
    public byte getByte(int i10) {
        return this.c7YX1WU9.getByte(i10);
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public int getInt(int i10) {
        return this.c7YX1WU9.getInt(i10);
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public int getIntLE(int i10) {
        return this.c7YX1WU9.getIntLE(i10);
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public long getLong(int i10) {
        return this.c7YX1WU9.getLong(i10);
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public int getMedium(int i10) {
        return this.c7YX1WU9.getMedium(i10);
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public short getShort(int i10) {
        return this.c7YX1WU9.getShort(i10);
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public short getShortLE(int i10) {
        return this.c7YX1WU9.getShortLE(i10);
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public short getUnsignedByte(int i10) {
        return this.c7YX1WU9.getUnsignedByte(i10);
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public long getUnsignedInt(int i10) {
        return this.c7YX1WU9.getUnsignedInt(i10);
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public long getUnsignedIntLE(int i10) {
        return this.c7YX1WU9.getUnsignedIntLE(i10);
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public int getUnsignedMedium(int i10) {
        return this.c7YX1WU9.getUnsignedMedium(i10);
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public int getUnsignedShort(int i10) {
        return this.c7YX1WU9.getUnsignedShort(i10);
    }

    @Override // Aa.VI3TfJlk, Aa.Bv3FS
    public final boolean hasArray() {
        return this.c7YX1WU9.hasArray();
    }

    @Override // Aa.VI3TfJlk, Aa.Bv3FS
    public final boolean hasMemoryAddress() {
        return this.c7YX1WU9.hasMemoryAddress();
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public final int hashCode() {
        return this.c7YX1WU9.hashCode();
    }

    @Override // Aa.VI3TfJlk, Aa.N1vNRFSd, p269io.netty.util.JmXmcSi
    /* JADX INFO: renamed from: hdY4U1I */
    public VI3TfJlk retain() {
        this.c7YX1WU9.retain();
        return this;
    }

    @Override // Aa.VI3TfJlk, Aa.MY3jR, Aa.Bv3FS
    /* JADX INFO: renamed from: i8UtiT */
    public VI3TfJlk setInt(int i10, int i11) {
        this.c7YX1WU9.setInt(i10, i11);
        return this;
    }

    @Override // Aa.VI3TfJlk, Aa.MY3jR, Aa.Bv3FS
    /* JADX INFO: renamed from: iH2Sq1o7 */
    public final VI3TfJlk readerIndex(int i10) {
        this.c7YX1WU9.readerIndex(i10);
        return this;
    }

    @Override // Aa.VI3TfJlk, Aa.Bv3FS
    public ByteBuffer internalNioBuffer(int i10, int i11) {
        return this.c7YX1WU9.internalNioBuffer(i10, i11);
    }

    @Override // Aa.VI3TfJlk, Aa.N1vNRFSd, Aa.Bv3FS
    public final boolean isAccessible() {
        return this.c7YX1WU9.isAccessible();
    }

    @Override // Aa.VI3TfJlk, Aa.Bv3FS
    public final boolean isDirect() {
        return this.c7YX1WU9.isDirect();
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public boolean isReadOnly() {
        return this.c7YX1WU9.isReadOnly();
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public final boolean isReadable() {
        return this.c7YX1WU9.isReadable();
    }

    @Override // Aa.VI3TfJlk, java.lang.Iterable
    public Iterator iterator() {
        return this.c7YX1WU9.iterator();
    }

    @Override // Aa.VI3TfJlk
    public VI3TfJlk ixFdeR(boolean z10, Bv3FS bv3FS) {
        this.c7YX1WU9.ixFdeR(z10, bv3FS);
        return this;
    }

    @Override // Aa.VI3TfJlk
    public final int jAMNa31d() {
        return this.c7YX1WU9.jAMNa31d();
    }

    @Override // Aa.VI3TfJlk
    public VI3TfJlk k3b39g5() {
        this.c7YX1WU9.k3b39g5();
        return this;
    }

    @Override // Aa.VI3TfJlk, Aa.MY3jR, Aa.Bv3FS
    /* JADX INFO: renamed from: kHUok5hr */
    public VI3TfJlk writeBytes(Bv3FS bv3FS) {
        this.c7YX1WU9.writeBytes(bv3FS);
        return this;
    }

    @Override // Aa.VI3TfJlk, Aa.MY3jR
    public final int kOOHmYh(int i10) {
        return this.c7YX1WU9.kOOHmYh(i10);
    }

    @Override // Aa.VI3TfJlk, Aa.MY3jR, Aa.Bv3FS
    /* JADX INFO: renamed from: lAA5v0F */
    public VI3TfJlk writeBytes(byte[] bArr) {
        this.c7YX1WU9.writeBytes(bArr);
        return this;
    }

    @Override // Aa.VI3TfJlk, Aa.MY3jR, Aa.Bv3FS
    /* JADX INFO: renamed from: lRish */
    public VI3TfJlk writeBytes(byte[] bArr, int i10, int i11) {
        this.c7YX1WU9.writeBytes(bArr, i10, i11);
        return this;
    }

    @Override // Aa.VI3TfJlk, Aa.MY3jR, Aa.Bv3FS
    /* JADX INFO: renamed from: mO2eijT */
    public VI3TfJlk writeByte(int i10) {
        this.c7YX1WU9.writeByte(i10);
        return this;
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public final int maxCapacity() {
        return this.c7YX1WU9.maxCapacity();
    }

    @Override // Aa.Bv3FS
    public int maxFastWritableBytes() {
        return this.c7YX1WU9.maxFastWritableBytes();
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public final int maxWritableBytes() {
        return this.c7YX1WU9.maxWritableBytes();
    }

    @Override // Aa.VI3TfJlk, Aa.Bv3FS
    /* JADX INFO: renamed from: mdZSo */
    public VI3TfJlk setBytes(int i10, Bv3FS bv3FS, int i11, int i12) {
        this.c7YX1WU9.setBytes(i10, bv3FS, i11, i12);
        return this;
    }

    @Override // Aa.VI3TfJlk, Aa.Bv3FS
    public final long memoryAddress() {
        return this.c7YX1WU9.memoryAddress();
    }

    @Override // Aa.VI3TfJlk, Aa.Bv3FS
    /* JADX INFO: renamed from: n40GqHTQ */
    public VI3TfJlk setBytes(int i10, ByteBuffer byteBuffer) {
        this.c7YX1WU9.setBytes(i10, byteBuffer);
        return this;
    }

    @Override // Aa.VI3TfJlk, Aa.Bv3FS
    /* JADX INFO: renamed from: nCkWf */
    public VI3TfJlk capacity(int i10) {
        this.c7YX1WU9.capacity(i10);
        return this;
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public ByteBuffer nioBuffer() {
        return this.c7YX1WU9.nioBuffer();
    }

    @Override // Aa.VI3TfJlk, Aa.Bv3FS
    public int nioBufferCount() {
        return this.c7YX1WU9.nioBufferCount();
    }

    @Override // Aa.VI3TfJlk, Aa.Bv3FS
    public ByteBuffer[] nioBuffers(int i10, int i11) {
        return this.c7YX1WU9.nioBuffers(i10, i11);
    }

    @Override // Aa.VI3TfJlk, Aa.MY3jR
    public final void oFBLnx7(int i10, int i11) {
        this.c7YX1WU9.oFBLnx7(i10, i11);
    }

    @Override // Aa.VI3TfJlk, Aa.MY3jR
    public final short oqgjooY(int i10) {
        return this.c7YX1WU9.oqgjooY(i10);
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public Bv3FS order(ByteOrder byteOrder) {
        return this.c7YX1WU9.order(byteOrder);
    }

    @Override // Aa.VI3TfJlk, Aa.MY3jR, Aa.Bv3FS
    /* JADX INFO: renamed from: p5ixf7A */
    public VI3TfJlk skipBytes(int i10) {
        this.c7YX1WU9.skipBytes(i10);
        return this;
    }

    @Override // Aa.VI3TfJlk, Aa.Bv3FS
    /* JADX INFO: renamed from: pCNha */
    public VI3TfJlk getBytes(int i10, byte[] bArr, int i11, int i12) {
        this.c7YX1WU9.getBytes(i10, bArr, i11, i12);
        return this;
    }

    @Override // Aa.VI3TfJlk, Aa.MY3jR
    public final int pXVfQS(int i10) {
        return this.c7YX1WU9.pXVfQS(i10);
    }

    @Override // Aa.VI3TfJlk, Aa.MY3jR
    /* JADX INFO: renamed from: pe41HzYS */
    public VI3TfJlk pv6OM(int i10) {
        this.c7YX1WU9.pv6OM(i10);
        return this;
    }

    @Override // Aa.MY3jR
    public byte pfHToxF() {
        return this.c7YX1WU9.pfHToxF();
    }

    @Override // Aa.VI3TfJlk, Aa.N1vNRFSd, p269io.netty.util.JmXmcSi
    /* JADX INFO: renamed from: q621agW */
    public VI3TfJlk retain(int i10) {
        this.c7YX1WU9.retain(i10);
        return this;
    }

    @Override // Aa.VI3TfJlk, Aa.Bv3FS
    /* JADX INFO: renamed from: qTUhfZ */
    public VI3TfJlk getBytes(int i10, Bv3FS bv3FS, int i11, int i12) {
        this.c7YX1WU9.getBytes(i10, bv3FS, i11, i12);
        return this;
    }

    @Override // Aa.VI3TfJlk, Aa.MY3jR, Aa.Bv3FS
    /* JADX INFO: renamed from: r1Qlf */
    public VI3TfJlk discardSomeReadBytes() {
        this.c7YX1WU9.discardSomeReadBytes();
        return this;
    }

    @Override // Aa.VI3TfJlk, Aa.MY3jR, Aa.Bv3FS
    /* JADX INFO: renamed from: rOicYIrx */
    public VI3TfJlk writeShort(int i10) {
        this.c7YX1WU9.writeShort(i10);
        return this;
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public int readInt() {
        return this.c7YX1WU9.readInt();
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public short readShort() {
        return this.c7YX1WU9.readShort();
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public short readUnsignedByte() {
        return this.c7YX1WU9.readUnsignedByte();
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public long readUnsignedInt() {
        return this.c7YX1WU9.readUnsignedInt();
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public int readUnsignedShort() {
        return this.c7YX1WU9.readUnsignedShort();
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public final int readableBytes() {
        return this.c7YX1WU9.readableBytes();
    }

    @Override // Aa.N1vNRFSd, p269io.netty.util.JmXmcSi
    public final int refCnt() {
        return this.c7YX1WU9.refCnt();
    }

    @Override // Aa.N1vNRFSd, p269io.netty.util.JmXmcSi
    public boolean release() {
        return this.c7YX1WU9.release();
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public Bv3FS retainedDuplicate() {
        return this.c7YX1WU9.retainedDuplicate();
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public Bv3FS slice() {
        return this.c7YX1WU9.slice();
    }

    @Override // Aa.VI3TfJlk, Aa.N1vNRFSd, p269io.netty.util.JmXmcSi
    /* JADX INFO: renamed from: t6NhO2 */
    public VI3TfJlk touch() {
        this.c7YX1WU9.touch();
        return this;
    }

    @Override // Aa.VI3TfJlk, Aa.MY3jR, Aa.Bv3FS
    /* JADX INFO: renamed from: tLvuDX9 */
    public final VI3TfJlk markReaderIndex() {
        this.c7YX1WU9.markReaderIndex();
        return this;
    }

    @Override // Aa.VI3TfJlk, Aa.N1vNRFSd
    public final void tV9jQB5() {
        this.c7YX1WU9.tV9jQB5();
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public String toString(int i10, int i11, Charset charset) {
        return this.c7YX1WU9.toString(i10, i11, charset);
    }

    @Override // Aa.VI3TfJlk, Aa.Bv3FS
    /* JADX INFO: renamed from: ueK9oLv */
    public VI3TfJlk setBytes(int i10, byte[] bArr, int i11, int i12) {
        this.c7YX1WU9.setBytes(i10, bArr, i11, i12);
        return this;
    }

    @Override // Aa.VI3TfJlk, Aa.Bv3FS
    public final Bv3FS unwrap() {
        return this.c7YX1WU9;
    }

    @Override // Aa.VI3TfJlk, Aa.MY3jR, Aa.Bv3FS
    /* JADX INFO: renamed from: vBYu1 */
    public final VI3TfJlk resetReaderIndex() {
        this.c7YX1WU9.resetReaderIndex();
        return this;
    }

    @Override // Aa.VI3TfJlk, Aa.MY3jR, Aa.Bv3FS
    /* JADX INFO: renamed from: vY04b */
    public final VI3TfJlk setIndex(int i10, int i11) {
        this.c7YX1WU9.setIndex(i10, i11);
        return this;
    }

    @Override // Aa.VI3TfJlk, Aa.MY3jR, Aa.Bv3FS
    /* JADX INFO: renamed from: vZ7b2 */
    public VI3TfJlk setShort(int i10, int i11) {
        this.c7YX1WU9.setShort(i10, i11);
        return this;
    }

    @Override // Aa.VI3TfJlk, Aa.MY3jR, Aa.Bv3FS
    /* JADX INFO: renamed from: vtWRdB6 */
    public VI3TfJlk writeInt(int i10) {
        this.c7YX1WU9.writeInt(i10);
        return this;
    }

    @Override // Aa.VI3TfJlk, Aa.MY3jR
    public final int wZvYQ(int i10) {
        return this.c7YX1WU9.wZvYQ(i10);
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public final int writableBytes() {
        return this.c7YX1WU9.writableBytes();
    }

    @Override // Aa.VI3TfJlk, Aa.MY3jR, Aa.Bv3FS
    /* JADX INFO: renamed from: wsnPLH */
    public VI3TfJlk setByte(int i10, int i11) {
        this.c7YX1WU9.setByte(i10, i11);
        return this;
    }

    @Override // Aa.VI3TfJlk, Aa.MY3jR, Aa.Bv3FS
    /* JADX INFO: renamed from: xaBTL6e */
    public VI3TfJlk writeBytes(ByteBuffer byteBuffer) {
        this.c7YX1WU9.writeBytes(byteBuffer);
        return this;
    }

    @Override // Aa.VI3TfJlk, Aa.MY3jR
    /* JADX INFO: renamed from: zY0gbzI */
    public VI3TfJlk oZuW0(Bv3FS bv3FS, int i10) {
        this.c7YX1WU9.oZuW0(bv3FS, i10);
        return this;
    }

    @Override // Aa.VI3TfJlk, Aa.MY3jR
    public final void zlPyDfl(int i10, int i11) {
        this.c7YX1WU9.zlPyDfl(i10, i11);
    }

    @Override // Aa.VI3TfJlk, Aa.Bv3FS
    public final int capacity() {
        return this.c7YX1WU9.capacity();
    }

    @Override // Aa.MY3jR, java.lang.Comparable
    public final int compareTo(Bv3FS bv3FS) {
        return this.c7YX1WU9.compareTo(bv3FS);
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public final boolean isReadable(int i10) {
        return this.c7YX1WU9.isReadable(i10);
    }

    @Override // Aa.VI3TfJlk, Aa.Bv3FS
    public ByteBuffer nioBuffer(int i10, int i11) {
        return this.c7YX1WU9.nioBuffer(i10, i11);
    }

    @Override // Aa.VI3TfJlk, Aa.Bv3FS
    public final ByteOrder order() {
        return this.c7YX1WU9.order();
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public final int readerIndex() {
        return this.c7YX1WU9.readerIndex();
    }

    @Override // Aa.VI3TfJlk, Aa.N1vNRFSd, p269io.netty.util.JmXmcSi
    public boolean release(int i10) {
        return this.c7YX1WU9.release(i10);
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public Bv3FS slice(int i10, int i11) {
        return this.c7YX1WU9.slice(i10, i11);
    }

    @Override // Aa.VI3TfJlk, Aa.MY3jR, Aa.Bv3FS
    public final String toString() {
        return this.c7YX1WU9.toString();
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public final int writerIndex() {
        return this.c7YX1WU9.writerIndex();
    }
}
