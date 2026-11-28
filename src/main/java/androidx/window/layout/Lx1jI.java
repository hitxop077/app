package androidx.window.layout;

import android.graphics.Rect;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Lx1jI {
    public final float aXYSYCVY;
    public final androidx.window.core.AAnYcst eszJ2B0a;

    public Lx1jI(androidx.window.core.AAnYcst _bounds, float f10) {
        Intrinsics.checkNotNullParameter(_bounds, "_bounds");
        this.eszJ2B0a = _bounds;
        this.aXYSYCVY = f10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(Lx1jI.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.window.layout.WindowMetrics");
        Lx1jI lx1jI = (Lx1jI) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, lx1jI.eszJ2B0a) && this.aXYSYCVY == lx1jI.aXYSYCVY;
    }

    public final Rect eszJ2B0a() {
        return this.eszJ2B0a.osx7Pl0E();
    }

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + Float.hashCode(this.aXYSYCVY);
    }

    public String toString() {
        return "WindowMetrics(_bounds=" + this.eszJ2B0a + ", density=" + this.aXYSYCVY + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Lx1jI(Rect bounds, float f10) {
        this(new androidx.window.core.AAnYcst(bounds), f10);
        Intrinsics.checkNotNullParameter(bounds, "bounds");
    }
}
