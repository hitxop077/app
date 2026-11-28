package p475pg;

import D7.AAnYcst;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: pg.H8UuVVi, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000fJ\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000fJ\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u000fJ\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u000fJn\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u000fJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u000fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b'\u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b(\u0010\u000fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b)\u0010\u000fR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b*\u0010\u000fR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010#\u001a\u0004\b+\u0010\u000fR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010#\u001a\u0004\b,\u0010\u000f¨\u0006-"}, d2 = {"Lpg/H8UuVVi;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "traceHelperMethodName", "LD7/AAnYcst;", "hawkeyeTrace", "groupName", "sessionId", "flowName", "traceName", "attributeKeys", "attributeValues", "<init>", "(Ljava/lang/String;LD7/AAnYcst;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()LD7/AAnYcst;", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;LD7/AAnYcst;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lpg/H8UuVVi;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTraceHelperMethodName", "LD7/AAnYcst;", "getHawkeyeTrace", "getGroupName", "getSessionId", "getFlowName", "getTraceName", "getAttributeKeys", "getAttributeValues", "oauth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PaytmTraceHelperBridgeParams extends IJRPaytmDataModel {
    public static final int $stable = AAnYcst.$stable;

    @SerializedName("attributeKeys")
    private final String attributeKeys;

    @SerializedName("attributeValues")
    private final String attributeValues;

    @SerializedName("flowName")
    private final String flowName;

    @SerializedName("groupName")
    private final String groupName;

    @SerializedName("hawkeyeTrace")
    private final AAnYcst hawkeyeTrace;

    @SerializedName("sessionId")
    private final String sessionId;

    @SerializedName("traceHelperMethodName")
    private final String traceHelperMethodName;

    @SerializedName("traceName")
    private final String traceName;

    public /* synthetic */ PaytmTraceHelperBridgeParams(String str, AAnYcst aAnYcst, String str2, String str3, String str4, String str5, String str6, String str7, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? null : aAnYcst, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? null : str5, (i10 & 64) != 0 ? "" : str6, (i10 & 128) != 0 ? "" : str7);
    }

    public static /* synthetic */ PaytmTraceHelperBridgeParams copy$default(PaytmTraceHelperBridgeParams paytmTraceHelperBridgeParams, String str, AAnYcst aAnYcst, String str2, String str3, String str4, String str5, String str6, String str7, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = paytmTraceHelperBridgeParams.traceHelperMethodName;
        }
        if ((i10 & 2) != 0) {
            aAnYcst = paytmTraceHelperBridgeParams.hawkeyeTrace;
        }
        if ((i10 & 4) != 0) {
            str2 = paytmTraceHelperBridgeParams.groupName;
        }
        if ((i10 & 8) != 0) {
            str3 = paytmTraceHelperBridgeParams.sessionId;
        }
        if ((i10 & 16) != 0) {
            str4 = paytmTraceHelperBridgeParams.flowName;
        }
        if ((i10 & 32) != 0) {
            str5 = paytmTraceHelperBridgeParams.traceName;
        }
        if ((i10 & 64) != 0) {
            str6 = paytmTraceHelperBridgeParams.attributeKeys;
        }
        if ((i10 & 128) != 0) {
            str7 = paytmTraceHelperBridgeParams.attributeValues;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str4;
        String str11 = str5;
        return paytmTraceHelperBridgeParams.copy(str, aAnYcst, str2, str3, str10, str11, str8, str9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTraceHelperMethodName() {
        return this.traceHelperMethodName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AAnYcst getHawkeyeTrace() {
        return this.hawkeyeTrace;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getGroupName() {
        return this.groupName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFlowName() {
        return this.flowName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTraceName() {
        return this.traceName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAttributeKeys() {
        return this.attributeKeys;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getAttributeValues() {
        return this.attributeValues;
    }

    public final PaytmTraceHelperBridgeParams copy(String traceHelperMethodName, AAnYcst hawkeyeTrace, String groupName, String sessionId, String flowName, String traceName, String attributeKeys, String attributeValues) {
        Intrinsics.checkNotNullParameter(traceHelperMethodName, "traceHelperMethodName");
        return new PaytmTraceHelperBridgeParams(traceHelperMethodName, hawkeyeTrace, groupName, sessionId, flowName, traceName, attributeKeys, attributeValues);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaytmTraceHelperBridgeParams)) {
            return false;
        }
        PaytmTraceHelperBridgeParams paytmTraceHelperBridgeParams = (PaytmTraceHelperBridgeParams) other;
        return Intrinsics.areEqual(this.traceHelperMethodName, paytmTraceHelperBridgeParams.traceHelperMethodName) && Intrinsics.areEqual(this.hawkeyeTrace, paytmTraceHelperBridgeParams.hawkeyeTrace) && Intrinsics.areEqual(this.groupName, paytmTraceHelperBridgeParams.groupName) && Intrinsics.areEqual(this.sessionId, paytmTraceHelperBridgeParams.sessionId) && Intrinsics.areEqual(this.flowName, paytmTraceHelperBridgeParams.flowName) && Intrinsics.areEqual(this.traceName, paytmTraceHelperBridgeParams.traceName) && Intrinsics.areEqual(this.attributeKeys, paytmTraceHelperBridgeParams.attributeKeys) && Intrinsics.areEqual(this.attributeValues, paytmTraceHelperBridgeParams.attributeValues);
    }

    public final String getAttributeKeys() {
        return this.attributeKeys;
    }

    public final String getAttributeValues() {
        return this.attributeValues;
    }

    public final String getFlowName() {
        return this.flowName;
    }

    public final String getGroupName() {
        return this.groupName;
    }

    public final AAnYcst getHawkeyeTrace() {
        return this.hawkeyeTrace;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final String getTraceHelperMethodName() {
        return this.traceHelperMethodName;
    }

    public final String getTraceName() {
        return this.traceName;
    }

    public int hashCode() {
        int iHashCode = this.traceHelperMethodName.hashCode() * 31;
        AAnYcst aAnYcst = this.hawkeyeTrace;
        int iHashCode2 = (iHashCode + (aAnYcst == null ? 0 : aAnYcst.hashCode())) * 31;
        String str = this.groupName;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.sessionId;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.flowName;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.traceName;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.attributeKeys;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.attributeValues;
        return iHashCode7 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return "PaytmTraceHelperBridgeParams(traceHelperMethodName=" + this.traceHelperMethodName + ", hawkeyeTrace=" + this.hawkeyeTrace + ", groupName=" + this.groupName + ", sessionId=" + this.sessionId + ", flowName=" + this.flowName + ", traceName=" + this.traceName + ", attributeKeys=" + this.attributeKeys + ", attributeValues=" + this.attributeValues + ")";
    }

    public PaytmTraceHelperBridgeParams(String traceHelperMethodName, AAnYcst aAnYcst, String str, String str2, String str3, String str4, String str5, String str6) {
        Intrinsics.checkNotNullParameter(traceHelperMethodName, "traceHelperMethodName");
        this.traceHelperMethodName = traceHelperMethodName;
        this.hawkeyeTrace = aAnYcst;
        this.groupName = str;
        this.sessionId = str2;
        this.flowName = str3;
        this.traceName = str4;
        this.attributeKeys = str5;
        this.attributeValues = str6;
    }
}
