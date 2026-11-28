package p591tb;

import java.io.EOFException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import p681wb.MY3jR;
import p710xb.AAnYcst;
import p710xb.LNd998w;
import p710xb.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class O5Z56VT6 {
    public static final String aXYSYCVY(MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(mY3jR, "<this>");
        return eszJ2B0a(mY3jR, mY3jR.rjljd6i());
    }

    public static final String eLbhX59K(Gyx10a gyx10a) {
        Intrinsics.checkNotNullParameter(gyx10a, "<this>");
        gyx10a.request(LongCompanionObject.MAX_VALUE);
        return eszJ2B0a(gyx10a.zDWsfFRp(), gyx10a.zDWsfFRp().rjljd6i());
    }

    public static final String eszJ2B0a(MY3jR mY3jR, long j10) throws EOFException {
        if (j10 == 0) {
            return "";
        }
        LNd998w lNd998w = LNd998w.eszJ2B0a;
        Bv3FS bv3FSOZ7qYn = mY3jR.oZ7qYn();
        if (bv3FSOZ7qYn == null) {
            throw new IllegalStateException("Unreacheable");
        }
        AAnYcst unused = N1vNRFSd.eszJ2B0a;
        if (bv3FSOZ7qYn.zPJpxWz() < j10) {
            return MY3jR.aXYSYCVY(NUIvmoc.aXYSYCVY(mY3jR, (int) j10), 0, 0, 3, null);
        }
        byte[] bArrAXYSYCVY = bv3FSOZ7qYn.aXYSYCVY(true);
        int iOsx7Pl0E = bv3FSOZ7qYn.osx7Pl0E();
        String strEszJ2B0a = MY3jR.eszJ2B0a(bArrAXYSYCVY, iOsx7Pl0E, Math.min(bv3FSOZ7qYn.zDWsfFRp(), ((int) j10) + iOsx7Pl0E));
        mY3jR.skip(j10);
        return strEszJ2B0a;
    }

    public static final String zDWsfFRp(Gyx10a gyx10a, long j10) {
        Intrinsics.checkNotNullParameter(gyx10a, "<this>");
        gyx10a.ceTXybVl(j10);
        return eszJ2B0a(gyx10a.zDWsfFRp(), j10);
    }
}
