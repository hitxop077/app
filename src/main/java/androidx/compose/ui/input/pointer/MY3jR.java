package androidx.compose.ui.input.pointer;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR implements Jg4Z0Io9 {
    public final int aXYSYCVY;

    public MY3jR(int i10) {
        this.aXYSYCVY = i10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(MY3jR.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.AndroidPointerIconType");
        return this.aXYSYCVY == ((MY3jR) obj).aXYSYCVY;
    }

    public final int eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return "AndroidPointerIcon(type=" + this.aXYSYCVY + ')';
    }
}
