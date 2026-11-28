package net.one97.paytm.phoenix.data;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.api.H5Event;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lnet/one97/paytm/phoenix/data/AlwaysActiveBridgeResponse;", "", "h5Event", "Lnet/one97/paytm/phoenix/api/H5Event;", "result", "Lorg/json/JSONObject;", "<init>", "(Lnet/one97/paytm/phoenix/api/H5Event;Lorg/json/JSONObject;)V", "getH5Event", "()Lnet/one97/paytm/phoenix/api/H5Event;", "getResult", "()Lorg/json/JSONObject;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AlwaysActiveBridgeResponse {
    public static final int $stable = 8;
    private final H5Event h5Event;
    private final JSONObject result;

    public AlwaysActiveBridgeResponse(H5Event h5Event, JSONObject result) {
        Intrinsics.checkNotNullParameter(h5Event, "h5Event");
        Intrinsics.checkNotNullParameter(result, "result");
        this.h5Event = h5Event;
        this.result = result;
    }

    public static /* synthetic */ AlwaysActiveBridgeResponse copy$default(AlwaysActiveBridgeResponse alwaysActiveBridgeResponse, H5Event h5Event, JSONObject jSONObject, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            h5Event = alwaysActiveBridgeResponse.h5Event;
        }
        if ((i10 & 2) != 0) {
            jSONObject = alwaysActiveBridgeResponse.result;
        }
        return alwaysActiveBridgeResponse.copy(h5Event, jSONObject);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final H5Event getH5Event() {
        return this.h5Event;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final JSONObject getResult() {
        return this.result;
    }

    public final AlwaysActiveBridgeResponse copy(H5Event h5Event, JSONObject result) {
        Intrinsics.checkNotNullParameter(h5Event, "h5Event");
        Intrinsics.checkNotNullParameter(result, "result");
        return new AlwaysActiveBridgeResponse(h5Event, result);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AlwaysActiveBridgeResponse)) {
            return false;
        }
        AlwaysActiveBridgeResponse alwaysActiveBridgeResponse = (AlwaysActiveBridgeResponse) other;
        return Intrinsics.areEqual(this.h5Event, alwaysActiveBridgeResponse.h5Event) && Intrinsics.areEqual(this.result, alwaysActiveBridgeResponse.result);
    }

    public final H5Event getH5Event() {
        return this.h5Event;
    }

    public final JSONObject getResult() {
        return this.result;
    }

    public int hashCode() {
        return (this.h5Event.hashCode() * 31) + this.result.hashCode();
    }

    public String toString() {
        return "AlwaysActiveBridgeResponse(h5Event=" + this.h5Event + ", result=" + this.result + ")";
    }
}
