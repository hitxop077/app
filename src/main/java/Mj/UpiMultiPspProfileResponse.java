package Mj;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Mj.U080F, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J(\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0011J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u000f\"\u0004\b\u001f\u0010 R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010\u0011\"\u0004\b#\u0010$¨\u0006%"}, d2 = {"LMj/U080F;", "LMj/VI3TfJlk;", "LMj/O5Z56VT6;", "upiRespDetails", "", "rawResponse", "<init>", "(LMj/O5Z56VT6;Ljava/lang/String;)V", "response", "Lcom/google/gson/Gson;", "gson", "Lcom/paytm/network/model/IJRPaytmDataModel;", "parseResponse", "(Ljava/lang/String;Lcom/google/gson/Gson;)Lcom/paytm/network/model/IJRPaytmDataModel;", "component1", "()LMj/O5Z56VT6;", "component2", "()Ljava/lang/String;", "copy", "(LMj/O5Z56VT6;Ljava/lang/String;)LMj/U080F;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "LMj/O5Z56VT6;", "getUpiRespDetails", "setUpiRespDetails", "(LMj/O5Z56VT6;)V", "Ljava/lang/String;", "getRawResponse", "setRawResponse", "(Ljava/lang/String;)V", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpiMultiPspProfileResponse extends VI3TfJlk {
    public static final int $stable = 8;

    @SerializedName("rawResponse")
    private String rawResponse;

    @SerializedName("respDetails")
    private UpiRespDetails upiRespDetails;

    public UpiMultiPspProfileResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ UpiMultiPspProfileResponse copy$default(UpiMultiPspProfileResponse upiMultiPspProfileResponse, UpiRespDetails o5z56vt6, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            o5z56vt6 = upiMultiPspProfileResponse.upiRespDetails;
        }
        if ((i10 & 2) != 0) {
            str = upiMultiPspProfileResponse.rawResponse;
        }
        return upiMultiPspProfileResponse.copy(o5z56vt6, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final UpiRespDetails getUpiRespDetails() {
        return this.upiRespDetails;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRawResponse() {
        return this.rawResponse;
    }

    public final UpiMultiPspProfileResponse copy(UpiRespDetails upiRespDetails, String rawResponse) {
        return new UpiMultiPspProfileResponse(upiRespDetails, rawResponse);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpiMultiPspProfileResponse)) {
            return false;
        }
        UpiMultiPspProfileResponse upiMultiPspProfileResponse = (UpiMultiPspProfileResponse) other;
        return Intrinsics.areEqual(this.upiRespDetails, upiMultiPspProfileResponse.upiRespDetails) && Intrinsics.areEqual(this.rawResponse, upiMultiPspProfileResponse.rawResponse);
    }

    public final String getRawResponse() {
        return this.rawResponse;
    }

    public final UpiRespDetails getUpiRespDetails() {
        return this.upiRespDetails;
    }

    public int hashCode() {
        UpiRespDetails o5z56vt6 = this.upiRespDetails;
        int iHashCode = (o5z56vt6 == null ? 0 : o5z56vt6.hashCode()) * 31;
        String str = this.rawResponse;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @Override // com.paytm.network.model.IJRPaytmDataModel
    public IJRPaytmDataModel parseResponse(String response, Gson gson) throws Exception {
        IJRPaytmDataModel response2 = super.parseResponse(response, gson);
        Intrinsics.checkNotNull(response2, "null cannot be cast to non-null type net.one97.paytm.pluginupi.common.model.profile.UpiMultiPspProfileResponse");
        UpiMultiPspProfileResponse upiMultiPspProfileResponse = (UpiMultiPspProfileResponse) response2;
        upiMultiPspProfileResponse.rawResponse = response;
        return upiMultiPspProfileResponse;
    }

    public final void setRawResponse(String str) {
        this.rawResponse = str;
    }

    public final void setUpiRespDetails(UpiRespDetails o5z56vt6) {
        this.upiRespDetails = o5z56vt6;
    }

    public String toString() {
        return "UpiMultiPspProfileResponse(upiRespDetails=" + this.upiRespDetails + ", rawResponse=" + this.rawResponse + ")";
    }

    public /* synthetic */ UpiMultiPspProfileResponse(UpiRespDetails o5z56vt6, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        UpiProfileDetail gyx10a = null;
        byte b10 = 0;
        byte b11 = 0;
        if ((i10 & 1) != 0) {
            o5z56vt6 = new UpiRespDetails(gyx10a, b11 == true ? 1 : 0, 3, b10 == true ? 1 : 0);
        }
        this(o5z56vt6, (i10 & 2) != 0 ? null : str);
    }

    public UpiMultiPspProfileResponse(UpiRespDetails o5z56vt6, String str) {
        super(null, null, null, null, 15, null);
        this.upiRespDetails = o5z56vt6;
        this.rawResponse = str;
    }
}
