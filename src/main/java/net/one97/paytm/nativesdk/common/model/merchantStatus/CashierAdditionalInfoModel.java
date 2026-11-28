package net.one97.paytm.nativesdk.common.model.merchantStatus;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\n¨\u0006\u001e"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/merchantStatus/CashierAdditionalInfoModel;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", "priorityUpiAccount", "", "itineraryDisplayURL", "orderAmountLabel", "purposeOfPaymentText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPriorityUpiAccount", "()Ljava/lang/String;", "setPriorityUpiAccount", "(Ljava/lang/String;)V", "getItineraryDisplayURL", "setItineraryDisplayURL", "getOrderAmountLabel", "setOrderAmountLabel", "getPurposeOfPaymentText", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CashierAdditionalInfoModel extends BaseDataModel {
    public static final int $stable = 8;

    @SerializedName("itineraryDisplayURL")
    private String itineraryDisplayURL;

    @SerializedName("orderAmountLabel")
    private String orderAmountLabel;

    @SerializedName("priorityUpiAccount")
    private String priorityUpiAccount;

    @SerializedName("purposeOfPaymentText")
    private final String purposeOfPaymentText;

    public /* synthetic */ CashierAdditionalInfoModel(String str, String str2, String str3, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, str4);
    }

    public static /* synthetic */ CashierAdditionalInfoModel copy$default(CashierAdditionalInfoModel cashierAdditionalInfoModel, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cashierAdditionalInfoModel.priorityUpiAccount;
        }
        if ((i10 & 2) != 0) {
            str2 = cashierAdditionalInfoModel.itineraryDisplayURL;
        }
        if ((i10 & 4) != 0) {
            str3 = cashierAdditionalInfoModel.orderAmountLabel;
        }
        if ((i10 & 8) != 0) {
            str4 = cashierAdditionalInfoModel.purposeOfPaymentText;
        }
        return cashierAdditionalInfoModel.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPriorityUpiAccount() {
        return this.priorityUpiAccount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getItineraryDisplayURL() {
        return this.itineraryDisplayURL;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOrderAmountLabel() {
        return this.orderAmountLabel;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPurposeOfPaymentText() {
        return this.purposeOfPaymentText;
    }

    public final CashierAdditionalInfoModel copy(String priorityUpiAccount, String itineraryDisplayURL, String orderAmountLabel, String purposeOfPaymentText) {
        return new CashierAdditionalInfoModel(priorityUpiAccount, itineraryDisplayURL, orderAmountLabel, purposeOfPaymentText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CashierAdditionalInfoModel)) {
            return false;
        }
        CashierAdditionalInfoModel cashierAdditionalInfoModel = (CashierAdditionalInfoModel) other;
        return Intrinsics.areEqual(this.priorityUpiAccount, cashierAdditionalInfoModel.priorityUpiAccount) && Intrinsics.areEqual(this.itineraryDisplayURL, cashierAdditionalInfoModel.itineraryDisplayURL) && Intrinsics.areEqual(this.orderAmountLabel, cashierAdditionalInfoModel.orderAmountLabel) && Intrinsics.areEqual(this.purposeOfPaymentText, cashierAdditionalInfoModel.purposeOfPaymentText);
    }

    public final String getItineraryDisplayURL() {
        return this.itineraryDisplayURL;
    }

    public final String getOrderAmountLabel() {
        return this.orderAmountLabel;
    }

    public final String getPriorityUpiAccount() {
        return this.priorityUpiAccount;
    }

    public final String getPurposeOfPaymentText() {
        return this.purposeOfPaymentText;
    }

    public int hashCode() {
        String str = this.priorityUpiAccount;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.itineraryDisplayURL;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.orderAmountLabel;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.purposeOfPaymentText;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final void setItineraryDisplayURL(String str) {
        this.itineraryDisplayURL = str;
    }

    public final void setOrderAmountLabel(String str) {
        this.orderAmountLabel = str;
    }

    public final void setPriorityUpiAccount(String str) {
        this.priorityUpiAccount = str;
    }

    public String toString() {
        return "CashierAdditionalInfoModel(priorityUpiAccount=" + this.priorityUpiAccount + ", itineraryDisplayURL=" + this.itineraryDisplayURL + ", orderAmountLabel=" + this.orderAmountLabel + ", purposeOfPaymentText=" + this.purposeOfPaymentText + ")";
    }

    public CashierAdditionalInfoModel(String str, String str2, String str3, String str4) {
        this.priorityUpiAccount = str;
        this.itineraryDisplayURL = str2;
        this.orderAmountLabel = str3;
        this.purposeOfPaymentText = str4;
    }
}
