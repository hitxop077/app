package net.one97.paytm.common.entity.moneytransfer;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001d\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0006HÆ\u0003J\t\u0010!\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001cJR\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010%J\u0013\u0010&\u001a\u00020\u00062\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020\nHÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u000e\"\u0004\b\u001a\u0010\u0010R\u001a\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001c¨\u0006+"}, d2 = {"Lnet/one97/paytm/common/entity/moneytransfer/PPBPrevalidateResponseModel;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "message", "", "tooltipMessage", "displayMessageFlag", "", "proceedFlag", PaymentBankConstants.PB_ACCOUNT_STATUS, "responseCode", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/Integer;)V", "getMessage", "()Ljava/lang/String;", "setMessage", "(Ljava/lang/String;)V", "getTooltipMessage", "setTooltipMessage", "getDisplayMessageFlag", "()Z", "setDisplayMessageFlag", "(Z)V", "getProceedFlag", "setProceedFlag", "getAccountStatus", "setAccountStatus", "getResponseCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/Integer;)Lnet/one97/paytm/common/entity/moneytransfer/PPBPrevalidateResponseModel;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PPBPrevalidateResponseModel extends IJRPaytmDataModel {
    private String accountStatus;
    private boolean displayMessageFlag;
    private String message;
    private boolean proceedFlag;

    @SerializedName("response_code")
    private final Integer responseCode;
    private String tooltipMessage;

    public /* synthetic */ PPBPrevalidateResponseModel(String str, String str2, boolean z10, boolean z11, String str3, Integer num, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? false : z11, str3, num);
    }

    public static /* synthetic */ PPBPrevalidateResponseModel copy$default(PPBPrevalidateResponseModel pPBPrevalidateResponseModel, String str, String str2, boolean z10, boolean z11, String str3, Integer num, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = pPBPrevalidateResponseModel.message;
        }
        if ((i10 & 2) != 0) {
            str2 = pPBPrevalidateResponseModel.tooltipMessage;
        }
        if ((i10 & 4) != 0) {
            z10 = pPBPrevalidateResponseModel.displayMessageFlag;
        }
        if ((i10 & 8) != 0) {
            z11 = pPBPrevalidateResponseModel.proceedFlag;
        }
        if ((i10 & 16) != 0) {
            str3 = pPBPrevalidateResponseModel.accountStatus;
        }
        if ((i10 & 32) != 0) {
            num = pPBPrevalidateResponseModel.responseCode;
        }
        String str4 = str3;
        Integer num2 = num;
        return pPBPrevalidateResponseModel.copy(str, str2, z10, z11, str4, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTooltipMessage() {
        return this.tooltipMessage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getDisplayMessageFlag() {
        return this.displayMessageFlag;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getProceedFlag() {
        return this.proceedFlag;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAccountStatus() {
        return this.accountStatus;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getResponseCode() {
        return this.responseCode;
    }

    public final PPBPrevalidateResponseModel copy(String message, String tooltipMessage, boolean displayMessageFlag, boolean proceedFlag, String accountStatus, Integer responseCode) {
        return new PPBPrevalidateResponseModel(message, tooltipMessage, displayMessageFlag, proceedFlag, accountStatus, responseCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PPBPrevalidateResponseModel)) {
            return false;
        }
        PPBPrevalidateResponseModel pPBPrevalidateResponseModel = (PPBPrevalidateResponseModel) other;
        return Intrinsics.areEqual(this.message, pPBPrevalidateResponseModel.message) && Intrinsics.areEqual(this.tooltipMessage, pPBPrevalidateResponseModel.tooltipMessage) && this.displayMessageFlag == pPBPrevalidateResponseModel.displayMessageFlag && this.proceedFlag == pPBPrevalidateResponseModel.proceedFlag && Intrinsics.areEqual(this.accountStatus, pPBPrevalidateResponseModel.accountStatus) && Intrinsics.areEqual(this.responseCode, pPBPrevalidateResponseModel.responseCode);
    }

    public final String getAccountStatus() {
        return this.accountStatus;
    }

    public final boolean getDisplayMessageFlag() {
        return this.displayMessageFlag;
    }

    public final String getMessage() {
        return this.message;
    }

    public final boolean getProceedFlag() {
        return this.proceedFlag;
    }

    public final Integer getResponseCode() {
        return this.responseCode;
    }

    public final String getTooltipMessage() {
        return this.tooltipMessage;
    }

    public int hashCode() {
        String str = this.message;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.tooltipMessage;
        int iHashCode2 = (((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.displayMessageFlag)) * 31) + Boolean.hashCode(this.proceedFlag)) * 31;
        String str3 = this.accountStatus;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.responseCode;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final void setAccountStatus(String str) {
        this.accountStatus = str;
    }

    public final void setDisplayMessageFlag(boolean z10) {
        this.displayMessageFlag = z10;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setProceedFlag(boolean z10) {
        this.proceedFlag = z10;
    }

    public final void setTooltipMessage(String str) {
        this.tooltipMessage = str;
    }

    public String toString() {
        return "PPBPrevalidateResponseModel(message=" + this.message + ", tooltipMessage=" + this.tooltipMessage + ", displayMessageFlag=" + this.displayMessageFlag + ", proceedFlag=" + this.proceedFlag + ", accountStatus=" + this.accountStatus + ", responseCode=" + this.responseCode + ")";
    }

    public PPBPrevalidateResponseModel(String str, String str2, boolean z10, boolean z11, String str3, Integer num) {
        this.message = str;
        this.tooltipMessage = str2;
        this.displayMessageFlag = z10;
        this.proceedFlag = z11;
        this.accountStatus = str3;
        this.responseCode = num;
    }
}
