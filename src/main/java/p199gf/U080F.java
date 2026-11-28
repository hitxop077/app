package p199gf;

import Z1.RXa.UMYqOM;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentInstrumentItem;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class U080F {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends U080F {
        public static final AAnYcst eszJ2B0a = new AAnYcst();

        public AAnYcst() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends U080F {
        public static final GU39Hcg eszJ2B0a = new GU39Hcg();

        public GU39Hcg() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends U080F {
        public final PaymentInstrumentItem eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(PaymentInstrumentItem instrumentItem) {
            super(null);
            Intrinsics.checkNotNullParameter(instrumentItem, "instrumentItem");
            this.eszJ2B0a = instrumentItem;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof LNd998w) && Intrinsics.areEqual(this.eszJ2B0a, ((LNd998w) obj).eszJ2B0a);
        }

        public final PaymentInstrumentItem eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "LiteBalFlow(instrumentItem=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends U080F {
        public static final MY3jR eszJ2B0a = new MY3jR();

        public MY3jR() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends U080F {
        public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();

        public N1vNRFSd() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends U080F {
        public final String eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(String reason) {
            super(null);
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.eszJ2B0a = reason;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RFQ3AA8) && Intrinsics.areEqual(this.eszJ2B0a, ((RFQ3AA8) obj).eszJ2B0a);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "Invalid(reason=" + this.eszJ2B0a + UMYqOM.JnjxIshOdhg;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends U080F {
        public static final W7Cnq5 eszJ2B0a = new W7Cnq5();

        public W7Cnq5() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends U080F {
        public final String eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(String accRefId) {
            super(null);
            Intrinsics.checkNotNullParameter(accRefId, "accRefId");
            this.eszJ2B0a = accRefId;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof XbU7b) && Intrinsics.areEqual(this.eszJ2B0a, ((XbU7b) obj).eszJ2B0a);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "SetPin(accRefId=" + this.eszJ2B0a + ")";
        }
    }

    public /* synthetic */ U080F(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public U080F() {
    }
}
