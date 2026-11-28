package kotlinx.datetime.internal.format.parser;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AAnYcst extends N1vNRFSd {
    public final String eLbhX59K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AAnYcst(String expected) {
        super(Integer.valueOf(expected.length()), "the predefined string " + expected, null);
        Intrinsics.checkNotNullParameter(expected, "expected");
        this.eLbhX59K = expected;
    }

    @Override // kotlinx.datetime.internal.format.parser.N1vNRFSd
    public W7Cnq5 eszJ2B0a(Object obj, String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        if (Intrinsics.areEqual(input, this.eLbhX59K)) {
            return null;
        }
        return new W7Cnq5.N1vNRFSd(this.eLbhX59K);
    }
}
