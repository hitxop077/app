package p674w4;

import kotlin.jvm.internal.Intrinsics;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class N1vNRFSd {
    public static /* synthetic */ String aXYSYCVY(Double d10, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = "₹";
        }
        return eszJ2B0a(d10, str);
    }

    public static final String eszJ2B0a(Double d10, String preFix) {
        Intrinsics.checkNotNullParameter(preFix, "preFix");
        if (d10 == null) {
            return null;
        }
        return preFix + Lx1jI.wtGiK9b(d10.doubleValue());
    }
}
