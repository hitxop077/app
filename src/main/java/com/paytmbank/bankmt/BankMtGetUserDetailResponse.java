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

/* JADX INFO: renamed from: com.paytmbank.bankmt.PGzD6265, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000f\u001a\u0004\u0018\u00010\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010\u001b\u001a\u0004\b\u001a\u0010\u001dR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010\u001b\u001a\u0004\b!\u0010\u001dR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010\"\u001a\u0004\b$\u0010\u0012R$\u0010)\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010\"\u001a\u0004\b'\u0010\u0012\"\u0004\b\u001e\u0010(R$\u0010,\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010\"\u001a\u0004\b+\u0010\u0012\"\u0004\b\u001a\u0010(¨\u0006-"}, d2 = {"Lcom/paytmbank/bankmt/PGzD6265;", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "", "orderId", "Lcom/paytmbank/bankmt/XVd5q;", "response", "", "statusMessage", "requestGuid", "status", "statusCode", "<init>", "(Ljava/lang/Object;Lcom/paytmbank/bankmt/XVd5q;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;)V", "Lcom/google/gson/Gson;", "gson", "parseResponse", "(Ljava/lang/String;Lcom/google/gson/Gson;)Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "Ljava/lang/Object;", "getOrderId", "()Ljava/lang/Object;", "b", "Lcom/paytmbank/bankmt/XVd5q;", "()Lcom/paytmbank/bankmt/XVd5q;", "c", "Ljava/lang/String;", "e", "d", "f", "g", "getKey", "(Ljava/lang/String;)V", "key", "h", "getIv", "iv", "bankmoneytransfer_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BankMtGetUserDetailResponse extends PBNetworkDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("orderId")
    private final Object orderId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("response")
    private final ResponseItem response;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("statusMessage")
    private final String statusMessage;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("requestGuid")
    private final Object requestGuid;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("status")
    private final Object status;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("statusCode")
    private final String statusCode;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @SerializedName("key")
    private String key;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @SerializedName("iv")
    private String iv;

    public BankMtGetUserDetailResponse() {
        this(null, null, null, null, null, null, 63, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Object getRequestGuid() {
        return this.requestGuid;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final ResponseItem getResponse() {
        return this.response;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Object getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getStatusCode() {
        return this.statusCode;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getStatusMessage() {
        return this.statusMessage;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BankMtGetUserDetailResponse)) {
            return false;
        }
        BankMtGetUserDetailResponse bankMtGetUserDetailResponse = (BankMtGetUserDetailResponse) other;
        return Intrinsics.areEqual(this.orderId, bankMtGetUserDetailResponse.orderId) && Intrinsics.areEqual(this.response, bankMtGetUserDetailResponse.response) && Intrinsics.areEqual(this.statusMessage, bankMtGetUserDetailResponse.statusMessage) && Intrinsics.areEqual(this.requestGuid, bankMtGetUserDetailResponse.requestGuid) && Intrinsics.areEqual(this.status, bankMtGetUserDetailResponse.status) && Intrinsics.areEqual(this.statusCode, bankMtGetUserDetailResponse.statusCode);
    }

    public int hashCode() {
        Object obj = this.orderId;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        ResponseItem responseItem = this.response;
        int iHashCode2 = (iHashCode + (responseItem == null ? 0 : responseItem.hashCode())) * 31;
        String str = this.statusMessage;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Object obj2 = this.requestGuid;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.status;
        int iHashCode5 = (iHashCode4 + (obj3 == null ? 0 : obj3.hashCode())) * 31;
        String str2 = this.statusCode;
        return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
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
            return (BankMtGetUserDetailResponse) gsonBuilder.registerTypeAdapter(ResponseItem.class, new WalletResponseDeserializer(str, str2, ResponseItem.class)).create().fromJson(response, BankMtGetUserDetailResponse.class);
        }
        return null;
    }

    public String toString() {
        return "BankMtGetUserDetailResponse(orderId=" + this.orderId + ", response=" + this.response + ", statusMessage=" + this.statusMessage + ", requestGuid=" + this.requestGuid + ", status=" + this.status + ", statusCode=" + this.statusCode + ")";
    }

    public /* synthetic */ BankMtGetUserDetailResponse(Object obj, ResponseItem responseItem, String str, Object obj2, Object obj3, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : obj, (i10 & 2) != 0 ? null : responseItem, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? null : obj2, (i10 & 16) != 0 ? null : obj3, (i10 & 32) != 0 ? null : str2);
    }

    public final void a(String str) {
        this.iv = str;
    }

    public final void b(String str) {
        this.key = str;
    }

    public BankMtGetUserDetailResponse(Object obj, ResponseItem responseItem, String str, Object obj2, Object obj3, String str2) {
        this.orderId = obj;
        this.response = responseItem;
        this.statusMessage = str;
        this.requestGuid = obj2;
        this.status = obj3;
        this.statusCode = str2;
    }
}
