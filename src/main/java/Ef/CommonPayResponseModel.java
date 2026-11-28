package Ef;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.model.SFMiYa;

/* JADX INFO: renamed from: Ef.AAnYcst, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000eJ\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000eJ\u0010\u0010\u0014\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015JV\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000eJ\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b\"\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b#\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b$\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b%\u0010\u000eR\u001a\u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b&\u0010\u000eR\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010'\u001a\u0004\b(\u0010\u0015¨\u0006)"}, d2 = {"LEf/AAnYcst;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "banKrrn", SDKConstants.SEQUENCE_NUMBER, "upiTranlogId", "accountReferenceNumber", "message", "response", "", "success", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)LEf/AAnYcst;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getBanKrrn", "getSeqNo", "getUpiTranlogId", "getAccountReferenceNumber", "getMessage", "getResponse", "Z", "getSuccess", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CommonPayResponseModel extends SFMiYa {
    public static final int $stable = 0;

    @SerializedName("accountReferenceNumber")
    private final String accountReferenceNumber;

    @SerializedName("BankRRN")
    private final String banKrrn;

    @SerializedName("message")
    private final String message;

    @SerializedName(alternate = {"respCode"}, value = "response")
    private final String response;

    @SerializedName("SeqNo")
    private final String seqNo;

    @SerializedName("success")
    private final boolean success;

    @SerializedName("UpiTranlogId")
    private final String upiTranlogId;

    public CommonPayResponseModel(String banKrrn, String seqNo, String upiTranlogId, String accountReferenceNumber, String message, String response, boolean z10) {
        Intrinsics.checkNotNullParameter(banKrrn, "banKrrn");
        Intrinsics.checkNotNullParameter(seqNo, "seqNo");
        Intrinsics.checkNotNullParameter(upiTranlogId, "upiTranlogId");
        Intrinsics.checkNotNullParameter(accountReferenceNumber, "accountReferenceNumber");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(response, "response");
        this.banKrrn = banKrrn;
        this.seqNo = seqNo;
        this.upiTranlogId = upiTranlogId;
        this.accountReferenceNumber = accountReferenceNumber;
        this.message = message;
        this.response = response;
        this.success = z10;
    }

    public static /* synthetic */ CommonPayResponseModel copy$default(CommonPayResponseModel commonPayResponseModel, String str, String str2, String str3, String str4, String str5, String str6, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = commonPayResponseModel.banKrrn;
        }
        if ((i10 & 2) != 0) {
            str2 = commonPayResponseModel.seqNo;
        }
        if ((i10 & 4) != 0) {
            str3 = commonPayResponseModel.upiTranlogId;
        }
        if ((i10 & 8) != 0) {
            str4 = commonPayResponseModel.accountReferenceNumber;
        }
        if ((i10 & 16) != 0) {
            str5 = commonPayResponseModel.message;
        }
        if ((i10 & 32) != 0) {
            str6 = commonPayResponseModel.response;
        }
        if ((i10 & 64) != 0) {
            z10 = commonPayResponseModel.success;
        }
        String str7 = str6;
        boolean z11 = z10;
        String str8 = str5;
        String str9 = str3;
        return commonPayResponseModel.copy(str, str2, str9, str4, str8, str7, z11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBanKrrn() {
        return this.banKrrn;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSeqNo() {
        return this.seqNo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUpiTranlogId() {
        return this.upiTranlogId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAccountReferenceNumber() {
        return this.accountReferenceNumber;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getResponse() {
        return this.response;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    public final CommonPayResponseModel copy(String banKrrn, String seqNo, String upiTranlogId, String accountReferenceNumber, String message, String response, boolean success) {
        Intrinsics.checkNotNullParameter(banKrrn, "banKrrn");
        Intrinsics.checkNotNullParameter(seqNo, "seqNo");
        Intrinsics.checkNotNullParameter(upiTranlogId, "upiTranlogId");
        Intrinsics.checkNotNullParameter(accountReferenceNumber, "accountReferenceNumber");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(response, "response");
        return new CommonPayResponseModel(banKrrn, seqNo, upiTranlogId, accountReferenceNumber, message, response, success);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommonPayResponseModel)) {
            return false;
        }
        CommonPayResponseModel commonPayResponseModel = (CommonPayResponseModel) other;
        return Intrinsics.areEqual(this.banKrrn, commonPayResponseModel.banKrrn) && Intrinsics.areEqual(this.seqNo, commonPayResponseModel.seqNo) && Intrinsics.areEqual(this.upiTranlogId, commonPayResponseModel.upiTranlogId) && Intrinsics.areEqual(this.accountReferenceNumber, commonPayResponseModel.accountReferenceNumber) && Intrinsics.areEqual(this.message, commonPayResponseModel.message) && Intrinsics.areEqual(this.response, commonPayResponseModel.response) && this.success == commonPayResponseModel.success;
    }

    public final String getAccountReferenceNumber() {
        return this.accountReferenceNumber;
    }

    public final String getBanKrrn() {
        return this.banKrrn;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getResponse() {
        return this.response;
    }

    public final String getSeqNo() {
        return this.seqNo;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final String getUpiTranlogId() {
        return this.upiTranlogId;
    }

    public int hashCode() {
        return (((((((((((this.banKrrn.hashCode() * 31) + this.seqNo.hashCode()) * 31) + this.upiTranlogId.hashCode()) * 31) + this.accountReferenceNumber.hashCode()) * 31) + this.message.hashCode()) * 31) + this.response.hashCode()) * 31) + Boolean.hashCode(this.success);
    }

    public String toString() {
        return "CommonPayResponseModel(banKrrn=" + this.banKrrn + ", seqNo=" + this.seqNo + ", upiTranlogId=" + this.upiTranlogId + ", accountReferenceNumber=" + this.accountReferenceNumber + ", message=" + this.message + ", response=" + this.response + ", success=" + this.success + ")";
    }
}
