package weea2;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class VVpVRy {
    public final int aXYSYCVY;
    public final String eszJ2B0a;

    public VVpVRy(String workSpecId, int i10) {
        Intrinsics.checkNotNullParameter(workSpecId, "workSpecId");
        this.eszJ2B0a = workSpecId;
        this.aXYSYCVY = i10;
    }

    public final String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VVpVRy)) {
            return false;
        }
        VVpVRy vVpVRy = (VVpVRy) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, vVpVRy.eszJ2B0a) && this.aXYSYCVY == vVpVRy.aXYSYCVY;
    }

    public final int eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + Integer.hashCode(this.aXYSYCVY);
    }

    public String toString() {
        return "WorkGenerationalId(workSpecId=" + this.eszJ2B0a + ", generation=" + this.aXYSYCVY + ')';
    }
}
