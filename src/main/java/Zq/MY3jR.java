package Zq;

import java.io.EOFException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import p090cr.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class MY3jR {
    public static final boolean eszJ2B0a(N1vNRFSd n1vNRFSd) {
        Intrinsics.checkNotNullParameter(n1vNRFSd, "<this>");
        try {
            N1vNRFSd n1vNRFSd2 = new N1vNRFSd();
            n1vNRFSd.rjljd6i(n1vNRFSd2, 0L, RangesKt.coerceAtMost(n1vNRFSd.size(), 64L));
            for (int i10 = 0; i10 < 16 && !n1vNRFSd2.d3penA(); i10++) {
                int iGA0EO = n1vNRFSd2.gA0EO();
                if (Character.isISOControl(iGA0EO) && !Character.isWhitespace(iGA0EO)) {
                    return false;
                }
            }
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}
