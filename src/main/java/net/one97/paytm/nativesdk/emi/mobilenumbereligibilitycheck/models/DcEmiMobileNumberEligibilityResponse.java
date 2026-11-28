package net.one97.paytm.nativesdk.emi.mobilenumbereligibilitycheck.models;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0002!\"B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0007HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lnet/one97/paytm/nativesdk/emi/mobilenumbereligibilitycheck/models/DcEmiMobileNumberEligibilityResponse;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", ScanNPayPaymentsConstants.BODY, "Lnet/one97/paytm/nativesdk/emi/mobilenumbereligibilitycheck/models/DcEmiMobileNumberEligibilityResponse$Body;", ScanNPayPaymentsConstants.HEAD, "Lnet/one97/paytm/nativesdk/emi/mobilenumbereligibilitycheck/models/DcEmiMobileNumberEligibilityResponse$Head;", "eligibleMobileNumber", "", "<init>", "(Lnet/one97/paytm/nativesdk/emi/mobilenumbereligibilitycheck/models/DcEmiMobileNumberEligibilityResponse$Body;Lnet/one97/paytm/nativesdk/emi/mobilenumbereligibilitycheck/models/DcEmiMobileNumberEligibilityResponse$Head;Ljava/lang/String;)V", "getBody", "()Lnet/one97/paytm/nativesdk/emi/mobilenumbereligibilitycheck/models/DcEmiMobileNumberEligibilityResponse$Body;", "setBody", "(Lnet/one97/paytm/nativesdk/emi/mobilenumbereligibilitycheck/models/DcEmiMobileNumberEligibilityResponse$Body;)V", "getHead", "()Lnet/one97/paytm/nativesdk/emi/mobilenumbereligibilitycheck/models/DcEmiMobileNumberEligibilityResponse$Head;", "setHead", "(Lnet/one97/paytm/nativesdk/emi/mobilenumbereligibilitycheck/models/DcEmiMobileNumberEligibilityResponse$Head;)V", "getEligibleMobileNumber", "()Ljava/lang/String;", "setEligibleMobileNumber", "(Ljava/lang/String;)V", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "Body", "Head", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DcEmiMobileNumberEligibilityResponse extends BaseDataModel {
    public static final int $stable = 8;

    @SerializedName(ScanNPayPaymentsConstants.BODY)
    private Body body;
    private String eligibleMobileNumber;

    @SerializedName(ScanNPayPaymentsConstants.HEAD)
    private Head head;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0002%&B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\bHÆ\u0003J?\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0010\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR&\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R \u0010\u0006\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR \u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006'"}, d2 = {"Lnet/one97/paytm/nativesdk/emi/mobilenumbereligibilitycheck/models/DcEmiMobileNumberEligibilityResponse$Body;", "", "eligible", "emiEligibility", "", "Lnet/one97/paytm/nativesdk/emi/mobilenumbereligibilitycheck/models/DcEmiMobileNumberEligibilityResponse$Body$EmiEligibility;", "message", SDKConstants.GA_KEY_RESULT_INFO, "Lnet/one97/paytm/nativesdk/emi/mobilenumbereligibilitycheck/models/DcEmiMobileNumberEligibilityResponse$Body$ResultInfo;", "<init>", "(Ljava/lang/Object;Ljava/util/List;Ljava/lang/Object;Lnet/one97/paytm/nativesdk/emi/mobilenumbereligibilitycheck/models/DcEmiMobileNumberEligibilityResponse$Body$ResultInfo;)V", "getEligible", "()Ljava/lang/Object;", "setEligible", "(Ljava/lang/Object;)V", "getEmiEligibility", "()Ljava/util/List;", "setEmiEligibility", "(Ljava/util/List;)V", "getMessage", "setMessage", "getResultInfo", "()Lnet/one97/paytm/nativesdk/emi/mobilenumbereligibilitycheck/models/DcEmiMobileNumberEligibilityResponse$Body$ResultInfo;", "setResultInfo", "(Lnet/one97/paytm/nativesdk/emi/mobilenumbereligibilitycheck/models/DcEmiMobileNumberEligibilityResponse$Body$ResultInfo;)V", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "EmiEligibility", "ResultInfo", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Body {
        public static final int $stable = 8;

        @SerializedName("eligible")
        private Object eligible;

        @SerializedName("emiEligibility")
        private List<EmiEligibility> emiEligibility;

        @SerializedName("message")
        private Object message;

        @SerializedName(SDKConstants.GA_KEY_RESULT_INFO)
        private ResultInfo resultInfo;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J>\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000b\"\u0004\b\u0014\u0010\rR \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\r¨\u0006\""}, d2 = {"Lnet/one97/paytm/nativesdk/emi/mobilenumbereligibilitycheck/models/DcEmiMobileNumberEligibilityResponse$Body$EmiEligibility;", "", "channelCode", "", "eligible", "", "emiType", "message", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "getChannelCode", "()Ljava/lang/String;", "setChannelCode", "(Ljava/lang/String;)V", "getEligible", "()Ljava/lang/Boolean;", "setEligible", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getEmiType", "setEmiType", "getMessage", "setMessage", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)Lnet/one97/paytm/nativesdk/emi/mobilenumbereligibilitycheck/models/DcEmiMobileNumberEligibilityResponse$Body$EmiEligibility;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class EmiEligibility {
            public static final int $stable = 8;

            @SerializedName("channelCode")
            private String channelCode;

            @SerializedName("eligible")
            private Boolean eligible;

            @SerializedName("emiType")
            private String emiType;

            @SerializedName("message")
            private String message;

            public EmiEligibility(String str, Boolean bool, String str2, String str3) {
                this.channelCode = str;
                this.eligible = bool;
                this.emiType = str2;
                this.message = str3;
            }

            public static /* synthetic */ EmiEligibility copy$default(EmiEligibility emiEligibility, String str, Boolean bool, String str2, String str3, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = emiEligibility.channelCode;
                }
                if ((i10 & 2) != 0) {
                    bool = emiEligibility.eligible;
                }
                if ((i10 & 4) != 0) {
                    str2 = emiEligibility.emiType;
                }
                if ((i10 & 8) != 0) {
                    str3 = emiEligibility.message;
                }
                return emiEligibility.copy(str, bool, str2, str3);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getChannelCode() {
                return this.channelCode;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final Boolean getEligible() {
                return this.eligible;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getEmiType() {
                return this.emiType;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getMessage() {
                return this.message;
            }

            public final EmiEligibility copy(String channelCode, Boolean eligible, String emiType, String message) {
                return new EmiEligibility(channelCode, eligible, emiType, message);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof EmiEligibility)) {
                    return false;
                }
                EmiEligibility emiEligibility = (EmiEligibility) other;
                return Intrinsics.areEqual(this.channelCode, emiEligibility.channelCode) && Intrinsics.areEqual(this.eligible, emiEligibility.eligible) && Intrinsics.areEqual(this.emiType, emiEligibility.emiType) && Intrinsics.areEqual(this.message, emiEligibility.message);
            }

            public final String getChannelCode() {
                return this.channelCode;
            }

            public final Boolean getEligible() {
                return this.eligible;
            }

            public final String getEmiType() {
                return this.emiType;
            }

            public final String getMessage() {
                return this.message;
            }

            public int hashCode() {
                String str = this.channelCode;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                Boolean bool = this.eligible;
                int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
                String str2 = this.emiType;
                int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.message;
                return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
            }

            public final void setChannelCode(String str) {
                this.channelCode = str;
            }

            public final void setEligible(Boolean bool) {
                this.eligible = bool;
            }

            public final void setEmiType(String str) {
                this.emiType = str;
            }

            public final void setMessage(String str) {
                this.message = str;
            }

            public String toString() {
                return "EmiEligibility(channelCode=" + this.channelCode + ", eligible=" + this.eligible + ", emiType=" + this.emiType + ", message=" + this.message + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006\u001a"}, d2 = {"Lnet/one97/paytm/nativesdk/emi/mobilenumbereligibilitycheck/models/DcEmiMobileNumberEligibilityResponse$Body$ResultInfo;", "", SDKConstants.GA_KEY_RESULT_CODE, "", "resultMsg", "resultStatus", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getResultCode", "()Ljava/lang/String;", "setResultCode", "(Ljava/lang/String;)V", "getResultMsg", "setResultMsg", "getResultStatus", "setResultStatus", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class ResultInfo {
            public static final int $stable = 8;

            @SerializedName(SDKConstants.GA_KEY_RESULT_CODE)
            private String resultCode;

            @SerializedName("resultMsg")
            private String resultMsg;

            @SerializedName("resultStatus")
            private String resultStatus;

            public ResultInfo(String str, String str2, String str3) {
                this.resultCode = str;
                this.resultMsg = str2;
                this.resultStatus = str3;
            }

            public static /* synthetic */ ResultInfo copy$default(ResultInfo resultInfo, String str, String str2, String str3, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = resultInfo.resultCode;
                }
                if ((i10 & 2) != 0) {
                    str2 = resultInfo.resultMsg;
                }
                if ((i10 & 4) != 0) {
                    str3 = resultInfo.resultStatus;
                }
                return resultInfo.copy(str, str2, str3);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getResultCode() {
                return this.resultCode;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getResultMsg() {
                return this.resultMsg;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getResultStatus() {
                return this.resultStatus;
            }

            public final ResultInfo copy(String resultCode, String resultMsg, String resultStatus) {
                return new ResultInfo(resultCode, resultMsg, resultStatus);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ResultInfo)) {
                    return false;
                }
                ResultInfo resultInfo = (ResultInfo) other;
                return Intrinsics.areEqual(this.resultCode, resultInfo.resultCode) && Intrinsics.areEqual(this.resultMsg, resultInfo.resultMsg) && Intrinsics.areEqual(this.resultStatus, resultInfo.resultStatus);
            }

            public final String getResultCode() {
                return this.resultCode;
            }

            public final String getResultMsg() {
                return this.resultMsg;
            }

            public final String getResultStatus() {
                return this.resultStatus;
            }

            public int hashCode() {
                String str = this.resultCode;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.resultMsg;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.resultStatus;
                return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
            }

            public final void setResultCode(String str) {
                this.resultCode = str;
            }

            public final void setResultMsg(String str) {
                this.resultMsg = str;
            }

            public final void setResultStatus(String str) {
                this.resultStatus = str;
            }

            public String toString() {
                return "ResultInfo(resultCode=" + this.resultCode + ", resultMsg=" + this.resultMsg + ", resultStatus=" + this.resultStatus + ")";
            }
        }

        public Body(Object obj, List<EmiEligibility> list, Object obj2, ResultInfo resultInfo) {
            this.eligible = obj;
            this.emiEligibility = list;
            this.message = obj2;
            this.resultInfo = resultInfo;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Body copy$default(Body body, Object obj, List list, Object obj2, ResultInfo resultInfo, int i10, Object obj3) {
            if ((i10 & 1) != 0) {
                obj = body.eligible;
            }
            if ((i10 & 2) != 0) {
                list = body.emiEligibility;
            }
            if ((i10 & 4) != 0) {
                obj2 = body.message;
            }
            if ((i10 & 8) != 0) {
                resultInfo = body.resultInfo;
            }
            return body.copy(obj, list, obj2, resultInfo);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Object getEligible() {
            return this.eligible;
        }

        public final List<EmiEligibility> component2() {
            return this.emiEligibility;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Object getMessage() {
            return this.message;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final ResultInfo getResultInfo() {
            return this.resultInfo;
        }

        public final Body copy(Object eligible, List<EmiEligibility> emiEligibility, Object message, ResultInfo resultInfo) {
            return new Body(eligible, emiEligibility, message, resultInfo);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Body)) {
                return false;
            }
            Body body = (Body) other;
            return Intrinsics.areEqual(this.eligible, body.eligible) && Intrinsics.areEqual(this.emiEligibility, body.emiEligibility) && Intrinsics.areEqual(this.message, body.message) && Intrinsics.areEqual(this.resultInfo, body.resultInfo);
        }

        public final Object getEligible() {
            return this.eligible;
        }

        public final List<EmiEligibility> getEmiEligibility() {
            return this.emiEligibility;
        }

        public final Object getMessage() {
            return this.message;
        }

        public final ResultInfo getResultInfo() {
            return this.resultInfo;
        }

        public int hashCode() {
            Object obj = this.eligible;
            int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
            List<EmiEligibility> list = this.emiEligibility;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            Object obj2 = this.message;
            int iHashCode3 = (iHashCode2 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
            ResultInfo resultInfo = this.resultInfo;
            return iHashCode3 + (resultInfo != null ? resultInfo.hashCode() : 0);
        }

        public final void setEligible(Object obj) {
            this.eligible = obj;
        }

        public final void setEmiEligibility(List<EmiEligibility> list) {
            this.emiEligibility = list;
        }

        public final void setMessage(Object obj) {
            this.message = obj;
        }

        public final void setResultInfo(ResultInfo resultInfo) {
            this.resultInfo = resultInfo;
        }

        public String toString() {
            return "Body(eligible=" + this.eligible + ", emiEligibility=" + this.emiEligibility + ", message=" + this.message + ", resultInfo=" + this.resultInfo + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0016"}, d2 = {"Lnet/one97/paytm/nativesdk/emi/mobilenumbereligibilitycheck/models/DcEmiMobileNumberEligibilityResponse$Head;", "", "responseTimestamp", "", "version", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getResponseTimestamp", "()Ljava/lang/String;", "setResponseTimestamp", "(Ljava/lang/String;)V", "getVersion", "setVersion", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Head {
        public static final int $stable = 8;

        @SerializedName("responseTimestamp")
        private String responseTimestamp;

        @SerializedName("version")
        private String version;

        public Head(String str, String str2) {
            this.responseTimestamp = str;
            this.version = str2;
        }

        public static /* synthetic */ Head copy$default(Head head, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = head.responseTimestamp;
            }
            if ((i10 & 2) != 0) {
                str2 = head.version;
            }
            return head.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getResponseTimestamp() {
            return this.responseTimestamp;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getVersion() {
            return this.version;
        }

        public final Head copy(String responseTimestamp, String version) {
            return new Head(responseTimestamp, version);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Head)) {
                return false;
            }
            Head head = (Head) other;
            return Intrinsics.areEqual(this.responseTimestamp, head.responseTimestamp) && Intrinsics.areEqual(this.version, head.version);
        }

        public final String getResponseTimestamp() {
            return this.responseTimestamp;
        }

        public final String getVersion() {
            return this.version;
        }

        public int hashCode() {
            String str = this.responseTimestamp;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.version;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public final void setResponseTimestamp(String str) {
            this.responseTimestamp = str;
        }

        public final void setVersion(String str) {
            this.version = str;
        }

        public String toString() {
            return "Head(responseTimestamp=" + this.responseTimestamp + ", version=" + this.version + ")";
        }
    }

    public DcEmiMobileNumberEligibilityResponse() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ DcEmiMobileNumberEligibilityResponse copy$default(DcEmiMobileNumberEligibilityResponse dcEmiMobileNumberEligibilityResponse, Body body, Head head, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            body = dcEmiMobileNumberEligibilityResponse.body;
        }
        if ((i10 & 2) != 0) {
            head = dcEmiMobileNumberEligibilityResponse.head;
        }
        if ((i10 & 4) != 0) {
            str = dcEmiMobileNumberEligibilityResponse.eligibleMobileNumber;
        }
        return dcEmiMobileNumberEligibilityResponse.copy(body, head, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Body getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Head getHead() {
        return this.head;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEligibleMobileNumber() {
        return this.eligibleMobileNumber;
    }

    public final DcEmiMobileNumberEligibilityResponse copy(Body body, Head head, String eligibleMobileNumber) {
        return new DcEmiMobileNumberEligibilityResponse(body, head, eligibleMobileNumber);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DcEmiMobileNumberEligibilityResponse)) {
            return false;
        }
        DcEmiMobileNumberEligibilityResponse dcEmiMobileNumberEligibilityResponse = (DcEmiMobileNumberEligibilityResponse) other;
        return Intrinsics.areEqual(this.body, dcEmiMobileNumberEligibilityResponse.body) && Intrinsics.areEqual(this.head, dcEmiMobileNumberEligibilityResponse.head) && Intrinsics.areEqual(this.eligibleMobileNumber, dcEmiMobileNumberEligibilityResponse.eligibleMobileNumber);
    }

    public final Body getBody() {
        return this.body;
    }

    public final String getEligibleMobileNumber() {
        return this.eligibleMobileNumber;
    }

    public final Head getHead() {
        return this.head;
    }

    public int hashCode() {
        Body body = this.body;
        int iHashCode = (body == null ? 0 : body.hashCode()) * 31;
        Head head = this.head;
        int iHashCode2 = (iHashCode + (head == null ? 0 : head.hashCode())) * 31;
        String str = this.eligibleMobileNumber;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final void setBody(Body body) {
        this.body = body;
    }

    public final void setEligibleMobileNumber(String str) {
        this.eligibleMobileNumber = str;
    }

    public final void setHead(Head head) {
        this.head = head;
    }

    public String toString() {
        return "DcEmiMobileNumberEligibilityResponse(body=" + this.body + ", head=" + this.head + ", eligibleMobileNumber=" + this.eligibleMobileNumber + ")";
    }

    public /* synthetic */ DcEmiMobileNumberEligibilityResponse(Body body, Head head, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : body, (i10 & 2) != 0 ? null : head, (i10 & 4) != 0 ? null : str);
    }

    public DcEmiMobileNumberEligibilityResponse(Body body, Head head, String str) {
        this.body = body;
        this.head = head;
        this.eligibleMobileNumber = str;
    }
}
