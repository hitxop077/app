package androidx.compose.ui.semantics;

import kotlin.Function;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class O5Z56VT6 extends Lambda implements Function2 {
    public static final O5Z56VT6 INSTANCE = new O5Z56VT6();

    public O5Z56VT6() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public final MY3jR invoke(MY3jR mY3jR, MY3jR mY3jR2) {
        String strAXYSYCVY;
        Function functionEszJ2B0a;
        if (mY3jR == null || (strAXYSYCVY = mY3jR.aXYSYCVY()) == null) {
            strAXYSYCVY = mY3jR2.aXYSYCVY();
        }
        if (mY3jR == null || (functionEszJ2B0a = mY3jR.eszJ2B0a()) == null) {
            functionEszJ2B0a = mY3jR2.eszJ2B0a();
        }
        return new MY3jR(strAXYSYCVY, functionEszJ2B0a);
    }
}
