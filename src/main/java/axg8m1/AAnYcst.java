package axg8m1;

import kotlin.jvm.internal.Intrinsics;
import nuw20tz.Sk4GIh;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface AAnYcst {

    /* JADX INFO: renamed from: axg8m1.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0750AAnYcst implements AAnYcst {
        public static final C0750AAnYcst eszJ2B0a = new C0750AAnYcst();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements AAnYcst {
        public final j0ovot.AAnYcst aXYSYCVY;
        public final String eszJ2B0a;

        public LNd998w(String requiredUseCases, j0ovot.AAnYcst featureRequiring) {
            Intrinsics.checkNotNullParameter(requiredUseCases, "requiredUseCases");
            Intrinsics.checkNotNullParameter(featureRequiring, "featureRequiring");
            this.eszJ2B0a = requiredUseCases;
            this.aXYSYCVY = featureRequiring;
        }

        public final String aXYSYCVY() {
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
            return Intrinsics.areEqual(this.eszJ2B0a, lNd998w.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, lNd998w.aXYSYCVY);
        }

        public final j0ovot.AAnYcst eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "UseCaseMissing(requiredUseCases=" + this.eszJ2B0a + ", featureRequiring=" + this.aXYSYCVY + ')';
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements AAnYcst {
        public final knkelhif.AAnYcst eszJ2B0a;

        public MY3jR(knkelhif.AAnYcst resolvedFeatureGroup) {
            Intrinsics.checkNotNullParameter(resolvedFeatureGroup, "resolvedFeatureGroup");
            this.eszJ2B0a = resolvedFeatureGroup;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MY3jR) && Intrinsics.areEqual(this.eszJ2B0a, ((MY3jR) obj).eszJ2B0a);
        }

        public final knkelhif.AAnYcst eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "Supported(resolvedFeatureGroup=" + this.eszJ2B0a + ')';
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements AAnYcst {
        public final Sk4GIh eszJ2B0a;

        public RFQ3AA8(Sk4GIh unsupportedUseCase) {
            Intrinsics.checkNotNullParameter(unsupportedUseCase, "unsupportedUseCase");
            this.eszJ2B0a = unsupportedUseCase;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RFQ3AA8) && Intrinsics.areEqual(this.eszJ2B0a, ((RFQ3AA8) obj).eszJ2B0a);
        }

        public final Sk4GIh eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "UnsupportedUseCase(unsupportedUseCase=" + this.eszJ2B0a + ')';
        }
    }
}
