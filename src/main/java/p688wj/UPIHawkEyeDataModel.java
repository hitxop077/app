package p688wj;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: renamed from: wj.VI3TfJlk, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u001c\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0087\b\u0018\u00002\u00020\u0001By\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0006\u0012\u0006\u0010\u000f\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b#\u0010\u001cJ\u0010\u0010$\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b$\u0010\u001cJ\u0012\u0010%\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b'\u0010&J\u0012\u0010(\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b(\u0010&J\u0012\u0010)\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b)\u0010\u001cJ\u0090\u0001\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b,\u0010\u001cJ\u0010\u0010.\u001a\u00020-HÖ\u0001¢\u0006\u0004\b.\u0010/J\u001a\u00103\u001a\u0002022\b\u00101\u001a\u0004\u0018\u000100HÖ\u0003¢\u0006\u0004\b3\u00104R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u00105\u001a\u0004\b6\u0010\u0018R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00107\u001a\u0004\b8\u0010\u001aR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00109\u001a\u0004\b:\u0010\u001cR\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010;\u001a\u0004\b<\u0010\u001eR\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010=\u001a\u0004\b>\u0010 R\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010?\u001a\u0004\b@\u0010\"R\u001a\u0010\u000e\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00109\u001a\u0004\bA\u0010\u001cR\"\u0010\u000f\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u00109\u001a\u0004\bB\u0010\u001c\"\u0004\bC\u0010DR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010E\u001a\u0004\bF\u0010&\"\u0004\bG\u0010HR$\u0010\u0012\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010E\u001a\u0004\bI\u0010&\"\u0004\bJ\u0010HR$\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010E\u001a\u0004\bK\u0010&\"\u0004\bL\u0010HR$\u0010\u0014\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u00109\u001a\u0004\bM\u0010\u001c\"\u0004\bN\u0010D¨\u0006O"}, d2 = {"Lwj/VI3TfJlk;", "Ljava/io/Serializable;", "Lwj/HicDZW;", "eventType", "Lwj/GU39Hcg;", "eventName", "", "eventScreenName", "Lwj/N1vNRFSd;", "eventAction", "Lwj/XbU7b;", "eventDescription", "Lwj/W7Cnq5;", "eventMeta", "eventIdentifier", "eventTime", "", "customValue", "customValue1", "responseTime", "flowName", "<init>", "(Lwj/HicDZW;Lwj/GU39Hcg;Ljava/lang/String;Lwj/N1vNRFSd;Lwj/XbU7b;Lwj/W7Cnq5;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)V", "component1", "()Lwj/HicDZW;", "component2", "()Lwj/GU39Hcg;", "component3", "()Ljava/lang/String;", "component4", "()Lwj/N1vNRFSd;", "component5", "()Lwj/XbU7b;", "component6", "()Lwj/W7Cnq5;", "component7", "component8", "component9", "()Ljava/lang/Long;", "component10", "component11", "component12", "copy", "(Lwj/HicDZW;Lwj/GU39Hcg;Ljava/lang/String;Lwj/N1vNRFSd;Lwj/XbU7b;Lwj/W7Cnq5;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)Lwj/VI3TfJlk;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Lwj/HicDZW;", "getEventType", "Lwj/GU39Hcg;", "getEventName", "Ljava/lang/String;", "getEventScreenName", "Lwj/N1vNRFSd;", "getEventAction", "Lwj/XbU7b;", "getEventDescription", "Lwj/W7Cnq5;", "getEventMeta", "getEventIdentifier", "getEventTime", "setEventTime", "(Ljava/lang/String;)V", "Ljava/lang/Long;", "getCustomValue", "setCustomValue", "(Ljava/lang/Long;)V", "getCustomValue1", "setCustomValue1", "getResponseTime", "setResponseTime", "getFlowName", "setFlowName", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UPIHawkEyeDataModel implements Serializable {
    public static final int $stable = 8;

    @SerializedName("customValue")
    private Long customValue;

    @SerializedName("customValue1")
    private Long customValue1;

    @SerializedName("eventAction")
    private final N1vNRFSd eventAction;

    @SerializedName("eventDescription")
    private final XbU7b eventDescription;

    @SerializedName("eventIdentifier")
    private final String eventIdentifier;

    @SerializedName("eventMeta")
    private final W7Cnq5 eventMeta;

    @SerializedName("eventName")
    private final GU39Hcg eventName;

    @SerializedName("eventScreenName")
    private final String eventScreenName;

    @SerializedName("eventTime")
    private String eventTime;

    @SerializedName("eventType")
    private final HicDZW eventType;

    @SerializedName("flowName")
    private String flowName;

    @SerializedName("responseTime")
    private Long responseTime;

    public UPIHawkEyeDataModel(HicDZW eventType, GU39Hcg eventName, String eventScreenName, N1vNRFSd eventAction, XbU7b eventDescription, W7Cnq5 eventMeta, String eventIdentifier, String eventTime, Long l10, Long l11, Long l12, String str) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventScreenName, "eventScreenName");
        Intrinsics.checkNotNullParameter(eventAction, "eventAction");
        Intrinsics.checkNotNullParameter(eventDescription, "eventDescription");
        Intrinsics.checkNotNullParameter(eventMeta, "eventMeta");
        Intrinsics.checkNotNullParameter(eventIdentifier, "eventIdentifier");
        Intrinsics.checkNotNullParameter(eventTime, "eventTime");
        this.eventType = eventType;
        this.eventName = eventName;
        this.eventScreenName = eventScreenName;
        this.eventAction = eventAction;
        this.eventDescription = eventDescription;
        this.eventMeta = eventMeta;
        this.eventIdentifier = eventIdentifier;
        this.eventTime = eventTime;
        this.customValue = l10;
        this.customValue1 = l11;
        this.responseTime = l12;
        this.flowName = str;
    }

    public static /* synthetic */ UPIHawkEyeDataModel copy$default(UPIHawkEyeDataModel uPIHawkEyeDataModel, HicDZW hicDZW, GU39Hcg gU39Hcg, String str, N1vNRFSd n1vNRFSd, XbU7b xbU7b, W7Cnq5 w7Cnq5, String str2, String str3, Long l10, Long l11, Long l12, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            hicDZW = uPIHawkEyeDataModel.eventType;
        }
        if ((i10 & 2) != 0) {
            gU39Hcg = uPIHawkEyeDataModel.eventName;
        }
        if ((i10 & 4) != 0) {
            str = uPIHawkEyeDataModel.eventScreenName;
        }
        if ((i10 & 8) != 0) {
            n1vNRFSd = uPIHawkEyeDataModel.eventAction;
        }
        if ((i10 & 16) != 0) {
            xbU7b = uPIHawkEyeDataModel.eventDescription;
        }
        if ((i10 & 32) != 0) {
            w7Cnq5 = uPIHawkEyeDataModel.eventMeta;
        }
        if ((i10 & 64) != 0) {
            str2 = uPIHawkEyeDataModel.eventIdentifier;
        }
        if ((i10 & 128) != 0) {
            str3 = uPIHawkEyeDataModel.eventTime;
        }
        if ((i10 & 256) != 0) {
            l10 = uPIHawkEyeDataModel.customValue;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            l11 = uPIHawkEyeDataModel.customValue1;
        }
        if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            l12 = uPIHawkEyeDataModel.responseTime;
        }
        if ((i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
            str4 = uPIHawkEyeDataModel.flowName;
        }
        Long l13 = l12;
        String str5 = str4;
        Long l14 = l10;
        Long l15 = l11;
        String str6 = str2;
        String str7 = str3;
        XbU7b xbU7b2 = xbU7b;
        W7Cnq5 w7Cnq6 = w7Cnq5;
        return uPIHawkEyeDataModel.copy(hicDZW, gU39Hcg, str, n1vNRFSd, xbU7b2, w7Cnq6, str6, str7, l14, l15, l13, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final HicDZW getEventType() {
        return this.eventType;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Long getCustomValue1() {
        return this.customValue1;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Long getResponseTime() {
        return this.responseTime;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getFlowName() {
        return this.flowName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GU39Hcg getEventName() {
        return this.eventName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEventScreenName() {
        return this.eventScreenName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final N1vNRFSd getEventAction() {
        return this.eventAction;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final XbU7b getEventDescription() {
        return this.eventDescription;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final W7Cnq5 getEventMeta() {
        return this.eventMeta;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getEventIdentifier() {
        return this.eventIdentifier;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getEventTime() {
        return this.eventTime;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Long getCustomValue() {
        return this.customValue;
    }

    public final UPIHawkEyeDataModel copy(HicDZW eventType, GU39Hcg eventName, String eventScreenName, N1vNRFSd eventAction, XbU7b eventDescription, W7Cnq5 eventMeta, String eventIdentifier, String eventTime, Long customValue, Long customValue1, Long responseTime, String flowName) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventScreenName, "eventScreenName");
        Intrinsics.checkNotNullParameter(eventAction, "eventAction");
        Intrinsics.checkNotNullParameter(eventDescription, "eventDescription");
        Intrinsics.checkNotNullParameter(eventMeta, "eventMeta");
        Intrinsics.checkNotNullParameter(eventIdentifier, "eventIdentifier");
        Intrinsics.checkNotNullParameter(eventTime, "eventTime");
        return new UPIHawkEyeDataModel(eventType, eventName, eventScreenName, eventAction, eventDescription, eventMeta, eventIdentifier, eventTime, customValue, customValue1, responseTime, flowName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UPIHawkEyeDataModel)) {
            return false;
        }
        UPIHawkEyeDataModel uPIHawkEyeDataModel = (UPIHawkEyeDataModel) other;
        return this.eventType == uPIHawkEyeDataModel.eventType && this.eventName == uPIHawkEyeDataModel.eventName && Intrinsics.areEqual(this.eventScreenName, uPIHawkEyeDataModel.eventScreenName) && this.eventAction == uPIHawkEyeDataModel.eventAction && Intrinsics.areEqual(this.eventDescription, uPIHawkEyeDataModel.eventDescription) && Intrinsics.areEqual(this.eventMeta, uPIHawkEyeDataModel.eventMeta) && Intrinsics.areEqual(this.eventIdentifier, uPIHawkEyeDataModel.eventIdentifier) && Intrinsics.areEqual(this.eventTime, uPIHawkEyeDataModel.eventTime) && Intrinsics.areEqual(this.customValue, uPIHawkEyeDataModel.customValue) && Intrinsics.areEqual(this.customValue1, uPIHawkEyeDataModel.customValue1) && Intrinsics.areEqual(this.responseTime, uPIHawkEyeDataModel.responseTime) && Intrinsics.areEqual(this.flowName, uPIHawkEyeDataModel.flowName);
    }

    public final Long getCustomValue() {
        return this.customValue;
    }

    public final Long getCustomValue1() {
        return this.customValue1;
    }

    public final N1vNRFSd getEventAction() {
        return this.eventAction;
    }

    public final XbU7b getEventDescription() {
        return this.eventDescription;
    }

    public final String getEventIdentifier() {
        return this.eventIdentifier;
    }

    public final W7Cnq5 getEventMeta() {
        return this.eventMeta;
    }

    public final GU39Hcg getEventName() {
        return this.eventName;
    }

    public final String getEventScreenName() {
        return this.eventScreenName;
    }

    public final String getEventTime() {
        return this.eventTime;
    }

    public final HicDZW getEventType() {
        return this.eventType;
    }

    public final String getFlowName() {
        return this.flowName;
    }

    public final Long getResponseTime() {
        return this.responseTime;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((this.eventType.hashCode() * 31) + this.eventName.hashCode()) * 31) + this.eventScreenName.hashCode()) * 31) + this.eventAction.hashCode()) * 31) + this.eventDescription.hashCode()) * 31) + this.eventMeta.hashCode()) * 31) + this.eventIdentifier.hashCode()) * 31) + this.eventTime.hashCode()) * 31;
        Long l10 = this.customValue;
        int iHashCode2 = (iHashCode + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.customValue1;
        int iHashCode3 = (iHashCode2 + (l11 == null ? 0 : l11.hashCode())) * 31;
        Long l12 = this.responseTime;
        int iHashCode4 = (iHashCode3 + (l12 == null ? 0 : l12.hashCode())) * 31;
        String str = this.flowName;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    public final void setCustomValue(Long l10) {
        this.customValue = l10;
    }

    public final void setCustomValue1(Long l10) {
        this.customValue1 = l10;
    }

    public final void setEventTime(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.eventTime = str;
    }

    public final void setFlowName(String str) {
        this.flowName = str;
    }

    public final void setResponseTime(Long l10) {
        this.responseTime = l10;
    }

    public String toString() {
        return "UPIHawkEyeDataModel(eventType=" + this.eventType + ", eventName=" + this.eventName + ", eventScreenName=" + this.eventScreenName + ", eventAction=" + this.eventAction + ", eventDescription=" + this.eventDescription + ", eventMeta=" + this.eventMeta + ", eventIdentifier=" + this.eventIdentifier + ", eventTime=" + this.eventTime + ", customValue=" + this.customValue + ", customValue1=" + this.customValue1 + ", responseTime=" + this.responseTime + ", flowName=" + this.flowName + ")";
    }

    public /* synthetic */ UPIHawkEyeDataModel(HicDZW hicDZW, GU39Hcg gU39Hcg, String str, N1vNRFSd n1vNRFSd, XbU7b xbU7b, W7Cnq5 w7Cnq5, String str2, String str3, Long l10, Long l11, Long l12, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(hicDZW, gU39Hcg, str, n1vNRFSd, xbU7b, w7Cnq5, (i10 & 64) != 0 ? "mt_app_events" : str2, str3, (i10 & 256) != 0 ? null : l10, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : l11, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : l12, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str4);
    }
}
