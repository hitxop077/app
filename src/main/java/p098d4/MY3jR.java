package p098d4;

import com.paytmbank.walletnew.provider.AddMoneyDeepLinkConstant;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR {
    public final String aXYSYCVY;
    public final String eszJ2B0a;

    public MY3jR(String toBankPageUrl, String toUpiPageUrl) {
        Intrinsics.checkNotNullParameter(toBankPageUrl, "toBankPageUrl");
        Intrinsics.checkNotNullParameter(toUpiPageUrl, "toUpiPageUrl");
        this.eszJ2B0a = toBankPageUrl;
        this.aXYSYCVY = toUpiPageUrl;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY);
    }

    public final String eszJ2B0a(String str) {
        if (Intrinsics.areEqual(str, AddMoneyDeepLinkConstant.DESTINATION_TO_BANK)) {
            return this.eszJ2B0a;
        }
        return Intrinsics.areEqual(str, "toUpi") ? this.aXYSYCVY : this.eszJ2B0a;
    }

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "MTEVariant(toBankPageUrl=" + this.eszJ2B0a + ", toUpiPageUrl=" + this.aXYSYCVY + ")";
    }
}
