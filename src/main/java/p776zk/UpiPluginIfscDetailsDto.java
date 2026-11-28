package p776zk;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.selectbank.data.models.BankIfscDetails;

/* JADX INFO: renamed from: zk.AAnYcst, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\rJ\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\rJ\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\rJN\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\rJ\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b!\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b#\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b$\u0010\rR\u001a\u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b%\u0010\rR\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b&\u0010\r¨\u0006'"}, d2 = {"Lzk/AAnYcst;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "requestGuid", "orderId", "Lnet/one97/paytm/pluginupi/selectbank/data/models/AAnYcst;", "response", "status", "statusCode", "statusMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/pluginupi/selectbank/data/models/AAnYcst;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lnet/one97/paytm/pluginupi/selectbank/data/models/AAnYcst;", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/pluginupi/selectbank/data/models/AAnYcst;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lzk/AAnYcst;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getRequestGuid", "getOrderId", "Lnet/one97/paytm/pluginupi/selectbank/data/models/AAnYcst;", "getResponse", "getStatus", "getStatusCode", "getStatusMessage", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpiPluginIfscDetailsDto extends SFMiYa {
    public static final int $stable = 8;

    @SerializedName("orderId")
    private final String orderId;

    @SerializedName("requestGuid")
    private final String requestGuid;

    @SerializedName("response")
    private final BankIfscDetails response;

    @SerializedName("status")
    private final String status;

    @SerializedName("statusCode")
    private final String statusCode;

    @SerializedName("statusMessage")
    private final String statusMessage;

    public UpiPluginIfscDetailsDto(String requestGuid, String orderId, BankIfscDetails bankIfscDetails, String status, String statusCode, String statusMessage) {
        Intrinsics.checkNotNullParameter(requestGuid, "requestGuid");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(statusCode, "statusCode");
        Intrinsics.checkNotNullParameter(statusMessage, "statusMessage");
        this.requestGuid = requestGuid;
        this.orderId = orderId;
        this.response = bankIfscDetails;
        this.status = status;
        this.statusCode = statusCode;
        this.statusMessage = statusMessage;
    }

    public static /* synthetic */ UpiPluginIfscDetailsDto copy$default(UpiPluginIfscDetailsDto upiPluginIfscDetailsDto, String str, String str2, BankIfscDetails bankIfscDetails, String str3, String str4, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = upiPluginIfscDetailsDto.requestGuid;
        }
        if ((i10 & 2) != 0) {
            str2 = upiPluginIfscDetailsDto.orderId;
        }
        if ((i10 & 4) != 0) {
            bankIfscDetails = upiPluginIfscDetailsDto.response;
        }
        if ((i10 & 8) != 0) {
            str3 = upiPluginIfscDetailsDto.status;
        }
        if ((i10 & 16) != 0) {
            str4 = upiPluginIfscDetailsDto.statusCode;
        }
        if ((i10 & 32) != 0) {
            str5 = upiPluginIfscDetailsDto.statusMessage;
        }
        String str6 = str4;
        String str7 = str5;
        return upiPluginIfscDetailsDto.copy(str, str2, bankIfscDetails, str3, str6, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRequestGuid() {
        return this.requestGuid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final BankIfscDetails getResponse() {
        return this.response;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getStatusCode() {
        return this.statusCode;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getStatusMessage() {
        return this.statusMessage;
    }

    public final UpiPluginIfscDetailsDto copy(String requestGuid, String orderId, BankIfscDetails response, String status, String statusCode, String statusMessage) {
        Intrinsics.checkNotNullParameter(requestGuid, "requestGuid");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(statusCode, "statusCode");
        Intrinsics.checkNotNullParameter(statusMessage, "statusMessage");
        return new UpiPluginIfscDetailsDto(requestGuid, orderId, response, status, statusCode, statusMessage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpiPluginIfscDetailsDto)) {
            return false;
        }
        UpiPluginIfscDetailsDto upiPluginIfscDetailsDto = (UpiPluginIfscDetailsDto) other;
        return Intrinsics.areEqual(this.requestGuid, upiPluginIfscDetailsDto.requestGuid) && Intrinsics.areEqual(this.orderId, upiPluginIfscDetailsDto.orderId) && Intrinsics.areEqual(this.response, upiPluginIfscDetailsDto.response) && Intrinsics.areEqual(this.status, upiPluginIfscDetailsDto.status) && Intrinsics.areEqual(this.statusCode, upiPluginIfscDetailsDto.statusCode) && Intrinsics.areEqual(this.statusMessage, upiPluginIfscDetailsDto.statusMessage);
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final String getRequestGuid() {
        return this.requestGuid;
    }

    public final BankIfscDetails getResponse() {
        return this.response;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMessage() {
        return this.statusMessage;
    }

    public int hashCode() {
        int iHashCode = ((this.requestGuid.hashCode() * 31) + this.orderId.hashCode()) * 31;
        BankIfscDetails bankIfscDetails = this.response;
        return ((((((iHashCode + (bankIfscDetails == null ? 0 : bankIfscDetails.hashCode())) * 31) + this.status.hashCode()) * 31) + this.statusCode.hashCode()) * 31) + this.statusMessage.hashCode();
    }

    public String toString() {
        return "UpiPluginIfscDetailsDto(requestGuid=" + this.requestGuid + ", orderId=" + this.orderId + ", response=" + this.response + ", status=" + this.status + ", statusCode=" + this.statusCode + ", statusMessage=" + this.statusMessage + ")";
    }
}
