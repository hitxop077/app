package p106dd;

import android.view.View;
import com.google.android.exoplayer2.WRf.SMGb;
import com.paytm.network.utils.RedirectTrail;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class CWlPQz9u {
    public final String aXYSYCVY;
    public final int dUI84;
    public final boolean eLbhX59K;
    public final String eszJ2B0a;
    public final UvR31Td ivfTYNl;
    public final Integer mTWLV;
    public final int oZ7qYn;
    public final UvR31Td osx7Pl0E;
    public final int q1ORKN;
    public final int qLLw0g;
    public final Integer rJCQt16;
    public final boolean rjljd6i;
    public final int uTIfLNK0;
    public final int uYRSwDm;
    public final int yxejkub;
    public final boolean zDWsfFRp;
    public final View zPJpxWz;

    public CWlPQz9u(String title, String str, boolean z10, boolean z11, UvR31Td uvR31Td, UvR31Td uvR31Td2, int i10, int i11, boolean z12, View view, int i12, int i13, int i14, int i15, int i16, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.eszJ2B0a = title;
        this.aXYSYCVY = str;
        this.eLbhX59K = z10;
        this.zDWsfFRp = z11;
        this.ivfTYNl = uvR31Td;
        this.osx7Pl0E = uvR31Td2;
        this.dUI84 = i10;
        this.oZ7qYn = i11;
        this.rjljd6i = z12;
        this.zPJpxWz = view;
        this.qLLw0g = i12;
        this.q1ORKN = i13;
        this.uTIfLNK0 = i14;
        this.uYRSwDm = i15;
        this.yxejkub = i16;
        this.mTWLV = num;
        this.rJCQt16 = num2;
    }

    public final int aXYSYCVY() {
        return this.uTIfLNK0;
    }

    public final Integer dUI84() {
        return this.mTWLV;
    }

    public final int eLbhX59K() {
        return this.q1ORKN;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CWlPQz9u)) {
            return false;
        }
        CWlPQz9u cWlPQz9u = (CWlPQz9u) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, cWlPQz9u.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, cWlPQz9u.aXYSYCVY) && this.eLbhX59K == cWlPQz9u.eLbhX59K && this.zDWsfFRp == cWlPQz9u.zDWsfFRp && Intrinsics.areEqual(this.ivfTYNl, cWlPQz9u.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, cWlPQz9u.osx7Pl0E) && this.dUI84 == cWlPQz9u.dUI84 && this.oZ7qYn == cWlPQz9u.oZ7qYn && this.rjljd6i == cWlPQz9u.rjljd6i && Intrinsics.areEqual(this.zPJpxWz, cWlPQz9u.zPJpxWz) && this.qLLw0g == cWlPQz9u.qLLw0g && this.q1ORKN == cWlPQz9u.q1ORKN && this.uTIfLNK0 == cWlPQz9u.uTIfLNK0 && this.uYRSwDm == cWlPQz9u.uYRSwDm && this.yxejkub == cWlPQz9u.yxejkub && Intrinsics.areEqual(this.mTWLV, cWlPQz9u.mTWLV) && Intrinsics.areEqual(this.rJCQt16, cWlPQz9u.rJCQt16);
    }

    public final View eszJ2B0a() {
        return this.zPJpxWz;
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        String str = this.aXYSYCVY;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31) + Boolean.hashCode(this.zDWsfFRp)) * 31;
        UvR31Td uvR31Td = this.ivfTYNl;
        int iHashCode3 = (iHashCode2 + (uvR31Td == null ? 0 : uvR31Td.hashCode())) * 31;
        UvR31Td uvR31Td2 = this.osx7Pl0E;
        int iHashCode4 = (((((((iHashCode3 + (uvR31Td2 == null ? 0 : uvR31Td2.hashCode())) * 31) + Integer.hashCode(this.dUI84)) * 31) + Integer.hashCode(this.oZ7qYn)) * 31) + Boolean.hashCode(this.rjljd6i)) * 31;
        View view = this.zPJpxWz;
        int iHashCode5 = (((((((((((iHashCode4 + (view == null ? 0 : view.hashCode())) * 31) + Integer.hashCode(this.qLLw0g)) * 31) + Integer.hashCode(this.q1ORKN)) * 31) + Integer.hashCode(this.uTIfLNK0)) * 31) + Integer.hashCode(this.uYRSwDm)) * 31) + Integer.hashCode(this.yxejkub)) * 31;
        Integer num = this.mTWLV;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.rJCQt16;
        return iHashCode6 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String ivfTYNl() {
        return this.aXYSYCVY;
    }

    public final String mTWLV() {
        return this.eszJ2B0a;
    }

    public final int oZ7qYn() {
        return this.uYRSwDm;
    }

    public final UvR31Td osx7Pl0E() {
        return this.ivfTYNl;
    }

    public final int q1ORKN() {
        return this.yxejkub;
    }

    public final Integer qLLw0g() {
        return this.rJCQt16;
    }

    public final boolean rJCQt16() {
        return this.rjljd6i;
    }

    public final int rjljd6i() {
        return this.dUI84;
    }

    public final int uTIfLNK0() {
        return this.oZ7qYn;
    }

    public final boolean uYRSwDm() {
        return this.eLbhX59K;
    }

    public final boolean yxejkub() {
        return this.zDWsfFRp;
    }

    public final int zDWsfFRp() {
        return this.qLLw0g;
    }

    public final UvR31Td zPJpxWz() {
        return this.osx7Pl0E;
    }

    public String toString() {
        return "PaytmBottomSheetConfig(title=" + this.eszJ2B0a + ", description=" + this.aXYSYCVY + ", showCloseButton=" + this.eLbhX59K + SMGb.WqdsAdtOYD + this.zDWsfFRp + ", primaryAction=" + this.ivfTYNl + ", secondaryAction=" + this.osx7Pl0E + ", primaryButtonStyle=" + this.dUI84 + ", secondaryButtonStyle=" + this.oZ7qYn + ", isCustomType=" + this.rjljd6i + ", customView=" + this.zPJpxWz + ", customViewWidth=" + this.qLLw0g + ", customViewHeight=" + this.q1ORKN + ", customViewAlignment=" + this.uTIfLNK0 + ", primaryButtonIconPosition=" + this.uYRSwDm + ", secondaryButtonIconPosition=" + this.yxejkub + ", primaryButtonIconDrawable=" + this.mTWLV + ", secondaryButtonIconDrawable=" + this.rJCQt16 + ")";
    }

    public /* synthetic */ CWlPQz9u(String str, String str2, boolean z10, boolean z11, UvR31Td uvR31Td, UvR31Td uvR31Td2, int i10, int i11, boolean z12, View view, int i12, int i13, int i14, int i15, int i16, Integer num, Integer num2, int i17, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i17 & 2) != 0 ? null : str2, (i17 & 4) != 0 ? true : z10, (i17 & 8) != 0 ? false : z11, (i17 & 16) != 0 ? null : uvR31Td, (i17 & 32) != 0 ? null : uvR31Td2, (i17 & 64) != 0 ? 0 : i10, (i17 & 128) != 0 ? 0 : i11, (i17 & 256) != 0 ? false : z12, (i17 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : view, (i17 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? -1 : i12, (i17 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? -2 : i13, (i17 & 4096) != 0 ? 8388611 : i14, (i17 & 8192) != 0 ? 0 : i15, (i17 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) == 0 ? i16 : 0, (32768 & i17) != 0 ? null : num, (i17 & 65536) != 0 ? null : num2);
    }
}
