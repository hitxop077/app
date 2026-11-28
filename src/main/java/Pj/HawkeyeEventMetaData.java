package Pj;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Pj.MY3jR, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0016\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0015J\u0010\u0010\u0018\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J \u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\rHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJf\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\t2\u0018\b\u0002\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\rHÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0012J\u0010\u0010\u001f\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0019J\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b#\u0010$R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0012\"\u0004\b'\u0010(R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010%\u001a\u0004\b)\u0010\u0012\"\u0004\b*\u0010(R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010+\u001a\u0004\b,\u0010\u0015\"\u0004\b-\u0010.R\"\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010+\u001a\u0004\b/\u0010\u0015\"\u0004\b0\u0010.R\"\u0010\b\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010+\u001a\u0004\b1\u0010\u0015\"\u0004\b2\u0010.R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u00103\u001a\u0004\b4\u0010\u0019\"\u0004\b5\u00106R2\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u00107\u001a\u0004\b8\u0010\u001b\"\u0004\b9\u0010:¨\u0006;"}, d2 = {"LPj/MY3jR;", "Ljava/io/Serializable;", "", "payMode", "category", "", "eventStartTime", "eventEndTime", "timeTaken", "", "checkStatusPollCount", "Ljava/util/ArrayList;", "LPj/LNd998w;", "Lkotlin/collections/ArrayList;", "events", "<init>", "(Ljava/lang/String;Ljava/lang/String;JJJILjava/util/ArrayList;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()J", "component4", "component5", "component6", "()I", "component7", "()Ljava/util/ArrayList;", "copy", "(Ljava/lang/String;Ljava/lang/String;JJJILjava/util/ArrayList;)LPj/MY3jR;", "toString", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPayMode", "setPayMode", "(Ljava/lang/String;)V", "getCategory", "setCategory", "J", "getEventStartTime", "setEventStartTime", "(J)V", "getEventEndTime", "setEventEndTime", "getTimeTaken", "setTimeTaken", "I", "getCheckStatusPollCount", "setCheckStatusPollCount", "(I)V", "Ljava/util/ArrayList;", "getEvents", "setEvents", "(Ljava/util/ArrayList;)V", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class HawkeyeEventMetaData implements Serializable {
    public static final int $stable = 8;

    @SerializedName("category")
    private String category;

    @SerializedName("checkStatusPollCount")
    private int checkStatusPollCount;

    @SerializedName("eventEndTime")
    private long eventEndTime;

    @SerializedName("eventStartTime")
    private long eventStartTime;

    @SerializedName("layers")
    private ArrayList<LayerItem> events;

    @SerializedName("payMode")
    private String payMode;

    @SerializedName("timeTaken")
    private long timeTaken;

    public HawkeyeEventMetaData(String payMode, String category, long j10, long j11, long j12, int i10, ArrayList<LayerItem> events) {
        Intrinsics.checkNotNullParameter(payMode, "payMode");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(events, "events");
        this.payMode = payMode;
        this.category = category;
        this.eventStartTime = j10;
        this.eventEndTime = j11;
        this.timeTaken = j12;
        this.checkStatusPollCount = i10;
        this.events = events;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HawkeyeEventMetaData copy$default(HawkeyeEventMetaData hawkeyeEventMetaData, String str, String str2, long j10, long j11, long j12, int i10, ArrayList arrayList, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = hawkeyeEventMetaData.payMode;
        }
        if ((i11 & 2) != 0) {
            str2 = hawkeyeEventMetaData.category;
        }
        if ((i11 & 4) != 0) {
            j10 = hawkeyeEventMetaData.eventStartTime;
        }
        if ((i11 & 8) != 0) {
            j11 = hawkeyeEventMetaData.eventEndTime;
        }
        if ((i11 & 16) != 0) {
            j12 = hawkeyeEventMetaData.timeTaken;
        }
        if ((i11 & 32) != 0) {
            i10 = hawkeyeEventMetaData.checkStatusPollCount;
        }
        if ((i11 & 64) != 0) {
            arrayList = hawkeyeEventMetaData.events;
        }
        long j13 = j12;
        long j14 = j11;
        long j15 = j10;
        return hawkeyeEventMetaData.copy(str, str2, j15, j14, j13, i10, arrayList);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPayMode() {
        return this.payMode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getEventStartTime() {
        return this.eventStartTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getEventEndTime() {
        return this.eventEndTime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getTimeTaken() {
        return this.timeTaken;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getCheckStatusPollCount() {
        return this.checkStatusPollCount;
    }

    public final ArrayList<LayerItem> component7() {
        return this.events;
    }

    public final HawkeyeEventMetaData copy(String payMode, String category, long eventStartTime, long eventEndTime, long timeTaken, int checkStatusPollCount, ArrayList<LayerItem> events) {
        Intrinsics.checkNotNullParameter(payMode, "payMode");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(events, "events");
        return new HawkeyeEventMetaData(payMode, category, eventStartTime, eventEndTime, timeTaken, checkStatusPollCount, events);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeEventMetaData)) {
            return false;
        }
        HawkeyeEventMetaData hawkeyeEventMetaData = (HawkeyeEventMetaData) other;
        return Intrinsics.areEqual(this.payMode, hawkeyeEventMetaData.payMode) && Intrinsics.areEqual(this.category, hawkeyeEventMetaData.category) && this.eventStartTime == hawkeyeEventMetaData.eventStartTime && this.eventEndTime == hawkeyeEventMetaData.eventEndTime && this.timeTaken == hawkeyeEventMetaData.timeTaken && this.checkStatusPollCount == hawkeyeEventMetaData.checkStatusPollCount && Intrinsics.areEqual(this.events, hawkeyeEventMetaData.events);
    }

    public final String getCategory() {
        return this.category;
    }

    public final int getCheckStatusPollCount() {
        return this.checkStatusPollCount;
    }

    public final long getEventEndTime() {
        return this.eventEndTime;
    }

    public final long getEventStartTime() {
        return this.eventStartTime;
    }

    public final ArrayList<LayerItem> getEvents() {
        return this.events;
    }

    public final String getPayMode() {
        return this.payMode;
    }

    public final long getTimeTaken() {
        return this.timeTaken;
    }

    public int hashCode() {
        return (((((((((((this.payMode.hashCode() * 31) + this.category.hashCode()) * 31) + Long.hashCode(this.eventStartTime)) * 31) + Long.hashCode(this.eventEndTime)) * 31) + Long.hashCode(this.timeTaken)) * 31) + Integer.hashCode(this.checkStatusPollCount)) * 31) + this.events.hashCode();
    }

    public final void setCategory(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.category = str;
    }

    public final void setCheckStatusPollCount(int i10) {
        this.checkStatusPollCount = i10;
    }

    public final void setEventEndTime(long j10) {
        this.eventEndTime = j10;
    }

    public final void setEventStartTime(long j10) {
        this.eventStartTime = j10;
    }

    public final void setEvents(ArrayList<LayerItem> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.events = arrayList;
    }

    public final void setPayMode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.payMode = str;
    }

    public final void setTimeTaken(long j10) {
        this.timeTaken = j10;
    }

    public String toString() {
        return "HawkeyeEventMetaData(payMode=" + this.payMode + ", category=" + this.category + ", eventStartTime=" + this.eventStartTime + ", eventEndTime=" + this.eventEndTime + ", timeTaken=" + this.timeTaken + ", checkStatusPollCount=" + this.checkStatusPollCount + ", events=" + this.events + ")";
    }
}
