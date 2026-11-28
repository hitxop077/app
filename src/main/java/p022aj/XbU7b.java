package p022aj;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class XbU7b {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends XbU7b {
        public static final AAnYcst eszJ2B0a = new AAnYcst();

        public AAnYcst() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends XbU7b {
        public final String aXYSYCVY;
        public final int eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(int i10, String errorMessage) {
            super(null);
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            this.eszJ2B0a = i10;
            this.aXYSYCVY = errorMessage;
        }

        public final int aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return this.eszJ2B0a == mY3jR.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY);
        }

        public final String eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return (Integer.hashCode(this.eszJ2B0a) * 31) + this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "Error(errorType=" + this.eszJ2B0a + ", errorMessage=" + this.aXYSYCVY + ")";
        }
    }

    public /* synthetic */ XbU7b(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public XbU7b() {
    }
}
