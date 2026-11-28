package p554s4;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: s4.VVpVRy, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b¨\u0006\u001d"}, d2 = {"Ls4/VVpVRy;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "Ls4/Lx1jI;", "reminderResponse", "Ls4/AAnYcst;", "analyticsResponse", "<init>", "(Ls4/Lx1jI;Ls4/AAnYcst;)V", "component1", "()Ls4/Lx1jI;", "component2", "()Ls4/AAnYcst;", "copy", "(Ls4/Lx1jI;Ls4/AAnYcst;)Ls4/VVpVRy;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ls4/Lx1jI;", "getReminderResponse", "Ls4/AAnYcst;", "getAnalyticsResponse", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ReminderResponseData extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("analyticsResponse")
    private final AnalyticsResponse analyticsResponse;

    @SerializedName("reminderResponse")
    private final ReminderListResponse reminderResponse;

    public ReminderResponseData(ReminderListResponse reminderListResponse, AnalyticsResponse analyticsResponse) {
        this.reminderResponse = reminderListResponse;
        this.analyticsResponse = analyticsResponse;
    }

    public static /* synthetic */ ReminderResponseData copy$default(ReminderResponseData reminderResponseData, ReminderListResponse reminderListResponse, AnalyticsResponse analyticsResponse, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            reminderListResponse = reminderResponseData.reminderResponse;
        }
        if ((i10 & 2) != 0) {
            analyticsResponse = reminderResponseData.analyticsResponse;
        }
        return reminderResponseData.copy(reminderListResponse, analyticsResponse);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ReminderListResponse getReminderResponse() {
        return this.reminderResponse;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AnalyticsResponse getAnalyticsResponse() {
        return this.analyticsResponse;
    }

    public final ReminderResponseData copy(ReminderListResponse reminderResponse, AnalyticsResponse analyticsResponse) {
        return new ReminderResponseData(reminderResponse, analyticsResponse);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReminderResponseData)) {
            return false;
        }
        ReminderResponseData reminderResponseData = (ReminderResponseData) other;
        return Intrinsics.areEqual(this.reminderResponse, reminderResponseData.reminderResponse) && Intrinsics.areEqual(this.analyticsResponse, reminderResponseData.analyticsResponse);
    }

    public final AnalyticsResponse getAnalyticsResponse() {
        return this.analyticsResponse;
    }

    public final ReminderListResponse getReminderResponse() {
        return this.reminderResponse;
    }

    public int hashCode() {
        ReminderListResponse reminderListResponse = this.reminderResponse;
        int iHashCode = (reminderListResponse == null ? 0 : reminderListResponse.hashCode()) * 31;
        AnalyticsResponse analyticsResponse = this.analyticsResponse;
        return iHashCode + (analyticsResponse != null ? analyticsResponse.hashCode() : 0);
    }

    public String toString() {
        return "ReminderResponseData(reminderResponse=" + this.reminderResponse + ", analyticsResponse=" + this.analyticsResponse + ")";
    }
}
