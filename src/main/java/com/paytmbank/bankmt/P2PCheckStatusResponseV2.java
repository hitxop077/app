package com.paytmbank.bankmt;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.utilitycommon.WalletResponseDeserializer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.paytmbank.bankmt.ZIAa4n, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0011\u001a\u0004\u0018\u00010\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b\u001c\u0010\u001fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b \u0010#R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010\u001d\u001a\u0004\b%\u0010\u001fR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010\u0014R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010\u001d\u001a\u0004\b*\u0010\u001fR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010'\u001a\u0004\b,\u0010\u0014R\u001c\u0010\f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b-\u0010'\u001a\u0004\b.\u0010\u0014R$\u00102\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b/\u0010'\u001a\u0004\b0\u0010\u0014\"\u0004\b \u00101R$\u00105\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b3\u0010'\u001a\u0004\b4\u0010\u0014\"\u0004\b\u001c\u00101¨\u00066"}, d2 = {"Lcom/paytmbank/bankmt/ZIAa4n;", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "", "metadata", "orderId", "Lcom/paytmbank/bankmt/A1EmNsWL;", "response", "type", "", "statusMessage", "requestGuid", "status", "statusCode", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;Lcom/paytmbank/bankmt/A1EmNsWL;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/google/gson/Gson;", "gson", "parseResponse", "(Ljava/lang/String;Lcom/google/gson/Gson;)Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "Ljava/lang/Object;", "getMetadata", "()Ljava/lang/Object;", "b", "c", "Lcom/paytmbank/bankmt/A1EmNsWL;", "()Lcom/paytmbank/bankmt/A1EmNsWL;", "d", "getType", "e", "Ljava/lang/String;", "getStatusMessage", "f", "getRequestGuid", "g", "getStatus", "h", "getStatusCode", "i", "getKey", "(Ljava/lang/String;)V", "key", "j", "getIv", "iv", "bankmoneytransfer_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class P2PCheckStatusResponseV2 extends PBNetworkDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("metadata")
    private final Object metadata;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("orderId")
    private final Object orderId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("response")
    private final Response response;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("type")
    private final Object type;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("statusMessage")
    private final String statusMessage;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("requestGuid")
    private final Object requestGuid;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("status")
    private final String status;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("statusCode")
    private final String statusCode;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @SerializedName("key")
    private String key;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @SerializedName("iv")
    private String iv;

    public P2PCheckStatusResponseV2() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Object getOrderId() {
        return this.orderId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Response getResponse() {
        return this.response;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof P2PCheckStatusResponseV2)) {
            return false;
        }
        P2PCheckStatusResponseV2 p2PCheckStatusResponseV2 = (P2PCheckStatusResponseV2) other;
        return Intrinsics.areEqual(this.metadata, p2PCheckStatusResponseV2.metadata) && Intrinsics.areEqual(this.orderId, p2PCheckStatusResponseV2.orderId) && Intrinsics.areEqual(this.response, p2PCheckStatusResponseV2.response) && Intrinsics.areEqual(this.type, p2PCheckStatusResponseV2.type) && Intrinsics.areEqual(this.statusMessage, p2PCheckStatusResponseV2.statusMessage) && Intrinsics.areEqual(this.requestGuid, p2PCheckStatusResponseV2.requestGuid) && Intrinsics.areEqual(this.status, p2PCheckStatusResponseV2.status) && Intrinsics.areEqual(this.statusCode, p2PCheckStatusResponseV2.statusCode);
    }

    public int hashCode() {
        Object obj = this.metadata;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.orderId;
        int iHashCode2 = (iHashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Response response = this.response;
        int iHashCode3 = (iHashCode2 + (response == null ? 0 : response.hashCode())) * 31;
        Object obj3 = this.type;
        int iHashCode4 = (iHashCode3 + (obj3 == null ? 0 : obj3.hashCode())) * 31;
        String str = this.statusMessage;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        Object obj4 = this.requestGuid;
        int iHashCode6 = (iHashCode5 + (obj4 == null ? 0 : obj4.hashCode())) * 31;
        String str2 = this.status;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.statusCode;
        return iHashCode7 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // com.paytmbank.networkmodule.model.PBNetworkDataModel
    public PBNetworkDataModel parseResponse(String response, Gson gson) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(gson, "gson");
        if (response != null) {
            try {
                jSONObject = new JSONObject(response);
            } catch (Exception e10) {
                e10.getMessage();
            }
        } else {
            jSONObject = null;
        }
        if ((jSONObject != null ? jSONObject.getString("response") : null) != null && this.key != null && this.iv != null) {
            GsonBuilder gsonBuilder = new GsonBuilder();
            String str = this.key;
            Intrinsics.checkNotNull(str);
            String str2 = this.iv;
            Intrinsics.checkNotNull(str2);
            return (P2PCheckStatusResponseV2) gsonBuilder.registerTypeAdapter(Response.class, new WalletResponseDeserializer(str, str2, Response.class)).create().fromJson(response, P2PCheckStatusResponseV2.class);
        }
        return null;
    }

    public String toString() {
        return "P2PCheckStatusResponseV2(metadata=" + this.metadata + ", orderId=" + this.orderId + ", response=" + this.response + ", type=" + this.type + ", statusMessage=" + this.statusMessage + ", requestGuid=" + this.requestGuid + ", status=" + this.status + ", statusCode=" + this.statusCode + ")";
    }

    public /* synthetic */ P2PCheckStatusResponseV2(Object obj, Object obj2, Response response, Object obj3, String str, Object obj4, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : obj, (i10 & 2) != 0 ? null : obj2, (i10 & 4) != 0 ? null : response, (i10 & 8) != 0 ? null : obj3, (i10 & 16) != 0 ? null : str, (i10 & 32) != 0 ? null : obj4, (i10 & 64) != 0 ? null : str2, (i10 & 128) != 0 ? null : str3);
    }

    public final void a(String str) {
        this.iv = str;
    }

    public final void b(String str) {
        this.key = str;
    }

    public P2PCheckStatusResponseV2(Object obj, Object obj2, Response response, Object obj3, String str, Object obj4, String str2, String str3) {
        this.metadata = obj;
        this.orderId = obj2;
        this.response = response;
        this.type = obj3;
        this.statusMessage = str;
        this.requestGuid = obj4;
        this.status = str2;
        this.statusCode = str3;
    }
}
