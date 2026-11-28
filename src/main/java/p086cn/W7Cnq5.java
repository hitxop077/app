package p086cn;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class W7Cnq5 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends W7Cnq5 {
        public static final AAnYcst eszJ2B0a = new AAnYcst();

        public AAnYcst() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends W7Cnq5 {
        public final long eszJ2B0a;

        public MY3jR(long j10) {
            super(null);
            this.eszJ2B0a = j10;
        }

        public final long aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MY3jR) && this.eszJ2B0a == ((MY3jR) obj).eszJ2B0a;
        }

        public int hashCode() {
            return Long.hashCode(this.eszJ2B0a);
        }

        public String toString() {
            return "CUSTOM(time=" + this.eszJ2B0a + ")";
        }
    }

    public /* synthetic */ W7Cnq5(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final long eszJ2B0a() {
        if (this instanceof MY3jR) {
            return ((MY3jR) this).aXYSYCVY();
        }
        if (this instanceof AAnYcst) {
            return System.currentTimeMillis();
        }
        throw new NoWhenBranchMatchedException();
    }

    public W7Cnq5() {
    }
}
