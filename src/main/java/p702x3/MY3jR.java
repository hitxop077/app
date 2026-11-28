package p702x3;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public interface MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements MY3jR {
        public final Throwable eszJ2B0a;

        public AAnYcst(Throwable th2) {
            this.eszJ2B0a = th2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AAnYcst) && Intrinsics.areEqual(this.eszJ2B0a, ((AAnYcst) obj).eszJ2B0a);
        }

        public final Throwable eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            Throwable th2 = this.eszJ2B0a;
            if (th2 == null) {
                return 0;
            }
            return th2.hashCode();
        }

        public String toString() {
            return "ConnectionFailed(error=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: renamed from: x3.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2328MY3jR implements MY3jR {
        public final boolean eszJ2B0a;

        public C2328MY3jR(boolean z10) {
            this.eszJ2B0a = z10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C2328MY3jR) && this.eszJ2B0a == ((C2328MY3jR) obj).eszJ2B0a;
        }

        public final boolean eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return Boolean.hashCode(this.eszJ2B0a);
        }

        public String toString() {
            return "Connected(reconnect=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements MY3jR {
        public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof RFQ3AA8);
        }

        public int hashCode() {
            return -884293177;
        }

        public String toString() {
            return "Disconnected";
        }
    }
}
