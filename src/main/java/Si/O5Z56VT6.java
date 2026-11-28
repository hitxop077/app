package Si;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class O5Z56VT6 {
    public final AAnYcst aXYSYCVY;
    public final String eszJ2B0a;

    public O5Z56VT6(String str, AAnYcst aAnYcst) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = aAnYcst;
    }

    public final AAnYcst aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O5Z56VT6)) {
            return false;
        }
        O5Z56VT6 o5z56vt6 = (O5Z56VT6) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, o5z56vt6.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, o5z56vt6.aXYSYCVY);
    }

    public final String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        String str = this.eszJ2B0a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        AAnYcst aAnYcst = this.aXYSYCVY;
        return iHashCode + (aAnYcst != null ? aAnYcst.hashCode() : 0);
    }

    public String toString() {
        return "RevokeConsentClientIdAndCallback(clientId=" + this.eszJ2B0a + ", merchantLogoutHelper=" + this.aXYSYCVY + ")";
    }

    public /* synthetic */ O5Z56VT6(String str, AAnYcst aAnYcst, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : aAnYcst);
    }
}
