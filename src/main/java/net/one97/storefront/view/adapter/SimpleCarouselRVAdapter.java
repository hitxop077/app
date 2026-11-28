package net.one97.storefront.view.adapter;

import android.os.Bundle;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.R;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.databinding.ItemCarouselFourTickerBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.DataBindingUtils;
import net.one97.storefront.utils.ProgrammaticIconAdsHelper;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.view.actions.SmartRemainderListener;
import net.one97.storefront.view.viewholder.CarouselFourItemVH;
import net.one97.storefront.view.viewholder.CarouselFourTickerItemVH;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;
import net.one97.storefront.view.viewholder.SFReminderAdapter;
import net.one97.storefront.view.viewholder.SFReminderHelperKt;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0007\u0018\u0000 =2\u00020\u00012\u00020\u0002:\u0002=>BO\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\"\u001a\u00020#2\u0006\u0010\u0003\u001a\u00020\u00042\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00070%2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0002\u0010&J\u0018\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u0011H\u0016J(\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020(2\u0006\u0010/\u001a\u00020\u00112\u000e\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001010%H\u0016J\u0016\u00108\u001a\u00020-2\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00070%H\u0016J\u000e\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00070%H\u0016J\u0010\u0010;\u001a\u00020\u00112\u0006\u0010/\u001a\u00020\u0011H\u0016J\f\u0010<\u001a\u00020#*\u00020\u0007H\u0002R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u000e\u0010 \u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000R$\u00103\u001a\u00020!2\u0006\u00102\u001a\u00020!8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b4\u00105\"\u0004\b6\u00107¨\u0006?"}, d2 = {"Lnet/one97/storefront/view/adapter/SimpleCarouselRVAdapter;", "Lnet/one97/storefront/view/adapter/SFItemRVAdapter;", "Lnet/one97/storefront/view/viewholder/SFReminderAdapter;", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "mItemList", "", "Lnet/one97/storefront/modal/sfcommon/Item;", "igaHandlerListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "id", "", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "storefrontUiType", "", "widgetType", "", "<init>", "(Lnet/one97/storefront/modal/sfcommon/View;Ljava/util/List;Lnet/one97/storefront/listeners/IGAHandlerListener;Ljava/lang/Long;Lnet/one97/storefront/widgets/callback/CustomAction;Ljava/lang/String;I)V", "getIgaHandlerListener", "()Lnet/one97/storefront/listeners/IGAHandlerListener;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "getStorefrontUiType", "()Ljava/lang/String;", "setStorefrontUiType", "(Ljava/lang/String;)V", "getWidgetType", "()I", "setWidgetType", "(I)V", "sfReminderListener", "Lnet/one97/storefront/view/actions/SmartRemainderListener;", "setData", "", "items", "", "(Lnet/one97/storefront/modal/sfcommon/View;Ljava/util/List;Ljava/lang/Long;)Z", "onCreateViewHolder", "Lnet/one97/storefront/view/viewholder/SFItemRVViewHolder;", "viewGroup", "Landroid/view/ViewGroup;", "type", "onBindViewHolder", "", "holder", "position", "payloads", "", "value", "helper", "getHelper", "()Lnet/one97/storefront/view/actions/SmartRemainderListener;", "setHelper", "(Lnet/one97/storefront/view/actions/SmartRemainderListener;)V", "updateAdapterWithItems", "list", "getAdapterItems", "getItemViewType", "isItemRecco", "Companion", "SimpleCarouselDiffCallback", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SimpleCarouselRVAdapter extends SFItemRVAdapter implements SFReminderAdapter {
    public static final int ITEM_TYPE_NORMAL = 1;
    public static final int ITEM_TYPE_RECCO = 0;
    private final CustomAction customAction;
    private final IGAHandlerListener igaHandlerListener;
    private SmartRemainderListener sfReminderListener;
    private String storefrontUiType;
    private int widgetType;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R(\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR(\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001c¨\u0006 "}, d2 = {"Lnet/one97/storefront/view/adapter/SimpleCarouselRVAdapter$SimpleCarouselDiffCallback;", "Landroidx/recyclerview/widget/JQAVH$AAnYcst;", "", "Lnet/one97/storefront/modal/sfcommon/Item;", "oldItemList", "newItemList", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "", "getOldListSize", "()I", "getNewListSize", "oldItemPosition", "newItemPosition", "", "areItemsTheSame", "(II)Z", "oldPosition", "newPosition", "areContentsTheSame", "", "getChangePayload", "(II)Ljava/lang/Object;", "oldList", "Ljava/util/List;", "getOldList", "()Ljava/util/List;", "setOldList", "(Ljava/util/List;)V", "newList", "getNewList", "setNewList", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class SimpleCarouselDiffCallback extends androidx.recyclerview.widget.JQAVH.AAnYcst {
        private List<? extends Item> newList;
        private List<? extends Item> oldList;

        public SimpleCarouselDiffCallback(List<? extends Item> oldItemList, List<? extends Item> newItemList) {
            Intrinsics.checkNotNullParameter(oldItemList, "oldItemList");
            Intrinsics.checkNotNullParameter(newItemList, "newItemList");
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(oldItemList);
            this.oldList = arrayList;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(newItemList);
            this.newList = arrayList2;
        }

        @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
        public boolean areContentsTheSame(int oldPosition, int newPosition) {
            return false;
        }

        @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
        public boolean areItemsTheSame(int oldItemPosition, int newItemPosition) {
            Item item = (Item) CollectionsKt.getOrNull(this.oldList, oldItemPosition);
            Item item2 = (Item) CollectionsKt.getOrNull(this.newList, newItemPosition);
            return StringsKt.equals$default(item != null ? item.getmId() : null, item2 != null ? item2.getmId() : null, false, 2, null);
        }

        @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
        public Object getChangePayload(int oldItemPosition, int newItemPosition) {
            Item item = (Item) CollectionsKt.getOrNull(this.oldList, oldItemPosition);
            Item item2 = (Item) CollectionsKt.getOrNull(this.newList, newItemPosition);
            ProgrammaticIconAdsHelper.carryImageDownloadStateIfSameCreative(item, item2);
            Bundle bundle = new Bundle();
            bundle.putBoolean(SFConstants.IS_GA_ONLY, (item == null || item2 == null || SFUtils.isNoGAUpdate(item, item2)) ? false : true);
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
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleCarouselRVAdapter(View view, List<Item> list, IGAHandlerListener iGAHandlerListener, Long l10, CustomAction customAction, String storefrontUiType, int i10) {
        super(view, list, iGAHandlerListener, l10, customAction);
        Intrinsics.checkNotNullParameter(storefrontUiType, "storefrontUiType");
        this.igaHandlerListener = iGAHandlerListener;
        this.customAction = customAction;
        this.storefrontUiType = storefrontUiType;
        this.widgetType = i10;
    }

    private final boolean isItemRecco(Item item) {
        SFJsonObject customProperties = item.getCustomProperties();
        return !StringUtils.isEmpty(customProperties != null ? customProperties.getString("bill_amount") : null);
    }

    @Override // net.one97.storefront.view.viewholder.SFReminderAdapter
    public List<Item> getAdapterItems() {
        List<Item> currentItemList = getCurrentItemList();
        Intrinsics.checkNotNullExpressionValue(currentItemList, "getCurrentItemList(...)");
        return currentItemList;
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }

    @Override // net.one97.storefront.view.viewholder.SFReminderAdapter
    public SmartRemainderListener getHelper() {
        SmartRemainderListener smartRemainderListener = this.sfReminderListener;
        if (smartRemainderListener != null) {
            return smartRemainderListener;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sfReminderListener");
        return null;
    }

    public final IGAHandlerListener getIgaHandlerListener() {
        return this.igaHandlerListener;
    }

    @Override // net.one97.storefront.view.adapter.SFItemRVAdapter, androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int position) {
        if (this.widgetType == ViewHolderFactory.parseViewType(ViewHolderFactory.TYPE_CAROUSEL_TICKER)) {
            List<Item> currentItemList = getCurrentItemList();
            Intrinsics.checkNotNullExpressionValue(currentItemList, "getCurrentItemList(...)");
            Item item = (Item) CollectionsKt.getOrNull(currentItemList, position);
            if (item != null && isItemRecco(item)) {
                return 0;
            }
        }
        return 1;
    }

    public final String getStorefrontUiType() {
        return this.storefrontUiType;
    }

    public final int getWidgetType() {
        return this.widgetType;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.GMtmhHQ gMtmhHQ, int i10, List list) {
        onBindViewHolder((SFItemRVViewHolder) gMtmhHQ, i10, (List<? extends Object>) list);
    }

    @Override // net.one97.storefront.view.adapter.SFItemRVAdapter
    public boolean setData(View view, List<? extends Item> items, Long id2) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(items, "items");
        boolean z10 = Objects.hash(view.getId(), view.getAdRequestId()) != Objects.hash(this.viewId, this.requestID);
        ProgrammaticIconAdsHelper.carryImageDownloadStateForLists(this.mItemList, items);
        updateVariables(view, items, id2);
        List<Item> mItemList = this.mItemList;
        Intrinsics.checkNotNullExpressionValue(mItemList, "mItemList");
        androidx.recyclerview.widget.JQAVH.N1vNRFSd n1vNRFSdAXYSYCVY = androidx.recyclerview.widget.JQAVH.aXYSYCVY(new SimpleCarouselDiffCallback(mItemList, items));
        Intrinsics.checkNotNullExpressionValue(n1vNRFSdAXYSYCVY, "calculateDiff(...)");
        this.mItemList.clear();
        this.mItemList.addAll(items);
        n1vNRFSdAXYSYCVY.zDWsfFRp(this);
        return z10;
    }

    @Override // net.one97.storefront.view.viewholder.SFReminderAdapter
    public void setHelper(SmartRemainderListener value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.sfReminderListener = value;
    }

    public final void setStorefrontUiType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.storefrontUiType = str;
    }

    public final void setWidgetType(int i10) {
        this.widgetType = i10;
    }

    @Override // net.one97.storefront.view.viewholder.SFReminderAdapter
    public void updateAdapterWithItems(List<? extends Item> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        View view = getmView();
        if (view != null) {
            setData(view, list, view.getId());
        }
    }

    public void onBindViewHolder(SFItemRVViewHolder holder, int position, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty() || !(payloads.get(0) instanceof Bundle)) {
            super.onBindViewHolder((RecyclerView.GMtmhHQ) holder, position, (List<Object>) payloads);
            return;
        }
        Bundle bundle = (Bundle) payloads.get(0);
        Item item = getCurrentItemList().get(position);
        item.setGaData(getmGAData());
        holder.rebindItem(item, position, bundle);
        onViewAttachedToWindow(holder);
    }

    @Override // net.one97.storefront.view.adapter.SFItemRVAdapter, androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public SFItemRVViewHolder onCreateViewHolder(ViewGroup viewGroup, int type) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        if (this.widgetType != ViewHolderFactory.parseViewType(ViewHolderFactory.TYPE_CAROUSEL_TICKER)) {
            androidx.databinding.VI3TfJlk viewBinding = DataBindingUtils.getViewBinding(viewGroup, R.layout.item_carousel_four);
            Intrinsics.checkNotNullExpressionValue(viewBinding, "getViewBinding(...)");
            return new CarouselFourItemVH(viewBinding, this.igaHandlerListener, this.customAction, this.storefrontUiType, this.widgetType);
        }
        androidx.databinding.VI3TfJlk viewBinding2 = DataBindingUtils.getViewBinding(viewGroup, R.layout.item_carousel_four_ticker);
        Intrinsics.checkNotNullExpressionValue(viewBinding2, "getViewBinding(...)");
        CarouselFourTickerItemVH carouselFourTickerItemVH = new CarouselFourTickerItemVH((ItemCarouselFourTickerBinding) viewBinding2, this.igaHandlerListener, this.customAction, this.storefrontUiType, this.widgetType, type);
        SFReminderHelperKt.registerReminderVHFromLongPress(this, carouselFourTickerItemVH);
        return carouselFourTickerItemVH;
    }
}
