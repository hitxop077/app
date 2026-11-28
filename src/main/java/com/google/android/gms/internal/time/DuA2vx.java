package com.google.android.gms.internal.time;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class DuA2vx implements FOuNY {
    public final Object aXYSYCVY;
    public final FOuNY eszJ2B0a;

    public DuA2vx(FOuNY fOuNY, Object obj) {
        C5n1dZn.eszJ2B0a(fOuNY, "log site key");
        this.eszJ2B0a = fOuNY;
        C5n1dZn.eszJ2B0a(obj, "log site qualifier");
        this.aXYSYCVY = obj;
    }

    public static FOuNY eszJ2B0a(FOuNY fOuNY, Object obj) {
        return new DuA2vx(fOuNY, obj);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof DuA2vx)) {
            return false;
        }
        DuA2vx duA2vx = (DuA2vx) obj;
        return this.eszJ2B0a.equals(duA2vx.eszJ2B0a) && this.aXYSYCVY.equals(duA2vx.aXYSYCVY);
    }

    public final int hashCode() {
        Object obj = this.aXYSYCVY;
        return obj.hashCode() ^ this.eszJ2B0a.hashCode();
    }

    public final String toString() {
        Object obj = this.aXYSYCVY;
        return "SpecializedLogSiteKey{ delegate='" + this.eszJ2B0a.toString() + "', qualifier='" + obj.toString() + "' }";
    }
}
