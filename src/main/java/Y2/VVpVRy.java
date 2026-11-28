package Y2;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class VVpVRy implements com.paytm.android.chat.base.JQAVH {
    public static final MY3jR oZ7qYn = new MY3jR(null);
    public final boolean aXYSYCVY;
    public final int dUI84;
    public final com.paytm.android.chat.viewmodels.RFQ3AA8 eLbhX59K;
    public final boolean eszJ2B0a;
    public final boolean ivfTYNl;
    public final boolean osx7Pl0E;
    public final List zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final VVpVRy eszJ2B0a() {
            return new VVpVRy(false, false, null, null, false, false, 0, 127, null);
        }

        public MY3jR() {
        }
    }

    public VVpVRy(boolean z10, boolean z11, com.paytm.android.chat.viewmodels.RFQ3AA8 rfq3aa8, List list, boolean z12, boolean z13, int i10) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = z11;
        this.eLbhX59K = rfq3aa8;
        this.zDWsfFRp = list;
        this.ivfTYNl = z12;
        this.osx7Pl0E = z13;
        this.dUI84 = i10;
    }

    public static /* synthetic */ VVpVRy aXYSYCVY(VVpVRy vVpVRy, boolean z10, boolean z11, com.paytm.android.chat.viewmodels.RFQ3AA8 rfq3aa8, List list, boolean z12, boolean z13, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = vVpVRy.eszJ2B0a;
        }
        if ((i11 & 2) != 0) {
            z11 = vVpVRy.aXYSYCVY;
        }
        if ((i11 & 4) != 0) {
            rfq3aa8 = vVpVRy.eLbhX59K;
        }
        if ((i11 & 8) != 0) {
            list = vVpVRy.zDWsfFRp;
        }
        if ((i11 & 16) != 0) {
            z12 = vVpVRy.ivfTYNl;
        }
        if ((i11 & 32) != 0) {
            z13 = vVpVRy.osx7Pl0E;
        }
        if ((i11 & 64) != 0) {
            i10 = vVpVRy.dUI84;
        }
        boolean z14 = z13;
        int i12 = i10;
        boolean z15 = z12;
        com.paytm.android.chat.viewmodels.RFQ3AA8 rfq3aa9 = rfq3aa8;
        return vVpVRy.eszJ2B0a(z10, z11, rfq3aa9, list, z15, z14, i12);
    }

    public final boolean dUI84() {
        return this.ivfTYNl;
    }

    public final List eLbhX59K() {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VVpVRy)) {
            return false;
        }
        VVpVRy vVpVRy = (VVpVRy) obj;
        return this.eszJ2B0a == vVpVRy.eszJ2B0a && this.aXYSYCVY == vVpVRy.aXYSYCVY && this.eLbhX59K == vVpVRy.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, vVpVRy.zDWsfFRp) && this.ivfTYNl == vVpVRy.ivfTYNl && this.osx7Pl0E == vVpVRy.osx7Pl0E && this.dUI84 == vVpVRy.dUI84;
    }

    public final VVpVRy eszJ2B0a(boolean z10, boolean z11, com.paytm.android.chat.viewmodels.RFQ3AA8 selfMemberType, List list, boolean z12, boolean z13, int i10) {
        Intrinsics.checkNotNullParameter(selfMemberType, "selfMemberType");
        return new VVpVRy(z10, z11, selfMemberType, list, z12, z13, i10);
    }

    public int hashCode() {
        int iHashCode = ((((Boolean.hashCode(this.eszJ2B0a) * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31) + this.eLbhX59K.hashCode()) * 31;
        List list = this.zDWsfFRp;
        return ((((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + Boolean.hashCode(this.ivfTYNl)) * 31) + Boolean.hashCode(this.osx7Pl0E)) * 31) + Integer.hashCode(this.dUI84);
    }

    public final boolean ivfTYNl() {
        return this.osx7Pl0E;
    }

    public final boolean oZ7qYn() {
        return this.aXYSYCVY;
    }

    public final int osx7Pl0E() {
        return this.dUI84;
    }

    public final boolean rjljd6i() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return "GroupDetails(isMoreUsersVisible=" + this.eszJ2B0a + ", isInviteViaLinkCTAVisible=" + this.aXYSYCVY + ", selfMemberType=" + this.eLbhX59K + ", groupMembers=" + this.zDWsfFRp + ", isExpanded=" + this.ivfTYNl + ", showAddMoreCTA=" + this.osx7Pl0E + ", totalMembersInGroup=" + this.dUI84 + ")";
    }

    public final com.paytm.android.chat.viewmodels.RFQ3AA8 zDWsfFRp() {
        return this.eLbhX59K;
    }

    public /* synthetic */ VVpVRy(boolean z10, boolean z11, com.paytm.android.chat.viewmodels.RFQ3AA8 rfq3aa8, List list, boolean z12, boolean z13, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z10, (i11 & 2) != 0 ? false : z11, (i11 & 4) != 0 ? com.paytm.android.chat.viewmodels.RFQ3AA8.Member : rfq3aa8, (i11 & 8) != 0 ? null : list, (i11 & 16) != 0 ? false : z12, (i11 & 32) != 0 ? false : z13, (i11 & 64) != 0 ? 0 : i10);
    }
}
