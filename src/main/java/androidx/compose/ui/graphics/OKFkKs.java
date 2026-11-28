package androidx.compose.ui.graphics;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class OKFkKs {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends OKFkKs {
        public final fu36n3.HicDZW eszJ2B0a;

        public AAnYcst(fu36n3.HicDZW hicDZW) {
            super(null);
            this.eszJ2B0a = hicDZW;
        }

        public final fu36n3.HicDZW aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AAnYcst) && Intrinsics.areEqual(this.eszJ2B0a, ((AAnYcst) obj).eszJ2B0a);
        }

        @Override // androidx.compose.ui.graphics.OKFkKs
        public fu36n3.HicDZW eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends OKFkKs {
        public final FjpcyPCD eszJ2B0a;

        public MY3jR(FjpcyPCD fjpcyPCD) {
            super(null);
            this.eszJ2B0a = fjpcyPCD;
        }

        public final FjpcyPCD aXYSYCVY() {
            return this.eszJ2B0a;
        }

        @Override // androidx.compose.ui.graphics.OKFkKs
        public fu36n3.HicDZW eszJ2B0a() {
            return this.eszJ2B0a.getBounds();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends OKFkKs {
        public final FjpcyPCD aXYSYCVY;
        public final fu36n3.Lx1jI eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(fu36n3.Lx1jI lx1jI) {
            super(0 == true ? 1 : 0);
            FjpcyPCD fjpcyPCD = null;
            this.eszJ2B0a = lx1jI;
            if (!fu36n3.Bv3FS.dUI84(lx1jI)) {
                FjpcyPCD fjpcyPCDEszJ2B0a = VX4rr.eszJ2B0a();
                FjpcyPCD.qLLw0g(fjpcyPCDEszJ2B0a, lx1jI, null, 2, null);
                fjpcyPCD = fjpcyPCDEszJ2B0a;
            }
            this.aXYSYCVY = fjpcyPCD;
        }

        public final fu36n3.Lx1jI aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public final FjpcyPCD eLbhX59K() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RFQ3AA8) && Intrinsics.areEqual(this.eszJ2B0a, ((RFQ3AA8) obj).eszJ2B0a);
        }

        @Override // androidx.compose.ui.graphics.OKFkKs
        public fu36n3.HicDZW eszJ2B0a() {
            return fu36n3.Bv3FS.osx7Pl0E(this.eszJ2B0a);
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }
    }

    public /* synthetic */ OKFkKs(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract fu36n3.HicDZW eszJ2B0a();

    public OKFkKs() {
    }
}
