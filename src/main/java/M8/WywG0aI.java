package M8;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class WywG0aI {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final Drawable zDWsfFRp;

    public WywG0aI(String name, String packageName, String str, Drawable drawable) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        this.eszJ2B0a = name;
        this.aXYSYCVY = packageName;
        this.eLbhX59K = str;
        this.zDWsfFRp = drawable;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WywG0aI)) {
            return false;
        }
        WywG0aI wywG0aI = (WywG0aI) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, wywG0aI.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, wywG0aI.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, wywG0aI.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, wywG0aI.zDWsfFRp);
    }

    public final int hashCode() {
        int iHashCode = (this.aXYSYCVY.hashCode() + (this.eszJ2B0a.hashCode() * 31)) * 31;
        String str = this.eLbhX59K;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Drawable drawable = this.zDWsfFRp;
        return iHashCode2 + (drawable != null ? drawable.hashCode() : 0);
    }

    public final String toString() {
        return "BankPPSAppDetailsModel(name=" + this.eszJ2B0a + ", packageName=" + this.aXYSYCVY + ", activityName=" + this.eLbhX59K + ", icon=" + this.zDWsfFRp + ")";
    }
}
