package p291jf;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class VVpVRy {
    public final String aXYSYCVY;
    public final String eszJ2B0a;

    public VVpVRy(String tag, String type) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(type, "type");
        this.eszJ2B0a = tag;
        this.aXYSYCVY = type;
    }

    public final String aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VVpVRy)) {
            return false;
        }
        VVpVRy vVpVRy = (VVpVRy) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, vVpVRy.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, vVpVRy.aXYSYCVY);
    }

    public final String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "InstrumentTag(tag=" + this.eszJ2B0a + ", type=" + this.aXYSYCVY + ")";
    }
}
