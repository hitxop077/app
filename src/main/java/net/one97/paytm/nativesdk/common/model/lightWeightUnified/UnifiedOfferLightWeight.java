package net.one97.paytm.nativesdk.common.model.lightWeightUnified;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import easypay.manager.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001eB-\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003J5\u0010\u0017\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0006HÖ\u0001R(\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R \u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011¨\u0006\u001f"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/lightWeightUnified/UnifiedOfferLightWeight;", "", "categoryOfferDetails", "", "Lnet/one97/paytm/nativesdk/common/model/lightWeightUnified/UnifiedOfferLightWeight$CategoryOfferDetail;", "categoryTitle", "", "categoryType", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getCategoryOfferDetails", "()Ljava/util/List;", "setCategoryOfferDetails", "(Ljava/util/List;)V", "getCategoryTitle", "()Ljava/lang/String;", "setCategoryTitle", "(Ljava/lang/String;)V", "getCategoryType", "setCategoryType", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "CategoryOfferDetail", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UnifiedOfferLightWeight {
    public static final int $stable = 8;

    @SerializedName("categoryOfferDetails")
    private List<CategoryOfferDetail> categoryOfferDetails;

    @SerializedName("categoryTitle")
    private String categoryTitle;

    @SerializedName("categoryType")
    private String categoryType;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u00011BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jb\u0010*\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010+J\u0013\u0010,\u001a\u00020\u00062\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u000f\"\u0004\b\u001a\u0010\u0011R \u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u000f\"\u0004\b\u001c\u0010\u0011R \u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R \u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u000f\"\u0004\b\"\u0010\u0011¨\u00062"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/lightWeightUnified/UnifiedOfferLightWeight$CategoryOfferDetail;", "", "bankLogo", "", Constants.EVENTS_BANK_NAME, "benefit", "", "benefitText", "issuingBank", SDKConstants.KEY_OFFER_DETAILS, "Lnet/one97/paytm/nativesdk/common/model/lightWeightUnified/UnifiedOfferLightWeight$CategoryOfferDetail$OfferDetails;", SDKConstants.PAY_METHOD, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/nativesdk/common/model/lightWeightUnified/UnifiedOfferLightWeight$CategoryOfferDetail$OfferDetails;Ljava/lang/String;)V", "getBankLogo", "()Ljava/lang/String;", "setBankLogo", "(Ljava/lang/String;)V", "getBankName", "setBankName", "getBenefit", "()Ljava/lang/Boolean;", "setBenefit", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getBenefitText", "setBenefitText", "getIssuingBank", "setIssuingBank", "getOfferDetails", "()Lnet/one97/paytm/nativesdk/common/model/lightWeightUnified/UnifiedOfferLightWeight$CategoryOfferDetail$OfferDetails;", "setOfferDetails", "(Lnet/one97/paytm/nativesdk/common/model/lightWeightUnified/UnifiedOfferLightWeight$CategoryOfferDetail$OfferDetails;)V", "getPayMethod", "setPayMethod", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/nativesdk/common/model/lightWeightUnified/UnifiedOfferLightWeight$CategoryOfferDetail$OfferDetails;Ljava/lang/String;)Lnet/one97/paytm/nativesdk/common/model/lightWeightUnified/UnifiedOfferLightWeight$CategoryOfferDetail;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "OfferDetails", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class CategoryOfferDetail {
        public static final int $stable = 8;

        @SerializedName("bankLogo")
        private String bankLogo;

        @SerializedName(Constants.EVENTS_BANK_NAME)
        private String bankName;

        @SerializedName("benefit")
        private Boolean benefit;

        @SerializedName("benefitText")
        private String benefitText;

        @SerializedName("issuingBank")
        private String issuingBank;

        @SerializedName(SDKConstants.KEY_OFFER_DETAILS)
        private OfferDetails offerDetails;

        @SerializedName(SDKConstants.PAY_METHOD)
        private String payMethod;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0019\u001aB+\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R(\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR(\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\f¨\u0006\u001b"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/lightWeightUnified/UnifiedOfferLightWeight$CategoryOfferDetail$OfferDetails;", "", SDKConstants.KEY_BANK_OFFER_DETAILS, "", "Lnet/one97/paytm/nativesdk/common/model/lightWeightUnified/UnifiedOfferLightWeight$CategoryOfferDetail$OfferDetails$BankOfferDetail;", SDKConstants.KEY_EMI_OFFER_DETAILS, "Lnet/one97/paytm/nativesdk/common/model/lightWeightUnified/UnifiedOfferLightWeight$CategoryOfferDetail$OfferDetails$EmiOfferDetail;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getBankOfferDetails", "()Ljava/util/List;", "setBankOfferDetails", "(Ljava/util/List;)V", "getEmiOfferDetails", "setEmiOfferDetails", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "BankOfferDetail", "EmiOfferDetail", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class OfferDetails {
            public static final int $stable = 8;

            @SerializedName(SDKConstants.KEY_BANK_OFFER_DETAILS)
            private List<BankOfferDetail> bankOfferDetails;

            @SerializedName(SDKConstants.KEY_EMI_OFFER_DETAILS)
            private List<EmiOfferDetail> emiOfferDetails;

            /* JADX INFO: compiled from: Obfuscated */
            @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b5\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001@Bu\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u008d\u0001\u00109\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010:\u001a\u00020;2\b\u0010<\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010=\u001a\u00020>HÖ\u0001J\t\u0010?\u001a\u00020\u0005HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R \u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001a\u0010\u0018R \u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018R \u0010\b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0016\"\u0004\b\u001e\u0010\u0018R \u0010\t\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0016\"\u0004\b \u0010\u0018R \u0010\n\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0016\"\u0004\b\"\u0010\u0018R \u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0016\"\u0004\b$\u0010\u0018R \u0010\f\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0016\"\u0004\b&\u0010\u0018R \u0010\r\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0016\"\u0004\b(\u0010\u0018R \u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0016\"\u0004\b*\u0010\u0018R\u001c\u0010+\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0016\"\u0004\b-\u0010\u0018¨\u0006A"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/lightWeightUnified/UnifiedOfferLightWeight$CategoryOfferDetail$OfferDetails$BankOfferDetail;", "", "additionalInfo", "Lnet/one97/paytm/nativesdk/common/model/lightWeightUnified/UnifiedOfferLightWeight$CategoryOfferDetail$OfferDetails$BankOfferDetail$AdditionalInfo;", "gratificationText", "", "offerDescription", SDKConstants.OFFER_ID, "offerText", "offerTitle", "promocode", "tnc", "type", "validFrom", "validUpto", "<init>", "(Lnet/one97/paytm/nativesdk/common/model/lightWeightUnified/UnifiedOfferLightWeight$CategoryOfferDetail$OfferDetails$BankOfferDetail$AdditionalInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAdditionalInfo", "()Lnet/one97/paytm/nativesdk/common/model/lightWeightUnified/UnifiedOfferLightWeight$CategoryOfferDetail$OfferDetails$BankOfferDetail$AdditionalInfo;", "setAdditionalInfo", "(Lnet/one97/paytm/nativesdk/common/model/lightWeightUnified/UnifiedOfferLightWeight$CategoryOfferDetail$OfferDetails$BankOfferDetail$AdditionalInfo;)V", "getGratificationText", "()Ljava/lang/String;", "setGratificationText", "(Ljava/lang/String;)V", "getOfferDescription", "setOfferDescription", "getOfferId", "setOfferId", "getOfferText", "setOfferText", "getOfferTitle", "setOfferTitle", "getPromocode", "setPromocode", "getTnc", "setTnc", "getType", "setType", "getValidFrom", "setValidFrom", "getValidUpto", "setValidUpto", "bankLogo", "getBankLogo", "setBankLogo", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "AdditionalInfo", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final /* data */ class BankOfferDetail {
                public static final int $stable = 8;

                @SerializedName("additionalInfo")
                private AdditionalInfo additionalInfo;
                private String bankLogo = "";

                @SerializedName("gratificationText")
                private String gratificationText;

                @SerializedName("offerDescription")
                private String offerDescription;

                @SerializedName(SDKConstants.OFFER_ID)
                private String offerId;

                @SerializedName("offerText")
                private String offerText;

                @SerializedName("offerTitle")
                private String offerTitle;

                @SerializedName("promocode")
                private String promocode;

                @SerializedName("tnc")
                private String tnc;

                @SerializedName("type")
                private String type;

                @SerializedName("validFrom")
                private String validFrom;

                @SerializedName("validUpto")
                private String validUpto;

                /* JADX INFO: compiled from: Obfuscated */
                @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0006J\u001a\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0013\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\"\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\b\u001a\u0004\b\u0002\u0010\u0006\"\u0004\b\u0007\u0010\u0005¨\u0006\u0012"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/lightWeightUnified/UnifiedOfferLightWeight$CategoryOfferDetail$OfferDetails$BankOfferDetail$AdditionalInfo;", "", "is6DigitBin", "", "<init>", "(Ljava/lang/Boolean;)V", "()Ljava/lang/Boolean;", "set6DigitBin", "Ljava/lang/Boolean;", "component1", "copy", "(Ljava/lang/Boolean;)Lnet/one97/paytm/nativesdk/common/model/lightWeightUnified/UnifiedOfferLightWeight$CategoryOfferDetail$OfferDetails$BankOfferDetail$AdditionalInfo;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
                public static final /* data */ class AdditionalInfo {
                    public static final int $stable = 8;

                    @SerializedName("is6DigitBin")
                    private Boolean is6DigitBin;

                    public AdditionalInfo(Boolean bool) {
                        this.is6DigitBin = bool;
                    }

                    public static /* synthetic */ AdditionalInfo copy$default(AdditionalInfo additionalInfo, Boolean bool, int i10, Object obj) {
                        if ((i10 & 1) != 0) {
                            bool = additionalInfo.is6DigitBin;
                        }
                        return additionalInfo.copy(bool);
                    }

                    /* JADX INFO: renamed from: component1, reason: from getter */
                    public final Boolean getIs6DigitBin() {
                        return this.is6DigitBin;
                    }

                    public final AdditionalInfo copy(Boolean is6DigitBin) {
                        return new AdditionalInfo(is6DigitBin);
                    }

                    public boolean equals(Object other) {
                        if (this == other) {
                            return true;
                        }
                        return (other instanceof AdditionalInfo) && Intrinsics.areEqual(this.is6DigitBin, ((AdditionalInfo) other).is6DigitBin);
                    }

                    public int hashCode() {
                        Boolean bool = this.is6DigitBin;
                        if (bool == null) {
                            return 0;
                        }
                        return bool.hashCode();
                    }

                    public final Boolean is6DigitBin() {
                        return this.is6DigitBin;
                    }

                    public final void set6DigitBin(Boolean bool) {
                        this.is6DigitBin = bool;
                    }

                    public String toString() {
                        return "AdditionalInfo(is6DigitBin=" + this.is6DigitBin + ")";
                    }
                }

                public BankOfferDetail(AdditionalInfo additionalInfo, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
                    this.additionalInfo = additionalInfo;
                    this.gratificationText = str;
                    this.offerDescription = str2;
                    this.offerId = str3;
                    this.offerText = str4;
                    this.offerTitle = str5;
                    this.promocode = str6;
                    this.tnc = str7;
                    this.type = str8;
                    this.validFrom = str9;
                    this.validUpto = str10;
                }

                public static /* synthetic */ BankOfferDetail copy$default(BankOfferDetail bankOfferDetail, AdditionalInfo additionalInfo, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i10, Object obj) {
                    if ((i10 & 1) != 0) {
                        additionalInfo = bankOfferDetail.additionalInfo;
                    }
                    if ((i10 & 2) != 0) {
                        str = bankOfferDetail.gratificationText;
                    }
                    if ((i10 & 4) != 0) {
                        str2 = bankOfferDetail.offerDescription;
                    }
                    if ((i10 & 8) != 0) {
                        str3 = bankOfferDetail.offerId;
                    }
                    if ((i10 & 16) != 0) {
                        str4 = bankOfferDetail.offerText;
                    }
                    if ((i10 & 32) != 0) {
                        str5 = bankOfferDetail.offerTitle;
                    }
                    if ((i10 & 64) != 0) {
                        str6 = bankOfferDetail.promocode;
                    }
                    if ((i10 & 128) != 0) {
                        str7 = bankOfferDetail.tnc;
                    }
                    if ((i10 & 256) != 0) {
                        str8 = bankOfferDetail.type;
                    }
                    if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        str9 = bankOfferDetail.validFrom;
                    }
                    if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                        str10 = bankOfferDetail.validUpto;
                    }
                    String str11 = str9;
                    String str12 = str10;
                    String str13 = str7;
                    String str14 = str8;
                    String str15 = str5;
                    String str16 = str6;
                    String str17 = str4;
                    String str18 = str2;
                    return bankOfferDetail.copy(additionalInfo, str, str18, str3, str17, str15, str16, str13, str14, str11, str12);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final AdditionalInfo getAdditionalInfo() {
                    return this.additionalInfo;
                }

                /* JADX INFO: renamed from: component10, reason: from getter */
                public final String getValidFrom() {
                    return this.validFrom;
                }

                /* JADX INFO: renamed from: component11, reason: from getter */
                public final String getValidUpto() {
                    return this.validUpto;
                }

                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getGratificationText() {
                    return this.gratificationText;
                }

                /* JADX INFO: renamed from: component3, reason: from getter */
                public final String getOfferDescription() {
                    return this.offerDescription;
                }

                /* JADX INFO: renamed from: component4, reason: from getter */
                public final String getOfferId() {
                    return this.offerId;
                }

                /* JADX INFO: renamed from: component5, reason: from getter */
                public final String getOfferText() {
                    return this.offerText;
                }

                /* JADX INFO: renamed from: component6, reason: from getter */
                public final String getOfferTitle() {
                    return this.offerTitle;
                }

                /* JADX INFO: renamed from: component7, reason: from getter */
                public final String getPromocode() {
                    return this.promocode;
                }

                /* JADX INFO: renamed from: component8, reason: from getter */
                public final String getTnc() {
                    return this.tnc;
                }

                /* JADX INFO: renamed from: component9, reason: from getter */
                public final String getType() {
                    return this.type;
                }

                public final BankOfferDetail copy(AdditionalInfo additionalInfo, String gratificationText, String offerDescription, String offerId, String offerText, String offerTitle, String promocode, String tnc, String type, String validFrom, String validUpto) {
                    return new BankOfferDetail(additionalInfo, gratificationText, offerDescription, offerId, offerText, offerTitle, promocode, tnc, type, validFrom, validUpto);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof BankOfferDetail)) {
                        return false;
                    }
                    BankOfferDetail bankOfferDetail = (BankOfferDetail) other;
                    return Intrinsics.areEqual(this.additionalInfo, bankOfferDetail.additionalInfo) && Intrinsics.areEqual(this.gratificationText, bankOfferDetail.gratificationText) && Intrinsics.areEqual(this.offerDescription, bankOfferDetail.offerDescription) && Intrinsics.areEqual(this.offerId, bankOfferDetail.offerId) && Intrinsics.areEqual(this.offerText, bankOfferDetail.offerText) && Intrinsics.areEqual(this.offerTitle, bankOfferDetail.offerTitle) && Intrinsics.areEqual(this.promocode, bankOfferDetail.promocode) && Intrinsics.areEqual(this.tnc, bankOfferDetail.tnc) && Intrinsics.areEqual(this.type, bankOfferDetail.type) && Intrinsics.areEqual(this.validFrom, bankOfferDetail.validFrom) && Intrinsics.areEqual(this.validUpto, bankOfferDetail.validUpto);
                }

                public final AdditionalInfo getAdditionalInfo() {
                    return this.additionalInfo;
                }

                public final String getBankLogo() {
                    return this.bankLogo;
                }

                public final String getGratificationText() {
                    return this.gratificationText;
                }

                public final String getOfferDescription() {
                    return this.offerDescription;
                }

                public final String getOfferId() {
                    return this.offerId;
                }

                public final String getOfferText() {
                    return this.offerText;
                }

                public final String getOfferTitle() {
                    return this.offerTitle;
                }

                public final String getPromocode() {
                    return this.promocode;
                }

                public final String getTnc() {
                    return this.tnc;
                }

                public final String getType() {
                    return this.type;
                }

                public final String getValidFrom() {
                    return this.validFrom;
                }

                public final String getValidUpto() {
                    return this.validUpto;
                }

                public int hashCode() {
                    AdditionalInfo additionalInfo = this.additionalInfo;
                    int iHashCode = (additionalInfo == null ? 0 : additionalInfo.hashCode()) * 31;
                    String str = this.gratificationText;
                    int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                    String str2 = this.offerDescription;
                    int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
                    String str3 = this.offerId;
                    int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
                    String str4 = this.offerText;
                    int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
                    String str5 = this.offerTitle;
                    int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
                    String str6 = this.promocode;
                    int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
                    String str7 = this.tnc;
                    int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
                    String str8 = this.type;
                    int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
                    String str9 = this.validFrom;
                    int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
                    String str10 = this.validUpto;
                    return iHashCode10 + (str10 != null ? str10.hashCode() : 0);
                }

                public final void setAdditionalInfo(AdditionalInfo additionalInfo) {
                    this.additionalInfo = additionalInfo;
                }

                public final void setBankLogo(String str) {
                    this.bankLogo = str;
                }

                public final void setGratificationText(String str) {
                    this.gratificationText = str;
                }

                public final void setOfferDescription(String str) {
                    this.offerDescription = str;
                }

                public final void setOfferId(String str) {
                    this.offerId = str;
                }

                public final void setOfferText(String str) {
                    this.offerText = str;
                }

                public final void setOfferTitle(String str) {
                    this.offerTitle = str;
                }

                public final void setPromocode(String str) {
                    this.promocode = str;
                }

                public final void setTnc(String str) {
                    this.tnc = str;
                }

                public final void setType(String str) {
                    this.type = str;
                }

                public final void setValidFrom(String str) {
                    this.validFrom = str;
                }

                public final void setValidUpto(String str) {
                    this.validUpto = str;
                }

                public String toString() {
                    return "BankOfferDetail(additionalInfo=" + this.additionalInfo + ", gratificationText=" + this.gratificationText + ", offerDescription=" + this.offerDescription + ", offerId=" + this.offerId + ", offerText=" + this.offerText + ", offerTitle=" + this.offerTitle + ", promocode=" + this.promocode + ", tnc=" + this.tnc + ", type=" + this.type + ", validFrom=" + this.validFrom + ", validUpto=" + this.validUpto + ")";
                }
            }

            /* JADX INFO: compiled from: Obfuscated */
            @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b%\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ji\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0010R \u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u000e\"\u0004\b\u001a\u0010\u0010R \u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u000e\"\u0004\b\u001c\u0010\u0010R \u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u000e\"\u0004\b\u001e\u0010\u0010¨\u0006."}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/lightWeightUnified/UnifiedOfferLightWeight$CategoryOfferDetail$OfferDetails$EmiOfferDetail;", "", "emiType", "", "offerDescription", SDKConstants.OFFER_ID, "subventionType", "tnc", "type", "validFrom", "validUpto", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEmiType", "()Ljava/lang/String;", "setEmiType", "(Ljava/lang/String;)V", "getOfferDescription", "setOfferDescription", "getOfferId", "setOfferId", "getSubventionType", "setSubventionType", "getTnc", "setTnc", "getType", "setType", "getValidFrom", "setValidFrom", "getValidUpto", "setValidUpto", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final /* data */ class EmiOfferDetail {
                public static final int $stable = 8;

                @SerializedName("emiType")
                private String emiType;

                @SerializedName("offerDescription")
                private String offerDescription;

                @SerializedName(SDKConstants.OFFER_ID)
                private String offerId;

                @SerializedName("subventionType")
                private String subventionType;

                @SerializedName("tnc")
                private String tnc;

                @SerializedName("type")
                private String type;

                @SerializedName("validFrom")
                private String validFrom;

                @SerializedName("validUpto")
                private String validUpto;

                public EmiOfferDetail(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
                    this.emiType = str;
                    this.offerDescription = str2;
                    this.offerId = str3;
                    this.subventionType = str4;
                    this.tnc = str5;
                    this.type = str6;
                    this.validFrom = str7;
                    this.validUpto = str8;
                }

                public static /* synthetic */ EmiOfferDetail copy$default(EmiOfferDetail emiOfferDetail, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i10, Object obj) {
                    if ((i10 & 1) != 0) {
                        str = emiOfferDetail.emiType;
                    }
                    if ((i10 & 2) != 0) {
                        str2 = emiOfferDetail.offerDescription;
                    }
                    if ((i10 & 4) != 0) {
                        str3 = emiOfferDetail.offerId;
                    }
                    if ((i10 & 8) != 0) {
                        str4 = emiOfferDetail.subventionType;
                    }
                    if ((i10 & 16) != 0) {
                        str5 = emiOfferDetail.tnc;
                    }
                    if ((i10 & 32) != 0) {
                        str6 = emiOfferDetail.type;
                    }
                    if ((i10 & 64) != 0) {
                        str7 = emiOfferDetail.validFrom;
                    }
                    if ((i10 & 128) != 0) {
                        str8 = emiOfferDetail.validUpto;
                    }
                    String str9 = str7;
                    String str10 = str8;
                    String str11 = str5;
                    String str12 = str6;
                    return emiOfferDetail.copy(str, str2, str3, str4, str11, str12, str9, str10);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getEmiType() {
                    return this.emiType;
                }

                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getOfferDescription() {
                    return this.offerDescription;
                }

                /* JADX INFO: renamed from: component3, reason: from getter */
                public final String getOfferId() {
                    return this.offerId;
                }

                /* JADX INFO: renamed from: component4, reason: from getter */
                public final String getSubventionType() {
                    return this.subventionType;
                }

                /* JADX INFO: renamed from: component5, reason: from getter */
                public final String getTnc() {
                    return this.tnc;
                }

                /* JADX INFO: renamed from: component6, reason: from getter */
                public final String getType() {
                    return this.type;
                }

                /* JADX INFO: renamed from: component7, reason: from getter */
                public final String getValidFrom() {
                    return this.validFrom;
                }

                /* JADX INFO: renamed from: component8, reason: from getter */
                public final String getValidUpto() {
                    return this.validUpto;
                }

                public final EmiOfferDetail copy(String emiType, String offerDescription, String offerId, String subventionType, String tnc, String type, String validFrom, String validUpto) {
                    return new EmiOfferDetail(emiType, offerDescription, offerId, subventionType, tnc, type, validFrom, validUpto);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof EmiOfferDetail)) {
                        return false;
                    }
                    EmiOfferDetail emiOfferDetail = (EmiOfferDetail) other;
                    return Intrinsics.areEqual(this.emiType, emiOfferDetail.emiType) && Intrinsics.areEqual(this.offerDescription, emiOfferDetail.offerDescription) && Intrinsics.areEqual(this.offerId, emiOfferDetail.offerId) && Intrinsics.areEqual(this.subventionType, emiOfferDetail.subventionType) && Intrinsics.areEqual(this.tnc, emiOfferDetail.tnc) && Intrinsics.areEqual(this.type, emiOfferDetail.type) && Intrinsics.areEqual(this.validFrom, emiOfferDetail.validFrom) && Intrinsics.areEqual(this.validUpto, emiOfferDetail.validUpto);
                }

                public final String getEmiType() {
                    return this.emiType;
                }

                public final String getOfferDescription() {
                    return this.offerDescription;
                }

                public final String getOfferId() {
                    return this.offerId;
                }

                public final String getSubventionType() {
                    return this.subventionType;
                }

                public final String getTnc() {
                    return this.tnc;
                }

                public final String getType() {
                    return this.type;
                }

                public final String getValidFrom() {
                    return this.validFrom;
                }

                public final String getValidUpto() {
                    return this.validUpto;
                }

                public int hashCode() {
                    String str = this.emiType;
                    int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                    String str2 = this.offerDescription;
                    int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                    String str3 = this.offerId;
                    int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                    String str4 = this.subventionType;
                    int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
                    String str5 = this.tnc;
                    int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
                    String str6 = this.type;
                    int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
                    String str7 = this.validFrom;
                    int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
                    String str8 = this.validUpto;
                    return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
                }

                public final void setEmiType(String str) {
                    this.emiType = str;
                }

                public final void setOfferDescription(String str) {
                    this.offerDescription = str;
                }

                public final void setOfferId(String str) {
                    this.offerId = str;
                }

                public final void setSubventionType(String str) {
                    this.subventionType = str;
                }

                public final void setTnc(String str) {
                    this.tnc = str;
                }

                public final void setType(String str) {
                    this.type = str;
                }

                public final void setValidFrom(String str) {
                    this.validFrom = str;
                }

                public final void setValidUpto(String str) {
                    this.validUpto = str;
                }

                public String toString() {
                    return "EmiOfferDetail(emiType=" + this.emiType + ", offerDescription=" + this.offerDescription + ", offerId=" + this.offerId + ", subventionType=" + this.subventionType + ", tnc=" + this.tnc + ", type=" + this.type + ", validFrom=" + this.validFrom + ", validUpto=" + this.validUpto + ")";
                }
            }

            public OfferDetails(List<BankOfferDetail> list, List<EmiOfferDetail> list2) {
                this.bankOfferDetails = list;
                this.emiOfferDetails = list2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OfferDetails copy$default(OfferDetails offerDetails, List list, List list2, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    list = offerDetails.bankOfferDetails;
                }
                if ((i10 & 2) != 0) {
                    list2 = offerDetails.emiOfferDetails;
                }
                return offerDetails.copy(list, list2);
            }

            public final List<BankOfferDetail> component1() {
                return this.bankOfferDetails;
            }

            public final List<EmiOfferDetail> component2() {
                return this.emiOfferDetails;
            }

            public final OfferDetails copy(List<BankOfferDetail> bankOfferDetails, List<EmiOfferDetail> emiOfferDetails) {
                return new OfferDetails(bankOfferDetails, emiOfferDetails);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OfferDetails)) {
                    return false;
                }
                OfferDetails offerDetails = (OfferDetails) other;
                return Intrinsics.areEqual(this.bankOfferDetails, offerDetails.bankOfferDetails) && Intrinsics.areEqual(this.emiOfferDetails, offerDetails.emiOfferDetails);
            }

            public final List<BankOfferDetail> getBankOfferDetails() {
                return this.bankOfferDetails;
            }

            public final List<EmiOfferDetail> getEmiOfferDetails() {
                return this.emiOfferDetails;
            }

            public int hashCode() {
                List<BankOfferDetail> list = this.bankOfferDetails;
                int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
                List<EmiOfferDetail> list2 = this.emiOfferDetails;
                return iHashCode + (list2 != null ? list2.hashCode() : 0);
            }

            public final void setBankOfferDetails(List<BankOfferDetail> list) {
                this.bankOfferDetails = list;
            }

            public final void setEmiOfferDetails(List<EmiOfferDetail> list) {
                this.emiOfferDetails = list;
            }

            public String toString() {
                return "OfferDetails(bankOfferDetails=" + this.bankOfferDetails + ", emiOfferDetails=" + this.emiOfferDetails + ")";
            }
        }

        public CategoryOfferDetail(String str, String str2, Boolean bool, String str3, String str4, OfferDetails offerDetails, String str5) {
            this.bankLogo = str;
            this.bankName = str2;
            this.benefit = bool;
            this.benefitText = str3;
            this.issuingBank = str4;
            this.offerDetails = offerDetails;
            this.payMethod = str5;
        }

        public static /* synthetic */ CategoryOfferDetail copy$default(CategoryOfferDetail categoryOfferDetail, String str, String str2, Boolean bool, String str3, String str4, OfferDetails offerDetails, String str5, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = categoryOfferDetail.bankLogo;
            }
            if ((i10 & 2) != 0) {
                str2 = categoryOfferDetail.bankName;
            }
            if ((i10 & 4) != 0) {
                bool = categoryOfferDetail.benefit;
            }
            if ((i10 & 8) != 0) {
                str3 = categoryOfferDetail.benefitText;
            }
            if ((i10 & 16) != 0) {
                str4 = categoryOfferDetail.issuingBank;
            }
            if ((i10 & 32) != 0) {
                offerDetails = categoryOfferDetail.offerDetails;
            }
            if ((i10 & 64) != 0) {
                str5 = categoryOfferDetail.payMethod;
            }
            OfferDetails offerDetails2 = offerDetails;
            String str6 = str5;
            String str7 = str4;
            Boolean bool2 = bool;
            return categoryOfferDetail.copy(str, str2, bool2, str3, str7, offerDetails2, str6);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getBankLogo() {
            return this.bankLogo;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBankName() {
            return this.bankName;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Boolean getBenefit() {
            return this.benefit;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getBenefitText() {
            return this.benefitText;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getIssuingBank() {
            return this.issuingBank;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final OfferDetails getOfferDetails() {
            return this.offerDetails;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getPayMethod() {
            return this.payMethod;
        }

        public final CategoryOfferDetail copy(String bankLogo, String bankName, Boolean benefit, String benefitText, String issuingBank, OfferDetails offerDetails, String payMethod) {
            return new CategoryOfferDetail(bankLogo, bankName, benefit, benefitText, issuingBank, offerDetails, payMethod);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CategoryOfferDetail)) {
                return false;
            }
            CategoryOfferDetail categoryOfferDetail = (CategoryOfferDetail) other;
            return Intrinsics.areEqual(this.bankLogo, categoryOfferDetail.bankLogo) && Intrinsics.areEqual(this.bankName, categoryOfferDetail.bankName) && Intrinsics.areEqual(this.benefit, categoryOfferDetail.benefit) && Intrinsics.areEqual(this.benefitText, categoryOfferDetail.benefitText) && Intrinsics.areEqual(this.issuingBank, categoryOfferDetail.issuingBank) && Intrinsics.areEqual(this.offerDetails, categoryOfferDetail.offerDetails) && Intrinsics.areEqual(this.payMethod, categoryOfferDetail.payMethod);
        }

        public final String getBankLogo() {
            return this.bankLogo;
        }

        public final String getBankName() {
            return this.bankName;
        }

        public final Boolean getBenefit() {
            return this.benefit;
        }

        public final String getBenefitText() {
            return this.benefitText;
        }

        public final String getIssuingBank() {
            return this.issuingBank;
        }

        public final OfferDetails getOfferDetails() {
            return this.offerDetails;
        }

        public final String getPayMethod() {
            return this.payMethod;
        }

        public int hashCode() {
            String str = this.bankLogo;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.bankName;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Boolean bool = this.benefit;
            int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
            String str3 = this.benefitText;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.issuingBank;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            OfferDetails offerDetails = this.offerDetails;
            int iHashCode6 = (iHashCode5 + (offerDetails == null ? 0 : offerDetails.hashCode())) * 31;
            String str5 = this.payMethod;
            return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
        }

        public final void setBankLogo(String str) {
            this.bankLogo = str;
        }

        public final void setBankName(String str) {
            this.bankName = str;
        }

        public final void setBenefit(Boolean bool) {
            this.benefit = bool;
        }

        public final void setBenefitText(String str) {
            this.benefitText = str;
        }

        public final void setIssuingBank(String str) {
            this.issuingBank = str;
        }

        public final void setOfferDetails(OfferDetails offerDetails) {
            this.offerDetails = offerDetails;
        }

        public final void setPayMethod(String str) {
            this.payMethod = str;
        }

        public String toString() {
            return "CategoryOfferDetail(bankLogo=" + this.bankLogo + ", bankName=" + this.bankName + ", benefit=" + this.benefit + ", benefitText=" + this.benefitText + ", issuingBank=" + this.issuingBank + ", offerDetails=" + this.offerDetails + ", payMethod=" + this.payMethod + ")";
        }
    }

    public UnifiedOfferLightWeight(List<CategoryOfferDetail> list, String str, String str2) {
        this.categoryOfferDetails = list;
        this.categoryTitle = str;
        this.categoryType = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UnifiedOfferLightWeight copy$default(UnifiedOfferLightWeight unifiedOfferLightWeight, List list, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = unifiedOfferLightWeight.categoryOfferDetails;
        }
        if ((i10 & 2) != 0) {
            str = unifiedOfferLightWeight.categoryTitle;
        }
        if ((i10 & 4) != 0) {
            str2 = unifiedOfferLightWeight.categoryType;
        }
        return unifiedOfferLightWeight.copy(list, str, str2);
    }

    public final List<CategoryOfferDetail> component1() {
        return this.categoryOfferDetails;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCategoryTitle() {
        return this.categoryTitle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCategoryType() {
        return this.categoryType;
    }

    public final UnifiedOfferLightWeight copy(List<CategoryOfferDetail> categoryOfferDetails, String categoryTitle, String categoryType) {
        return new UnifiedOfferLightWeight(categoryOfferDetails, categoryTitle, categoryType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UnifiedOfferLightWeight)) {
            return false;
        }
        UnifiedOfferLightWeight unifiedOfferLightWeight = (UnifiedOfferLightWeight) other;
        return Intrinsics.areEqual(this.categoryOfferDetails, unifiedOfferLightWeight.categoryOfferDetails) && Intrinsics.areEqual(this.categoryTitle, unifiedOfferLightWeight.categoryTitle) && Intrinsics.areEqual(this.categoryType, unifiedOfferLightWeight.categoryType);
    }

    public final List<CategoryOfferDetail> getCategoryOfferDetails() {
        return this.categoryOfferDetails;
    }

    public final String getCategoryTitle() {
        return this.categoryTitle;
    }

    public final String getCategoryType() {
        return this.categoryType;
    }

    public int hashCode() {
        List<CategoryOfferDetail> list = this.categoryOfferDetails;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.categoryTitle;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.categoryType;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setCategoryOfferDetails(List<CategoryOfferDetail> list) {
        this.categoryOfferDetails = list;
    }

    public final void setCategoryTitle(String str) {
        this.categoryTitle = str;
    }

    public final void setCategoryType(String str) {
        this.categoryType = str;
    }

    public String toString() {
        return "UnifiedOfferLightWeight(categoryOfferDetails=" + this.categoryOfferDetails + ", categoryTitle=" + this.categoryTitle + ", categoryType=" + this.categoryType + ")";
    }
}
