package androidx.compose.material;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class CuakH3s9 {
    public final androidx.compose.material.ripple.W7Cnq5 aXYSYCVY;
    public final long eszJ2B0a;

    public /* synthetic */ CuakH3s9(long j10, androidx.compose.material.ripple.W7Cnq5 w7Cnq5, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, w7Cnq5);
    }

    public final androidx.compose.material.ripple.W7Cnq5 aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CuakH3s9)) {
            return false;
        }
        CuakH3s9 cuakH3s9 = (CuakH3s9) obj;
        return androidx.compose.ui.graphics.ANa7XE.yxejkub(this.eszJ2B0a, cuakH3s9.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, cuakH3s9.aXYSYCVY);
    }

    public final long eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        int iN84TFkA9 = androidx.compose.ui.graphics.ANa7XE.n84TFkA9(this.eszJ2B0a) * 31;
        androidx.compose.material.ripple.W7Cnq5 w7Cnq5 = this.aXYSYCVY;
        return iN84TFkA9 + (w7Cnq5 != null ? w7Cnq5.hashCode() : 0);
    }

    public String toString() {
        return "RippleConfiguration(color=" + ((Object) androidx.compose.ui.graphics.ANa7XE.bsO5Vo(this.eszJ2B0a)) + ", rippleAlpha=" + this.aXYSYCVY + ')';
    }

    public CuakH3s9(long j10, androidx.compose.material.ripple.W7Cnq5 w7Cnq5) {
        this.eszJ2B0a = j10;
        this.aXYSYCVY = w7Cnq5;
    }

    public /* synthetic */ CuakH3s9(long j10, androidx.compose.material.ripple.W7Cnq5 w7Cnq5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.osx7Pl0E() : j10, (i10 & 2) != 0 ? null : w7Cnq5, null);
    }
}
