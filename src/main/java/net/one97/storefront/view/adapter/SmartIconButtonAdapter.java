package net.one97.storefront.view.adapter;

import android.os.Bundle;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import net.one97.storefront.R;
import net.one97.storefront.databinding.ItemSmartIconButtonBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.DataBindingUtils;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;
import net.one97.storefront.view.viewholder.SmartIconButtonItemVH;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001:\u0001.B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J1\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0002\u0010\u001bJ1\u0010\u001c\u001a\u00020\u001d2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0002\u0010\u001fJ\u0018\u0010 \u001a\u00020\u00132\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0011H\u0016J(\u0010 \u001a\u00020\u00132\u0006\u0010$\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00112\u000e\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010'0&H\u0016J\u0012\u0010(\u001a\u00020\u00132\b\u0010)\u001a\u0004\u0018\u00010*H\u0002J\u001a\u0010+\u001a\u00020\u00132\b\u0010,\u001a\u0004\u0018\u00010\u00182\b\u0010-\u001a\u0004\u0018\u00010\u0018R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006/"}, d2 = {"Lnet/one97/storefront/view/adapter/SmartIconButtonAdapter;", "Lnet/one97/storefront/view/adapter/SFItemRVV2Adapter;", "igaHandlerListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "<init>", "(Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "getIgaHandlerListener", "()Lnet/one97/storefront/listeners/IGAHandlerListener;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "onCreateViewHolder", "Lnet/one97/storefront/view/viewholder/SmartIconButtonItemVH;", "viewGroup", "Landroid/view/ViewGroup;", "type", "", "updateVariables", "", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "mItemList", "", "Lnet/one97/storefront/modal/sfcommon/Item;", "id", "", "(Lnet/one97/storefront/modal/sfcommon/View;Ljava/util/List;Ljava/lang/Long;)V", "setData", "", "items", "(Lnet/one97/storefront/modal/sfcommon/View;Ljava/util/List;Ljava/lang/Long;)Z", "onBindViewHolder", "sfBaseViewHolder", "Lnet/one97/storefront/view/viewholder/SFItemRVViewHolder;", "position", "holder", "payloads", "", "", "logDiffingJourney", "msg", "", "logItemData", "oldItem", "newItem", "SmartIconDiffCallback", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class SmartIconButtonAdapter extends SFItemRVV2Adapter {
    public static final int $stable = 8;
    private final CustomAction customAction;
    private final IGAHandlerListener igaHandlerListener;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J!\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016¨\u0006\u0018"}, d2 = {"Lnet/one97/storefront/view/adapter/SmartIconButtonAdapter$SmartIconDiffCallback;", "Landroidx/recyclerview/widget/JQAVH$AAnYcst;", "", "Lnet/one97/storefront/modal/sfcommon/Item;", "oldList", "newList", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "", "getOldListSize", "()I", "getNewListSize", "oldItemPosition", "newItemPosition", "", "areItemsTheSame", "(II)Z", "areContentsTheSame", "", "getChangePayload", "(II)Ljava/lang/Object;", "oldFavList", "Ljava/util/List;", "newFavList", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class SmartIconDiffCallback extends androidx.recyclerview.widget.JQAVH.AAnYcst {
        public static final int $stable = 8;
        private final List<Item> newFavList;
        private final List<Item> oldFavList;

        public SmartIconDiffCallback(List<? extends Item> oldList, List<? extends Item> newList) {
            Intrinsics.checkNotNullParameter(oldList, "oldList");
            Intrinsics.checkNotNullParameter(newList, "newList");
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(oldList);
            this.oldFavList = arrayList;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(newList);
            this.newFavList = arrayList2;
        }

        @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
        public boolean areContentsTheSame(int oldItemPosition, int newItemPosition) {
            Item item = (Item) CollectionsKt.getOrNull(this.oldFavList, oldItemPosition);
            Item item2 = (Item) CollectionsKt.getOrNull(this.newFavList, newItemPosition);
            return item != null && item2 != null && SFUtils.areUIComponentSame(item, item2) && SFUtils.isNoGAUpdate(item, item2);
        }

        @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
        public boolean areItemsTheSame(int oldItemPosition, int newItemPosition) {
            String str;
            String str2;
            Item item = (Item) CollectionsKt.getOrNull(this.oldFavList, oldItemPosition);
            Item item2 = (Item) CollectionsKt.getOrNull(this.newFavList, newItemPosition);
            if (item != null && (str2 = item.getmId()) != null) {
                str2.equals(item2 != null ? item2.getmId() : null);
            }
            if (item == null || (str = item.getmId()) == null) {
                return false;
            }
            return str.equals(item2 != null ? item2.getmId() : null);
        }

        @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
        public Object getChangePayload(int oldItemPosition, int newItemPosition) {
            Item item = (Item) CollectionsKt.getOrNull(this.oldFavList, oldItemPosition);
            Item item2 = (Item) CollectionsKt.getOrNull(this.newFavList, newItemPosition);
            Bundle bundle = new Bundle();
            if (item != null) {
                item.hashCode();
            }
            if (item2 != null) {
                item2.hashCode();
            }
            bundle.putBoolean(SFConstants.IS_GA_ONLY, (item == null || item2 == null || !SFUtils.areUIComponentSame(item, item2)) ? false : true);
            return bundle;
        }

        @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
        public int getNewListSize() {
            return this.newFavList.size();
        }

        @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
        public int getOldListSize() {
            return this.oldFavList.size();
        }
    }

    public SmartIconButtonAdapter(IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(iGAHandlerListener, customAction);
        this.igaHandlerListener = iGAHandlerListener;
        this.customAction = customAction;
    }

    private final void logDiffingJourney(String msg) {
        LogUtils.d(Reflection.getOrCreateKotlinClass(SmartIconButtonAdapter.class).getSimpleName(), msg);
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }

    public final IGAHandlerListener getIgaHandlerListener() {
        return this.igaHandlerListener;
    }

    public final void logItemData(Item oldItem, Item newItem) {
        logDiffingJourney((oldItem != null ? oldItem.hashCode() : 0) + " \t " + (newItem != null ? newItem.hashCode() : 0));
    }

    @Override // net.one97.storefront.view.adapter.SFItemRVAdapter
    public boolean setData(View view, List<Item> items, Long id2) {
        List<Item> mItemList = this.mItemList;
        Intrinsics.checkNotNullExpressionValue(mItemList, "mItemList");
        Intrinsics.checkNotNull(items);
        androidx.recyclerview.widget.JQAVH.N1vNRFSd n1vNRFSdAXYSYCVY = androidx.recyclerview.widget.JQAVH.aXYSYCVY(new SmartIconDiffCallback(mItemList, CollectionsKt.toList(items)));
        Intrinsics.checkNotNullExpressionValue(n1vNRFSdAXYSYCVY, "calculateDiff(...)");
        updateVariables(view, this.mItemList, id2);
        this.mItemList.clear();
        this.mItemList.addAll(items);
        logDiffingJourney("Just computed Diff, so will be dispatching to adapter");
        n1vNRFSdAXYSYCVY.zDWsfFRp(this);
        return true;
    }

    @Override // net.one97.storefront.view.adapter.SFItemRVAdapter
    public void updateVariables(View view, List<Item> mItemList, Long id2) {
        super.updateVariables(view, mItemList, id2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.GMtmhHQ gMtmhHQ, int i10, List list) {
        onBindViewHolder((SFItemRVViewHolder) gMtmhHQ, i10, (List<? extends Object>) list);
    }

    @Override // net.one97.storefront.view.adapter.SFItemRVAdapter, androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(SFItemRVViewHolder sfBaseViewHolder, int position) {
        Intrinsics.checkNotNullParameter(sfBaseViewHolder, "sfBaseViewHolder");
        super.onBindViewHolder(sfBaseViewHolder, position);
        logDiffingJourney("onBindViewHolder called");
        onViewAttachedToWindow(sfBaseViewHolder);
    }

    @Override // net.one97.storefront.view.adapter.SFItemRVAdapter, androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public SmartIconButtonItemVH onCreateViewHolder(ViewGroup viewGroup, int type) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        androidx.databinding.VI3TfJlk viewBinding = DataBindingUtils.getViewBinding(viewGroup, R.layout.item_smart_icon_button);
        Intrinsics.checkNotNullExpressionValue(viewBinding, "getViewBinding(...)");
        return new SmartIconButtonItemVH((ItemSmartIconButtonBinding) viewBinding, this.igaHandlerListener, this.customAction);
    }

    public void onBindViewHolder(SFItemRVViewHolder holder, int position, List<? extends Object> payloads) {
        Bundle bundle;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (!payloads.isEmpty() && (payloads.get(0) instanceof Bundle)) {
            Object obj = payloads.get(0);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.os.Bundle");
            if (((Bundle) obj).getBoolean(SFConstants.IS_GA_ONLY)) {
                logDiffingJourney("Diffing is only Pulse so calling attach {which has fire GA}");
                if (CollectionsKt.getOrNull(payloads, 0) instanceof Bundle) {
                    Object obj2 = payloads.get(0);
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type android.os.Bundle");
                    bundle = (Bundle) obj2;
                } else {
                    bundle = null;
                }
                List<Item> mItemList = this.mItemList;
                Intrinsics.checkNotNullExpressionValue(mItemList, "mItemList");
                Item item = (Item) CollectionsKt.getOrNull(mItemList, position);
                if (item != null) {
                    View view = getmView();
                    item.setGaData(view != null ? view.getGaData() : null);
                }
                holder.rebindItem(item, position, bundle);
                onViewAttachedToWindow(holder);
                return;
            }
        }
        logDiffingJourney("Diff is more than just GA OR payload is empty" + CollectionsKt.getOrNull(payloads, 0));
        super.onBindViewHolder((RecyclerView.GMtmhHQ) holder, position, (List<Object>) payloads);
    }
}
