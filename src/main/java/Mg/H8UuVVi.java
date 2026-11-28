package Mg;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public interface H8UuVVi {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements H8UuVVi {
        public static final AAnYcst eszJ2B0a = new AAnYcst();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof AAnYcst);
        }

        public int hashCode() {
            return 765557642;
        }

        public String toString() {
            return "Loading";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements H8UuVVi {
        public final Integer aXYSYCVY;
        public final boolean eszJ2B0a;

        public MY3jR(boolean z10, Integer num) {
            this.eszJ2B0a = z10;
            this.aXYSYCVY = num;
        }

        public static /* synthetic */ MY3jR aXYSYCVY(MY3jR mY3jR, boolean z10, Integer num, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = mY3jR.eszJ2B0a;
            }
            if ((i10 & 2) != 0) {
                num = mY3jR.aXYSYCVY;
            }
            return mY3jR.eszJ2B0a(z10, num);
        }

        public final Integer eLbhX59K() {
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
            return this.eszJ2B0a == mY3jR.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY);
        }

        public final MY3jR eszJ2B0a(boolean z10, Integer num) {
            return new MY3jR(z10, num);
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.eszJ2B0a) * 31;
            Integer num = this.aXYSYCVY;
            return iHashCode + (num == null ? 0 : num.hashCode());
        }

        public String toString() {
            return "Error(refreshEnabled=" + this.eszJ2B0a + ", errorMsg=" + this.aXYSYCVY + ")";
        }

        public final boolean zDWsfFRp() {
            return this.eszJ2B0a;
        }

        public /* synthetic */ MY3jR(boolean z10, Integer num, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(z10, (i10 & 2) != 0 ? null : num);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements H8UuVVi {
        public final XR9Xco eszJ2B0a;

        public RFQ3AA8(XR9Xco data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.eszJ2B0a = data;
        }

        public static /* synthetic */ RFQ3AA8 aXYSYCVY(RFQ3AA8 rfq3aa8, XR9Xco xR9Xco, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                xR9Xco = rfq3aa8.eszJ2B0a;
            }
            return rfq3aa8.eszJ2B0a(xR9Xco);
        }

        public final XR9Xco eLbhX59K() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RFQ3AA8) && Intrinsics.areEqual(this.eszJ2B0a, ((RFQ3AA8) obj).eszJ2B0a);
        }

        public final RFQ3AA8 eszJ2B0a(XR9Xco data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return new RFQ3AA8(data);
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "Summary(data=" + this.eszJ2B0a + ")";
        }
    }
}
