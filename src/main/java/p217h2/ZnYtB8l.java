package p217h2;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class ZnYtB8l {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final String zDWsfFRp;

    public ZnYtB8l(String sbId, String name, String str, String initials) {
        Intrinsics.checkNotNullParameter(sbId, "sbId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(initials, "initials");
        this.eszJ2B0a = sbId;
        this.aXYSYCVY = name;
        this.eLbhX59K = str;
        this.zDWsfFRp = initials;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZnYtB8l)) {
            return false;
        }
        ZnYtB8l znYtB8l = (ZnYtB8l) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, znYtB8l.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, znYtB8l.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, znYtB8l.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, znYtB8l.zDWsfFRp);
    }

    public int hashCode() {
        int iHashCode = ((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31;
        String str = this.eLbhX59K;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.zDWsfFRp.hashCode();
    }

    public String toString() {
        return "TaggingUser(sbId=" + this.eszJ2B0a + ", name=" + this.aXYSYCVY + ", avatarUrl=" + this.eLbhX59K + ", initials=" + this.zDWsfFRp + ")";
    }
}
