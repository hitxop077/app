package p090cr;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import kotlin.UByte;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.text.CharsKt;
import kotlin.text.Typography;
import p119dr.XbU7b;
import p346l8.IjfY.LwAUqfUpxBRxY;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class QLaNltKD implements W7Cnq5 {
    public boolean gmzPK;
    public final Kuh1mAB7 njNibPNp;
    public final N1vNRFSd vo5p9AUA;

    public QLaNltKD(Kuh1mAB7 source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.njNibPNp = source;
        this.vo5p9AUA = new N1vNRFSd();
    }

    @Override // p090cr.W7Cnq5
    public long asrpyB() throws EOFException {
        ceTXybVl(8L);
        return this.vo5p9AUA.asrpyB();
    }

    @Override // p090cr.W7Cnq5
    public InputStream cSLNcU() {
        return new MY3jR();
    }

    @Override // p090cr.W7Cnq5
    public void ceTXybVl(long j10) throws EOFException {
        if (!request(j10)) {
            throw new EOFException();
        }
    }

    @Override // p090cr.Kuh1mAB7, java.lang.AutoCloseable
    public void close() throws EOFException {
        if (this.gmzPK) {
            return;
        }
        this.gmzPK = true;
        this.njNibPNp.close();
        this.vo5p9AUA.eszJ2B0a();
    }

    @Override // p090cr.W7Cnq5
    public boolean d3penA() {
        if (this.gmzPK) {
            throw new IllegalStateException("closed");
        }
        return this.vo5p9AUA.d3penA() && this.njNibPNp.read(this.vo5p9AUA, 8192L) == -1;
    }

    public boolean dUI84(long j10, GU39Hcg bytes, int i10, int i11) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (this.gmzPK) {
            throw new IllegalStateException("closed");
        }
        return i11 >= 0 && j10 >= 0 && i10 >= 0 && i10 + i11 <= bytes.size() && (i11 == 0 || XbU7b.eszJ2B0a(this, bytes, i10, i11, j10, j10 + 1) != -1);
    }

    @Override // p090cr.W7Cnq5
    public long eeGvX4e(GU39Hcg bytes, long j10, long j11) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return XbU7b.aXYSYCVY(this, bytes, 0, 0, j10, j11, 6, null);
    }

    public long eszJ2B0a(byte b10) {
        return hdY4U1I(b10, 0L, LongCompanionObject.MAX_VALUE);
    }

    @Override // p090cr.W7Cnq5
    public void h50zL1N(N1vNRFSd sink, long j10) throws EOFException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        try {
            ceTXybVl(j10);
            this.vo5p9AUA.h50zL1N(sink, j10);
        } catch (EOFException e10) {
            sink.ywA25jds(this.vo5p9AUA);
            throw e10;
        }
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.gmzPK;
    }

    public long ivfTYNl(GU39Hcg bytes, long j10) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return eeGvX4e(bytes, j10, LongCompanionObject.MAX_VALUE);
    }

    @Override // p090cr.W7Cnq5
    public String k85yoboL(Charset charset) {
        Intrinsics.checkNotNullParameter(charset, "charset");
        this.vo5p9AUA.ywA25jds(this.njNibPNp);
        return this.vo5p9AUA.k85yoboL(charset);
    }

    @Override // p090cr.W7Cnq5
    public String lAA5v0F() {
        return ueK9oLv(LongCompanionObject.MAX_VALUE);
    }

    @Override // p090cr.W7Cnq5
    public N1vNRFSd leZeY() {
        return this.vo5p9AUA;
    }

    @Override // p090cr.W7Cnq5
    public long lfkSI(FsJiNjAN sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        long j10 = 0;
        while (this.njNibPNp.read(this.vo5p9AUA, 8192L) != -1) {
            long jOsx7Pl0E = this.vo5p9AUA.osx7Pl0E();
            if (jOsx7Pl0E > 0) {
                j10 += jOsx7Pl0E;
                sink.write(this.vo5p9AUA, jOsx7Pl0E);
            }
        }
        if (this.vo5p9AUA.size() <= 0) {
            return j10;
        }
        long size = j10 + this.vo5p9AUA.size();
        N1vNRFSd n1vNRFSd = this.vo5p9AUA;
        sink.write(n1vNRFSd, n1vNRFSd.size());
        return size;
    }

    @Override // p090cr.W7Cnq5
    public long mbqfW(GU39Hcg targetBytes) {
        Intrinsics.checkNotNullParameter(targetBytes, "targetBytes");
        return osx7Pl0E(targetBytes, 0L);
    }

    @Override // p090cr.W7Cnq5
    public int mpAwBV(RNKsLmd options) throws EOFException {
        Intrinsics.checkNotNullParameter(options, "options");
        if (this.gmzPK) {
            throw new IllegalStateException("closed");
        }
        do {
            int iRjljd6i = p119dr.MY3jR.rjljd6i(this.vo5p9AUA, options, true);
            if (iRjljd6i != -2) {
                if (iRjljd6i == -1) {
                    return -1;
                }
                this.vo5p9AUA.skip(options.qLLw0g()[iRjljd6i].size());
                return iRjljd6i;
            }
        } while (this.njNibPNp.read(this.vo5p9AUA, 8192L) != -1);
        return -1;
    }

    @Override // p090cr.W7Cnq5
    public int nuVNgEgU() throws EOFException {
        ceTXybVl(4L);
        return this.vo5p9AUA.nuVNgEgU();
    }

    public long osx7Pl0E(GU39Hcg targetBytes, long j10) {
        Intrinsics.checkNotNullParameter(targetBytes, "targetBytes");
        if (this.gmzPK) {
            throw new IllegalStateException("closed");
        }
        while (true) {
            long jJAM6dcNA = this.vo5p9AUA.jAM6dcNA(targetBytes, j10);
            if (jJAM6dcNA != -1) {
                return jJAM6dcNA;
            }
            long size = this.vo5p9AUA.size();
            if (this.njNibPNp.read(this.vo5p9AUA, 8192L) == -1) {
                return -1L;
            }
            j10 = Math.max(j10, size);
        }
    }

    @Override // p090cr.W7Cnq5
    public long pe41HzYS() throws EOFException {
        ceTXybVl(1L);
        int i10 = 0;
        while (true) {
            int i11 = i10 + 1;
            if (!request(i11)) {
                break;
            }
            byte bUYRSwDm = this.vo5p9AUA.uYRSwDm(i10);
            if ((bUYRSwDm < 48 || bUYRSwDm > 57) && ((bUYRSwDm < 97 || bUYRSwDm > 102) && (bUYRSwDm < 65 || bUYRSwDm > 70))) {
                if (i10 != 0) {
                    break;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Expected leading [0-9a-fA-F] character but was 0x");
                String string = Integer.toString(bUYRSwDm, CharsKt.checkRadix(16));
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                sb2.append(string);
                throw new NumberFormatException(sb2.toString());
            }
            i10 = i11;
        }
        return this.vo5p9AUA.pe41HzYS();
    }

    @Override // p090cr.W7Cnq5
    public W7Cnq5 peek() {
        return ZKBAd.eLbhX59K(new QChIE25g(this));
    }

    @Override // p090cr.W7Cnq5
    public byte[] pfHToxF() {
        this.vo5p9AUA.ywA25jds(this.njNibPNp);
        return this.vo5p9AUA.pfHToxF();
    }

    @Override // p090cr.W7Cnq5
    public GU39Hcg rE2D9ww(long j10) throws EOFException {
        ceTXybVl(j10);
        return this.vo5p9AUA.rE2D9ww(j10);
    }

    @Override // p090cr.Kuh1mAB7
    public long read(N1vNRFSd sink, long j10) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        if (this.gmzPK) {
            throw new IllegalStateException("closed");
        }
        if (this.vo5p9AUA.size() == 0) {
            if (j10 == 0) {
                return 0L;
            }
            if (this.njNibPNp.read(this.vo5p9AUA, 8192L) == -1) {
                return -1L;
            }
        }
        return this.vo5p9AUA.read(sink, Math.min(j10, this.vo5p9AUA.size()));
    }

    @Override // p090cr.W7Cnq5
    public byte readByte() throws EOFException {
        ceTXybVl(1L);
        return this.vo5p9AUA.readByte();
    }

    @Override // p090cr.W7Cnq5
    public void readFully(byte[] sink) throws EOFException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        try {
            ceTXybVl(sink.length);
            this.vo5p9AUA.readFully(sink);
        } catch (EOFException e10) {
            int i10 = 0;
            while (this.vo5p9AUA.size() > 0) {
                N1vNRFSd n1vNRFSd = this.vo5p9AUA;
                int i11 = n1vNRFSd.read(sink, i10, (int) n1vNRFSd.size());
                if (i11 == -1) {
                    throw new AssertionError();
                }
                i10 += i11;
            }
            throw e10;
        }
    }

    @Override // p090cr.W7Cnq5
    public int readInt() throws EOFException {
        ceTXybVl(4L);
        return this.vo5p9AUA.readInt();
    }

    @Override // p090cr.W7Cnq5
    public long readLong() throws EOFException {
        ceTXybVl(8L);
        return this.vo5p9AUA.readLong();
    }

    @Override // p090cr.W7Cnq5
    public short readShort() throws EOFException {
        ceTXybVl(2L);
        return this.vo5p9AUA.readShort();
    }

    @Override // p090cr.W7Cnq5
    public boolean request(long j10) {
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        if (this.gmzPK) {
            throw new IllegalStateException("closed");
        }
        while (this.vo5p9AUA.size() < j10) {
            if (this.njNibPNp.read(this.vo5p9AUA, 8192L) == -1) {
                return false;
            }
        }
        return true;
    }

    @Override // p090cr.W7Cnq5
    public String sgCXktTD(long j10) throws EOFException {
        ceTXybVl(j10);
        return this.vo5p9AUA.sgCXktTD(j10);
    }

    @Override // p090cr.W7Cnq5
    public void skip(long j10) throws EOFException {
        if (this.gmzPK) {
            throw new IllegalStateException("closed");
        }
        while (j10 > 0) {
            if (this.vo5p9AUA.size() == 0 && this.njNibPNp.read(this.vo5p9AUA, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j10, this.vo5p9AUA.size());
            this.vo5p9AUA.skip(jMin);
            j10 -= jMin;
        }
    }

    @Override // p090cr.Kuh1mAB7
    public ECK8f timeout() {
        return this.njNibPNp.timeout();
    }

    public String toString() {
        return "buffer(" + this.njNibPNp + ')';
    }

    @Override // p090cr.W7Cnq5
    public long uGNMI() throws EOFException {
        ceTXybVl(1L);
        long j10 = 0;
        while (true) {
            long j11 = j10 + 1;
            if (!request(j11)) {
                break;
            }
            byte bUYRSwDm = this.vo5p9AUA.uYRSwDm(j10);
            if ((bUYRSwDm < 48 || bUYRSwDm > 57) && !(j10 == 0 && bUYRSwDm == 45)) {
                if (j10 != 0) {
                    break;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Expected a digit or '-' but was 0x");
                String string = Integer.toString(bUYRSwDm, CharsKt.checkRadix(16));
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                sb2.append(string);
                throw new NumberFormatException(sb2.toString());
            }
            j10 = j11;
        }
        return this.vo5p9AUA.uGNMI();
    }

    @Override // p090cr.W7Cnq5
    public String ueK9oLv(long j10) throws EOFException {
        if (j10 < 0) {
            throw new IllegalArgumentException(("limit < 0: " + j10).toString());
        }
        long j11 = j10 == LongCompanionObject.MAX_VALUE ? Long.MAX_VALUE : j10 + 1;
        long jHdY4U1I = hdY4U1I((byte) 10, 0L, j11);
        if (jHdY4U1I != -1) {
            return p119dr.MY3jR.oZ7qYn(this.vo5p9AUA, jHdY4U1I);
        }
        if (j11 < LongCompanionObject.MAX_VALUE && request(j11) && this.vo5p9AUA.uYRSwDm(j11 - 1) == 13 && request(j11 + 1) && this.vo5p9AUA.uYRSwDm(j11) == 10) {
            return p119dr.MY3jR.oZ7qYn(this.vo5p9AUA, j11);
        }
        N1vNRFSd n1vNRFSd = new N1vNRFSd();
        N1vNRFSd n1vNRFSd2 = this.vo5p9AUA;
        n1vNRFSd2.rjljd6i(n1vNRFSd, 0L, Math.min(32, n1vNRFSd2.size()));
        throw new EOFException("\\n not found: limit=" + Math.min(this.vo5p9AUA.size(), j10) + " content=" + n1vNRFSd.yeAakhkZ().hex() + Typography.ellipsis);
    }

    @Override // p090cr.W7Cnq5
    public boolean vBYu1(long j10, GU39Hcg bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return dUI84(j10, bytes, 0, bytes.size());
    }

    @Override // p090cr.W7Cnq5
    public GU39Hcg yeAakhkZ() {
        this.vo5p9AUA.ywA25jds(this.njNibPNp);
        return this.vo5p9AUA.yeAakhkZ();
    }

    @Override // p090cr.W7Cnq5
    public long ytuWpJ(GU39Hcg bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return ivfTYNl(bytes, 0L);
    }

    @Override // p090cr.W7Cnq5, p090cr.XbU7b
    public N1vNRFSd zDWsfFRp() {
        return this.vo5p9AUA;
    }

    @Override // p090cr.W7Cnq5
    public short zgyCN88q() throws EOFException {
        ceTXybVl(2L);
        return this.vo5p9AUA.zgyCN88q();
    }

    @Override // p090cr.W7Cnq5
    public long hdY4U1I(byte b10, long j10, long j11) {
        if (this.gmzPK) {
            throw new IllegalStateException("closed");
        }
        if (0 > j10 || j10 > j11) {
            throw new IllegalArgumentException((LwAUqfUpxBRxY.ueV + j10 + " toIndex=" + j11).toString());
        }
        long jMax = j10;
        while (jMax < j11) {
            byte b11 = b10;
            long j12 = j11;
            long jHdY4U1I = this.vo5p9AUA.hdY4U1I(b11, jMax, j12);
            if (jHdY4U1I != -1) {
                return jHdY4U1I;
            }
            long size = this.vo5p9AUA.size();
            if (size >= j12 || this.njNibPNp.read(this.vo5p9AUA, 8192L) == -1) {
                break;
            }
            jMax = Math.max(jMax, size);
            b10 = b11;
            j11 = j12;
        }
        return -1L;
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class MY3jR extends InputStream implements AutoCloseable {
        public MY3jR() {
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            QLaNltKD qLaNltKD = QLaNltKD.this;
            if (qLaNltKD.gmzPK) {
                throw new IOException("closed");
            }
            return (int) Math.min(qLaNltKD.vo5p9AUA.size(), IntCompanionObject.MAX_VALUE);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws EOFException {
            QLaNltKD.this.close();
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            QLaNltKD qLaNltKD = QLaNltKD.this;
            if (qLaNltKD.gmzPK) {
                throw new IOException("closed");
            }
            if (qLaNltKD.vo5p9AUA.size() == 0) {
                QLaNltKD qLaNltKD2 = QLaNltKD.this;
                if (qLaNltKD2.njNibPNp.read(qLaNltKD2.vo5p9AUA, 8192L) == -1) {
                    return -1;
                }
            }
            return QLaNltKD.this.vo5p9AUA.readByte() & UByte.MAX_VALUE;
        }

        public String toString() {
            return QLaNltKD.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public long transferTo(OutputStream out) throws IOException {
            Intrinsics.checkNotNullParameter(out, "out");
            if (QLaNltKD.this.gmzPK) {
                throw new IOException("closed");
            }
            long size = 0;
            while (true) {
                if (QLaNltKD.this.vo5p9AUA.size() == 0) {
                    QLaNltKD qLaNltKD = QLaNltKD.this;
                    if (qLaNltKD.njNibPNp.read(qLaNltKD.vo5p9AUA, 8192L) == -1) {
                        return size;
                    }
                }
                size += QLaNltKD.this.vo5p9AUA.size();
                N1vNRFSd.hFmLjv(QLaNltKD.this.vo5p9AUA, out, 0L, 2, null);
            }
        }

        @Override // java.io.InputStream
        public int read(byte[] data, int i10, int i11) throws IOException {
            Intrinsics.checkNotNullParameter(data, "data");
            if (!QLaNltKD.this.gmzPK) {
                AAnYcst.aXYSYCVY(data.length, i10, i11);
                if (QLaNltKD.this.vo5p9AUA.size() == 0) {
                    QLaNltKD qLaNltKD = QLaNltKD.this;
                    if (qLaNltKD.njNibPNp.read(qLaNltKD.vo5p9AUA, 8192L) == -1) {
                        return -1;
                    }
                }
                return QLaNltKD.this.vo5p9AUA.read(data, i10, i11);
            }
            throw new IOException("closed");
        }
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (this.vo5p9AUA.size() == 0 && this.njNibPNp.read(this.vo5p9AUA, 8192L) == -1) {
            return -1;
        }
        return this.vo5p9AUA.read(sink);
    }
}
