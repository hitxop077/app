package p023ak;

import java.util.List;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR {
    public final boolean aXYSYCVY;
    public final List dUI84;
    public final boolean eLbhX59K;
    public final AAnYcst eszJ2B0a;
    public final boolean ivfTYNl;
    public final boolean oZ7qYn;
    public final List osx7Pl0E;
    public final boolean q1ORKN;
    public final List qLLw0g;
    public final String rjljd6i;
    public final boolean zDWsfFRp;
    public final boolean zPJpxWz;

    public MY3jR(AAnYcst recommended, boolean z10, boolean z11, boolean z12, boolean z13, List onboardedPsp, List prefferedPspList, boolean z14, String upiProfileStatus, boolean z15, List circlePrefferedPspList, boolean z16) {
        Intrinsics.checkNotNullParameter(recommended, "recommended");
        Intrinsics.checkNotNullParameter(onboardedPsp, "onboardedPsp");
        Intrinsics.checkNotNullParameter(prefferedPspList, "prefferedPspList");
        Intrinsics.checkNotNullParameter(upiProfileStatus, "upiProfileStatus");
        Intrinsics.checkNotNullParameter(circlePrefferedPspList, "circlePrefferedPspList");
        this.eszJ2B0a = recommended;
        this.aXYSYCVY = z10;
        this.eLbhX59K = z11;
        this.zDWsfFRp = z12;
        this.ivfTYNl = z13;
        this.osx7Pl0E = onboardedPsp;
        this.dUI84 = prefferedPspList;
        this.oZ7qYn = z14;
        this.rjljd6i = upiProfileStatus;
        this.zPJpxWz = z15;
        this.qLLw0g = circlePrefferedPspList;
        this.q1ORKN = z16;
    }

    public final List aXYSYCVY() {
        return this.qLLw0g;
    }

    public final List dUI84() {
        return this.dUI84;
    }

    public final boolean eLbhX59K() {
        return this.oZ7qYn;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && this.aXYSYCVY == mY3jR.aXYSYCVY && this.eLbhX59K == mY3jR.eLbhX59K && this.zDWsfFRp == mY3jR.zDWsfFRp && this.ivfTYNl == mY3jR.ivfTYNl && Intrinsics.areEqual(this.osx7Pl0E, mY3jR.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, mY3jR.dUI84) && this.oZ7qYn == mY3jR.oZ7qYn && Intrinsics.areEqual(this.rjljd6i, mY3jR.rjljd6i) && this.zPJpxWz == mY3jR.zPJpxWz && Intrinsics.areEqual(this.qLLw0g, mY3jR.qLLw0g) && this.q1ORKN == mY3jR.q1ORKN;
    }

    public final boolean eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        return (((((((((((((((((((((this.eszJ2B0a.hashCode() * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31) + Boolean.hashCode(this.zDWsfFRp)) * 31) + Boolean.hashCode(this.ivfTYNl)) * 31) + this.osx7Pl0E.hashCode()) * 31) + this.dUI84.hashCode()) * 31) + Boolean.hashCode(this.oZ7qYn)) * 31) + this.rjljd6i.hashCode()) * 31) + Boolean.hashCode(this.zPJpxWz)) * 31) + this.qLLw0g.hashCode()) * 31) + Boolean.hashCode(this.q1ORKN);
    }

    public final boolean ivfTYNl() {
        return this.zDWsfFRp;
    }

    public final AAnYcst oZ7qYn() {
        return this.eszJ2B0a;
    }

    public final List osx7Pl0E() {
        return this.osx7Pl0E;
    }

    public final boolean qLLw0g() {
        return this.aXYSYCVY;
    }

    public final boolean rjljd6i() {
        return this.zPJpxWz;
    }

    public String toString() {
        return "AvailabilityStatus(recommended=" + this.eszJ2B0a + ", upiUser=" + this.aXYSYCVY + ", bankAccountAdded=" + this.eLbhX59K + ", mpinSet=" + this.zDWsfFRp + ", liteOnboardEligible=" + this.ivfTYNl + ", onboardedPsp=" + this.osx7Pl0E + ", prefferedPspList=" + this.dUI84 + ", creditBlocked=" + this.oZ7qYn + ", upiProfileStatus=" + this.rjljd6i + ", upiCircleVpaExists=" + this.zPJpxWz + ", circlePrefferedPspList=" + this.qLLw0g + ", upiCircleSecondaryUser=" + this.q1ORKN + ")";
    }

    public final boolean zDWsfFRp() {
        return this.ivfTYNl;
    }

    public final String zPJpxWz() {
        return this.rjljd6i;
    }

    public /* synthetic */ MY3jR(AAnYcst aAnYcst, boolean z10, boolean z11, boolean z12, boolean z13, List list, List list2, boolean z14, String str, boolean z15, List list3, boolean z16, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(aAnYcst, z10, z11, z12, z13, list, list2, z14, (i10 & 256) != 0 ? "" : str, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? false : z15, list3, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? false : z16);
    }
}
