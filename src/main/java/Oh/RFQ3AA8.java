package Oh;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class RFQ3AA8 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends RFQ3AA8 {
        public static final AAnYcst eszJ2B0a = new AAnYcst();

        public AAnYcst() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends RFQ3AA8 {
        public final Exception aXYSYCVY;
        public final Object eLbhX59K;
        public final String eszJ2B0a;

        public /* synthetic */ MY3jR(String str, Exception exc, Object obj, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i10 & 2) != 0 ? null : exc, (i10 & 4) != 0 ? null : obj);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K);
        }

        public final Object eszJ2B0a() {
            return this.eLbhX59K;
        }

        public int hashCode() {
            int iHashCode = this.eszJ2B0a.hashCode() * 31;
            Exception exc = this.aXYSYCVY;
            int iHashCode2 = (iHashCode + (exc == null ? 0 : exc.hashCode())) * 31;
            Object obj = this.eLbhX59K;
            return iHashCode2 + (obj != null ? obj.hashCode() : 0);
        }

        public String toString() {
            return "Failure(message=" + this.eszJ2B0a + ", exception=" + this.aXYSYCVY + ", failureBody=" + this.eLbhX59K + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String message, Exception exc, Object obj) {
            super(null);
            Intrinsics.checkNotNullParameter(message, "message");
            this.eszJ2B0a = message;
            this.aXYSYCVY = exc;
            this.eLbhX59K = obj;
        }
    }

    /* JADX INFO: renamed from: Oh.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0145RFQ3AA8 extends RFQ3AA8 {
        public final Object eszJ2B0a;

        public C0145RFQ3AA8(Object obj) {
            super(null);
            this.eszJ2B0a = obj;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C0145RFQ3AA8) && Intrinsics.areEqual(this.eszJ2B0a, ((C0145RFQ3AA8) obj).eszJ2B0a);
        }

        public final Object eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            Object obj = this.eszJ2B0a;
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        public String toString() {
            return "Success(body=" + this.eszJ2B0a + ")";
        }
    }

    public /* synthetic */ RFQ3AA8(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public RFQ3AA8() {
    }
}
