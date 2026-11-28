package androidx.window.core;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class GU39Hcg {
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ GU39Hcg aXYSYCVY(MY3jR mY3jR, Object obj, String str, JQAVH jqavh, W7Cnq5 w7Cnq5, int i10, Object obj2) {
            if ((i10 & 2) != 0) {
                jqavh = RFQ3AA8.eszJ2B0a.eszJ2B0a();
            }
            if ((i10 & 4) != 0) {
                w7Cnq5 = androidx.window.core.MY3jR.eszJ2B0a;
            }
            return mY3jR.eszJ2B0a(obj, str, jqavh, w7Cnq5);
        }

        public final GU39Hcg eszJ2B0a(Object obj, String tag, JQAVH verificationMode, W7Cnq5 logger) {
            Intrinsics.checkNotNullParameter(obj, "<this>");
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(verificationMode, "verificationMode");
            Intrinsics.checkNotNullParameter(logger, "logger");
            return new HicDZW(obj, tag, verificationMode, logger);
        }

        public MY3jR() {
        }
    }

    public final String aXYSYCVY(Object value, String message) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(message, "message");
        return message + " value: " + value;
    }

    public abstract GU39Hcg eLbhX59K(String str, Function1 function1);

    public abstract Object eszJ2B0a();
}
