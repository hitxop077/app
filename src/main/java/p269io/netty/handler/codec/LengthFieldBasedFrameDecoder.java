package p269io.netty.handler.codec;

import Aa.Bv3FS;
import Da.LNd998w;
import Da.RFQ3AA8;
import Da.XbU7b;
import java.nio.ByteOrder;
import java.util.List;
import p269io.netty.channel.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class LengthFieldBasedFrameDecoder extends ByteToMessageDecoder {
    public long aunfN;
    public int c7YX1WU9;
    public final int cOkM2;
    public boolean gzG2nSGx;
    public final int kEFka3;
    public final int lw3QOa;
    public long lxTJQA;
    public final boolean nhkrxQ;
    public final int qLTwSRg;
    public final int sRtu3PUY;
    public final ByteOrder xnFvJEz;
    public final int ytgMq;

    public LengthFieldBasedFrameDecoder(int i10, int i11, int i12, int i13, int i14) {
        this(i10, i11, i12, i13, i14, true);
    }

    public static void aNB31q(Bv3FS bv3FS, long j10, int i10) {
        bv3FS.skipBytes(i10);
        throw new RFQ3AA8("Adjusted frame length (" + j10 + ") is less than lengthFieldEndOffset: " + i10);
    }

    public static void fIz14cTt(Bv3FS bv3FS, long j10, int i10) {
        bv3FS.skipBytes(i10);
        throw new RFQ3AA8("negative pre-adjustment length field: " + j10);
    }

    public static void ydGaB1bU(Bv3FS bv3FS, long j10, int i10) {
        bv3FS.skipBytes((int) j10);
        throw new RFQ3AA8("Adjusted frame length (" + j10 + ") is less than initialBytesToStrip: " + i10);
    }

    public final void ceTXybVl(Bv3FS bv3FS) {
        long j10 = this.lxTJQA;
        int iMin = (int) Math.min(j10, bv3FS.readableBytes());
        bv3FS.skipBytes(iMin);
        this.lxTJQA = j10 - ((long) iMin);
        sgXstV(false);
    }

    public final void d3penA(Bv3FS bv3FS, long j10) {
        long j11 = j10 - ((long) bv3FS.readableBytes());
        this.aunfN = j10;
        if (j11 < 0) {
            bv3FS.skipBytes((int) j10);
        } else {
            this.gzG2nSGx = true;
            this.lxTJQA = j11;
            bv3FS.skipBytes(bv3FS.readableBytes());
        }
        sgXstV(true);
    }

    @Override // p269io.netty.handler.codec.ByteToMessageDecoder
    public final void eImdmIyv(VVpVRy vVpVRy, Bv3FS bv3FS, List list) {
        Object objEgsKh = egsKh(vVpVRy, bv3FS);
        if (objEgsKh != null) {
            list.add(objEgsKh);
        }
    }

    public Object egsKh(VVpVRy vVpVRy, Bv3FS bv3FS) {
        long j10 = 0;
        if (this.c7YX1WU9 == -1) {
            if (this.gzG2nSGx) {
                ceTXybVl(bv3FS);
            }
            if (bv3FS.readableBytes() < this.lw3QOa) {
                return null;
            }
            long jSVizei = sVizei(bv3FS, bv3FS.readerIndex() + this.sRtu3PUY, this.ytgMq, this.xnFvJEz);
            if (jSVizei < 0) {
                fIz14cTt(bv3FS, jSVizei, this.lw3QOa);
            }
            int i10 = this.qLTwSRg;
            int i11 = this.lw3QOa;
            long j11 = jSVizei + ((long) (i10 + i11));
            if (j11 < i11) {
                aNB31q(bv3FS, j11, i11);
            }
            if (j11 > this.cOkM2) {
                d3penA(bv3FS, j11);
                return null;
            }
            this.c7YX1WU9 = (int) j11;
            j10 = j11;
        }
        int i12 = bv3FS.readableBytes();
        int i13 = this.c7YX1WU9;
        if (i12 < i13) {
            return null;
        }
        int i14 = this.kEFka3;
        if (i14 > i13) {
            ydGaB1bU(bv3FS, j10, i14);
        }
        bv3FS.skipBytes(this.kEFka3);
        int i15 = bv3FS.readerIndex();
        int i16 = this.c7YX1WU9 - this.kEFka3;
        Bv3FS bv3FSF4bPf = f4bPf(vVpVRy, bv3FS, i15, i16);
        bv3FS.readerIndex(i15 + i16);
        this.c7YX1WU9 = -1;
        return bv3FSF4bPf;
    }

    public abstract Bv3FS f4bPf(VVpVRy vVpVRy, Bv3FS bv3FS, int i10, int i11);

    public final void myMyVU(long j10) {
        if (j10 <= 0) {
            throw new XbU7b("Adjusted frame length exceeds " + this.cOkM2 + " - discarding");
        }
        throw new XbU7b("Adjusted frame length exceeds " + this.cOkM2 + ": " + j10 + " - discarded");
    }

    public long sVizei(Bv3FS bv3FS, int i10, int i11, ByteOrder byteOrder) {
        int unsignedByte;
        Bv3FS bv3FSOrder = bv3FS.order(byteOrder);
        if (i11 == 1) {
            unsignedByte = bv3FSOrder.getUnsignedByte(i10);
        } else if (i11 == 2) {
            unsignedByte = bv3FSOrder.getUnsignedShort(i10);
        } else {
            if (i11 != 3) {
                if (i11 == 4) {
                    return bv3FSOrder.getUnsignedInt(i10);
                }
                if (i11 == 8) {
                    return bv3FSOrder.getLong(i10);
                }
                throw new LNd998w("unsupported lengthFieldLength: " + this.ytgMq + " (expected: 1, 2, 3, 4, or 8)");
            }
            unsignedByte = bv3FSOrder.getUnsignedMedium(i10);
        }
        return unsignedByte;
    }

    public final void sgXstV(boolean z10) {
        if (this.lxTJQA != 0) {
            if (this.nhkrxQ && z10) {
                myMyVU(this.aunfN);
                return;
            }
            return;
        }
        long j10 = this.aunfN;
        this.aunfN = 0L;
        this.gzG2nSGx = false;
        if (!this.nhkrxQ || z10) {
            myMyVU(j10);
        }
    }

    public LengthFieldBasedFrameDecoder(int i10, int i11, int i12, int i13, int i14, boolean z10) {
        this(ByteOrder.BIG_ENDIAN, i10, i11, i12, i13, i14, z10);
    }

    public LengthFieldBasedFrameDecoder(ByteOrder byteOrder, int i10, int i11, int i12, int i13, int i14, boolean z10) {
        this.c7YX1WU9 = -1;
        this.xnFvJEz = (ByteOrder) p269io.netty.util.internal.VVpVRy.eLbhX59K(byteOrder, "byteOrder");
        p269io.netty.util.internal.VVpVRy.osx7Pl0E(i10, "maxFrameLength");
        p269io.netty.util.internal.VVpVRy.oZ7qYn(i11, "lengthFieldOffset");
        p269io.netty.util.internal.VVpVRy.oZ7qYn(i14, "initialBytesToStrip");
        if (i11 <= i10 - i12) {
            this.cOkM2 = i10;
            this.sRtu3PUY = i11;
            this.ytgMq = i12;
            this.qLTwSRg = i13;
            this.lw3QOa = i11 + i12;
            this.kEFka3 = i14;
            this.nhkrxQ = z10;
            return;
        }
        throw new IllegalArgumentException("maxFrameLength (" + i10 + ") must be equal to or greater than lengthFieldOffset (" + i11 + ") + lengthFieldLength (" + i12 + ").");
    }
}
