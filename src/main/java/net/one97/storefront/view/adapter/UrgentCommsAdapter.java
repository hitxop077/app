package net.one97.storefront.view.adapter;

import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.customviews.RecoBottomSheetFragment;
import net.one97.storefront.databinding.UrgentCommsItemsBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.reco.DismissRecoAction;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.threading.Task;
import net.one97.storefront.utils.DataBindingUtils;
import net.one97.storefront.utils.DeeplLinkHandler;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.ItemViewHolderFactory;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.RecoUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.view.actions.UrgentCommsListener;
import net.one97.storefront.view.actions.UrgentRvClick;
import net.one97.storefront.view.util.DebugToastUtils;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;
import net.one97.storefront.view.viewholder.UrgentCommsItemVH;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010!\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 52\u00020\u00012\u00020\u0002:\u000256B=\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0019H\u0016J1\u0010\u001b\u001a\u00020\u00132\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0002\u0010 J\u0018\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u0019H\u0016J \u0010&\u001a\u00020\"2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u00072\u0006\u0010*\u001a\u00020(H\u0002J\u0010\u0010+\u001a\u00020\"2\u0006\u0010,\u001a\u00020\u0019H\u0016J\u000e\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u001dJ\u001e\u0010.\u001a\u00020\"2\u0006\u0010/\u001a\u0002002\u0006\u0010)\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u0019J\u0010\u00101\u001a\u00020\"2\u0006\u0010%\u001a\u00020\u0019H\u0002J\u000e\u00102\u001a\u00020\"2\u0006\u0010\u0012\u001a\u00020\u0013R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000204X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lnet/one97/storefront/view/adapter/UrgentCommsAdapter;", "Lnet/one97/storefront/view/adapter/SFItemRVAdapter;", "Lnet/one97/storefront/customviews/RecoBottomSheetFragment$OnDismissActionListener;", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "mList", "", "Lnet/one97/storefront/modal/sfcommon/Item;", "igaHandlerListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "UrgentCommsListener", "Lnet/one97/storefront/view/actions/UrgentCommsListener;", "<init>", "(Lnet/one97/storefront/modal/sfcommon/View;Ljava/util/List;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;Lnet/one97/storefront/view/actions/UrgentCommsListener;)V", "getIgaHandlerListener", "()Lnet/one97/storefront/listeners/IGAHandlerListener;", "isCarousel", "", "onCreateViewHolder", "Lnet/one97/storefront/view/viewholder/UrgentCommsItemVH;", "viewGroup", "Landroid/view/ViewGroup;", "type", "", "getItemCount", "setData", "items", "", "id", "", "(Lnet/one97/storefront/modal/sfcommon/View;Ljava/util/List;Ljava/lang/Long;)Z", "onBindViewHolder", "", "sfBaseViewHolder", "Lnet/one97/storefront/view/viewholder/SFItemRVViewHolder;", "position", "fireCustomEvent", "eventLabel", "", TooltipItemAddressModel.TYPE_ITEM, "eventAction", "onActionPressed", "pos", "getItems", "handleDeeplink", "itemView", "Landroid/view/View;", "onItemClosed", "isCarouselNeeded", "clickListener", "Lnet/one97/storefront/view/actions/UrgentRvClick;", "Companion", "UrgentCommsDiffCallback", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UrgentCommsAdapter extends SFItemRVAdapter implements RecoBottomSheetFragment.OnDismissActionListener {
    public static final int EMPTY_LIST = 0;
    public static final int NON_CAROUSEL = 1;
    private final UrgentCommsListener UrgentCommsListener;
    private final UrgentRvClick clickListener;
    private final CustomAction customAction;
    private final IGAHandlerListener igaHandlerListener;
    private boolean isCarousel;
    private List<? extends Item> mList;
    private View view;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\f\b\u0017\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0010J!\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R(\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR(\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001c¨\u0006 "}, d2 = {"Lnet/one97/storefront/view/adapter/UrgentCommsAdapter$UrgentCommsDiffCallback;", "Landroidx/recyclerview/widget/JQAVH$AAnYcst;", "", "Lnet/one97/storefront/modal/sfcommon/Item;", "oldItemList", "newItemList", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "", "getOldListSize", "()I", "getNewListSize", "oldItemPosition", "newItemPosition", "", "areItemsTheSame", "(II)Z", "oldPosition", "newPosition", "areContentsTheSame", "", "getChangePayload", "(II)Ljava/lang/Object;", "oldList", "Ljava/util/List;", "getOldList", "()Ljava/util/List;", "setOldList", "(Ljava/util/List;)V", "newList", "getNewList", "setNewList", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static class UrgentCommsDiffCallback extends androidx.recyclerview.widget.JQAVH.AAnYcst {
        public static final int $stable = 8;
        private List<? extends Item> newList;
        private List<? extends Item> oldList;

        public UrgentCommsDiffCallback(List<? extends Item> oldItemList, List<? extends Item> newItemList) {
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
            Item item = (Item) CollectionsKt.getOrNull(this.oldList, oldPosition);
            Item item2 = (Item) CollectionsKt.getOrNull(this.newList, newPosition);
            Intrinsics.checkNotNull(item);
            Intrinsics.checkNotNull(item2);
            return SFUtils.areUIComponentSame(item, item2);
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
            Bundle bundle = new Bundle();
            Intrinsics.checkNotNull(item);
            Intrinsics.checkNotNull(item2);
            bundle.putBoolean(SFConstants.IS_GA_ONLY, SFUtils.areUIComponentSame(item, item2));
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
    public UrgentCommsAdapter(View view, List<? extends Item> list, IGAHandlerListener iGAHandlerListener, CustomAction customAction, UrgentCommsListener UrgentCommsListener) {
        super(view, list, iGAHandlerListener, view != null ? view.getId() : null, customAction);
        Intrinsics.checkNotNullParameter(UrgentCommsListener, "UrgentCommsListener");
        this.view = view;
        this.mList = list;
        this.igaHandlerListener = iGAHandlerListener;
        this.customAction = customAction;
        this.UrgentCommsListener = UrgentCommsListener;
        this.clickListener = new UrgentRvClick() { // from class: net.one97.storefront.view.adapter.UrgentCommsAdapter$clickListener$1
            @Override // net.one97.storefront.view.actions.UrgentRvClick
            public void onCTA1Click(android.view.View itemView, int position) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                if (position < 0 || position >= this.this$0.getItemCount()) {
                    DebugToastUtils.INSTANCE.showDebugToast("Reco Click not fired " + position + " " + this.this$0.getItemCount());
                    return;
                }
                UrgentCommsAdapter urgentCommsAdapter = this.this$0;
                String label = urgentCommsAdapter.mItemList.get(position).getCta().getLabel();
                if (label == null) {
                    label = "";
                }
                Item item = this.this$0.mItemList.get(position);
                Intrinsics.checkNotNullExpressionValue(item, "get(...)");
                urgentCommsAdapter.fireCustomEvent(label, item, SFConstants.CTA_CLICKED);
                try {
                    if (this.this$0.mItemList.get(position).getCta() == null || StringUtils.isEmpty(this.this$0.mItemList.get(position).getCta().getUrl())) {
                        return;
                    }
                    Item item2 = new Item();
                    UrgentCommsAdapter urgentCommsAdapter2 = this.this$0;
                    item2.setUrlType("embed");
                    item2.setmUrl(urgentCommsAdapter2.mItemList.get(position).getCta().getUrl());
                    this.this$0.handleDeeplink(itemView, item2, position);
                } catch (Exception e10) {
                    LogUtils.printStackTrace(e10);
                }
            }

            @Override // net.one97.storefront.view.actions.UrgentRvClick
            public void onCTA2Click(android.view.View itemView, int position) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                if (position < 0 || position >= this.this$0.mItemList.size()) {
                    return;
                }
                UrgentCommsAdapter urgentCommsAdapter = this.this$0;
                String str = urgentCommsAdapter.mItemList.get(position).getLayout().mLabel;
                if (str == null) {
                    str = "";
                }
                Item item = this.this$0.mItemList.get(position);
                Intrinsics.checkNotNullExpressionValue(item, "get(...)");
                urgentCommsAdapter.fireCustomEvent(str, item, SFConstants.CTA_CLICKED);
                this.this$0.mItemList.remove(position);
                this.this$0.notifyItemRemoved(position);
                this.this$0.UrgentCommsListener.updateAdapter(position);
            }

            @Override // net.one97.storefront.view.actions.UrgentRvClick
            public void onThreeOptionClick(int position, SFItemRVViewHolder sfBaseViewHolder) {
                List<DismissRecoAction> dismissActions;
                Intrinsics.checkNotNullParameter(sfBaseViewHolder, "sfBaseViewHolder");
                if (position < 0 || position >= this.this$0.getItemCount()) {
                    return;
                }
                if (position != -1) {
                    List<Item> mItemList = this.this$0.mItemList;
                    Intrinsics.checkNotNullExpressionValue(mItemList, "mItemList");
                    if (!mItemList.isEmpty() && position < this.this$0.mItemList.size()) {
                        UrgentCommsAdapter urgentCommsAdapter = this.this$0;
                        Item item = urgentCommsAdapter.mItemList.get(position);
                        Intrinsics.checkNotNullExpressionValue(item, "get(...)");
                        urgentCommsAdapter.fireCustomEvent(SFConstants.OPTION_MENU, item, SFConstants.URGENT_COMMS_OPTIONS_CLICKED);
                        if (Intrinsics.areEqual(this.this$0.mItemList.get(position).getItemType(), ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON) || (dismissActions = this.this$0.mItemList.get(position).getDismissActions()) == null || dismissActions.isEmpty()) {
                            return;
                        }
                        ArrayList<Item> arrayList = new ArrayList<>(this.this$0.mItemList);
                        RecoUtils recoUtils = new RecoUtils();
                        Context context = sfBaseViewHolder.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        UrgentCommsAdapter urgentCommsAdapter2 = this.this$0;
                        recoUtils.openDismissalBottomSheet(context, arrayList, position, urgentCommsAdapter2, urgentCommsAdapter2.customAction);
                        return;
                    }
                }
                DebugToastUtils.INSTANCE.showDebugToast("Urgent comms Click not fired " + position + " " + this.this$0.getItemCount());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fireCustomEvent(final String eventLabel, final Item item, final String eventAction) {
        Task.runOnIOThread(new Runnable() { // from class: net.one97.storefront.view.adapter.JmXmcSi
            @Override // java.lang.Runnable
            public final void run() {
                UrgentCommsAdapter.fireCustomEvent$lambda$2(item, eventAction, eventLabel);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fireCustomEvent$lambda$2(Item item, String str, String str2) {
        String verticalName;
        String screenName;
        String uniqueId;
        String str3;
        String itemType;
        String parentId;
        String parentType;
        HashMap<String, Object> map = new HashMap<>();
        map.put(GAUtil.EVENT, "custom_event");
        String str4 = "";
        if (item == null || (verticalName = item.getVerticalName()) == null) {
            verticalName = "";
        }
        map.put("vertical_name", verticalName);
        if (item == null || (screenName = item.getScreenName()) == null) {
            screenName = "";
        }
        map.put("screenName", screenName);
        map.put("event_action", str);
        map.put("event_label", str2);
        if (item == null || (uniqueId = item.getUniqueId()) == null) {
            uniqueId = "";
        }
        map.put("event_label2", uniqueId);
        if (item == null || (str3 = item.getmId()) == null) {
            str3 = "";
        }
        map.put("item_id", str3);
        if (item == null || (itemType = item.getItemType()) == null) {
            itemType = "";
        }
        map.put("item_type", itemType);
        if (item == null || (parentId = item.getParentId()) == null) {
            parentId = "";
        }
        map.put("view_id", parentId);
        if (item != null && (parentType = item.getParentType()) != null) {
            str4 = parentType;
        }
        map.put("event_category", str4);
        map.toString();
        Context context = SFArtifact.getInstance().getContext();
        if (context != null) {
            SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, context);
        }
    }

    private final void onItemClosed(int position) {
        if (position < 0 || position >= this.mItemList.size()) {
            return;
        }
        this.UrgentCommsListener.updateAdapter(position);
        this.mItemList.remove(position);
        notifyItemRemoved(position);
    }

    public final IGAHandlerListener getIgaHandlerListener() {
        return this.igaHandlerListener;
    }

    @Override // net.one97.storefront.view.adapter.SFItemRVAdapter, androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        if (this.isCarousel) {
            return this.mItemList.size();
        }
        List<Item> mItemList = this.mItemList;
        Intrinsics.checkNotNullExpressionValue(mItemList, "mItemList");
        return !mItemList.isEmpty() ? 1 : 0;
    }

    public final List<Item> getItems() {
        return this.mItemList;
    }

    public final void handleDeeplink(android.view.View itemView, Item item, int position) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(item, "item");
        DeeplLinkHandler.INSTANCE.fireDeeplinkWithoutGA(item, position, CustomActionHelper.INSTANCE.getHostActivity(itemView.getContext(), this.customAction));
    }

    public final void isCarouselNeeded(boolean isCarousel) {
        this.isCarousel = isCarousel;
    }

    @Override // net.one97.storefront.customviews.RecoBottomSheetFragment.OnDismissActionListener
    public void onActionPressed(int pos) {
        onItemClosed(pos);
    }

    @Override // net.one97.storefront.view.adapter.SFItemRVAdapter
    public boolean setData(View view, List<Item> items, Long id2) {
        List<Item> currentItemList = getCurrentItemList();
        Intrinsics.checkNotNullExpressionValue(currentItemList, "getCurrentItemList(...)");
        Intrinsics.checkNotNull(items);
        androidx.recyclerview.widget.JQAVH.N1vNRFSd n1vNRFSdAXYSYCVY = androidx.recyclerview.widget.JQAVH.aXYSYCVY(new UrgentCommsDiffCallback(currentItemList, CollectionsKt.toList(items)));
        Intrinsics.checkNotNullExpressionValue(n1vNRFSdAXYSYCVY, "calculateDiff(...)");
        Intrinsics.checkNotNull(view);
        updateVariables(view, items, view.getId());
        n1vNRFSdAXYSYCVY.zDWsfFRp(this);
        return true;
    }

    @Override // net.one97.storefront.view.adapter.SFItemRVAdapter, androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(SFItemRVViewHolder sfBaseViewHolder, int position) {
        Intrinsics.checkNotNullParameter(sfBaseViewHolder, "sfBaseViewHolder");
        this.mItemList.size();
        if (this.isCarousel) {
            super.onBindViewHolder(sfBaseViewHolder, position);
            onViewAttachedToWindow(sfBaseViewHolder);
        } else {
            List<Item> mItemList = this.mItemList;
            Intrinsics.checkNotNullExpressionValue(mItemList, "mItemList");
            if (!mItemList.isEmpty() && position == 0) {
                super.onBindViewHolder(sfBaseViewHolder, position);
                onViewAttachedToWindow(sfBaseViewHolder);
            }
        }
        if (sfBaseViewHolder instanceof UrgentCommsItemVH) {
            UrgentCommsItemVH urgentCommsItemVH = (UrgentCommsItemVH) sfBaseViewHolder;
            urgentCommsItemVH.onClick(this.clickListener, urgentCommsItemVH);
        }
    }

    @Override // net.one97.storefront.view.adapter.SFItemRVAdapter, androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public UrgentCommsItemVH onCreateViewHolder(ViewGroup viewGroup, int type) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Integer num = ItemViewHolderFactory.VIEW_TYPE_CHILD_HOLDER_MAP.get(ViewHolderFactory.TYPE_URGENT_COMMS);
        Intrinsics.checkNotNull(num);
        androidx.databinding.VI3TfJlk viewBinding = DataBindingUtils.getViewBinding(viewGroup, num.intValue());
        Intrinsics.checkNotNullExpressionValue(viewBinding, "getViewBinding(...)");
        return new UrgentCommsItemVH((UrgentCommsItemsBinding) viewBinding, this.igaHandlerListener, this.customAction);
    }
}
