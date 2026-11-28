package Xq;

import java.io.Closeable;
import java.io.IOException;
import java.util.zip.Deflater;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import p090cr.FsJiNjAN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class MY3jR implements Closeable, AutoCloseable {
    public final Deflater gmzPK;
    public final boolean njNibPNp;
    public final p090cr.N1vNRFSd vo5p9AUA;
    public final p090cr.HicDZW zYD7SXW6;

    public MY3jR(boolean z10) {
        this.njNibPNp = z10;
        p090cr.N1vNRFSd n1vNRFSd = new p090cr.N1vNRFSd();
        this.vo5p9AUA = n1vNRFSd;
        Deflater deflater = new Deflater(-1, true);
        this.gmzPK = deflater;
        this.zYD7SXW6 = new p090cr.HicDZW((FsJiNjAN) n1vNRFSd, deflater);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        this.zYD7SXW6.close();
    }

    public final void eszJ2B0a(p090cr.N1vNRFSd buffer) throws IOException {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        if (this.vo5p9AUA.size() != 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (this.njNibPNp) {
            this.gmzPK.reset();
        }
        this.zYD7SXW6.write(buffer, buffer.size());
        this.zYD7SXW6.flush();
        if (ivfTYNl(this.vo5p9AUA, AAnYcst.eszJ2B0a)) {
            long size = this.vo5p9AUA.size() - ((long) 4);
            cr.N1vNRFSd.MY3jR mY3jRBsO5Vo = p090cr.N1vNRFSd.bsO5Vo(this.vo5p9AUA, null, 1, null);
            try {
                mY3jRBsO5Vo.osx7Pl0E(size);
                CloseableKt.closeFinally(mY3jRBsO5Vo, null);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(mY3jRBsO5Vo, th2);
                    throw th3;
                }
            }
        } else {
            this.vo5p9AUA.bJd1xA(0);
        }
        p090cr.N1vNRFSd n1vNRFSd = this.vo5p9AUA;
        buffer.write(n1vNRFSd, n1vNRFSd.size());
    }

    public final boolean ivfTYNl(p090cr.N1vNRFSd n1vNRFSd, p090cr.GU39Hcg gU39Hcg) {
        return n1vNRFSd.vBYu1(n1vNRFSd.size() - ((long) gU39Hcg.size()), gU39Hcg);
    }
}
