package p597th;

import com.paytm.network.model.NetworkCustomError;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class MY3jR {
    public Object aXYSYCVY;
    public NetworkCustomError eLbhX59K;
    public int eszJ2B0a;

    public MY3jR(int i10, Object obj, NetworkCustomError networkCustomError) {
        Intrinsics.checkNotNullParameter(networkCustomError, "networkCustomError");
        this.eszJ2B0a = i10;
        this.aXYSYCVY = obj;
        this.eLbhX59K = networkCustomError;
    }

    public final NetworkCustomError aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final int eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return this.eszJ2B0a == mY3jR.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K);
    }

    public final Object eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.eszJ2B0a) * 31;
        Object obj = this.aXYSYCVY;
        return ((iHashCode + (obj == null ? 0 : obj.hashCode())) * 31) + this.eLbhX59K.hashCode();
    }

    public String toString() {
        return "Error(statusCode=" + this.eszJ2B0a + ", ijrPaytmDataModel=" + this.aXYSYCVY + ", networkCustomError=" + this.eLbhX59K + ")";
    }
}
