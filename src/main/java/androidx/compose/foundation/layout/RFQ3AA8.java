package androidx.compose.foundation.layout;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class RFQ3AA8 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends RFQ3AA8 {
        public final androidx.compose.ui.layout.MY3jR eszJ2B0a;

        public MY3jR(androidx.compose.ui.layout.MY3jR mY3jR) {
            super(null);
            this.eszJ2B0a = mY3jR;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MY3jR) && Intrinsics.areEqual(this.eszJ2B0a, ((MY3jR) obj).eszJ2B0a);
        }

        @Override // androidx.compose.foundation.layout.RFQ3AA8
        public int eszJ2B0a(androidx.compose.ui.layout.CuakH3s9 cuakH3s9) {
            return cuakH3s9.cNOKsX(this.eszJ2B0a);
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "Value(alignmentLine=" + this.eszJ2B0a + ')';
        }
    }

    public /* synthetic */ RFQ3AA8(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract int eszJ2B0a(androidx.compose.ui.layout.CuakH3s9 cuakH3s9);

    public RFQ3AA8() {
    }
}
