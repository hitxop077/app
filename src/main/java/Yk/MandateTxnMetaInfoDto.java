package Yk;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Yk.Gyx10a, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R(\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u0012\u0010\u001a¨\u0006\u001b"}, d2 = {"LYk/Gyx10a;", "", "", "priority", "", "isEncrypted", "", "", "events", "<init>", "(Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/Map;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "eszJ2B0a", "Ljava/lang/Integer;", "aXYSYCVY", "()Ljava/lang/Integer;", "Ljava/lang/Boolean;", "eLbhX59K", "()Ljava/lang/Boolean;", "Ljava/util/Map;", "()Ljava/util/Map;", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MandateTxnMetaInfoDto {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata and from toString */
    @SerializedName("is_encrypted")
    private final Boolean isEncrypted;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata and from toString */
    @SerializedName("events")
    private final Map<String, String> events;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
    @SerializedName("priority")
    private final Integer priority;

    public MandateTxnMetaInfoDto() {
        this(null, null, null, 7, null);
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final Integer getPriority() {
        return this.priority;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final Boolean getIsEncrypted() {
        return this.isEncrypted;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MandateTxnMetaInfoDto)) {
            return false;
        }
        MandateTxnMetaInfoDto mandateTxnMetaInfoDto = (MandateTxnMetaInfoDto) other;
        return Intrinsics.areEqual(this.priority, mandateTxnMetaInfoDto.priority) && Intrinsics.areEqual(this.isEncrypted, mandateTxnMetaInfoDto.isEncrypted) && Intrinsics.areEqual(this.events, mandateTxnMetaInfoDto.events);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final Map getEvents() {
        return this.events;
    }

    public int hashCode() {
        Integer num = this.priority;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Boolean bool = this.isEncrypted;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Map<String, String> map = this.events;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "MandateTxnMetaInfoDto(priority=" + this.priority + ", isEncrypted=" + this.isEncrypted + ", events=" + this.events + ")";
    }

    public MandateTxnMetaInfoDto(Integer num, Boolean bool, Map map) {
        this.priority = num;
        this.isEncrypted = bool;
        this.events = map;
    }

    public /* synthetic */ MandateTxnMetaInfoDto(Integer num, Boolean bool, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : bool, (i10 & 4) != 0 ? null : map);
    }
}
