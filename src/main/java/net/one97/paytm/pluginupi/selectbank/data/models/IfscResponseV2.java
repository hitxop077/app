package net.one97.paytm.pluginupi.selectbank.data.models;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.model.SFMiYa;

/* JADX INFO: renamed from: net.one97.paytm.pluginupi.selectbank.data.models.RFQ3AA8, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJX\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000fJ\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b#\u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b$\u0010\u000fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b%\u0010\u000fR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010!\u001a\u0004\b&\u0010\u000f¨\u0006'"}, d2 = {"Lnet/one97/paytm/pluginupi/selectbank/data/models/RFQ3AA8;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "Lnet/one97/paytm/pluginupi/selectbank/data/models/N1vNRFSd;", "result", "", "status", "statusCode", "statusMessage", "timestamp", "traceId", "<init>", "(Lnet/one97/paytm/pluginupi/selectbank/data/models/N1vNRFSd;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Lnet/one97/paytm/pluginupi/selectbank/data/models/N1vNRFSd;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "copy", "(Lnet/one97/paytm/pluginupi/selectbank/data/models/N1vNRFSd;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lnet/one97/paytm/pluginupi/selectbank/data/models/RFQ3AA8;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Lnet/one97/paytm/pluginupi/selectbank/data/models/N1vNRFSd;", "getResult", "Ljava/lang/String;", "getStatus", "getStatusCode", "getStatusMessage", "getTimestamp", "getTraceId", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class IfscResponseV2 extends SFMiYa {
    public static final int $stable = 0;

    @SerializedName("result")
    private final IfscResultV2 result;

    @SerializedName("status")
    private final String status;

    @SerializedName("statusCode")
    private final String statusCode;

    @SerializedName("statusMessage")
    private final String statusMessage;

    @SerializedName("timestamp")
    private final String timestamp;

    @SerializedName("traceId")
    private final String traceId;

    public IfscResponseV2() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ IfscResponseV2 copy$default(IfscResponseV2 ifscResponseV2, IfscResultV2 ifscResultV2, String str, String str2, String str3, String str4, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            ifscResultV2 = ifscResponseV2.result;
        }
        if ((i10 & 2) != 0) {
            str = ifscResponseV2.status;
        }
        if ((i10 & 4) != 0) {
            str2 = ifscResponseV2.statusCode;
        }
        if ((i10 & 8) != 0) {
            str3 = ifscResponseV2.statusMessage;
        }
        if ((i10 & 16) != 0) {
            str4 = ifscResponseV2.timestamp;
        }
        if ((i10 & 32) != 0) {
            str5 = ifscResponseV2.traceId;
        }
        String str6 = str4;
        String str7 = str5;
        return ifscResponseV2.copy(ifscResultV2, str, str2, str3, str6, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final IfscResultV2 getResult() {
        return this.result;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStatusCode() {
        return this.statusCode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStatusMessage() {
        return this.statusMessage;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTraceId() {
        return this.traceId;
    }

    public final IfscResponseV2 copy(IfscResultV2 result, String status, String statusCode, String statusMessage, String timestamp, String traceId) {
        return new IfscResponseV2(result, status, statusCode, statusMessage, timestamp, traceId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IfscResponseV2)) {
            return false;
        }
        IfscResponseV2 ifscResponseV2 = (IfscResponseV2) other;
        return Intrinsics.areEqual(this.result, ifscResponseV2.result) && Intrinsics.areEqual(this.status, ifscResponseV2.status) && Intrinsics.areEqual(this.statusCode, ifscResponseV2.statusCode) && Intrinsics.areEqual(this.statusMessage, ifscResponseV2.statusMessage) && Intrinsics.areEqual(this.timestamp, ifscResponseV2.timestamp) && Intrinsics.areEqual(this.traceId, ifscResponseV2.traceId);
    }

    public final IfscResultV2 getResult() {
        return this.result;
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

    public final String getTimestamp() {
        return this.timestamp;
    }

    public final String getTraceId() {
        return this.traceId;
    }

    public int hashCode() {
        IfscResultV2 ifscResultV2 = this.result;
        int iHashCode = (ifscResultV2 == null ? 0 : ifscResultV2.hashCode()) * 31;
        String str = this.status;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.statusCode;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.statusMessage;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.timestamp;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.traceId;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        return "IfscResponseV2(result=" + this.result + ", status=" + this.status + ", statusCode=" + this.statusCode + ", statusMessage=" + this.statusMessage + ", timestamp=" + this.timestamp + ", traceId=" + this.traceId + ")";
    }

    public /* synthetic */ IfscResponseV2(IfscResultV2 ifscResultV2, String str, String str2, String str3, String str4, String str5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : ifscResultV2, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? null : str5);
    }

    public IfscResponseV2(IfscResultV2 ifscResultV2, String str, String str2, String str3, String str4, String str5) {
        this.result = ifscResultV2;
        this.status = str;
        this.statusCode = str2;
        this.statusMessage = str3;
        this.timestamp = str4;
        this.traceId = str5;
    }
}
