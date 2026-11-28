package net.one97.paytm.scanner.models.singleapi;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00180\u001eJ\u0016\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u0018J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\rR:\u0010\u0016\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00180\u0017j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0018`\u00198\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006/"}, d2 = {"Lnet/one97/paytm/scanner/models/singleapi/HeadV2;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "mid", "", "version", "responseTimestamp", "requestId", "clientId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMid", "()Ljava/lang/String;", "setMid", "(Ljava/lang/String;)V", "getVersion", "setVersion", "getResponseTimestamp", "setResponseTimestamp", "getRequestId", "setRequestId", "getClientId", "setClientId", "additionalProperties", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "getAdditionalProperties", "()Ljava/util/HashMap;", "setAdditionalProperties", "(Ljava/util/HashMap;)V", "", "setAdditionalProperty", "", "name", "value", "component1", "component2", "component3", "component4", "component5", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class HeadV2 implements IJRDataModel {

    @SerializedName("additionalProperties")
    private HashMap<String, Object> additionalProperties;

    @SerializedName("clientId")
    private String clientId;

    @SerializedName("mid")
    private String mid;

    @SerializedName("requestId")
    private String requestId;

    @SerializedName("responseTimestamp")
    private String responseTimestamp;

    @SerializedName("version")
    private String version;

    public HeadV2() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ HeadV2 copy$default(HeadV2 headV2, String str, String str2, String str3, String str4, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = headV2.mid;
        }
        if ((i10 & 2) != 0) {
            str2 = headV2.version;
        }
        if ((i10 & 4) != 0) {
            str3 = headV2.responseTimestamp;
        }
        if ((i10 & 8) != 0) {
            str4 = headV2.requestId;
        }
        if ((i10 & 16) != 0) {
            str5 = headV2.clientId;
        }
        String str6 = str5;
        String str7 = str3;
        return headV2.copy(str, str2, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMid() {
        return this.mid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getResponseTimestamp() {
        return this.responseTimestamp;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    public final HeadV2 copy(String mid, String version, String responseTimestamp, String requestId, String clientId) {
        return new HeadV2(mid, version, responseTimestamp, requestId, clientId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HeadV2)) {
            return false;
        }
        HeadV2 headV2 = (HeadV2) other;
        return Intrinsics.areEqual(this.mid, headV2.mid) && Intrinsics.areEqual(this.version, headV2.version) && Intrinsics.areEqual(this.responseTimestamp, headV2.responseTimestamp) && Intrinsics.areEqual(this.requestId, headV2.requestId) && Intrinsics.areEqual(this.clientId, headV2.clientId);
    }

    public final HashMap<String, Object> getAdditionalProperties() {
        return this.additionalProperties;
    }

    public final String getClientId() {
        return this.clientId;
    }

    public final String getMid() {
        return this.mid;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final String getResponseTimestamp() {
        return this.responseTimestamp;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        String str = this.mid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.version;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.responseTimestamp;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.requestId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.clientId;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final void setAdditionalProperties(HashMap<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.additionalProperties = map;
    }

    public final void setAdditionalProperty(String name, Object value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        this.additionalProperties.put(name, value);
    }

    public final void setClientId(String str) {
        this.clientId = str;
    }

    public final void setMid(String str) {
        this.mid = str;
    }

    public final void setRequestId(String str) {
        this.requestId = str;
    }

    public final void setResponseTimestamp(String str) {
        this.responseTimestamp = str;
    }

    public final void setVersion(String str) {
        this.version = str;
    }

    public String toString() {
        return "HeadV2(mid=" + this.mid + ", version=" + this.version + ", responseTimestamp=" + this.responseTimestamp + ", requestId=" + this.requestId + ", clientId=" + this.clientId + ")";
    }

    public HeadV2(String str, String str2, String str3, String str4, String str5) {
        this.mid = str;
        this.version = str2;
        this.responseTimestamp = str3;
        this.requestId = str4;
        this.clientId = str5;
        this.additionalProperties = new HashMap<>();
    }

    /* JADX INFO: renamed from: getAdditionalProperties, reason: collision with other method in class */
    public final Map<String, Object> m1992getAdditionalProperties() {
        return this.additionalProperties;
    }

    public /* synthetic */ HeadV2(String str, String str2, String str3, String str4, String str5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5);
    }
}
