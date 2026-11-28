package S1;

import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w {
    public final String eszJ2B0a;

    public LNd998w(String str) {
        this.eszJ2B0a = str;
    }

    public final boolean aXYSYCVY() {
        return eszJ2B0a() != W7Cnq5.SF;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LNd998w) && Intrinsics.areEqual(this.eszJ2B0a, ((LNd998w) obj).eszJ2B0a);
    }

    public final W7Cnq5 eszJ2B0a() {
        W7Cnq5.MY3jR mY3jR = W7Cnq5.Companion;
        String str = this.eszJ2B0a;
        if (str == null) {
            str = SDKConstants.UNKNOWN;
        }
        return mY3jR.eszJ2B0a(str);
    }

    public int hashCode() {
        String str = this.eszJ2B0a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return "Config(tracking_pixel=" + this.eszJ2B0a + ")";
    }
}
