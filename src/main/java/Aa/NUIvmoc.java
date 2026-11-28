package Aa;

import com.paytm.network.utils.CJRNetworkConstants;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ReadOnlyBufferException;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class NUIvmoc extends Bv3FS {
    public static final long fdmP9GD;
    public static final ByteBuffer xINpNt2d;
    public final String gmzPK;
    public final VVpVRy njNibPNp;
    public final ByteOrder vo5p9AUA;
    public NUIvmoc zYD7SXW6;

    static {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(0);
        xINpNt2d = byteBufferAllocateDirect;
        long jRtsRj = 0;
        try {
            if (p269io.netty.util.internal.U080F.sVizei()) {
                jRtsRj = p269io.netty.util.internal.U080F.rtsRj(byteBufferAllocateDirect);
            }
        } catch (Throwable unused) {
        }
        fdmP9GD = jRtsRj;
    }

    public NUIvmoc(VVpVRy vVpVRy) {
        this(vVpVRy, ByteOrder.BIG_ENDIAN);
    }

    public ByteBuffer[] akPTh9t() {
        return new ByteBuffer[]{xINpNt2d};
    }

    @Override // Aa.Bv3FS
    public VVpVRy alloc() {
        return this.njNibPNp;
    }

    @Override // Aa.Bv3FS
    public byte[] array() {
        return p269io.netty.util.internal.XbU7b.aXYSYCVY;
    }

    @Override // Aa.Bv3FS
    public int arrayOffset() {
        return 0;
    }

    public final Bv3FS bzHsCEa(int i10) {
        if (i10 == 0) {
            return this;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // Aa.Bv3FS
    public int capacity() {
        return 0;
    }

    @Override // Aa.Bv3FS
    public Bv3FS copy(int i10, int i11) {
        return kOOHmYh(i10, i11);
    }

    @Override // Aa.Bv3FS
    public boolean equals(Object obj) {
        return (obj instanceof Bv3FS) && !((Bv3FS) obj).isReadable();
    }

    @Override // Aa.Bv3FS
    public byte getByte(int i10) {
        throw new IndexOutOfBoundsException();
    }

    @Override // Aa.Bv3FS
    public Bv3FS getBytes(int i10, Bv3FS bv3FS, int i11, int i12) {
        return kOOHmYh(i10, i12);
    }

    @Override // Aa.Bv3FS
    public int getInt(int i10) {
        throw new IndexOutOfBoundsException();
    }

    @Override // Aa.Bv3FS
    public int getIntLE(int i10) {
        throw new IndexOutOfBoundsException();
    }

    @Override // Aa.Bv3FS
    public long getLong(int i10) {
        throw new IndexOutOfBoundsException();
    }

    @Override // Aa.Bv3FS
    public int getMedium(int i10) {
        throw new IndexOutOfBoundsException();
    }

    @Override // Aa.Bv3FS
    public short getShort(int i10) {
        throw new IndexOutOfBoundsException();
    }

    @Override // Aa.Bv3FS
    public short getShortLE(int i10) {
        throw new IndexOutOfBoundsException();
    }

    @Override // Aa.Bv3FS
    public short getUnsignedByte(int i10) {
        throw new IndexOutOfBoundsException();
    }

    @Override // Aa.Bv3FS
    public long getUnsignedInt(int i10) {
        throw new IndexOutOfBoundsException();
    }

    @Override // Aa.Bv3FS
    public long getUnsignedIntLE(int i10) {
        throw new IndexOutOfBoundsException();
    }

    @Override // Aa.Bv3FS
    public int getUnsignedMedium(int i10) {
        throw new IndexOutOfBoundsException();
    }

    @Override // Aa.Bv3FS
    public int getUnsignedShort(int i10) {
        throw new IndexOutOfBoundsException();
    }

    @Override // Aa.Bv3FS
    public boolean hasArray() {
        return true;
    }

    @Override // Aa.Bv3FS
    public boolean hasMemoryAddress() {
        return fdmP9GD != 0;
    }

    @Override // Aa.Bv3FS
    public int hashCode() {
        return 1;
    }

    @Override // Aa.Bv3FS
    public ByteBuffer internalNioBuffer(int i10, int i11) {
        return xINpNt2d;
    }

    @Override // Aa.Bv3FS
    public boolean isContiguous() {
        return true;
    }

    @Override // Aa.Bv3FS
    public boolean isDirect() {
        return true;
    }

    @Override // Aa.Bv3FS
    public boolean isReadOnly() {
        return false;
    }

    @Override // Aa.Bv3FS
    public boolean isReadable() {
        return false;
    }

    public final Bv3FS kOOHmYh(int i10, int i11) {
        p269io.netty.util.internal.VVpVRy.oZ7qYn(i11, "length");
        if (i10 == 0 && i11 == 0) {
            return this;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // Aa.Bv3FS
    public int maxCapacity() {
        return 0;
    }

    @Override // Aa.Bv3FS
    public int maxWritableBytes() {
        return 0;
    }

    @Override // Aa.Bv3FS
    public long memoryAddress() {
        if (hasMemoryAddress()) {
            return fdmP9GD;
        }
        throw new UnsupportedOperationException();
    }

    @Override // Aa.Bv3FS
    public ByteBuffer nioBuffer() {
        return xINpNt2d;
    }

    @Override // Aa.Bv3FS
    public int nioBufferCount() {
        return 1;
    }

    @Override // Aa.Bv3FS
    public ByteBuffer[] nioBuffers(int i10, int i11) {
        kOOHmYh(i10, i11);
        return akPTh9t();
    }

    public String oqgjooY(Charset charset) {
        return "";
    }

    @Override // Aa.Bv3FS
    public ByteOrder order() {
        return this.vo5p9AUA;
    }

    @Override // Aa.Bv3FS
    public int readInt() {
        throw new IndexOutOfBoundsException();
    }

    @Override // Aa.Bv3FS
    public short readShort() {
        throw new IndexOutOfBoundsException();
    }

    @Override // Aa.Bv3FS
    public short readUnsignedByte() {
        throw new IndexOutOfBoundsException();
    }

    @Override // Aa.Bv3FS
    public long readUnsignedInt() {
        throw new IndexOutOfBoundsException();
    }

    @Override // Aa.Bv3FS
    public int readUnsignedShort() {
        throw new IndexOutOfBoundsException();
    }

    @Override // Aa.Bv3FS
    public int readableBytes() {
        return 0;
    }

    @Override // Aa.Bv3FS
    public int readerIndex() {
        return 0;
    }

    @Override // p269io.netty.util.JmXmcSi
    public int refCnt() {
        return 1;
    }

    @Override // p269io.netty.util.JmXmcSi
    public boolean release() {
        return false;
    }

    @Override // Aa.Bv3FS
    public Bv3FS setByte(int i10, int i11) {
        throw new IndexOutOfBoundsException();
    }

    @Override // Aa.Bv3FS
    public Bv3FS setBytes(int i10, Bv3FS bv3FS, int i11, int i12) {
        return kOOHmYh(i10, i12);
    }

    @Override // Aa.Bv3FS
    public Bv3FS setIndex(int i10, int i11) {
        bzHsCEa(i10);
        bzHsCEa(i11);
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS setInt(int i10, int i11) {
        throw new IndexOutOfBoundsException();
    }

    @Override // Aa.Bv3FS
    public Bv3FS setShort(int i10, int i11) {
        throw new IndexOutOfBoundsException();
    }

    @Override // Aa.Bv3FS
    public Bv3FS skipBytes(int i10) {
        return wZvYQ(i10);
    }

    @Override // Aa.Bv3FS
    public String toString(int i10, int i11, Charset charset) {
        kOOHmYh(i10, i11);
        return oqgjooY(charset);
    }

    @Override // Aa.Bv3FS
    public Bv3FS unwrap() {
        return null;
    }

    public final Bv3FS wZvYQ(int i10) {
        p269io.netty.util.internal.VVpVRy.oZ7qYn(i10, "length");
        if (i10 == 0) {
            return this;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // Aa.Bv3FS
    public int writableBytes() {
        return 0;
    }

    @Override // Aa.Bv3FS
    public Bv3FS writeByte(int i10) {
        throw new IndexOutOfBoundsException();
    }

    @Override // Aa.Bv3FS
    public Bv3FS writeBytes(Bv3FS bv3FS) {
        return wZvYQ(bv3FS.readableBytes());
    }

    @Override // Aa.Bv3FS
    public Bv3FS writeInt(int i10) {
        throw new IndexOutOfBoundsException();
    }

    @Override // Aa.Bv3FS
    public Bv3FS writeShort(int i10) {
        throw new IndexOutOfBoundsException();
    }

    @Override // Aa.Bv3FS
    public int writerIndex() {
        return 0;
    }

    public NUIvmoc(VVpVRy vVpVRy, ByteOrder byteOrder) {
        this.njNibPNp = (VVpVRy) p269io.netty.util.internal.VVpVRy.eLbhX59K(vVpVRy, "alloc");
        this.vo5p9AUA = byteOrder;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(p269io.netty.util.internal.H8UuVVi.rjljd6i(this));
        sb2.append(byteOrder == ByteOrder.BIG_ENDIAN ? CJRNetworkConstants.HEADER_AKAMAI_DATA_BE : "LE");
        this.gmzPK = sb2.toString();
    }

    @Override // Aa.Bv3FS
    public Bv3FS capacity(int i10) {
        throw new ReadOnlyBufferException();
    }

    @Override // java.lang.Comparable
    public int compareTo(Bv3FS bv3FS) {
        return bv3FS.isReadable() ? -1 : 0;
    }

    @Override // Aa.Bv3FS
    public Bv3FS getBytes(int i10, byte[] bArr) {
        return kOOHmYh(i10, bArr.length);
    }

    @Override // Aa.Bv3FS
    public boolean isReadable(int i10) {
        return false;
    }

    @Override // Aa.Bv3FS
    public ByteBuffer nioBuffer(int i10, int i11) {
        kOOHmYh(i10, i11);
        return nioBuffer();
    }

    @Override // Aa.Bv3FS
    public Bv3FS order(ByteOrder byteOrder) {
        if (p269io.netty.util.internal.VVpVRy.eLbhX59K(byteOrder, "endianness") == order()) {
            return this;
        }
        NUIvmoc nUIvmoc = this.zYD7SXW6;
        if (nUIvmoc != null) {
            return nUIvmoc;
        }
        NUIvmoc nUIvmoc2 = new NUIvmoc(alloc(), byteOrder);
        this.zYD7SXW6 = nUIvmoc2;
        return nUIvmoc2;
    }

    @Override // Aa.Bv3FS
    public Bv3FS readerIndex(int i10) {
        return bzHsCEa(i10);
    }

    @Override // p269io.netty.util.JmXmcSi
    public boolean release(int i10) {
        return false;
    }

    @Override // Aa.Bv3FS
    public Bv3FS setBytes(int i10, byte[] bArr, int i11, int i12) {
        return kOOHmYh(i10, i12);
    }

    @Override // Aa.Bv3FS
    public Bv3FS slice(int i10, int i11) {
        return kOOHmYh(i10, i11);
    }

    @Override // Aa.Bv3FS
    public Bv3FS writeBytes(Bv3FS bv3FS, int i10, int i11) {
        return wZvYQ(i11);
    }

    @Override // Aa.Bv3FS
    public Bv3FS writerIndex(int i10) {
        return bzHsCEa(i10);
    }

    @Override // Aa.Bv3FS
    public Bv3FS getBytes(int i10, byte[] bArr, int i11, int i12) {
        return kOOHmYh(i10, i12);
    }

    @Override // p269io.netty.util.JmXmcSi
    public Bv3FS retain() {
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS setBytes(int i10, ByteBuffer byteBuffer) {
        return kOOHmYh(i10, byteBuffer.remaining());
    }

    @Override // Aa.Bv3FS
    public String toString() {
        return this.gmzPK;
    }

    @Override // p269io.netty.util.JmXmcSi
    public Bv3FS touch() {
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS writeBytes(byte[] bArr) {
        return wZvYQ(bArr.length);
    }

    @Override // p269io.netty.util.JmXmcSi
    public Bv3FS retain(int i10) {
        return this;
    }

    @Override // p269io.netty.util.JmXmcSi
    public Bv3FS touch(Object obj) {
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS writeBytes(byte[] bArr, int i10, int i11) {
        return wZvYQ(i11);
    }

    @Override // Aa.Bv3FS
    public Bv3FS writeBytes(ByteBuffer byteBuffer) {
        return wZvYQ(byteBuffer.remaining());
    }

    @Override // Aa.Bv3FS
    public Bv3FS discardSomeReadBytes() {
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS duplicate() {
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS markReaderIndex() {
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS resetReaderIndex() {
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS retainedDuplicate() {
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS slice() {
        return this;
    }
}
