package p530rb;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class JQAVH implements N1vNRFSd {
    public final int aXYSYCVY;
    public final Function1 eszJ2B0a;

    public JQAVH(Function1 number, int i10) {
        Intrinsics.checkNotNullParameter(number, "number");
        this.eszJ2B0a = number;
        this.aXYSYCVY = i10;
        if (i10 < 0) {
            throw new IllegalArgumentException(("The minimum number of digits (" + i10 + ") is negative").toString());
        }
        if (i10 <= 9) {
            return;
        }
        throw new IllegalArgumentException(("The minimum number of digits (" + i10 + ") exceeds the length of an Int").toString());
    }
}
