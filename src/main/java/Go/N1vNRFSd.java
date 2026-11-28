package Go;

import android.graphics.drawable.Drawable;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class N1vNRFSd implements Serializable {
    private Object description;
    private Drawable icon;

    public N1vNRFSd(Drawable drawable, Object description) {
        Intrinsics.checkNotNullParameter(description, "description");
        this.icon = drawable;
        this.description = description;
    }

    public static /* synthetic */ N1vNRFSd copy$default(N1vNRFSd n1vNRFSd, Drawable drawable, Object obj, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            drawable = n1vNRFSd.icon;
        }
        if ((i10 & 2) != 0) {
            obj = n1vNRFSd.description;
        }
        return n1vNRFSd.copy(drawable, obj);
    }

    public final Drawable component1() {
        return this.icon;
    }

    public final Object component2() {
        return this.description;
    }

    public final N1vNRFSd copy(Drawable drawable, Object description) {
        Intrinsics.checkNotNullParameter(description, "description");
        return new N1vNRFSd(drawable, description);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N1vNRFSd)) {
            return false;
        }
        N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
        return Intrinsics.areEqual(this.icon, n1vNRFSd.icon) && Intrinsics.areEqual(this.description, n1vNRFSd.description);
    }

    public final Object getDescription() {
        return this.description;
    }

    public final Drawable getIcon() {
        return this.icon;
    }

    public int hashCode() {
        Drawable drawable = this.icon;
        return ((drawable == null ? 0 : drawable.hashCode()) * 31) + this.description.hashCode();
    }

    public final void setDescription(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<set-?>");
        this.description = obj;
    }

    public final void setIcon(Drawable drawable) {
        this.icon = drawable;
    }

    public String toString() {
        return "MandateViewDetailUiModel(icon=" + this.icon + ", description=" + this.description + ")";
    }
}
