package p466p6;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: p6.Bv3FS, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001e\u001a\u0004\b\u0013\u0010\u001f\"\u0004\b \u0010!R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010\f\"\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lp6/Bv3FS;", "", "", "id", "", "priority", "deviceDateTime", "", "signalEvent", "<init>", "(JLjava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "eszJ2B0a", "J", "aXYSYCVY", "()J", "setId", "(J)V", "Ljava/lang/Integer;", "eLbhX59K", "()Ljava/lang/Integer;", "osx7Pl0E", "(Ljava/lang/Integer;)V", "Ljava/lang/Long;", "()Ljava/lang/Long;", "ivfTYNl", "(Ljava/lang/Long;)V", "zDWsfFRp", "Ljava/lang/String;", "dUI84", "(Ljava/lang/String;)V", "paicommon_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SignalEventDb {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata and from toString */
    @SerializedName("priority")
    private Integer priority;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata and from toString */
    @SerializedName("deviceDateTime")
    private Long deviceDateTime;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
    @SerializedName("id")
    private long id;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata and from toString */
    @SerializedName("signalEvent")
    private String signalEvent;

    public SignalEventDb() {
        this(0L, null, null, null, 15, null);
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final long getId() {
        return this.id;
    }

    public final void dUI84(String str) {
        this.signalEvent = str;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final Integer getPriority() {
        return this.priority;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SignalEventDb)) {
            return false;
        }
        SignalEventDb signalEventDb = (SignalEventDb) other;
        return this.id == signalEventDb.id && Intrinsics.areEqual(this.priority, signalEventDb.priority) && Intrinsics.areEqual(this.deviceDateTime, signalEventDb.deviceDateTime) && Intrinsics.areEqual(this.signalEvent, signalEventDb.signalEvent);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final Long getDeviceDateTime() {
        return this.deviceDateTime;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.id) * 31;
        Integer num = this.priority;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Long l10 = this.deviceDateTime;
        int iHashCode3 = (iHashCode2 + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str = this.signalEvent;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final void ivfTYNl(Long l10) {
        this.deviceDateTime = l10;
    }

    public final void osx7Pl0E(Integer num) {
        this.priority = num;
    }

    public String toString() {
        return "SignalEventDb(id=" + this.id + ", priority=" + this.priority + ", deviceDateTime=" + this.deviceDateTime + ", signalEvent=" + this.signalEvent + ")";
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final String getSignalEvent() {
        return this.signalEvent;
    }

    public SignalEventDb(long j10, Integer num, Long l10, String str) {
        this.id = j10;
        this.priority = num;
        this.deviceDateTime = l10;
        this.signalEvent = str;
    }

    public /* synthetic */ SignalEventDb(long j10, Integer num, Long l10, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0L : j10, (i10 & 2) != 0 ? 0 : num, (i10 & 4) != 0 ? 0L : l10, (i10 & 8) != 0 ? null : str);
    }
}
