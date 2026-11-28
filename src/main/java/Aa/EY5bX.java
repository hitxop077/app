package Aa;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class EY5bX extends LNd998w {
    public static final p269io.netty.util.internal.Bv3FS ytgMq = p269io.netty.util.internal.Bv3FS.aXYSYCVY(new MY3jR());

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements io.netty.util.internal.Bv3FS.AAnYcst {
        @Override // io.netty.util.internal.Bv3FS.AAnYcst
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public EY5bX eszJ2B0a(io.netty.util.internal.Bv3FS.MY3jR mY3jR) {
            return new EY5bX(mY3jR, null);
        }
    }

    public /* synthetic */ EY5bX(io.netty.util.internal.Bv3FS.MY3jR mY3jR, MY3jR mY3jR2) {
        this(mY3jR);
    }

    public static EY5bX yeAakhkZ(Aa.MY3jR mY3jR, Bv3FS bv3FS, int i10, int i11) {
        EY5bX eY5bX = (EY5bX) ytgMq.eszJ2B0a();
        eY5bX.k85yoboL(mY3jR, bv3FS, i10, i11, mY3jR.maxCapacity());
        eY5bX.markReaderIndex();
        eY5bX.rE2D9ww();
        return eY5bX;
    }

    @Override // Aa.MY3jR
    public long akPTh9t(int i10) {
        return unwrap().akPTh9t(i10);
    }

    @Override // Aa.Bv3FS
    public int arrayOffset() {
        return unwrap().arrayOffset();
    }

    @Override // Aa.MY3jR
    public void baBvqf(int i10, int i11) {
        unwrap().baBvqf(i10, i11);
    }

    @Override // Aa.MY3jR
    public byte bzHsCEa(int i10) {
        return unwrap().bzHsCEa(i10);
    }

    @Override // Aa.Bv3FS
    public int capacity() {
        return unwrap().capacity();
    }

    @Override // Aa.Bv3FS
    public Bv3FS copy(int i10, int i11) {
        return unwrap().copy(i10, i11);
    }

    @Override // Aa.MY3jR
    public short dhljW(int i10) {
        return unwrap().dhljW(i10);
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public Bv3FS duplicate() {
        return jQ1un5PA().setIndex(readerIndex(), writerIndex());
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public byte getByte(int i10) {
        return unwrap().getByte(i10);
    }

    @Override // Aa.Bv3FS
    public Bv3FS getBytes(int i10, Bv3FS bv3FS, int i11, int i12) {
        unwrap().getBytes(i10, bv3FS, i11, i12);
        return this;
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public int getInt(int i10) {
        return unwrap().getInt(i10);
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public int getIntLE(int i10) {
        return unwrap().getIntLE(i10);
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public long getLong(int i10) {
        return unwrap().getLong(i10);
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public short getShort(int i10) {
        return unwrap().getShort(i10);
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public short getShortLE(int i10) {
        return unwrap().getShortLE(i10);
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public int getUnsignedMedium(int i10) {
        return unwrap().getUnsignedMedium(i10);
    }

    @Override // Aa.MY3jR
    public int kOOHmYh(int i10) {
        return unwrap().kOOHmYh(i10);
    }

    @Override // Aa.Bv3FS
    public long memoryAddress() {
        return unwrap().memoryAddress();
    }

    @Override // Aa.Bv3FS
    public ByteBuffer nioBuffer(int i10, int i11) {
        return unwrap().nioBuffer(i10, i11);
    }

    @Override // Aa.Bv3FS
    public ByteBuffer[] nioBuffers(int i10, int i11) {
        return unwrap().nioBuffers(i10, i11);
    }

    @Override // Aa.MY3jR
    public void oFBLnx7(int i10, int i11) {
        unwrap().oFBLnx7(i10, i11);
    }

    @Override // Aa.MY3jR
    public short oqgjooY(int i10) {
        return unwrap().oqgjooY(i10);
    }

    @Override // Aa.MY3jR
    public int pXVfQS(int i10) {
        return unwrap().pXVfQS(i10);
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public Bv3FS retainedDuplicate() {
        return yeAakhkZ(unwrap(), this, readerIndex(), writerIndex());
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public Bv3FS setByte(int i10, int i11) {
        unwrap().setByte(i10, i11);
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS setBytes(int i10, byte[] bArr, int i11, int i12) {
        unwrap().setBytes(i10, bArr, i11, i12);
        return this;
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public Bv3FS setInt(int i10, int i11) {
        unwrap().setInt(i10, i11);
        return this;
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public Bv3FS setShort(int i10, int i11) {
        unwrap().setShort(i10, i11);
        return this;
    }

    @Override // Aa.MY3jR
    public int wZvYQ(int i10) {
        return unwrap().wZvYQ(i10);
    }

    @Override // Aa.MY3jR
    public void zlPyDfl(int i10, int i11) {
        unwrap().zlPyDfl(i10, i11);
    }

    public EY5bX(io.netty.util.internal.Bv3FS.MY3jR mY3jR) {
        super(mY3jR);
    }

    @Override // Aa.Bv3FS
    public Bv3FS capacity(int i10) {
        unwrap().capacity(i10);
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS getBytes(int i10, byte[] bArr, int i11, int i12) {
        unwrap().getBytes(i10, bArr, i11, i12);
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS setBytes(int i10, Bv3FS bv3FS, int i11, int i12) {
        unwrap().setBytes(i10, bv3FS, i11, i12);
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS setBytes(int i10, ByteBuffer byteBuffer) {
        unwrap().setBytes(i10, byteBuffer);
        return this;
    }
}
