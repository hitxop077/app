package p669w;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RNKsLmd {
    public final String aXYSYCVY;
    public final String eszJ2B0a;

    public RNKsLmd(String str, String str2) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
    }

    public final String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RNKsLmd)) {
            return false;
        }
        RNKsLmd rNKsLmd = (RNKsLmd) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, rNKsLmd.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, rNKsLmd.aXYSYCVY);
    }

    public final String eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        String str = this.eszJ2B0a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.aXYSYCVY;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "FirebaseInstallationId(fid=" + this.eszJ2B0a + ", authToken=" + this.aXYSYCVY + ')';
    }
}
