package androidx.window.core;

import android.graphics.Rect;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst {
    public static final MY3jR ivfTYNl = new MY3jR(null);
    public static final AAnYcst osx7Pl0E = new AAnYcst(0, 0, 0, 0);
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final int eszJ2B0a;
    public final int zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public AAnYcst(int i10, int i11, int i12, int i13) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
        this.eLbhX59K = i12;
        this.zDWsfFRp = i13;
        if (i10 > i12) {
            throw new IllegalArgumentException(("Left must be less than or equal to right, left: " + i10 + ", right: " + i12).toString());
        }
        if (i11 <= i13) {
            return;
        }
        throw new IllegalArgumentException(("top must be less than or equal to bottom, top: " + i11 + ", bottom: " + i13).toString());
    }

    public final int aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final int eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(AAnYcst.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.window.core.Bounds");
        AAnYcst aAnYcst = (AAnYcst) obj;
        return this.eszJ2B0a == aAnYcst.eszJ2B0a && this.aXYSYCVY == aAnYcst.aXYSYCVY && this.eLbhX59K == aAnYcst.eLbhX59K && this.zDWsfFRp == aAnYcst.zDWsfFRp;
    }

    public final int eszJ2B0a() {
        return this.zDWsfFRp - this.aXYSYCVY;
    }

    public int hashCode() {
        return (((((this.eszJ2B0a * 31) + this.aXYSYCVY) * 31) + this.eLbhX59K) * 31) + this.zDWsfFRp;
    }

    public final boolean ivfTYNl() {
        return eszJ2B0a() == 0 && zDWsfFRp() == 0;
    }

    public final Rect osx7Pl0E() {
        return new Rect(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp);
    }

    public String toString() {
        return AAnYcst.class.getSimpleName() + " { [" + this.eszJ2B0a + ',' + this.aXYSYCVY + ',' + this.eLbhX59K + ',' + this.zDWsfFRp + "] }";
    }

    public final int zDWsfFRp() {
        return this.eLbhX59K - this.eszJ2B0a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AAnYcst(Rect rect) {
        this(rect.left, rect.top, rect.right, rect.bottom);
        Intrinsics.checkNotNullParameter(rect, "rect");
    }
}
