package Wg;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public interface MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements MY3jR {
        public final String eszJ2B0a;

        public AAnYcst(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            this.eszJ2B0a = message;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AAnYcst) && Intrinsics.areEqual(this.eszJ2B0a, ((AAnYcst) obj).eszJ2B0a);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "ShowError(message=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements MY3jR {
        public final String eszJ2B0a;

        public LNd998w(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            this.eszJ2B0a = message;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof LNd998w) && Intrinsics.areEqual(this.eszJ2B0a, ((LNd998w) obj).eszJ2B0a);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "ShowSuccess(message=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: renamed from: Wg.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0220MY3jR implements MY3jR {
        public static final C0220MY3jR eszJ2B0a = new C0220MY3jR();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof C0220MY3jR);
        }

        public int hashCode() {
            return 223709334;
        }

        public String toString() {
            return "Finish";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements MY3jR {
        public final double eszJ2B0a;

        public RFQ3AA8(double d10) {
            this.eszJ2B0a = d10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RFQ3AA8) && Double.compare(this.eszJ2B0a, ((RFQ3AA8) obj).eszJ2B0a) == 0;
        }

        public final double eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return Double.hashCode(this.eszJ2B0a);
        }

        public String toString() {
            return "ShowSetupSuccess(amount=" + this.eszJ2B0a + ")";
        }
    }
}
