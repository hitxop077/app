package Vi;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.model.Response;

/* JADX INFO: renamed from: Vi.N1vNRFSd, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ:\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001d\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001e\u0010\u000bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010\u000f¨\u0006!"}, d2 = {"LVi/N1vNRFSd;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "code", "status", "message", "Lnet/one97/paytm/phoenix/model/Response;", "response", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/phoenix/model/Response;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Lnet/one97/paytm/phoenix/model/Response;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/phoenix/model/Response;)LVi/N1vNRFSd;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCode", "getStatus", "getMessage", "Lnet/one97/paytm/phoenix/model/Response;", "getResponse", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PhoenixMerchantQRModel extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("code")
    private final String code;

    @SerializedName("message")
    private final String message;

    @SerializedName("response")
    private final Response response;

    @SerializedName("status")
    private final String status;

    public PhoenixMerchantQRModel() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ PhoenixMerchantQRModel copy$default(PhoenixMerchantQRModel phoenixMerchantQRModel, String str, String str2, String str3, Response response, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = phoenixMerchantQRModel.code;
        }
        if ((i10 & 2) != 0) {
            str2 = phoenixMerchantQRModel.status;
        }
        if ((i10 & 4) != 0) {
            str3 = phoenixMerchantQRModel.message;
        }
        if ((i10 & 8) != 0) {
            response = phoenixMerchantQRModel.response;
        }
        return phoenixMerchantQRModel.copy(str, str2, str3, response);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Response getResponse() {
        return this.response;
    }

    public final PhoenixMerchantQRModel copy(String code, String status, String message, Response response) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(message, "message");
        return new PhoenixMerchantQRModel(code, status, message, response);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhoenixMerchantQRModel)) {
            return false;
        }
        PhoenixMerchantQRModel phoenixMerchantQRModel = (PhoenixMerchantQRModel) other;
        return Intrinsics.areEqual(this.code, phoenixMerchantQRModel.code) && Intrinsics.areEqual(this.status, phoenixMerchantQRModel.status) && Intrinsics.areEqual(this.message, phoenixMerchantQRModel.message) && Intrinsics.areEqual(this.response, phoenixMerchantQRModel.response);
    }

    public final String getCode() {
        return this.code;
    }

    public final String getMessage() {
        return this.message;
    }

    public final Response getResponse() {
        return this.response;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        int iHashCode = ((((this.code.hashCode() * 31) + this.status.hashCode()) * 31) + this.message.hashCode()) * 31;
        Response response = this.response;
        return iHashCode + (response == null ? 0 : response.hashCode());
    }

    public String toString() {
        return "PhoenixMerchantQRModel(code=" + this.code + ", status=" + this.status + ", message=" + this.message + ", response=" + this.response + ")";
    }

    public /* synthetic */ PhoenixMerchantQRModel(String str, String str2, String str3, Response response, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "" : str3, (i10 & 8) != 0 ? null : response);
    }

    public PhoenixMerchantQRModel(String code, String status, String message, Response response) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(message, "message");
        this.code = code;
        this.status = status;
        this.message = message;
        this.response = response;
    }
}
