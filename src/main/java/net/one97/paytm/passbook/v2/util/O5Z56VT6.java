package net.one97.paytm.passbook.v2.util;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class O5Z56VT6 {
    public final float aXYSYCVY;
    public final float eszJ2B0a;

    public /* synthetic */ O5Z56VT6(float f10, float f11, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11);
    }

    public final float aXYSYCVY() {
        return fxz8mb.GU39Hcg.qLLw0g(this.eszJ2B0a + this.aXYSYCVY);
    }

    public final float eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O5Z56VT6)) {
            return false;
        }
        O5Z56VT6 o5z56vt6 = (O5Z56VT6) obj;
        return fxz8mb.GU39Hcg.uTIfLNK0(this.eszJ2B0a, o5z56vt6.eszJ2B0a) && fxz8mb.GU39Hcg.uTIfLNK0(this.aXYSYCVY, o5z56vt6.aXYSYCVY);
    }

    public final float eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return (fxz8mb.GU39Hcg.uYRSwDm(this.eszJ2B0a) * 31) + fxz8mb.GU39Hcg.uYRSwDm(this.aXYSYCVY);
    }

    public String toString() {
        return "TabPosition(left=" + fxz8mb.GU39Hcg.yxejkub(this.eszJ2B0a) + ", right=" + fxz8mb.GU39Hcg.yxejkub(aXYSYCVY()) + ", width=" + fxz8mb.GU39Hcg.yxejkub(this.aXYSYCVY) + ")";
    }

    public O5Z56VT6(float f10, float f11) {
        this.eszJ2B0a = f10;
        this.aXYSYCVY = f11;
    }
}
