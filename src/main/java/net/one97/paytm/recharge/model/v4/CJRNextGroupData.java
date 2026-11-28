package net.one97.paytm.recharge.model.v4;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J=\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001f"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRNextGroupData;", "", "groupLevel", "", "groupName", "", "groupAttributesItem", "Lnet/one97/paytm/recharge/model/v4/GroupAttributesItem;", "aggs", "", "Lnet/one97/paytm/recharge/model/v4/CJRAggsItem;", "<init>", "(ILjava/lang/String;Lnet/one97/paytm/recharge/model/v4/GroupAttributesItem;Ljava/util/List;)V", "getGroupLevel", "()I", "getGroupName", "()Ljava/lang/String;", "getGroupAttributesItem", "()Lnet/one97/paytm/recharge/model/v4/GroupAttributesItem;", "getAggs", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CJRNextGroupData {
    private final List<CJRAggsItem> aggs;
    private final GroupAttributesItem groupAttributesItem;
    private final int groupLevel;
    private final String groupName;

    public CJRNextGroupData(int i10, String str, GroupAttributesItem groupAttributesItem, List<CJRAggsItem> list) {
        this.groupLevel = i10;
        this.groupName = str;
        this.groupAttributesItem = groupAttributesItem;
        this.aggs = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CJRNextGroupData copy$default(CJRNextGroupData cJRNextGroupData, int i10, String str, GroupAttributesItem groupAttributesItem, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = cJRNextGroupData.groupLevel;
        }
        if ((i11 & 2) != 0) {
            str = cJRNextGroupData.groupName;
        }
        if ((i11 & 4) != 0) {
            groupAttributesItem = cJRNextGroupData.groupAttributesItem;
        }
        if ((i11 & 8) != 0) {
            list = cJRNextGroupData.aggs;
        }
        return cJRNextGroupData.copy(i10, str, groupAttributesItem, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getGroupLevel() {
        return this.groupLevel;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGroupName() {
        return this.groupName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final GroupAttributesItem getGroupAttributesItem() {
        return this.groupAttributesItem;
    }

    public final List<CJRAggsItem> component4() {
        return this.aggs;
    }

    public final CJRNextGroupData copy(int groupLevel, String groupName, GroupAttributesItem groupAttributesItem, List<CJRAggsItem> aggs) {
        return new CJRNextGroupData(groupLevel, groupName, groupAttributesItem, aggs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CJRNextGroupData)) {
            return false;
        }
        CJRNextGroupData cJRNextGroupData = (CJRNextGroupData) other;
        return this.groupLevel == cJRNextGroupData.groupLevel && Intrinsics.areEqual(this.groupName, cJRNextGroupData.groupName) && Intrinsics.areEqual(this.groupAttributesItem, cJRNextGroupData.groupAttributesItem) && Intrinsics.areEqual(this.aggs, cJRNextGroupData.aggs);
    }

    public final List<CJRAggsItem> getAggs() {
        return this.aggs;
    }

    public final GroupAttributesItem getGroupAttributesItem() {
        return this.groupAttributesItem;
    }

    public final int getGroupLevel() {
        return this.groupLevel;
    }

    public final String getGroupName() {
        return this.groupName;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.groupLevel) * 31;
        String str = this.groupName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        GroupAttributesItem groupAttributesItem = this.groupAttributesItem;
        int iHashCode3 = (iHashCode2 + (groupAttributesItem == null ? 0 : groupAttributesItem.hashCode())) * 31;
        List<CJRAggsItem> list = this.aggs;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "CJRNextGroupData(groupLevel=" + this.groupLevel + ", groupName=" + this.groupName + ", groupAttributesItem=" + this.groupAttributesItem + ", aggs=" + this.aggs + ")";
    }
}
