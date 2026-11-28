package p482pn;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: pn.Gyx10a, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ(\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\bJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\b\"\u0004\b\u0017\u0010\u0018R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0019\u0010\b\"\u0004\b\u001a\u0010\u0018¨\u0006\u001b"}, d2 = {"Lpn/Gyx10a;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "receiverNumber", "receiverOperator", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lpn/Gyx10a;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getReceiverNumber", "setReceiverNumber", "(Ljava/lang/String;)V", "getReceiverOperator", "setReceiverOperator", "smssdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SmsReceiverData extends IJRPaytmDataModel {

    @SerializedName("receiverNumber")
    private String receiverNumber;

    @SerializedName("receiverOperator")
    private String receiverOperator;

    public SmsReceiverData() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ SmsReceiverData copy$default(SmsReceiverData smsReceiverData, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = smsReceiverData.receiverNumber;
        }
        if ((i10 & 2) != 0) {
            str2 = smsReceiverData.receiverOperator;
        }
        return smsReceiverData.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getReceiverNumber() {
        return this.receiverNumber;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getReceiverOperator() {
        return this.receiverOperator;
    }

    public final SmsReceiverData copy(String receiverNumber, String receiverOperator) {
        return new SmsReceiverData(receiverNumber, receiverOperator);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SmsReceiverData)) {
            return false;
        }
        SmsReceiverData smsReceiverData = (SmsReceiverData) other;
        return Intrinsics.areEqual(this.receiverNumber, smsReceiverData.receiverNumber) && Intrinsics.areEqual(this.receiverOperator, smsReceiverData.receiverOperator);
    }

    public final String getReceiverNumber() {
        return this.receiverNumber;
    }

    public final String getReceiverOperator() {
        return this.receiverOperator;
    }

    public int hashCode() {
        String str = this.receiverNumber;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.receiverOperator;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setReceiverNumber(String str) {
        this.receiverNumber = str;
    }

    public final void setReceiverOperator(String str) {
        this.receiverOperator = str;
    }

    public String toString() {
        return "SmsReceiverData(receiverNumber=" + this.receiverNumber + ", receiverOperator=" + this.receiverOperator + ")";
    }

    public /* synthetic */ SmsReceiverData(String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2);
    }

    public SmsReceiverData(String str, String str2) {
        this.receiverNumber = str;
        this.receiverOperator = str2;
    }
}
