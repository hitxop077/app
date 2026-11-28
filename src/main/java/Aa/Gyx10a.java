package Aa;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class Gyx10a extends RFQ3AA8 {
    public final Bv3FS i2VlO;

    public Gyx10a(Bv3FS bv3FS) {
        this(bv3FS, bv3FS.readerIndex(), bv3FS.writerIndex());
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
        return unwrap().arrayOffset();
    }

    @Override // Aa.Bv3FS
    public int capacity() {
        return unwrap().capacity();
    }

    @Override // Aa.Bv3FS
    public Bv3FS copy(int i10, int i11) {
        return unwrap().copy(i10, i11);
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
        return unwrap().memoryAddress();
    }

    @Override // Aa.Bv3FS
    public int nioBufferCount() {
        return unwrap().nioBufferCount();
    }

    @Override // Aa.Bv3FS
    public ByteBuffer[] nioBuffers(int i10, int i11) {
        return unwrap().nioBuffers(i10, i11);
    }

    @Override // Aa.Bv3FS
    public ByteOrder order() {
        return unwrap().order();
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

    @Override // Aa.MY3jR, Aa.Bv3FS
    public Bv3FS slice(int i10, int i11) {
        return unwrap().slice(i10, i11);
    }

    @Override // Aa.Bv3FS
    public Bv3FS unwrap() {
        return this.i2VlO;
    }

    public Gyx10a(Bv3FS bv3FS, int i10, int i11) {
        super(bv3FS.maxCapacity());
        if (bv3FS instanceof Gyx10a) {
            this.i2VlO = ((Gyx10a) bv3FS).i2VlO;
        } else if (bv3FS instanceof LNd998w) {
            this.i2VlO = bv3FS.unwrap();
        } else {
            this.i2VlO = bv3FS;
        }
        setIndex(i10, i11);
        markReaderIndex();
        rE2D9ww();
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
