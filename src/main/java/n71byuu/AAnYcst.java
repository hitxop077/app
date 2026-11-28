package n71byuu;

import android.graphics.Rect;
import android.util.Size;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst {
    public final Size aXYSYCVY;
    public final Size eLbhX59K;
    public final Rect eszJ2B0a;

    public AAnYcst(Rect cropRectBeforeScaling, Size childSizeToScale, Size originalSelectedChildSize) {
        Intrinsics.checkNotNullParameter(cropRectBeforeScaling, "cropRectBeforeScaling");
        Intrinsics.checkNotNullParameter(childSizeToScale, "childSizeToScale");
        Intrinsics.checkNotNullParameter(originalSelectedChildSize, "originalSelectedChildSize");
        this.eszJ2B0a = cropRectBeforeScaling;
        this.aXYSYCVY = childSizeToScale;
        this.eLbhX59K = originalSelectedChildSize;
    }

    public final Rect aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final Size eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K);
    }

    public final Size eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode();
    }

    public String toString() {
        return "PreferredChildSize(cropRectBeforeScaling=" + this.eszJ2B0a + ", childSizeToScale=" + this.aXYSYCVY + ", originalSelectedChildSize=" + this.eLbhX59K + ')';
    }
}
