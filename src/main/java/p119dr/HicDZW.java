package p119dr;

import java.io.EOFException;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import p090cr.Kuh1mAB7;
import p090cr.N1vNRFSd;
import p090cr.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class HicDZW extends U080F {
    public long gmzPK;
    public final long njNibPNp;
    public final boolean vo5p9AUA;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HicDZW(Kuh1mAB7 delegate, long j10, boolean z10) {
        super(delegate);
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.njNibPNp = j10;
        this.vo5p9AUA = z10;
    }

    public final void eszJ2B0a(N1vNRFSd n1vNRFSd, long j10) throws EOFException {
        N1vNRFSd n1vNRFSd2 = new N1vNRFSd();
        n1vNRFSd2.ywA25jds(n1vNRFSd);
        n1vNRFSd.write(n1vNRFSd2, j10);
        n1vNRFSd2.eszJ2B0a();
    }

    @Override // p090cr.U080F, p090cr.Kuh1mAB7
    public long read(N1vNRFSd sink, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        long j11 = this.gmzPK;
        long j12 = this.njNibPNp;
        if (j11 > j12) {
            j10 = 0;
        } else if (this.vo5p9AUA) {
            long j13 = j12 - j11;
            if (j13 == 0) {
                return -1L;
            }
            j10 = Math.min(j10, j13);
        }
        long j14 = super.read(sink, j10);
        if (j14 != -1) {
            this.gmzPK += j14;
        }
        long j15 = this.gmzPK;
        long j16 = this.njNibPNp;
        if ((j15 >= j16 || j14 != -1) && j15 <= j16) {
            return j14;
        }
        if (j14 > 0 && j15 > j16) {
            eszJ2B0a(sink, sink.size() - (this.gmzPK - this.njNibPNp));
        }
        throw new IOException("expected " + this.njNibPNp + " bytes but got " + this.gmzPK);
    }
}
