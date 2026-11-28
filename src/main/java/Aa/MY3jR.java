package Aa;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import kotlin.UByte;
import kotlin.UShort;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class MY3jR extends Bv3FS {
    public static final p269io.netty.util.Jg4Z0Io9 dNE3s;
    public static final p269io.netty.util.internal.logging.LNd998w fdmP9GD;
    public static final boolean pz7TsV;
    public static final boolean vskcqLTQ;
    public int gmzPK;
    public int njNibPNp;
    public int vo5p9AUA;
    public int xINpNt2d;
    public int zYD7SXW6;

    static {
        p269io.netty.util.internal.logging.LNd998w lNd998wAXYSYCVY = p269io.netty.util.internal.logging.N1vNRFSd.aXYSYCVY(MY3jR.class);
        fdmP9GD = lNd998wAXYSYCVY;
        if (p269io.netty.util.internal.LksRT6.eszJ2B0a("io.netty.buffer.checkAccessible")) {
            vskcqLTQ = p269io.netty.util.internal.LksRT6.zDWsfFRp("io.netty.buffer.checkAccessible", true);
        } else {
            vskcqLTQ = p269io.netty.util.internal.LksRT6.zDWsfFRp("io.netty.buffer.bytebuf.checkAccessible", true);
        }
        boolean zZDWsfFRp = p269io.netty.util.internal.LksRT6.zDWsfFRp("io.netty.buffer.checkBounds", true);
        pz7TsV = zZDWsfFRp;
        if (lNd998wAXYSYCVY.isDebugEnabled()) {
            lNd998wAXYSYCVY.debug("-D{}: {}", "io.netty.buffer.checkAccessible", Boolean.valueOf(vskcqLTQ));
            lNd998wAXYSYCVY.debug("-D{}: {}", "io.netty.buffer.checkBounds", Boolean.valueOf(zZDWsfFRp));
        }
        dNE3s = p269io.netty.util.XR9Xco.aXYSYCVY().eLbhX59K(Bv3FS.class);
    }

    public MY3jR(int i10) {
        p269io.netty.util.internal.VVpVRy.oZ7qYn(i10, "maxCapacity");
        this.xINpNt2d = i10;
    }

    public static void pGHyP(String str, int i10, int i11, int i12) {
        if (p269io.netty.util.internal.Lx1jI.aXYSYCVY(i10, i11, i12)) {
            throw new IndexOutOfBoundsException(String.format("%s: %d, length: %d (expected: range(0, %d))", str, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)));
        }
    }

    public static void yRhi0ouT(int i10, int i11, int i12) {
        if (i10 < 0 || i10 > i11 || i11 > i12) {
            throw new IndexOutOfBoundsException(String.format("readerIndex: %d, writerIndex: %d (expected: 0 <= readerIndex <= writerIndex <= capacity(%d))", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)));
        }
    }

    public static void zgyCN88q(Bv3FS bv3FS, int i10) {
        if (i10 > bv3FS.readableBytes()) {
            throw new IndexOutOfBoundsException(String.format("length(%d) exceeds src.readableBytes(%d) where src is: %s", Integer.valueOf(i10), Integer.valueOf(bv3FS.readableBytes()), bv3FS));
        }
    }

    public final void aB0u11() {
        this.zYD7SXW6 = 0;
        this.gmzPK = 0;
    }

    public abstract long akPTh9t(int i10);

    public final void asrpyB(int i10) {
        sgCXktTD();
        if (pz7TsV && this.njNibPNp > this.vo5p9AUA - i10) {
            throw new IndexOutOfBoundsException(String.format("readerIndex(%d) + length(%d) exceeds writerIndex(%d): %s", Integer.valueOf(this.njNibPNp), Integer.valueOf(i10), Integer.valueOf(this.vo5p9AUA), this));
        }
    }

    public final void ax4dV(int i10) {
        asrpyB(p269io.netty.util.internal.VVpVRy.oZ7qYn(i10, "minimumReadableBytes"));
    }

    public final void bJd1xA(int i10) {
        if (writerIndex() > i10) {
            cSo0B(Math.min(readerIndex(), i10), i10);
        }
    }

    public abstract void baBvqf(int i10, int i11);

    public abstract byte bzHsCEa(int i10);

    public final void cNOKsX(int i10, int i11, int i12, int i13) {
        qCP0O(i10, i11);
        if (pz7TsV) {
            pGHyP("srcIndex", i12, i11, i13);
        }
    }

    public final void cSo0B(int i10, int i11) {
        this.njNibPNp = i10;
        this.vo5p9AUA = i11;
    }

    public final void cn2fu(int i10) {
        qCP0O(i10, 1);
    }

    public abstract short dhljW(int i10);

    @Override // Aa.Bv3FS
    public Bv3FS discardSomeReadBytes() {
        int i10 = this.njNibPNp;
        if (i10 > 0) {
            if (i10 == this.vo5p9AUA) {
                sgCXktTD();
                gbFHS2(this.njNibPNp);
                this.njNibPNp = 0;
                this.vo5p9AUA = 0;
                return this;
            }
            if (i10 >= (capacity() >>> 1)) {
                int i11 = this.njNibPNp;
                setBytes(0, this, i11, this.vo5p9AUA - i11);
                int i12 = this.vo5p9AUA;
                int i13 = this.njNibPNp;
                this.vo5p9AUA = i12 - i13;
                gbFHS2(i13);
                this.njNibPNp = 0;
                return this;
            }
        }
        sgCXktTD();
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS duplicate() {
        sgCXktTD();
        return new BgOcqi(this);
    }

    public final void e13FQ6(int i10, int i11) {
        if (pz7TsV) {
            pGHyP("index", i10, i11, capacity());
        }
    }

    @Override // Aa.Bv3FS
    public boolean equals(Object obj) {
        return (obj instanceof Bv3FS) && U080F.rjljd6i(this, (Bv3FS) obj);
    }

    public O0DWnU gGesuy64() {
        return new O0DWnU(this);
    }

    public final void gbFHS2(int i10) {
        int i11 = this.gmzPK;
        if (i11 > i10) {
            this.gmzPK = i11 - i10;
            this.zYD7SXW6 -= i10;
            return;
        }
        this.gmzPK = 0;
        int i12 = this.zYD7SXW6;
        if (i12 <= i10) {
            this.zYD7SXW6 = 0;
        } else {
            this.zYD7SXW6 = i12 - i10;
        }
    }

    @Override // Aa.Bv3FS
    public byte getByte(int i10) {
        cn2fu(i10);
        return bzHsCEa(i10);
    }

    @Override // Aa.Bv3FS
    public Bv3FS getBytes(int i10, byte[] bArr) {
        getBytes(i10, bArr, 0, bArr.length);
        return this;
    }

    @Override // Aa.Bv3FS
    public int getInt(int i10) {
        qCP0O(i10, 4);
        return kOOHmYh(i10);
    }

    @Override // Aa.Bv3FS
    public int getIntLE(int i10) {
        qCP0O(i10, 4);
        return wZvYQ(i10);
    }

    @Override // Aa.Bv3FS
    public long getLong(int i10) {
        qCP0O(i10, 8);
        return akPTh9t(i10);
    }

    @Override // Aa.Bv3FS
    public int getMedium(int i10) {
        int unsignedMedium = getUnsignedMedium(i10);
        return (8388608 & unsignedMedium) != 0 ? unsignedMedium | p497q7.SFMiYa.QR_KEY_BLACK : unsignedMedium;
    }

    @Override // Aa.Bv3FS
    public short getShort(int i10) {
        qCP0O(i10, 2);
        return oqgjooY(i10);
    }

    @Override // Aa.Bv3FS
    public short getShortLE(int i10) {
        qCP0O(i10, 2);
        return dhljW(i10);
    }

    @Override // Aa.Bv3FS
    public short getUnsignedByte(int i10) {
        return (short) (getByte(i10) & UByte.MAX_VALUE);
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
        qCP0O(i10, 3);
        return pXVfQS(i10);
    }

    @Override // Aa.Bv3FS
    public int getUnsignedShort(int i10) {
        return getShort(i10) & UShort.MAX_VALUE;
    }

    @Override // Aa.Bv3FS
    public int hashCode() {
        return U080F.zPJpxWz(this);
    }

    @Override // Aa.Bv3FS
    public boolean isReadOnly() {
        return false;
    }

    @Override // Aa.Bv3FS
    public boolean isReadable() {
        return this.vo5p9AUA > this.njNibPNp;
    }

    public abstract int kOOHmYh(int i10);

    @Override // Aa.Bv3FS
    public Bv3FS markReaderIndex() {
        this.gmzPK = this.njNibPNp;
        return this;
    }

    @Override // Aa.Bv3FS
    public int maxCapacity() {
        return this.xINpNt2d;
    }

    @Override // Aa.Bv3FS
    public int maxWritableBytes() {
        return maxCapacity() - this.vo5p9AUA;
    }

    public final void nZaGFW(int i10) {
        int iWriterIndex = writerIndex();
        int i11 = iWriterIndex + i10;
        if ((i11 <= capacity()) && (i11 >= 0)) {
            sgCXktTD();
            return;
        }
        if (pz7TsV && (i11 < 0 || i11 > this.xINpNt2d)) {
            sgCXktTD();
            throw new IndexOutOfBoundsException(String.format("writerIndex(%d) + minWritableBytes(%d) exceeds maxCapacity(%d): %s", Integer.valueOf(iWriterIndex), Integer.valueOf(i10), Integer.valueOf(this.xINpNt2d), this));
        }
        int iMaxFastWritableBytes = maxFastWritableBytes();
        capacity(iMaxFastWritableBytes >= i10 ? iWriterIndex + iMaxFastWritableBytes : alloc().calculateNewCapacity(i11, this.xINpNt2d));
    }

    @Override // Aa.Bv3FS
    public ByteBuffer nioBuffer() {
        return nioBuffer(this.njNibPNp, readableBytes());
    }

    public Bv3FS o2Yc6s8(int i10, int i11) {
        return slice(i10, i11).retain();
    }

    public abstract void oFBLnx7(int i10, int i11);

    public final void oG3PNj(int i10) {
        this.xINpNt2d = i10;
    }

    public Bv3FS oZuW0(Bv3FS bv3FS, int i10) {
        if (pz7TsV) {
            zgyCN88q(bv3FS, i10);
        }
        writeBytes(bv3FS, bv3FS.readerIndex(), i10);
        bv3FS.readerIndex(bv3FS.readerIndex() + i10);
        return this;
    }

    public abstract short oqgjooY(int i10);

    @Override // Aa.Bv3FS
    public Bv3FS order(ByteOrder byteOrder) {
        if (byteOrder == order()) {
            return this;
        }
        p269io.netty.util.internal.VVpVRy.eLbhX59K(byteOrder, "endianness");
        return gGesuy64();
    }

    public abstract int pXVfQS(int i10);

    public byte pfHToxF() {
        asrpyB(1);
        int i10 = this.njNibPNp;
        byte bBzHsCEa = bzHsCEa(i10);
        this.njNibPNp = i10 + 1;
        return bBzHsCEa;
    }

    public Bv3FS pv6OM(int i10) {
        nZaGFW(p269io.netty.util.internal.VVpVRy.oZ7qYn(i10, "minWritableBytes"));
        return this;
    }

    public final void qCP0O(int i10, int i11) {
        sgCXktTD();
        e13FQ6(i10, i11);
    }

    public final void rCZ0V(int i10) {
        sgCXktTD();
        if (pz7TsV) {
            if (i10 < 0 || i10 > maxCapacity()) {
                throw new IllegalArgumentException("newCapacity: " + i10 + " (expected: 0-" + maxCapacity() + ')');
            }
        }
    }

    public Bv3FS rE2D9ww() {
        this.zYD7SXW6 = this.vo5p9AUA;
        return this;
    }

    @Override // Aa.Bv3FS
    public int readInt() {
        asrpyB(4);
        int iKOOHmYh = kOOHmYh(this.njNibPNp);
        this.njNibPNp += 4;
        return iKOOHmYh;
    }

    @Override // Aa.Bv3FS
    public short readShort() {
        asrpyB(2);
        short sOqgjooY = oqgjooY(this.njNibPNp);
        this.njNibPNp += 2;
        return sOqgjooY;
    }

    @Override // Aa.Bv3FS
    public short readUnsignedByte() {
        return (short) (pfHToxF() & UByte.MAX_VALUE);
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
        return this.vo5p9AUA - this.njNibPNp;
    }

    @Override // Aa.Bv3FS
    public int readerIndex() {
        return this.njNibPNp;
    }

    @Override // Aa.Bv3FS
    public Bv3FS resetReaderIndex() {
        readerIndex(this.gmzPK);
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS retainedDuplicate() {
        return duplicate().retain();
    }

    @Override // Aa.Bv3FS
    public Bv3FS setByte(int i10, int i11) {
        cn2fu(i10);
        baBvqf(i10, i11);
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS setIndex(int i10, int i11) {
        if (pz7TsV) {
            yRhi0ouT(i10, i11, capacity());
        }
        cSo0B(i10, i11);
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS setInt(int i10, int i11) {
        qCP0O(i10, 4);
        zlPyDfl(i10, i11);
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS setShort(int i10, int i11) {
        qCP0O(i10, 2);
        oFBLnx7(i10, i11);
        return this;
    }

    public final void sgCXktTD() {
        if (vskcqLTQ && !isAccessible()) {
            throw new p269io.netty.util.SFMiYa(0);
        }
    }

    @Override // Aa.Bv3FS
    public Bv3FS skipBytes(int i10) {
        ax4dV(i10);
        this.njNibPNp += i10;
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS slice() {
        return slice(this.njNibPNp, readableBytes());
    }

    public final void supclA(int i10, int i11, int i12, int i13) {
        qCP0O(i10, i11);
        if (pz7TsV) {
            pGHyP("dstIndex", i12, i11, i13);
        }
    }

    @Override // Aa.Bv3FS
    public String toString(int i10, int i11, Charset charset) {
        return U080F.dUI84(this, i10, i11, charset);
    }

    public Bv3FS u4hrVG5i() {
        this.vo5p9AUA = 0;
        this.njNibPNp = 0;
        return this;
    }

    public abstract int wZvYQ(int i10);

    @Override // Aa.Bv3FS
    public int writableBytes() {
        return capacity() - this.vo5p9AUA;
    }

    @Override // Aa.Bv3FS
    public Bv3FS writeByte(int i10) {
        nZaGFW(1);
        int i11 = this.vo5p9AUA;
        this.vo5p9AUA = i11 + 1;
        baBvqf(i11, i10);
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS writeBytes(byte[] bArr, int i10, int i11) {
        pv6OM(i11);
        setBytes(this.vo5p9AUA, bArr, i10, i11);
        this.vo5p9AUA += i11;
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS writeInt(int i10) {
        nZaGFW(4);
        zlPyDfl(this.vo5p9AUA, i10);
        this.vo5p9AUA += 4;
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS writeShort(int i10) {
        nZaGFW(2);
        oFBLnx7(this.vo5p9AUA, i10);
        this.vo5p9AUA += 2;
        return this;
    }

    @Override // Aa.Bv3FS
    public int writerIndex() {
        return this.vo5p9AUA;
    }

    public abstract void zlPyDfl(int i10, int i11);

    @Override // java.lang.Comparable
    public int compareTo(Bv3FS bv3FS) {
        return U080F.aXYSYCVY(this, bv3FS);
    }

    @Override // Aa.Bv3FS
    public boolean isReadable(int i10) {
        return this.vo5p9AUA - this.njNibPNp >= i10;
    }

    @Override // Aa.Bv3FS
    public Bv3FS readerIndex(int i10) {
        if (pz7TsV) {
            yRhi0ouT(i10, this.vo5p9AUA, capacity());
        }
        this.njNibPNp = i10;
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS slice(int i10, int i11) {
        sgCXktTD();
        return new Kuh1mAB7(this, i10, i11);
    }

    @Override // Aa.Bv3FS
    public String toString() {
        if (refCnt() == 0) {
            return p269io.netty.util.internal.H8UuVVi.rjljd6i(this) + "(freed)";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(p269io.netty.util.internal.H8UuVVi.rjljd6i(this));
        sb2.append("(ridx: ");
        sb2.append(this.njNibPNp);
        sb2.append(", widx: ");
        sb2.append(this.vo5p9AUA);
        sb2.append(", cap: ");
        sb2.append(capacity());
        if (this.xINpNt2d != Integer.MAX_VALUE) {
            sb2.append('/');
            sb2.append(this.xINpNt2d);
        }
        Bv3FS bv3FSUnwrap = unwrap();
        if (bv3FSUnwrap != null) {
            sb2.append(", unwrapped: ");
            sb2.append(bv3FSUnwrap);
        }
        sb2.append(')');
        return sb2.toString();
    }

    @Override // Aa.Bv3FS
    public Bv3FS writerIndex(int i10) {
        if (pz7TsV) {
            yRhi0ouT(this.njNibPNp, i10, capacity());
        }
        this.vo5p9AUA = i10;
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS writeBytes(byte[] bArr) {
        writeBytes(bArr, 0, bArr.length);
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS writeBytes(Bv3FS bv3FS) {
        oZuW0(bv3FS, bv3FS.readableBytes());
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS writeBytes(Bv3FS bv3FS, int i10, int i11) {
        pv6OM(i11);
        setBytes(this.vo5p9AUA, bv3FS, i10, i11);
        this.vo5p9AUA += i11;
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS writeBytes(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        nZaGFW(iRemaining);
        setBytes(this.vo5p9AUA, byteBuffer);
        this.vo5p9AUA += iRemaining;
        return this;
    }
}
