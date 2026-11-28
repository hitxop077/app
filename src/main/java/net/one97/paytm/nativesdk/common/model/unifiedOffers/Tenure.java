package net.one97.paytm.nativesdk.common.model.unifiedOffers;

import Ac.RFQ3AA8;
import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0010J2\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/Tenure;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", "roi", "", RFQ3AA8.GTM_EVENT_UNIT_LABEL, "", "value", "", "<init>", "(Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Integer;)V", "getRoi", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getUnit", "()Ljava/lang/String;", "getValue", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Integer;)Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/Tenure;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Tenure extends BaseDataModel {
    public static final int $stable = 0;

    @SerializedName("roi")
    private final Double roi;

    @SerializedName(RFQ3AA8.GTM_EVENT_UNIT_LABEL)
    private final String unit;

    @SerializedName("value")
    private final Integer value;

    public Tenure(Double d10, String str, Integer num) {
        this.roi = d10;
        this.unit = str;
        this.value = num;
    }

    public static /* synthetic */ Tenure copy$default(Tenure tenure, Double d10, String str, Integer num, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d10 = tenure.roi;
        }
        if ((i10 & 2) != 0) {
            str = tenure.unit;
        }
        if ((i10 & 4) != 0) {
            num = tenure.value;
        }
        return tenure.copy(d10, str, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getRoi() {
        return this.roi;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUnit() {
        return this.unit;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getValue() {
        return this.value;
    }

    public final Tenure copy(Double roi, String unit, Integer value) {
        return new Tenure(roi, unit, value);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Tenure)) {
            return false;
        }
        Tenure tenure = (Tenure) other;
        return Intrinsics.areEqual((Object) this.roi, (Object) tenure.roi) && Intrinsics.areEqual(this.unit, tenure.unit) && Intrinsics.areEqual(this.value, tenure.value);
    }

    public final Double getRoi() {
        return this.roi;
    }

    public final String getUnit() {
        return this.unit;
    }

    public final Integer getValue() {
        return this.value;
    }

    public int hashCode() {
        Double d10 = this.roi;
        int iHashCode = (d10 == null ? 0 : d10.hashCode()) * 31;
        String str = this.unit;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.value;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "Tenure(roi=" + this.roi + ", unit=" + this.unit + ", value=" + this.value + ")";
    }
}
