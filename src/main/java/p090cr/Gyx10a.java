package p090cr;

import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Deflater;
import kotlin.jvm.internal.Intrinsics;
import p119dr.JmXmcSi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class Gyx10a implements FsJiNjAN {
    public final HicDZW gmzPK;
    public final O0DWnU njNibPNp;
    public final Deflater vo5p9AUA;
    public final CRC32 xINpNt2d;
    public boolean zYD7SXW6;

    public Gyx10a(FsJiNjAN sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        O0DWnU o0DWnU = new O0DWnU(sink);
        this.njNibPNp = o0DWnU;
        Deflater deflater = new Deflater(JmXmcSi.aXYSYCVY(), true);
        this.vo5p9AUA = deflater;
        this.gmzPK = new HicDZW((XbU7b) o0DWnU, deflater);
        this.xINpNt2d = new CRC32();
        N1vNRFSd n1vNRFSd = o0DWnU.vo5p9AUA;
        n1vNRFSd.cS1hSU(8075);
        n1vNRFSd.bJd1xA(8);
        n1vNRFSd.bJd1xA(0);
        n1vNRFSd.yiLiUsMh(0);
        n1vNRFSd.bJd1xA(0);
        n1vNRFSd.bJd1xA(0);
    }

    @Override // p090cr.FsJiNjAN, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.zYD7SXW6) {
            return;
        }
        this.gmzPK.ivfTYNl();
        ivfTYNl();
        th = null;
        try {
            this.vo5p9AUA.end();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        try {
            this.njNibPNp.close();
        } catch (Throwable th3) {
            if (th == null) {
                th = th3;
            }
        }
        this.zYD7SXW6 = true;
        if (th != null) {
            throw th;
        }
    }

    public final void eszJ2B0a(N1vNRFSd n1vNRFSd, long j10) {
        YcaGN ycaGN = n1vNRFSd.njNibPNp;
        Intrinsics.checkNotNull(ycaGN);
        while (j10 > 0) {
            int iMin = (int) Math.min(j10, ycaGN.eLbhX59K - ycaGN.aXYSYCVY);
            this.xINpNt2d.update(ycaGN.eszJ2B0a, ycaGN.aXYSYCVY, iMin);
            j10 -= (long) iMin;
            ycaGN = ycaGN.osx7Pl0E;
            Intrinsics.checkNotNull(ycaGN);
        }
    }

    @Override // p090cr.FsJiNjAN, java.io.Flushable
    public void flush() throws IOException {
        this.gmzPK.flush();
    }

    public final void ivfTYNl() {
        this.njNibPNp.eszJ2B0a((int) this.xINpNt2d.getValue());
        this.njNibPNp.eszJ2B0a((int) this.vo5p9AUA.getBytesRead());
    }

    @Override // p090cr.FsJiNjAN
    public ECK8f timeout() {
        return this.njNibPNp.timeout();
    }

    @Override // p090cr.FsJiNjAN
    public void write(N1vNRFSd source, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        if (j10 == 0) {
            return;
        }
        eszJ2B0a(source, j10);
        this.gmzPK.write(source, j10);
    }
}
