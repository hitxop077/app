package androidx.compose.runtime;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class DrXCNOo9 {
    public final Object aXYSYCVY;
    public final Object eszJ2B0a;

    public DrXCNOo9(Object obj, Object obj2) {
        this.eszJ2B0a = obj;
        this.aXYSYCVY = obj2;
    }

    public final Object aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final int eLbhX59K(Object obj) {
        if (obj instanceof Enum) {
            return ((Enum) obj).ordinal();
        }
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DrXCNOo9)) {
            return false;
        }
        DrXCNOo9 drXCNOo9 = (DrXCNOo9) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, drXCNOo9.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, drXCNOo9.aXYSYCVY);
    }

    public final Object eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return (eLbhX59K(this.eszJ2B0a) * 31) + eLbhX59K(this.aXYSYCVY);
    }

    public String toString() {
        return "JoinedKey(left=" + this.eszJ2B0a + ", right=" + this.aXYSYCVY + ')';
    }
}
