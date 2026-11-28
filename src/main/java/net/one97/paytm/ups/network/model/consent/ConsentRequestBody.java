package net.one97.paytm.ups.network.model.consent;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lnet/one97/paytm/ups/network/model/consent/ConsentRequestBody;", "", "request", "Lnet/one97/paytm/ups/network/model/consent/Request;", "requestId", "", "<init>", "(Lnet/one97/paytm/ups/network/model/consent/Request;Ljava/lang/String;)V", "getRequest", "()Lnet/one97/paytm/ups/network/model/consent/Request;", "getRequestId", "()Ljava/lang/String;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "ups-sdk_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ConsentRequestBody {
    private final Request request;
    private final String requestId;

    public ConsentRequestBody() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ ConsentRequestBody copy$default(ConsentRequestBody consentRequestBody, Request request, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            request = consentRequestBody.request;
        }
        if ((i10 & 2) != 0) {
            str = consentRequestBody.requestId;
        }
        return consentRequestBody.copy(request, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Request getRequest() {
        return this.request;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    public final ConsentRequestBody copy(Request request, String requestId) {
        return new ConsentRequestBody(request, requestId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConsentRequestBody)) {
            return false;
        }
        ConsentRequestBody consentRequestBody = (ConsentRequestBody) other;
        return Intrinsics.areEqual(this.request, consentRequestBody.request) && Intrinsics.areEqual(this.requestId, consentRequestBody.requestId);
    }

    public final Request getRequest() {
        return this.request;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public int hashCode() {
        Request request = this.request;
        int iHashCode = (request == null ? 0 : request.hashCode()) * 31;
        String str = this.requestId;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "ConsentRequestBody(request=" + this.request + ", requestId=" + this.requestId + ")";
    }

    public ConsentRequestBody(Request request, String str) {
        this.request = request;
        this.requestId = str;
    }

    public /* synthetic */ ConsentRequestBody(Request request, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : request, (i10 & 2) != 0 ? null : str);
    }
}
