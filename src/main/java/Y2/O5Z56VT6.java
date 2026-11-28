package Y2;

import com.paytm.android.chat.data.models.messages.ComposeList;
import com.paytm.network.utils.RedirectTrail;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.chat.moneytransfer.ReceiverUserState;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class O5Z56VT6 implements com.paytm.android.chat.base.JQAVH {
    public static final MY3jR yxejkub = new MY3jR(null);
    public final boolean aXYSYCVY;
    public final boolean dUI84;
    public final boolean eLbhX59K;
    public final boolean eszJ2B0a;
    public final ZKBAd ivfTYNl;
    public final VVpVRy oZ7qYn;
    public final boolean osx7Pl0E;
    public final N1vNRFSd q1ORKN;
    public final ReceiverUserState qLLw0g;
    public final boolean rjljd6i;
    public final boolean uTIfLNK0;
    public final ComposeList uYRSwDm;
    public final NUIvmoc zDWsfFRp;
    public final boolean zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final O5Z56VT6 eszJ2B0a() {
            return new O5Z56VT6(false, false, false, null, null, false, false, null, false, false, null, null, false, null, 16383, null);
        }

        public MY3jR() {
        }
    }

    public O5Z56VT6(boolean z10, boolean z11, boolean z12, NUIvmoc nUIvmoc, ZKBAd zKBAd, boolean z13, boolean z14, VVpVRy vVpVRy, boolean z15, boolean z16, ReceiverUserState receiverUserState, N1vNRFSd n1vNRFSd, boolean z17, ComposeList composeList) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = z11;
        this.eLbhX59K = z12;
        this.zDWsfFRp = nUIvmoc;
        this.ivfTYNl = zKBAd;
        this.osx7Pl0E = z13;
        this.dUI84 = z14;
        this.oZ7qYn = vVpVRy;
        this.rjljd6i = z15;
        this.zPJpxWz = z16;
        this.qLLw0g = receiverUserState;
        this.q1ORKN = n1vNRFSd;
        this.uTIfLNK0 = z17;
        this.uYRSwDm = composeList;
    }

    public final ComposeList dUI84() {
        return this.uYRSwDm;
    }

    public final N1vNRFSd eLbhX59K() {
        return this.q1ORKN;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O5Z56VT6)) {
            return false;
        }
        O5Z56VT6 o5z56vt6 = (O5Z56VT6) obj;
        return this.eszJ2B0a == o5z56vt6.eszJ2B0a && this.aXYSYCVY == o5z56vt6.aXYSYCVY && this.eLbhX59K == o5z56vt6.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, o5z56vt6.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, o5z56vt6.ivfTYNl) && this.osx7Pl0E == o5z56vt6.osx7Pl0E && this.dUI84 == o5z56vt6.dUI84 && Intrinsics.areEqual(this.oZ7qYn, o5z56vt6.oZ7qYn) && this.rjljd6i == o5z56vt6.rjljd6i && this.zPJpxWz == o5z56vt6.zPJpxWz && this.qLLw0g == o5z56vt6.qLLw0g && Intrinsics.areEqual(this.q1ORKN, o5z56vt6.q1ORKN) && this.uTIfLNK0 == o5z56vt6.uTIfLNK0 && Intrinsics.areEqual(this.uYRSwDm, o5z56vt6.uYRSwDm);
    }

    public final O5Z56VT6 eszJ2B0a(boolean z10, boolean z11, boolean z12, NUIvmoc profileHeaderDetails, ZKBAd verifiedDetails, boolean z13, boolean z14, VVpVRy groupDetails, boolean z15, boolean z16, ReceiverUserState receiverUserState, N1vNRFSd n1vNRFSd, boolean z17, ComposeList composeList) {
        Intrinsics.checkNotNullParameter(profileHeaderDetails, "profileHeaderDetails");
        Intrinsics.checkNotNullParameter(verifiedDetails, "verifiedDetails");
        Intrinsics.checkNotNullParameter(groupDetails, "groupDetails");
        return new O5Z56VT6(z10, z11, z12, profileHeaderDetails, verifiedDetails, z13, z14, groupDetails, z15, z16, receiverUserState, n1vNRFSd, z17, composeList);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((Boolean.hashCode(this.eszJ2B0a) * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31) + this.zDWsfFRp.hashCode()) * 31) + this.ivfTYNl.hashCode()) * 31) + Boolean.hashCode(this.osx7Pl0E)) * 31) + Boolean.hashCode(this.dUI84)) * 31) + this.oZ7qYn.hashCode()) * 31) + Boolean.hashCode(this.rjljd6i)) * 31) + Boolean.hashCode(this.zPJpxWz)) * 31;
        ReceiverUserState receiverUserState = this.qLLw0g;
        int iHashCode2 = (iHashCode + (receiverUserState == null ? 0 : receiverUserState.hashCode())) * 31;
        N1vNRFSd n1vNRFSd = this.q1ORKN;
        int iHashCode3 = (((iHashCode2 + (n1vNRFSd == null ? 0 : n1vNRFSd.hashCode())) * 31) + Boolean.hashCode(this.uTIfLNK0)) * 31;
        ComposeList composeList = this.uYRSwDm;
        return iHashCode3 + (composeList != null ? composeList.hashCode() : 0);
    }

    public final NUIvmoc ivfTYNl() {
        return this.zDWsfFRp;
    }

    public final boolean mTWLV() {
        return this.uTIfLNK0;
    }

    public final boolean oZ7qYn() {
        return this.eLbhX59K;
    }

    public final ReceiverUserState osx7Pl0E() {
        return this.qLLw0g;
    }

    public final ZKBAd q1ORKN() {
        return this.ivfTYNl;
    }

    public final boolean qLLw0g() {
        return this.rjljd6i;
    }

    public final boolean rjljd6i() {
        return this.osx7Pl0E;
    }

    public String toString() {
        return "ProfileState(isPinned=" + this.eszJ2B0a + ", isBlocked=" + this.aXYSYCVY + ", showCreateContactCTA=" + this.eLbhX59K + ", profileHeaderDetails=" + this.zDWsfFRp + ", verifiedDetails=" + this.ivfTYNl + ", showGetHelpForContact=" + this.osx7Pl0E + ", isGroupChannel=" + this.dUI84 + ", groupDetails=" + this.oZ7qYn + ", showProfileImagePreView=" + this.rjljd6i + ", showPinToggle=" + this.zPJpxWz + ", receiverUserState=" + this.qLLw0g + ", bankDetails=" + this.q1ORKN + ", isSelfBanksCardExpanded=" + this.uTIfLNK0 + ", selfLinkedBankDetails=" + this.uYRSwDm + ")";
    }

    public final boolean uTIfLNK0() {
        return this.aXYSYCVY;
    }

    public final boolean uYRSwDm() {
        return this.dUI84;
    }

    public final boolean yxejkub() {
        return this.eszJ2B0a;
    }

    public final VVpVRy zDWsfFRp() {
        return this.oZ7qYn;
    }

    public final boolean zPJpxWz() {
        return this.zPJpxWz;
    }

    public /* synthetic */ O5Z56VT6(boolean z10, boolean z11, boolean z12, NUIvmoc nUIvmoc, ZKBAd zKBAd, boolean z13, boolean z14, VVpVRy vVpVRy, boolean z15, boolean z16, ReceiverUserState receiverUserState, N1vNRFSd n1vNRFSd, boolean z17, ComposeList composeList, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, (i10 & 4) != 0 ? false : z12, (i10 & 8) != 0 ? NUIvmoc.jAM6dcNA.eszJ2B0a() : nUIvmoc, (i10 & 16) != 0 ? ZKBAd.dUI84.eszJ2B0a() : zKBAd, (i10 & 32) != 0 ? false : z13, (i10 & 64) != 0 ? false : z14, (i10 & 128) != 0 ? VVpVRy.oZ7qYn.eszJ2B0a() : vVpVRy, (i10 & 256) != 0 ? false : z15, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? true : z16, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : receiverUserState, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : n1vNRFSd, (i10 & 4096) == 0 ? z17 : false, (i10 & 8192) != 0 ? null : composeList);
    }
}
