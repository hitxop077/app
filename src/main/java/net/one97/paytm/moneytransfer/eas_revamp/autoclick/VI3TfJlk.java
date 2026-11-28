package net.one97.paytm.moneytransfer.eas_revamp.autoclick;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public interface VI3TfJlk {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements VI3TfJlk {
        public static final AAnYcst eszJ2B0a = new AAnYcst();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof AAnYcst);
        }

        public int hashCode() {
            return -1897805562;
        }

        public String toString() {
            return "Inactive";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements VI3TfJlk {
        public final boolean aXYSYCVY;
        public final float eszJ2B0a;

        public MY3jR(float f10, boolean z10) {
            this.eszJ2B0a = f10;
            this.aXYSYCVY = z10;
        }

        public final boolean aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Float.compare(this.eszJ2B0a, mY3jR.eszJ2B0a) == 0 && this.aXYSYCVY == mY3jR.aXYSYCVY;
        }

        public final float eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return (Float.hashCode(this.eszJ2B0a) * 31) + Boolean.hashCode(this.aXYSYCVY);
        }

        public String toString() {
            return "Counting(progress=" + this.eszJ2B0a + ", showFingerprint=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements VI3TfJlk {
        public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof RFQ3AA8);
        }

        public int hashCode() {
            return -331175342;
        }

        public String toString() {
            return "Waiting";
        }
    }
}
