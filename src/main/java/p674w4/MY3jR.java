package p674w4;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final String zDWsfFRp;

    public MY3jR(String str, String str2, String initials) {
        Intrinsics.checkNotNullParameter(initials, "initials");
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
        this.eLbhX59K = initials;
        this.zDWsfFRp = str == null ? str2 : str;
    }

    public final String aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public final String eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K);
    }

    public final String eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        String str = this.eszJ2B0a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.aXYSYCVY;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.eLbhX59K.hashCode();
    }

    public String toString() {
        return "AvatarData(avatarUri=" + this.eszJ2B0a + ", avatarUrl=" + this.aXYSYCVY + ", initials=" + this.eLbhX59K + ")";
    }

    public /* synthetic */ MY3jR(String str, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? "" : str3);
    }
}
