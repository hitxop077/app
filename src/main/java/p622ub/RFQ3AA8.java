package p622ub;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class RFQ3AA8 {
    public static final String aXYSYCVY(MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(mY3jR, "<this>");
        return StringsKt.decodeToString(mY3jR.oZ7qYn());
    }

    public static final boolean eLbhX59K(MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(mY3jR, "<this>");
        return mY3jR.rjljd6i() == 0;
    }

    public static final MY3jR eszJ2B0a(byte... bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return bytes.length == 0 ? MY3jR.gmzPK.eszJ2B0a() : MY3jR.gmzPK.aXYSYCVY(bytes);
    }
}
