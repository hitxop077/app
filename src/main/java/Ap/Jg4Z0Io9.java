package Ap;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class Jg4Z0Io9 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Jg4Z0Io9 {
        public static final AAnYcst eszJ2B0a = new AAnYcst();

        public AAnYcst() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof AAnYcst);
        }

        public int hashCode() {
            return -565946209;
        }

        public String toString() {
            return "Hidden";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Jg4Z0Io9 {
        public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

        public RFQ3AA8() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof RFQ3AA8);
        }

        public int hashCode() {
            return 784406700;
        }

        public String toString() {
            return "Shimmer";
        }
    }

    public /* synthetic */ Jg4Z0Io9(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Jg4Z0Io9 {
        public final String aXYSYCVY;
        public final Item eszJ2B0a;

        public /* synthetic */ MY3jR(Item item, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(item, (i10 & 2) != 0 ? GMtmhHQ.rJCQt16(item) : str);
        }

        public final Item aXYSYCVY() {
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
            return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY);
        }

        public final String eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "Content(item=" + this.eszJ2B0a + ", contentKey=" + this.aXYSYCVY + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Item item, String contentKey) {
            super(null);
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(contentKey, "contentKey");
            this.eszJ2B0a = item;
            this.aXYSYCVY = contentKey;
        }
    }

    public Jg4Z0Io9() {
    }
}
