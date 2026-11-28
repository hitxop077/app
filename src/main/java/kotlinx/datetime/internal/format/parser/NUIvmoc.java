package kotlinx.datetime.internal.format.parser;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class NUIvmoc implements U080F {
    public final String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function0 {
        final /* synthetic */ int $i;
        final /* synthetic */ CharSequence $input;
        final /* synthetic */ int $startIndex;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(CharSequence charSequence, int i10, int i11) {
            super(0);
            this.$input = charSequence;
            this.$startIndex = i10;
            this.$i = i11;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Expected ");
            sb2.append(NUIvmoc.this.aXYSYCVY());
            sb2.append(" but got ");
            CharSequence charSequence = this.$input;
            int i10 = this.$startIndex;
            sb2.append(charSequence.subSequence(i10, this.$i + i10 + 1).toString());
            return sb2.toString();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        public MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "Unexpected end of input: yet to parse '" + NUIvmoc.this.aXYSYCVY() + '\'';
        }
    }

    public NUIvmoc(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        this.eszJ2B0a = string;
        if (string.length() <= 0) {
            throw new IllegalArgumentException("Empty string is not allowed");
        }
        if (Character.isDigit(string.charAt(0))) {
            throw new IllegalArgumentException(("String '" + string + "' starts with a digit").toString());
        }
        if (Character.isDigit(string.charAt(string.length() - 1))) {
            throw new IllegalArgumentException(("String '" + string + "' ends with a digit").toString());
        }
    }

    public final String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    @Override // kotlinx.datetime.internal.format.parser.U080F
    public Object eszJ2B0a(Object obj, CharSequence input, int i10) {
        Intrinsics.checkNotNullParameter(input, "input");
        if (this.eszJ2B0a.length() + i10 > input.length()) {
            return Lx1jI.eszJ2B0a.eszJ2B0a(i10, new MY3jR());
        }
        int length = this.eszJ2B0a.length();
        for (int i11 = 0; i11 < length; i11++) {
            if (input.charAt(i10 + i11) != this.eszJ2B0a.charAt(i11)) {
                return Lx1jI.eszJ2B0a.eszJ2B0a(i10, new AAnYcst(input, i10, i11));
            }
        }
        return Lx1jI.eszJ2B0a.aXYSYCVY(i10 + this.eszJ2B0a.length());
    }

    public String toString() {
        return '\'' + this.eszJ2B0a + '\'';
    }
}
