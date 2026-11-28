package net.one97.storefront.view.viewbindings;

import android.os.Bundle;
import androidx.recyclerview.widget.JQAVH;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\r\b\u0017\u0018\u00002\u00020\u0001BE\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012 \b\u0002\u0010\b\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\u0013J!\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R,\u0010\b\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001aR(\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R(\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 ¨\u0006$"}, d2 = {"Lnet/one97/storefront/view/viewbindings/SFItemDiffCallback;", "Landroidx/recyclerview/widget/JQAVH$AAnYcst;", "", "Lnet/one97/storefront/modal/sfcommon/Item;", "oldItemList", "newItemList", "Lkotlin/Function2;", "", "journeyCallback", "<init>", "(Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function2;)V", "", "getOldListSize", "()I", "getNewListSize", "oldItemPosition", "newItemPosition", "", "areItemsTheSame", "(II)Z", "oldPosition", "newPosition", "areContentsTheSame", "", "getChangePayload", "(II)Ljava/lang/Object;", "Lkotlin/jvm/functions/Function2;", "oldList", "Ljava/util/List;", "getOldList", "()Ljava/util/List;", "setOldList", "(Ljava/util/List;)V", "newList", "getNewList", "setNewList", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class SFItemDiffCallback extends JQAVH.AAnYcst {
    public static final int $stable = 8;
    private final Function2<Item, Item, Unit> journeyCallback;
    private List<? extends Item> newList;
    private List<? extends Item> oldList;

    public /* synthetic */ SFItemDiffCallback(List list, List list2, Function2 function2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, list2, (i10 & 4) != 0 ? null : function2);
    }

    @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
    public boolean areContentsTheSame(int oldPosition, int newPosition) {
        return false;
    }

    @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
    public boolean areItemsTheSame(int oldItemPosition, int newItemPosition) {
        Item item = (Item) CollectionsKt.getOrNull(this.oldList, oldItemPosition);
        Item item2 = (Item) CollectionsKt.getOrNull(this.newList, newItemPosition);
        return (item != null ? item.equals(item2) : false) && SFUtils.INSTANCE.isImageDownloaded(item, item2);
    }

    @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
    public Object getChangePayload(int oldItemPosition, int newItemPosition) {
        Item item = (Item) CollectionsKt.getOrNull(this.oldList, oldItemPosition);
        Item item2 = (Item) CollectionsKt.getOrNull(this.newList, newItemPosition);
        Bundle bundle = new Bundle();
        bundle.putBoolean(SFConstants.IS_GA_ONLY, Intrinsics.areEqual(item != null ? Integer.valueOf(item.hashCode()) : null, item2 != null ? Integer.valueOf(item2.hashCode()) : null) && SFUtils.INSTANCE.isImageDownloaded(item, item2));
        return bundle;
    }

    public final List<Item> getNewList() {
        return this.newList;
    }

    @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
    public int getNewListSize() {
        return this.newList.size();
    }

    public final List<Item> getOldList() {
        return this.oldList;
    }

    @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
    public int getOldListSize() {
        return this.oldList.size();
    }

    public final void setNewList(List<? extends Item> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.newList = list;
    }

    public final void setOldList(List<? extends Item> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.oldList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SFItemDiffCallback(List<? extends Item> oldItemList, List<? extends Item> newItemList, Function2<? super Item, ? super Item, Unit> function2) {
        Intrinsics.checkNotNullParameter(oldItemList, "oldItemList");
        Intrinsics.checkNotNullParameter(newItemList, "newItemList");
        this.journeyCallback = function2;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(oldItemList);
        this.oldList = arrayList;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(newItemList);
        this.newList = arrayList2;
    }
}
