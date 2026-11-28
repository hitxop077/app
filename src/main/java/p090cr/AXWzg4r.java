package p090cr;

import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class AXWzg4r implements Kuh1mAB7 {
    public final InputStream njNibPNp;
    public final ECK8f vo5p9AUA;

    public AXWzg4r(InputStream input, ECK8f timeout) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(timeout, "timeout");
        this.njNibPNp = input;
        this.vo5p9AUA = timeout;
    }

    @Override // p090cr.Kuh1mAB7, java.lang.AutoCloseable
    public void close() throws IOException {
        this.njNibPNp.close();
    }

    @Override // p090cr.Kuh1mAB7
    public long read(N1vNRFSd sink, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (j10 == 0) {
            return 0L;
        }
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        try {
            this.vo5p9AUA.dUI84();
            YcaGN ycaGNGOqrBax = sink.gOqrBax(1);
            int i10 = this.njNibPNp.read(ycaGNGOqrBax.eszJ2B0a, ycaGNGOqrBax.eLbhX59K, (int) Math.min(j10, 8192 - ycaGNGOqrBax.eLbhX59K));
            if (i10 != -1) {
                ycaGNGOqrBax.eLbhX59K += i10;
                long j11 = i10;
                sink.z3luKc(sink.size() + j11);
                return j11;
            }
            if (ycaGNGOqrBax.aXYSYCVY != ycaGNGOqrBax.eLbhX59K) {
                return -1L;
            }
            sink.njNibPNp = ycaGNGOqrBax.aXYSYCVY();
            CWlPQz9u.aXYSYCVY(ycaGNGOqrBax);
            return -1L;
        } catch (AssertionError e10) {
            if (p119dr.AXWzg4r.aXYSYCVY(e10)) {
                throw new IOException(e10);
            }
            throw e10;
        }
    }

    @Override // p090cr.Kuh1mAB7
    public ECK8f timeout() {
        return this.vo5p9AUA;
    }

    public String toString() {
        return "source(" + this.njNibPNp + ')';
    }
}
