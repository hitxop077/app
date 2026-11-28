package N5;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst {
    public final MY3jR aXYSYCVY;
    public final boolean eszJ2B0a;

    public AAnYcst(boolean z10, MY3jR mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.eszJ2B0a = z10;
        this.aXYSYCVY = mode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return this.eszJ2B0a == aAnYcst.eszJ2B0a && this.aXYSYCVY == aAnYcst.aXYSYCVY;
    }

    public final int hashCode() {
        return this.aXYSYCVY.hashCode() + (Boolean.hashCode(this.eszJ2B0a) * 31);
    }

    public final String toString() {
        return "Status(isActive=" + this.eszJ2B0a + ", mode=" + this.aXYSYCVY + ")";
    }
}
