package p591tb;

import java.io.EOFException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class NUIvmoc {
    public static final byte[] aXYSYCVY(Gyx10a gyx10a, int i10) {
        Intrinsics.checkNotNullParameter(gyx10a, "<this>");
        long j10 = i10;
        if (j10 >= 0) {
            return eLbhX59K(gyx10a, i10);
        }
        throw new IllegalArgumentException(("byteCount (" + j10 + ") < 0").toString());
    }

    public static final byte[] eLbhX59K(Gyx10a gyx10a, int i10) throws EOFException {
        if (i10 == -1) {
            for (long j10 = 2147483647L; gyx10a.zDWsfFRp().rjljd6i() < 2147483647L && gyx10a.request(j10); j10 *= (long) 2) {
            }
            if (gyx10a.zDWsfFRp().rjljd6i() >= 2147483647L) {
                throw new IllegalStateException(("Can't create an array of size " + gyx10a.zDWsfFRp().rjljd6i()).toString());
            }
            i10 = (int) gyx10a.zDWsfFRp().rjljd6i();
        } else {
            gyx10a.ceTXybVl(i10);
        }
        byte[] bArr = new byte[i10];
        ivfTYNl(gyx10a.zDWsfFRp(), bArr, 0, 0, 6, null);
        return bArr;
    }

    public static final byte[] eszJ2B0a(Gyx10a gyx10a) {
        Intrinsics.checkNotNullParameter(gyx10a, "<this>");
        return eLbhX59K(gyx10a, -1);
    }

    public static /* synthetic */ void ivfTYNl(Gyx10a gyx10a, byte[] bArr, int i10, int i11, int i12, Object obj) throws EOFException {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = bArr.length;
        }
        zDWsfFRp(gyx10a, bArr, i10, i11);
    }

    public static final void zDWsfFRp(Gyx10a gyx10a, byte[] sink, int i10, int i11) throws EOFException {
        Intrinsics.checkNotNullParameter(gyx10a, "<this>");
        Intrinsics.checkNotNullParameter(sink, "sink");
        AXWzg4r.eszJ2B0a(sink.length, i10, i11);
        int i12 = i10;
        while (i12 < i11) {
            int iGUh8W = gyx10a.gUh8W(sink, i12, i11);
            if (iGUh8W == -1) {
                throw new EOFException("Source exhausted before reading " + (i11 - i10) + " bytes. Only " + iGUh8W + " bytes were read.");
            }
            i12 += iGUh8W;
        }
    }
}
