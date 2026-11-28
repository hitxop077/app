package Aa;

import java.nio.ByteBuffer;
import java.nio.ReadOnlyBufferException;
import kotlin.UByte;
import kotlin.UShort;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AL02fFI {
    public static final boolean eszJ2B0a = p269io.netty.util.internal.U080F.htsFy();

    public static byte aXYSYCVY(long j10) {
        return p269io.netty.util.internal.U080F.mK94T(j10);
    }

    public static void bsO5Vo(MY3jR mY3jR, long j10, int i10, Bv3FS bv3FS, int i11, int i12) {
        mY3jR.qCP0O(i10, i12);
        p269io.netty.util.internal.VVpVRy.eLbhX59K(bv3FS, p497q7.SFMiYa.SOURCE_PARAM);
        if (p269io.netty.util.internal.Lx1jI.aXYSYCVY(i11, i12, bv3FS.capacity())) {
            throw new IndexOutOfBoundsException("srcIndex: " + i11);
        }
        if (i12 != 0) {
            if (bv3FS.hasMemoryAddress()) {
                p269io.netty.util.internal.U080F.uYRSwDm(bv3FS.memoryAddress() + ((long) i11), j10, i12);
            } else if (bv3FS.hasArray()) {
                p269io.netty.util.internal.U080F.mTWLV(bv3FS.array(), bv3FS.arrayOffset() + i11, j10, i12);
            } else {
                bv3FS.getBytes(i11, mY3jR, i10, i12);
            }
        }
    }

    public static void c1pvtY(MY3jR mY3jR, long j10, int i10, byte[] bArr, int i11, int i12) {
        mY3jR.qCP0O(i10, i12);
        p269io.netty.util.internal.VVpVRy.eLbhX59K(bArr, p497q7.SFMiYa.SOURCE_PARAM);
        if (p269io.netty.util.internal.Lx1jI.aXYSYCVY(i11, i12, bArr.length)) {
            throw new IndexOutOfBoundsException("srcIndex: " + i11);
        }
        if (i12 != 0) {
            p269io.netty.util.internal.U080F.mTWLV(bArr, i11, j10, i12);
        }
    }

    public static int dUI84(long j10) {
        if (!eszJ2B0a) {
            return (p269io.netty.util.internal.U080F.mK94T(j10 + 3) & UByte.MAX_VALUE) | (p269io.netty.util.internal.U080F.mK94T(j10) << 24) | ((p269io.netty.util.internal.U080F.mK94T(1 + j10) & UByte.MAX_VALUE) << 16) | ((p269io.netty.util.internal.U080F.mK94T(2 + j10) & UByte.MAX_VALUE) << 8);
        }
        int iWtGiK9b = p269io.netty.util.internal.U080F.wtGiK9b(j10);
        return p269io.netty.util.internal.U080F.nyeBEo ? iWtGiK9b : Integer.reverseBytes(iWtGiK9b);
    }

    public static void eImdmIyv(long j10, int i10) {
        if (eszJ2B0a) {
            if (!p269io.netty.util.internal.U080F.nyeBEo) {
                i10 = Integer.reverseBytes(i10);
            }
            p269io.netty.util.internal.U080F.sgCXktTD(j10, i10);
        } else {
            p269io.netty.util.internal.U080F.u4hrVG5i(j10, (byte) (i10 >>> 24));
            p269io.netty.util.internal.U080F.u4hrVG5i(1 + j10, (byte) (i10 >>> 16));
            p269io.netty.util.internal.U080F.u4hrVG5i(2 + j10, (byte) (i10 >>> 8));
            p269io.netty.util.internal.U080F.u4hrVG5i(j10 + 3, (byte) i10);
        }
    }

    public static byte eLbhX59K(byte[] bArr, int i10) {
        return p269io.netty.util.internal.U080F.eTQUrp(bArr, i10);
    }

    public static void eTQUrp(long j10, int i10) {
        if (!eszJ2B0a) {
            p269io.netty.util.internal.U080F.u4hrVG5i(j10, (byte) (i10 >>> 8));
            p269io.netty.util.internal.U080F.u4hrVG5i(j10 + 1, (byte) i10);
        } else {
            short sReverseBytes = (short) i10;
            if (!p269io.netty.util.internal.U080F.nyeBEo) {
                sReverseBytes = Short.reverseBytes(sReverseBytes);
            }
            p269io.netty.util.internal.U080F.oG3PNj(j10, sReverseBytes);
        }
    }

    public static Bv3FS eszJ2B0a(MY3jR mY3jR, long j10, int i10, int i11) {
        mY3jR.qCP0O(i10, i11);
        Bv3FS bv3FSDirectBuffer = mY3jR.alloc().directBuffer(i11, mY3jR.maxCapacity());
        if (i11 != 0) {
            if (bv3FSDirectBuffer.hasMemoryAddress()) {
                p269io.netty.util.internal.U080F.uYRSwDm(j10, bv3FSDirectBuffer.memoryAddress(), i11);
                bv3FSDirectBuffer.setIndex(0, i11);
                return bv3FSDirectBuffer;
            }
            bv3FSDirectBuffer.writeBytes(mY3jR, i10, i11);
        }
        return bv3FSDirectBuffer;
    }

    public static void ivfTYNl(MY3jR mY3jR, long j10, int i10, ByteBuffer byteBuffer) {
        mY3jR.qCP0O(i10, byteBuffer.remaining());
        if (byteBuffer.remaining() == 0) {
            return;
        }
        if (byteBuffer.isDirect()) {
            if (byteBuffer.isReadOnly()) {
                throw new ReadOnlyBufferException();
            }
            p269io.netty.util.internal.U080F.uYRSwDm(j10, p269io.netty.util.internal.U080F.rtsRj(byteBuffer) + ((long) byteBuffer.position()), byteBuffer.remaining());
            byteBuffer.position(byteBuffer.position() + byteBuffer.remaining());
            return;
        }
        if (!byteBuffer.hasArray()) {
            byteBuffer.put(mY3jR.nioBuffer());
        } else {
            p269io.netty.util.internal.U080F.yxejkub(j10, byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
            byteBuffer.position(byteBuffer.position() + byteBuffer.remaining());
        }
    }

    public static int jAM6dcNA(byte[] bArr, int i10) {
        int iETQUrp;
        int iETQUrp2;
        if (eszJ2B0a) {
            iETQUrp = (p269io.netty.util.internal.U080F.eTQUrp(bArr, i10) & UByte.MAX_VALUE) << 16;
            iETQUrp2 = (p269io.netty.util.internal.U080F.nyeBEo ? p269io.netty.util.internal.U080F.myMyVU(bArr, i10 + 1) : Short.reverseBytes(p269io.netty.util.internal.U080F.myMyVU(bArr, i10 + 1))) & UShort.MAX_VALUE;
        } else {
            iETQUrp = ((p269io.netty.util.internal.U080F.eTQUrp(bArr, i10) & UByte.MAX_VALUE) << 16) | ((p269io.netty.util.internal.U080F.eTQUrp(bArr, i10 + 1) & UByte.MAX_VALUE) << 8);
            iETQUrp2 = p269io.netty.util.internal.U080F.eTQUrp(bArr, i10 + 2) & UByte.MAX_VALUE;
        }
        return iETQUrp2 | iETQUrp;
    }

    public static void mK94T(byte[] bArr, int i10, int i11) {
        if (eszJ2B0a) {
            if (!p269io.netty.util.internal.U080F.nyeBEo) {
                i11 = Integer.reverseBytes(i11);
            }
            p269io.netty.util.internal.U080F.pv6OM(bArr, i10, i11);
        } else {
            p269io.netty.util.internal.U080F.aB0u11(bArr, i10, (byte) (i11 >>> 24));
            p269io.netty.util.internal.U080F.aB0u11(bArr, i10 + 1, (byte) (i11 >>> 16));
            p269io.netty.util.internal.U080F.aB0u11(bArr, i10 + 2, (byte) (i11 >>> 8));
            p269io.netty.util.internal.U080F.aB0u11(bArr, i10 + 3, (byte) i11);
        }
    }

    public static short mTWLV(byte[] bArr, int i10) {
        if (!eszJ2B0a) {
            return (short) ((p269io.netty.util.internal.U080F.eTQUrp(bArr, i10 + 1) << 8) | (p269io.netty.util.internal.U080F.eTQUrp(bArr, i10) & UByte.MAX_VALUE));
        }
        short sMyMyVU = p269io.netty.util.internal.U080F.myMyVU(bArr, i10);
        return p269io.netty.util.internal.U080F.nyeBEo ? Short.reverseBytes(sMyMyVU) : sMyMyVU;
    }

    public static void n84TFkA9(byte[] bArr, int i10, int i11) {
        p269io.netty.util.internal.U080F.aB0u11(bArr, i10, (byte) i11);
    }

    public static void nyeBEo(byte[] bArr, int i10, int i11) {
        if (!eszJ2B0a) {
            p269io.netty.util.internal.U080F.aB0u11(bArr, i10, (byte) (i11 >>> 8));
            p269io.netty.util.internal.U080F.aB0u11(bArr, i10 + 1, (byte) i11);
        } else {
            short sReverseBytes = (short) i11;
            if (!p269io.netty.util.internal.U080F.nyeBEo) {
                sReverseBytes = Short.reverseBytes(sReverseBytes);
            }
            p269io.netty.util.internal.U080F.gGesuy64(bArr, i10, sReverseBytes);
        }
    }

    public static int oZ7qYn(byte[] bArr, int i10) {
        if (!eszJ2B0a) {
            return (p269io.netty.util.internal.U080F.eTQUrp(bArr, i10 + 3) & UByte.MAX_VALUE) | (p269io.netty.util.internal.U080F.eTQUrp(bArr, i10) << 24) | ((p269io.netty.util.internal.U080F.eTQUrp(bArr, i10 + 1) & UByte.MAX_VALUE) << 16) | ((p269io.netty.util.internal.U080F.eTQUrp(bArr, i10 + 2) & UByte.MAX_VALUE) << 8);
        }
        int iGA0EO = p269io.netty.util.internal.U080F.gA0EO(bArr, i10);
        return p269io.netty.util.internal.U080F.nyeBEo ? iGA0EO : Integer.reverseBytes(iGA0EO);
    }

    public static void osx7Pl0E(MY3jR mY3jR, long j10, int i10, byte[] bArr, int i11, int i12) {
        mY3jR.qCP0O(i10, i12);
        p269io.netty.util.internal.VVpVRy.eLbhX59K(bArr, "dst");
        if (p269io.netty.util.internal.Lx1jI.aXYSYCVY(i11, i12, bArr.length)) {
            throw new IndexOutOfBoundsException("dstIndex: " + i11);
        }
        if (i12 != 0) {
            p269io.netty.util.internal.U080F.yxejkub(j10, bArr, i11, i12);
        }
    }

    public static void oyaOvpOs(long j10, int i10) {
        p269io.netty.util.internal.U080F.u4hrVG5i(j10, (byte) i10);
    }

    public static long q1ORKN(byte[] bArr, int i10) {
        if (!eszJ2B0a) {
            return (((long) p269io.netty.util.internal.U080F.eTQUrp(bArr, i10 + 7)) & 255) | (((long) p269io.netty.util.internal.U080F.eTQUrp(bArr, i10)) << 56) | ((((long) p269io.netty.util.internal.U080F.eTQUrp(bArr, i10 + 1)) & 255) << 48) | ((((long) p269io.netty.util.internal.U080F.eTQUrp(bArr, i10 + 2)) & 255) << 40) | ((((long) p269io.netty.util.internal.U080F.eTQUrp(bArr, i10 + 3)) & 255) << 32) | ((((long) p269io.netty.util.internal.U080F.eTQUrp(bArr, i10 + 4)) & 255) << 24) | ((((long) p269io.netty.util.internal.U080F.eTQUrp(bArr, i10 + 5)) & 255) << 16) | ((((long) p269io.netty.util.internal.U080F.eTQUrp(bArr, i10 + 6)) & 255) << 8);
        }
        long jEgsKh = p269io.netty.util.internal.U080F.egsKh(bArr, i10);
        return p269io.netty.util.internal.U080F.nyeBEo ? jEgsKh : Long.reverseBytes(jEgsKh);
    }

    public static long qLLw0g(long j10) {
        if (!eszJ2B0a) {
            return (((long) p269io.netty.util.internal.U080F.mK94T(j10 + 7)) & 255) | (((long) p269io.netty.util.internal.U080F.mK94T(j10)) << 56) | ((((long) p269io.netty.util.internal.U080F.mK94T(1 + j10)) & 255) << 48) | ((((long) p269io.netty.util.internal.U080F.mK94T(2 + j10)) & 255) << 40) | ((((long) p269io.netty.util.internal.U080F.mK94T(3 + j10)) & 255) << 32) | ((((long) p269io.netty.util.internal.U080F.mK94T(4 + j10)) & 255) << 24) | ((((long) p269io.netty.util.internal.U080F.mK94T(5 + j10)) & 255) << 16) | ((((long) p269io.netty.util.internal.U080F.mK94T(6 + j10)) & 255) << 8);
        }
        long jZ3luKc = p269io.netty.util.internal.U080F.z3luKc(j10);
        return p269io.netty.util.internal.U080F.nyeBEo ? jZ3luKc : Long.reverseBytes(jZ3luKc);
    }

    public static int rJCQt16(long j10) {
        int iMK94T;
        int iMK94T2;
        if (eszJ2B0a) {
            iMK94T = (p269io.netty.util.internal.U080F.mK94T(j10) & UByte.MAX_VALUE) << 16;
            iMK94T2 = (p269io.netty.util.internal.U080F.nyeBEo ? p269io.netty.util.internal.U080F.f4bPf(j10 + 1) : Short.reverseBytes(p269io.netty.util.internal.U080F.f4bPf(j10 + 1))) & UShort.MAX_VALUE;
        } else {
            iMK94T = ((p269io.netty.util.internal.U080F.mK94T(j10) & UByte.MAX_VALUE) << 16) | ((p269io.netty.util.internal.U080F.mK94T(1 + j10) & UByte.MAX_VALUE) << 8);
            iMK94T2 = p269io.netty.util.internal.U080F.mK94T(j10 + 2) & UByte.MAX_VALUE;
        }
        return iMK94T2 | iMK94T;
    }

    public static int rjljd6i(long j10) {
        if (!eszJ2B0a) {
            return (p269io.netty.util.internal.U080F.mK94T(j10 + 3) << 24) | (p269io.netty.util.internal.U080F.mK94T(j10) & UByte.MAX_VALUE) | ((p269io.netty.util.internal.U080F.mK94T(1 + j10) & UByte.MAX_VALUE) << 8) | ((p269io.netty.util.internal.U080F.mK94T(2 + j10) & UByte.MAX_VALUE) << 16);
        }
        int iWtGiK9b = p269io.netty.util.internal.U080F.wtGiK9b(j10);
        return p269io.netty.util.internal.U080F.nyeBEo ? Integer.reverseBytes(iWtGiK9b) : iWtGiK9b;
    }

    public static ECK8f rtsRj(VVpVRy vVpVRy, int i10, int i11, boolean z10) {
        return p269io.netty.util.internal.U080F.pwNLHN6() ? new ZQB7k(vVpVRy, i10, i11, z10) : new ECK8f(vVpVRy, i10, i11, z10);
    }

    public static void sMxPLer(MY3jR mY3jR, long j10, int i10, ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        if (iRemaining == 0) {
            return;
        }
        if (byteBuffer.isDirect()) {
            mY3jR.qCP0O(i10, iRemaining);
            p269io.netty.util.internal.U080F.uYRSwDm(p269io.netty.util.internal.U080F.rtsRj(byteBuffer) + ((long) byteBuffer.position()), j10, iRemaining);
            byteBuffer.position(byteBuffer.position() + iRemaining);
        } else if (byteBuffer.hasArray()) {
            mY3jR.qCP0O(i10, iRemaining);
            p269io.netty.util.internal.U080F.mTWLV(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), j10, iRemaining);
            byteBuffer.position(byteBuffer.position() + iRemaining);
        } else if (iRemaining < 8) {
            wtGiK9b(mY3jR, j10, i10, byteBuffer, iRemaining);
        } else {
            mY3jR.internalNioBuffer(i10, iRemaining).put(byteBuffer);
        }
    }

    public static short uTIfLNK0(long j10) {
        if (!eszJ2B0a) {
            return (short) ((p269io.netty.util.internal.U080F.mK94T(j10 + 1) & UByte.MAX_VALUE) | (p269io.netty.util.internal.U080F.mK94T(j10) << 8));
        }
        short sF4bPf = p269io.netty.util.internal.U080F.f4bPf(j10);
        return p269io.netty.util.internal.U080F.nyeBEo ? sF4bPf : Short.reverseBytes(sF4bPf);
    }

    public static short uYRSwDm(byte[] bArr, int i10) {
        if (!eszJ2B0a) {
            return (short) ((p269io.netty.util.internal.U080F.eTQUrp(bArr, i10 + 1) & UByte.MAX_VALUE) | (p269io.netty.util.internal.U080F.eTQUrp(bArr, i10) << 8));
        }
        short sMyMyVU = p269io.netty.util.internal.U080F.myMyVU(bArr, i10);
        return p269io.netty.util.internal.U080F.nyeBEo ? sMyMyVU : Short.reverseBytes(sMyMyVU);
    }

    public static void wtGiK9b(MY3jR mY3jR, long j10, int i10, ByteBuffer byteBuffer, int i11) {
        mY3jR.qCP0O(i10, i11);
        int iLimit = byteBuffer.limit();
        for (int iPosition = byteBuffer.position(); iPosition < iLimit; iPosition++) {
            p269io.netty.util.internal.U080F.u4hrVG5i(j10, byteBuffer.get(iPosition));
            j10++;
        }
        byteBuffer.position(iLimit);
    }

    public static short yxejkub(long j10) {
        if (!eszJ2B0a) {
            return (short) ((p269io.netty.util.internal.U080F.mK94T(j10 + 1) << 8) | (p269io.netty.util.internal.U080F.mK94T(j10) & UByte.MAX_VALUE));
        }
        short sF4bPf = p269io.netty.util.internal.U080F.f4bPf(j10);
        return p269io.netty.util.internal.U080F.nyeBEo ? Short.reverseBytes(sF4bPf) : sF4bPf;
    }

    public static void zDWsfFRp(MY3jR mY3jR, long j10, int i10, Bv3FS bv3FS, int i11, int i12) {
        mY3jR.qCP0O(i10, i12);
        p269io.netty.util.internal.VVpVRy.eLbhX59K(bv3FS, "dst");
        if (p269io.netty.util.internal.Lx1jI.aXYSYCVY(i11, i12, bv3FS.capacity())) {
            throw new IndexOutOfBoundsException("dstIndex: " + i11);
        }
        if (bv3FS.hasMemoryAddress()) {
            p269io.netty.util.internal.U080F.uYRSwDm(j10, bv3FS.memoryAddress() + ((long) i11), i12);
        } else if (bv3FS.hasArray()) {
            p269io.netty.util.internal.U080F.yxejkub(j10, bv3FS.array(), bv3FS.arrayOffset() + i11, i12);
        } else {
            bv3FS.setBytes(i11, mY3jR, i10, i12);
        }
    }

    public static int zPJpxWz(byte[] bArr, int i10) {
        if (!eszJ2B0a) {
            return (p269io.netty.util.internal.U080F.eTQUrp(bArr, i10 + 3) << 24) | (p269io.netty.util.internal.U080F.eTQUrp(bArr, i10) & UByte.MAX_VALUE) | ((p269io.netty.util.internal.U080F.eTQUrp(bArr, i10 + 1) & UByte.MAX_VALUE) << 8) | ((p269io.netty.util.internal.U080F.eTQUrp(bArr, i10 + 2) & UByte.MAX_VALUE) << 16);
        }
        int iGA0EO = p269io.netty.util.internal.U080F.gA0EO(bArr, i10);
        return p269io.netty.util.internal.U080F.nyeBEo ? Integer.reverseBytes(iGA0EO) : iGA0EO;
    }
}
