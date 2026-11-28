package androidx.compose.animation;

import androidx.compose.ui.graphics.GOAYge;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RNKsLmd {
    public final long aXYSYCVY;
    public final androidx.compose.animation.core.EY5bX eLbhX59K;
    public final float eszJ2B0a;

    public /* synthetic */ RNKsLmd(float f10, long j10, androidx.compose.animation.core.EY5bX eY5bX, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, j10, eY5bX);
    }

    public final float aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final long eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RNKsLmd)) {
            return false;
        }
        RNKsLmd rNKsLmd = (RNKsLmd) obj;
        return Float.compare(this.eszJ2B0a, rNKsLmd.eszJ2B0a) == 0 && GOAYge.ivfTYNl(this.aXYSYCVY, rNKsLmd.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, rNKsLmd.eLbhX59K);
    }

    public final androidx.compose.animation.core.EY5bX eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        return (((Float.hashCode(this.eszJ2B0a) * 31) + GOAYge.oZ7qYn(this.aXYSYCVY)) * 31) + this.eLbhX59K.hashCode();
    }

    public String toString() {
        return "Scale(scale=" + this.eszJ2B0a + ", transformOrigin=" + ((Object) GOAYge.rjljd6i(this.aXYSYCVY)) + ", animationSpec=" + this.eLbhX59K + ')';
    }

    public RNKsLmd(float f10, long j10, androidx.compose.animation.core.EY5bX eY5bX) {
        this.eszJ2B0a = f10;
        this.aXYSYCVY = j10;
        this.eLbhX59K = eY5bX;
    }
}
