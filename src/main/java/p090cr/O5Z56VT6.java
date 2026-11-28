package p090cr;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class O5Z56VT6 implements Kuh1mAB7 {
    public int gmzPK;
    public final W7Cnq5 njNibPNp;
    public final Inflater vo5p9AUA;
    public boolean zYD7SXW6;

    public O5Z56VT6(W7Cnq5 source, Inflater inflater) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.njNibPNp = source;
        this.vo5p9AUA = inflater;
    }

    @Override // p090cr.Kuh1mAB7, java.lang.AutoCloseable
    public void close() {
        if (this.zYD7SXW6) {
            return;
        }
        this.vo5p9AUA.end();
        this.zYD7SXW6 = true;
        this.njNibPNp.close();
    }

    public final long eszJ2B0a(N1vNRFSd sink, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        if (this.zYD7SXW6) {
            throw new IllegalStateException("closed");
        }
        if (j10 == 0) {
            return 0L;
        }
        try {
            YcaGN ycaGNGOqrBax = sink.gOqrBax(1);
            int iMin = (int) Math.min(j10, 8192 - ycaGNGOqrBax.eLbhX59K);
            ivfTYNl();
            int iInflate = this.vo5p9AUA.inflate(ycaGNGOqrBax.eszJ2B0a, ycaGNGOqrBax.eLbhX59K, iMin);
            osx7Pl0E();
            if (iInflate > 0) {
                ycaGNGOqrBax.eLbhX59K += iInflate;
                long j11 = iInflate;
                sink.z3luKc(sink.size() + j11);
                return j11;
            }
            if (ycaGNGOqrBax.aXYSYCVY == ycaGNGOqrBax.eLbhX59K) {
                sink.njNibPNp = ycaGNGOqrBax.aXYSYCVY();
                CWlPQz9u.aXYSYCVY(ycaGNGOqrBax);
            }
            return 0L;
        } catch (DataFormatException e10) {
            throw new IOException(e10);
        }
    }

    public final boolean ivfTYNl() {
        if (!this.vo5p9AUA.needsInput()) {
            return false;
        }
        if (this.njNibPNp.d3penA()) {
            return true;
        }
        YcaGN ycaGN = this.njNibPNp.zDWsfFRp().njNibPNp;
        Intrinsics.checkNotNull(ycaGN);
        int i10 = ycaGN.eLbhX59K;
        int i11 = ycaGN.aXYSYCVY;
        int i12 = i10 - i11;
        this.gmzPK = i12;
        this.vo5p9AUA.setInput(ycaGN.eszJ2B0a, i11, i12);
        return false;
    }

    public final void osx7Pl0E() {
        int i10 = this.gmzPK;
        if (i10 == 0) {
            return;
        }
        int remaining = i10 - this.vo5p9AUA.getRemaining();
        this.gmzPK -= remaining;
        this.njNibPNp.skip(remaining);
    }

    @Override // p090cr.Kuh1mAB7
    public long read(N1vNRFSd sink, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        do {
            long jEszJ2B0a = eszJ2B0a(sink, j10);
            if (jEszJ2B0a > 0) {
                return jEszJ2B0a;
            }
            if (this.vo5p9AUA.finished() || this.vo5p9AUA.needsDictionary()) {
                return -1L;
            }
        } while (!this.njNibPNp.d3penA());
        throw new EOFException("source exhausted prematurely");
    }

    @Override // p090cr.Kuh1mAB7
    public ECK8f timeout() {
        return this.njNibPNp.timeout();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public O5Z56VT6(Kuh1mAB7 source, Inflater inflater) {
        this(ZKBAd.eLbhX59K(source), inflater);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
    }
}
