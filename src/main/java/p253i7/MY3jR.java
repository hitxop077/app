package p253i7;

import com.google.firebase.remoteconfig.ktx.rt.DxFIWmn;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class MY3jR {
    public final String aXYSYCVY;
    public final int eLbhX59K;
    public final String eszJ2B0a;
    public String ivfTYNl;
    public String osx7Pl0E;
    public final String zDWsfFRp;

    public MY3jR(String workUniqueName, String verticalId, int i10, String workPolicy) {
        Intrinsics.checkNotNullParameter(workUniqueName, "workUniqueName");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(workPolicy, "workPolicy");
        this.eszJ2B0a = workUniqueName;
        this.aXYSYCVY = verticalId;
        this.eLbhX59K = i10;
        this.zDWsfFRp = workPolicy;
    }

    public final String aXYSYCVY() {
        String str = this.osx7Pl0E;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("eventName");
        return null;
    }

    public final void dUI84(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ivfTYNl = str;
    }

    public final String eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && this.eLbhX59K == mY3jR.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, mY3jR.zDWsfFRp);
    }

    public final String eszJ2B0a() {
        String str = this.ivfTYNl;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException(VI3TfJlk.CONSTRAINTS);
        return null;
    }

    public int hashCode() {
        return (((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + Integer.hashCode(this.eLbhX59K)) * 31) + this.zDWsfFRp.hashCode();
    }

    public final String ivfTYNl() {
        return this.eszJ2B0a;
    }

    public final void oZ7qYn(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.osx7Pl0E = str;
    }

    public final int osx7Pl0E() {
        return this.eLbhX59K;
    }

    public final String zDWsfFRp() {
        return this.zDWsfFRp;
    }

    public String toString() {
        return "TaskEnqueueMetrics(workUniqueName=" + this.eszJ2B0a + ", verticalId=" + this.aXYSYCVY + DxFIWmn.VtXmQLz + this.eLbhX59K + ", workPolicy=" + this.zDWsfFRp + ")";
    }
}
