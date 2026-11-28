package Z9;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class VAi7Yi {
    public String aXYSYCVY;
    public DVE5E eszJ2B0a;

    public VAi7Yi() {
        DVE5E status = DVE5E.UNKNOWN;
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter("native_bridge", "checkId");
        Intrinsics.checkNotNullParameter("", "evidence");
        this.eszJ2B0a = status;
        this.aXYSYCVY = "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VAi7Yi)) {
            return false;
        }
        VAi7Yi vAi7Yi = (VAi7Yi) obj;
        return this.eszJ2B0a == vAi7Yi.eszJ2B0a && Intrinsics.areEqual("native_bridge", "native_bridge") && Intrinsics.areEqual(this.aXYSYCVY, vAi7Yi.aXYSYCVY);
    }

    public final int hashCode() {
        return this.aXYSYCVY.hashCode() + (((this.eszJ2B0a.hashCode() * 31) - 1293854543) * 31);
    }

    public final String toString() {
        return "Rp7Res(status=" + this.eszJ2B0a + ", checkId=native_bridge, evidence=" + this.aXYSYCVY + ")";
    }
}
