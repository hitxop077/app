package p248i2;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: i2.MY3jR, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0014J\u0010\u0010\u0018\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u001c\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\rHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJj\u0010\u001e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\rHÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\"\u0010\u0014J\u001a\u0010%\u001a\u00020\u00072\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010'\u001a\u0004\b(\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010)\u001a\u0004\b*\u0010\u0014R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010+\u001a\u0004\b,\u0010\u0016R\u001a\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010)\u001a\u0004\b-\u0010\u0014R\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010.\u001a\u0004\b/\u0010\u0019R\u001c\u0010\f\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00100\u001a\u0004\b1\u0010\u001bR#\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\r8\u0006¢\u0006\f\n\u0004\b\u000e\u00102\u001a\u0004\b3\u0010\u001d¨\u00064"}, d2 = {"Li2/MY3jR;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "", "channelTypes", "", "limit", "", "androidStatus", "androidRollout", "", "expiryTTL", "collectExpiryTTL", "", "priority", "<init>", "(Ljava/util/List;IZIJLjava/lang/Long;Ljava/util/Map;)V", "component1", "()Ljava/util/List;", "component2", "()I", "component3", "()Z", "component4", "component5", "()J", "component6", "()Ljava/lang/Long;", "component7", "()Ljava/util/Map;", "copy", "(Ljava/util/List;IZIJLjava/lang/Long;Ljava/util/Map;)Li2/MY3jR;", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getChannelTypes", "I", "getLimit", "Z", "getAndroidStatus", "getAndroidRollout", "J", "getExpiryTTL", "Ljava/lang/Long;", "getCollectExpiryTTL", "Ljava/util/Map;", "getPriority", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class EventFluxFilterItem implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("androidRollout")
    private final int androidRollout;

    @SerializedName("androidStatus")
    private final boolean androidStatus;

    @SerializedName("channelTypes")
    private final List<String> channelTypes;

    @SerializedName("collectExpiryTTL")
    private final Long collectExpiryTTL;

    @SerializedName("expiryTTL")
    private final long expiryTTL;

    @SerializedName("limit")
    private final int limit;
    private final Map<String, Integer> priority;

    public EventFluxFilterItem(List<String> channelTypes, int i10, boolean z10, int i11, long j10, Long l10, Map<String, Integer> priority) {
        Intrinsics.checkNotNullParameter(channelTypes, "channelTypes");
        Intrinsics.checkNotNullParameter(priority, "priority");
        this.channelTypes = channelTypes;
        this.limit = i10;
        this.androidStatus = z10;
        this.androidRollout = i11;
        this.expiryTTL = j10;
        this.collectExpiryTTL = l10;
        this.priority = priority;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EventFluxFilterItem copy$default(EventFluxFilterItem eventFluxFilterItem, List list, int i10, boolean z10, int i11, long j10, Long l10, Map map, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            list = eventFluxFilterItem.channelTypes;
        }
        if ((i12 & 2) != 0) {
            i10 = eventFluxFilterItem.limit;
        }
        if ((i12 & 4) != 0) {
            z10 = eventFluxFilterItem.androidStatus;
        }
        if ((i12 & 8) != 0) {
            i11 = eventFluxFilterItem.androidRollout;
        }
        if ((i12 & 16) != 0) {
            j10 = eventFluxFilterItem.expiryTTL;
        }
        if ((i12 & 32) != 0) {
            l10 = eventFluxFilterItem.collectExpiryTTL;
        }
        if ((i12 & 64) != 0) {
            map = eventFluxFilterItem.priority;
        }
        long j11 = j10;
        boolean z11 = z10;
        int i13 = i11;
        return eventFluxFilterItem.copy(list, i10, z11, i13, j11, l10, map);
    }

    public final List<String> component1() {
        return this.channelTypes;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getLimit() {
        return this.limit;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getAndroidStatus() {
        return this.androidStatus;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getAndroidRollout() {
        return this.androidRollout;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getExpiryTTL() {
        return this.expiryTTL;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Long getCollectExpiryTTL() {
        return this.collectExpiryTTL;
    }

    public final Map<String, Integer> component7() {
        return this.priority;
    }

    public final EventFluxFilterItem copy(List<String> channelTypes, int limit, boolean androidStatus, int androidRollout, long expiryTTL, Long collectExpiryTTL, Map<String, Integer> priority) {
        Intrinsics.checkNotNullParameter(channelTypes, "channelTypes");
        Intrinsics.checkNotNullParameter(priority, "priority");
        return new EventFluxFilterItem(channelTypes, limit, androidStatus, androidRollout, expiryTTL, collectExpiryTTL, priority);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventFluxFilterItem)) {
            return false;
        }
        EventFluxFilterItem eventFluxFilterItem = (EventFluxFilterItem) other;
        return Intrinsics.areEqual(this.channelTypes, eventFluxFilterItem.channelTypes) && this.limit == eventFluxFilterItem.limit && this.androidStatus == eventFluxFilterItem.androidStatus && this.androidRollout == eventFluxFilterItem.androidRollout && this.expiryTTL == eventFluxFilterItem.expiryTTL && Intrinsics.areEqual(this.collectExpiryTTL, eventFluxFilterItem.collectExpiryTTL) && Intrinsics.areEqual(this.priority, eventFluxFilterItem.priority);
    }

    public final int getAndroidRollout() {
        return this.androidRollout;
    }

    public final boolean getAndroidStatus() {
        return this.androidStatus;
    }

    public final List<String> getChannelTypes() {
        return this.channelTypes;
    }

    public final Long getCollectExpiryTTL() {
        return this.collectExpiryTTL;
    }

    public final long getExpiryTTL() {
        return this.expiryTTL;
    }

    public final int getLimit() {
        return this.limit;
    }

    public final Map<String, Integer> getPriority() {
        return this.priority;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.channelTypes.hashCode() * 31) + Integer.hashCode(this.limit)) * 31) + Boolean.hashCode(this.androidStatus)) * 31) + Integer.hashCode(this.androidRollout)) * 31) + Long.hashCode(this.expiryTTL)) * 31;
        Long l10 = this.collectExpiryTTL;
        return ((iHashCode + (l10 == null ? 0 : l10.hashCode())) * 31) + this.priority.hashCode();
    }

    public String toString() {
        return "EventFluxFilterItem(channelTypes=" + this.channelTypes + ", limit=" + this.limit + ", androidStatus=" + this.androidStatus + ", androidRollout=" + this.androidRollout + ", expiryTTL=" + this.expiryTTL + ", collectExpiryTTL=" + this.collectExpiryTTL + ", priority=" + this.priority + ")";
    }
}
