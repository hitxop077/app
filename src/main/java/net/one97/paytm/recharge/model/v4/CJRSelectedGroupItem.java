package net.one97.paytm.recharge.model.v4;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fBC\b\u0016\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\rJ\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\nHÆ\u0003JO\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0003J\t\u0010+\u001a\u00020\bHÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011R\u001e\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR \u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006-"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRSelectedGroupItem;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "groupName", "", "groupType", "groupDisplayName", "value", "itemIndex", "", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/paytm/recharge/model/v4/CJRAggsItem;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILnet/one97/paytm/recharge/model/v4/CJRAggsItem;)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getGroupName", "()Ljava/lang/String;", "setGroupName", "(Ljava/lang/String;)V", "getGroupType", "setGroupType", "getGroupDisplayName", "setGroupDisplayName", "getValue", "setValue", "getItemIndex", "()I", "setItemIndex", "(I)V", "getItem", "()Lnet/one97/paytm/recharge/model/v4/CJRAggsItem;", "setItem", "(Lnet/one97/paytm/recharge/model/v4/CJRAggsItem;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CJRSelectedGroupItem extends IJRPaytmDataModel {

    @SerializedName("groupDisplayName")
    private String groupDisplayName;

    @SerializedName("groupName")
    private String groupName;

    @SerializedName("groupType")
    private String groupType;

    @SerializedName(TooltipItemAddressModel.TYPE_ITEM)
    private CJRAggsItem item;

    @SerializedName("itemIndex")
    private int itemIndex;

    @SerializedName("value")
    private String value;

    public CJRSelectedGroupItem() {
        this(null, null, null, null, 0, null, 63, null);
    }

    public static /* synthetic */ CJRSelectedGroupItem copy$default(CJRSelectedGroupItem cJRSelectedGroupItem, String str, String str2, String str3, String str4, int i10, CJRAggsItem cJRAggsItem, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = cJRSelectedGroupItem.groupName;
        }
        if ((i11 & 2) != 0) {
            str2 = cJRSelectedGroupItem.groupType;
        }
        if ((i11 & 4) != 0) {
            str3 = cJRSelectedGroupItem.groupDisplayName;
        }
        if ((i11 & 8) != 0) {
            str4 = cJRSelectedGroupItem.value;
        }
        if ((i11 & 16) != 0) {
            i10 = cJRSelectedGroupItem.itemIndex;
        }
        if ((i11 & 32) != 0) {
            cJRAggsItem = cJRSelectedGroupItem.item;
        }
        int i12 = i10;
        CJRAggsItem cJRAggsItem2 = cJRAggsItem;
        return cJRSelectedGroupItem.copy(str, str2, str3, str4, i12, cJRAggsItem2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGroupName() {
        return this.groupName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGroupType() {
        return this.groupType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getGroupDisplayName() {
        return this.groupDisplayName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getItemIndex() {
        return this.itemIndex;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CJRAggsItem getItem() {
        return this.item;
    }

    public final CJRSelectedGroupItem copy(String groupName, String groupType, String groupDisplayName, String value, int itemIndex, CJRAggsItem item) {
        return new CJRSelectedGroupItem(groupName, groupType, groupDisplayName, value, itemIndex, item);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CJRSelectedGroupItem)) {
            return false;
        }
        CJRSelectedGroupItem cJRSelectedGroupItem = (CJRSelectedGroupItem) other;
        return Intrinsics.areEqual(this.groupName, cJRSelectedGroupItem.groupName) && Intrinsics.areEqual(this.groupType, cJRSelectedGroupItem.groupType) && Intrinsics.areEqual(this.groupDisplayName, cJRSelectedGroupItem.groupDisplayName) && Intrinsics.areEqual(this.value, cJRSelectedGroupItem.value) && this.itemIndex == cJRSelectedGroupItem.itemIndex && Intrinsics.areEqual(this.item, cJRSelectedGroupItem.item);
    }

    public final String getGroupDisplayName() {
        return this.groupDisplayName;
    }

    public final String getGroupName() {
        return this.groupName;
    }

    public final String getGroupType() {
        return this.groupType;
    }

    public final CJRAggsItem getItem() {
        return this.item;
    }

    public final int getItemIndex() {
        return this.itemIndex;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        String str = this.groupName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.groupType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.groupDisplayName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.value;
        int iHashCode4 = (((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + Integer.hashCode(this.itemIndex)) * 31;
        CJRAggsItem cJRAggsItem = this.item;
        return iHashCode4 + (cJRAggsItem != null ? cJRAggsItem.hashCode() : 0);
    }

    public final void setGroupDisplayName(String str) {
        this.groupDisplayName = str;
    }

    public final void setGroupName(String str) {
        this.groupName = str;
    }

    public final void setGroupType(String str) {
        this.groupType = str;
    }

    public final void setItem(CJRAggsItem cJRAggsItem) {
        this.item = cJRAggsItem;
    }

    public final void setItemIndex(int i10) {
        this.itemIndex = i10;
    }

    public final void setValue(String str) {
        this.value = str;
    }

    public String toString() {
        return "CJRSelectedGroupItem(groupName=" + this.groupName + ", groupType=" + this.groupType + ", groupDisplayName=" + this.groupDisplayName + ", value=" + this.value + ", itemIndex=" + this.itemIndex + ", item=" + this.item + ")";
    }

    public /* synthetic */ CJRSelectedGroupItem(String str, String str2, String str3, String str4, int i10, CJRAggsItem cJRAggsItem, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3, (i11 & 8) != 0 ? null : str4, (i11 & 16) != 0 ? 0 : i10, (i11 & 32) != 0 ? null : cJRAggsItem);
    }

    public CJRSelectedGroupItem(String str, String str2, String str3, String str4, int i10, CJRAggsItem cJRAggsItem) {
        this.groupName = str;
        this.groupType = str2;
        this.groupDisplayName = str3;
        this.value = str4;
        this.itemIndex = i10;
        this.item = cJRAggsItem;
    }

    public /* synthetic */ CJRSelectedGroupItem(String str, String str2, String str3, String str4, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3, (i11 & 8) != 0 ? null : str4, (i11 & 16) != 0 ? 0 : i10);
    }

    public CJRSelectedGroupItem(String str, String str2, String str3, String str4, int i10) {
        this(str, str2, str3, str4, i10, null);
    }
}
