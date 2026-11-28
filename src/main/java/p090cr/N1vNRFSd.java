package p090cr;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import kotlin.UByte;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.text.Charsets;
import kotlin.text.Typography;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class N1vNRFSd implements W7Cnq5, XbU7b, Cloneable, ByteChannel, AutoCloseable {
    public YcaGN njNibPNp;
    public long vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Closeable, AutoCloseable {
        public YcaGN gmzPK;
        public N1vNRFSd njNibPNp;
        public boolean vo5p9AUA;
        public byte[] xINpNt2d;
        public long zYD7SXW6 = -1;
        public int fdmP9GD = -1;
        public int vskcqLTQ = -1;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.njNibPNp == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            this.njNibPNp = null;
            oZ7qYn(null);
            this.zYD7SXW6 = -1L;
            this.xINpNt2d = null;
            this.fdmP9GD = -1;
            this.vskcqLTQ = -1;
        }

        public final int dUI84(long j10) {
            YcaGN ycaGNELbhX59K;
            N1vNRFSd n1vNRFSd = this.njNibPNp;
            if (n1vNRFSd == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            if (j10 < -1 || j10 > n1vNRFSd.size()) {
                throw new ArrayIndexOutOfBoundsException("offset=" + j10 + " > size=" + n1vNRFSd.size());
            }
            if (j10 == -1 || j10 == n1vNRFSd.size()) {
                oZ7qYn(null);
                this.zYD7SXW6 = j10;
                this.xINpNt2d = null;
                this.fdmP9GD = -1;
                this.vskcqLTQ = -1;
                return -1;
            }
            long size = n1vNRFSd.size();
            YcaGN ycaGNEszJ2B0a = n1vNRFSd.njNibPNp;
            long j11 = 0;
            if (eszJ2B0a() != null) {
                long j12 = this.zYD7SXW6;
                int i10 = this.fdmP9GD;
                YcaGN ycaGNEszJ2B0a2 = eszJ2B0a();
                Intrinsics.checkNotNull(ycaGNEszJ2B0a2);
                long j13 = j12 - ((long) (i10 - ycaGNEszJ2B0a2.aXYSYCVY));
                if (j13 > j10) {
                    ycaGNELbhX59K = ycaGNEszJ2B0a;
                    ycaGNEszJ2B0a = eszJ2B0a();
                    size = j13;
                } else {
                    ycaGNELbhX59K = eszJ2B0a();
                    j11 = j13;
                }
            } else {
                ycaGNELbhX59K = ycaGNEszJ2B0a;
            }
            if (size - j10 > j10 - j11) {
                while (true) {
                    Intrinsics.checkNotNull(ycaGNELbhX59K);
                    int i11 = ycaGNELbhX59K.eLbhX59K;
                    int i12 = ycaGNELbhX59K.aXYSYCVY;
                    if (j10 < ((long) (i11 - i12)) + j11) {
                        break;
                    }
                    j11 += (long) (i11 - i12);
                    ycaGNELbhX59K = ycaGNELbhX59K.osx7Pl0E;
                }
            } else {
                while (size > j10) {
                    Intrinsics.checkNotNull(ycaGNEszJ2B0a);
                    ycaGNEszJ2B0a = ycaGNEszJ2B0a.dUI84;
                    Intrinsics.checkNotNull(ycaGNEszJ2B0a);
                    size -= (long) (ycaGNEszJ2B0a.eLbhX59K - ycaGNEszJ2B0a.aXYSYCVY);
                }
                j11 = size;
                ycaGNELbhX59K = ycaGNEszJ2B0a;
            }
            if (this.vo5p9AUA) {
                Intrinsics.checkNotNull(ycaGNELbhX59K);
                if (ycaGNELbhX59K.zDWsfFRp) {
                    YcaGN ycaGNOsx7Pl0E = ycaGNELbhX59K.osx7Pl0E();
                    if (n1vNRFSd.njNibPNp == ycaGNELbhX59K) {
                        n1vNRFSd.njNibPNp = ycaGNOsx7Pl0E;
                    }
                    ycaGNELbhX59K = ycaGNELbhX59K.eLbhX59K(ycaGNOsx7Pl0E);
                    YcaGN ycaGN = ycaGNELbhX59K.dUI84;
                    Intrinsics.checkNotNull(ycaGN);
                    ycaGN.aXYSYCVY();
                }
            }
            oZ7qYn(ycaGNELbhX59K);
            this.zYD7SXW6 = j10;
            Intrinsics.checkNotNull(ycaGNELbhX59K);
            this.xINpNt2d = ycaGNELbhX59K.eszJ2B0a;
            int i13 = ycaGNELbhX59K.aXYSYCVY + ((int) (j10 - j11));
            this.fdmP9GD = i13;
            int i14 = ycaGNELbhX59K.eLbhX59K;
            this.vskcqLTQ = i14;
            return i14 - i13;
        }

        public final YcaGN eszJ2B0a() {
            return this.gmzPK;
        }

        public final int ivfTYNl() {
            long j10 = this.zYD7SXW6;
            N1vNRFSd n1vNRFSd = this.njNibPNp;
            Intrinsics.checkNotNull(n1vNRFSd);
            if (j10 == n1vNRFSd.size()) {
                throw new IllegalStateException("no more bytes");
            }
            long j11 = this.zYD7SXW6;
            return dUI84(j11 == -1 ? 0L : j11 + ((long) (this.vskcqLTQ - this.fdmP9GD)));
        }

        public final void oZ7qYn(YcaGN ycaGN) {
            this.gmzPK = ycaGN;
        }

        public final long osx7Pl0E(long j10) {
            N1vNRFSd n1vNRFSd = this.njNibPNp;
            if (n1vNRFSd == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            if (!this.vo5p9AUA) {
                throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers");
            }
            long size = n1vNRFSd.size();
            if (j10 <= size) {
                if (j10 < 0) {
                    throw new IllegalArgumentException(("newSize < 0: " + j10).toString());
                }
                long j11 = size - j10;
                while (j11 > 0) {
                    YcaGN ycaGN = n1vNRFSd.njNibPNp;
                    Intrinsics.checkNotNull(ycaGN);
                    YcaGN ycaGN2 = ycaGN.dUI84;
                    Intrinsics.checkNotNull(ycaGN2);
                    int i10 = ycaGN2.eLbhX59K;
                    long j12 = i10 - ycaGN2.aXYSYCVY;
                    if (j12 > j11) {
                        ycaGN2.eLbhX59K = i10 - ((int) j11);
                        break;
                    }
                    n1vNRFSd.njNibPNp = ycaGN2.aXYSYCVY();
                    CWlPQz9u.aXYSYCVY(ycaGN2);
                    j11 -= j12;
                }
                oZ7qYn(null);
                this.zYD7SXW6 = j10;
                this.xINpNt2d = null;
                this.fdmP9GD = -1;
                this.vskcqLTQ = -1;
            } else if (j10 > size) {
                long j13 = j10 - size;
                boolean z10 = true;
                while (j13 > 0) {
                    YcaGN ycaGNGOqrBax = n1vNRFSd.gOqrBax(1);
                    int iMin = (int) Math.min(j13, 8192 - ycaGNGOqrBax.eLbhX59K);
                    ycaGNGOqrBax.eLbhX59K += iMin;
                    j13 -= (long) iMin;
                    if (z10) {
                        oZ7qYn(ycaGNGOqrBax);
                        this.zYD7SXW6 = size;
                        this.xINpNt2d = ycaGNGOqrBax.eszJ2B0a;
                        int i11 = ycaGNGOqrBax.eLbhX59K;
                        this.fdmP9GD = i11 - iMin;
                        this.vskcqLTQ = i11;
                        z10 = false;
                    }
                }
            }
            n1vNRFSd.z3luKc(j10);
            return size;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class RFQ3AA8 extends OutputStream implements AutoCloseable {
        public RFQ3AA8() {
        }

        public String toString() {
            return N1vNRFSd.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i10) {
            N1vNRFSd.this.bJd1xA(i10);
        }

        @Override // java.io.OutputStream
        public void write(byte[] data, int i10, int i11) {
            Intrinsics.checkNotNullParameter(data, "data");
            N1vNRFSd.this.write(data, i10, i11);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
        }
    }

    public static /* synthetic */ MY3jR bsO5Vo(N1vNRFSd n1vNRFSd, MY3jR mY3jR, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            mY3jR = p090cr.AAnYcst.zDWsfFRp();
        }
        return n1vNRFSd.n84TFkA9(mY3jR);
    }

    public static /* synthetic */ N1vNRFSd hFmLjv(N1vNRFSd n1vNRFSd, OutputStream outputStream, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = n1vNRFSd.vo5p9AUA;
        }
        return n1vNRFSd.sxIF4R1(outputStream, j10);
    }

    @Override // p090cr.XbU7b
    /* JADX INFO: renamed from: ajI4U, reason: merged with bridge method [inline-methods] */
    public N1vNRFSd bJd1xA(int i10) {
        YcaGN ycaGNGOqrBax = gOqrBax(1);
        byte[] bArr = ycaGNGOqrBax.eszJ2B0a;
        int i11 = ycaGNGOqrBax.eLbhX59K;
        ycaGNGOqrBax.eLbhX59K = i11 + 1;
        bArr[i11] = (byte) i10;
        z3luKc(size() + 1);
        return this;
    }

    @Override // p090cr.W7Cnq5
    public long asrpyB() {
        return p090cr.AAnYcst.rjljd6i(readLong());
    }

    @Override // p090cr.XbU7b
    /* JADX INFO: renamed from: bYzRfh, reason: merged with bridge method [inline-methods] */
    public N1vNRFSd tLvuDX9(int i10) {
        if (i10 < 128) {
            bJd1xA(i10);
            return this;
        }
        if (i10 < 2048) {
            YcaGN ycaGNGOqrBax = gOqrBax(2);
            byte[] bArr = ycaGNGOqrBax.eszJ2B0a;
            int i11 = ycaGNGOqrBax.eLbhX59K;
            bArr[i11] = (byte) ((i10 >> 6) | 192);
            bArr[i11 + 1] = (byte) ((i10 & 63) | 128);
            ycaGNGOqrBax.eLbhX59K = i11 + 2;
            z3luKc(size() + 2);
            return this;
        }
        if (55296 <= i10 && i10 < 57344) {
            bJd1xA(63);
            return this;
        }
        if (i10 < 65536) {
            YcaGN ycaGNGOqrBax2 = gOqrBax(3);
            byte[] bArr2 = ycaGNGOqrBax2.eszJ2B0a;
            int i12 = ycaGNGOqrBax2.eLbhX59K;
            bArr2[i12] = (byte) ((i10 >> 12) | 224);
            bArr2[i12 + 1] = (byte) (((i10 >> 6) & 63) | 128);
            bArr2[i12 + 2] = (byte) ((i10 & 63) | 128);
            ycaGNGOqrBax2.eLbhX59K = i12 + 3;
            z3luKc(size() + 3);
            return this;
        }
        if (i10 > 1114111) {
            throw new IllegalArgumentException("Unexpected code point: 0x" + p090cr.AAnYcst.q1ORKN(i10));
        }
        YcaGN ycaGNGOqrBax3 = gOqrBax(4);
        byte[] bArr3 = ycaGNGOqrBax3.eszJ2B0a;
        int i13 = ycaGNGOqrBax3.eLbhX59K;
        bArr3[i13] = (byte) ((i10 >> 18) | 240);
        bArr3[i13 + 1] = (byte) (((i10 >> 12) & 63) | 128);
        bArr3[i13 + 2] = (byte) (((i10 >> 6) & 63) | 128);
        bArr3[i13 + 3] = (byte) ((i10 & 63) | 128);
        ycaGNGOqrBax3.eLbhX59K = i13 + 4;
        z3luKc(size() + 4);
        return this;
    }

    @Override // p090cr.W7Cnq5
    public InputStream cSLNcU() {
        return new AAnYcst();
    }

    @Override // p090cr.W7Cnq5
    public void ceTXybVl(long j10) throws EOFException {
        if (this.vo5p9AUA < j10) {
            throw new EOFException();
        }
    }

    @Override // p090cr.XbU7b
    /* JADX INFO: renamed from: cn2fu, reason: merged with bridge method [inline-methods] */
    public N1vNRFSd pGHyP(byte[] source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return write(source, 0, source.length);
    }

    @Override // p090cr.W7Cnq5
    public boolean d3penA() {
        return this.vo5p9AUA == 0;
    }

    public String eTQUrp(long j10, Charset charset) throws EOFException {
        Intrinsics.checkNotNullParameter(charset, "charset");
        if (j10 < 0 || j10 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j10).toString());
        }
        if (this.vo5p9AUA < j10) {
            throw new EOFException();
        }
        if (j10 == 0) {
            return "";
        }
        YcaGN ycaGN = this.njNibPNp;
        Intrinsics.checkNotNull(ycaGN);
        int i10 = ycaGN.aXYSYCVY;
        if (((long) i10) + j10 > ycaGN.eLbhX59K) {
            return new String(mK94T(j10), charset);
        }
        int i11 = (int) j10;
        String str = new String(ycaGN.eszJ2B0a, i10, i11, charset);
        int i12 = ycaGN.aXYSYCVY + i11;
        ycaGN.aXYSYCVY = i12;
        this.vo5p9AUA -= j10;
        if (i12 == ycaGN.eLbhX59K) {
            this.njNibPNp = ycaGN.aXYSYCVY();
            CWlPQz9u.aXYSYCVY(ycaGN);
        }
        return str;
    }

    @Override // p090cr.W7Cnq5
    public long eeGvX4e(GU39Hcg bytes, long j10, long j11) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return p119dr.MY3jR.eLbhX59K(this, bytes, j10, j11, 0, 0, 24, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N1vNRFSd)) {
            return false;
        }
        N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
        if (size() != n1vNRFSd.size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        YcaGN ycaGN = this.njNibPNp;
        Intrinsics.checkNotNull(ycaGN);
        YcaGN ycaGN2 = n1vNRFSd.njNibPNp;
        Intrinsics.checkNotNull(ycaGN2);
        int i10 = ycaGN.aXYSYCVY;
        int i11 = ycaGN2.aXYSYCVY;
        long j10 = 0;
        while (j10 < size()) {
            long jMin = Math.min(ycaGN.eLbhX59K - i10, ycaGN2.eLbhX59K - i11);
            long j11 = 0;
            while (j11 < jMin) {
                int i12 = i10 + 1;
                int i13 = i11 + 1;
                if (ycaGN.eszJ2B0a[i10] != ycaGN2.eszJ2B0a[i11]) {
                    return false;
                }
                j11++;
                i10 = i12;
                i11 = i13;
            }
            if (i10 == ycaGN.eLbhX59K) {
                ycaGN = ycaGN.osx7Pl0E;
                Intrinsics.checkNotNull(ycaGN);
                i10 = ycaGN.aXYSYCVY;
            }
            if (i11 == ycaGN2.eLbhX59K) {
                ycaGN2 = ycaGN2.osx7Pl0E;
                Intrinsics.checkNotNull(ycaGN2);
                i11 = ycaGN2.aXYSYCVY;
            }
            j10 += jMin;
        }
        return true;
    }

    public final void eszJ2B0a() throws EOFException {
        skip(size());
    }

    public final GU39Hcg f4bPf() {
        if (size() <= 2147483647L) {
            return rrOpSI((int) size());
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + size()).toString());
    }

    @Override // p090cr.XbU7b
    /* JADX INFO: renamed from: g6RGH0, reason: merged with bridge method [inline-methods] */
    public N1vNRFSd supclA(String string, int i10, int i11) {
        char cCharAt;
        Intrinsics.checkNotNullParameter(string, "string");
        if (i10 < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i10).toString());
        }
        if (i11 < i10) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i11 + " < " + i10).toString());
        }
        if (i11 > string.length()) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i11 + " > " + string.length()).toString());
        }
        while (i10 < i11) {
            char cCharAt2 = string.charAt(i10);
            if (cCharAt2 < 128) {
                YcaGN ycaGNGOqrBax = gOqrBax(1);
                byte[] bArr = ycaGNGOqrBax.eszJ2B0a;
                int i12 = ycaGNGOqrBax.eLbhX59K - i10;
                int iMin = Math.min(i11, 8192 - i12);
                int i13 = i10 + 1;
                bArr[i10 + i12] = (byte) cCharAt2;
                while (true) {
                    i10 = i13;
                    if (i10 >= iMin || (cCharAt = string.charAt(i10)) >= 128) {
                        break;
                    }
                    i13 = i10 + 1;
                    bArr[i10 + i12] = (byte) cCharAt;
                }
                int i14 = ycaGNGOqrBax.eLbhX59K;
                int i15 = (i12 + i10) - i14;
                ycaGNGOqrBax.eLbhX59K = i14 + i15;
                z3luKc(size() + ((long) i15));
            } else {
                if (cCharAt2 < 2048) {
                    YcaGN ycaGNGOqrBax2 = gOqrBax(2);
                    byte[] bArr2 = ycaGNGOqrBax2.eszJ2B0a;
                    int i16 = ycaGNGOqrBax2.eLbhX59K;
                    bArr2[i16] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i16 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    ycaGNGOqrBax2.eLbhX59K = i16 + 2;
                    z3luKc(size() + 2);
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    YcaGN ycaGNGOqrBax3 = gOqrBax(3);
                    byte[] bArr3 = ycaGNGOqrBax3.eszJ2B0a;
                    int i17 = ycaGNGOqrBax3.eLbhX59K;
                    bArr3[i17] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i17 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i17 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    ycaGNGOqrBax3.eLbhX59K = i17 + 3;
                    z3luKc(size() + 3);
                } else {
                    int i18 = i10 + 1;
                    char cCharAt3 = i18 < i11 ? string.charAt(i18) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        bJd1xA(63);
                        i10 = i18;
                    } else {
                        int i19 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        YcaGN ycaGNGOqrBax4 = gOqrBax(4);
                        byte[] bArr4 = ycaGNGOqrBax4.eszJ2B0a;
                        int i20 = ycaGNGOqrBax4.eLbhX59K;
                        bArr4[i20] = (byte) ((i19 >> 18) | 240);
                        bArr4[i20 + 1] = (byte) (((i19 >> 12) & 63) | 128);
                        bArr4[i20 + 2] = (byte) (((i19 >> 6) & 63) | 128);
                        bArr4[i20 + 3] = (byte) ((i19 & 63) | 128);
                        ycaGNGOqrBax4.eLbhX59K = i20 + 4;
                        z3luKc(size() + 4);
                        i10 += 2;
                    }
                }
                i10++;
            }
        }
        return this;
    }

    public int gA0EO() throws EOFException {
        int i10;
        int i11;
        int i12;
        if (size() == 0) {
            throw new EOFException();
        }
        byte bUYRSwDm = uYRSwDm(0L);
        if ((bUYRSwDm & ByteCompanionObject.MIN_VALUE) == 0) {
            i10 = bUYRSwDm & ByteCompanionObject.MAX_VALUE;
            i12 = 0;
            i11 = 1;
        } else if ((bUYRSwDm & 224) == 192) {
            i10 = bUYRSwDm & 31;
            i11 = 2;
            i12 = 128;
        } else if ((bUYRSwDm & 240) == 224) {
            i10 = bUYRSwDm & 15;
            i11 = 3;
            i12 = EmiUtil.EMI_PLAN_REQUEST_CODE;
        } else {
            if ((bUYRSwDm & 248) != 240) {
                skip(1L);
                return 65533;
            }
            i10 = bUYRSwDm & 7;
            i11 = 4;
            i12 = 65536;
        }
        long j10 = i11;
        if (size() < j10) {
            throw new EOFException("size < " + i11 + ": " + size() + " (to read code point prefixed 0x" + p090cr.AAnYcst.qLLw0g(bUYRSwDm) + ')');
        }
        for (int i13 = 1; i13 < i11; i13++) {
            long j11 = i13;
            byte bUYRSwDm2 = uYRSwDm(j11);
            if ((bUYRSwDm2 & 192) != 128) {
                skip(j11);
                return 65533;
            }
            i10 = (i10 << 6) | (bUYRSwDm2 & 63);
        }
        skip(j10);
        if (i10 > 1114111) {
            return 65533;
        }
        if ((55296 > i10 || i10 >= 57344) && i10 >= i12) {
            return i10;
        }
        return 65533;
    }

    public final YcaGN gOqrBax(int i10) {
        if (i10 < 1 || i10 > 8192) {
            throw new IllegalArgumentException("unexpected capacity");
        }
        YcaGN ycaGN = this.njNibPNp;
        if (ycaGN != null) {
            Intrinsics.checkNotNull(ycaGN);
            YcaGN ycaGN2 = ycaGN.dUI84;
            Intrinsics.checkNotNull(ycaGN2);
            return (ycaGN2.eLbhX59K + i10 > 8192 || !ycaGN2.ivfTYNl) ? ycaGN2.eLbhX59K(CWlPQz9u.eLbhX59K()) : ycaGN2;
        }
        YcaGN ycaGNELbhX59K = CWlPQz9u.eLbhX59K();
        this.njNibPNp = ycaGNELbhX59K;
        ycaGNELbhX59K.dUI84 = ycaGNELbhX59K;
        ycaGNELbhX59K.osx7Pl0E = ycaGNELbhX59K;
        return ycaGNELbhX59K;
    }

    public N1vNRFSd gbFHS2(Kuh1mAB7 source, long j10) throws EOFException {
        Intrinsics.checkNotNullParameter(source, "source");
        while (j10 > 0) {
            long j11 = source.read(this, j10);
            if (j11 == -1) {
                throw new EOFException();
            }
            j10 -= j11;
        }
        return this;
    }

    @Override // p090cr.W7Cnq5
    public void h50zL1N(N1vNRFSd sink, long j10) throws EOFException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (size() >= j10) {
            sink.write(this, j10);
        } else {
            sink.write(this, size());
            throw new EOFException();
        }
    }

    public int hashCode() {
        YcaGN ycaGN = this.njNibPNp;
        if (ycaGN == null) {
            return 0;
        }
        int i10 = 1;
        do {
            int i11 = ycaGN.eLbhX59K;
            for (int i12 = ycaGN.aXYSYCVY; i12 < i11; i12++) {
                i10 = (i10 * 31) + ycaGN.eszJ2B0a[i12];
            }
            ycaGN = ycaGN.osx7Pl0E;
            Intrinsics.checkNotNull(ycaGN);
        } while (ycaGN != this.njNibPNp);
        return i10;
    }

    @Override // p090cr.W7Cnq5
    public long hdY4U1I(byte b10, long j10, long j11) {
        YcaGN ycaGN;
        int i10;
        long size = 0;
        if (0 > j10 || j10 > j11) {
            throw new IllegalArgumentException(("size=" + size() + " fromIndex=" + j10 + " toIndex=" + j11).toString());
        }
        if (j11 > size()) {
            j11 = size();
        }
        if (j10 == j11 || (ycaGN = this.njNibPNp) == null) {
            return -1L;
        }
        if (size() - j10 < j10) {
            size = size();
            while (size > j10) {
                ycaGN = ycaGN.dUI84;
                Intrinsics.checkNotNull(ycaGN);
                size -= (long) (ycaGN.eLbhX59K - ycaGN.aXYSYCVY);
            }
            while (size < j11) {
                byte[] bArr = ycaGN.eszJ2B0a;
                int iMin = (int) Math.min(ycaGN.eLbhX59K, (((long) ycaGN.aXYSYCVY) + j11) - size);
                i10 = (int) ((((long) ycaGN.aXYSYCVY) + j10) - size);
                while (i10 < iMin) {
                    if (bArr[i10] != b10) {
                        i10++;
                    }
                }
                size += (long) (ycaGN.eLbhX59K - ycaGN.aXYSYCVY);
                ycaGN = ycaGN.osx7Pl0E;
                Intrinsics.checkNotNull(ycaGN);
                j10 = size;
            }
            return -1L;
        }
        while (true) {
            long j12 = ((long) (ycaGN.eLbhX59K - ycaGN.aXYSYCVY)) + size;
            if (j12 > j10) {
                break;
            }
            ycaGN = ycaGN.osx7Pl0E;
            Intrinsics.checkNotNull(ycaGN);
            size = j12;
        }
        while (size < j11) {
            byte[] bArr2 = ycaGN.eszJ2B0a;
            int iMin2 = (int) Math.min(ycaGN.eLbhX59K, (((long) ycaGN.aXYSYCVY) + j11) - size);
            i10 = (int) ((((long) ycaGN.aXYSYCVY) + j10) - size);
            while (i10 < iMin2) {
                if (bArr2[i10] != b10) {
                    i10++;
                }
            }
            size += (long) (ycaGN.eLbhX59K - ycaGN.aXYSYCVY);
            ycaGN = ycaGN.osx7Pl0E;
            Intrinsics.checkNotNull(ycaGN);
            j10 = size;
        }
        return -1L;
        return ((long) (i10 - ycaGN.aXYSYCVY)) + size;
    }

    @Override // p090cr.XbU7b
    /* JADX INFO: renamed from: iQPti, reason: merged with bridge method [inline-methods] */
    public N1vNRFSd cNOKsX(long j10) {
        boolean z10;
        if (j10 == 0) {
            return bJd1xA(48);
        }
        if (j10 < 0) {
            j10 = -j10;
            if (j10 < 0) {
                return p5ixf7A("-9223372036854775808");
            }
            z10 = true;
        } else {
            z10 = false;
        }
        int iIvfTYNl = p119dr.MY3jR.ivfTYNl(j10);
        if (z10) {
            iIvfTYNl++;
        }
        YcaGN ycaGNGOqrBax = gOqrBax(iIvfTYNl);
        byte[] bArr = ycaGNGOqrBax.eszJ2B0a;
        int i10 = ycaGNGOqrBax.eLbhX59K + iIvfTYNl;
        while (j10 != 0) {
            long j11 = 10;
            i10--;
            bArr[i10] = p119dr.MY3jR.osx7Pl0E()[(int) (j10 % j11)];
            j10 /= j11;
        }
        if (z10) {
            bArr[i10 - 1] = 45;
        }
        ycaGNGOqrBax.eLbhX59K += iIvfTYNl;
        z3luKc(size() + ((long) iIvfTYNl));
        return this;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
    public N1vNRFSd clone() {
        return oZ7qYn();
    }

    public long jAM6dcNA(GU39Hcg targetBytes, long j10) {
        int i10;
        int i11;
        Intrinsics.checkNotNullParameter(targetBytes, "targetBytes");
        long size = 0;
        if (j10 < 0) {
            throw new IllegalArgumentException(("fromIndex < 0: " + j10).toString());
        }
        YcaGN ycaGN = this.njNibPNp;
        if (ycaGN == null) {
            return -1L;
        }
        if (size() - j10 < j10) {
            size = size();
            while (size > j10) {
                ycaGN = ycaGN.dUI84;
                Intrinsics.checkNotNull(ycaGN);
                size -= (long) (ycaGN.eLbhX59K - ycaGN.aXYSYCVY);
            }
            if (targetBytes.size() == 2) {
                byte b10 = targetBytes.getByte(0);
                byte b11 = targetBytes.getByte(1);
                while (size < size()) {
                    byte[] bArr = ycaGN.eszJ2B0a;
                    i10 = (int) ((((long) ycaGN.aXYSYCVY) + j10) - size);
                    int i12 = ycaGN.eLbhX59K;
                    while (true) {
                        if (i10 >= i12) {
                            size += (long) (ycaGN.eLbhX59K - ycaGN.aXYSYCVY);
                            ycaGN = ycaGN.osx7Pl0E;
                            Intrinsics.checkNotNull(ycaGN);
                            j10 = size;
                        } else {
                            byte b12 = bArr[i10];
                            if (b12 == b10 || b12 == b11) {
                                i11 = ycaGN.aXYSYCVY;
                            } else {
                                i10++;
                            }
                        }
                    }
                }
            } else {
                byte[] bArrInternalArray$okio = targetBytes.internalArray$okio();
                while (size < size()) {
                    byte[] bArr2 = ycaGN.eszJ2B0a;
                    i10 = (int) ((((long) ycaGN.aXYSYCVY) + j10) - size);
                    int i13 = ycaGN.eLbhX59K;
                    while (true) {
                        if (i10 < i13) {
                            byte b13 = bArr2[i10];
                            int length = bArrInternalArray$okio.length;
                            int i14 = 0;
                            while (true) {
                                if (i14 >= length) {
                                    i10++;
                                } else if (b13 == bArrInternalArray$okio[i14]) {
                                    i11 = ycaGN.aXYSYCVY;
                                } else {
                                    i14++;
                                }
                            }
                        } else {
                            size += (long) (ycaGN.eLbhX59K - ycaGN.aXYSYCVY);
                            ycaGN = ycaGN.osx7Pl0E;
                            Intrinsics.checkNotNull(ycaGN);
                            j10 = size;
                        }
                    }
                }
            }
            return -1L;
        }
        while (true) {
            long j11 = ((long) (ycaGN.eLbhX59K - ycaGN.aXYSYCVY)) + size;
            if (j11 > j10) {
                break;
            }
            ycaGN = ycaGN.osx7Pl0E;
            Intrinsics.checkNotNull(ycaGN);
            size = j11;
        }
        if (targetBytes.size() == 2) {
            byte b14 = targetBytes.getByte(0);
            byte b15 = targetBytes.getByte(1);
            while (size < size()) {
                byte[] bArr3 = ycaGN.eszJ2B0a;
                i10 = (int) ((((long) ycaGN.aXYSYCVY) + j10) - size);
                int i15 = ycaGN.eLbhX59K;
                while (true) {
                    if (i10 >= i15) {
                        size += (long) (ycaGN.eLbhX59K - ycaGN.aXYSYCVY);
                        ycaGN = ycaGN.osx7Pl0E;
                        Intrinsics.checkNotNull(ycaGN);
                        j10 = size;
                    } else {
                        byte b16 = bArr3[i10];
                        if (b16 == b14 || b16 == b15) {
                            i11 = ycaGN.aXYSYCVY;
                        } else {
                            i10++;
                        }
                    }
                }
            }
        } else {
            byte[] bArrInternalArray$okio2 = targetBytes.internalArray$okio();
            while (size < size()) {
                byte[] bArr4 = ycaGN.eszJ2B0a;
                i10 = (int) ((((long) ycaGN.aXYSYCVY) + j10) - size);
                int i16 = ycaGN.eLbhX59K;
                while (true) {
                    if (i10 < i16) {
                        byte b17 = bArr4[i10];
                        int length2 = bArrInternalArray$okio2.length;
                        int i17 = 0;
                        while (true) {
                            if (i17 >= length2) {
                                i10++;
                            } else if (b17 == bArrInternalArray$okio2[i17]) {
                                i11 = ycaGN.aXYSYCVY;
                            } else {
                                i17++;
                            }
                        }
                    } else {
                        size += (long) (ycaGN.eLbhX59K - ycaGN.aXYSYCVY);
                        ycaGN = ycaGN.osx7Pl0E;
                        Intrinsics.checkNotNull(ycaGN);
                        j10 = size;
                    }
                }
            }
        }
        return -1L;
        return ((long) (i10 - i11)) + size;
    }

    @Override // p090cr.XbU7b
    /* JADX INFO: renamed from: jQ1un5PA, reason: merged with bridge method [inline-methods] */
    public N1vNRFSd p5ixf7A(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        return supclA(string, 0, string.length());
    }

    public String jdF33N() {
        return eTQUrp(this.vo5p9AUA, Charsets.UTF_8);
    }

    @Override // p090cr.XbU7b
    /* JADX INFO: renamed from: k1RnCK1W, reason: merged with bridge method [inline-methods] */
    public N1vNRFSd ixFdeR(long j10) {
        if (j10 == 0) {
            return bJd1xA(48);
        }
        long j11 = (j10 >>> 1) | j10;
        long j12 = j11 | (j11 >>> 2);
        long j13 = j12 | (j12 >>> 4);
        long j14 = j13 | (j13 >>> 8);
        long j15 = j14 | (j14 >>> 16);
        long j16 = j15 | (j15 >>> 32);
        long j17 = j16 - ((j16 >>> 1) & 6148914691236517205L);
        long j18 = ((j17 >>> 2) & 3689348814741910323L) + (j17 & 3689348814741910323L);
        long j19 = ((j18 >>> 4) + j18) & 1085102592571150095L;
        long j20 = j19 + (j19 >>> 8);
        long j21 = j20 + (j20 >>> 16);
        int i10 = (int) ((((j21 & 63) + ((j21 >>> 32) & 63)) + ((long) 3)) / ((long) 4));
        YcaGN ycaGNGOqrBax = gOqrBax(i10);
        byte[] bArr = ycaGNGOqrBax.eszJ2B0a;
        int i11 = ycaGNGOqrBax.eLbhX59K;
        for (int i12 = (i11 + i10) - 1; i12 >= i11; i12--) {
            bArr[i12] = p119dr.MY3jR.osx7Pl0E()[(int) (15 & j10)];
            j10 >>>= 4;
        }
        ycaGNGOqrBax.eLbhX59K += i10;
        z3luKc(size() + ((long) i10));
        return this;
    }

    @Override // p090cr.W7Cnq5
    public String k85yoboL(Charset charset) {
        Intrinsics.checkNotNullParameter(charset, "charset");
        return eTQUrp(this.vo5p9AUA, charset);
    }

    @Override // p090cr.W7Cnq5
    public String lAA5v0F() {
        return ueK9oLv(LongCompanionObject.MAX_VALUE);
    }

    @Override // p090cr.W7Cnq5
    public long lfkSI(FsJiNjAN sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        long size = size();
        if (size > 0) {
            sink.write(this, size);
        }
        return size;
    }

    public byte[] mK94T(long j10) throws EOFException {
        if (j10 < 0 || j10 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j10).toString());
        }
        if (size() < j10) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j10];
        readFully(bArr);
        return bArr;
    }

    @Override // p090cr.W7Cnq5
    public long mbqfW(GU39Hcg targetBytes) {
        Intrinsics.checkNotNullParameter(targetBytes, "targetBytes");
        return jAM6dcNA(targetBytes, 0L);
    }

    @Override // p090cr.W7Cnq5
    public int mpAwBV(RNKsLmd options) throws EOFException {
        Intrinsics.checkNotNullParameter(options, "options");
        int iZPJpxWz = p119dr.MY3jR.zPJpxWz(this, options, false, 2, null);
        if (iZPJpxWz == -1) {
            return -1;
        }
        skip(options.qLLw0g()[iZPJpxWz].size());
        return iZPJpxWz;
    }

    public final MY3jR n84TFkA9(MY3jR unsafeCursor) {
        Intrinsics.checkNotNullParameter(unsafeCursor, "unsafeCursor");
        return p119dr.MY3jR.zDWsfFRp(this, unsafeCursor);
    }

    public N1vNRFSd nZaGFW(int i10) {
        return yiLiUsMh(p090cr.AAnYcst.oZ7qYn(i10));
    }

    @Override // p090cr.W7Cnq5
    public int nuVNgEgU() {
        return p090cr.AAnYcst.oZ7qYn(readInt());
    }

    public final N1vNRFSd oZ7qYn() {
        N1vNRFSd n1vNRFSd = new N1vNRFSd();
        if (size() == 0) {
            return n1vNRFSd;
        }
        YcaGN ycaGN = this.njNibPNp;
        Intrinsics.checkNotNull(ycaGN);
        YcaGN ycaGNZDWsfFRp = ycaGN.zDWsfFRp();
        n1vNRFSd.njNibPNp = ycaGNZDWsfFRp;
        ycaGNZDWsfFRp.dUI84 = ycaGNZDWsfFRp;
        ycaGNZDWsfFRp.osx7Pl0E = ycaGNZDWsfFRp;
        for (YcaGN ycaGN2 = ycaGN.osx7Pl0E; ycaGN2 != ycaGN; ycaGN2 = ycaGN2.osx7Pl0E) {
            YcaGN ycaGN3 = ycaGNZDWsfFRp.dUI84;
            Intrinsics.checkNotNull(ycaGN3);
            Intrinsics.checkNotNull(ycaGN2);
            ycaGN3.eLbhX59K(ycaGN2.zDWsfFRp());
        }
        n1vNRFSd.z3luKc(size());
        return n1vNRFSd;
    }

    public final long osx7Pl0E() {
        long size = size();
        if (size == 0) {
            return 0L;
        }
        YcaGN ycaGN = this.njNibPNp;
        Intrinsics.checkNotNull(ycaGN);
        YcaGN ycaGN2 = ycaGN.dUI84;
        Intrinsics.checkNotNull(ycaGN2);
        int i10 = ycaGN2.eLbhX59K;
        return (i10 >= 8192 || !ycaGN2.ivfTYNl) ? size : size - ((long) (i10 - ycaGN2.aXYSYCVY));
    }

    public boolean oyaOvpOs(long j10, GU39Hcg bytes, int i10, int i11) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return i11 >= 0 && j10 >= 0 && ((long) i11) + j10 <= size() && i10 >= 0 && i10 + i11 <= bytes.size() && (i11 == 0 || p119dr.MY3jR.aXYSYCVY(this, bytes, j10, j10 + 1, i10, i11) != -1);
    }

    @Override // p090cr.XbU7b
    /* JADX INFO: renamed from: pIeOLUO0, reason: merged with bridge method [inline-methods] */
    public N1vNRFSd yiLiUsMh(int i10) {
        YcaGN ycaGNGOqrBax = gOqrBax(4);
        byte[] bArr = ycaGNGOqrBax.eszJ2B0a;
        int i11 = ycaGNGOqrBax.eLbhX59K;
        bArr[i11] = (byte) ((i10 >>> 24) & 255);
        bArr[i11 + 1] = (byte) ((i10 >>> 16) & 255);
        bArr[i11 + 2] = (byte) ((i10 >>> 8) & 255);
        bArr[i11 + 3] = (byte) (i10 & 255);
        ycaGNGOqrBax.eLbhX59K = i11 + 4;
        z3luKc(size() + 4);
        return this;
    }

    @Override // p090cr.W7Cnq5
    public long pe41HzYS() throws EOFException {
        int i10;
        if (size() == 0) {
            throw new EOFException();
        }
        int i11 = 0;
        boolean z10 = false;
        long j10 = 0;
        do {
            YcaGN ycaGN = this.njNibPNp;
            Intrinsics.checkNotNull(ycaGN);
            byte[] bArr = ycaGN.eszJ2B0a;
            int i12 = ycaGN.aXYSYCVY;
            int i13 = ycaGN.eLbhX59K;
            while (i12 < i13) {
                byte b10 = bArr[i12];
                if (b10 >= 48 && b10 <= 57) {
                    i10 = b10 - 48;
                } else if (b10 >= 97 && b10 <= 102) {
                    i10 = b10 - 87;
                } else {
                    if (b10 < 65 || b10 > 70) {
                        if (i11 != 0) {
                            z10 = true;
                            break;
                        }
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + p090cr.AAnYcst.qLLw0g(b10));
                    }
                    i10 = b10 - 55;
                }
                if (((-1152921504606846976L) & j10) != 0) {
                    throw new NumberFormatException("Number too large: " + new N1vNRFSd().ixFdeR(j10).bJd1xA(b10).jdF33N());
                }
                j10 = (j10 << 4) | ((long) i10);
                i12++;
                i11++;
            }
            if (i12 == i13) {
                this.njNibPNp = ycaGN.aXYSYCVY();
                CWlPQz9u.aXYSYCVY(ycaGN);
            } else {
                ycaGN.aXYSYCVY = i12;
            }
            if (z10) {
                break;
            }
        } while (this.njNibPNp != null);
        z3luKc(size() - ((long) i11));
        return j10;
    }

    @Override // p090cr.W7Cnq5
    public W7Cnq5 peek() {
        return ZKBAd.eLbhX59K(new QChIE25g(this));
    }

    @Override // p090cr.W7Cnq5
    public byte[] pfHToxF() {
        return mK94T(size());
    }

    public N1vNRFSd pwNLHN6(String string, int i10, int i11, Charset charset) {
        Intrinsics.checkNotNullParameter(string, "string");
        Intrinsics.checkNotNullParameter(charset, "charset");
        if (i10 < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i10).toString());
        }
        if (i11 < i10) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i11 + " < " + i10).toString());
        }
        if (i11 > string.length()) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i11 + " > " + string.length()).toString());
        }
        if (Intrinsics.areEqual(charset, Charsets.UTF_8)) {
            return supclA(string, i10, i11);
        }
        String strSubstring = string.substring(i10, i11);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        byte[] bytes = strSubstring.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return write(bytes, 0, bytes.length);
    }

    @Override // p090cr.XbU7b
    /* JADX INFO: renamed from: qCP0O, reason: merged with bridge method [inline-methods] */
    public N1vNRFSd write(byte[] source, int i10, int i11) {
        Intrinsics.checkNotNullParameter(source, "source");
        long j10 = i11;
        p090cr.AAnYcst.aXYSYCVY(source.length, i10, j10);
        int i12 = i11 + i10;
        while (i10 < i12) {
            YcaGN ycaGNGOqrBax = gOqrBax(1);
            int iMin = Math.min(i12 - i10, 8192 - ycaGNGOqrBax.eLbhX59K);
            int i13 = i10 + iMin;
            ArraysKt.copyInto(source, ycaGNGOqrBax.eszJ2B0a, ycaGNGOqrBax.eLbhX59K, i10, i13);
            ycaGNGOqrBax.eLbhX59K += iMin;
            i10 = i13;
        }
        z3luKc(size() + j10);
        return this;
    }

    public N1vNRFSd r5PETn(long j10) {
        YcaGN ycaGNGOqrBax = gOqrBax(8);
        byte[] bArr = ycaGNGOqrBax.eszJ2B0a;
        int i10 = ycaGNGOqrBax.eLbhX59K;
        bArr[i10] = (byte) ((j10 >>> 56) & 255);
        bArr[i10 + 1] = (byte) ((j10 >>> 48) & 255);
        bArr[i10 + 2] = (byte) ((j10 >>> 40) & 255);
        bArr[i10 + 3] = (byte) ((j10 >>> 32) & 255);
        bArr[i10 + 4] = (byte) ((j10 >>> 24) & 255);
        bArr[i10 + 5] = (byte) ((j10 >>> 16) & 255);
        bArr[i10 + 6] = (byte) ((j10 >>> 8) & 255);
        bArr[i10 + 7] = (byte) (j10 & 255);
        ycaGNGOqrBax.eLbhX59K = i10 + 8;
        z3luKc(size() + 8);
        return this;
    }

    @Override // p090cr.XbU7b
    /* JADX INFO: renamed from: rD35B, reason: merged with bridge method [inline-methods] */
    public N1vNRFSd cS1hSU(int i10) {
        YcaGN ycaGNGOqrBax = gOqrBax(2);
        byte[] bArr = ycaGNGOqrBax.eszJ2B0a;
        int i11 = ycaGNGOqrBax.eLbhX59K;
        bArr[i11] = (byte) ((i10 >>> 8) & 255);
        bArr[i11 + 1] = (byte) (i10 & 255);
        ycaGNGOqrBax.eLbhX59K = i11 + 2;
        z3luKc(size() + 2);
        return this;
    }

    @Override // p090cr.W7Cnq5
    public GU39Hcg rE2D9ww(long j10) throws EOFException {
        if (j10 < 0 || j10 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j10).toString());
        }
        if (size() < j10) {
            throw new EOFException();
        }
        if (j10 < 4096) {
            return new GU39Hcg(mK94T(j10));
        }
        GU39Hcg gU39HcgRrOpSI = rrOpSI((int) j10);
        skip(j10);
        return gU39HcgRrOpSI;
    }

    public long rJCQt16(GU39Hcg bytes, long j10) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return eeGvX4e(bytes, j10, LongCompanionObject.MAX_VALUE);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        YcaGN ycaGN = this.njNibPNp;
        if (ycaGN == null) {
            return -1;
        }
        int iMin = Math.min(sink.remaining(), ycaGN.eLbhX59K - ycaGN.aXYSYCVY);
        sink.put(ycaGN.eszJ2B0a, ycaGN.aXYSYCVY, iMin);
        int i10 = ycaGN.aXYSYCVY + iMin;
        ycaGN.aXYSYCVY = i10;
        this.vo5p9AUA -= (long) iMin;
        if (i10 == ycaGN.eLbhX59K) {
            this.njNibPNp = ycaGN.aXYSYCVY();
            CWlPQz9u.aXYSYCVY(ycaGN);
        }
        return iMin;
    }

    @Override // p090cr.W7Cnq5
    public byte readByte() throws EOFException {
        if (size() == 0) {
            throw new EOFException();
        }
        YcaGN ycaGN = this.njNibPNp;
        Intrinsics.checkNotNull(ycaGN);
        int i10 = ycaGN.aXYSYCVY;
        int i11 = ycaGN.eLbhX59K;
        int i12 = i10 + 1;
        byte b10 = ycaGN.eszJ2B0a[i10];
        z3luKc(size() - 1);
        if (i12 != i11) {
            ycaGN.aXYSYCVY = i12;
            return b10;
        }
        this.njNibPNp = ycaGN.aXYSYCVY();
        CWlPQz9u.aXYSYCVY(ycaGN);
        return b10;
    }

    @Override // p090cr.W7Cnq5
    public void readFully(byte[] sink) throws EOFException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        int i10 = 0;
        while (i10 < sink.length) {
            int i11 = read(sink, i10, sink.length - i10);
            if (i11 == -1) {
                throw new EOFException();
            }
            i10 += i11;
        }
    }

    @Override // p090cr.W7Cnq5
    public int readInt() throws EOFException {
        if (size() < 4) {
            throw new EOFException();
        }
        YcaGN ycaGN = this.njNibPNp;
        Intrinsics.checkNotNull(ycaGN);
        int i10 = ycaGN.aXYSYCVY;
        int i11 = ycaGN.eLbhX59K;
        if (i11 - i10 < 4) {
            return ((readByte() & UByte.MAX_VALUE) << 24) | ((readByte() & UByte.MAX_VALUE) << 16) | ((readByte() & UByte.MAX_VALUE) << 8) | (readByte() & UByte.MAX_VALUE);
        }
        byte[] bArr = ycaGN.eszJ2B0a;
        int i12 = i10 + 3;
        int i13 = ((bArr[i10 + 1] & UByte.MAX_VALUE) << 16) | ((bArr[i10] & UByte.MAX_VALUE) << 24) | ((bArr[i10 + 2] & UByte.MAX_VALUE) << 8);
        int i14 = i10 + 4;
        int i15 = (bArr[i12] & UByte.MAX_VALUE) | i13;
        z3luKc(size() - 4);
        if (i14 != i11) {
            ycaGN.aXYSYCVY = i14;
            return i15;
        }
        this.njNibPNp = ycaGN.aXYSYCVY();
        CWlPQz9u.aXYSYCVY(ycaGN);
        return i15;
    }

    @Override // p090cr.W7Cnq5
    public long readLong() throws EOFException {
        if (size() < 8) {
            throw new EOFException();
        }
        YcaGN ycaGN = this.njNibPNp;
        Intrinsics.checkNotNull(ycaGN);
        int i10 = ycaGN.aXYSYCVY;
        int i11 = ycaGN.eLbhX59K;
        if (i11 - i10 < 8) {
            return ((((long) readInt()) & 4294967295L) << 32) | (4294967295L & ((long) readInt()));
        }
        byte[] bArr = ycaGN.eszJ2B0a;
        int i12 = i10 + 7;
        long j10 = ((((long) bArr[i10]) & 255) << 56) | ((((long) bArr[i10 + 1]) & 255) << 48) | ((((long) bArr[i10 + 2]) & 255) << 40) | ((((long) bArr[i10 + 3]) & 255) << 32) | ((((long) bArr[i10 + 4]) & 255) << 24) | ((((long) bArr[i10 + 5]) & 255) << 16) | ((((long) bArr[i10 + 6]) & 255) << 8);
        int i13 = i10 + 8;
        long j11 = j10 | (((long) bArr[i12]) & 255);
        z3luKc(size() - 8);
        if (i13 != i11) {
            ycaGN.aXYSYCVY = i13;
            return j11;
        }
        this.njNibPNp = ycaGN.aXYSYCVY();
        CWlPQz9u.aXYSYCVY(ycaGN);
        return j11;
    }

    @Override // p090cr.W7Cnq5
    public short readShort() throws EOFException {
        if (size() < 2) {
            throw new EOFException();
        }
        YcaGN ycaGN = this.njNibPNp;
        Intrinsics.checkNotNull(ycaGN);
        int i10 = ycaGN.aXYSYCVY;
        int i11 = ycaGN.eLbhX59K;
        if (i11 - i10 < 2) {
            return (short) (((readByte() & UByte.MAX_VALUE) << 8) | (readByte() & UByte.MAX_VALUE));
        }
        byte[] bArr = ycaGN.eszJ2B0a;
        int i12 = i10 + 1;
        int i13 = (bArr[i10] & UByte.MAX_VALUE) << 8;
        int i14 = i10 + 2;
        int i15 = (bArr[i12] & UByte.MAX_VALUE) | i13;
        z3luKc(size() - 2);
        if (i14 == i11) {
            this.njNibPNp = ycaGN.aXYSYCVY();
            CWlPQz9u.aXYSYCVY(ycaGN);
        } else {
            ycaGN.aXYSYCVY = i14;
        }
        return (short) i15;
    }

    @Override // p090cr.W7Cnq5
    public boolean request(long j10) {
        return this.vo5p9AUA >= j10;
    }

    public final N1vNRFSd rjljd6i(N1vNRFSd out, long j10, long j11) {
        Intrinsics.checkNotNullParameter(out, "out");
        long j12 = j10;
        p090cr.AAnYcst.aXYSYCVY(size(), j12, j11);
        if (j11 != 0) {
            out.z3luKc(out.size() + j11);
            YcaGN ycaGN = this.njNibPNp;
            while (true) {
                Intrinsics.checkNotNull(ycaGN);
                int i10 = ycaGN.eLbhX59K;
                int i11 = ycaGN.aXYSYCVY;
                if (j12 < i10 - i11) {
                    break;
                }
                j12 -= (long) (i10 - i11);
                ycaGN = ycaGN.osx7Pl0E;
            }
            YcaGN ycaGN2 = ycaGN;
            long j13 = j11;
            while (j13 > 0) {
                Intrinsics.checkNotNull(ycaGN2);
                YcaGN ycaGNZDWsfFRp = ycaGN2.zDWsfFRp();
                int i12 = ycaGNZDWsfFRp.aXYSYCVY + ((int) j12);
                ycaGNZDWsfFRp.aXYSYCVY = i12;
                ycaGNZDWsfFRp.eLbhX59K = Math.min(i12 + ((int) j13), ycaGNZDWsfFRp.eLbhX59K);
                YcaGN ycaGN3 = out.njNibPNp;
                if (ycaGN3 == null) {
                    ycaGNZDWsfFRp.dUI84 = ycaGNZDWsfFRp;
                    ycaGNZDWsfFRp.osx7Pl0E = ycaGNZDWsfFRp;
                    out.njNibPNp = ycaGNZDWsfFRp;
                } else {
                    Intrinsics.checkNotNull(ycaGN3);
                    YcaGN ycaGN4 = ycaGN3.dUI84;
                    Intrinsics.checkNotNull(ycaGN4);
                    ycaGN4.eLbhX59K(ycaGNZDWsfFRp);
                }
                j13 -= (long) (ycaGNZDWsfFRp.eLbhX59K - ycaGNZDWsfFRp.aXYSYCVY);
                ycaGN2 = ycaGN2.osx7Pl0E;
                j12 = 0;
            }
        }
        return this;
    }

    public final GU39Hcg rrOpSI(int i10) {
        if (i10 == 0) {
            return GU39Hcg.EMPTY;
        }
        p090cr.AAnYcst.aXYSYCVY(size(), 0L, i10);
        YcaGN ycaGN = this.njNibPNp;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i12 < i10) {
            Intrinsics.checkNotNull(ycaGN);
            int i14 = ycaGN.eLbhX59K;
            int i15 = ycaGN.aXYSYCVY;
            if (i14 == i15) {
                throw new AssertionError("s.limit == s.pos");
            }
            i12 += i14 - i15;
            i13++;
            ycaGN = ycaGN.osx7Pl0E;
        }
        byte[][] bArr = new byte[i13][];
        int[] iArr = new int[i13 * 2];
        YcaGN ycaGN2 = this.njNibPNp;
        int i16 = 0;
        while (i11 < i10) {
            Intrinsics.checkNotNull(ycaGN2);
            bArr[i16] = ycaGN2.eszJ2B0a;
            i11 += ycaGN2.eLbhX59K - ycaGN2.aXYSYCVY;
            iArr[i16] = Math.min(i11, i10);
            iArr[i16 + i13] = ycaGN2.aXYSYCVY;
            ycaGN2.zDWsfFRp = true;
            i16++;
            ycaGN2 = ycaGN2.osx7Pl0E;
        }
        return new BgOcqi(bArr, iArr);
    }

    public OutputStream rtsRj() {
        return new RFQ3AA8();
    }

    @Override // p090cr.W7Cnq5
    public String sgCXktTD(long j10) throws EOFException {
        return eTQUrp(j10, Charsets.UTF_8);
    }

    public final long size() {
        return this.vo5p9AUA;
    }

    @Override // p090cr.W7Cnq5
    public void skip(long j10) throws EOFException {
        while (j10 > 0) {
            YcaGN ycaGN = this.njNibPNp;
            if (ycaGN == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j10, ycaGN.eLbhX59K - ycaGN.aXYSYCVY);
            long j11 = iMin;
            z3luKc(size() - j11);
            j10 -= j11;
            int i10 = ycaGN.aXYSYCVY + iMin;
            ycaGN.aXYSYCVY = i10;
            if (i10 == ycaGN.eLbhX59K) {
                this.njNibPNp = ycaGN.aXYSYCVY();
                CWlPQz9u.aXYSYCVY(ycaGN);
            }
        }
    }

    public final N1vNRFSd sxIF4R1(OutputStream out, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(out, "out");
        p090cr.AAnYcst.aXYSYCVY(this.vo5p9AUA, 0L, j10);
        YcaGN ycaGN = this.njNibPNp;
        long j11 = j10;
        while (j11 > 0) {
            Intrinsics.checkNotNull(ycaGN);
            int iMin = (int) Math.min(j11, ycaGN.eLbhX59K - ycaGN.aXYSYCVY);
            out.write(ycaGN.eszJ2B0a, ycaGN.aXYSYCVY, iMin);
            int i10 = ycaGN.aXYSYCVY + iMin;
            ycaGN.aXYSYCVY = i10;
            long j12 = iMin;
            this.vo5p9AUA -= j12;
            j11 -= j12;
            if (i10 == ycaGN.eLbhX59K) {
                YcaGN ycaGNAXYSYCVY = ycaGN.aXYSYCVY();
                this.njNibPNp = ycaGNAXYSYCVY;
                CWlPQz9u.aXYSYCVY(ycaGN);
                ycaGN = ycaGNAXYSYCVY;
            }
        }
        return this;
    }

    public N1vNRFSd tV9jQB5(String string, Charset charset) {
        Intrinsics.checkNotNullParameter(string, "string");
        Intrinsics.checkNotNullParameter(charset, "charset");
        return pwNLHN6(string, 0, string.length(), charset);
    }

    @Override // p090cr.Kuh1mAB7
    public ECK8f timeout() {
        return ECK8f.osx7Pl0E;
    }

    public String toString() {
        return f4bPf().toString();
    }

    @Override // p090cr.W7Cnq5
    public long uGNMI() throws EOFException {
        long j10;
        byte b10;
        long j11 = 0;
        if (size() == 0) {
            throw new EOFException();
        }
        int i10 = 0;
        boolean z10 = false;
        long j12 = 0;
        long j13 = -7;
        boolean z11 = false;
        loop0: while (true) {
            YcaGN ycaGN = this.njNibPNp;
            Intrinsics.checkNotNull(ycaGN);
            byte[] bArr = ycaGN.eszJ2B0a;
            int i11 = ycaGN.aXYSYCVY;
            int i12 = ycaGN.eLbhX59K;
            while (true) {
                if (i11 >= i12) {
                    j10 = j11;
                    break;
                }
                b10 = bArr[i11];
                if (b10 >= 48 && b10 <= 57) {
                    int i13 = 48 - b10;
                    if (j12 < -922337203685477580L) {
                        break loop0;
                    }
                    j10 = j11;
                    if (j12 == -922337203685477580L && i13 < j13) {
                        break loop0;
                    }
                    j12 = (j12 * 10) + ((long) i13);
                } else {
                    j10 = j11;
                    if (b10 != 45 || i10 != 0) {
                        z11 = true;
                        break;
                    }
                    j13--;
                    z10 = true;
                }
                i11++;
                i10++;
                j11 = j10;
            }
            if (i11 == i12) {
                this.njNibPNp = ycaGN.aXYSYCVY();
                CWlPQz9u.aXYSYCVY(ycaGN);
            } else {
                ycaGN.aXYSYCVY = i11;
            }
            if (z11 || this.njNibPNp == null) {
                z3luKc(size() - ((long) i10));
                if (i10 >= (z10 ? 2 : 1)) {
                    return z10 ? j12 : -j12;
                }
                if (size() == j10) {
                    throw new EOFException();
                }
                throw new NumberFormatException((z10 ? "Expected a digit" : "Expected a digit or '-'") + " but was 0x" + p090cr.AAnYcst.qLLw0g(uYRSwDm(j10)));
            }
            j11 = j10;
        }
        N1vNRFSd n1vNRFSdBJd1xA = new N1vNRFSd().cNOKsX(j12).bJd1xA(b10);
        if (!z10) {
            n1vNRFSdBJd1xA.readByte();
        }
        throw new NumberFormatException("Number too large: " + n1vNRFSdBJd1xA.jdF33N());
    }

    public final byte uYRSwDm(long j10) {
        p090cr.AAnYcst.aXYSYCVY(size(), j10, 1L);
        YcaGN ycaGN = this.njNibPNp;
        if (ycaGN == null) {
            Intrinsics.checkNotNull(null);
            throw null;
        }
        if (size() - j10 < j10) {
            long size = size();
            while (size > j10) {
                ycaGN = ycaGN.dUI84;
                Intrinsics.checkNotNull(ycaGN);
                size -= (long) (ycaGN.eLbhX59K - ycaGN.aXYSYCVY);
            }
            Intrinsics.checkNotNull(ycaGN);
            return ycaGN.eszJ2B0a[(int) ((((long) ycaGN.aXYSYCVY) + j10) - size)];
        }
        long j11 = 0;
        while (true) {
            long j12 = ((long) (ycaGN.eLbhX59K - ycaGN.aXYSYCVY)) + j11;
            if (j12 > j10) {
                Intrinsics.checkNotNull(ycaGN);
                return ycaGN.eszJ2B0a[(int) ((((long) ycaGN.aXYSYCVY) + j10) - j11)];
            }
            ycaGN = ycaGN.osx7Pl0E;
            Intrinsics.checkNotNull(ycaGN);
            j11 = j12;
        }
    }

    @Override // p090cr.W7Cnq5
    public String ueK9oLv(long j10) throws EOFException {
        if (j10 < 0) {
            throw new IllegalArgumentException(("limit < 0: " + j10).toString());
        }
        long j11 = LongCompanionObject.MAX_VALUE;
        if (j10 != LongCompanionObject.MAX_VALUE) {
            j11 = j10 + 1;
        }
        long j12 = j11;
        long jHdY4U1I = hdY4U1I((byte) 10, 0L, j12);
        if (jHdY4U1I != -1) {
            return p119dr.MY3jR.oZ7qYn(this, jHdY4U1I);
        }
        if (j12 < size() && uYRSwDm(j12 - 1) == 13 && uYRSwDm(j12) == 10) {
            return p119dr.MY3jR.oZ7qYn(this, j12);
        }
        N1vNRFSd n1vNRFSd = new N1vNRFSd();
        rjljd6i(n1vNRFSd, 0L, Math.min(32, size()));
        throw new EOFException("\\n not found: limit=" + Math.min(size(), j10) + " content=" + n1vNRFSd.yeAakhkZ().hex() + Typography.ellipsis);
    }

    @Override // p090cr.W7Cnq5
    public boolean vBYu1(long j10, GU39Hcg bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return oyaOvpOs(j10, bytes, 0, bytes.size());
    }

    @Override // p090cr.XbU7b
    /* JADX INFO: renamed from: wZvYQ, reason: merged with bridge method [inline-methods] */
    public N1vNRFSd kuaYnerb(GU39Hcg byteString) {
        Intrinsics.checkNotNullParameter(byteString, "byteString");
        byteString.write$okio(this, 0, byteString.size());
        return this;
    }

    @Override // p090cr.W7Cnq5
    public GU39Hcg yeAakhkZ() {
        return rE2D9ww(size());
    }

    @Override // p090cr.W7Cnq5
    public long ytuWpJ(GU39Hcg bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return rJCQt16(bytes, 0L);
    }

    @Override // p090cr.XbU7b
    public long ywA25jds(Kuh1mAB7 source) {
        Intrinsics.checkNotNullParameter(source, "source");
        long j10 = 0;
        while (true) {
            long j11 = source.read(this, 8192L);
            if (j11 == -1) {
                return j10;
            }
            j10 += j11;
        }
    }

    public final void z3luKc(long j10) {
        this.vo5p9AUA = j10;
    }

    @Override // p090cr.W7Cnq5
    public short zgyCN88q() {
        return p090cr.AAnYcst.zPJpxWz(readShort());
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class AAnYcst extends InputStream implements AutoCloseable {
        public AAnYcst() {
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(N1vNRFSd.this.size(), IntCompanionObject.MAX_VALUE);
        }

        @Override // java.io.InputStream
        public int read() {
            if (N1vNRFSd.this.size() > 0) {
                return N1vNRFSd.this.readByte() & UByte.MAX_VALUE;
            }
            return -1;
        }

        public String toString() {
            return N1vNRFSd.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] sink, int i10, int i11) {
            Intrinsics.checkNotNullParameter(sink, "sink");
            return N1vNRFSd.this.read(sink, i10, i11);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer source) {
        Intrinsics.checkNotNullParameter(source, "source");
        int iRemaining = source.remaining();
        int i10 = iRemaining;
        while (i10 > 0) {
            YcaGN ycaGNGOqrBax = gOqrBax(1);
            int iMin = Math.min(i10, 8192 - ycaGNGOqrBax.eLbhX59K);
            source.get(ycaGNGOqrBax.eszJ2B0a, ycaGNGOqrBax.eLbhX59K, iMin);
            i10 -= iMin;
            ycaGNGOqrBax.eLbhX59K += iMin;
        }
        this.vo5p9AUA += (long) iRemaining;
        return iRemaining;
    }

    @Override // p090cr.FsJiNjAN
    public void write(N1vNRFSd source, long j10) {
        YcaGN ycaGN;
        Intrinsics.checkNotNullParameter(source, "source");
        if (source != this) {
            p090cr.AAnYcst.aXYSYCVY(source.size(), 0L, j10);
            while (j10 > 0) {
                YcaGN ycaGN2 = source.njNibPNp;
                Intrinsics.checkNotNull(ycaGN2);
                int i10 = ycaGN2.eLbhX59K;
                YcaGN ycaGN3 = source.njNibPNp;
                Intrinsics.checkNotNull(ycaGN3);
                if (j10 < i10 - ycaGN3.aXYSYCVY) {
                    YcaGN ycaGN4 = this.njNibPNp;
                    if (ycaGN4 != null) {
                        Intrinsics.checkNotNull(ycaGN4);
                        ycaGN = ycaGN4.dUI84;
                    } else {
                        ycaGN = null;
                    }
                    if (ycaGN != null && ycaGN.ivfTYNl) {
                        if ((((long) ycaGN.eLbhX59K) + j10) - ((long) (ycaGN.zDWsfFRp ? 0 : ycaGN.aXYSYCVY)) <= 8192) {
                            YcaGN ycaGN5 = source.njNibPNp;
                            Intrinsics.checkNotNull(ycaGN5);
                            ycaGN5.dUI84(ycaGN, (int) j10);
                            source.z3luKc(source.size() - j10);
                            z3luKc(size() + j10);
                            return;
                        }
                    }
                    YcaGN ycaGN6 = source.njNibPNp;
                    Intrinsics.checkNotNull(ycaGN6);
                    source.njNibPNp = ycaGN6.ivfTYNl((int) j10);
                }
                YcaGN ycaGN7 = source.njNibPNp;
                Intrinsics.checkNotNull(ycaGN7);
                long j11 = ycaGN7.eLbhX59K - ycaGN7.aXYSYCVY;
                source.njNibPNp = ycaGN7.aXYSYCVY();
                YcaGN ycaGN8 = this.njNibPNp;
                if (ycaGN8 == null) {
                    this.njNibPNp = ycaGN7;
                    ycaGN7.dUI84 = ycaGN7;
                    ycaGN7.osx7Pl0E = ycaGN7;
                } else {
                    Intrinsics.checkNotNull(ycaGN8);
                    YcaGN ycaGN9 = ycaGN8.dUI84;
                    Intrinsics.checkNotNull(ycaGN9);
                    ycaGN9.eLbhX59K(ycaGN7).eszJ2B0a();
                }
                source.z3luKc(source.size() - j11);
                z3luKc(size() + j11);
                j10 -= j11;
            }
            return;
        }
        throw new IllegalArgumentException("source == this");
    }

    public int read(byte[] sink, int i10, int i11) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        p090cr.AAnYcst.aXYSYCVY(sink.length, i10, i11);
        YcaGN ycaGN = this.njNibPNp;
        if (ycaGN == null) {
            return -1;
        }
        int iMin = Math.min(i11, ycaGN.eLbhX59K - ycaGN.aXYSYCVY);
        byte[] bArr = ycaGN.eszJ2B0a;
        int i12 = ycaGN.aXYSYCVY;
        ArraysKt.copyInto(bArr, sink, i10, i12, i12 + iMin);
        ycaGN.aXYSYCVY += iMin;
        z3luKc(size() - ((long) iMin));
        if (ycaGN.aXYSYCVY == ycaGN.eLbhX59K) {
            this.njNibPNp = ycaGN.aXYSYCVY();
            CWlPQz9u.aXYSYCVY(ycaGN);
        }
        return iMin;
    }

    @Override // p090cr.Kuh1mAB7
    public long read(N1vNRFSd sink, long j10) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        if (size() == 0) {
            return -1L;
        }
        if (j10 > size()) {
            j10 = size();
        }
        sink.write(this, j10);
        return j10;
    }

    @Override // p090cr.Kuh1mAB7, java.lang.AutoCloseable
    public void close() {
    }

    @Override // p090cr.XbU7b, p090cr.FsJiNjAN, java.io.Flushable
    public void flush() {
    }

    @Override // p090cr.W7Cnq5
    public N1vNRFSd leZeY() {
        return this;
    }

    @Override // p090cr.XbU7b
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public N1vNRFSd wsnPLH() {
        return this;
    }

    @Override // p090cr.W7Cnq5, p090cr.XbU7b
    public N1vNRFSd zDWsfFRp() {
        return this;
    }

    @Override // p090cr.XbU7b
    /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
    public N1vNRFSd pCNha() {
        return this;
    }
}
