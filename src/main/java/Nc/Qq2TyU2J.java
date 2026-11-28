package Nc;

import android.graphics.drawable.Drawable;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class Qq2TyU2J {
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final int eszJ2B0a;
    public final View ivfTYNl;
    public final Drawable osx7Pl0E;
    public final int zDWsfFRp;

    public Qq2TyU2J(int i10, int i11, int i12, int i13, View rootView, Drawable drawable) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
        this.eLbhX59K = i12;
        this.zDWsfFRp = i13;
        this.ivfTYNl = rootView;
        this.osx7Pl0E = drawable;
    }

    public final int aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final int eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Qq2TyU2J)) {
            return false;
        }
        Qq2TyU2J qq2TyU2J = (Qq2TyU2J) obj;
        return this.eszJ2B0a == qq2TyU2J.eszJ2B0a && this.aXYSYCVY == qq2TyU2J.aXYSYCVY && this.eLbhX59K == qq2TyU2J.eLbhX59K && this.zDWsfFRp == qq2TyU2J.zDWsfFRp && Intrinsics.areEqual(this.ivfTYNl, qq2TyU2J.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, qq2TyU2J.osx7Pl0E);
    }

    public final int eszJ2B0a() {
        return this.zDWsfFRp;
    }

    public int hashCode() {
        int iHashCode = ((((((((Integer.hashCode(this.eszJ2B0a) * 31) + Integer.hashCode(this.aXYSYCVY)) * 31) + Integer.hashCode(this.eLbhX59K)) * 31) + Integer.hashCode(this.zDWsfFRp)) * 31) + this.ivfTYNl.hashCode()) * 31;
        Drawable drawable = this.osx7Pl0E;
        return iHashCode + (drawable == null ? 0 : drawable.hashCode());
    }

    public final Drawable ivfTYNl() {
        return this.osx7Pl0E;
    }

    public final View osx7Pl0E() {
        return this.ivfTYNl;
    }

    public String toString() {
        return "PaytmNudgeData(anchorX=" + this.eszJ2B0a + ", anchorY=" + this.aXYSYCVY + ", anchorWidth=" + this.eLbhX59K + ", anchorHeight=" + this.zDWsfFRp + ", rootView=" + this.ivfTYNl + ", highlightImageDrawable=" + this.osx7Pl0E + ")";
    }

    public final int zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
