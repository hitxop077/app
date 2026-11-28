package com.travel.train.model.irctc.request;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0013\u001a\u00020\u0003H\u0016J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/travel/train/model/irctc/request/CJRTrainIrctcChangeUserIdApiRequest;", "", "wsUserLogin", "", "orderId", "client", "version", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getWsUserLogin", "()Ljava/lang/String;", "setWsUserLogin", "(Ljava/lang/String;)V", "getOrderId", "setOrderId", "getClient", "setClient", "getVersion", "setVersion", "toString", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "train_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CJRTrainIrctcChangeUserIdApiRequest {

    @SerializedName("client")
    private String client;

    @SerializedName("order_id")
    private String orderId;

    @SerializedName("version")
    private String version;

    @SerializedName("wsUserLogin")
    private String wsUserLogin;

    public CJRTrainIrctcChangeUserIdApiRequest() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ CJRTrainIrctcChangeUserIdApiRequest copy$default(CJRTrainIrctcChangeUserIdApiRequest cJRTrainIrctcChangeUserIdApiRequest, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cJRTrainIrctcChangeUserIdApiRequest.wsUserLogin;
        }
        if ((i10 & 2) != 0) {
            str2 = cJRTrainIrctcChangeUserIdApiRequest.orderId;
        }
        if ((i10 & 4) != 0) {
            str3 = cJRTrainIrctcChangeUserIdApiRequest.client;
        }
        if ((i10 & 8) != 0) {
            str4 = cJRTrainIrctcChangeUserIdApiRequest.version;
        }
        return cJRTrainIrctcChangeUserIdApiRequest.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getWsUserLogin() {
        return this.wsUserLogin;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getClient() {
        return this.client;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    public final CJRTrainIrctcChangeUserIdApiRequest copy(String wsUserLogin, String orderId, String client, String version) {
        return new CJRTrainIrctcChangeUserIdApiRequest(wsUserLogin, orderId, client, version);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CJRTrainIrctcChangeUserIdApiRequest)) {
            return false;
        }
        CJRTrainIrctcChangeUserIdApiRequest cJRTrainIrctcChangeUserIdApiRequest = (CJRTrainIrctcChangeUserIdApiRequest) other;
        return Intrinsics.areEqual(this.wsUserLogin, cJRTrainIrctcChangeUserIdApiRequest.wsUserLogin) && Intrinsics.areEqual(this.orderId, cJRTrainIrctcChangeUserIdApiRequest.orderId) && Intrinsics.areEqual(this.client, cJRTrainIrctcChangeUserIdApiRequest.client) && Intrinsics.areEqual(this.version, cJRTrainIrctcChangeUserIdApiRequest.version);
    }

    public final String getClient() {
        return this.client;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final String getVersion() {
        return this.version;
    }

    public final String getWsUserLogin() {
        return this.wsUserLogin;
    }

    public int hashCode() {
        String str = this.wsUserLogin;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.orderId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.client;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.version;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final void setClient(String str) {
        this.client = str;
    }

    public final void setOrderId(String str) {
        this.orderId = str;
    }

    public final void setVersion(String str) {
        this.version = str;
    }

    public final void setWsUserLogin(String str) {
        this.wsUserLogin = str;
    }

    public String toString() {
        String json = new Gson().toJson(this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public CJRTrainIrctcChangeUserIdApiRequest(String str, String str2, String str3, String str4) {
        this.wsUserLogin = str;
        this.orderId = str2;
        this.client = str3;
        this.version = str4;
    }

    public /* synthetic */ CJRTrainIrctcChangeUserIdApiRequest(String str, String str2, String str3, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4);
    }
}
