package net.one97.paytm.nativesdk.network.response;

import com.android.volley.VolleyError;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lnet/one97/paytm/nativesdk/network/response/PollResponse;", "", "<init>", "()V", "Success", "Error", "PollingStarted", "PollingFinished", "Lnet/one97/paytm/nativesdk/network/response/PollResponse$Error;", "Lnet/one97/paytm/nativesdk/network/response/PollResponse$PollingFinished;", "Lnet/one97/paytm/nativesdk/network/response/PollResponse$PollingStarted;", "Lnet/one97/paytm/nativesdk/network/response/PollResponse$Success;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class PollResponse {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/nativesdk/network/response/PollResponse$Error;", "Lnet/one97/paytm/nativesdk/network/response/PollResponse;", AddMoneyConstants.THIRD_PARTY_ERROR, "Lcom/android/volley/VolleyError;", "errorInfo", "Lcom/paytm/network/model/IJRPaytmDataModel;", "<init>", "(Lcom/android/volley/VolleyError;Lcom/paytm/network/model/IJRPaytmDataModel;)V", "getError", "()Lcom/android/volley/VolleyError;", "getErrorInfo", "()Lcom/paytm/network/model/IJRPaytmDataModel;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Error extends PollResponse {
        public static final int $stable = 8;
        private final VolleyError error;
        private final IJRPaytmDataModel errorInfo;

        public Error(VolleyError volleyError, IJRPaytmDataModel iJRPaytmDataModel) {
            super(null);
            this.error = volleyError;
            this.errorInfo = iJRPaytmDataModel;
        }

        public static /* synthetic */ Error copy$default(Error error, VolleyError volleyError, IJRPaytmDataModel iJRPaytmDataModel, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                volleyError = error.error;
            }
            if ((i10 & 2) != 0) {
                iJRPaytmDataModel = error.errorInfo;
            }
            return error.copy(volleyError, iJRPaytmDataModel);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final VolleyError getError() {
            return this.error;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final IJRPaytmDataModel getErrorInfo() {
            return this.errorInfo;
        }

        public final Error copy(VolleyError error, IJRPaytmDataModel errorInfo) {
            return new Error(error, errorInfo);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            Error error = (Error) other;
            return Intrinsics.areEqual(this.error, error.error) && Intrinsics.areEqual(this.errorInfo, error.errorInfo);
        }

        public final VolleyError getError() {
            return this.error;
        }

        public final IJRPaytmDataModel getErrorInfo() {
            return this.errorInfo;
        }

        public int hashCode() {
            VolleyError volleyError = this.error;
            int iHashCode = (volleyError == null ? 0 : volleyError.hashCode()) * 31;
            IJRPaytmDataModel iJRPaytmDataModel = this.errorInfo;
            return iHashCode + (iJRPaytmDataModel != null ? iJRPaytmDataModel.hashCode() : 0);
        }

        public String toString() {
            return "Error(error=" + this.error + ", errorInfo=" + this.errorInfo + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/paytm/nativesdk/network/response/PollResponse$PollingFinished;", "Lnet/one97/paytm/nativesdk/network/response/PollResponse;", "<init>", "()V", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class PollingFinished extends PollResponse {
        public static final int $stable = 0;
        public static final PollingFinished INSTANCE = new PollingFinished();

        private PollingFinished() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/paytm/nativesdk/network/response/PollResponse$PollingStarted;", "Lnet/one97/paytm/nativesdk/network/response/PollResponse;", "<init>", "()V", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class PollingStarted extends PollResponse {
        public static final int $stable = 0;
        public static final PollingStarted INSTANCE = new PollingStarted();

        private PollingStarted() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lnet/one97/paytm/nativesdk/network/response/PollResponse$Success;", "Lnet/one97/paytm/nativesdk/network/response/PollResponse;", "response", "Lcom/paytm/network/model/IJRPaytmDataModel;", "<init>", "(Lcom/paytm/network/model/IJRPaytmDataModel;)V", "getResponse", "()Lcom/paytm/network/model/IJRPaytmDataModel;", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Success extends PollResponse {
        public static final int $stable = 8;
        private final IJRPaytmDataModel response;

        public Success(IJRPaytmDataModel iJRPaytmDataModel) {
            super(null);
            this.response = iJRPaytmDataModel;
        }

        public static /* synthetic */ Success copy$default(Success success, IJRPaytmDataModel iJRPaytmDataModel, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                iJRPaytmDataModel = success.response;
            }
            return success.copy(iJRPaytmDataModel);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final IJRPaytmDataModel getResponse() {
            return this.response;
        }

        public final Success copy(IJRPaytmDataModel response) {
            return new Success(response);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Success) && Intrinsics.areEqual(this.response, ((Success) other).response);
        }

        public final IJRPaytmDataModel getResponse() {
            return this.response;
        }

        public int hashCode() {
            IJRPaytmDataModel iJRPaytmDataModel = this.response;
            if (iJRPaytmDataModel == null) {
                return 0;
            }
            return iJRPaytmDataModel.hashCode();
        }

        public String toString() {
            return "Success(response=" + this.response + ")";
        }
    }

    public /* synthetic */ PollResponse(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private PollResponse() {
    }
}
