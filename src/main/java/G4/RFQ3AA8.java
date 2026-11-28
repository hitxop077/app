package G4;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public interface RFQ3AA8 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements RFQ3AA8 {
        public static final AAnYcst eszJ2B0a = new AAnYcst();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof AAnYcst);
        }

        public int hashCode() {
            return -2062381500;
        }

        public String toString() {
            return "OnChangeDefaultBank";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements RFQ3AA8 {
        public final C4.MY3jR eszJ2B0a;

        public LNd998w(C4.MY3jR operation) {
            Intrinsics.checkNotNullParameter(operation, "operation");
            this.eszJ2B0a = operation;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof LNd998w) && Intrinsics.areEqual(this.eszJ2B0a, ((LNd998w) obj).eszJ2B0a);
        }

        public final C4.MY3jR eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "OnPerformBankOperation(operation=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements RFQ3AA8 {
        public final String eszJ2B0a;

        public MY3jR(String deepLink) {
            Intrinsics.checkNotNullParameter(deepLink, "deepLink");
            this.eszJ2B0a = deepLink;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MY3jR) && Intrinsics.areEqual(this.eszJ2B0a, ((MY3jR) obj).eszJ2B0a);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "OnAddQRToHomeCTAClicked(deepLink=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements RFQ3AA8 {
        public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof N1vNRFSd);
        }

        public int hashCode() {
            return 949026079;
        }

        public String toString() {
            return "OnRetry";
        }
    }

    /* JADX INFO: renamed from: G4.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0057RFQ3AA8 implements RFQ3AA8 {
        public static final C0057RFQ3AA8 eszJ2B0a = new C0057RFQ3AA8();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof C0057RFQ3AA8);
        }

        public int hashCode() {
            return 1083337134;
        }

        public String toString() {
            return "OnLinkBankAccount";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements RFQ3AA8 {
        public final boolean eszJ2B0a;

        public XbU7b(boolean z10) {
            this.eszJ2B0a = z10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof XbU7b) && this.eszJ2B0a == ((XbU7b) obj).eszJ2B0a;
        }

        public final boolean eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return Boolean.hashCode(this.eszJ2B0a);
        }

        public String toString() {
            return "OnShareScreenShot(isDarkMode=" + this.eszJ2B0a + ")";
        }
    }
}
