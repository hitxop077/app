package net.one97.paytm.nativesdk.common.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\b¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/Limits;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "upiMaxLimit", "", "upiBioAuthMax", "<init>", "(Ljava/lang/Double;Ljava/lang/Double;)V", "getUpiMaxLimit", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getUpiBioAuthMax", "component1", "component2", "copy", "(Ljava/lang/Double;Ljava/lang/Double;)Lnet/one97/paytm/nativesdk/common/model/Limits;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Limits extends IJRPaytmDataModel {
    public static final int $stable = 0;

    @SerializedName("upiBioAuthMax")
    private final Double upiBioAuthMax;

    @SerializedName("upiMaxLimit")
    private final Double upiMaxLimit;

    public Limits() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ Limits copy$default(Limits limits, Double d10, Double d11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d10 = limits.upiMaxLimit;
        }
        if ((i10 & 2) != 0) {
            d11 = limits.upiBioAuthMax;
        }
        return limits.copy(d10, d11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getUpiMaxLimit() {
        return this.upiMaxLimit;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double getUpiBioAuthMax() {
        return this.upiBioAuthMax;
    }

    public final Limits copy(Double upiMaxLimit, Double upiBioAuthMax) {
        return new Limits(upiMaxLimit, upiBioAuthMax);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Limits)) {
            return false;
        }
        Limits limits = (Limits) other;
        return Intrinsics.areEqual((Object) this.upiMaxLimit, (Object) limits.upiMaxLimit) && Intrinsics.areEqual((Object) this.upiBioAuthMax, (Object) limits.upiBioAuthMax);
    }

    public final Double getUpiBioAuthMax() {
        return this.upiBioAuthMax;
    }

    public final Double getUpiMaxLimit() {
        return this.upiMaxLimit;
    }

    public int hashCode() {
        Double d10 = this.upiMaxLimit;
        int iHashCode = (d10 == null ? 0 : d10.hashCode()) * 31;
        Double d11 = this.upiBioAuthMax;
        return iHashCode + (d11 != null ? d11.hashCode() : 0);
    }

    public String toString() {
        return "Limits(upiMaxLimit=" + this.upiMaxLimit + ", upiBioAuthMax=" + this.upiBioAuthMax + ")";
    }

    public /* synthetic */ Limits(Double d10, Double d11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : d10, (i10 & 2) != 0 ? null : d11);
    }

    public Limits(Double d10, Double d11) {
        this.upiMaxLimit = d10;
        this.upiBioAuthMax = d11;
    }
}
