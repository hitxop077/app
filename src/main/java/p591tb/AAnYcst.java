package p591tb;

import java.io.IOException;
import java.io.OutputStream;
import kotlin.jvm.internal.Intrinsics;
import p710xb.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AAnYcst {
    public static /* synthetic */ void aXYSYCVY(MY3jR mY3jR, OutputStream outputStream, long j10, int i10, Object obj) throws IOException {
        if ((i10 & 2) != 0) {
            j10 = mY3jR.rjljd6i();
        }
        eszJ2B0a(mY3jR, outputStream, j10);
    }

    public static final void eszJ2B0a(MY3jR mY3jR, OutputStream out, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(mY3jR, "<this>");
        Intrinsics.checkNotNullParameter(out, "out");
        AXWzg4r.aXYSYCVY(mY3jR.rjljd6i(), 0L, j10);
        while (j10 > 0) {
            LNd998w lNd998w = LNd998w.eszJ2B0a;
            if (mY3jR.d3penA()) {
                throw new IllegalArgumentException("Buffer is empty");
            }
            Bv3FS bv3FSOZ7qYn = mY3jR.oZ7qYn();
            Intrinsics.checkNotNull(bv3FSOZ7qYn);
            byte[] bArrAXYSYCVY = bv3FSOZ7qYn.aXYSYCVY(true);
            int iOsx7Pl0E = bv3FSOZ7qYn.osx7Pl0E();
            int iMin = (int) Math.min(j10, bv3FSOZ7qYn.zDWsfFRp() - iOsx7Pl0E);
            out.write(bArrAXYSYCVY, iOsx7Pl0E, iMin);
            long j11 = iMin;
            j10 -= j11;
            if (iMin != 0) {
                if (iMin < 0) {
                    throw new IllegalStateException("Returned negative read bytes count");
                }
                if (iMin > bv3FSOZ7qYn.zPJpxWz()) {
                    throw new IllegalStateException("Returned too many bytes");
                }
                mY3jR.skip(j11);
            }
        }
    }
}
