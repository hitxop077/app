package androidx.compose.ui.text.input;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import kotlin.text.Typography;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class I1KGSb0S implements B7egvu {
    public final char aXYSYCVY;

    public I1KGSb0S(char c10) {
        this.aXYSYCVY = c10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof I1KGSb0S) && this.aXYSYCVY == ((I1KGSb0S) obj).aXYSYCVY;
    }

    @Override // androidx.compose.ui.text.input.B7egvu
    public ZnYtB8l eszJ2B0a(androidx.compose.ui.text.LNd998w lNd998w) {
        return new ZnYtB8l(new androidx.compose.ui.text.LNd998w(StringsKt.repeat(String.valueOf(this.aXYSYCVY), lNd998w.qLLw0g().length()), null, null, 6, null), AfGFIA.eszJ2B0a.eszJ2B0a());
    }

    public int hashCode() {
        return Character.hashCode(this.aXYSYCVY);
    }

    public /* synthetic */ I1KGSb0S(char c10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? Typography.bullet : c10);
    }
}
