package com.paytmbank.walletnew.utilitycommon.common.model;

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

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003JQ\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0003HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0005HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR \u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000f\"\u0004\b\u0016\u0010\u0017R \u0010\u0018\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u000f\"\u0004\b\u001a\u0010\u0017¨\u0006+"}, d2 = {"Lcom/paytmbank/walletnew/utilitycommon/common/model/UpdateRecentResponse;", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "orderId", "", "response", "", "statusMessage", "requestGuid", "status", "statusCode", "<init>", "(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V", "getOrderId", "()Ljava/lang/Object;", "getResponse", "()Ljava/lang/String;", "getStatusMessage", "getRequestGuid", "getStatus", "getStatusCode", "key", "getKey", "setKey", "(Ljava/lang/String;)V", "iv", "getIv", "setIv", "parseResponse", "gson", "Lcom/google/gson/Gson;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpdateRecentResponse extends PBNetworkDataModel {

    @SerializedName("iv")
    private String iv;

    @SerializedName("key")
    private String key;

    @SerializedName("orderId")
    private final Object orderId;

    @SerializedName("requestGuid")
    private final Object requestGuid;

    @SerializedName("response")
    private final String response;

    @SerializedName("status")
    private final String status;

    @SerializedName("statusCode")
    private final String statusCode;

    @SerializedName("statusMessage")
    private final String statusMessage;

    public UpdateRecentResponse() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ UpdateRecentResponse copy$default(UpdateRecentResponse updateRecentResponse, Object obj, String str, String str2, Object obj2, String str3, String str4, int i10, Object obj3) {
        if ((i10 & 1) != 0) {
            obj = updateRecentResponse.orderId;
        }
        if ((i10 & 2) != 0) {
            str = updateRecentResponse.response;
        }
        if ((i10 & 4) != 0) {
            str2 = updateRecentResponse.statusMessage;
        }
        if ((i10 & 8) != 0) {
            obj2 = updateRecentResponse.requestGuid;
        }
        if ((i10 & 16) != 0) {
            str3 = updateRecentResponse.status;
        }
        if ((i10 & 32) != 0) {
            str4 = updateRecentResponse.statusCode;
        }
        String str5 = str3;
        String str6 = str4;
        return updateRecentResponse.copy(obj, str, str2, obj2, str5, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Object getOrderId() {
        return this.orderId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getResponse() {
        return this.response;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStatusMessage() {
        return this.statusMessage;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Object getRequestGuid() {
        return this.requestGuid;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getStatusCode() {
        return this.statusCode;
    }

    public final UpdateRecentResponse copy(Object orderId, String response, String statusMessage, Object requestGuid, String status, String statusCode) {
        return new UpdateRecentResponse(orderId, response, statusMessage, requestGuid, status, statusCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateRecentResponse)) {
            return false;
        }
        UpdateRecentResponse updateRecentResponse = (UpdateRecentResponse) other;
        return Intrinsics.areEqual(this.orderId, updateRecentResponse.orderId) && Intrinsics.areEqual(this.response, updateRecentResponse.response) && Intrinsics.areEqual(this.statusMessage, updateRecentResponse.statusMessage) && Intrinsics.areEqual(this.requestGuid, updateRecentResponse.requestGuid) && Intrinsics.areEqual(this.status, updateRecentResponse.status) && Intrinsics.areEqual(this.statusCode, updateRecentResponse.statusCode);
    }

    public final String getIv() {
        return this.iv;
    }

    public final String getKey() {
        return this.key;
    }

    public final Object getOrderId() {
        return this.orderId;
    }

    public final Object getRequestGuid() {
        return this.requestGuid;
    }

    public final String getResponse() {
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
        Object obj = this.orderId;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        String str = this.response;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.statusMessage;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Object obj2 = this.requestGuid;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        String str3 = this.status;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.statusCode;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    @Override // com.paytmbank.networkmodule.model.PBNetworkDataModel
    public PBNetworkDataModel parseResponse(String response, Gson gson) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        if (response == null) {
            return null;
        }
        try {
            if (this.key == null || this.iv == null) {
                return null;
            }
            GsonBuilder gsonBuilder = new GsonBuilder();
            String str = this.key;
            Intrinsics.checkNotNull(str);
            String str2 = this.iv;
            Intrinsics.checkNotNull(str2);
            return (UpdateRecentResponse) gsonBuilder.registerTypeAdapter(String.class, new WalletResponseDeserializer(str, str2, String.class)).create().fromJson(response, UpdateRecentResponse.class);
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public final void setIv(String str) {
        this.iv = str;
    }

    public final void setKey(String str) {
        this.key = str;
    }

    public String toString() {
        return "UpdateRecentResponse(orderId=" + this.orderId + ", response=" + this.response + ", statusMessage=" + this.statusMessage + ", requestGuid=" + this.requestGuid + ", status=" + this.status + ", statusCode=" + this.statusCode + ")";
    }

    public /* synthetic */ UpdateRecentResponse(Object obj, String str, String str2, Object obj2, String str3, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : obj, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : obj2, (i10 & 16) != 0 ? null : str3, (i10 & 32) != 0 ? null : str4);
    }

    public UpdateRecentResponse(Object obj, String str, String str2, Object obj2, String str3, String str4) {
        this.orderId = obj;
        this.response = str;
        this.statusMessage = str2;
        this.requestGuid = obj2;
        this.status = str3;
        this.statusCode = str4;
    }
}
