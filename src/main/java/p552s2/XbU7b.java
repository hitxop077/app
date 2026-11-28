package p552s2;

import com.paytm.android.chat.data.models.UserRole;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class XbU7b {
    public final String aXYSYCVY;
    public final UserRole eLbhX59K;
    public final String eszJ2B0a;
    public final String zDWsfFRp;

    public XbU7b(String channelUrl, String sendBirdId, UserRole userRole, String str) {
        Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
        Intrinsics.checkNotNullParameter(sendBirdId, "sendBirdId");
        Intrinsics.checkNotNullParameter(userRole, "userRole");
        this.eszJ2B0a = channelUrl;
        this.aXYSYCVY = sendBirdId;
        this.eLbhX59K = userRole;
        this.zDWsfFRp = str;
    }

    public final String aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public final String eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XbU7b)) {
            return false;
        }
        XbU7b xbU7b = (XbU7b) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, xbU7b.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, xbU7b.aXYSYCVY) && this.eLbhX59K == xbU7b.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, xbU7b.zDWsfFRp);
    }

    public final String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        int iHashCode = ((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31;
        String str = this.zDWsfFRp;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "UserRoleEntity(channelUrl=" + this.eszJ2B0a + ", sendBirdId=" + this.aXYSYCVY + ", userRole=" + this.eLbhX59K + ", misc=" + this.zDWsfFRp + ")";
    }

    public final UserRole zDWsfFRp() {
        return this.eLbhX59K;
    }
}
