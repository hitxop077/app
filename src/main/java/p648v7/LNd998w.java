package p648v7;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class LNd998w {
    public final String aXYSYCVY;
    public final boolean eLbhX59K;
    public final String eszJ2B0a;
    public final boolean ivfTYNl;
    public final String osx7Pl0E;
    public final boolean zDWsfFRp;

    public LNd998w(String verticalName, String imageUrl, boolean z10, boolean z11, boolean z12, String errorMessage) {
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        this.eszJ2B0a = verticalName;
        this.aXYSYCVY = imageUrl;
        this.eLbhX59K = z10;
        this.zDWsfFRp = z11;
        this.ivfTYNl = z12;
        this.osx7Pl0E = errorMessage;
    }

    public final boolean aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public final boolean eLbhX59K() {
        return this.ivfTYNl;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LNd998w)) {
            return false;
        }
        LNd998w lNd998w = (LNd998w) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, lNd998w.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, lNd998w.aXYSYCVY) && this.eLbhX59K == lNd998w.eLbhX59K && this.zDWsfFRp == lNd998w.zDWsfFRp && this.ivfTYNl == lNd998w.ivfTYNl && Intrinsics.areEqual(this.osx7Pl0E, lNd998w.osx7Pl0E);
    }

    public final boolean eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        return (((((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31) + Boolean.hashCode(this.zDWsfFRp)) * 31) + Boolean.hashCode(this.ivfTYNl)) * 31) + this.osx7Pl0E.hashCode();
    }

    public final String ivfTYNl() {
        return this.aXYSYCVY;
    }

    public final String osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return "GlideError(verticalName=" + this.eszJ2B0a + ", imageUrl=" + this.aXYSYCVY + ", asGif=" + this.eLbhX59K + ", downloadInBg=" + this.zDWsfFRp + ", enableImQuery=" + this.ivfTYNl + ", errorMessage=" + this.osx7Pl0E + ")";
    }

    public final String zDWsfFRp() {
        return this.osx7Pl0E;
    }
}
