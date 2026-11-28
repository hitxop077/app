package Kg;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Kg.XbU7b, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0012J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0012J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0012Jd\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0017J\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020\u00042\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b\u0005\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b(\u0010\u0014R$\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010&\u001a\u0004\b)\u0010\u0012\"\u0004\b*\u0010+R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010,\u001a\u0004\b-\u0010\u0017R$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010&\u001a\u0004\b.\u0010\u0012\"\u0004\b/\u0010+R$\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010&\u001a\u0004\b0\u0010\u0012\"\u0004\b1\u0010+¨\u00062"}, d2 = {"LKg/XbU7b;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "LKg/MY3jR;", "apiInputParams", "", "isAvailable", "LKg/GU39Hcg;", "timelineResponse", "showCollapsed", "", "message", "refreshTimeline", "refreshDetail", "<init>", "(LKg/MY3jR;Ljava/lang/Boolean;LKg/GU39Hcg;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "component1", "()LKg/MY3jR;", "component2", "()Ljava/lang/Boolean;", "component3", "()LKg/GU39Hcg;", "component4", "component5", "()Ljava/lang/String;", "component6", "component7", "copy", "(LKg/MY3jR;Ljava/lang/Boolean;LKg/GU39Hcg;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)LKg/XbU7b;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "LKg/MY3jR;", "getApiInputParams", "Ljava/lang/Boolean;", "LKg/GU39Hcg;", "getTimelineResponse", "getShowCollapsed", "setShowCollapsed", "(Ljava/lang/Boolean;)V", "Ljava/lang/String;", "getMessage", "getRefreshTimeline", "setRefreshTimeline", "getRefreshDetail", "setRefreshDetail", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Timeline extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("apiInputParams")
    private final ApiInputParams apiInputParams;

    @SerializedName("isAvailable")
    private final Boolean isAvailable;

    @SerializedName("message")
    private final String message;

    @SerializedName("refreshDetail")
    private Boolean refreshDetail;

    @SerializedName("refreshTimeline")
    private Boolean refreshTimeline;

    @SerializedName("showCollapsed")
    private Boolean showCollapsed;

    @SerializedName("response")
    private final TimelineResponse timelineResponse;

    public /* synthetic */ Timeline(ApiInputParams apiInputParams, Boolean bool, TimelineResponse timelineResponse, Boolean bool2, String str, Boolean bool3, Boolean bool4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new ApiInputParams(null, null, 3, null) : apiInputParams, (i10 & 2) != 0 ? Boolean.FALSE : bool, (i10 & 4) != 0 ? new TimelineResponse(null, null, null, null, null, null, null, null, null, null, null, 2047, null) : timelineResponse, (i10 & 8) != 0 ? Boolean.TRUE : bool2, str, (i10 & 32) != 0 ? Boolean.FALSE : bool3, (i10 & 64) != 0 ? Boolean.FALSE : bool4);
    }

    public static /* synthetic */ Timeline copy$default(Timeline timeline, ApiInputParams apiInputParams, Boolean bool, TimelineResponse timelineResponse, Boolean bool2, String str, Boolean bool3, Boolean bool4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            apiInputParams = timeline.apiInputParams;
        }
        if ((i10 & 2) != 0) {
            bool = timeline.isAvailable;
        }
        if ((i10 & 4) != 0) {
            timelineResponse = timeline.timelineResponse;
        }
        if ((i10 & 8) != 0) {
            bool2 = timeline.showCollapsed;
        }
        if ((i10 & 16) != 0) {
            str = timeline.message;
        }
        if ((i10 & 32) != 0) {
            bool3 = timeline.refreshTimeline;
        }
        if ((i10 & 64) != 0) {
            bool4 = timeline.refreshDetail;
        }
        Boolean bool5 = bool3;
        Boolean bool6 = bool4;
        String str2 = str;
        TimelineResponse timelineResponse2 = timelineResponse;
        return timeline.copy(apiInputParams, bool, timelineResponse2, bool2, str2, bool5, bool6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ApiInputParams getApiInputParams() {
        return this.apiInputParams;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getIsAvailable() {
        return this.isAvailable;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TimelineResponse getTimelineResponse() {
        return this.timelineResponse;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getShowCollapsed() {
        return this.showCollapsed;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getRefreshTimeline() {
        return this.refreshTimeline;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getRefreshDetail() {
        return this.refreshDetail;
    }

    public final Timeline copy(ApiInputParams apiInputParams, Boolean isAvailable, TimelineResponse timelineResponse, Boolean showCollapsed, String message, Boolean refreshTimeline, Boolean refreshDetail) {
        return new Timeline(apiInputParams, isAvailable, timelineResponse, showCollapsed, message, refreshTimeline, refreshDetail);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Timeline)) {
            return false;
        }
        Timeline timeline = (Timeline) other;
        return Intrinsics.areEqual(this.apiInputParams, timeline.apiInputParams) && Intrinsics.areEqual(this.isAvailable, timeline.isAvailable) && Intrinsics.areEqual(this.timelineResponse, timeline.timelineResponse) && Intrinsics.areEqual(this.showCollapsed, timeline.showCollapsed) && Intrinsics.areEqual(this.message, timeline.message) && Intrinsics.areEqual(this.refreshTimeline, timeline.refreshTimeline) && Intrinsics.areEqual(this.refreshDetail, timeline.refreshDetail);
    }

    public final ApiInputParams getApiInputParams() {
        return this.apiInputParams;
    }

    public final String getMessage() {
        return this.message;
    }

    public final Boolean getRefreshDetail() {
        return this.refreshDetail;
    }

    public final Boolean getRefreshTimeline() {
        return this.refreshTimeline;
    }

    public final Boolean getShowCollapsed() {
        return this.showCollapsed;
    }

    public final TimelineResponse getTimelineResponse() {
        return this.timelineResponse;
    }

    public int hashCode() {
        ApiInputParams apiInputParams = this.apiInputParams;
        int iHashCode = (apiInputParams == null ? 0 : apiInputParams.hashCode()) * 31;
        Boolean bool = this.isAvailable;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        TimelineResponse timelineResponse = this.timelineResponse;
        int iHashCode3 = (iHashCode2 + (timelineResponse == null ? 0 : timelineResponse.hashCode())) * 31;
        Boolean bool2 = this.showCollapsed;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str = this.message;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool3 = this.refreshTimeline;
        int iHashCode6 = (iHashCode5 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.refreshDetail;
        return iHashCode6 + (bool4 != null ? bool4.hashCode() : 0);
    }

    public final Boolean isAvailable() {
        return this.isAvailable;
    }

    public final void setRefreshDetail(Boolean bool) {
        this.refreshDetail = bool;
    }

    public final void setRefreshTimeline(Boolean bool) {
        this.refreshTimeline = bool;
    }

    public final void setShowCollapsed(Boolean bool) {
        this.showCollapsed = bool;
    }

    public String toString() {
        return "Timeline(apiInputParams=" + this.apiInputParams + ", isAvailable=" + this.isAvailable + ", timelineResponse=" + this.timelineResponse + ", showCollapsed=" + this.showCollapsed + ", message=" + this.message + ", refreshTimeline=" + this.refreshTimeline + ", refreshDetail=" + this.refreshDetail + ")";
    }

    public Timeline(ApiInputParams apiInputParams, Boolean bool, TimelineResponse timelineResponse, Boolean bool2, String str, Boolean bool3, Boolean bool4) {
        this.apiInputParams = apiInputParams;
        this.isAvailable = bool;
        this.timelineResponse = timelineResponse;
        this.showCollapsed = bool2;
        this.message = str;
        this.refreshTimeline = bool3;
        this.refreshDetail = bool4;
    }
}
