package p554s4;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class LNd998w {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final String zDWsfFRp;

    public LNd998w(String str, String contactName, String str2, String contactNumber) {
        Intrinsics.checkNotNullParameter(contactName, "contactName");
        Intrinsics.checkNotNullParameter(contactNumber, "contactNumber");
        this.eszJ2B0a = str;
        this.aXYSYCVY = contactName;
        this.eLbhX59K = str2;
        this.zDWsfFRp = contactNumber;
    }

    public final String aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public final String eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LNd998w)) {
            return false;
        }
        LNd998w lNd998w = (LNd998w) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, lNd998w.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, lNd998w.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, lNd998w.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, lNd998w.zDWsfFRp);
    }

    public final String eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        String str = this.eszJ2B0a;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.aXYSYCVY.hashCode()) * 31;
        String str2 = this.eLbhX59K;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.zDWsfFRp.hashCode();
    }

    public String toString() {
        return "ContactAvatarDetails(contactUri=" + this.eszJ2B0a + ", contactName=" + this.aXYSYCVY + ", featureJson=" + this.eLbhX59K + ", contactNumber=" + this.zDWsfFRp + ")";
    }

    public final String zDWsfFRp() {
        return this.eLbhX59K;
    }
}
