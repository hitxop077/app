package p191g7;

import androidx.work.PGzD6265;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import p161f7.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AAnYcst {
    public final UUID aXYSYCVY;
    public final PGzD6265 eLbhX59K;
    public final MY3jR.EnumC1366MY3jR eszJ2B0a;

    public AAnYcst(MY3jR.EnumC1366MY3jR enqueueResult, UUID uid, PGzD6265 pGzD6265) {
        Intrinsics.checkNotNullParameter(enqueueResult, "enqueueResult");
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.eszJ2B0a = enqueueResult;
        this.aXYSYCVY = uid;
        this.eLbhX59K = pGzD6265;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return this.eszJ2B0a == aAnYcst.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K);
    }

    public final UUID eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        int iHashCode = ((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31;
        PGzD6265 pGzD6265 = this.eLbhX59K;
        return iHashCode + (pGzD6265 == null ? 0 : pGzD6265.hashCode());
    }

    public String toString() {
        return "TaskOperation(enqueueResult=" + this.eszJ2B0a + ", uid=" + this.aXYSYCVY + ", operation=" + this.eLbhX59K + ")";
    }
}
