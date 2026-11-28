package kotlinx.coroutines.channels;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class JQAVH {
    public static /* synthetic */ W7Cnq5 aXYSYCVY(int i10, MY3jR mY3jR, Function1 function1, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        if ((i11 & 2) != 0) {
            mY3jR = MY3jR.SUSPEND;
        }
        if ((i11 & 4) != 0) {
            function1 = null;
        }
        return eszJ2B0a(i10, mY3jR, function1);
    }

    public static final W7Cnq5 eszJ2B0a(int i10, MY3jR mY3jR, Function1 function1) {
        if (i10 == -2) {
            return mY3jR == MY3jR.SUSPEND ? new N1vNRFSd(W7Cnq5.nyeBEo.eszJ2B0a(), function1) : new Gyx10a(1, mY3jR, function1);
        }
        if (i10 == -1) {
            if (mY3jR == MY3jR.SUSPEND) {
                return new Gyx10a(1, MY3jR.DROP_OLDEST, function1);
            }
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        }
        if (i10 == 0) {
            return mY3jR == MY3jR.SUSPEND ? new N1vNRFSd(0, function1) : new Gyx10a(1, mY3jR, function1);
        }
        if (i10 != Integer.MAX_VALUE) {
            return mY3jR == MY3jR.SUSPEND ? new N1vNRFSd(i10, function1) : new Gyx10a(i10, mY3jR, function1);
        }
        return new N1vNRFSd(IntCompanionObject.MAX_VALUE, function1);
    }
}
