package net.one97.paytm.nativesdk.common.model.unifiedOffers;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J>\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006\u001f"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/Gratification;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", SFMiYa.KEY_SEATS_INFO, "", "type", "", "value", "", "amountBearer", "<init>", "(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Object;)V", "getInfo", "()Ljava/lang/Object;", "getType", "()Ljava/lang/String;", "getValue", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getAmountBearer", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Object;)Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/Gratification;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Gratification extends BaseDataModel {
    public static final int $stable = 8;

    @SerializedName("amountBearer")
    private final Object amountBearer;

    @SerializedName(SFMiYa.KEY_SEATS_INFO)
    private final Object info;

    @SerializedName("type")
    private final String type;

    @SerializedName("value")
    private final Double value;

    public Gratification(Object obj, String str, Double d10, Object obj2) {
        this.info = obj;
        this.type = str;
        this.value = d10;
        this.amountBearer = obj2;
    }

    public static /* synthetic */ Gratification copy$default(Gratification gratification, Object obj, String str, Double d10, Object obj2, int i10, Object obj3) {
        if ((i10 & 1) != 0) {
            obj = gratification.info;
        }
        if ((i10 & 2) != 0) {
            str = gratification.type;
        }
        if ((i10 & 4) != 0) {
            d10 = gratification.value;
        }
        if ((i10 & 8) != 0) {
            obj2 = gratification.amountBearer;
        }
        return gratification.copy(obj, str, d10, obj2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Object getInfo() {
        return this.info;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Object getAmountBearer() {
        return this.amountBearer;
    }

    public final Gratification copy(Object info, String type, Double value, Object amountBearer) {
        return new Gratification(info, type, value, amountBearer);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Gratification)) {
            return false;
        }
        Gratification gratification = (Gratification) other;
        return Intrinsics.areEqual(this.info, gratification.info) && Intrinsics.areEqual(this.type, gratification.type) && Intrinsics.areEqual((Object) this.value, (Object) gratification.value) && Intrinsics.areEqual(this.amountBearer, gratification.amountBearer);
    }

    public final Object getAmountBearer() {
        return this.amountBearer;
    }

    public final Object getInfo() {
        return this.info;
    }

    public final String getType() {
        return this.type;
    }

    public final Double getValue() {
        return this.value;
    }

    public int hashCode() {
        Object obj = this.info;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        String str = this.type;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Double d10 = this.value;
        int iHashCode3 = (iHashCode2 + (d10 == null ? 0 : d10.hashCode())) * 31;
        Object obj2 = this.amountBearer;
        return iHashCode3 + (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        return "Gratification(info=" + this.info + ", type=" + this.type + ", value=" + this.value + ", amountBearer=" + this.amountBearer + ")";
    }
}
