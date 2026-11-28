package p771zf;

import Af.MY3jR;
import com.paytm.network.utils.RedirectTrail;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class N1vNRFSd {
    public final String aXYSYCVY;
    public final boolean dUI84;
    public final MY3jR eLbhX59K;
    public final boolean eszJ2B0a;
    public final Set ivfTYNl;
    public final String oZ7qYn;
    public final boolean osx7Pl0E;
    public final boolean q1ORKN;
    public final boolean qLLw0g;
    public final boolean rjljd6i;
    public final boolean uTIfLNK0;
    public final boolean uYRSwDm;
    public final MY3jR yxejkub;
    public final boolean zDWsfFRp;
    public final boolean zPJpxWz;

    public N1vNRFSd(boolean z10, String str, MY3jR mY3jR, boolean z11, Set seenDedupeKeys, boolean z12, boolean z13, String str2, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, MY3jR mY3jR2) {
        Intrinsics.checkNotNullParameter(seenDedupeKeys, "seenDedupeKeys");
        this.eszJ2B0a = z10;
        this.aXYSYCVY = str;
        this.eLbhX59K = mY3jR;
        this.zDWsfFRp = z11;
        this.ivfTYNl = seenDedupeKeys;
        this.osx7Pl0E = z12;
        this.dUI84 = z13;
        this.oZ7qYn = str2;
        this.rjljd6i = z14;
        this.zPJpxWz = z15;
        this.qLLw0g = z16;
        this.q1ORKN = z17;
        this.uTIfLNK0 = z18;
        this.uYRSwDm = z19;
        this.yxejkub = mY3jR2;
    }

    public final boolean dUI84() {
        return this.q1ORKN;
    }

    public final String eLbhX59K() {
        return this.oZ7qYn;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N1vNRFSd)) {
            return false;
        }
        N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
        return this.eszJ2B0a == n1vNRFSd.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, n1vNRFSd.aXYSYCVY) && this.eLbhX59K == n1vNRFSd.eLbhX59K && this.zDWsfFRp == n1vNRFSd.zDWsfFRp && Intrinsics.areEqual(this.ivfTYNl, n1vNRFSd.ivfTYNl) && this.osx7Pl0E == n1vNRFSd.osx7Pl0E && this.dUI84 == n1vNRFSd.dUI84 && Intrinsics.areEqual(this.oZ7qYn, n1vNRFSd.oZ7qYn) && this.rjljd6i == n1vNRFSd.rjljd6i && this.zPJpxWz == n1vNRFSd.zPJpxWz && this.qLLw0g == n1vNRFSd.qLLw0g && this.q1ORKN == n1vNRFSd.q1ORKN && this.uTIfLNK0 == n1vNRFSd.uTIfLNK0 && this.uYRSwDm == n1vNRFSd.uYRSwDm && this.yxejkub == n1vNRFSd.yxejkub;
    }

    public final N1vNRFSd eszJ2B0a(boolean z10, String str, MY3jR mY3jR, boolean z11, Set seenDedupeKeys, boolean z12, boolean z13, String str2, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, MY3jR mY3jR2) {
        Intrinsics.checkNotNullParameter(seenDedupeKeys, "seenDedupeKeys");
        return new N1vNRFSd(z10, str, mY3jR, z11, seenDedupeKeys, z12, z13, str2, z14, z15, z16, z17, z18, z19, mY3jR2);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.eszJ2B0a) * 31;
        String str = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        MY3jR mY3jR = this.eLbhX59K;
        int iHashCode3 = (((((((((iHashCode2 + (mY3jR == null ? 0 : mY3jR.hashCode())) * 31) + Boolean.hashCode(this.zDWsfFRp)) * 31) + this.ivfTYNl.hashCode()) * 31) + Boolean.hashCode(this.osx7Pl0E)) * 31) + Boolean.hashCode(this.dUI84)) * 31;
        String str2 = this.oZ7qYn;
        int iHashCode4 = (((((((((((((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.rjljd6i)) * 31) + Boolean.hashCode(this.zPJpxWz)) * 31) + Boolean.hashCode(this.qLLw0g)) * 31) + Boolean.hashCode(this.q1ORKN)) * 31) + Boolean.hashCode(this.uTIfLNK0)) * 31) + Boolean.hashCode(this.uYRSwDm)) * 31;
        MY3jR mY3jR2 = this.yxejkub;
        return iHashCode4 + (mY3jR2 != null ? mY3jR2.hashCode() : 0);
    }

    public final boolean ivfTYNl() {
        return this.qLLw0g;
    }

    public final String mTWLV() {
        return this.aXYSYCVY;
    }

    public final boolean oZ7qYn() {
        return this.zDWsfFRp;
    }

    public final boolean osx7Pl0E() {
        return this.osx7Pl0E;
    }

    public final boolean q1ORKN() {
        return this.uYRSwDm;
    }

    public final Set qLLw0g() {
        return this.ivfTYNl;
    }

    public final MY3jR rJCQt16() {
        return this.yxejkub;
    }

    public final boolean rjljd6i() {
        return this.zPJpxWz;
    }

    public String toString() {
        return "TxnOrchestrationState(terminalLocked=" + this.eszJ2B0a + ", terminalStatus=" + this.aXYSYCVY + ", terminalSource=" + this.eLbhX59K + ", pollingStarted=" + this.zDWsfFRp + ", seenDedupeKeys=" + this.ivfTYNl + ", debitLifecycleStarted=" + this.osx7Pl0E + ", readinessForCheckStatus=" + this.dUI84 + ", activeTxnId=" + this.oZ7qYn + ", sseSummarySuccessObserved=" + this.rjljd6i + ", pollingTimerShown=" + this.zPJpxWz + ", debitAborted=" + this.qLLw0g + ", errorSurfaced=" + this.q1ORKN + ", benchmarkEnabled=" + this.uTIfLNK0 + ", shadowLaneActive=" + this.uYRSwDm + ", winnerTerminalSource=" + this.yxejkub + ")";
    }

    public final boolean uTIfLNK0() {
        return this.rjljd6i;
    }

    public final boolean uYRSwDm() {
        return this.eszJ2B0a;
    }

    public final MY3jR yxejkub() {
        return this.eLbhX59K;
    }

    public final boolean zDWsfFRp() {
        return this.uTIfLNK0;
    }

    public final boolean zPJpxWz() {
        return this.dUI84;
    }

    public /* synthetic */ N1vNRFSd(boolean z10, String str, MY3jR mY3jR, boolean z11, Set set, boolean z12, boolean z13, String str2, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, MY3jR mY3jR2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : mY3jR, (i10 & 8) != 0 ? false : z11, (i10 & 16) != 0 ? SetsKt.emptySet() : set, (i10 & 32) != 0 ? false : z12, (i10 & 64) != 0 ? false : z13, (i10 & 128) != 0 ? null : str2, (i10 & 256) != 0 ? false : z14, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? false : z15, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? false : z16, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? false : z17, (i10 & 4096) != 0 ? false : z18, (i10 & 8192) != 0 ? false : z19, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : mY3jR2);
    }
}
