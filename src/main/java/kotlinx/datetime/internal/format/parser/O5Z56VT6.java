package kotlinx.datetime.internal.format.parser;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class O5Z56VT6 implements U080F {
    public final boolean aXYSYCVY;
    public final String eLbhX59K;
    public final Function2 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        final /* synthetic */ char $char;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(char c10) {
            super(0);
            this.$char = c10;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "Expected " + O5Z56VT6.this.eLbhX59K + " but got " + this.$char;
        }
    }

    public O5Z56VT6(Function2 isNegativeSetter, boolean z10, String whatThisExpects) {
        Intrinsics.checkNotNullParameter(isNegativeSetter, "isNegativeSetter");
        Intrinsics.checkNotNullParameter(whatThisExpects, "whatThisExpects");
        this.eszJ2B0a = isNegativeSetter;
        this.aXYSYCVY = z10;
        this.eLbhX59K = whatThisExpects;
    }

    @Override // kotlinx.datetime.internal.format.parser.U080F
    public Object eszJ2B0a(Object obj, CharSequence input, int i10) {
        Intrinsics.checkNotNullParameter(input, "input");
        if (i10 >= input.length()) {
            return Lx1jI.eszJ2B0a.aXYSYCVY(i10);
        }
        char cCharAt = input.charAt(i10);
        if (cCharAt == '-') {
            this.eszJ2B0a.invoke(obj, Boolean.TRUE);
            return Lx1jI.eszJ2B0a.aXYSYCVY(i10 + 1);
        }
        if (cCharAt != '+' || !this.aXYSYCVY) {
            return Lx1jI.eszJ2B0a.eszJ2B0a(i10, new MY3jR(cCharAt));
        }
        this.eszJ2B0a.invoke(obj, Boolean.FALSE);
        return Lx1jI.eszJ2B0a.aXYSYCVY(i10 + 1);
    }

    public String toString() {
        return this.eLbhX59K;
    }
}
