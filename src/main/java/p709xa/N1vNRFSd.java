package p709xa;

import java.io.EOFException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p591tb.Gyx10a;
import p591tb.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class N1vNRFSd {
    public static final Gyx10a eszJ2B0a = new MY3jR();

    public static final long aXYSYCVY(Gyx10a gyx10a) {
        Intrinsics.checkNotNullParameter(gyx10a, "<this>");
        return gyx10a.zDWsfFRp().rjljd6i();
    }

    public static final void eLbhX59K(Gyx10a gyx10a, Function1 block) {
        Intrinsics.checkNotNullParameter(gyx10a, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        while (!gyx10a.d3penA() && ((Boolean) block.invoke(gyx10a.zDWsfFRp())).booleanValue()) {
        }
    }

    public static final long eszJ2B0a(Gyx10a gyx10a, long j10) throws EOFException {
        Intrinsics.checkNotNullParameter(gyx10a, "<this>");
        gyx10a.request(j10);
        long jMin = Math.min(j10, aXYSYCVY(gyx10a));
        gyx10a.zDWsfFRp().skip(jMin);
        return jMin;
    }
}
