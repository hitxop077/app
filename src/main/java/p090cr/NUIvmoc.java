package p090cr;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
import kotlin.UShort;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class NUIvmoc implements Kuh1mAB7 {
    public final Inflater gmzPK;
    public byte njNibPNp;
    public final QLaNltKD vo5p9AUA;
    public final CRC32 xINpNt2d;
    public final O5Z56VT6 zYD7SXW6;

    public NUIvmoc(Kuh1mAB7 source) {
        Intrinsics.checkNotNullParameter(source, "source");
        QLaNltKD qLaNltKD = new QLaNltKD(source);
        this.vo5p9AUA = qLaNltKD;
        Inflater inflater = new Inflater(true);
        this.gmzPK = inflater;
        this.zYD7SXW6 = new O5Z56VT6((W7Cnq5) qLaNltKD, inflater);
        this.xINpNt2d = new CRC32();
    }

    @Override // p090cr.Kuh1mAB7, java.lang.AutoCloseable
    public void close() {
        this.zYD7SXW6.close();
    }

    public final void dUI84(N1vNRFSd n1vNRFSd, long j10, long j11) {
        YcaGN ycaGN = n1vNRFSd.njNibPNp;
        Intrinsics.checkNotNull(ycaGN);
        while (true) {
            int i10 = ycaGN.eLbhX59K;
            int i11 = ycaGN.aXYSYCVY;
            if (j10 < i10 - i11) {
                break;
            }
            j10 -= (long) (i10 - i11);
            ycaGN = ycaGN.osx7Pl0E;
            Intrinsics.checkNotNull(ycaGN);
        }
        while (j11 > 0) {
            int i12 = (int) (((long) ycaGN.aXYSYCVY) + j10);
            int iMin = (int) Math.min(ycaGN.eLbhX59K - i12, j11);
            this.xINpNt2d.update(ycaGN.eszJ2B0a, i12, iMin);
            j11 -= (long) iMin;
            ycaGN = ycaGN.osx7Pl0E;
            Intrinsics.checkNotNull(ycaGN);
            j10 = 0;
        }
    }

    public final void eszJ2B0a(String str, int i10, int i11) throws IOException {
        if (i11 == i10) {
            return;
        }
        throw new IOException(str + ": actual 0x" + StringsKt.padStart(AAnYcst.q1ORKN(i11), 8, '0') + " != expected 0x" + StringsKt.padStart(AAnYcst.q1ORKN(i10), 8, '0'));
    }

    public final void ivfTYNl() throws IOException {
        this.vo5p9AUA.ceTXybVl(10L);
        byte bUYRSwDm = this.vo5p9AUA.vo5p9AUA.uYRSwDm(3L);
        boolean z10 = ((bUYRSwDm >> 1) & 1) == 1;
        if (z10) {
            dUI84(this.vo5p9AUA.vo5p9AUA, 0L, 10L);
        }
        eszJ2B0a("ID1ID2", 8075, this.vo5p9AUA.readShort());
        this.vo5p9AUA.skip(8L);
        if (((bUYRSwDm >> 2) & 1) == 1) {
            this.vo5p9AUA.ceTXybVl(2L);
            if (z10) {
                dUI84(this.vo5p9AUA.vo5p9AUA, 0L, 2L);
            }
            long jZgyCN88q = this.vo5p9AUA.vo5p9AUA.zgyCN88q() & UShort.MAX_VALUE;
            this.vo5p9AUA.ceTXybVl(jZgyCN88q);
            if (z10) {
                dUI84(this.vo5p9AUA.vo5p9AUA, 0L, jZgyCN88q);
            }
            this.vo5p9AUA.skip(jZgyCN88q);
        }
        if (((bUYRSwDm >> 3) & 1) == 1) {
            long jEszJ2B0a = this.vo5p9AUA.eszJ2B0a((byte) 0);
            if (jEszJ2B0a == -1) {
                throw new EOFException();
            }
            if (z10) {
                dUI84(this.vo5p9AUA.vo5p9AUA, 0L, jEszJ2B0a + 1);
            }
            this.vo5p9AUA.skip(jEszJ2B0a + 1);
        }
        if (((bUYRSwDm >> 4) & 1) == 1) {
            long jEszJ2B0a2 = this.vo5p9AUA.eszJ2B0a((byte) 0);
            if (jEszJ2B0a2 == -1) {
                throw new EOFException();
            }
            if (z10) {
                dUI84(this.vo5p9AUA.vo5p9AUA, 0L, jEszJ2B0a2 + 1);
            }
            this.vo5p9AUA.skip(jEszJ2B0a2 + 1);
        }
        if (z10) {
            eszJ2B0a("FHCRC", this.vo5p9AUA.zgyCN88q(), (short) this.xINpNt2d.getValue());
            this.xINpNt2d.reset();
        }
    }

    public final void osx7Pl0E() throws IOException {
        eszJ2B0a("CRC", this.vo5p9AUA.nuVNgEgU(), (int) this.xINpNt2d.getValue());
        eszJ2B0a("ISIZE", this.vo5p9AUA.nuVNgEgU(), (int) this.gmzPK.getBytesWritten());
    }

    @Override // p090cr.Kuh1mAB7
    public long read(N1vNRFSd sink, long j10) throws IOException {
        NUIvmoc nUIvmoc;
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        if (j10 == 0) {
            return 0L;
        }
        if (this.njNibPNp == 0) {
            ivfTYNl();
            this.njNibPNp = (byte) 1;
        }
        if (this.njNibPNp == 1) {
            long size = sink.size();
            long j11 = this.zYD7SXW6.read(sink, j10);
            if (j11 != -1) {
                dUI84(sink, size, j11);
                return j11;
            }
            nUIvmoc = this;
            nUIvmoc.njNibPNp = (byte) 2;
        } else {
            nUIvmoc = this;
        }
        if (nUIvmoc.njNibPNp == 2) {
            osx7Pl0E();
            nUIvmoc.njNibPNp = (byte) 3;
            if (!nUIvmoc.vo5p9AUA.d3penA()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }

    @Override // p090cr.Kuh1mAB7
    public ECK8f timeout() {
        return this.vo5p9AUA.timeout();
    }
}
