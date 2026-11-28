package p772zg;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AAnYcst {

    /* JADX INFO: renamed from: zg.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2400AAnYcst extends AAnYcst {
        public static final C2400AAnYcst eszJ2B0a = new C2400AAnYcst();

        public C2400AAnYcst() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends AAnYcst {
        public static final LNd998w eszJ2B0a = new LNd998w();

        public LNd998w() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends AAnYcst {
        public final CharSequence aXYSYCVY;
        public final boolean eLbhX59K;
        public final int eszJ2B0a;
        public final boolean zDWsfFRp;

        public /* synthetic */ MY3jR(int i10, CharSequence charSequence, boolean z10, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(i10, charSequence, (i11 & 4) != 0 ? false : z10, (i11 & 8) != 0 ? false : z11);
        }

        public final CharSequence aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final boolean eLbhX59K() {
            return this.zDWsfFRp;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return this.eszJ2B0a == mY3jR.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && this.eLbhX59K == mY3jR.eLbhX59K && this.zDWsfFRp == mY3jR.zDWsfFRp;
        }

        public final int eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.eszJ2B0a) * 31) + this.aXYSYCVY.hashCode()) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31) + Boolean.hashCode(this.zDWsfFRp);
        }

        public String toString() {
            int i10 = this.eszJ2B0a;
            CharSequence charSequence = this.aXYSYCVY;
            return "Error(code=" + i10 + ", message=" + ((Object) charSequence) + ", isLockout=" + this.eLbhX59K + ", needsEnrollment=" + this.zDWsfFRp + ")";
        }

        public final boolean zDWsfFRp() {
            return this.eLbhX59K;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(int i10, CharSequence message, boolean z10, boolean z11) {
            super(null);
            Intrinsics.checkNotNullParameter(message, "message");
            this.eszJ2B0a = i10;
            this.aXYSYCVY = message;
            this.eLbhX59K = z10;
            this.zDWsfFRp = z11;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends AAnYcst {
        public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

        public RFQ3AA8() {
            super(null);
        }
    }

    public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AAnYcst() {
    }
}
