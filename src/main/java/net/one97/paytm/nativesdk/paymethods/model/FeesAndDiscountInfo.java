package net.one97.paytm.nativesdk.paymethods.model;

import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b&\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bu\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0006\u0012\b\b\u0002\u0010\r\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0006HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0006HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0006HÆ\u0003J\t\u0010'\u001a\u00020\u0006HÆ\u0003J\t\u0010(\u001a\u00020\u0006HÆ\u0003Jw\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u0006HÆ\u0001J\u0013\u0010*\u001a\u00020\u00062\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0011\u0010\f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0011\u0010\r\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0011\u0010\u000e\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015¨\u0006/"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/model/FeesAndDiscountInfo;", "", "convenienceFee", "", "convenienceFeeLabel", "showConvenienceFee", "", "platformFee", "platformFeeLabel", "showPlatformFee", "discount", "discountLabel", "showDiscount", "showAdditionalFee", "showLoader", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZZZ)V", "getConvenienceFee", "()Ljava/lang/String;", "getConvenienceFeeLabel", "getShowConvenienceFee", "()Z", "getPlatformFee", "getPlatformFeeLabel", "getShowPlatformFee", "getDiscount", "getDiscountLabel", "getShowDiscount", "getShowAdditionalFee", "getShowLoader", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FeesAndDiscountInfo {
    public static final int $stable = 0;
    private final String convenienceFee;
    private final String convenienceFeeLabel;
    private final String discount;
    private final String discountLabel;
    private final String platformFee;
    private final String platformFeeLabel;
    private final boolean showAdditionalFee;
    private final boolean showConvenienceFee;
    private final boolean showDiscount;
    private final boolean showLoader;
    private final boolean showPlatformFee;

    public FeesAndDiscountInfo() {
        this(null, null, false, null, null, false, null, null, false, false, false, 2047, null);
    }

    public static /* synthetic */ FeesAndDiscountInfo copy$default(FeesAndDiscountInfo feesAndDiscountInfo, String str, String str2, boolean z10, String str3, String str4, boolean z11, String str5, String str6, boolean z12, boolean z13, boolean z14, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = feesAndDiscountInfo.convenienceFee;
        }
        if ((i10 & 2) != 0) {
            str2 = feesAndDiscountInfo.convenienceFeeLabel;
        }
        if ((i10 & 4) != 0) {
            z10 = feesAndDiscountInfo.showConvenienceFee;
        }
        if ((i10 & 8) != 0) {
            str3 = feesAndDiscountInfo.platformFee;
        }
        if ((i10 & 16) != 0) {
            str4 = feesAndDiscountInfo.platformFeeLabel;
        }
        if ((i10 & 32) != 0) {
            z11 = feesAndDiscountInfo.showPlatformFee;
        }
        if ((i10 & 64) != 0) {
            str5 = feesAndDiscountInfo.discount;
        }
        if ((i10 & 128) != 0) {
            str6 = feesAndDiscountInfo.discountLabel;
        }
        if ((i10 & 256) != 0) {
            z12 = feesAndDiscountInfo.showDiscount;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            z13 = feesAndDiscountInfo.showAdditionalFee;
        }
        if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            z14 = feesAndDiscountInfo.showLoader;
        }
        boolean z15 = z13;
        boolean z16 = z14;
        String str7 = str6;
        boolean z17 = z12;
        boolean z18 = z11;
        String str8 = str5;
        String str9 = str4;
        boolean z19 = z10;
        return feesAndDiscountInfo.copy(str, str2, z19, str3, str9, z18, str8, str7, z17, z15, z16);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getConvenienceFee() {
        return this.convenienceFee;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getShowAdditionalFee() {
        return this.showAdditionalFee;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getShowLoader() {
        return this.showLoader;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getConvenienceFeeLabel() {
        return this.convenienceFeeLabel;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getShowConvenienceFee() {
        return this.showConvenienceFee;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPlatformFee() {
        return this.platformFee;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPlatformFeeLabel() {
        return this.platformFeeLabel;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getShowPlatformFee() {
        return this.showPlatformFee;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDiscount() {
        return this.discount;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getDiscountLabel() {
        return this.discountLabel;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getShowDiscount() {
        return this.showDiscount;
    }

    public final FeesAndDiscountInfo copy(String convenienceFee, String convenienceFeeLabel, boolean showConvenienceFee, String platformFee, String platformFeeLabel, boolean showPlatformFee, String discount, String discountLabel, boolean showDiscount, boolean showAdditionalFee, boolean showLoader) {
        Intrinsics.checkNotNullParameter(convenienceFee, "convenienceFee");
        Intrinsics.checkNotNullParameter(convenienceFeeLabel, "convenienceFeeLabel");
        Intrinsics.checkNotNullParameter(platformFee, "platformFee");
        Intrinsics.checkNotNullParameter(platformFeeLabel, "platformFeeLabel");
        Intrinsics.checkNotNullParameter(discount, "discount");
        Intrinsics.checkNotNullParameter(discountLabel, "discountLabel");
        return new FeesAndDiscountInfo(convenienceFee, convenienceFeeLabel, showConvenienceFee, platformFee, platformFeeLabel, showPlatformFee, discount, discountLabel, showDiscount, showAdditionalFee, showLoader);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeesAndDiscountInfo)) {
            return false;
        }
        FeesAndDiscountInfo feesAndDiscountInfo = (FeesAndDiscountInfo) other;
        return Intrinsics.areEqual(this.convenienceFee, feesAndDiscountInfo.convenienceFee) && Intrinsics.areEqual(this.convenienceFeeLabel, feesAndDiscountInfo.convenienceFeeLabel) && this.showConvenienceFee == feesAndDiscountInfo.showConvenienceFee && Intrinsics.areEqual(this.platformFee, feesAndDiscountInfo.platformFee) && Intrinsics.areEqual(this.platformFeeLabel, feesAndDiscountInfo.platformFeeLabel) && this.showPlatformFee == feesAndDiscountInfo.showPlatformFee && Intrinsics.areEqual(this.discount, feesAndDiscountInfo.discount) && Intrinsics.areEqual(this.discountLabel, feesAndDiscountInfo.discountLabel) && this.showDiscount == feesAndDiscountInfo.showDiscount && this.showAdditionalFee == feesAndDiscountInfo.showAdditionalFee && this.showLoader == feesAndDiscountInfo.showLoader;
    }

    public final String getConvenienceFee() {
        return this.convenienceFee;
    }

    public final String getConvenienceFeeLabel() {
        return this.convenienceFeeLabel;
    }

    public final String getDiscount() {
        return this.discount;
    }

    public final String getDiscountLabel() {
        return this.discountLabel;
    }

    public final String getPlatformFee() {
        return this.platformFee;
    }

    public final String getPlatformFeeLabel() {
        return this.platformFeeLabel;
    }

    public final boolean getShowAdditionalFee() {
        return this.showAdditionalFee;
    }

    public final boolean getShowConvenienceFee() {
        return this.showConvenienceFee;
    }

    public final boolean getShowDiscount() {
        return this.showDiscount;
    }

    public final boolean getShowLoader() {
        return this.showLoader;
    }

    public final boolean getShowPlatformFee() {
        return this.showPlatformFee;
    }

    public int hashCode() {
        return (((((((((((((((((((this.convenienceFee.hashCode() * 31) + this.convenienceFeeLabel.hashCode()) * 31) + Boolean.hashCode(this.showConvenienceFee)) * 31) + this.platformFee.hashCode()) * 31) + this.platformFeeLabel.hashCode()) * 31) + Boolean.hashCode(this.showPlatformFee)) * 31) + this.discount.hashCode()) * 31) + this.discountLabel.hashCode()) * 31) + Boolean.hashCode(this.showDiscount)) * 31) + Boolean.hashCode(this.showAdditionalFee)) * 31) + Boolean.hashCode(this.showLoader);
    }

    public String toString() {
        return "FeesAndDiscountInfo(convenienceFee=" + this.convenienceFee + ", convenienceFeeLabel=" + this.convenienceFeeLabel + ", showConvenienceFee=" + this.showConvenienceFee + ", platformFee=" + this.platformFee + ", platformFeeLabel=" + this.platformFeeLabel + ", showPlatformFee=" + this.showPlatformFee + ", discount=" + this.discount + ", discountLabel=" + this.discountLabel + ", showDiscount=" + this.showDiscount + ", showAdditionalFee=" + this.showAdditionalFee + ", showLoader=" + this.showLoader + ")";
    }

    public FeesAndDiscountInfo(String convenienceFee, String convenienceFeeLabel, boolean z10, String platformFee, String platformFeeLabel, boolean z11, String discount, String discountLabel, boolean z12, boolean z13, boolean z14) {
        Intrinsics.checkNotNullParameter(convenienceFee, "convenienceFee");
        Intrinsics.checkNotNullParameter(convenienceFeeLabel, "convenienceFeeLabel");
        Intrinsics.checkNotNullParameter(platformFee, "platformFee");
        Intrinsics.checkNotNullParameter(platformFeeLabel, "platformFeeLabel");
        Intrinsics.checkNotNullParameter(discount, "discount");
        Intrinsics.checkNotNullParameter(discountLabel, "discountLabel");
        this.convenienceFee = convenienceFee;
        this.convenienceFeeLabel = convenienceFeeLabel;
        this.showConvenienceFee = z10;
        this.platformFee = platformFee;
        this.platformFeeLabel = platformFeeLabel;
        this.showPlatformFee = z11;
        this.discount = discount;
        this.discountLabel = discountLabel;
        this.showDiscount = z12;
        this.showAdditionalFee = z13;
        this.showLoader = z14;
    }

    public /* synthetic */ FeesAndDiscountInfo(String str, String str2, boolean z10, String str3, String str4, boolean z11, String str5, String str6, boolean z12, boolean z13, boolean z14, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? "" : str3, (i10 & 16) != 0 ? "" : str4, (i10 & 32) != 0 ? false : z11, (i10 & 64) != 0 ? "" : str5, (i10 & 128) != 0 ? "" : str6, (i10 & 256) != 0 ? false : z12, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? false : z13, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? false : z14);
    }
}
