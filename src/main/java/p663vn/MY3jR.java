package p663vn;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final String ivfTYNl;
    public final String zDWsfFRp;

    public MY3jR(String title, String description, String str, String str2, String pushId) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(pushId, "pushId");
        this.eszJ2B0a = title;
        this.aXYSYCVY = description;
        this.eLbhX59K = str;
        this.zDWsfFRp = str2;
        this.ivfTYNl = pushId;
    }

    public final String aXYSYCVY() {
        return this.aXYSYCVY;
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
        return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, mY3jR.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, mY3jR.ivfTYNl);
    }

    public final String eszJ2B0a() {
        return this.zDWsfFRp;
    }

    public int hashCode() {
        int iHashCode = ((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31;
        String str = this.eLbhX59K;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.zDWsfFRp;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.ivfTYNl.hashCode();
    }

    public final String ivfTYNl() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return "Notification(title=" + this.eszJ2B0a + ", description=" + this.aXYSYCVY + ", imageUrl=" + this.eLbhX59K + ", deeplink=" + this.zDWsfFRp + ", pushId=" + this.ivfTYNl + ")";
    }

    public final String zDWsfFRp() {
        return this.ivfTYNl;
    }
}
