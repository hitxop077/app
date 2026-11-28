package net.one97.paytm.scanner.models.networkmodels;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.p2p.PaytmCommonError;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.transcation.viewmodel.DirectFormItemType;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001d"}, d2 = {"Lnet/one97/paytm/scanner/models/networkmodels/NetworkResource;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "status", "Lnet/one97/paytm/scanner/models/networkmodels/Status;", "data", "Lcom/paytm/network/model/IJRPaytmDataModel;", AddMoneyConstants.THIRD_PARTY_ERROR, "Lnet/one97/paytm/common/entity/p2p/PaytmCommonError;", "<init>", "(Lnet/one97/paytm/scanner/models/networkmodels/Status;Lcom/paytm/network/model/IJRPaytmDataModel;Lnet/one97/paytm/common/entity/p2p/PaytmCommonError;)V", "getStatus", "()Lnet/one97/paytm/scanner/models/networkmodels/Status;", "getData", "()Lcom/paytm/network/model/IJRPaytmDataModel;", "getError", "()Lnet/one97/paytm/common/entity/p2p/PaytmCommonError;", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "Companion", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class NetworkResource implements IJRDataModel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("data")
    private final IJRPaytmDataModel data;

    @SerializedName(AddMoneyConstants.THIRD_PARTY_ERROR)
    private final PaytmCommonError error;

    @SerializedName("status")
    private final Status status;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\"\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\rJ\u0006\u0010\u000e\u001a\u00020\u0005J\u0006\u0010\u000f\u001a\u00020\u0005¨\u0006\u0010"}, d2 = {"Lnet/one97/paytm/scanner/models/networkmodels/NetworkResource$Companion;", "", "<init>", "()V", "success", "Lnet/one97/paytm/scanner/models/networkmodels/NetworkResource;", "data", "Lcom/paytm/network/model/IJRPaytmDataModel;", AddMoneyConstants.THIRD_PARTY_ERROR, "statusCode", "", "ijrPaytmDataModel", "networkCustomError", "Lcom/paytm/network/model/NetworkCustomError;", "progress", DirectFormItemType.CANCEL, "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final NetworkResource cancel() {
            return new NetworkResource(Status.CANCELLED, null, null);
        }

        public final NetworkResource error(int statusCode, IJRPaytmDataModel ijrPaytmDataModel, NetworkCustomError networkCustomError) {
            return new NetworkResource(Status.ERROR, null, new PaytmCommonError(statusCode, ijrPaytmDataModel, networkCustomError));
        }

        public final NetworkResource progress() {
            return new NetworkResource(Status.PROGRESS, null, null);
        }

        public final NetworkResource success(IJRPaytmDataModel data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return new NetworkResource(Status.SUCCESS, data, null);
        }

        private Companion() {
        }
    }

    public NetworkResource(Status status, IJRPaytmDataModel iJRPaytmDataModel, PaytmCommonError paytmCommonError) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.status = status;
        this.data = iJRPaytmDataModel;
        this.error = paytmCommonError;
    }

    public static /* synthetic */ NetworkResource copy$default(NetworkResource networkResource, Status status, IJRPaytmDataModel iJRPaytmDataModel, PaytmCommonError paytmCommonError, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            status = networkResource.status;
        }
        if ((i10 & 2) != 0) {
            iJRPaytmDataModel = networkResource.data;
        }
        if ((i10 & 4) != 0) {
            paytmCommonError = networkResource.error;
        }
        return networkResource.copy(status, iJRPaytmDataModel, paytmCommonError);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Status getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final IJRPaytmDataModel getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PaytmCommonError getError() {
        return this.error;
    }

    public final NetworkResource copy(Status status, IJRPaytmDataModel data, PaytmCommonError error) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new NetworkResource(status, data, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NetworkResource)) {
            return false;
        }
        NetworkResource networkResource = (NetworkResource) other;
        return this.status == networkResource.status && Intrinsics.areEqual(this.data, networkResource.data) && Intrinsics.areEqual(this.error, networkResource.error);
    }

    public final IJRPaytmDataModel getData() {
        return this.data;
    }

    public final PaytmCommonError getError() {
        return this.error;
    }

    public final Status getStatus() {
        return this.status;
    }

    public int hashCode() {
        int iHashCode = this.status.hashCode() * 31;
        IJRPaytmDataModel iJRPaytmDataModel = this.data;
        int iHashCode2 = (iHashCode + (iJRPaytmDataModel == null ? 0 : iJRPaytmDataModel.hashCode())) * 31;
        PaytmCommonError paytmCommonError = this.error;
        return iHashCode2 + (paytmCommonError != null ? paytmCommonError.hashCode() : 0);
    }

    public String toString() {
        return "NetworkResource(status=" + this.status + ", data=" + this.data + ", error=" + this.error + ")";
    }
}
