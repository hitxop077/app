package p090cr;

import java.io.IOException;
import java.util.zip.Deflater;
import kotlin.jvm.internal.Intrinsics;
import p119dr.JmXmcSi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class HicDZW implements FsJiNjAN {
    public boolean gmzPK;
    public final XbU7b njNibPNp;
    public final Deflater vo5p9AUA;

    public HicDZW(XbU7b sink, Deflater deflater) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        Intrinsics.checkNotNullParameter(deflater, "deflater");
        this.njNibPNp = sink;
        this.vo5p9AUA = deflater;
    }

    @Override // p090cr.FsJiNjAN, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.gmzPK) {
            return;
        }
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
        this.gmzPK = true;
        if (th != null) {
            throw th;
        }
    }

    public final void eszJ2B0a(boolean z10) throws IOException {
        YcaGN ycaGNGOqrBax;
        int iDeflate;
        N1vNRFSd n1vNRFSdZDWsfFRp = this.njNibPNp.zDWsfFRp();
        while (true) {
            ycaGNGOqrBax = n1vNRFSdZDWsfFRp.gOqrBax(1);
            if (z10) {
                try {
                    Deflater deflater = this.vo5p9AUA;
                    byte[] bArr = ycaGNGOqrBax.eszJ2B0a;
                    int i10 = ycaGNGOqrBax.eLbhX59K;
                    iDeflate = deflater.deflate(bArr, i10, 8192 - i10, 2);
                } catch (NullPointerException e10) {
                    throw new IOException("Deflater already closed", e10);
                }
            } else {
                Deflater deflater2 = this.vo5p9AUA;
                byte[] bArr2 = ycaGNGOqrBax.eszJ2B0a;
                int i11 = ycaGNGOqrBax.eLbhX59K;
                iDeflate = deflater2.deflate(bArr2, i11, 8192 - i11);
            }
            if (iDeflate > 0) {
                ycaGNGOqrBax.eLbhX59K += iDeflate;
                n1vNRFSdZDWsfFRp.z3luKc(n1vNRFSdZDWsfFRp.size() + ((long) iDeflate));
                this.njNibPNp.wsnPLH();
            } else if (this.vo5p9AUA.needsInput()) {
                break;
            }
        }
        if (ycaGNGOqrBax.aXYSYCVY == ycaGNGOqrBax.eLbhX59K) {
            n1vNRFSdZDWsfFRp.njNibPNp = ycaGNGOqrBax.aXYSYCVY();
            CWlPQz9u.aXYSYCVY(ycaGNGOqrBax);
        }
    }

    @Override // p090cr.FsJiNjAN, java.io.Flushable
    public void flush() throws IOException {
        eszJ2B0a(true);
        this.njNibPNp.flush();
    }

    public final void ivfTYNl() throws IOException {
        this.vo5p9AUA.finish();
        eszJ2B0a(false);
    }

    @Override // p090cr.FsJiNjAN
    public ECK8f timeout() {
        return this.njNibPNp.timeout();
    }

    public String toString() {
        return "DeflaterSink(" + this.njNibPNp + ')';
    }

    @Override // p090cr.FsJiNjAN
    public void write(N1vNRFSd source, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        AAnYcst.aXYSYCVY(source.size(), 0L, j10);
        while (j10 > 0) {
            YcaGN ycaGN = source.njNibPNp;
            Intrinsics.checkNotNull(ycaGN);
            int iMin = (int) Math.min(j10, ycaGN.eLbhX59K - ycaGN.aXYSYCVY);
            this.vo5p9AUA.setInput(ycaGN.eszJ2B0a, ycaGN.aXYSYCVY, iMin);
            eszJ2B0a(false);
            long j11 = iMin;
            source.z3luKc(source.size() - j11);
            int i10 = ycaGN.aXYSYCVY + iMin;
            ycaGN.aXYSYCVY = i10;
            if (i10 == ycaGN.eLbhX59K) {
                source.njNibPNp = ycaGN.aXYSYCVY();
                CWlPQz9u.aXYSYCVY(ycaGN);
            }
            j10 -= j11;
        }
        this.vo5p9AUA.setInput(JmXmcSi.eLbhX59K(), 0, 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HicDZW(FsJiNjAN sink, Deflater deflater) {
        this(ZKBAd.aXYSYCVY(sink), deflater);
        Intrinsics.checkNotNullParameter(sink, "sink");
        Intrinsics.checkNotNullParameter(deflater, "deflater");
    }
}
