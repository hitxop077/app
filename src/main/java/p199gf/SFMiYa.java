package p199gf;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class SFMiYa {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SFMiYa {
        public final int aXYSYCVY;
        public final String eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String newText, int i10) {
            super(null);
            Intrinsics.checkNotNullParameter(newText, "newText");
            this.eszJ2B0a = newText;
            this.aXYSYCVY = i10;
        }

        public final int aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && this.aXYSYCVY == aAnYcst.aXYSYCVY;
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return (this.eszJ2B0a.hashCode() * 31) + Integer.hashCode(this.aXYSYCVY);
        }

        public String toString() {
            return "DecimalInput(newText=" + this.eszJ2B0a + ", cursorPosition=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SFMiYa {
        public final boolean aXYSYCVY;
        public final double eszJ2B0a;

        public LNd998w(double d10, boolean z10) {
            super(null);
            this.eszJ2B0a = d10;
            this.aXYSYCVY = z10;
        }

        public final double aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LNd998w)) {
                return false;
            }
            LNd998w lNd998w = (LNd998w) obj;
            return Double.compare(this.eszJ2B0a, lNd998w.eszJ2B0a) == 0 && this.aXYSYCVY == lNd998w.aXYSYCVY;
        }

        public final boolean eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return (Double.hashCode(this.eszJ2B0a) * 31) + Boolean.hashCode(this.aXYSYCVY);
        }

        public String toString() {
            return "PlusInput(valueToAdd=" + this.eszJ2B0a + ", showCalculatorDisplay=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SFMiYa {
        public final int aXYSYCVY;
        public final boolean eLbhX59K;
        public final String eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String newText, int i10, boolean z10) {
            super(null);
            Intrinsics.checkNotNullParameter(newText, "newText");
            this.eszJ2B0a = newText;
            this.aXYSYCVY = i10;
            this.eLbhX59K = z10;
        }

        public final boolean aXYSYCVY() {
            return this.eLbhX59K;
        }

        public final String eLbhX59K() {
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
            return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && this.aXYSYCVY == mY3jR.aXYSYCVY && this.eLbhX59K == mY3jR.eLbhX59K;
        }

        public final int eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return (((this.eszJ2B0a.hashCode() * 31) + Integer.hashCode(this.aXYSYCVY)) * 31) + Boolean.hashCode(this.eLbhX59K);
        }

        public String toString() {
            return "BackspaceInput(newText=" + this.eszJ2B0a + ", cursorPosition=" + this.aXYSYCVY + ", hideCalculatorVisibility=" + this.eLbhX59K + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SFMiYa {
        public final String eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(String key) {
            super(null);
            Intrinsics.checkNotNullParameter(key, "key");
            this.eszJ2B0a = key;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof N1vNRFSd) && Intrinsics.areEqual(this.eszJ2B0a, ((N1vNRFSd) obj).eszJ2B0a);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "ValidationFailed(key=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SFMiYa {
        public final int aXYSYCVY;
        public final String eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(String newText, int i10) {
            super(null);
            Intrinsics.checkNotNullParameter(newText, "newText");
            this.eszJ2B0a = newText;
            this.aXYSYCVY = i10;
        }

        public final String aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RFQ3AA8)) {
                return false;
            }
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, rfq3aa8.eszJ2B0a) && this.aXYSYCVY == rfq3aa8.aXYSYCVY;
        }

        public final int eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return (this.eszJ2B0a.hashCode() * 31) + Integer.hashCode(this.aXYSYCVY);
        }

        public String toString() {
            return "NumberInput(newText=" + this.eszJ2B0a + ", cursorPosition=" + this.aXYSYCVY + ")";
        }
    }

    public /* synthetic */ SFMiYa(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public SFMiYa() {
    }
}
