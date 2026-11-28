package So;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class XbU7b {
    public final String aXYSYCVY;
    public final Drawable eszJ2B0a;

    public XbU7b(Drawable drawable, String description) {
        Intrinsics.checkNotNullParameter(description, "description");
        this.eszJ2B0a = drawable;
        this.aXYSYCVY = description;
    }

    public final Drawable aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XbU7b)) {
            return false;
        }
        XbU7b xbU7b = (XbU7b) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, xbU7b.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, xbU7b.aXYSYCVY);
    }

    public final String eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        Drawable drawable = this.eszJ2B0a;
        return ((drawable == null ? 0 : drawable.hashCode()) * 31) + this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "KnowMoreItemModel(icon=" + this.eszJ2B0a + ", description=" + this.aXYSYCVY + ")";
    }
}
