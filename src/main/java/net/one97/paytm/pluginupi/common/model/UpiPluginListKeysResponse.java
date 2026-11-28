package net.one97.paytm.pluginupi.common.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: net.one97.paytm.pluginupi.common.model.AXWzg4r, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ@\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001f\u0010\u000bR$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b \u0010\u000b\"\u0004\b!\u0010\u001eR$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\"\u001a\u0004\b#\u0010\u000f\"\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lnet/one97/paytm/pluginupi/common/model/AXWzg4r;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "status", "respMessage", "respCode", "Lnet/one97/paytm/pluginupi/common/model/RFQ3AA8;", "respDetails", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/pluginupi/common/model/RFQ3AA8;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Lnet/one97/paytm/pluginupi/common/model/RFQ3AA8;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/pluginupi/common/model/RFQ3AA8;)Lnet/one97/paytm/pluginupi/common/model/AXWzg4r;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getStatus", "setStatus", "(Ljava/lang/String;)V", "getRespMessage", "getRespCode", "setRespCode", "Lnet/one97/paytm/pluginupi/common/model/RFQ3AA8;", "getRespDetails", "setRespDetails", "(Lnet/one97/paytm/pluginupi/common/model/RFQ3AA8;)V", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpiPluginListKeysResponse extends SFMiYa {
    public static final int $stable = 8;

    @SerializedName("respCode")
    private String respCode;

    @SerializedName("respDetails")
    private ListKeyServiceData respDetails;

    @SerializedName("respMessage")
    private final String respMessage;

    @SerializedName("status")
    private String status;

    public UpiPluginListKeysResponse() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ UpiPluginListKeysResponse copy$default(UpiPluginListKeysResponse upiPluginListKeysResponse, String str, String str2, String str3, ListKeyServiceData listKeyServiceData, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = upiPluginListKeysResponse.status;
        }
        if ((i10 & 2) != 0) {
            str2 = upiPluginListKeysResponse.respMessage;
        }
        if ((i10 & 4) != 0) {
            str3 = upiPluginListKeysResponse.respCode;
        }
        if ((i10 & 8) != 0) {
            listKeyServiceData = upiPluginListKeysResponse.respDetails;
        }
        return upiPluginListKeysResponse.copy(str, str2, str3, listKeyServiceData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRespMessage() {
        return this.respMessage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRespCode() {
        return this.respCode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ListKeyServiceData getRespDetails() {
        return this.respDetails;
    }

    public final UpiPluginListKeysResponse copy(String status, String respMessage, String respCode, ListKeyServiceData respDetails) {
        return new UpiPluginListKeysResponse(status, respMessage, respCode, respDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpiPluginListKeysResponse)) {
            return false;
        }
        UpiPluginListKeysResponse upiPluginListKeysResponse = (UpiPluginListKeysResponse) other;
        return Intrinsics.areEqual(this.status, upiPluginListKeysResponse.status) && Intrinsics.areEqual(this.respMessage, upiPluginListKeysResponse.respMessage) && Intrinsics.areEqual(this.respCode, upiPluginListKeysResponse.respCode) && Intrinsics.areEqual(this.respDetails, upiPluginListKeysResponse.respDetails);
    }

    public final String getRespCode() {
        return this.respCode;
    }

    public final ListKeyServiceData getRespDetails() {
        return this.respDetails;
    }

    public final String getRespMessage() {
        return this.respMessage;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        String str = this.status;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.respMessage;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.respCode;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ListKeyServiceData listKeyServiceData = this.respDetails;
        return iHashCode3 + (listKeyServiceData != null ? listKeyServiceData.hashCode() : 0);
    }

    public final void setRespCode(String str) {
        this.respCode = str;
    }

    public final void setRespDetails(ListKeyServiceData listKeyServiceData) {
        this.respDetails = listKeyServiceData;
    }

    public final void setStatus(String str) {
        this.status = str;
    }

    public String toString() {
        return "UpiPluginListKeysResponse(status=" + this.status + ", respMessage=" + this.respMessage + ", respCode=" + this.respCode + ", respDetails=" + this.respDetails + ")";
    }

    public /* synthetic */ UpiPluginListKeysResponse(String str, String str2, String str3, ListKeyServiceData listKeyServiceData, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "" : str3, (i10 & 8) != 0 ? null : listKeyServiceData);
    }

    public UpiPluginListKeysResponse(String str, String str2, String str3, ListKeyServiceData listKeyServiceData) {
        this.status = str;
        this.respMessage = str2;
        this.respCode = str3;
        this.respDetails = listKeyServiceData;
    }
}
