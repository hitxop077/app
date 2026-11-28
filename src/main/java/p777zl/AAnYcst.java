package p777zl;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AAnYcst {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final int eszJ2B0a;
    public final int zDWsfFRp;

    public AAnYcst(int i10, String title, String description, int i11) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        this.eszJ2B0a = i10;
        this.aXYSYCVY = title;
        this.eLbhX59K = description;
        this.zDWsfFRp = i11;
    }

    public final int aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public final int eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return this.eszJ2B0a == aAnYcst.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K) && this.zDWsfFRp == aAnYcst.zDWsfFRp;
    }

    public final String eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.eszJ2B0a) * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + Integer.hashCode(this.zDWsfFRp);
    }

    public String toString() {
        return "AutomaticOptionListItemModel(id=" + this.eszJ2B0a + ", title=" + this.aXYSYCVY + ", description=" + this.eLbhX59K + ", iconId=" + this.zDWsfFRp + ")";
    }

    public final String zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
