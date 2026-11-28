package androidx.paging;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class H8UuVVi {
    public final boolean eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends H8UuVVi {
        public static final AAnYcst aXYSYCVY = new AAnYcst();

        public AAnYcst() {
            super(false, null);
        }

        public boolean equals(Object obj) {
            return (obj instanceof AAnYcst) && eszJ2B0a() == ((AAnYcst) obj).eszJ2B0a();
        }

        public int hashCode() {
            return Boolean.hashCode(eszJ2B0a());
        }

        public String toString() {
            return "Loading(endOfPaginationReached=" + eszJ2B0a() + ')';
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends H8UuVVi {
        public final Throwable aXYSYCVY;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Throwable error) {
            super(false, null);
            Intrinsics.checkNotNullParameter(error, "error");
            this.aXYSYCVY = error;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return eszJ2B0a() == mY3jR.eszJ2B0a() && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY);
        }

        public int hashCode() {
            return Boolean.hashCode(eszJ2B0a()) + this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "Error(endOfPaginationReached=" + eszJ2B0a() + ", error=" + this.aXYSYCVY + ')';
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends H8UuVVi {
        public static final MY3jR aXYSYCVY = new MY3jR(null);
        public static final RFQ3AA8 eLbhX59K = new RFQ3AA8(true);
        public static final RFQ3AA8 zDWsfFRp = new RFQ3AA8(false);

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final RFQ3AA8 aXYSYCVY() {
                return RFQ3AA8.zDWsfFRp;
            }

            public final RFQ3AA8 eszJ2B0a() {
                return RFQ3AA8.eLbhX59K;
            }

            public MY3jR() {
            }
        }

        public RFQ3AA8(boolean z10) {
            super(z10, null);
        }

        public boolean equals(Object obj) {
            return (obj instanceof RFQ3AA8) && eszJ2B0a() == ((RFQ3AA8) obj).eszJ2B0a();
        }

        public int hashCode() {
            return Boolean.hashCode(eszJ2B0a());
        }

        public String toString() {
            return "NotLoading(endOfPaginationReached=" + eszJ2B0a() + ')';
        }
    }

    public /* synthetic */ H8UuVVi(boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10);
    }

    public final boolean eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public H8UuVVi(boolean z10) {
        this.eszJ2B0a = z10;
    }
}
