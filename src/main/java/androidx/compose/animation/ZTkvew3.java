package androidx.compose.animation;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ZTkvew3 {
    public final androidx.compose.animation.core.EY5bX aXYSYCVY;
    public final Function1 eszJ2B0a;

    public ZTkvew3(Function1 function1, androidx.compose.animation.core.EY5bX eY5bX) {
        this.eszJ2B0a = function1;
        this.aXYSYCVY = eY5bX;
    }

    public final Function1 aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZTkvew3)) {
            return false;
        }
        ZTkvew3 zTkvew3 = (ZTkvew3) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, zTkvew3.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, zTkvew3.aXYSYCVY);
    }

    public final androidx.compose.animation.core.EY5bX eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "Slide(slideOffset=" + this.eszJ2B0a + ", animationSpec=" + this.aXYSYCVY + ')';
    }
}
