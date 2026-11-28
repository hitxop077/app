package androidx.compose.animation.core;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class IDClkQ0 {
    public final ItX6BnZf aXYSYCVY;
    public final int eLbhX59K;
    public final Gyx10a eszJ2B0a;

    public /* synthetic */ IDClkQ0(Gyx10a gyx10a, ItX6BnZf itX6BnZf, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(gyx10a, itX6BnZf, i10);
    }

    public final ItX6BnZf aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final Gyx10a eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IDClkQ0)) {
            return false;
        }
        IDClkQ0 iDClkQ0 = (IDClkQ0) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, iDClkQ0.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, iDClkQ0.aXYSYCVY) && AXWzg4r.eLbhX59K(this.eLbhX59K, iDClkQ0.eLbhX59K);
    }

    public final int eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        return (((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + AXWzg4r.zDWsfFRp(this.eLbhX59K);
    }

    public String toString() {
        return "VectorizedKeyframeSpecElementInfo(vectorValue=" + this.eszJ2B0a + ", easing=" + this.aXYSYCVY + ", arcMode=" + ((Object) AXWzg4r.ivfTYNl(this.eLbhX59K)) + ')';
    }

    public IDClkQ0(Gyx10a gyx10a, ItX6BnZf itX6BnZf, int i10) {
        this.eszJ2B0a = gyx10a;
        this.aXYSYCVY = itX6BnZf;
        this.eLbhX59K = i10;
    }
}
