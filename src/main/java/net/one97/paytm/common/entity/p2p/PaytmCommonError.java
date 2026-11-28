package net.one97.paytm.common.entity.p2p;

import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006 "}, d2 = {"Lnet/one97/paytm/common/entity/p2p/PaytmCommonError;", "", "statusCode", "", "ijrPaytmDataModel", "Lcom/paytm/network/model/IJRPaytmDataModel;", "networkCustomError", "Lcom/paytm/network/model/NetworkCustomError;", "<init>", "(ILcom/paytm/network/model/IJRPaytmDataModel;Lcom/paytm/network/model/NetworkCustomError;)V", "getStatusCode", "()I", "setStatusCode", "(I)V", "getIjrPaytmDataModel", "()Lcom/paytm/network/model/IJRPaytmDataModel;", "setIjrPaytmDataModel", "(Lcom/paytm/network/model/IJRPaytmDataModel;)V", "getNetworkCustomError", "()Lcom/paytm/network/model/NetworkCustomError;", "setNetworkCustomError", "(Lcom/paytm/network/model/NetworkCustomError;)V", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PaytmCommonError {
    private IJRPaytmDataModel ijrPaytmDataModel;
    private NetworkCustomError networkCustomError;
    private int statusCode;

    public PaytmCommonError(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
        this.statusCode = i10;
        this.ijrPaytmDataModel = iJRPaytmDataModel;
        this.networkCustomError = networkCustomError;
    }

    public static /* synthetic */ PaytmCommonError copy$default(PaytmCommonError paytmCommonError, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = paytmCommonError.statusCode;
        }
        if ((i11 & 2) != 0) {
            iJRPaytmDataModel = paytmCommonError.ijrPaytmDataModel;
        }
        if ((i11 & 4) != 0) {
            networkCustomError = paytmCommonError.networkCustomError;
        }
        return paytmCommonError.copy(i10, iJRPaytmDataModel, networkCustomError);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStatusCode() {
        return this.statusCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final IJRPaytmDataModel getIjrPaytmDataModel() {
        return this.ijrPaytmDataModel;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final NetworkCustomError getNetworkCustomError() {
        return this.networkCustomError;
    }

    public final PaytmCommonError copy(int statusCode, IJRPaytmDataModel ijrPaytmDataModel, NetworkCustomError networkCustomError) {
        return new PaytmCommonError(statusCode, ijrPaytmDataModel, networkCustomError);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaytmCommonError)) {
            return false;
        }
        PaytmCommonError paytmCommonError = (PaytmCommonError) other;
        return this.statusCode == paytmCommonError.statusCode && Intrinsics.areEqual(this.ijrPaytmDataModel, paytmCommonError.ijrPaytmDataModel) && Intrinsics.areEqual(this.networkCustomError, paytmCommonError.networkCustomError);
    }

    public final IJRPaytmDataModel getIjrPaytmDataModel() {
        return this.ijrPaytmDataModel;
    }

    public final NetworkCustomError getNetworkCustomError() {
        return this.networkCustomError;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.statusCode) * 31;
        IJRPaytmDataModel iJRPaytmDataModel = this.ijrPaytmDataModel;
        int iHashCode2 = (iHashCode + (iJRPaytmDataModel == null ? 0 : iJRPaytmDataModel.hashCode())) * 31;
        NetworkCustomError networkCustomError = this.networkCustomError;
        return iHashCode2 + (networkCustomError != null ? networkCustomError.hashCode() : 0);
    }

    public final void setIjrPaytmDataModel(IJRPaytmDataModel iJRPaytmDataModel) {
        this.ijrPaytmDataModel = iJRPaytmDataModel;
    }

    public final void setNetworkCustomError(NetworkCustomError networkCustomError) {
        this.networkCustomError = networkCustomError;
    }

    public final void setStatusCode(int i10) {
        this.statusCode = i10;
    }

    public String toString() {
        return "PaytmCommonError(statusCode=" + this.statusCode + ", ijrPaytmDataModel=" + this.ijrPaytmDataModel + ", networkCustomError=" + this.networkCustomError + ")";
    }
}
