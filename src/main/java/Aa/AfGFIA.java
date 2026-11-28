package Aa;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AfGFIA extends LNd998w {
    public static final p269io.netty.util.internal.Bv3FS lw3QOa = p269io.netty.util.internal.Bv3FS.aXYSYCVY(new MY3jR());
    public int ytgMq;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements io.netty.util.internal.Bv3FS.AAnYcst {
        @Override // io.netty.util.internal.Bv3FS.AAnYcst
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public AfGFIA eszJ2B0a(io.netty.util.internal.Bv3FS.MY3jR mY3jR) {
            return new AfGFIA(mY3jR, null);
        }
    }

    public /* synthetic */ AfGFIA(io.netty.util.internal.Bv3FS.MY3jR mY3jR, MY3jR mY3jR2) {
        this(mY3jR);
    }

    public static AfGFIA nCkWf(Aa.MY3jR mY3jR, Bv3FS bv3FS, int i10, int i11) {
        XbU7b.ixFdeR(i10, i11, mY3jR);
        return wzitIAJ8(mY3jR, bv3FS, i10, i11);
    }

    public static AfGFIA wzitIAJ8(Aa.MY3jR mY3jR, Bv3FS bv3FS, int i10, int i11) {
        AfGFIA afGFIA = (AfGFIA) lw3QOa.eszJ2B0a();
        afGFIA.k85yoboL(mY3jR, bv3FS, 0, i11, i11);
        afGFIA.aB0u11();
        afGFIA.ytgMq = i10;
        return afGFIA;
    }

    private int yeAakhkZ(int i10) {
        return i10 + this.ytgMq;
    }

    @Override // Aa.MY3jR
    public long akPTh9t(int i10) {
        return unwrap().akPTh9t(yeAakhkZ(i10));
    }

    @Override // Aa.Bv3FS
    public int arrayOffset() {
        return yeAakhkZ(unwrap().arrayOffset());
    }

    @Override // Aa.MY3jR
    public void baBvqf(int i10, int i11) {
        unwrap().baBvqf(yeAakhkZ(i10), i11);
    }

    @Override // Aa.MY3jR
    public byte bzHsCEa(int i10) {
        return unwrap().bzHsCEa(yeAakhkZ(i10));
    }

    @Override // Aa.Bv3FS
    public int capacity() {
        return maxCapacity();
    }

    @Override // Aa.Bv3FS
    public Bv3FS copy(int i10, int i11) {
        e13FQ6(i10, i11);
        return unwrap().copy(yeAakhkZ(i10), i11);
    }

    @Override // Aa.MY3jR
    public short dhljW(int i10) {
        return unwrap().dhljW(yeAakhkZ(i10));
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

    @Override // Aa.MY3jR
    public int kOOHmYh(int i10) {
        return unwrap().kOOHmYh(yeAakhkZ(i10));
    }

    @Override // Aa.Bv3FS
    public long memoryAddress() {
        return unwrap().memoryAddress() + ((long) this.ytgMq);
    }

    @Override // Aa.Bv3FS
    public ByteBuffer nioBuffer(int i10, int i11) {
        e13FQ6(i10, i11);
        return unwrap().nioBuffer(yeAakhkZ(i10), i11);
    }

    @Override // Aa.Bv3FS
    public ByteBuffer[] nioBuffers(int i10, int i11) {
        e13FQ6(i10, i11);
        return unwrap().nioBuffers(yeAakhkZ(i10), i11);
    }

    @Override // Aa.MY3jR
    public Bv3FS o2Yc6s8(int i10, int i11) {
        e13FQ6(i10, i11);
        return wzitIAJ8(unwrap(), this, yeAakhkZ(i10), i11);
    }

    @Override // Aa.MY3jR
    public void oFBLnx7(int i10, int i11) {
        unwrap().oFBLnx7(yeAakhkZ(i10), i11);
    }

    @Override // Aa.MY3jR
    public short oqgjooY(int i10) {
        return unwrap().oqgjooY(yeAakhkZ(i10));
    }

    @Override // Aa.MY3jR
    public int pXVfQS(int i10) {
        return unwrap().pXVfQS(yeAakhkZ(i10));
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

    @Override // Aa.LNd998w, Aa.MY3jR, Aa.Bv3FS
    public Bv3FS slice(int i10, int i11) {
        e13FQ6(i10, i11);
        return super.slice(yeAakhkZ(i10), i11);
    }

    @Override // Aa.MY3jR
    public int wZvYQ(int i10) {
        return unwrap().wZvYQ(yeAakhkZ(i10));
    }

    @Override // Aa.MY3jR
    public void zlPyDfl(int i10, int i11) {
        unwrap().zlPyDfl(yeAakhkZ(i10), i11);
    }

    public AfGFIA(io.netty.util.internal.Bv3FS.MY3jR mY3jR) {
        super(mY3jR);
    }

    @Override // Aa.Bv3FS
    public Bv3FS capacity(int i10) {
        throw new UnsupportedOperationException("sliced buffer");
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
}
