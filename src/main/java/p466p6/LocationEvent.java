package p466p6;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: p6.W7Cnq5, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0001 B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0013\u0010\u0017R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u0018\u0010\u0017R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001a\u0010\u001e¨\u0006!"}, d2 = {"Lp6/W7Cnq5;", "", "", "latitude", "longitude", "", "speed", "<init>", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Float;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "eszJ2B0a", "Ljava/lang/Double;", "getLatitude", "()Ljava/lang/Double;", "(Ljava/lang/Double;)V", "aXYSYCVY", "getLongitude", "eLbhX59K", "Ljava/lang/Float;", "getSpeed", "()Ljava/lang/Float;", "(Ljava/lang/Float;)V", "zDWsfFRp", "MY3jR", "paicommon_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LocationEvent {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata and from toString */
    @SerializedName("longitude")
    private Double longitude;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata and from toString */
    @SerializedName("speed")
    private Float speed;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
    @SerializedName("latitude")
    private Double latitude;

    public LocationEvent() {
        this(null, null, null, 7, null);
    }

    public final void aXYSYCVY(Double d10) {
        this.longitude = d10;
    }

    public final void eLbhX59K(Float f10) {
        this.speed = f10;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocationEvent)) {
            return false;
        }
        LocationEvent locationEvent = (LocationEvent) other;
        return Intrinsics.areEqual((Object) this.latitude, (Object) locationEvent.latitude) && Intrinsics.areEqual((Object) this.longitude, (Object) locationEvent.longitude) && Intrinsics.areEqual((Object) this.speed, (Object) locationEvent.speed);
    }

    public final void eszJ2B0a(Double d10) {
        this.latitude = d10;
    }

    public int hashCode() {
        Double d10 = this.latitude;
        int iHashCode = (d10 == null ? 0 : d10.hashCode()) * 31;
        Double d11 = this.longitude;
        int iHashCode2 = (iHashCode + (d11 == null ? 0 : d11.hashCode())) * 31;
        Float f10 = this.speed;
        return iHashCode2 + (f10 != null ? f10.hashCode() : 0);
    }

    public String toString() {
        return "LocationEvent(latitude=" + this.latitude + ", longitude=" + this.longitude + ", speed=" + this.speed + ")";
    }

    public LocationEvent(Double d10, Double d11, Float f10) {
        this.latitude = d10;
        this.longitude = d11;
        this.speed = f10;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ LocationEvent(Double d10, Double d11, Float f10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        int i11 = i10 & 1;
        Double dValueOf = Double.valueOf(0.0d);
        this(i11 != 0 ? dValueOf : d10, (i10 & 2) != 0 ? dValueOf : d11, (i10 & 4) != 0 ? Float.valueOf(0.0f) : f10);
    }
}
