package Y2;

import com.paytm.android.chat.view.MenuItem;
import com.paytm.android.chat.view.PayButtonView;
import com.paytm.network.utils.RedirectTrail;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class NUIvmoc implements com.paytm.android.chat.base.JQAVH {
    public static final MY3jR jAM6dcNA = new MY3jR(null);
    public final String aXYSYCVY;
    public final PayButtonView.Type dUI84;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final String ivfTYNl;
    public final boolean mTWLV;
    public final PayButtonView.MY3jR oZ7qYn;
    public final String osx7Pl0E;
    public final boolean q1ORKN;
    public final boolean qLLw0g;
    public final boolean rJCQt16;
    public final boolean rjljd6i;
    public final boolean uTIfLNK0;
    public final boolean uYRSwDm;
    public final MenuItem yxejkub;
    public final boolean zDWsfFRp;
    public final boolean zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final NUIvmoc eszJ2B0a() {
            return new NUIvmoc(null, null, null, false, null, null, null, null, false, false, false, false, false, false, null, false, false, 131071, null);
        }

        public MY3jR() {
        }
    }

    public NUIvmoc(String str, String str2, String str3, boolean z10, String str4, String str5, PayButtonView.Type type, PayButtonView.MY3jR mY3jR, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, MenuItem menuItem, boolean z17, boolean z18) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
        this.eLbhX59K = str3;
        this.zDWsfFRp = z10;
        this.ivfTYNl = str4;
        this.osx7Pl0E = str5;
        this.dUI84 = type;
        this.oZ7qYn = mY3jR;
        this.rjljd6i = z11;
        this.zPJpxWz = z12;
        this.qLLw0g = z13;
        this.q1ORKN = z14;
        this.uTIfLNK0 = z15;
        this.uYRSwDm = z16;
        this.yxejkub = menuItem;
        this.mTWLV = z17;
        this.rJCQt16 = z18;
    }

    public static /* synthetic */ NUIvmoc aXYSYCVY(NUIvmoc nUIvmoc, String str, String str2, String str3, boolean z10, String str4, String str5, PayButtonView.Type type, PayButtonView.MY3jR mY3jR, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, MenuItem menuItem, boolean z17, boolean z18, int i10, Object obj) {
        boolean z19;
        boolean z20;
        String str6 = (i10 & 1) != 0 ? nUIvmoc.eszJ2B0a : str;
        String str7 = (i10 & 2) != 0 ? nUIvmoc.aXYSYCVY : str2;
        String str8 = (i10 & 4) != 0 ? nUIvmoc.eLbhX59K : str3;
        boolean z21 = (i10 & 8) != 0 ? nUIvmoc.zDWsfFRp : z10;
        String str9 = (i10 & 16) != 0 ? nUIvmoc.ivfTYNl : str4;
        String str10 = (i10 & 32) != 0 ? nUIvmoc.osx7Pl0E : str5;
        PayButtonView.Type type2 = (i10 & 64) != 0 ? nUIvmoc.dUI84 : type;
        PayButtonView.MY3jR mY3jR2 = (i10 & 128) != 0 ? nUIvmoc.oZ7qYn : mY3jR;
        boolean z22 = (i10 & 256) != 0 ? nUIvmoc.rjljd6i : z11;
        boolean z23 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? nUIvmoc.zPJpxWz : z12;
        boolean z24 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? nUIvmoc.qLLw0g : z13;
        boolean z25 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? nUIvmoc.q1ORKN : z14;
        boolean z26 = (i10 & 4096) != 0 ? nUIvmoc.uTIfLNK0 : z15;
        boolean z27 = (i10 & 8192) != 0 ? nUIvmoc.uYRSwDm : z16;
        String str11 = str6;
        MenuItem menuItem2 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? nUIvmoc.yxejkub : menuItem;
        boolean z28 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? nUIvmoc.mTWLV : z17;
        if ((i10 & 65536) != 0) {
            z20 = z28;
            z19 = nUIvmoc.rJCQt16;
        } else {
            z19 = z18;
            z20 = z28;
        }
        return nUIvmoc.eszJ2B0a(str11, str7, str8, z21, str9, str10, type2, mY3jR2, z22, z23, z24, z25, z26, z27, menuItem2, z20, z19);
    }

    public final PayButtonView.MY3jR dUI84() {
        return this.oZ7qYn;
    }

    public final String eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NUIvmoc)) {
            return false;
        }
        NUIvmoc nUIvmoc = (NUIvmoc) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, nUIvmoc.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, nUIvmoc.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, nUIvmoc.eLbhX59K) && this.zDWsfFRp == nUIvmoc.zDWsfFRp && Intrinsics.areEqual(this.ivfTYNl, nUIvmoc.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, nUIvmoc.osx7Pl0E) && this.dUI84 == nUIvmoc.dUI84 && this.oZ7qYn == nUIvmoc.oZ7qYn && this.rjljd6i == nUIvmoc.rjljd6i && this.zPJpxWz == nUIvmoc.zPJpxWz && this.qLLw0g == nUIvmoc.qLLw0g && this.q1ORKN == nUIvmoc.q1ORKN && this.uTIfLNK0 == nUIvmoc.uTIfLNK0 && this.uYRSwDm == nUIvmoc.uYRSwDm && Intrinsics.areEqual(this.yxejkub, nUIvmoc.yxejkub) && this.mTWLV == nUIvmoc.mTWLV && this.rJCQt16 == nUIvmoc.rJCQt16;
    }

    public final NUIvmoc eszJ2B0a(String name, String avatarUrl, String initials, boolean z10, String str, String str2, PayButtonView.Type payCtaType, PayButtonView.MY3jR payCtaBackground, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, MenuItem menuItem, boolean z17, boolean z18) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(avatarUrl, "avatarUrl");
        Intrinsics.checkNotNullParameter(initials, "initials");
        Intrinsics.checkNotNullParameter(payCtaType, "payCtaType");
        Intrinsics.checkNotNullParameter(payCtaBackground, "payCtaBackground");
        return new NUIvmoc(name, avatarUrl, initials, z10, str, str2, payCtaType, payCtaBackground, z11, z12, z13, z14, z15, z16, menuItem, z17, z18);
    }

    public int hashCode() {
        int iHashCode = ((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + Boolean.hashCode(this.zDWsfFRp)) * 31;
        String str = this.ivfTYNl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.osx7Pl0E;
        int iHashCode3 = (((((((((((((((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.dUI84.hashCode()) * 31) + this.oZ7qYn.hashCode()) * 31) + Boolean.hashCode(this.rjljd6i)) * 31) + Boolean.hashCode(this.zPJpxWz)) * 31) + Boolean.hashCode(this.qLLw0g)) * 31) + Boolean.hashCode(this.q1ORKN)) * 31) + Boolean.hashCode(this.uTIfLNK0)) * 31) + Boolean.hashCode(this.uYRSwDm)) * 31;
        MenuItem menuItem = this.yxejkub;
        return ((((iHashCode3 + (menuItem != null ? menuItem.hashCode() : 0)) * 31) + Boolean.hashCode(this.mTWLV)) * 31) + Boolean.hashCode(this.rJCQt16);
    }

    public final MenuItem ivfTYNl() {
        return this.yxejkub;
    }

    public final boolean jAM6dcNA() {
        return this.q1ORKN;
    }

    public final boolean mTWLV() {
        return this.rJCQt16;
    }

    public final PayButtonView.Type oZ7qYn() {
        return this.dUI84;
    }

    public final String osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public final boolean q1ORKN() {
        return this.mTWLV;
    }

    public final boolean qLLw0g() {
        return this.uTIfLNK0;
    }

    public final boolean rJCQt16() {
        return this.rjljd6i;
    }

    public final boolean rjljd6i() {
        return this.qLLw0g;
    }

    public final boolean rtsRj() {
        return this.zPJpxWz;
    }

    public String toString() {
        return "ProfileHeaderDetails(name=" + this.eszJ2B0a + ", avatarUrl=" + this.aXYSYCVY + ", initials=" + this.eLbhX59K + ", showPayButton=" + this.zDWsfFRp + ", since=" + this.ivfTYNl + ", subTitle=" + this.osx7Pl0E + ", payCtaType=" + this.dUI84 + ", payCtaBackground=" + this.oZ7qYn + ", isClickablePayButton=" + this.rjljd6i + ", isPayButtonLoading=" + this.zPJpxWz + ", showBusinessPill=" + this.qLLw0g + ", isGroupAdmin=" + this.q1ORKN + ", showChatIcon=" + this.uTIfLNK0 + ", showChannelCTA=" + this.uYRSwDm + ", menuItem=" + this.yxejkub + ", showColoredLines=" + this.mTWLV + ", isBankChat=" + this.rJCQt16 + ")";
    }

    public final boolean uTIfLNK0() {
        return this.zDWsfFRp;
    }

    public final String uYRSwDm() {
        return this.ivfTYNl;
    }

    public final String yxejkub() {
        return this.osx7Pl0E;
    }

    public final String zDWsfFRp() {
        return this.eLbhX59K;
    }

    public final boolean zPJpxWz() {
        return this.uYRSwDm;
    }

    public /* synthetic */ NUIvmoc(String str, String str2, String str3, boolean z10, String str4, String str5, PayButtonView.Type type, PayButtonView.MY3jR mY3jR, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, MenuItem menuItem, boolean z17, boolean z18, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) == 0 ? str3 : "", (i10 & 8) != 0 ? false : z10, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? null : str5, (i10 & 64) != 0 ? PayButtonView.Type.NONE : type, (i10 & 128) != 0 ? PayButtonView.MY3jR.PRIMARY : mY3jR, (i10 & 256) != 0 ? true : z11, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? false : z12, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? false : z13, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? false : z14, (i10 & 4096) != 0 ? false : z15, (i10 & 8192) != 0 ? false : z16, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : menuItem, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? true : z17, (i10 & 65536) != 0 ? false : z18);
    }
}
