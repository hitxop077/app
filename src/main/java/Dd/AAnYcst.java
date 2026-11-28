package Dd;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AAnYcst {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public final String aXYSYCVY;
    public final RFQ3AA8 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AAnYcst aXYSYCVY(String reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new AAnYcst(RFQ3AA8.SKIP, reason);
        }

        public final AAnYcst eszJ2B0a(String reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new AAnYcst(RFQ3AA8.RESET, reason);
        }

        public MY3jR() {
        }
    }

    public AAnYcst(RFQ3AA8 type, String reason) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.eszJ2B0a = type;
        this.aXYSYCVY = reason;
    }

    public final RFQ3AA8 aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return this.eszJ2B0a == aAnYcst.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY);
    }

    public final String eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "AppResetDecision(type=" + this.eszJ2B0a + ", reason=" + this.aXYSYCVY + ")";
    }
}
