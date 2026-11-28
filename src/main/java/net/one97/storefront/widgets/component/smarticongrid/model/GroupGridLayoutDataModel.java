package net.one97.storefront.widgets.component.smarticongrid.model;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00050\tj\b\u0012\u0004\u0012\u00020\u0005`\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\u0019\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u00050\tj\b\u0012\u0004\u0012\u00020\u0005`\nHÆ\u0003JA\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0018\b\u0002\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00050\tj\b\u0012\u0004\u0012\u00020\u0005`\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R!\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00050\tj\b\u0012\u0004\u0012\u00020\u0005`\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006!"}, d2 = {"Lnet/one97/storefront/widgets/component/smarticongrid/model/GroupGridLayoutDataModel;", "", "mCategoryTitle", "", "mTickerItem", "Lnet/one97/storefront/modal/sfcommon/Item;", "count", "", "mGridItemlist", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "<init>", "(Ljava/lang/String;Lnet/one97/storefront/modal/sfcommon/Item;ILjava/util/ArrayList;)V", "getMCategoryTitle", "()Ljava/lang/String;", "getMTickerItem", "()Lnet/one97/storefront/modal/sfcommon/Item;", "getCount", "()I", "setCount", "(I)V", "getMGridItemlist", "()Ljava/util/ArrayList;", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class GroupGridLayoutDataModel {
    public static final int $stable = 8;
    private int count;
    private final String mCategoryTitle;
    private final ArrayList<Item> mGridItemlist;
    private final Item mTickerItem;

    public GroupGridLayoutDataModel(String mCategoryTitle, Item mTickerItem, int i10, ArrayList<Item> mGridItemlist) {
        Intrinsics.checkNotNullParameter(mCategoryTitle, "mCategoryTitle");
        Intrinsics.checkNotNullParameter(mTickerItem, "mTickerItem");
        Intrinsics.checkNotNullParameter(mGridItemlist, "mGridItemlist");
        this.mCategoryTitle = mCategoryTitle;
        this.mTickerItem = mTickerItem;
        this.count = i10;
        this.mGridItemlist = mGridItemlist;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GroupGridLayoutDataModel copy$default(GroupGridLayoutDataModel groupGridLayoutDataModel, String str, Item item, int i10, ArrayList arrayList, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = groupGridLayoutDataModel.mCategoryTitle;
        }
        if ((i11 & 2) != 0) {
            item = groupGridLayoutDataModel.mTickerItem;
        }
        if ((i11 & 4) != 0) {
            i10 = groupGridLayoutDataModel.count;
        }
        if ((i11 & 8) != 0) {
            arrayList = groupGridLayoutDataModel.mGridItemlist;
        }
        return groupGridLayoutDataModel.copy(str, item, i10, arrayList);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMCategoryTitle() {
        return this.mCategoryTitle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Item getMTickerItem() {
        return this.mTickerItem;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    public final ArrayList<Item> component4() {
        return this.mGridItemlist;
    }

    public final GroupGridLayoutDataModel copy(String mCategoryTitle, Item mTickerItem, int count, ArrayList<Item> mGridItemlist) {
        Intrinsics.checkNotNullParameter(mCategoryTitle, "mCategoryTitle");
        Intrinsics.checkNotNullParameter(mTickerItem, "mTickerItem");
        Intrinsics.checkNotNullParameter(mGridItemlist, "mGridItemlist");
        return new GroupGridLayoutDataModel(mCategoryTitle, mTickerItem, count, mGridItemlist);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GroupGridLayoutDataModel)) {
            return false;
        }
        GroupGridLayoutDataModel groupGridLayoutDataModel = (GroupGridLayoutDataModel) other;
        return Intrinsics.areEqual(this.mCategoryTitle, groupGridLayoutDataModel.mCategoryTitle) && Intrinsics.areEqual(this.mTickerItem, groupGridLayoutDataModel.mTickerItem) && this.count == groupGridLayoutDataModel.count && Intrinsics.areEqual(this.mGridItemlist, groupGridLayoutDataModel.mGridItemlist);
    }

    public final int getCount() {
        return this.count;
    }

    public final String getMCategoryTitle() {
        return this.mCategoryTitle;
    }

    public final ArrayList<Item> getMGridItemlist() {
        return this.mGridItemlist;
    }

    public final Item getMTickerItem() {
        return this.mTickerItem;
    }

    public int hashCode() {
        return (((((this.mCategoryTitle.hashCode() * 31) + this.mTickerItem.hashCode()) * 31) + Integer.hashCode(this.count)) * 31) + this.mGridItemlist.hashCode();
    }

    public final void setCount(int i10) {
        this.count = i10;
    }

    public String toString() {
        return "GroupGridLayoutDataModel(mCategoryTitle=" + this.mCategoryTitle + ", mTickerItem=" + this.mTickerItem + ", count=" + this.count + ", mGridItemlist=" + this.mGridItemlist + ")";
    }
}
