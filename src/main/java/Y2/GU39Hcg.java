package Y2;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class GU39Hcg {
    public final String aXYSYCVY;
    public final boolean eszJ2B0a;

    public GU39Hcg(boolean z10, String note) {
        Intrinsics.checkNotNullParameter(note, "note");
        this.eszJ2B0a = z10;
        this.aXYSYCVY = note;
    }

    public final boolean aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GU39Hcg)) {
            return false;
        }
        GU39Hcg gU39Hcg = (GU39Hcg) obj;
        return this.eszJ2B0a == gU39Hcg.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, gU39Hcg.aXYSYCVY);
    }

    public final String eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.eszJ2B0a) * 31) + this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "CollectIntentNoteData(show=" + this.eszJ2B0a + ", note=" + this.aXYSYCVY + ")";
    }

    public /* synthetic */ GU39Hcg(boolean z10, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? "" : str);
    }
}
