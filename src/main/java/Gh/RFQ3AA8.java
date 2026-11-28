package Gh;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class RFQ3AA8 implements net.one97.paytm.passbook.base.MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends RFQ3AA8 {
        public static final AAnYcst eszJ2B0a = new AAnYcst();

        public AAnYcst() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends RFQ3AA8 {
        public final p597th.AAnYcst eszJ2B0a;

        public LNd998w(p597th.AAnYcst aAnYcst) {
            super(null);
            this.eszJ2B0a = aAnYcst;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof LNd998w) && Intrinsics.areEqual(this.eszJ2B0a, ((LNd998w) obj).eszJ2B0a);
        }

        public final p597th.AAnYcst eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            p597th.AAnYcst aAnYcst = this.eszJ2B0a;
            if (aAnYcst == null) {
                return 0;
            }
            return aAnYcst.hashCode();
        }

        public String toString() {
            return "PaymentHistoryResponseState(response=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends RFQ3AA8 {
        public final Gh.MY3jR eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Gh.MY3jR errorType) {
            super(null);
            Intrinsics.checkNotNullParameter(errorType, "errorType");
            this.eszJ2B0a = errorType;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MY3jR) && Intrinsics.areEqual(this.eszJ2B0a, ((MY3jR) obj).eszJ2B0a);
        }

        public final Gh.MY3jR eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "ErrorState(errorType=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends RFQ3AA8 {
        public final boolean eszJ2B0a;

        public N1vNRFSd(boolean z10) {
            super(null);
            this.eszJ2B0a = z10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof N1vNRFSd) && this.eszJ2B0a == ((N1vNRFSd) obj).eszJ2B0a;
        }

        public final boolean eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return Boolean.hashCode(this.eszJ2B0a);
        }

        public String toString() {
            return "ShowMoreUIState(isShowMoreVisible=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: renamed from: Gh.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0063RFQ3AA8 extends RFQ3AA8 {
        public final List eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0063RFQ3AA8(List cachedData) {
            super(null);
            Intrinsics.checkNotNullParameter(cachedData, "cachedData");
            this.eszJ2B0a = cachedData;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C0063RFQ3AA8) && Intrinsics.areEqual(this.eszJ2B0a, ((C0063RFQ3AA8) obj).eszJ2B0a);
        }

        public final List eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "PaymentHistoryResponseCacheState(cachedData=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends RFQ3AA8 {
        public final boolean eszJ2B0a;

        public XbU7b(boolean z10) {
            super(null);
            this.eszJ2B0a = z10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof XbU7b) && this.eszJ2B0a == ((XbU7b) obj).eszJ2B0a;
        }

        public int hashCode() {
            return Boolean.hashCode(this.eszJ2B0a);
        }

        public String toString() {
            return "ShowNoDataUIState(noDataAvailable=" + this.eszJ2B0a + ")";
        }
    }

    public /* synthetic */ RFQ3AA8(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public RFQ3AA8() {
    }
}
