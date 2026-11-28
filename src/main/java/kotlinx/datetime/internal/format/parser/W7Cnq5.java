package kotlinx.datetime.internal.format.parser;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public interface W7Cnq5 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements W7Cnq5 {
        public static final AAnYcst eszJ2B0a = new AAnYcst();

        @Override // kotlinx.datetime.internal.format.parser.W7Cnq5
        public String eszJ2B0a() {
            return "expected an Int value";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements W7Cnq5 {
        public final int eszJ2B0a;

        public LNd998w(int i10) {
            this.eszJ2B0a = i10;
        }

        @Override // kotlinx.datetime.internal.format.parser.W7Cnq5
        public String eszJ2B0a() {
            return "expected at most " + this.eszJ2B0a + " digits";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements W7Cnq5 {
        public final Object eszJ2B0a;

        public MY3jR(Object conflicting) {
            Intrinsics.checkNotNullParameter(conflicting, "conflicting");
            this.eszJ2B0a = conflicting;
        }

        @Override // kotlinx.datetime.internal.format.parser.W7Cnq5
        public String eszJ2B0a() {
            return "attempted to overwrite the existing value '" + this.eszJ2B0a + '\'';
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements W7Cnq5 {
        public final String eszJ2B0a;

        public N1vNRFSd(String expected) {
            Intrinsics.checkNotNullParameter(expected, "expected");
            this.eszJ2B0a = expected;
        }

        @Override // kotlinx.datetime.internal.format.parser.W7Cnq5
        public String eszJ2B0a() {
            return "expected '" + this.eszJ2B0a + '\'';
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements W7Cnq5 {
        public final int eszJ2B0a;

        public RFQ3AA8(int i10) {
            this.eszJ2B0a = i10;
        }

        @Override // kotlinx.datetime.internal.format.parser.W7Cnq5
        public String eszJ2B0a() {
            return "expected at least " + this.eszJ2B0a + " digits";
        }
    }

    String eszJ2B0a();
}
