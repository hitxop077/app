package p643v2;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final String ivfTYNl;
    public final String zDWsfFRp;

    public MY3jR(String id2, String name, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        this.eszJ2B0a = id2;
        this.aXYSYCVY = name;
        this.eLbhX59K = str;
        this.zDWsfFRp = str2;
        this.ivfTYNl = str3;
    }

    public final String aXYSYCVY() {
        return this.eszJ2B0a;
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
        return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, mY3jR.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, mY3jR.ivfTYNl);
    }

    public final String eszJ2B0a() {
        return this.ivfTYNl;
    }

    public int hashCode() {
        int iHashCode = ((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31;
        String str = this.eLbhX59K;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.zDWsfFRp;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.ivfTYNl;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String ivfTYNl() {
        return this.zDWsfFRp;
    }

    public String toString() {
        return "MPCContact(id=" + this.eszJ2B0a + ", name=" + this.aXYSYCVY + ", phoneNumber=" + this.eLbhX59K + ", profileImageUri=" + this.zDWsfFRp + ", featureJson=" + this.ivfTYNl + ")";
    }

    public final String zDWsfFRp() {
        return this.eLbhX59K;
    }
}
