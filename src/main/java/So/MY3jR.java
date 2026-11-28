package So;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;
import p012a8.QSF.unxpZGuGQEiNMG;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class MY3jR {
    public final Drawable aXYSYCVY;
    public final int eszJ2B0a;

    public MY3jR(int i10, Drawable drawable) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = drawable;
    }

    public final Drawable aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return this.eszJ2B0a == mY3jR.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY);
    }

    public final int eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.eszJ2B0a) * 31;
        Drawable drawable = this.aXYSYCVY;
        return iHashCode + (drawable == null ? 0 : drawable.hashCode());
    }

    public String toString() {
        return unxpZGuGQEiNMG.uTJzOgwgOelT + this.eszJ2B0a + ", emptyViewPlaceHolderImage=" + this.aXYSYCVY + ")";
    }
}
