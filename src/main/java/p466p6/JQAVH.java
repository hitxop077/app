package p466p6;

import Jq.nWf.npHpAFFKC;
import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.database.PaytmDbTables$EventLogColumns;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b#\u0010\u001aR$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010$\u001a\u0004\b\u0015\u0010%\"\u0004\b&\u0010'¨\u0006("}, d2 = {"Lp6/JQAVH;", "", "", "latitude", "longitude", "", PaytmDbTables$EventLogColumns.COLUMN_TIME, "lastDistanceDelta", "", "gpslastState", "<init>", "(Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Long;Ljava/lang/Float;Ljava/lang/Boolean;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "eszJ2B0a", "Ljava/lang/Float;", "eLbhX59K", "()Ljava/lang/Float;", "oZ7qYn", "(Ljava/lang/Float;)V", "aXYSYCVY", "zDWsfFRp", "rjljd6i", "Ljava/lang/Long;", "ivfTYNl", "()Ljava/lang/Long;", "zPJpxWz", "(Ljava/lang/Long;)V", "dUI84", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "osx7Pl0E", "(Ljava/lang/Boolean;)V", "paicommon_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class JQAVH {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata */
    @SerializedName("longitude")
    private Float longitude;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata */
    @SerializedName(PaytmDbTables$EventLogColumns.COLUMN_TIME)
    private Long time;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    @SerializedName("latitude")
    private Float latitude;

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata */
    @SerializedName("gpslastState")
    private Boolean gpslastState;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata */
    @SerializedName("lastDistanceDelta")
    private Float lastDistanceDelta;

    public JQAVH() {
        this(null, null, null, null, null, 31, null);
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final Float getLastDistanceDelta() {
        return this.lastDistanceDelta;
    }

    public final void dUI84(Float f10) {
        this.lastDistanceDelta = f10;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final Float getLatitude() {
        return this.latitude;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JQAVH)) {
            return false;
        }
        JQAVH jqavh = (JQAVH) other;
        return Intrinsics.areEqual((Object) this.latitude, (Object) jqavh.latitude) && Intrinsics.areEqual((Object) this.longitude, (Object) jqavh.longitude) && Intrinsics.areEqual(this.time, jqavh.time) && Intrinsics.areEqual((Object) this.lastDistanceDelta, (Object) jqavh.lastDistanceDelta) && Intrinsics.areEqual(this.gpslastState, jqavh.gpslastState);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final Boolean getGpslastState() {
        return this.gpslastState;
    }

    public int hashCode() {
        Float f10 = this.latitude;
        int iHashCode = (f10 == null ? 0 : f10.hashCode()) * 31;
        Float f11 = this.longitude;
        int iHashCode2 = (iHashCode + (f11 == null ? 0 : f11.hashCode())) * 31;
        Long l10 = this.time;
        int iHashCode3 = (iHashCode2 + (l10 == null ? 0 : l10.hashCode())) * 31;
        Float f12 = this.lastDistanceDelta;
        int iHashCode4 = (iHashCode3 + (f12 == null ? 0 : f12.hashCode())) * 31;
        Boolean bool = this.gpslastState;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final Long getTime() {
        return this.time;
    }

    public final void oZ7qYn(Float f10) {
        this.latitude = f10;
    }

    public final void osx7Pl0E(Boolean bool) {
        this.gpslastState = bool;
    }

    public final void rjljd6i(Float f10) {
        this.longitude = f10;
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final Float getLongitude() {
        return this.longitude;
    }

    public final void zPJpxWz(Long l10) {
        this.time = l10;
    }

    public JQAVH(Float f10, Float f11, Long l10, Float f12, Boolean bool) {
        this.latitude = f10;
        this.longitude = f11;
        this.time = l10;
        this.lastDistanceDelta = f12;
        this.gpslastState = bool;
    }

    public String toString() {
        return "PaytmLocation(latitude=" + this.latitude + ", longitude=" + this.longitude + ", time=" + this.time + ", lastDistanceDelta=" + this.lastDistanceDelta + ", gpslastState=" + this.gpslastState + npHpAFFKC.jrHWywdTcEHSLvv;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ JQAVH(Float f10, Float f11, Long l10, Float f12, Boolean bool, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        int i11 = i10 & 1;
        Float fValueOf = Float.valueOf(0.0f);
        this(i11 != 0 ? fValueOf : f10, (i10 & 2) != 0 ? fValueOf : f11, (i10 & 4) != 0 ? 0L : l10, (i10 & 8) != 0 ? fValueOf : f12, (i10 & 16) != 0 ? Boolean.FALSE : bool);
    }
}
