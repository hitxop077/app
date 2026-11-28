package com.paytmbank.commontools.appmanager.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003JH\u0010\u0018\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001e\u001a\u00020\tHÖ\u0001R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/paytmbank/commontools/appmanager/model/RawKeyResponse;", "", "list", "", "Lcom/paytmbank/commontools/appmanager/model/KeyValueModel;", "deletedList", "total", "", "lastUpdatedAt", "", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;)V", "getList", "()Ljava/util/List;", "getDeletedList", "getTotal", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLastUpdatedAt", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "(Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;)Lcom/paytmbank/commontools/appmanager/model/RawKeyResponse;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "commontools_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RawKeyResponse {

    @SerializedName("deletedList")
    private final List<KeyValueModel> deletedList;

    @SerializedName("lastUpdatedAt")
    private final String lastUpdatedAt;

    @SerializedName("list")
    private final List<KeyValueModel> list;

    @SerializedName("total")
    private final Integer total;

    public RawKeyResponse(List<KeyValueModel> list, List<KeyValueModel> list2, Integer num, String str) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.list = list;
        this.deletedList = list2;
        this.total = num;
        this.lastUpdatedAt = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RawKeyResponse copy$default(RawKeyResponse rawKeyResponse, List list, List list2, Integer num, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = rawKeyResponse.list;
        }
        if ((i10 & 2) != 0) {
            list2 = rawKeyResponse.deletedList;
        }
        if ((i10 & 4) != 0) {
            num = rawKeyResponse.total;
        }
        if ((i10 & 8) != 0) {
            str = rawKeyResponse.lastUpdatedAt;
        }
        return rawKeyResponse.copy(list, list2, num, str);
    }

    public final List<KeyValueModel> component1() {
        return this.list;
    }

    public final List<KeyValueModel> component2() {
        return this.deletedList;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getTotal() {
        return this.total;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLastUpdatedAt() {
        return this.lastUpdatedAt;
    }

    public final RawKeyResponse copy(List<KeyValueModel> list, List<KeyValueModel> deletedList, Integer total, String lastUpdatedAt) {
        Intrinsics.checkNotNullParameter(list, "list");
        return new RawKeyResponse(list, deletedList, total, lastUpdatedAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RawKeyResponse)) {
            return false;
        }
        RawKeyResponse rawKeyResponse = (RawKeyResponse) other;
        return Intrinsics.areEqual(this.list, rawKeyResponse.list) && Intrinsics.areEqual(this.deletedList, rawKeyResponse.deletedList) && Intrinsics.areEqual(this.total, rawKeyResponse.total) && Intrinsics.areEqual(this.lastUpdatedAt, rawKeyResponse.lastUpdatedAt);
    }

    public final List<KeyValueModel> getDeletedList() {
        return this.deletedList;
    }

    public final String getLastUpdatedAt() {
        return this.lastUpdatedAt;
    }

    public final List<KeyValueModel> getList() {
        return this.list;
    }

    public final Integer getTotal() {
        return this.total;
    }

    public int hashCode() {
        int iHashCode = this.list.hashCode() * 31;
        List<KeyValueModel> list = this.deletedList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.total;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.lastUpdatedAt;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "RawKeyResponse(list=" + this.list + ", deletedList=" + this.deletedList + ", total=" + this.total + ", lastUpdatedAt=" + this.lastUpdatedAt + ")";
    }

    public /* synthetic */ RawKeyResponse(List list, List list2, Integer num, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, list2, (i10 & 4) != 0 ? null : num, (i10 & 8) != 0 ? null : str);
    }
}
