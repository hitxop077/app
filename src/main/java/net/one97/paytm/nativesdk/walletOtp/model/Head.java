package net.one97.paytm.nativesdk.walletOtp.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/nativesdk/walletOtp/model/Head;", "", "responseTimestamp", "", "requestId", "version", "<init>", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;)V", "getResponseTimestamp", "()Ljava/lang/String;", "getRequestId", "()Ljava/lang/Object;", "getVersion", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Head {
    public static final int $stable = 8;

    @SerializedName("requestId")
    private final Object requestId;

    @SerializedName("responseTimestamp")
    private final String responseTimestamp;

    @SerializedName("version")
    private final String version;

    public Head() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ Head copy$default(Head head, String str, Object obj, String str2, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            str = head.responseTimestamp;
        }
        if ((i10 & 2) != 0) {
            obj = head.requestId;
        }
        if ((i10 & 4) != 0) {
            str2 = head.version;
        }
        return head.copy(str, obj, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getResponseTimestamp() {
        return this.responseTimestamp;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Object getRequestId() {
        return this.requestId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    public final Head copy(String responseTimestamp, Object requestId, String version) {
        return new Head(responseTimestamp, requestId, version);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Head)) {
            return false;
        }
        Head head = (Head) other;
        return Intrinsics.areEqual(this.responseTimestamp, head.responseTimestamp) && Intrinsics.areEqual(this.requestId, head.requestId) && Intrinsics.areEqual(this.version, head.version);
    }

    public final Object getRequestId() {
        return this.requestId;
    }

    public final String getResponseTimestamp() {
        return this.responseTimestamp;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        String str = this.responseTimestamp;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Object obj = this.requestId;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        String str2 = this.version;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "Head(responseTimestamp=" + this.responseTimestamp + ", requestId=" + this.requestId + ", version=" + this.version + ")";
    }

    public Head(String str, Object obj, String str2) {
        this.responseTimestamp = str;
        this.requestId = obj;
        this.version = str2;
    }

    public /* synthetic */ Head(String str, Object obj, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : obj, (i10 & 4) != 0 ? null : str2);
    }
}
