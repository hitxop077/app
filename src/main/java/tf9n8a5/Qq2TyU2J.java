package tf9n8a5;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Qq2TyU2J extends EmRtIy {
    public final String aXYSYCVY;
    public final String eszJ2B0a;

    public Qq2TyU2J(String oldSSID, String newSSID) {
        Intrinsics.checkNotNullParameter(oldSSID, "oldSSID");
        Intrinsics.checkNotNullParameter(newSSID, "newSSID");
        this.eszJ2B0a = oldSSID;
        this.aXYSYCVY = newSSID;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Qq2TyU2J)) {
            return false;
        }
        Qq2TyU2J qq2TyU2J = (Qq2TyU2J) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, qq2TyU2J.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, qq2TyU2J.aXYSYCVY);
    }

    public final int hashCode() {
        return this.aXYSYCVY.hashCode() + (this.eszJ2B0a.hashCode() * 31);
    }

    public final String toString() {
        return "WIFI_TO_WIFI(oldSSID=" + this.eszJ2B0a + ", newSSID=" + this.aXYSYCVY + ")";
    }
}
