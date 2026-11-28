package D4;

import android.graphics.Bitmap;
import com.paytm.android.pd.tobank.states.ComposeList;
import com.paytm.network.utils.RedirectTrail;
import kotlin.collections.CollectionsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class XbU7b {
    public final String aXYSYCVY;
    public final boolean bsO5Vo;
    public final ComposeList c1pvtY;
    public final boolean dUI84;
    public final boolean eImdmIyv;
    public final String eLbhX59K;
    public final boolean eszJ2B0a;
    public final Bitmap ivfTYNl;
    public final long jAM6dcNA;
    public final String mTWLV;
    public final boolean n84TFkA9;
    public final boolean oZ7qYn;
    public final boolean osx7Pl0E;
    public final boolean oyaOvpOs;
    public final String q1ORKN;
    public final MY3jR qLLw0g;
    public final String rJCQt16;
    public final boolean rjljd6i;
    public final String rtsRj;
    public final String sMxPLer;
    public final String uTIfLNK0;
    public final String uYRSwDm;
    public final W7Cnq5 yxejkub;
    public final String zDWsfFRp;
    public final boolean zPJpxWz;

    public XbU7b(boolean z10, String title, String subtitle, String imageUrl, Bitmap bitmap, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, MY3jR bankData, String shareCtaText, String addQrCtaText, String addQrDeeplink, W7Cnq5 receiveMoneyData, String flipAnimationUrl, String tickAnimationUrl, long j10, String shareIntentText, boolean z16, boolean z17, boolean z18, String str, ComposeList backGroundGradient, boolean z19) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(bankData, "bankData");
        Intrinsics.checkNotNullParameter(shareCtaText, "shareCtaText");
        Intrinsics.checkNotNullParameter(addQrCtaText, "addQrCtaText");
        Intrinsics.checkNotNullParameter(addQrDeeplink, "addQrDeeplink");
        Intrinsics.checkNotNullParameter(receiveMoneyData, "receiveMoneyData");
        Intrinsics.checkNotNullParameter(flipAnimationUrl, "flipAnimationUrl");
        Intrinsics.checkNotNullParameter(tickAnimationUrl, "tickAnimationUrl");
        Intrinsics.checkNotNullParameter(shareIntentText, "shareIntentText");
        Intrinsics.checkNotNullParameter(backGroundGradient, "backGroundGradient");
        this.eszJ2B0a = z10;
        this.aXYSYCVY = title;
        this.eLbhX59K = subtitle;
        this.zDWsfFRp = imageUrl;
        this.ivfTYNl = bitmap;
        this.osx7Pl0E = z11;
        this.dUI84 = z12;
        this.oZ7qYn = z13;
        this.rjljd6i = z14;
        this.zPJpxWz = z15;
        this.qLLw0g = bankData;
        this.q1ORKN = shareCtaText;
        this.uTIfLNK0 = addQrCtaText;
        this.uYRSwDm = addQrDeeplink;
        this.yxejkub = receiveMoneyData;
        this.mTWLV = flipAnimationUrl;
        this.rJCQt16 = tickAnimationUrl;
        this.jAM6dcNA = j10;
        this.rtsRj = shareIntentText;
        this.oyaOvpOs = z16;
        this.n84TFkA9 = z17;
        this.bsO5Vo = z18;
        this.sMxPLer = str;
        this.c1pvtY = backGroundGradient;
        this.eImdmIyv = z19;
    }

    public static /* synthetic */ XbU7b aXYSYCVY(XbU7b xbU7b, boolean z10, String str, String str2, String str3, Bitmap bitmap, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, MY3jR mY3jR, String str4, String str5, String str6, W7Cnq5 w7Cnq5, String str7, String str8, long j10, String str9, boolean z16, boolean z17, boolean z18, String str10, ComposeList composeList, boolean z19, int i10, Object obj) {
        boolean z20;
        ComposeList composeList2;
        boolean z21 = (i10 & 1) != 0 ? xbU7b.eszJ2B0a : z10;
        String str11 = (i10 & 2) != 0 ? xbU7b.aXYSYCVY : str;
        String str12 = (i10 & 4) != 0 ? xbU7b.eLbhX59K : str2;
        String str13 = (i10 & 8) != 0 ? xbU7b.zDWsfFRp : str3;
        Bitmap bitmap2 = (i10 & 16) != 0 ? xbU7b.ivfTYNl : bitmap;
        boolean z22 = (i10 & 32) != 0 ? xbU7b.osx7Pl0E : z11;
        boolean z23 = (i10 & 64) != 0 ? xbU7b.dUI84 : z12;
        boolean z24 = (i10 & 128) != 0 ? xbU7b.oZ7qYn : z13;
        boolean z25 = (i10 & 256) != 0 ? xbU7b.rjljd6i : z14;
        boolean z26 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? xbU7b.zPJpxWz : z15;
        MY3jR mY3jR2 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? xbU7b.qLLw0g : mY3jR;
        String str14 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? xbU7b.q1ORKN : str4;
        String str15 = (i10 & 4096) != 0 ? xbU7b.uTIfLNK0 : str5;
        String str16 = (i10 & 8192) != 0 ? xbU7b.uYRSwDm : str6;
        boolean z27 = z21;
        W7Cnq5 w7Cnq6 = (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? xbU7b.yxejkub : w7Cnq5;
        String str17 = (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? xbU7b.mTWLV : str7;
        String str18 = (i10 & 65536) != 0 ? xbU7b.rJCQt16 : str8;
        W7Cnq5 w7Cnq7 = w7Cnq6;
        long j11 = (i10 & 131072) != 0 ? xbU7b.jAM6dcNA : j10;
        String str19 = (i10 & 262144) != 0 ? xbU7b.rtsRj : str9;
        boolean z28 = (i10 & 524288) != 0 ? xbU7b.oyaOvpOs : z16;
        String str20 = str19;
        boolean z29 = (i10 & 1048576) != 0 ? xbU7b.n84TFkA9 : z17;
        boolean z30 = (i10 & 2097152) != 0 ? xbU7b.bsO5Vo : z18;
        String str21 = (i10 & 4194304) != 0 ? xbU7b.sMxPLer : str10;
        ComposeList composeList3 = (i10 & 8388608) != 0 ? xbU7b.c1pvtY : composeList;
        if ((i10 & 16777216) != 0) {
            composeList2 = composeList3;
            z20 = xbU7b.eImdmIyv;
        } else {
            z20 = z19;
            composeList2 = composeList3;
        }
        return xbU7b.eszJ2B0a(z27, str11, str12, str13, bitmap2, z22, z23, z24, z25, z26, mY3jR2, str14, str15, str16, w7Cnq7, str17, str18, j11, str20, z28, z29, z30, str21, composeList2, z20);
    }

    public final String bsO5Vo() {
        return this.rJCQt16;
    }

    public final boolean c1pvtY() {
        return this.eImdmIyv;
    }

    public final MY3jR dUI84() {
        return this.qLLw0g;
    }

    public final boolean eImdmIyv() {
        return this.eszJ2B0a;
    }

    public final String eLbhX59K() {
        return this.uTIfLNK0;
    }

    public final boolean eTQUrp() {
        return this.oyaOvpOs;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XbU7b)) {
            return false;
        }
        XbU7b xbU7b = (XbU7b) obj;
        return this.eszJ2B0a == xbU7b.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, xbU7b.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, xbU7b.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, xbU7b.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, xbU7b.ivfTYNl) && this.osx7Pl0E == xbU7b.osx7Pl0E && this.dUI84 == xbU7b.dUI84 && this.oZ7qYn == xbU7b.oZ7qYn && this.rjljd6i == xbU7b.rjljd6i && this.zPJpxWz == xbU7b.zPJpxWz && Intrinsics.areEqual(this.qLLw0g, xbU7b.qLLw0g) && Intrinsics.areEqual(this.q1ORKN, xbU7b.q1ORKN) && Intrinsics.areEqual(this.uTIfLNK0, xbU7b.uTIfLNK0) && Intrinsics.areEqual(this.uYRSwDm, xbU7b.uYRSwDm) && Intrinsics.areEqual(this.yxejkub, xbU7b.yxejkub) && Intrinsics.areEqual(this.mTWLV, xbU7b.mTWLV) && Intrinsics.areEqual(this.rJCQt16, xbU7b.rJCQt16) && this.jAM6dcNA == xbU7b.jAM6dcNA && Intrinsics.areEqual(this.rtsRj, xbU7b.rtsRj) && this.oyaOvpOs == xbU7b.oyaOvpOs && this.n84TFkA9 == xbU7b.n84TFkA9 && this.bsO5Vo == xbU7b.bsO5Vo && Intrinsics.areEqual(this.sMxPLer, xbU7b.sMxPLer) && Intrinsics.areEqual(this.c1pvtY, xbU7b.c1pvtY) && this.eImdmIyv == xbU7b.eImdmIyv;
    }

    public final XbU7b eszJ2B0a(boolean z10, String title, String subtitle, String imageUrl, Bitmap bitmap, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, MY3jR bankData, String shareCtaText, String addQrCtaText, String addQrDeeplink, W7Cnq5 receiveMoneyData, String flipAnimationUrl, String tickAnimationUrl, long j10, String shareIntentText, boolean z16, boolean z17, boolean z18, String str, ComposeList backGroundGradient, boolean z19) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(bankData, "bankData");
        Intrinsics.checkNotNullParameter(shareCtaText, "shareCtaText");
        Intrinsics.checkNotNullParameter(addQrCtaText, "addQrCtaText");
        Intrinsics.checkNotNullParameter(addQrDeeplink, "addQrDeeplink");
        Intrinsics.checkNotNullParameter(receiveMoneyData, "receiveMoneyData");
        Intrinsics.checkNotNullParameter(flipAnimationUrl, "flipAnimationUrl");
        Intrinsics.checkNotNullParameter(tickAnimationUrl, "tickAnimationUrl");
        Intrinsics.checkNotNullParameter(shareIntentText, "shareIntentText");
        Intrinsics.checkNotNullParameter(backGroundGradient, "backGroundGradient");
        return new XbU7b(z10, title, subtitle, imageUrl, bitmap, z11, z12, z13, z14, z15, bankData, shareCtaText, addQrCtaText, addQrDeeplink, receiveMoneyData, flipAnimationUrl, tickAnimationUrl, j10, shareIntentText, z16, z17, z18, str, backGroundGradient, z19);
    }

    public int hashCode() {
        int iHashCode = ((((((Boolean.hashCode(this.eszJ2B0a) * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31;
        Bitmap bitmap = this.ivfTYNl;
        int iHashCode2 = (((((((((((((((((((((((((((((((((((iHashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31) + Boolean.hashCode(this.osx7Pl0E)) * 31) + Boolean.hashCode(this.dUI84)) * 31) + Boolean.hashCode(this.oZ7qYn)) * 31) + Boolean.hashCode(this.rjljd6i)) * 31) + Boolean.hashCode(this.zPJpxWz)) * 31) + this.qLLw0g.hashCode()) * 31) + this.q1ORKN.hashCode()) * 31) + this.uTIfLNK0.hashCode()) * 31) + this.uYRSwDm.hashCode()) * 31) + this.yxejkub.hashCode()) * 31) + this.mTWLV.hashCode()) * 31) + this.rJCQt16.hashCode()) * 31) + Long.hashCode(this.jAM6dcNA)) * 31) + this.rtsRj.hashCode()) * 31) + Boolean.hashCode(this.oyaOvpOs)) * 31) + Boolean.hashCode(this.n84TFkA9)) * 31) + Boolean.hashCode(this.bsO5Vo)) * 31;
        String str = this.sMxPLer;
        return ((((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + this.c1pvtY.hashCode()) * 31) + Boolean.hashCode(this.eImdmIyv);
    }

    public final long ivfTYNl() {
        return this.jAM6dcNA;
    }

    public final String jAM6dcNA() {
        return this.q1ORKN;
    }

    public final boolean mK94T() {
        return this.bsO5Vo;
    }

    public final Bitmap mTWLV() {
        return this.ivfTYNl;
    }

    public final String n84TFkA9() {
        return this.eLbhX59K;
    }

    public final boolean oZ7qYn() {
        return this.zPJpxWz;
    }

    public final ComposeList osx7Pl0E() {
        return this.c1pvtY;
    }

    public final boolean oyaOvpOs() {
        return this.n84TFkA9;
    }

    public final boolean q1ORKN() {
        return this.rjljd6i;
    }

    public final boolean qLLw0g() {
        return this.dUI84;
    }

    public final W7Cnq5 rJCQt16() {
        return this.yxejkub;
    }

    public final boolean rjljd6i() {
        return this.osx7Pl0E;
    }

    public final String rtsRj() {
        return this.rtsRj;
    }

    public final String sMxPLer() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return "QRHolderData(isGoldenQr=" + this.eszJ2B0a + ", title=" + this.aXYSYCVY + ", subtitle=" + this.eLbhX59K + ", imageUrl=" + this.zDWsfFRp + ", qrImage=" + this.ivfTYNl + ", canShowBankData=" + this.osx7Pl0E + ", canShowQr=" + this.dUI84 + ", canShowCampaignExpiryTimer=" + this.oZ7qYn + ", canShowShareCTA=" + this.rjljd6i + ", canShowAddQRCTA=" + this.zPJpxWz + ", bankData=" + this.qLLw0g + ", shareCtaText=" + this.q1ORKN + ", addQrCtaText=" + this.uTIfLNK0 + ", addQrDeeplink=" + this.uYRSwDm + ", receiveMoneyData=" + this.yxejkub + ", flipAnimationUrl=" + this.mTWLV + ", tickAnimationUrl=" + this.rJCQt16 + ", autoFlipDuration=" + this.jAM6dcNA + ", shareIntentText=" + this.rtsRj + ", isUpiUser=" + this.oyaOvpOs + ", showRetry=" + this.n84TFkA9 + ", isLoading=" + this.bsO5Vo + ", goldenQrCampaignExpiryDate=" + this.sMxPLer + ", backGroundGradient=" + this.c1pvtY + ", isFromCachedResponse=" + this.eImdmIyv + ")";
    }

    public final String uTIfLNK0() {
        return this.mTWLV;
    }

    public final String uYRSwDm() {
        return this.sMxPLer;
    }

    public final String yxejkub() {
        return this.zDWsfFRp;
    }

    public final String zDWsfFRp() {
        return this.uYRSwDm;
    }

    public final boolean zPJpxWz() {
        return this.oZ7qYn;
    }

    public /* synthetic */ XbU7b(boolean z10, String str, String str2, String str3, Bitmap bitmap, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, MY3jR mY3jR, String str4, String str5, String str6, W7Cnq5 w7Cnq5, String str7, String str8, long j10, String str9, boolean z16, boolean z17, boolean z18, String str10, ComposeList composeList, boolean z19, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? "" : str, (i10 & 4) != 0 ? "" : str2, (i10 & 8) != 0 ? "" : str3, (i10 & 16) != 0 ? null : bitmap, (i10 & 32) != 0 ? false : z11, (i10 & 64) != 0 ? false : z12, (i10 & 128) != 0 ? false : z13, (i10 & 256) != 0 ? false : z14, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? false : z15, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? new MY3jR("", "", "", Boolean.FALSE, "", false) : mY3jR, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? "" : str4, (i10 & 4096) != 0 ? "" : str5, (i10 & 8192) != 0 ? "" : str6, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? new W7Cnq5(null, null, null, null, 15, null) : w7Cnq5, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? "" : str7, (i10 & 65536) != 0 ? "" : str8, (i10 & 131072) != 0 ? 0L : j10, (i10 & 262144) == 0 ? str9 : "", (i10 & 524288) != 0 ? true : z16, (i10 & 1048576) != 0 ? false : z17, (i10 & 2097152) != 0 ? true : z18, (i10 & 4194304) != 0 ? null : str10, (i10 & 8388608) != 0 ? ComposeList.INSTANCE.eszJ2B0a(CollectionsKt.emptyList()) : composeList, (i10 & 16777216) != 0 ? true : z19);
    }
}
