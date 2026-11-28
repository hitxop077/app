package net.one97.paytm.nativesdk.common.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b3\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B§\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0016\u0010\u0017J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u00100\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u001dJ\u000b\u00101\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0010\u00102\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\"J\u0010\u00103\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\"J\u000b\u00104\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0005HÆ\u0003JÂ\u0001\u0010<\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010=J\u0013\u0010>\u001a\u00020\b2\b\u0010?\u001a\u0004\u0018\u00010@HÖ\u0003J\t\u0010A\u001a\u00020BHÖ\u0001J\t\u0010C\u001a\u00020\u0005HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u001a\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u0007\u0010\u001dR\u0018\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"R\u001a\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010#\u001a\u0004\b$\u0010\"R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001bR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001bR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001bR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001bR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001bR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001bR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001bR\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001b¨\u0006D"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/VerticalAdditionalInfoModel;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", "verticalFeeDisplayModel", "Lnet/one97/paytm/nativesdk/common/model/VerticalFeeDisplayModel;", "orderAmountLabel", "", SDKConstants.KEY_REFERENCE_ID, "isPGOverlayFlow", "", "pgOverlayPromoFlow", "Lnet/one97/paytm/nativesdk/common/model/PGOverlayPromoFlow;", "customerSavingsAmount", "", "customerCashbackPoints", "itineraryDisplayURL", "purposeOfPaymentText", "pgHost", "retentionHeaderText", "retentionBodyText", "cancellationBottomsheetHeader", "cancellationBottomsheetBody", "om", "<init>", "(Lnet/one97/paytm/nativesdk/common/model/VerticalFeeDisplayModel;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lnet/one97/paytm/nativesdk/common/model/PGOverlayPromoFlow;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getVerticalFeeDisplayModel", "()Lnet/one97/paytm/nativesdk/common/model/VerticalFeeDisplayModel;", "getOrderAmountLabel", "()Ljava/lang/String;", "getReferenceId", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getPgOverlayPromoFlow", "()Lnet/one97/paytm/nativesdk/common/model/PGOverlayPromoFlow;", "getCustomerSavingsAmount", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getCustomerCashbackPoints", "getItineraryDisplayURL", "getPurposeOfPaymentText", "getPgHost", "getRetentionHeaderText", "getRetentionBodyText", "getCancellationBottomsheetHeader", "getCancellationBottomsheetBody", "getOm", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "(Lnet/one97/paytm/nativesdk/common/model/VerticalFeeDisplayModel;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lnet/one97/paytm/nativesdk/common/model/PGOverlayPromoFlow;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lnet/one97/paytm/nativesdk/common/model/VerticalAdditionalInfoModel;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class VerticalAdditionalInfoModel extends BaseDataModel {
    public static final int $stable = 8;

    @SerializedName("cancellationBottomsheetBody")
    private final String cancellationBottomsheetBody;

    @SerializedName("cancellationBottomsheetHeader")
    private final String cancellationBottomsheetHeader;

    @SerializedName("customerCashbackPoints")
    private final Double customerCashbackPoints;

    @SerializedName("customerSavingsAmount")
    private final Double customerSavingsAmount;

    @SerializedName("isPGOverlayFlow")
    private final Boolean isPGOverlayFlow;

    @SerializedName("itineraryDisplayURL")
    private final String itineraryDisplayURL;

    @SerializedName("om")
    private final String om;

    @SerializedName("orderAmountLabel")
    private final String orderAmountLabel;

    @SerializedName("pg_host")
    private final String pgHost;

    @SerializedName("pgOverlayPromoFlow")
    private final PGOverlayPromoFlow pgOverlayPromoFlow;

    @SerializedName("purposeOfPaymentText")
    private final String purposeOfPaymentText;

    @SerializedName(SDKConstants.KEY_REF_ID_VALUE)
    private final String referenceId;

    @SerializedName("retentionBodyText")
    private final String retentionBodyText;

    @SerializedName("retentionHeaderText")
    private final String retentionHeaderText;

    @SerializedName("verticalFeeDisplayModel")
    private final VerticalFeeDisplayModel verticalFeeDisplayModel;

    public /* synthetic */ VerticalAdditionalInfoModel(VerticalFeeDisplayModel verticalFeeDisplayModel, String str, String str2, Boolean bool, PGOverlayPromoFlow pGOverlayPromoFlow, Double d10, Double d11, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(verticalFeeDisplayModel, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? Boolean.FALSE : bool, pGOverlayPromoFlow, d10, d11, str3, str4, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str5, str6, str7, str8, str9, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final VerticalFeeDisplayModel getVerticalFeeDisplayModel() {
        return this.verticalFeeDisplayModel;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getPgHost() {
        return this.pgHost;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getRetentionHeaderText() {
        return this.retentionHeaderText;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getRetentionBodyText() {
        return this.retentionBodyText;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getCancellationBottomsheetHeader() {
        return this.cancellationBottomsheetHeader;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getCancellationBottomsheetBody() {
        return this.cancellationBottomsheetBody;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getOm() {
        return this.om;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOrderAmountLabel() {
        return this.orderAmountLabel;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getReferenceId() {
        return this.referenceId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getIsPGOverlayFlow() {
        return this.isPGOverlayFlow;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final PGOverlayPromoFlow getPgOverlayPromoFlow() {
        return this.pgOverlayPromoFlow;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Double getCustomerSavingsAmount() {
        return this.customerSavingsAmount;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Double getCustomerCashbackPoints() {
        return this.customerCashbackPoints;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getItineraryDisplayURL() {
        return this.itineraryDisplayURL;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPurposeOfPaymentText() {
        return this.purposeOfPaymentText;
    }

    public final VerticalAdditionalInfoModel copy(VerticalFeeDisplayModel verticalFeeDisplayModel, String orderAmountLabel, String referenceId, Boolean isPGOverlayFlow, PGOverlayPromoFlow pgOverlayPromoFlow, Double customerSavingsAmount, Double customerCashbackPoints, String itineraryDisplayURL, String purposeOfPaymentText, String pgHost, String retentionHeaderText, String retentionBodyText, String cancellationBottomsheetHeader, String cancellationBottomsheetBody, String om2) {
        return new VerticalAdditionalInfoModel(verticalFeeDisplayModel, orderAmountLabel, referenceId, isPGOverlayFlow, pgOverlayPromoFlow, customerSavingsAmount, customerCashbackPoints, itineraryDisplayURL, purposeOfPaymentText, pgHost, retentionHeaderText, retentionBodyText, cancellationBottomsheetHeader, cancellationBottomsheetBody, om2);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VerticalAdditionalInfoModel)) {
            return false;
        }
        VerticalAdditionalInfoModel verticalAdditionalInfoModel = (VerticalAdditionalInfoModel) other;
        return Intrinsics.areEqual(this.verticalFeeDisplayModel, verticalAdditionalInfoModel.verticalFeeDisplayModel) && Intrinsics.areEqual(this.orderAmountLabel, verticalAdditionalInfoModel.orderAmountLabel) && Intrinsics.areEqual(this.referenceId, verticalAdditionalInfoModel.referenceId) && Intrinsics.areEqual(this.isPGOverlayFlow, verticalAdditionalInfoModel.isPGOverlayFlow) && Intrinsics.areEqual(this.pgOverlayPromoFlow, verticalAdditionalInfoModel.pgOverlayPromoFlow) && Intrinsics.areEqual((Object) this.customerSavingsAmount, (Object) verticalAdditionalInfoModel.customerSavingsAmount) && Intrinsics.areEqual((Object) this.customerCashbackPoints, (Object) verticalAdditionalInfoModel.customerCashbackPoints) && Intrinsics.areEqual(this.itineraryDisplayURL, verticalAdditionalInfoModel.itineraryDisplayURL) && Intrinsics.areEqual(this.purposeOfPaymentText, verticalAdditionalInfoModel.purposeOfPaymentText) && Intrinsics.areEqual(this.pgHost, verticalAdditionalInfoModel.pgHost) && Intrinsics.areEqual(this.retentionHeaderText, verticalAdditionalInfoModel.retentionHeaderText) && Intrinsics.areEqual(this.retentionBodyText, verticalAdditionalInfoModel.retentionBodyText) && Intrinsics.areEqual(this.cancellationBottomsheetHeader, verticalAdditionalInfoModel.cancellationBottomsheetHeader) && Intrinsics.areEqual(this.cancellationBottomsheetBody, verticalAdditionalInfoModel.cancellationBottomsheetBody) && Intrinsics.areEqual(this.om, verticalAdditionalInfoModel.om);
    }

    public final String getCancellationBottomsheetBody() {
        return this.cancellationBottomsheetBody;
    }

    public final String getCancellationBottomsheetHeader() {
        return this.cancellationBottomsheetHeader;
    }

    public final Double getCustomerCashbackPoints() {
        return this.customerCashbackPoints;
    }

    public final Double getCustomerSavingsAmount() {
        return this.customerSavingsAmount;
    }

    public final String getItineraryDisplayURL() {
        return this.itineraryDisplayURL;
    }

    public final String getOm() {
        return this.om;
    }

    public final String getOrderAmountLabel() {
        return this.orderAmountLabel;
    }

    public final String getPgHost() {
        return this.pgHost;
    }

    public final PGOverlayPromoFlow getPgOverlayPromoFlow() {
        return this.pgOverlayPromoFlow;
    }

    public final String getPurposeOfPaymentText() {
        return this.purposeOfPaymentText;
    }

    public final String getReferenceId() {
        return this.referenceId;
    }

    public final String getRetentionBodyText() {
        return this.retentionBodyText;
    }

    public final String getRetentionHeaderText() {
        return this.retentionHeaderText;
    }

    public final VerticalFeeDisplayModel getVerticalFeeDisplayModel() {
        return this.verticalFeeDisplayModel;
    }

    public int hashCode() {
        VerticalFeeDisplayModel verticalFeeDisplayModel = this.verticalFeeDisplayModel;
        int iHashCode = (verticalFeeDisplayModel == null ? 0 : verticalFeeDisplayModel.hashCode()) * 31;
        String str = this.orderAmountLabel;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.referenceId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.isPGOverlayFlow;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        PGOverlayPromoFlow pGOverlayPromoFlow = this.pgOverlayPromoFlow;
        int iHashCode5 = (iHashCode4 + (pGOverlayPromoFlow == null ? 0 : pGOverlayPromoFlow.hashCode())) * 31;
        Double d10 = this.customerSavingsAmount;
        int iHashCode6 = (iHashCode5 + (d10 == null ? 0 : d10.hashCode())) * 31;
        Double d11 = this.customerCashbackPoints;
        int iHashCode7 = (iHashCode6 + (d11 == null ? 0 : d11.hashCode())) * 31;
        String str3 = this.itineraryDisplayURL;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.purposeOfPaymentText;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.pgHost;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.retentionHeaderText;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.retentionBodyText;
        int iHashCode12 = (iHashCode11 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.cancellationBottomsheetHeader;
        int iHashCode13 = (iHashCode12 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.cancellationBottomsheetBody;
        int iHashCode14 = (iHashCode13 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.om;
        return iHashCode14 + (str10 != null ? str10.hashCode() : 0);
    }

    public final Boolean isPGOverlayFlow() {
        return this.isPGOverlayFlow;
    }

    public String toString() {
        return "VerticalAdditionalInfoModel(verticalFeeDisplayModel=" + this.verticalFeeDisplayModel + ", orderAmountLabel=" + this.orderAmountLabel + ", referenceId=" + this.referenceId + ", isPGOverlayFlow=" + this.isPGOverlayFlow + ", pgOverlayPromoFlow=" + this.pgOverlayPromoFlow + ", customerSavingsAmount=" + this.customerSavingsAmount + ", customerCashbackPoints=" + this.customerCashbackPoints + ", itineraryDisplayURL=" + this.itineraryDisplayURL + ", purposeOfPaymentText=" + this.purposeOfPaymentText + ", pgHost=" + this.pgHost + ", retentionHeaderText=" + this.retentionHeaderText + ", retentionBodyText=" + this.retentionBodyText + ", cancellationBottomsheetHeader=" + this.cancellationBottomsheetHeader + ", cancellationBottomsheetBody=" + this.cancellationBottomsheetBody + ", om=" + this.om + ")";
    }

    public VerticalAdditionalInfoModel(VerticalFeeDisplayModel verticalFeeDisplayModel, String str, String str2, Boolean bool, PGOverlayPromoFlow pGOverlayPromoFlow, Double d10, Double d11, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        this.verticalFeeDisplayModel = verticalFeeDisplayModel;
        this.orderAmountLabel = str;
        this.referenceId = str2;
        this.isPGOverlayFlow = bool;
        this.pgOverlayPromoFlow = pGOverlayPromoFlow;
        this.customerSavingsAmount = d10;
        this.customerCashbackPoints = d11;
        this.itineraryDisplayURL = str3;
        this.purposeOfPaymentText = str4;
        this.pgHost = str5;
        this.retentionHeaderText = str6;
        this.retentionBodyText = str7;
        this.cancellationBottomsheetHeader = str8;
        this.cancellationBottomsheetBody = str9;
        this.om = str10;
    }
}
