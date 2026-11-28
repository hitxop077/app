package D4;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class N1vNRFSd implements IJRDataModel {
    public static final int $stable = 0;
    private final String avatarUrl;
    private final String editProfileDeepLink;
    private final boolean isLoading;
    private final boolean isUpiUser;
    private final LNd998w profileCTAData;
    private final boolean showProfileEditCTA;
    private final boolean showTooltip;
    private final String userName;
    private final String vpa;

    public N1vNRFSd() {
        this(null, null, null, false, null, null, false, false, false, 511, null);
    }

    public static /* synthetic */ N1vNRFSd copy$default(N1vNRFSd n1vNRFSd, String str, String str2, String str3, boolean z10, String str4, LNd998w lNd998w, boolean z11, boolean z12, boolean z13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = n1vNRFSd.userName;
        }
        if ((i10 & 2) != 0) {
            str2 = n1vNRFSd.avatarUrl;
        }
        if ((i10 & 4) != 0) {
            str3 = n1vNRFSd.vpa;
        }
        if ((i10 & 8) != 0) {
            z10 = n1vNRFSd.showProfileEditCTA;
        }
        if ((i10 & 16) != 0) {
            str4 = n1vNRFSd.editProfileDeepLink;
        }
        if ((i10 & 32) != 0) {
            lNd998w = n1vNRFSd.profileCTAData;
        }
        if ((i10 & 64) != 0) {
            z11 = n1vNRFSd.isLoading;
        }
        if ((i10 & 128) != 0) {
            z12 = n1vNRFSd.isUpiUser;
        }
        if ((i10 & 256) != 0) {
            z13 = n1vNRFSd.showTooltip;
        }
        boolean z14 = z12;
        boolean z15 = z13;
        LNd998w lNd998w2 = lNd998w;
        boolean z16 = z11;
        String str5 = str4;
        String str6 = str3;
        return n1vNRFSd.copy(str, str2, str6, z10, str5, lNd998w2, z16, z14, z15);
    }

    public final String component1() {
        return this.userName;
    }

    public final String component2() {
        return this.avatarUrl;
    }

    public final String component3() {
        return this.vpa;
    }

    public final boolean component4() {
        return this.showProfileEditCTA;
    }

    public final String component5() {
        return this.editProfileDeepLink;
    }

    public final LNd998w component6() {
        return this.profileCTAData;
    }

    public final boolean component7() {
        return this.isLoading;
    }

    public final boolean component8() {
        return this.isUpiUser;
    }

    public final boolean component9() {
        return this.showTooltip;
    }

    public final N1vNRFSd copy(String userName, String avatarUrl, String vpa, boolean z10, String str, LNd998w lNd998w, boolean z11, boolean z12, boolean z13) {
        Intrinsics.checkNotNullParameter(userName, "userName");
        Intrinsics.checkNotNullParameter(avatarUrl, "avatarUrl");
        Intrinsics.checkNotNullParameter(vpa, "vpa");
        return new N1vNRFSd(userName, avatarUrl, vpa, z10, str, lNd998w, z11, z12, z13);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N1vNRFSd)) {
            return false;
        }
        N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
        return Intrinsics.areEqual(this.userName, n1vNRFSd.userName) && Intrinsics.areEqual(this.avatarUrl, n1vNRFSd.avatarUrl) && Intrinsics.areEqual(this.vpa, n1vNRFSd.vpa) && this.showProfileEditCTA == n1vNRFSd.showProfileEditCTA && Intrinsics.areEqual(this.editProfileDeepLink, n1vNRFSd.editProfileDeepLink) && Intrinsics.areEqual(this.profileCTAData, n1vNRFSd.profileCTAData) && this.isLoading == n1vNRFSd.isLoading && this.isUpiUser == n1vNRFSd.isUpiUser && this.showTooltip == n1vNRFSd.showTooltip;
    }

    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final String getEditProfileDeepLink() {
        return this.editProfileDeepLink;
    }

    public final LNd998w getProfileCTAData() {
        return this.profileCTAData;
    }

    public final boolean getShowProfileEditCTA() {
        return this.showProfileEditCTA;
    }

    public final boolean getShowTooltip() {
        return this.showTooltip;
    }

    public final String getUserName() {
        return this.userName;
    }

    public final String getVpa() {
        return this.vpa;
    }

    public int hashCode() {
        int iHashCode = ((((((this.userName.hashCode() * 31) + this.avatarUrl.hashCode()) * 31) + this.vpa.hashCode()) * 31) + Boolean.hashCode(this.showProfileEditCTA)) * 31;
        String str = this.editProfileDeepLink;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        LNd998w lNd998w = this.profileCTAData;
        return ((((((iHashCode2 + (lNd998w != null ? lNd998w.hashCode() : 0)) * 31) + Boolean.hashCode(this.isLoading)) * 31) + Boolean.hashCode(this.isUpiUser)) * 31) + Boolean.hashCode(this.showTooltip);
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    public final boolean isUpiUser() {
        return this.isUpiUser;
    }

    public String toString() {
        return "ProfileData(userName=" + this.userName + ", avatarUrl=" + this.avatarUrl + ", vpa=" + this.vpa + ", showProfileEditCTA=" + this.showProfileEditCTA + ", editProfileDeepLink=" + this.editProfileDeepLink + ", profileCTAData=" + this.profileCTAData + ", isLoading=" + this.isLoading + ", isUpiUser=" + this.isUpiUser + ", showTooltip=" + this.showTooltip + ")";
    }

    public N1vNRFSd(String userName, String avatarUrl, String vpa, boolean z10, String str, LNd998w lNd998w, boolean z11, boolean z12, boolean z13) {
        Intrinsics.checkNotNullParameter(userName, "userName");
        Intrinsics.checkNotNullParameter(avatarUrl, "avatarUrl");
        Intrinsics.checkNotNullParameter(vpa, "vpa");
        this.userName = userName;
        this.avatarUrl = avatarUrl;
        this.vpa = vpa;
        this.showProfileEditCTA = z10;
        this.editProfileDeepLink = str;
        this.profileCTAData = lNd998w;
        this.isLoading = z11;
        this.isUpiUser = z12;
        this.showTooltip = z13;
    }

    public /* synthetic */ N1vNRFSd(String str, String str2, String str3, boolean z10, String str4, LNd998w lNd998w, boolean z11, boolean z12, boolean z13, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "" : str3, (i10 & 8) != 0 ? false : z10, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? null : lNd998w, (i10 & 64) != 0 ? true : z11, (i10 & 128) != 0 ? true : z12, (i10 & 256) != 0 ? false : z13);
    }
}
