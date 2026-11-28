package net.one97.paytm.vipcashback.adapter;

import android.graphics.drawable.Drawable;
import com.paytm.network.utils.RedirectTrail;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.homepage.helper.LE.lqJkkIVotwJU;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class U080F {
    public Integer aXYSYCVY;
    public Integer dUI84;
    public Integer eLbhX59K;
    public Integer eszJ2B0a;
    public Integer ivfTYNl;
    public String mTWLV;
    public String oZ7qYn;
    public String osx7Pl0E;
    public Drawable q1ORKN;
    public String qLLw0g;
    public Integer rjljd6i;
    public String uTIfLNK0;
    public Integer uYRSwDm;
    public VI3TfJlk yxejkub;
    public Float zDWsfFRp;
    public String zPJpxWz;

    public U080F(Integer num, Integer num2, Integer num3, Float f10, Integer num4, String str, Integer num5, String str2, Integer num6, String str3, String str4, Drawable drawable, String str5, Integer num7, VI3TfJlk animationState, String deeplink) {
        Intrinsics.checkNotNullParameter(animationState, "animationState");
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        this.eszJ2B0a = num;
        this.aXYSYCVY = num2;
        this.eLbhX59K = num3;
        this.zDWsfFRp = f10;
        this.ivfTYNl = num4;
        this.osx7Pl0E = str;
        this.dUI84 = num5;
        this.oZ7qYn = str2;
        this.rjljd6i = num6;
        this.zPJpxWz = str3;
        this.qLLw0g = str4;
        this.q1ORKN = drawable;
        this.uTIfLNK0 = str5;
        this.uYRSwDm = num7;
        this.yxejkub = animationState;
        this.mTWLV = deeplink;
    }

    public final void bsO5Vo(Integer num) {
        this.dUI84 = num;
    }

    public final void c1pvtY(Integer num) {
        this.rjljd6i = num;
    }

    public final String dUI84() {
        return this.oZ7qYn;
    }

    public final void eImdmIyv(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mTWLV = str;
    }

    public final VI3TfJlk eLbhX59K() {
        return this.yxejkub;
    }

    public final void eTQUrp(String str) {
        this.qLLw0g = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof U080F)) {
            return false;
        }
        U080F u080f = (U080F) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, u080f.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, u080f.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, u080f.eLbhX59K) && Intrinsics.areEqual((Object) this.zDWsfFRp, (Object) u080f.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, u080f.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, u080f.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, u080f.dUI84) && Intrinsics.areEqual(this.oZ7qYn, u080f.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, u080f.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, u080f.zPJpxWz) && Intrinsics.areEqual(this.qLLw0g, u080f.qLLw0g) && Intrinsics.areEqual(this.q1ORKN, u080f.q1ORKN) && Intrinsics.areEqual(this.uTIfLNK0, u080f.uTIfLNK0) && Intrinsics.areEqual(this.uYRSwDm, u080f.uYRSwDm) && Intrinsics.areEqual(this.yxejkub, u080f.yxejkub) && Intrinsics.areEqual(this.mTWLV, u080f.mTWLV);
    }

    public final U080F eszJ2B0a(Integer num, Integer num2, Integer num3, Float f10, Integer num4, String str, Integer num5, String str2, Integer num6, String str3, String str4, Drawable drawable, String str5, Integer num7, VI3TfJlk animationState, String deeplink) {
        Intrinsics.checkNotNullParameter(animationState, "animationState");
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        return new U080F(num, num2, num3, f10, num4, str, num5, str2, num6, str3, str4, drawable, str5, num7, animationState, deeplink);
    }

    public int hashCode() {
        Integer num = this.eszJ2B0a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.eLbhX59K;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Float f10 = this.zDWsfFRp;
        int iHashCode4 = (iHashCode3 + (f10 == null ? 0 : f10.hashCode())) * 31;
        Integer num4 = this.ivfTYNl;
        int iHashCode5 = (iHashCode4 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str = this.osx7Pl0E;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num5 = this.dUI84;
        int iHashCode7 = (iHashCode6 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str2 = this.oZ7qYn;
        int iHashCode8 = (iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num6 = this.rjljd6i;
        int iHashCode9 = (iHashCode8 + (num6 == null ? 0 : num6.hashCode())) * 31;
        String str3 = this.zPJpxWz;
        int iHashCode10 = (iHashCode9 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.qLLw0g;
        int iHashCode11 = (iHashCode10 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Drawable drawable = this.q1ORKN;
        int iHashCode12 = (iHashCode11 + (drawable == null ? 0 : drawable.hashCode())) * 31;
        String str5 = this.uTIfLNK0;
        int iHashCode13 = (iHashCode12 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num7 = this.uYRSwDm;
        return ((((iHashCode13 + (num7 != null ? num7.hashCode() : 0)) * 31) + this.yxejkub.hashCode()) * 31) + this.mTWLV.hashCode();
    }

    public final String ivfTYNl() {
        return this.osx7Pl0E;
    }

    public final void jAM6dcNA(Integer num) {
        this.eszJ2B0a = num;
    }

    public final void jdF33N(Integer num) {
        this.uYRSwDm = num;
    }

    public final void mK94T(Integer num) {
        this.aXYSYCVY = num;
    }

    public final Integer mTWLV() {
        return this.uYRSwDm;
    }

    public final void n84TFkA9(String str) {
        this.oZ7qYn = str;
    }

    public final void nyeBEo(Integer num) {
        this.eLbhX59K = num;
    }

    public final Integer oZ7qYn() {
        return this.dUI84;
    }

    public final Integer osx7Pl0E() {
        return this.ivfTYNl;
    }

    public final void oyaOvpOs(Integer num) {
        this.ivfTYNl = num;
    }

    public final Integer q1ORKN() {
        return this.aXYSYCVY;
    }

    public final String qLLw0g() {
        return this.mTWLV;
    }

    public final void rJCQt16(VI3TfJlk vI3TfJlk) {
        Intrinsics.checkNotNullParameter(vI3TfJlk, "<set-?>");
        this.yxejkub = vI3TfJlk;
    }

    public final String rjljd6i() {
        return this.zPJpxWz;
    }

    public final void rtsRj(String str) {
        this.osx7Pl0E = str;
    }

    public final void sMxPLer(String str) {
        this.zPJpxWz = str;
    }

    public final String uTIfLNK0() {
        return this.qLLw0g;
    }

    public final Integer uYRSwDm() {
        return this.eLbhX59K;
    }

    public final void wtGiK9b(String str) {
        this.uTIfLNK0 = str;
    }

    public final String yxejkub() {
        return this.uTIfLNK0;
    }

    public final Integer zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public final Integer zPJpxWz() {
        return this.rjljd6i;
    }

    public String toString() {
        return "ScTxnAnimationConfig(backgroundColor=" + this.eszJ2B0a + ", pillBackgroundColor=" + this.aXYSYCVY + ", pillStrokeColor=" + this.eLbhX59K + ", pillCornerRadius=" + this.zDWsfFRp + ", card1Placeholder=" + this.ivfTYNl + ", card1ImageUrl=" + this.osx7Pl0E + ", card2Placeholder=" + this.dUI84 + ", card2ImageUrl=" + this.oZ7qYn + ", card3Placeholder=" + this.rjljd6i + ", card3ImageUrl=" + this.zPJpxWz + lqJkkIVotwJU.lXiBFdHMkl + this.qLLw0g + ", pillBackgroundDrawable=" + this.q1ORKN + ", pillText=" + this.uTIfLNK0 + ", pillTextColor=" + this.uYRSwDm + ", animationState=" + this.yxejkub + ", deeplink=" + this.mTWLV + ")";
    }

    public /* synthetic */ U080F(Integer num, Integer num2, Integer num3, Float f10, Integer num4, String str, Integer num5, String str2, Integer num6, String str3, String str4, Drawable drawable, String str5, Integer num7, VI3TfJlk vI3TfJlk, String str6, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : num2, (i10 & 4) != 0 ? null : num3, (i10 & 8) != 0 ? null : f10, (i10 & 16) != 0 ? null : num4, (i10 & 32) != 0 ? null : str, (i10 & 64) != 0 ? null : num5, (i10 & 128) != 0 ? null : str2, (i10 & 256) != 0 ? null : num6, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str3, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str4, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : drawable, (i10 & 4096) != 0 ? null : str5, (i10 & 8192) != 0 ? null : num7, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? new VI3TfJlk(null, null, 3, null) : vI3TfJlk, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? "" : str6);
    }
}
