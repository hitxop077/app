package net.one97.paytm.recharge.model.v4;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\r\u001a\u00020\u0003H\u0016J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRGroupings;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "aggKey", "", "aggs", "", "Lnet/one97/paytm/recharge/model/v4/CJRAggsItem;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getAggKey", "()Ljava/lang/String;", "getAggs", "()Ljava/util/List;", "toString", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CJRGroupings extends IJRPaytmDataModel {

    @SerializedName("aggKey")
    private final String aggKey;

    @SerializedName("aggs")
    private final List<CJRAggsItem> aggs;

    public CJRGroupings() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CJRGroupings copy$default(CJRGroupings cJRGroupings, String str, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cJRGroupings.aggKey;
        }
        if ((i10 & 2) != 0) {
            list = cJRGroupings.aggs;
        }
        return cJRGroupings.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAggKey() {
        return this.aggKey;
    }

    public final List<CJRAggsItem> component2() {
        return this.aggs;
    }

    public final CJRGroupings copy(String aggKey, List<CJRAggsItem> aggs) {
        return new CJRGroupings(aggKey, aggs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CJRGroupings)) {
            return false;
        }
        CJRGroupings cJRGroupings = (CJRGroupings) other;
        return Intrinsics.areEqual(this.aggKey, cJRGroupings.aggKey) && Intrinsics.areEqual(this.aggs, cJRGroupings.aggs);
    }

    public final String getAggKey() {
        return this.aggKey;
    }

    public final List<CJRAggsItem> getAggs() {
        return this.aggs;
    }

    public int hashCode() {
        String str = this.aggKey;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<CJRAggsItem> list = this.aggs;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "";
    }

    public /* synthetic */ CJRGroupings(String str, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : list);
    }

    public CJRGroupings(String str, List<CJRAggsItem> list) {
        this.aggKey = str;
        this.aggs = list;
    }
}
