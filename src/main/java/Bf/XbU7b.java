package Bf;

import com.paytm.network.utils.RedirectTrail;
import java.util.List;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class XbU7b {
    public static final int mTWLV = 8;
    public final String aXYSYCVY;
    public final String dUI84;
    public final String eLbhX59K;
    public final N1vNRFSd eszJ2B0a;
    public final String ivfTYNl;
    public final boolean oZ7qYn;
    public final String osx7Pl0E;
    public final boolean q1ORKN;
    public final boolean qLLw0g;
    public final List rjljd6i;
    public final String uTIfLNK0;
    public final String uYRSwDm;
    public final MY3jR yxejkub;
    public final String zDWsfFRp;
    public final String zPJpxWz;

    public XbU7b(N1vNRFSd type, String str, String str2, String str3, String subHeaderTitle, String str4, String str5, boolean z10, List buttons, String str6, boolean z11, boolean z12, String str7, String str8, MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(subHeaderTitle, "subHeaderTitle");
        Intrinsics.checkNotNullParameter(buttons, "buttons");
        this.eszJ2B0a = type;
        this.aXYSYCVY = str;
        this.eLbhX59K = str2;
        this.zDWsfFRp = str3;
        this.ivfTYNl = subHeaderTitle;
        this.osx7Pl0E = str4;
        this.dUI84 = str5;
        this.oZ7qYn = z10;
        this.rjljd6i = buttons;
        this.zPJpxWz = str6;
        this.qLLw0g = z11;
        this.q1ORKN = z12;
        this.uTIfLNK0 = str7;
        this.uYRSwDm = str8;
        this.yxejkub = mY3jR;
    }

    public final String aXYSYCVY() {
        return this.uYRSwDm;
    }

    public final String dUI84() {
        return this.osx7Pl0E;
    }

    public final MY3jR eLbhX59K() {
        return this.yxejkub;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XbU7b)) {
            return false;
        }
        XbU7b xbU7b = (XbU7b) obj;
        return this.eszJ2B0a == xbU7b.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, xbU7b.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, xbU7b.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, xbU7b.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, xbU7b.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, xbU7b.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, xbU7b.dUI84) && this.oZ7qYn == xbU7b.oZ7qYn && Intrinsics.areEqual(this.rjljd6i, xbU7b.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, xbU7b.zPJpxWz) && this.qLLw0g == xbU7b.qLLw0g && this.q1ORKN == xbU7b.q1ORKN && Intrinsics.areEqual(this.uTIfLNK0, xbU7b.uTIfLNK0) && Intrinsics.areEqual(this.uYRSwDm, xbU7b.uYRSwDm) && Intrinsics.areEqual(this.yxejkub, xbU7b.yxejkub);
    }

    public final XbU7b eszJ2B0a(N1vNRFSd type, String str, String str2, String str3, String subHeaderTitle, String str4, String str5, boolean z10, List buttons, String str6, boolean z11, boolean z12, String str7, String str8, MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(subHeaderTitle, "subHeaderTitle");
        Intrinsics.checkNotNullParameter(buttons, "buttons");
        return new XbU7b(type, str, str2, str3, subHeaderTitle, str4, str5, z10, buttons, str6, z11, z12, str7, str8, mY3jR);
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        String str = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.eLbhX59K;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.zDWsfFRp;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.ivfTYNl.hashCode()) * 31;
        String str4 = this.osx7Pl0E;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.dUI84;
        int iHashCode6 = (((((iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31) + Boolean.hashCode(this.oZ7qYn)) * 31) + this.rjljd6i.hashCode()) * 31;
        String str6 = this.zPJpxWz;
        int iHashCode7 = (((((iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31) + Boolean.hashCode(this.qLLw0g)) * 31) + Boolean.hashCode(this.q1ORKN)) * 31;
        String str7 = this.uTIfLNK0;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.uYRSwDm;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        MY3jR mY3jR = this.yxejkub;
        return iHashCode9 + (mY3jR != null ? mY3jR.hashCode() : 0);
    }

    public final List ivfTYNl() {
        return this.rjljd6i;
    }

    public final boolean mTWLV() {
        return this.oZ7qYn;
    }

    public final String oZ7qYn() {
        return this.aXYSYCVY;
    }

    public final String osx7Pl0E() {
        return this.dUI84;
    }

    public final boolean q1ORKN() {
        return this.qLLw0g;
    }

    public final boolean qLLw0g() {
        return this.q1ORKN;
    }

    public final String rjljd6i() {
        return this.zPJpxWz;
    }

    public String toString() {
        return "PaytmProtectKMMUiModel(type=" + this.eszJ2B0a + ", headerTitle=" + this.aXYSYCVY + ", warningResource=" + this.eLbhX59K + ", background=" + this.zDWsfFRp + ", subHeaderTitle=" + this.ivfTYNl + ", description=" + this.osx7Pl0E + ", checkBoxTitle=" + this.dUI84 + ", isDefaultCheckBoxState=" + this.oZ7qYn + ", buttons=" + this.rjljd6i + ", lottieAnimationUrl=" + this.zPJpxWz + ", showTimer=" + this.qLLw0g + ", showCloseButton=" + this.q1ORKN + ", packageName=" + this.uTIfLNK0 + ", accessibilityAppDisplayName=" + this.uYRSwDm + ", accessibilityAppIconPngBytes=" + this.yxejkub + ")";
    }

    public final String uTIfLNK0() {
        return this.ivfTYNl;
    }

    public final N1vNRFSd uYRSwDm() {
        return this.eszJ2B0a;
    }

    public final String yxejkub() {
        return this.eLbhX59K;
    }

    public final String zDWsfFRp() {
        return this.zDWsfFRp;
    }

    public final String zPJpxWz() {
        return this.uTIfLNK0;
    }

    public /* synthetic */ XbU7b(N1vNRFSd n1vNRFSd, String str, String str2, String str3, String str4, String str5, String str6, boolean z10, List list, String str7, boolean z11, boolean z12, String str8, String str9, MY3jR mY3jR, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(n1vNRFSd, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, str4, (i10 & 32) != 0 ? null : str5, (i10 & 64) != 0 ? null : str6, (i10 & 128) != 0 ? false : z10, list, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str7, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? false : z11, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? false : z12, (i10 & 4096) != 0 ? null : str8, (i10 & 8192) != 0 ? null : str9, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : mY3jR);
    }
}
