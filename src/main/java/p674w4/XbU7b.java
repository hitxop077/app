package p674w4;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class XbU7b {
    public final W7Cnq5 aXYSYCVY;
    public final GU39Hcg eszJ2B0a;

    public XbU7b(GU39Hcg gU39Hcg, W7Cnq5 type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.eszJ2B0a = gU39Hcg;
        this.aXYSYCVY = type;
    }

    public final W7Cnq5 aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XbU7b)) {
            return false;
        }
        XbU7b xbU7b = (XbU7b) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, xbU7b.eszJ2B0a) && this.aXYSYCVY == xbU7b.aXYSYCVY;
    }

    public final GU39Hcg eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        GU39Hcg gU39Hcg = this.eszJ2B0a;
        return ((gU39Hcg == null ? 0 : gU39Hcg.hashCode()) * 31) + this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "ReminderSuggestionCardData(detail=" + this.eszJ2B0a + ", type=" + this.aXYSYCVY + ")";
    }

    public /* synthetic */ XbU7b(GU39Hcg gU39Hcg, W7Cnq5 w7Cnq5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : gU39Hcg, (i10 & 2) != 0 ? W7Cnq5.DATA_CARD : w7Cnq5);
    }
}
