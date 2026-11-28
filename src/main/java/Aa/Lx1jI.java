package Aa;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Lx1jI extends QChIE25g {
    public Lx1jI(VI3TfJlk vI3TfJlk, p269io.netty.util.LksRT6 lksRT6) {
        super(vI3TfJlk, lksRT6);
    }

    @Override // Aa.B7egvu, Aa.VI3TfJlk, Aa.N1vNRFSd, p269io.netty.util.JmXmcSi
    /* JADX INFO: renamed from: bbHLTg0 */
    public VI3TfJlk touch(Object obj) {
        this.unpHX.eszJ2B0a(obj);
        return this;
    }

    @Override // Aa.B7egvu, Aa.VI3TfJlk, Aa.Bv3FS
    public Bv3FS copy(int i10, int i11) {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.copy(i10, i11);
    }

    @Override // Aa.QChIE25g, Aa.B7egvu, Aa.MY3jR, Aa.Bv3FS
    public Bv3FS duplicate() {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.duplicate();
    }

    @Override // Aa.B7egvu, Aa.VI3TfJlk, Aa.MY3jR, Aa.Bv3FS
    /* JADX INFO: renamed from: eS7gMnr */
    public VI3TfJlk getBytes(int i10, byte[] bArr) {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.getBytes(i10, bArr);
    }

    @Override // Aa.B7egvu, Aa.VI3TfJlk, Aa.MY3jR, Aa.Bv3FS
    /* JADX INFO: renamed from: fxjjp3L */
    public VI3TfJlk writeBytes(Bv3FS bv3FS, int i10, int i11) {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.writeBytes(bv3FS, i10, i11);
    }

    @Override // Aa.B7egvu, Aa.VI3TfJlk, Aa.MY3jR, Aa.Bv3FS
    public byte getByte(int i10) {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.getByte(i10);
    }

    @Override // Aa.B7egvu, Aa.MY3jR, Aa.Bv3FS
    public int getInt(int i10) {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.getInt(i10);
    }

    @Override // Aa.B7egvu, Aa.MY3jR, Aa.Bv3FS
    public int getIntLE(int i10) {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.getIntLE(i10);
    }

    @Override // Aa.B7egvu, Aa.MY3jR, Aa.Bv3FS
    public long getLong(int i10) {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.getLong(i10);
    }

    @Override // Aa.B7egvu, Aa.MY3jR, Aa.Bv3FS
    public int getMedium(int i10) {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.getMedium(i10);
    }

    @Override // Aa.B7egvu, Aa.MY3jR, Aa.Bv3FS
    public short getShort(int i10) {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.getShort(i10);
    }

    @Override // Aa.B7egvu, Aa.MY3jR, Aa.Bv3FS
    public short getShortLE(int i10) {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.getShortLE(i10);
    }

    @Override // Aa.B7egvu, Aa.MY3jR, Aa.Bv3FS
    public short getUnsignedByte(int i10) {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.getUnsignedByte(i10);
    }

    @Override // Aa.B7egvu, Aa.MY3jR, Aa.Bv3FS
    public long getUnsignedInt(int i10) {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.getUnsignedInt(i10);
    }

    @Override // Aa.B7egvu, Aa.MY3jR, Aa.Bv3FS
    public long getUnsignedIntLE(int i10) {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.getUnsignedIntLE(i10);
    }

    @Override // Aa.B7egvu, Aa.MY3jR, Aa.Bv3FS
    public int getUnsignedMedium(int i10) {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.getUnsignedMedium(i10);
    }

    @Override // Aa.B7egvu, Aa.MY3jR, Aa.Bv3FS
    public int getUnsignedShort(int i10) {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.getUnsignedShort(i10);
    }

    @Override // Aa.B7egvu, Aa.VI3TfJlk, Aa.N1vNRFSd, p269io.netty.util.JmXmcSi
    /* JADX INFO: renamed from: hdY4U1I */
    public VI3TfJlk retain() {
        this.unpHX.eLbhX59K();
        return super.retain();
    }

    @Override // Aa.B7egvu, Aa.VI3TfJlk, Aa.MY3jR, Aa.Bv3FS
    /* JADX INFO: renamed from: i8UtiT */
    public VI3TfJlk setInt(int i10, int i11) {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.setInt(i10, i11);
    }

    @Override // Aa.B7egvu, Aa.VI3TfJlk, Aa.Bv3FS
    public ByteBuffer internalNioBuffer(int i10, int i11) {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.internalNioBuffer(i10, i11);
    }

    @Override // Aa.B7egvu, Aa.MY3jR, Aa.Bv3FS
    public boolean isReadOnly() {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.isReadOnly();
    }

    @Override // Aa.B7egvu, Aa.VI3TfJlk, java.lang.Iterable
    public Iterator iterator() {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.iterator();
    }

    @Override // Aa.B7egvu, Aa.VI3TfJlk
    public VI3TfJlk ixFdeR(boolean z10, Bv3FS bv3FS) {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.ixFdeR(z10, bv3FS);
    }

    @Override // Aa.B7egvu, Aa.VI3TfJlk
    public VI3TfJlk k3b39g5() {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.k3b39g5();
    }

    @Override // Aa.B7egvu, Aa.VI3TfJlk, Aa.MY3jR, Aa.Bv3FS
    /* JADX INFO: renamed from: kHUok5hr */
    public VI3TfJlk writeBytes(Bv3FS bv3FS) {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.writeBytes(bv3FS);
    }

    @Override // Aa.B7egvu, Aa.VI3TfJlk, Aa.MY3jR, Aa.Bv3FS
    /* JADX INFO: renamed from: lAA5v0F */
    public VI3TfJlk writeBytes(byte[] bArr) {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.writeBytes(bArr);
    }

    @Override // Aa.B7egvu, Aa.VI3TfJlk, Aa.MY3jR, Aa.Bv3FS
    /* JADX INFO: renamed from: lRish */
    public VI3TfJlk writeBytes(byte[] bArr, int i10, int i11) {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.writeBytes(bArr, i10, i11);
    }

    @Override // Aa.B7egvu, Aa.VI3TfJlk, Aa.MY3jR, Aa.Bv3FS
    /* JADX INFO: renamed from: mO2eijT */
    public VI3TfJlk writeByte(int i10) {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.writeByte(i10);
    }

    @Override // Aa.B7egvu, Aa.VI3TfJlk, Aa.Bv3FS
    /* JADX INFO: renamed from: mdZSo */
    public VI3TfJlk setBytes(int i10, Bv3FS bv3FS, int i11, int i12) {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.setBytes(i10, bv3FS, i11, i12);
    }

    @Override // Aa.B7egvu, Aa.VI3TfJlk, Aa.Bv3FS
    /* JADX INFO: renamed from: n40GqHTQ */
    public VI3TfJlk setBytes(int i10, ByteBuffer byteBuffer) {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.setBytes(i10, byteBuffer);
    }

    @Override // Aa.B7egvu, Aa.VI3TfJlk, Aa.Bv3FS
    /* JADX INFO: renamed from: nCkWf */
    public VI3TfJlk capacity(int i10) {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.capacity(i10);
    }

    @Override // Aa.B7egvu, Aa.MY3jR, Aa.Bv3FS
    public ByteBuffer nioBuffer() {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.nioBuffer();
    }

    @Override // Aa.B7egvu, Aa.VI3TfJlk, Aa.Bv3FS
    public int nioBufferCount() {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.nioBufferCount();
    }

    @Override // Aa.B7egvu, Aa.VI3TfJlk, Aa.Bv3FS
    public ByteBuffer[] nioBuffers(int i10, int i11) {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.nioBuffers(i10, i11);
    }

    @Override // Aa.QChIE25g, Aa.B7egvu, Aa.MY3jR, Aa.Bv3FS
    public Bv3FS order(ByteOrder byteOrder) {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.order(byteOrder);
    }

    @Override // Aa.B7egvu, Aa.VI3TfJlk, Aa.MY3jR, Aa.Bv3FS
    /* JADX INFO: renamed from: p5ixf7A */
    public VI3TfJlk skipBytes(int i10) {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.skipBytes(i10);
    }

    @Override // Aa.B7egvu, Aa.VI3TfJlk, Aa.Bv3FS
    /* JADX INFO: renamed from: pCNha */
    public VI3TfJlk getBytes(int i10, byte[] bArr, int i11, int i12) {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.getBytes(i10, bArr, i11, i12);
    }

    @Override // Aa.B7egvu, Aa.VI3TfJlk, Aa.MY3jR
    /* JADX INFO: renamed from: pe41HzYS */
    public VI3TfJlk pv6OM(int i10) {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.pv6OM(i10);
    }

    @Override // Aa.B7egvu, Aa.MY3jR
    public byte pfHToxF() {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.pfHToxF();
    }

    @Override // Aa.B7egvu, Aa.VI3TfJlk, Aa.N1vNRFSd, p269io.netty.util.JmXmcSi
    /* JADX INFO: renamed from: q621agW */
    public VI3TfJlk retain(int i10) {
        this.unpHX.eLbhX59K();
        return super.retain(i10);
    }

    @Override // Aa.B7egvu, Aa.VI3TfJlk, Aa.Bv3FS
    /* JADX INFO: renamed from: qTUhfZ */
    public VI3TfJlk getBytes(int i10, Bv3FS bv3FS, int i11, int i12) {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.getBytes(i10, bv3FS, i11, i12);
    }

    @Override // Aa.B7egvu, Aa.VI3TfJlk, Aa.MY3jR, Aa.Bv3FS
    /* JADX INFO: renamed from: r1Qlf */
    public VI3TfJlk discardSomeReadBytes() {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.discardSomeReadBytes();
    }

    @Override // Aa.B7egvu, Aa.VI3TfJlk, Aa.MY3jR, Aa.Bv3FS
    /* JADX INFO: renamed from: rOicYIrx */
    public VI3TfJlk writeShort(int i10) {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.writeShort(i10);
    }

    @Override // Aa.B7egvu, Aa.MY3jR, Aa.Bv3FS
    public int readInt() {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.readInt();
    }

    @Override // Aa.B7egvu, Aa.MY3jR, Aa.Bv3FS
    public short readShort() {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.readShort();
    }

    @Override // Aa.B7egvu, Aa.MY3jR, Aa.Bv3FS
    public short readUnsignedByte() {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.readUnsignedByte();
    }

    @Override // Aa.B7egvu, Aa.MY3jR, Aa.Bv3FS
    public long readUnsignedInt() {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.readUnsignedInt();
    }

    @Override // Aa.B7egvu, Aa.MY3jR, Aa.Bv3FS
    public int readUnsignedShort() {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.readUnsignedShort();
    }

    @Override // Aa.QChIE25g, Aa.B7egvu, Aa.N1vNRFSd, p269io.netty.util.JmXmcSi
    public boolean release() {
        this.unpHX.eLbhX59K();
        return super.release();
    }

    @Override // Aa.QChIE25g, Aa.B7egvu, Aa.MY3jR, Aa.Bv3FS
    public Bv3FS retainedDuplicate() {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.retainedDuplicate();
    }

    @Override // Aa.QChIE25g, Aa.B7egvu, Aa.MY3jR, Aa.Bv3FS
    public Bv3FS slice() {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.slice();
    }

    @Override // Aa.B7egvu, Aa.VI3TfJlk, Aa.N1vNRFSd, p269io.netty.util.JmXmcSi
    /* JADX INFO: renamed from: t6NhO2 */
    public VI3TfJlk touch() {
        this.unpHX.eLbhX59K();
        return this;
    }

    @Override // Aa.B7egvu, Aa.MY3jR, Aa.Bv3FS
    public String toString(int i10, int i11, Charset charset) {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.toString(i10, i11, charset);
    }

    @Override // Aa.B7egvu, Aa.VI3TfJlk, Aa.Bv3FS
    /* JADX INFO: renamed from: ueK9oLv */
    public VI3TfJlk setBytes(int i10, byte[] bArr, int i11, int i12) {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.setBytes(i10, bArr, i11, i12);
    }

    @Override // Aa.B7egvu, Aa.VI3TfJlk, Aa.MY3jR, Aa.Bv3FS
    /* JADX INFO: renamed from: vZ7b2 */
    public VI3TfJlk setShort(int i10, int i11) {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.setShort(i10, i11);
    }

    @Override // Aa.B7egvu, Aa.VI3TfJlk, Aa.MY3jR, Aa.Bv3FS
    /* JADX INFO: renamed from: vtWRdB6 */
    public VI3TfJlk writeInt(int i10) {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.writeInt(i10);
    }

    @Override // Aa.B7egvu, Aa.VI3TfJlk, Aa.MY3jR, Aa.Bv3FS
    /* JADX INFO: renamed from: wsnPLH */
    public VI3TfJlk setByte(int i10, int i11) {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.setByte(i10, i11);
    }

    @Override // Aa.B7egvu, Aa.VI3TfJlk, Aa.MY3jR, Aa.Bv3FS
    /* JADX INFO: renamed from: xaBTL6e */
    public VI3TfJlk writeBytes(ByteBuffer byteBuffer) {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.writeBytes(byteBuffer);
    }

    @Override // Aa.B7egvu, Aa.VI3TfJlk, Aa.MY3jR
    /* JADX INFO: renamed from: zY0gbzI */
    public VI3TfJlk oZuW0(Bv3FS bv3FS, int i10) {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.oZuW0(bv3FS, i10);
    }

    @Override // Aa.QChIE25g
    public JQAVH newLeakAwareByteBuf(Bv3FS bv3FS, Bv3FS bv3FS2, p269io.netty.util.LksRT6 lksRT6) {
        return new JQAVH(bv3FS, bv3FS2, lksRT6);
    }

    @Override // Aa.B7egvu, Aa.VI3TfJlk, Aa.Bv3FS
    public ByteBuffer nioBuffer(int i10, int i11) {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.nioBuffer(i10, i11);
    }

    @Override // Aa.QChIE25g, Aa.B7egvu, Aa.VI3TfJlk, Aa.N1vNRFSd, p269io.netty.util.JmXmcSi
    public boolean release(int i10) {
        this.unpHX.eLbhX59K();
        return super.release(i10);
    }

    @Override // Aa.QChIE25g, Aa.B7egvu, Aa.MY3jR, Aa.Bv3FS
    public Bv3FS slice(int i10, int i11) {
        JQAVH.recordLeakNonRefCountingOperation(this.unpHX);
        return super.slice(i10, i11);
    }
}
