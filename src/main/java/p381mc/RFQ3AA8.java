package p381mc;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class RFQ3AA8 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends RFQ3AA8 {
        public final String eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String reason) {
            super(null);
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.eszJ2B0a = reason;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AAnYcst) && Intrinsics.areEqual(this.eszJ2B0a, ((AAnYcst) obj).eszJ2B0a);
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "Error(reason=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends RFQ3AA8 {
        public static final MY3jR eszJ2B0a = new MY3jR();

        public MY3jR() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: mc.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1564RFQ3AA8 extends RFQ3AA8 {
        public static final C1564RFQ3AA8 eszJ2B0a = new C1564RFQ3AA8();

        public C1564RFQ3AA8() {
            super(null);
        }
    }

    public /* synthetic */ RFQ3AA8(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public RFQ3AA8() {
    }
}
