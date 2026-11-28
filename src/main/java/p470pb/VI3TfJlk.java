package p470pb;

import java.util.Arrays;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class VI3TfJlk {
    public static final void aXYSYCVY(U080F u080f, char c10) {
        Intrinsics.checkNotNullParameter(u080f, "<this>");
        u080f.ivfTYNl(String.valueOf(c10));
    }

    public static final void eLbhX59K(U080F u080f, String ifZero, Function1 format) {
        Intrinsics.checkNotNullParameter(u080f, "<this>");
        Intrinsics.checkNotNullParameter(ifZero, "ifZero");
        Intrinsics.checkNotNullParameter(format, "format");
        if (!(u080f instanceof AAnYcst)) {
            throw new IllegalStateException("impossible");
        }
        ((AAnYcst) u080f).rjljd6i(ifZero, (Function1) TypeIntrinsics.beforeCheckcastToFunctionOfArity(format, 1));
    }

    public static final void eszJ2B0a(U080F u080f, Function1[] alternativeFormats, Function1 primaryFormat) {
        Intrinsics.checkNotNullParameter(u080f, "<this>");
        Intrinsics.checkNotNullParameter(alternativeFormats, "alternativeFormats");
        Intrinsics.checkNotNullParameter(primaryFormat, "primaryFormat");
        if (!(u080f instanceof AAnYcst)) {
            throw new IllegalStateException("impossible");
        }
        ((AAnYcst) u080f).qLLw0g((Function1[]) Arrays.copyOf(alternativeFormats, alternativeFormats.length), (Function1) TypeIntrinsics.beforeCheckcastToFunctionOfArity(primaryFormat, 1));
    }

    public static /* synthetic */ void zDWsfFRp(U080F u080f, String str, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "";
        }
        eLbhX59K(u080f, str, function1);
    }
}
