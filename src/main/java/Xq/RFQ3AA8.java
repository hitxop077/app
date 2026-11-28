package Xq;

import java.io.Closeable;
import java.io.IOException;
import java.util.zip.Inflater;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import p090cr.Kuh1mAB7;
import p090cr.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class RFQ3AA8 implements Closeable, AutoCloseable {
    public final Inflater gmzPK;
    public final boolean njNibPNp;
    public final p090cr.N1vNRFSd vo5p9AUA;
    public final O5Z56VT6 zYD7SXW6;

    public RFQ3AA8(boolean z10) {
        this.njNibPNp = z10;
        p090cr.N1vNRFSd n1vNRFSd = new p090cr.N1vNRFSd();
        this.vo5p9AUA = n1vNRFSd;
        Inflater inflater = new Inflater(true);
        this.gmzPK = inflater;
        this.zYD7SXW6 = new O5Z56VT6((Kuh1mAB7) n1vNRFSd, inflater);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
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
        this.vo5p9AUA.ywA25jds(buffer);
        this.vo5p9AUA.yiLiUsMh(65535);
        long bytesRead = this.gmzPK.getBytesRead() + this.vo5p9AUA.size();
        do {
            this.zYD7SXW6.eszJ2B0a(buffer, LongCompanionObject.MAX_VALUE);
            if (this.gmzPK.getBytesRead() >= bytesRead) {
                return;
            }
        } while (!this.gmzPK.finished());
    }
}
