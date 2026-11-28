package p524r4;

import H3.MY3jR;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class VVpVRy {
    public static final LongPressSheetConfig eszJ2B0a(MY3jR mY3jR, Bv3FS entry) {
        Intrinsics.checkNotNullParameter(mY3jR, "<this>");
        Intrinsics.checkNotNullParameter(entry, "entry");
        if (entry instanceof Bv3FS.MY3jR) {
            return mY3jR.bJd1xA();
        }
        if (entry instanceof Bv3FS.AAnYcst) {
            return mY3jR.gOqrBax();
        }
        throw new NoWhenBranchMatchedException();
    }
}
