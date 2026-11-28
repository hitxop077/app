package net.one97.paytm.phoenix.error;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class GU39Hcg {
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final int eszJ2B0a;
    public final String ivfTYNl;
    public final String osx7Pl0E;
    public final String zDWsfFRp;

    public GU39Hcg(int i10, int i11, int i12, String errorMessage, String debugToastMessage, String imageContentDescription) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(debugToastMessage, "debugToastMessage");
        Intrinsics.checkNotNullParameter(imageContentDescription, "imageContentDescription");
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
        this.eLbhX59K = i12;
        this.zDWsfFRp = errorMessage;
        this.ivfTYNl = debugToastMessage;
        this.osx7Pl0E = imageContentDescription;
    }

    public final int aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final String eLbhX59K() {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GU39Hcg)) {
            return false;
        }
        GU39Hcg gU39Hcg = (GU39Hcg) obj;
        return this.eszJ2B0a == gU39Hcg.eszJ2B0a && this.aXYSYCVY == gU39Hcg.aXYSYCVY && this.eLbhX59K == gU39Hcg.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, gU39Hcg.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, gU39Hcg.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, gU39Hcg.osx7Pl0E);
    }

    public final String eszJ2B0a() {
        return this.ivfTYNl;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.eszJ2B0a) * 31) + Integer.hashCode(this.aXYSYCVY)) * 31) + Integer.hashCode(this.eLbhX59K)) * 31) + this.zDWsfFRp.hashCode()) * 31) + this.ivfTYNl.hashCode()) * 31) + this.osx7Pl0E.hashCode();
    }

    public final int ivfTYNl() {
        return this.eszJ2B0a;
    }

    public final int osx7Pl0E() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return "PhoenixErrorModel(resId=" + this.eszJ2B0a + ", title=" + this.aXYSYCVY + ", description=" + this.eLbhX59K + ", errorMessage=" + this.zDWsfFRp + ", debugToastMessage=" + this.ivfTYNl + ", imageContentDescription=" + this.osx7Pl0E + ")";
    }

    public final String zDWsfFRp() {
        return this.osx7Pl0E;
    }

    public /* synthetic */ GU39Hcg(int i10, int i11, int i12, String str, String str2, String str3, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, i12, str, str2, (i13 & 32) != 0 ? "" : str3);
    }
}
