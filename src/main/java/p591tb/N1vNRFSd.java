package p591tb;

import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;
import p710xb.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class N1vNRFSd implements HicDZW {
    public final InputStream njNibPNp;

    public N1vNRFSd(InputStream input) {
        Intrinsics.checkNotNullParameter(input, "input");
        this.njNibPNp = input;
    }

    @Override // p591tb.HicDZW, java.lang.AutoCloseable
    public void close() throws IOException {
        this.njNibPNp.close();
    }

    @Override // p591tb.HicDZW
    public long rFPiQv6(MY3jR sink, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (j10 == 0) {
            return 0L;
        }
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount (" + j10 + ") < 0").toString());
        }
        try {
            LNd998w lNd998w = LNd998w.eszJ2B0a;
            Bv3FS bv3FSRtsRj = sink.rtsRj(1);
            int i10 = 0;
            byte[] bArrAXYSYCVY = bv3FSRtsRj.aXYSYCVY(false);
            int iZDWsfFRp = bv3FSRtsRj.zDWsfFRp();
            long j11 = this.njNibPNp.read(bArrAXYSYCVY, iZDWsfFRp, (int) Math.min(j10, bArrAXYSYCVY.length - iZDWsfFRp));
            if (j11 != -1) {
                i10 = (int) j11;
            }
            if (i10 == 1) {
                bv3FSRtsRj.sMxPLer(bArrAXYSYCVY, i10);
                bv3FSRtsRj.mTWLV(bv3FSRtsRj.zDWsfFRp() + i10);
                sink.yxejkub(sink.zPJpxWz() + ((long) i10));
                return j11;
            }
            if (i10 < 0 || i10 > bv3FSRtsRj.oZ7qYn()) {
                throw new IllegalStateException(("Invalid number of bytes written: " + i10 + ". Should be in 0.." + bv3FSRtsRj.oZ7qYn()).toString());
            }
            if (i10 == 0) {
                if (SFMiYa.eszJ2B0a(bv3FSRtsRj)) {
                    sink.uTIfLNK0();
                }
                return j11;
            }
            bv3FSRtsRj.sMxPLer(bArrAXYSYCVY, i10);
            bv3FSRtsRj.mTWLV(bv3FSRtsRj.zDWsfFRp() + i10);
            sink.yxejkub(sink.zPJpxWz() + ((long) i10));
            return j11;
        } catch (AssertionError e10) {
            if (XbU7b.aXYSYCVY(e10)) {
                throw new IOException(e10);
            }
            throw e10;
        }
    }

    public String toString() {
        return "RawSource(" + this.njNibPNp + ')';
    }
}
