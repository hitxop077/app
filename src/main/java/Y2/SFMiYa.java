package Y2;

import com.paytm.android.chat.bean.UserType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class SFMiYa implements com.paytm.android.chat.base.JQAVH {
    public final boolean aXYSYCVY;
    public final UserType dUI84;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final boolean ivfTYNl;
    public final boolean oZ7qYn;
    public final String osx7Pl0E;
    public final String qLLw0g;
    public final String rjljd6i;
    public final String zDWsfFRp;
    public final com.paytm.android.chat.viewmodels.RFQ3AA8 zPJpxWz;

    public SFMiYa(String str, boolean z10, String name, String profileImage, boolean z11, String str2, UserType userType, boolean z12, String displayPhoneNumber, com.paytm.android.chat.viewmodels.RFQ3AA8 memberType, String str3) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(profileImage, "profileImage");
        Intrinsics.checkNotNullParameter(userType, "userType");
        Intrinsics.checkNotNullParameter(displayPhoneNumber, "displayPhoneNumber");
        Intrinsics.checkNotNullParameter(memberType, "memberType");
        this.eszJ2B0a = str;
        this.aXYSYCVY = z10;
        this.eLbhX59K = name;
        this.zDWsfFRp = profileImage;
        this.ivfTYNl = z11;
        this.osx7Pl0E = str2;
        this.dUI84 = userType;
        this.oZ7qYn = z12;
        this.rjljd6i = displayPhoneNumber;
        this.zPJpxWz = memberType;
        this.qLLw0g = str3;
    }

    public final String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final String dUI84() {
        return this.zDWsfFRp;
    }

    public final String eLbhX59K() {
        return this.qLLw0g;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SFMiYa)) {
            return false;
        }
        SFMiYa sFMiYa = (SFMiYa) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, sFMiYa.eszJ2B0a) && this.aXYSYCVY == sFMiYa.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, sFMiYa.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, sFMiYa.zDWsfFRp) && this.ivfTYNl == sFMiYa.ivfTYNl && Intrinsics.areEqual(this.osx7Pl0E, sFMiYa.osx7Pl0E) && this.dUI84 == sFMiYa.dUI84 && this.oZ7qYn == sFMiYa.oZ7qYn && Intrinsics.areEqual(this.rjljd6i, sFMiYa.rjljd6i) && this.zPJpxWz == sFMiYa.zPJpxWz && Intrinsics.areEqual(this.qLLw0g, sFMiYa.qLLw0g);
    }

    public final String eszJ2B0a() {
        return this.rjljd6i;
    }

    public int hashCode() {
        String str = this.eszJ2B0a;
        int iHashCode = (((((((((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31) + Boolean.hashCode(this.ivfTYNl)) * 31;
        String str2 = this.osx7Pl0E;
        int iHashCode2 = (((((((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.dUI84.hashCode()) * 31) + Boolean.hashCode(this.oZ7qYn)) * 31) + this.rjljd6i.hashCode()) * 31) + this.zPJpxWz.hashCode()) * 31;
        String str3 = this.qLLw0g;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String ivfTYNl() {
        return this.eLbhX59K;
    }

    public final UserType oZ7qYn() {
        return this.dUI84;
    }

    public final String osx7Pl0E() {
        return this.osx7Pl0E;
    }

    public final boolean qLLw0g() {
        return this.aXYSYCVY;
    }

    public final boolean rjljd6i() {
        return this.ivfTYNl;
    }

    public String toString() {
        return "GroupMemberUIData(id=" + this.eszJ2B0a + ", isMemberDeactivated=" + this.aXYSYCVY + ", name=" + this.eLbhX59K + ", profileImage=" + this.zDWsfFRp + ", isGroupAdmin=" + this.ivfTYNl + ", phoneNumber=" + this.osx7Pl0E + ", userType=" + this.dUI84 + ", isMe=" + this.oZ7qYn + ", displayPhoneNumber=" + this.rjljd6i + ", memberType=" + this.zPJpxWz + ", identifier=" + this.qLLw0g + ")";
    }

    public final com.paytm.android.chat.viewmodels.RFQ3AA8 zDWsfFRp() {
        return this.zPJpxWz;
    }

    public final boolean zPJpxWz() {
        return this.oZ7qYn;
    }
}
