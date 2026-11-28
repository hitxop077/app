package net.one97.paytm.nativesdk.paymethods.model;

import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.showCode.ShowCodePushModel;
import net.one97.paytm.common.entity.wallet.CJRQRScanResultModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b*\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u009f\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0006HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\tHÆ\u0003J\t\u0010.\u001a\u00020\tHÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\t\u00103\u001a\u00020\u0011HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0011HÆ\u0003J\t\u00106\u001a\u00020\u0011HÆ\u0003J\t\u00107\u001a\u00020\u0011HÆ\u0003J¡\u0001\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u0011HÆ\u0001J\u0013\u00109\u001a\u00020\u00112\b\u0010:\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010;\u001a\u00020<HÖ\u0001J\t\u0010=\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0019R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0019R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0019R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010&R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0019R\u0011\u0010\u0013\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010&R\u0011\u0010\u0014\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010&R\u0011\u0010\u0015\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b(\u0010&¨\u0006>"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/model/ToolbarUiState;", "", "merchantName", "", ShowCodePushModel.SCPM_MERCHANT_LOGO_URL, "feesAndDiscountInfo", "Lnet/one97/paytm/nativesdk/paymethods/model/FeesAndDiscountInfo;", CJRQRScanResultModel.KEY_TOTAL_AMOUNT, "totalAmountValue", "", "totalFeesValue", "linkDescription", "titleText", "purposeOfPaymentText", SFMiYa.AUTOMATIC_SUBSCRIPTION_INFO, "Lnet/one97/paytm/nativesdk/paymethods/model/SubscriptionInfo;", "isMandate", "", "actualAmount", "isSubscriptionFlow", "isFeeFetchedForDefaultInstrument", "hasFirstLoaderRun", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/nativesdk/paymethods/model/FeesAndDiscountInfo;Ljava/lang/String;DDLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/nativesdk/paymethods/model/SubscriptionInfo;ZLjava/lang/String;ZZZ)V", "getMerchantName", "()Ljava/lang/String;", "getMerchantLogoUrl", "getFeesAndDiscountInfo", "()Lnet/one97/paytm/nativesdk/paymethods/model/FeesAndDiscountInfo;", "getTotalAmount", "getTotalAmountValue", "()D", "getTotalFeesValue", "getLinkDescription", "getTitleText", "getPurposeOfPaymentText", "getSubscriptionInfo", "()Lnet/one97/paytm/nativesdk/paymethods/model/SubscriptionInfo;", "()Z", "getActualAmount", "getHasFirstLoaderRun", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ToolbarUiState {
    public static final int $stable = 0;
    private final String actualAmount;
    private final FeesAndDiscountInfo feesAndDiscountInfo;
    private final boolean hasFirstLoaderRun;
    private final boolean isFeeFetchedForDefaultInstrument;
    private final boolean isMandate;
    private final boolean isSubscriptionFlow;
    private final String linkDescription;
    private final String merchantLogoUrl;
    private final String merchantName;
    private final String purposeOfPaymentText;
    private final SubscriptionInfo subscriptionInfo;
    private final String titleText;
    private final String totalAmount;
    private final double totalAmountValue;
    private final double totalFeesValue;

    public ToolbarUiState() {
        this(null, null, null, null, 0.0d, 0.0d, null, null, null, null, false, null, false, false, false, 32767, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMerchantName() {
        return this.merchantName;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final SubscriptionInfo getSubscriptionInfo() {
        return this.subscriptionInfo;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getIsMandate() {
        return this.isMandate;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getActualAmount() {
        return this.actualAmount;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getIsSubscriptionFlow() {
        return this.isSubscriptionFlow;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getIsFeeFetchedForDefaultInstrument() {
        return this.isFeeFetchedForDefaultInstrument;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getHasFirstLoaderRun() {
        return this.hasFirstLoaderRun;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMerchantLogoUrl() {
        return this.merchantLogoUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final FeesAndDiscountInfo getFeesAndDiscountInfo() {
        return this.feesAndDiscountInfo;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTotalAmount() {
        return this.totalAmount;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getTotalAmountValue() {
        return this.totalAmountValue;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final double getTotalFeesValue() {
        return this.totalFeesValue;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getLinkDescription() {
        return this.linkDescription;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getTitleText() {
        return this.titleText;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPurposeOfPaymentText() {
        return this.purposeOfPaymentText;
    }

    public final ToolbarUiState copy(String merchantName, String merchantLogoUrl, FeesAndDiscountInfo feesAndDiscountInfo, String totalAmount, double totalAmountValue, double totalFeesValue, String linkDescription, String titleText, String purposeOfPaymentText, SubscriptionInfo subscriptionInfo, boolean isMandate, String actualAmount, boolean isSubscriptionFlow, boolean isFeeFetchedForDefaultInstrument, boolean hasFirstLoaderRun) {
        Intrinsics.checkNotNullParameter(merchantName, "merchantName");
        Intrinsics.checkNotNullParameter(merchantLogoUrl, "merchantLogoUrl");
        Intrinsics.checkNotNullParameter(feesAndDiscountInfo, "feesAndDiscountInfo");
        Intrinsics.checkNotNullParameter(totalAmount, "totalAmount");
        Intrinsics.checkNotNullParameter(linkDescription, "linkDescription");
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        Intrinsics.checkNotNullParameter(purposeOfPaymentText, "purposeOfPaymentText");
        Intrinsics.checkNotNullParameter(actualAmount, "actualAmount");
        return new ToolbarUiState(merchantName, merchantLogoUrl, feesAndDiscountInfo, totalAmount, totalAmountValue, totalFeesValue, linkDescription, titleText, purposeOfPaymentText, subscriptionInfo, isMandate, actualAmount, isSubscriptionFlow, isFeeFetchedForDefaultInstrument, hasFirstLoaderRun);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ToolbarUiState)) {
            return false;
        }
        ToolbarUiState toolbarUiState = (ToolbarUiState) other;
        return Intrinsics.areEqual(this.merchantName, toolbarUiState.merchantName) && Intrinsics.areEqual(this.merchantLogoUrl, toolbarUiState.merchantLogoUrl) && Intrinsics.areEqual(this.feesAndDiscountInfo, toolbarUiState.feesAndDiscountInfo) && Intrinsics.areEqual(this.totalAmount, toolbarUiState.totalAmount) && Double.compare(this.totalAmountValue, toolbarUiState.totalAmountValue) == 0 && Double.compare(this.totalFeesValue, toolbarUiState.totalFeesValue) == 0 && Intrinsics.areEqual(this.linkDescription, toolbarUiState.linkDescription) && Intrinsics.areEqual(this.titleText, toolbarUiState.titleText) && Intrinsics.areEqual(this.purposeOfPaymentText, toolbarUiState.purposeOfPaymentText) && Intrinsics.areEqual(this.subscriptionInfo, toolbarUiState.subscriptionInfo) && this.isMandate == toolbarUiState.isMandate && Intrinsics.areEqual(this.actualAmount, toolbarUiState.actualAmount) && this.isSubscriptionFlow == toolbarUiState.isSubscriptionFlow && this.isFeeFetchedForDefaultInstrument == toolbarUiState.isFeeFetchedForDefaultInstrument && this.hasFirstLoaderRun == toolbarUiState.hasFirstLoaderRun;
    }

    public final String getActualAmount() {
        return this.actualAmount;
    }

    public final FeesAndDiscountInfo getFeesAndDiscountInfo() {
        return this.feesAndDiscountInfo;
    }

    public final boolean getHasFirstLoaderRun() {
        return this.hasFirstLoaderRun;
    }

    public final String getLinkDescription() {
        return this.linkDescription;
    }

    public final String getMerchantLogoUrl() {
        return this.merchantLogoUrl;
    }

    public final String getMerchantName() {
        return this.merchantName;
    }

    public final String getPurposeOfPaymentText() {
        return this.purposeOfPaymentText;
    }

    public final SubscriptionInfo getSubscriptionInfo() {
        return this.subscriptionInfo;
    }

    public final String getTitleText() {
        return this.titleText;
    }

    public final String getTotalAmount() {
        return this.totalAmount;
    }

    public final double getTotalAmountValue() {
        return this.totalAmountValue;
    }

    public final double getTotalFeesValue() {
        return this.totalFeesValue;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((this.merchantName.hashCode() * 31) + this.merchantLogoUrl.hashCode()) * 31) + this.feesAndDiscountInfo.hashCode()) * 31) + this.totalAmount.hashCode()) * 31) + Double.hashCode(this.totalAmountValue)) * 31) + Double.hashCode(this.totalFeesValue)) * 31) + this.linkDescription.hashCode()) * 31) + this.titleText.hashCode()) * 31) + this.purposeOfPaymentText.hashCode()) * 31;
        SubscriptionInfo subscriptionInfo = this.subscriptionInfo;
        return ((((((((((iHashCode + (subscriptionInfo == null ? 0 : subscriptionInfo.hashCode())) * 31) + Boolean.hashCode(this.isMandate)) * 31) + this.actualAmount.hashCode()) * 31) + Boolean.hashCode(this.isSubscriptionFlow)) * 31) + Boolean.hashCode(this.isFeeFetchedForDefaultInstrument)) * 31) + Boolean.hashCode(this.hasFirstLoaderRun);
    }

    public final boolean isFeeFetchedForDefaultInstrument() {
        return this.isFeeFetchedForDefaultInstrument;
    }

    public final boolean isMandate() {
        return this.isMandate;
    }

    public final boolean isSubscriptionFlow() {
        return this.isSubscriptionFlow;
    }

    public String toString() {
        return "ToolbarUiState(merchantName=" + this.merchantName + ", merchantLogoUrl=" + this.merchantLogoUrl + ", feesAndDiscountInfo=" + this.feesAndDiscountInfo + ", totalAmount=" + this.totalAmount + ", totalAmountValue=" + this.totalAmountValue + ", totalFeesValue=" + this.totalFeesValue + ", linkDescription=" + this.linkDescription + ", titleText=" + this.titleText + ", purposeOfPaymentText=" + this.purposeOfPaymentText + ", subscriptionInfo=" + this.subscriptionInfo + ", isMandate=" + this.isMandate + ", actualAmount=" + this.actualAmount + ", isSubscriptionFlow=" + this.isSubscriptionFlow + ", isFeeFetchedForDefaultInstrument=" + this.isFeeFetchedForDefaultInstrument + ", hasFirstLoaderRun=" + this.hasFirstLoaderRun + ")";
    }

    public ToolbarUiState(String merchantName, String merchantLogoUrl, FeesAndDiscountInfo feesAndDiscountInfo, String totalAmount, double d10, double d11, String linkDescription, String titleText, String purposeOfPaymentText, SubscriptionInfo subscriptionInfo, boolean z10, String actualAmount, boolean z11, boolean z12, boolean z13) {
        Intrinsics.checkNotNullParameter(merchantName, "merchantName");
        Intrinsics.checkNotNullParameter(merchantLogoUrl, "merchantLogoUrl");
        Intrinsics.checkNotNullParameter(feesAndDiscountInfo, "feesAndDiscountInfo");
        Intrinsics.checkNotNullParameter(totalAmount, "totalAmount");
        Intrinsics.checkNotNullParameter(linkDescription, "linkDescription");
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        Intrinsics.checkNotNullParameter(purposeOfPaymentText, "purposeOfPaymentText");
        Intrinsics.checkNotNullParameter(actualAmount, "actualAmount");
        this.merchantName = merchantName;
        this.merchantLogoUrl = merchantLogoUrl;
        this.feesAndDiscountInfo = feesAndDiscountInfo;
        this.totalAmount = totalAmount;
        this.totalAmountValue = d10;
        this.totalFeesValue = d11;
        this.linkDescription = linkDescription;
        this.titleText = titleText;
        this.purposeOfPaymentText = purposeOfPaymentText;
        this.subscriptionInfo = subscriptionInfo;
        this.isMandate = z10;
        this.actualAmount = actualAmount;
        this.isSubscriptionFlow = z11;
        this.isFeeFetchedForDefaultInstrument = z12;
        this.hasFirstLoaderRun = z13;
    }

    public /* synthetic */ ToolbarUiState(String str, String str2, FeesAndDiscountInfo feesAndDiscountInfo, String str3, double d10, double d11, String str4, String str5, String str6, SubscriptionInfo subscriptionInfo, boolean z10, String str7, boolean z11, boolean z12, boolean z13, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? new FeesAndDiscountInfo(null, null, false, null, null, false, null, null, false, false, false, 2047, null) : feesAndDiscountInfo, (i10 & 8) != 0 ? "" : str3, (i10 & 16) != 0 ? 0.0d : d10, (i10 & 32) == 0 ? d11 : 0.0d, (i10 & 64) != 0 ? "" : str4, (i10 & 128) != 0 ? "" : str5, (i10 & 256) != 0 ? "" : str6, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : subscriptionInfo, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? false : z10, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) == 0 ? str7 : "", (i10 & 4096) != 0 ? false : z11, (i10 & 8192) != 0 ? false : z12, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? false : z13);
    }
}
