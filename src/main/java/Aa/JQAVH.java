package Aa;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class JQAVH extends UjGBKKw {
    private static final boolean ACQUIRE_AND_RELEASE_ONLY;
    private static final p269io.netty.util.internal.logging.LNd998w logger;

    static {
        p269io.netty.util.internal.logging.LNd998w lNd998wAXYSYCVY = p269io.netty.util.internal.logging.N1vNRFSd.aXYSYCVY(JQAVH.class);
        logger = lNd998wAXYSYCVY;
        boolean zZDWsfFRp = p269io.netty.util.internal.LksRT6.zDWsfFRp("io.netty.leakDetection.acquireAndReleaseOnly", false);
        ACQUIRE_AND_RELEASE_ONLY = zZDWsfFRp;
        if (lNd998wAXYSYCVY.isDebugEnabled()) {
            lNd998wAXYSYCVY.debug("-D{}: {}", "io.netty.leakDetection.acquireAndReleaseOnly", Boolean.valueOf(zZDWsfFRp));
        }
        p269io.netty.util.Jg4Z0Io9.zDWsfFRp(JQAVH.class, "touch", "recordLeakNonRefCountingOperation");
    }

    public JQAVH(Bv3FS bv3FS, p269io.netty.util.LksRT6 lksRT6) {
        super(bv3FS, lksRT6);
    }

    public static void recordLeakNonRefCountingOperation(p269io.netty.util.LksRT6 lksRT6) {
        if (ACQUIRE_AND_RELEASE_ONLY) {
            return;
        }
        lksRT6.eLbhX59K();
    }

    @Override // Aa.DrXCNOo9, Aa.Bv3FS
    public Bv3FS capacity(int i10) {
        recordLeakNonRefCountingOperation(this.leak);
        return super.capacity(i10);
    }

    @Override // Aa.DrXCNOo9, Aa.Bv3FS
    public Bv3FS copy(int i10, int i11) {
        recordLeakNonRefCountingOperation(this.leak);
        return super.copy(i10, i11);
    }

    @Override // Aa.DrXCNOo9, Aa.Bv3FS
    public Bv3FS discardSomeReadBytes() {
        recordLeakNonRefCountingOperation(this.leak);
        return super.discardSomeReadBytes();
    }

    @Override // Aa.UjGBKKw, Aa.DrXCNOo9, Aa.Bv3FS
    public Bv3FS duplicate() {
        recordLeakNonRefCountingOperation(this.leak);
        return super.duplicate();
    }

    @Override // Aa.DrXCNOo9, Aa.Bv3FS
    public byte getByte(int i10) {
        recordLeakNonRefCountingOperation(this.leak);
        return super.getByte(i10);
    }

    @Override // Aa.DrXCNOo9, Aa.Bv3FS
    public Bv3FS getBytes(int i10, Bv3FS bv3FS, int i11, int i12) {
        recordLeakNonRefCountingOperation(this.leak);
        return super.getBytes(i10, bv3FS, i11, i12);
    }

    @Override // Aa.DrXCNOo9, Aa.Bv3FS
    public int getInt(int i10) {
        recordLeakNonRefCountingOperation(this.leak);
        return super.getInt(i10);
    }

    @Override // Aa.DrXCNOo9, Aa.Bv3FS
    public int getIntLE(int i10) {
        recordLeakNonRefCountingOperation(this.leak);
        return super.getIntLE(i10);
    }

    @Override // Aa.DrXCNOo9, Aa.Bv3FS
    public long getLong(int i10) {
        recordLeakNonRefCountingOperation(this.leak);
        return super.getLong(i10);
    }

    @Override // Aa.DrXCNOo9, Aa.Bv3FS
    public int getMedium(int i10) {
        recordLeakNonRefCountingOperation(this.leak);
        return super.getMedium(i10);
    }

    @Override // Aa.DrXCNOo9, Aa.Bv3FS
    public short getShort(int i10) {
        recordLeakNonRefCountingOperation(this.leak);
        return super.getShort(i10);
    }

    @Override // Aa.DrXCNOo9, Aa.Bv3FS
    public short getShortLE(int i10) {
        recordLeakNonRefCountingOperation(this.leak);
        return super.getShortLE(i10);
    }

    @Override // Aa.DrXCNOo9, Aa.Bv3FS
    public short getUnsignedByte(int i10) {
        recordLeakNonRefCountingOperation(this.leak);
        return super.getUnsignedByte(i10);
    }

    @Override // Aa.DrXCNOo9, Aa.Bv3FS
    public long getUnsignedInt(int i10) {
        recordLeakNonRefCountingOperation(this.leak);
        return super.getUnsignedInt(i10);
    }

    @Override // Aa.DrXCNOo9, Aa.Bv3FS
    public long getUnsignedIntLE(int i10) {
        recordLeakNonRefCountingOperation(this.leak);
        return super.getUnsignedIntLE(i10);
    }

    @Override // Aa.DrXCNOo9, Aa.Bv3FS
    public int getUnsignedMedium(int i10) {
        recordLeakNonRefCountingOperation(this.leak);
        return super.getUnsignedMedium(i10);
    }

    @Override // Aa.DrXCNOo9, Aa.Bv3FS
    public int getUnsignedShort(int i10) {
        recordLeakNonRefCountingOperation(this.leak);
        return super.getUnsignedShort(i10);
    }

    @Override // Aa.DrXCNOo9, Aa.Bv3FS
    public ByteBuffer internalNioBuffer(int i10, int i11) {
        recordLeakNonRefCountingOperation(this.leak);
        return super.internalNioBuffer(i10, i11);
    }

    @Override // Aa.DrXCNOo9, Aa.Bv3FS
    public ByteBuffer nioBuffer() {
        recordLeakNonRefCountingOperation(this.leak);
        return super.nioBuffer();
    }

    @Override // Aa.DrXCNOo9, Aa.Bv3FS
    public int nioBufferCount() {
        recordLeakNonRefCountingOperation(this.leak);
        return super.nioBufferCount();
    }

    @Override // Aa.DrXCNOo9, Aa.Bv3FS
    public ByteBuffer[] nioBuffers(int i10, int i11) {
        recordLeakNonRefCountingOperation(this.leak);
        return super.nioBuffers(i10, i11);
    }

    @Override // Aa.UjGBKKw, Aa.DrXCNOo9, Aa.Bv3FS
    public Bv3FS order(ByteOrder byteOrder) {
        recordLeakNonRefCountingOperation(this.leak);
        return super.order(byteOrder);
    }

    @Override // Aa.DrXCNOo9, Aa.Bv3FS
    public int readInt() {
        recordLeakNonRefCountingOperation(this.leak);
        return super.readInt();
    }

    @Override // Aa.DrXCNOo9, Aa.Bv3FS
    public short readShort() {
        recordLeakNonRefCountingOperation(this.leak);
        return super.readShort();
    }

    @Override // Aa.DrXCNOo9, Aa.Bv3FS
    public short readUnsignedByte() {
        recordLeakNonRefCountingOperation(this.leak);
        return super.readUnsignedByte();
    }

    @Override // Aa.DrXCNOo9, Aa.Bv3FS
    public long readUnsignedInt() {
        recordLeakNonRefCountingOperation(this.leak);
        return super.readUnsignedInt();
    }

    @Override // Aa.DrXCNOo9, Aa.Bv3FS
    public int readUnsignedShort() {
        recordLeakNonRefCountingOperation(this.leak);
        return super.readUnsignedShort();
    }

    @Override // Aa.UjGBKKw, Aa.DrXCNOo9, p269io.netty.util.JmXmcSi
    public boolean release() {
        this.leak.eLbhX59K();
        return super.release();
    }

    @Override // Aa.UjGBKKw, Aa.DrXCNOo9, Aa.Bv3FS
    public Bv3FS retainedDuplicate() {
        recordLeakNonRefCountingOperation(this.leak);
        return super.retainedDuplicate();
    }

    @Override // Aa.DrXCNOo9, Aa.Bv3FS
    public Bv3FS setByte(int i10, int i11) {
        recordLeakNonRefCountingOperation(this.leak);
        return super.setByte(i10, i11);
    }

    @Override // Aa.DrXCNOo9, Aa.Bv3FS
    public Bv3FS setBytes(int i10, Bv3FS bv3FS, int i11, int i12) {
        recordLeakNonRefCountingOperation(this.leak);
        return super.setBytes(i10, bv3FS, i11, i12);
    }

    @Override // Aa.DrXCNOo9, Aa.Bv3FS
    public Bv3FS setInt(int i10, int i11) {
        recordLeakNonRefCountingOperation(this.leak);
        return super.setInt(i10, i11);
    }

    @Override // Aa.DrXCNOo9, Aa.Bv3FS
    public Bv3FS setShort(int i10, int i11) {
        recordLeakNonRefCountingOperation(this.leak);
        return super.setShort(i10, i11);
    }

    @Override // Aa.DrXCNOo9, Aa.Bv3FS
    public Bv3FS skipBytes(int i10) {
        recordLeakNonRefCountingOperation(this.leak);
        return super.skipBytes(i10);
    }

    @Override // Aa.UjGBKKw, Aa.DrXCNOo9, Aa.Bv3FS
    public Bv3FS slice() {
        recordLeakNonRefCountingOperation(this.leak);
        return super.slice();
    }

    @Override // Aa.DrXCNOo9, Aa.Bv3FS
    public String toString(int i10, int i11, Charset charset) {
        recordLeakNonRefCountingOperation(this.leak);
        return super.toString(i10, i11, charset);
    }

    @Override // Aa.DrXCNOo9, Aa.Bv3FS
    public Bv3FS writeByte(int i10) {
        recordLeakNonRefCountingOperation(this.leak);
        return super.writeByte(i10);
    }

    @Override // Aa.DrXCNOo9, Aa.Bv3FS
    public Bv3FS writeBytes(Bv3FS bv3FS) {
        recordLeakNonRefCountingOperation(this.leak);
        return super.writeBytes(bv3FS);
    }

    @Override // Aa.DrXCNOo9, Aa.Bv3FS
    public Bv3FS writeInt(int i10) {
        recordLeakNonRefCountingOperation(this.leak);
        return super.writeInt(i10);
    }

    @Override // Aa.DrXCNOo9, Aa.Bv3FS
    public Bv3FS writeShort(int i10) {
        recordLeakNonRefCountingOperation(this.leak);
        return super.writeShort(i10);
    }

    public JQAVH(Bv3FS bv3FS, Bv3FS bv3FS2, p269io.netty.util.LksRT6 lksRT6) {
        super(bv3FS, bv3FS2, lksRT6);
    }

    @Override // Aa.UjGBKKw
    public JQAVH newLeakAwareByteBuf(Bv3FS bv3FS, Bv3FS bv3FS2, p269io.netty.util.LksRT6 lksRT6) {
        return new JQAVH(bv3FS, bv3FS2, lksRT6);
    }

    @Override // Aa.DrXCNOo9, Aa.Bv3FS
    public Bv3FS getBytes(int i10, byte[] bArr) {
        recordLeakNonRefCountingOperation(this.leak);
        return super.getBytes(i10, bArr);
    }

    @Override // Aa.DrXCNOo9, Aa.Bv3FS
    public ByteBuffer nioBuffer(int i10, int i11) {
        recordLeakNonRefCountingOperation(this.leak);
        return super.nioBuffer(i10, i11);
    }

    @Override // Aa.UjGBKKw, Aa.DrXCNOo9, p269io.netty.util.JmXmcSi
    public boolean release(int i10) {
        this.leak.eLbhX59K();
        return super.release(i10);
    }

    @Override // Aa.DrXCNOo9, p269io.netty.util.JmXmcSi
    public Bv3FS retain() {
        this.leak.eLbhX59K();
        return super.retain();
    }

    @Override // Aa.DrXCNOo9, Aa.Bv3FS
    public Bv3FS setBytes(int i10, byte[] bArr, int i11, int i12) {
        recordLeakNonRefCountingOperation(this.leak);
        return super.setBytes(i10, bArr, i11, i12);
    }

    @Override // Aa.UjGBKKw, Aa.DrXCNOo9, Aa.Bv3FS
    public Bv3FS slice(int i10, int i11) {
        recordLeakNonRefCountingOperation(this.leak);
        return super.slice(i10, i11);
    }

    @Override // Aa.UjGBKKw, p269io.netty.util.JmXmcSi
    public Bv3FS touch() {
        this.leak.eLbhX59K();
        return this;
    }

    @Override // Aa.DrXCNOo9, Aa.Bv3FS
    public Bv3FS writeBytes(Bv3FS bv3FS, int i10, int i11) {
        recordLeakNonRefCountingOperation(this.leak);
        return super.writeBytes(bv3FS, i10, i11);
    }

    @Override // Aa.UjGBKKw, p269io.netty.util.JmXmcSi
    public Bv3FS touch(Object obj) {
        this.leak.eszJ2B0a(obj);
        return this;
    }

    @Override // Aa.DrXCNOo9, Aa.Bv3FS
    public Bv3FS getBytes(int i10, byte[] bArr, int i11, int i12) {
        recordLeakNonRefCountingOperation(this.leak);
        return super.getBytes(i10, bArr, i11, i12);
    }

    @Override // Aa.DrXCNOo9, p269io.netty.util.JmXmcSi
    public Bv3FS retain(int i10) {
        this.leak.eLbhX59K();
        return super.retain(i10);
    }

    @Override // Aa.DrXCNOo9, Aa.Bv3FS
    public Bv3FS setBytes(int i10, ByteBuffer byteBuffer) {
        recordLeakNonRefCountingOperation(this.leak);
        return super.setBytes(i10, byteBuffer);
    }

    @Override // Aa.DrXCNOo9, Aa.Bv3FS
    public Bv3FS writeBytes(byte[] bArr) {
        recordLeakNonRefCountingOperation(this.leak);
        return super.writeBytes(bArr);
    }

    @Override // Aa.DrXCNOo9, Aa.Bv3FS
    public Bv3FS writeBytes(byte[] bArr, int i10, int i11) {
        recordLeakNonRefCountingOperation(this.leak);
        return super.writeBytes(bArr, i10, i11);
    }

    @Override // Aa.DrXCNOo9, Aa.Bv3FS
    public Bv3FS writeBytes(ByteBuffer byteBuffer) {
        recordLeakNonRefCountingOperation(this.leak);
        return super.writeBytes(byteBuffer);
    }
}
