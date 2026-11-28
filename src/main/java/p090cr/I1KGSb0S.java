package p090cr;

import java.io.IOException;
import java.io.OutputStream;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class I1KGSb0S implements FsJiNjAN {
    public final OutputStream njNibPNp;
    public final ECK8f vo5p9AUA;

    public I1KGSb0S(OutputStream out, ECK8f timeout) {
        Intrinsics.checkNotNullParameter(out, "out");
        Intrinsics.checkNotNullParameter(timeout, "timeout");
        this.njNibPNp = out;
        this.vo5p9AUA = timeout;
    }

    @Override // p090cr.FsJiNjAN, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.njNibPNp.close();
    }

    @Override // p090cr.FsJiNjAN, java.io.Flushable
    public void flush() throws IOException {
        this.njNibPNp.flush();
    }

    @Override // p090cr.FsJiNjAN
    public ECK8f timeout() {
        return this.vo5p9AUA;
    }

    public String toString() {
        return "sink(" + this.njNibPNp + ')';
    }

    @Override // p090cr.FsJiNjAN
    public void write(N1vNRFSd source, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        AAnYcst.aXYSYCVY(source.size(), 0L, j10);
        while (j10 > 0) {
            this.vo5p9AUA.dUI84();
            YcaGN ycaGN = source.njNibPNp;
            Intrinsics.checkNotNull(ycaGN);
            int iMin = (int) Math.min(j10, ycaGN.eLbhX59K - ycaGN.aXYSYCVY);
            this.njNibPNp.write(ycaGN.eszJ2B0a, ycaGN.aXYSYCVY, iMin);
            ycaGN.aXYSYCVY += iMin;
            long j11 = iMin;
            j10 -= j11;
            source.z3luKc(source.size() - j11);
            if (ycaGN.aXYSYCVY == ycaGN.eLbhX59K) {
                source.njNibPNp = ycaGN.aXYSYCVY();
                CWlPQz9u.aXYSYCVY(ycaGN);
            }
        }
    }
}
