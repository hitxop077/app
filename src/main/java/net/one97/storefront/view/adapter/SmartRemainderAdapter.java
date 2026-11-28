package net.one97.storefront.view.adapter;

import Oa.zP.COsHXoE;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.customviews.RecoBottomSheetFragment;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.reco.DismissRecoAction;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.DataBindingUtils;
import net.one97.storefront.utils.DeeplLinkHandler;
import net.one97.storefront.utils.GaHandler;
import net.one97.storefront.utils.ItemViewHolderFactory;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.RecoUtils;
import net.one97.storefront.utils.RecoUtilsKt;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.actions.RecoRvClick;
import net.one97.storefront.view.actions.SmartRemainderListener;
import net.one97.storefront.view.customviews.CustomLinearLayoutManager;
import net.one97.storefront.view.util.DebugToastUtils;
import net.one97.storefront.view.viewholder.SmartReccoItem;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001JB9\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010'\u001a\u00020(2\u0006\u0010!\u001a\u00020\"H\u0016J\u0010\u0010)\u001a\u00020\u00132\u0006\u0010*\u001a\u00020\rH\u0002J\u0006\u0010+\u001a\u00020%J\u0018\u0010,\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\r2\u0006\u0010-\u001a\u00020\u0013H\u0016J\u001a\u0010.\u001a\u00020(2\u0006\u0010/\u001a\u00020\u00022\b\b\u0001\u00100\u001a\u00020\u0013H\u0016J&\u0010.\u001a\u00020(2\u0006\u0010/\u001a\u00020\u00022\u0006\u00100\u001a\u00020\u00132\f\u00101\u001a\b\u0012\u0004\u0012\u00020302H\u0016J*\u00104\u001a\u00020(2\u0006\u00105\u001a\u00020\u000f2\b\u00106\u001a\u0004\u0018\u00010\u000f2\b\u00107\u001a\u0004\u0018\u00010\u000f2\u0006\u00108\u001a\u00020\u001bJ\u0010\u00109\u001a\u00020(2\u0006\u00100\u001a\u00020\u0013H\u0002J\u001e\u0010:\u001a\u00020(2\u0006\u0010;\u001a\u00020<2\u0006\u00108\u001a\u00020\u001b2\u0006\u00100\u001a\u00020\u0013J\u0010\u0010=\u001a\u00020(2\u0006\u00100\u001a\u00020\u0013H\u0002J\b\u0010>\u001a\u00020\u0013H\u0016J\u0010\u0010?\u001a\u00020\u00132\u0006\u00100\u001a\u00020\u0013H\u0016J\u0006\u0010@\u001a\u00020\u0013J(\u0010A\u001a\u00020(2\u0016\u0010B\u001a\u0012\u0012\u0004\u0012\u00020\u001b0\u001aj\b\u0012\u0004\u0012\u00020\u001b`\u001c2\b\u0010C\u001a\u0004\u0018\u00010DJ\b\u0010E\u001a\u00020\u0013H\u0002J\u0006\u0010F\u001a\u00020\u0013J\u000e\u0010G\u001a\u00020(2\u0006\u0010\u0016\u001a\u00020\u0013J\u0010\u0010H\u001a\u00020(2\u0006\u0010I\u001a\u00020\u0013H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0013X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u001b0\u001aj\b\u0012\u0004\u0012\u00020\u001b`\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0004\n\u0002\u0010&¨\u0006K"}, d2 = {"Lnet/one97/storefront/view/adapter/SmartRemainderAdapter;", "Lnet/one97/storefront/view/adapter/DiffItemAdapter;", "Lnet/one97/storefront/view/viewholder/SmartReccoItem;", "Lnet/one97/storefront/customviews/RecoBottomSheetFragment$OnDismissActionListener;", "gaHandler", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "layoutManager", "Lnet/one97/storefront/view/customviews/CustomLinearLayoutManager;", "smartRemainderListener", "Lnet/one97/storefront/view/actions/SmartRemainderListener;", "parentRV", "Landroid/view/ViewGroup;", "storefrontUiType", "", "<init>", "(Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;Lnet/one97/storefront/view/customviews/CustomLinearLayoutManager;Lnet/one97/storefront/view/actions/SmartRemainderListener;Landroid/view/ViewGroup;Ljava/lang/String;)V", "VIEWTYPE_RECO_SMALL", "", "VIEWTYPE_RECO", "VIEWTYPE_ICON", "maxValue", "itemWidth", "uiType", "itemList", "Ljava/util/ArrayList;", "Lnet/one97/storefront/modal/sfcommon/Item;", "Lkotlin/collections/ArrayList;", "getItemList", "()Ljava/util/ArrayList;", "setItemList", "(Ljava/util/ArrayList;)V", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "previousItemCount", "lastBoundScrollReminderWasPeakin", "", "Ljava/lang/Boolean;", "onAttachedToRecyclerView", "", "calculateItemWidthForReco", "parent", "isPeakinMode", "onCreateViewHolder", "viewType", "onBindViewHolder", "holder", "position", "payloads", "", "", "fireCustomActionEvent", "action", "label", "value", TooltipItemAddressModel.TYPE_ITEM, "setGaData", "handleDeeplink", "itemView", "Landroid/view/View;", "onItemClosed", "getItemCount", "getItemViewType", "getActualCount", "setItem", "mItems", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "firstVisibleItemPosition", "getMaxValue", "setMaxValue", "onActionPressed", "pos", "SmartReminderDiffCallBack", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SmartRemainderAdapter extends DiffItemAdapter<SmartReccoItem> implements RecoBottomSheetFragment.OnDismissActionListener {
    public static final int $stable = 8;
    private final int VIEWTYPE_ICON;
    private final int VIEWTYPE_RECO;
    private final int VIEWTYPE_RECO_SMALL;
    private final CustomAction customAction;
    private final IGAHandlerListener gaHandler;
    private ArrayList<Item> itemList;
    private int itemWidth;
    private Boolean lastBoundScrollReminderWasPeakin;
    private final CustomLinearLayoutManager layoutManager;
    private int maxValue;
    private final ViewGroup parentRV;
    private int previousItemCount;
    private RecyclerView recyclerView;
    private final SmartRemainderListener smartRemainderListener;
    private final String storefrontUiType;
    private String uiType;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\tJ!\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lnet/one97/storefront/view/adapter/SmartRemainderAdapter$SmartReminderDiffCallBack;", "Landroidx/recyclerview/widget/JQAVH$XbU7b;", "Lnet/one97/storefront/modal/sfcommon/Item;", "<init>", "()V", "oldItem", "newItem", "", "areItemsTheSame", "(Lnet/one97/storefront/modal/sfcommon/Item;Lnet/one97/storefront/modal/sfcommon/Item;)Z", "areContentsTheSame", "", "getChangePayload", "(Lnet/one97/storefront/modal/sfcommon/Item;Lnet/one97/storefront/modal/sfcommon/Item;)Ljava/lang/Object;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class SmartReminderDiffCallBack extends androidx.recyclerview.widget.JQAVH.XbU7b {
        public static final int $stable = 0;

        @Override // androidx.recyclerview.widget.JQAVH.XbU7b
        public boolean areContentsTheSame(Item oldItem, Item newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.hashCode() == newItem.hashCode() && SFUtils.INSTANCE.isImageDownloaded(oldItem, newItem);
        }

        @Override // androidx.recyclerview.widget.JQAVH.XbU7b
        public boolean areItemsTheSame(Item oldItem, Item newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return StringsKt.equals(RecoUtilsKt.uniqueId(oldItem), RecoUtilsKt.uniqueId(newItem), true);
        }

        @Override // androidx.recyclerview.widget.JQAVH.XbU7b
        public Object getChangePayload(Item oldItem, Item newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            Bundle bundle = new Bundle();
            bundle.putBoolean(SFConstants.IS_GA_ONLY, SFUtils.areUIComponentSame(oldItem, newItem) && SFUtils.INSTANCE.isImageDownloaded(oldItem, newItem));
            return bundle;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmartRemainderAdapter(IGAHandlerListener gaHandler, CustomAction customAction, CustomLinearLayoutManager layoutManager, SmartRemainderListener smartRemainderListener, ViewGroup parentRV, String storefrontUiType) {
        super(new SmartReminderDiffCallBack());
        Intrinsics.checkNotNullParameter(gaHandler, "gaHandler");
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        Intrinsics.checkNotNullParameter(smartRemainderListener, "smartRemainderListener");
        Intrinsics.checkNotNullParameter(parentRV, "parentRV");
        Intrinsics.checkNotNullParameter(storefrontUiType, "storefrontUiType");
        this.gaHandler = gaHandler;
        this.customAction = customAction;
        this.layoutManager = layoutManager;
        this.smartRemainderListener = smartRemainderListener;
        this.parentRV = parentRV;
        this.storefrontUiType = storefrontUiType;
        this.VIEWTYPE_RECO_SMALL = 101;
        this.VIEWTYPE_RECO = 102;
        this.VIEWTYPE_ICON = 103;
        this.maxValue = IntCompanionObject.MAX_VALUE;
        this.itemWidth = -1;
        this.uiType = "v2";
        this.itemList = new ArrayList<>();
    }

    private final int calculateItemWidthForReco(ViewGroup parent) {
        return WidgetUtil.calculateItemWidthForReco(this.parentRV, parent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBindViewHolder$lambda$2(SmartRemainderAdapter smartRemainderAdapter, SmartReccoItem smartReccoItem, int i10) {
        if (i10 >= 0 && i10 < smartRemainderAdapter.itemList.size()) {
            Item item = smartRemainderAdapter.itemList.get(i10);
            Intrinsics.checkNotNullExpressionValue(item, "get(...)");
            smartRemainderAdapter.fireCustomActionEvent(SFConstants.REMINDER_OPTIONS_CLICKED, null, null, item);
            List<DismissRecoAction> dismissActions = smartRemainderAdapter.itemList.get(i10).getDismissActions();
            if (dismissActions == null || dismissActions.isEmpty()) {
                smartRemainderAdapter.onItemClosed(i10);
            } else {
                RecoUtils recoUtils = new RecoUtils();
                Context context = smartReccoItem.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                recoUtils.openDismissalBottomSheet(context, smartRemainderAdapter.itemList, i10, smartRemainderAdapter, smartRemainderAdapter.customAction);
            }
        }
        return Unit.INSTANCE;
    }

    private final void onItemClosed(final int position) {
        if (position < 0 || position >= this.itemList.size()) {
            return;
        }
        this.smartRemainderListener.updateAdapter(position);
        final ArrayList<Item> arrayList = new ArrayList<>();
        arrayList.addAll(this.itemList);
        final Function1 function1 = new Function1() { // from class: net.one97.storefront.view.adapter.VVpVRy
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(SmartRemainderAdapter.onItemClosed$lambda$3(arrayList, position, (Item) obj));
            }
        };
        arrayList.removeIf(new Predicate() { // from class: net.one97.storefront.view.adapter.SFMiYa
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return SmartRemainderAdapter.onItemClosed$lambda$4(function1, obj);
            }
        });
        setItem(arrayList, getView());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onItemClosed$lambda$3(ArrayList arrayList, int i10, Item it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        String strUniqueId = RecoUtilsKt.uniqueId(it2);
        Object obj = arrayList.get(i10);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return Intrinsics.areEqual(strUniqueId, RecoUtilsKt.uniqueId((Item) obj));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onItemClosed$lambda$4(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    private final void setGaData(int position) {
        Item item;
        if (this.itemList.isEmpty() || this.itemList.size() <= position) {
            return;
        }
        View view = getView();
        if ((view != null ? view.getGaData() : null) == null || (item = (Item) CollectionsKt.getOrNull(this.itemList, position)) == null) {
            return;
        }
        View view2 = getView();
        item.setGaData(view2 != null ? view2.getGaData() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setItem$lambda$8(Ref.BooleanRef booleanRef, ArrayList arrayList, Ref.BooleanRef booleanRef2, SmartRemainderAdapter smartRemainderAdapter, Parcelable parcelable) {
        RecyclerView recyclerView;
        RecyclerView.VI3TfJlk layoutManager;
        if (booleanRef.element) {
            smartRemainderAdapter.itemList.clear();
            smartRemainderAdapter.itemList.addAll(arrayList);
        }
        if (booleanRef2.element || smartRemainderAdapter.firstVisibleItemPosition() != 0 || parcelable == null || (recyclerView = smartRemainderAdapter.recyclerView) == null || (layoutManager = recyclerView.getLayoutManager()) == null) {
            return;
        }
        layoutManager.onRestoreInstanceState(parcelable);
    }

    public final void fireCustomActionEvent(String action, String label, String value, Item item) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(item, "item");
        if (StringsKt.equals(item.getItemType(), ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON, true)) {
            View view = getView();
            Long id2 = view != null ? view.getId() : null;
            View view2 = getView();
            strValueOf = id2 + "_" + (view2 != null ? view2.getViewItemViewId() : null);
        } else {
            View view3 = getView();
            strValueOf = String.valueOf(view3 != null ? view3.getId() : null);
        }
        String str = strValueOf;
        GaHandler gaHandler = GaHandler.getInstance();
        String type = null;
        String verticalName = item.getVerticalName();
        String screenName = item.getScreenName();
        View view4 = getView();
        if (view4 != null) {
            type = view4.getType();
        }
        gaHandler.sendRecoPulseEvent(verticalName, screenName, value, label, action, type, str, item.getItemType(), item.getmId(), item.getmTitle(), item.getCtVariantId(), item.getmGaCategory(), item.getStorefrontUiType(), item.getDataType(), "");
    }

    public final int getActualCount() {
        return this.itemList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        if (this.itemList.isEmpty()) {
            return 0;
        }
        return Math.min(this.maxValue, this.itemList.size());
    }

    public final ArrayList<Item> getItemList() {
        return this.itemList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0058, code lost:
    
        return r3.VIEWTYPE_RECO;
     */
    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int getItemViewType(int r4) {
        /*
            r3 = this;
            java.util.ArrayList<net.one97.storefront.modal.sfcommon.Item> r0 = r3.itemList
            java.lang.Object r4 = kotlin.collections.CollectionsKt.getOrNull(r0, r4)
            net.one97.storefront.modal.sfcommon.Item r4 = (net.one97.storefront.modal.sfcommon.Item) r4
            if (r4 == 0) goto L1c
            java.lang.String r4 = r4.getItemType()
            if (r4 == 0) goto L1c
            java.util.Locale r0 = java.util.Locale.ROOT
            java.lang.String r4 = r4.toLowerCase(r0)
            java.lang.String r0 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            goto L1d
        L1c:
            r4 = 0
        L1d:
            java.lang.String r0 = "recco"
            boolean r1 = r0.equals(r4)
            if (r1 == 0) goto L31
            java.util.ArrayList<net.one97.storefront.modal.sfcommon.Item> r1 = r3.itemList
            int r1 = r1.size()
            r2 = 1
            if (r1 > r2) goto L31
            int r4 = r3.VIEWTYPE_RECO_SMALL
            return r4
        L31:
            if (r4 == 0) goto L65
            int r1 = r4.hashCode()
            r2 = 3226745(0x313c79, float:4.521633E-39)
            if (r1 == r2) goto L59
            r2 = 108388604(0x675e0fc, float:4.624467E-35)
            if (r1 == r2) goto L50
            r0 = 687908584(0x2900a6e8, float:2.8566478E-14)
            if (r1 == r0) goto L47
            goto L65
        L47:
            java.lang.String r0 = "otp_recco"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L56
            goto L65
        L50:
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L65
        L56:
            int r4 = r3.VIEWTYPE_RECO
            return r4
        L59:
            java.lang.String r0 = "icon"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L62
            goto L65
        L62:
            int r4 = r3.VIEWTYPE_ICON
            return r4
        L65:
            int r4 = r3.VIEWTYPE_RECO
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.storefront.view.adapter.SmartRemainderAdapter.getItemViewType(int):int");
    }

    public final int getMaxValue() {
        return this.maxValue;
    }

    public final void handleDeeplink(android.view.View itemView, Item item, int position) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(item, "item");
        DeeplLinkHandler.Companion.handleDeepLink$default(DeeplLinkHandler.INSTANCE, item, position, this.gaHandler, item.getGaData(), CustomActionHelper.INSTANCE.getHostActivity(itemView.getContext(), this.customAction), null, 32, null);
    }

    public final boolean isPeakinMode() {
        View view;
        MetaLayout metaLayout;
        View view2 = getView();
        return Intrinsics.areEqual(view2 != null ? view2.getType() : null, ViewHolderFactory.TYPE_SCROLL_REMINDER) && (view = getView()) != null && (metaLayout = view.getmMetaLayout()) != null && metaLayout.isPeakin();
    }

    @Override // net.one97.storefront.customviews.RecoBottomSheetFragment.OnDismissActionListener
    public void onActionPressed(int pos) {
        onItemClosed(pos);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.recyclerView = recyclerView;
        super.onAttachedToRecyclerView(recyclerView);
    }

    public final void setItem(final ArrayList<Item> mItems, View view) {
        String type;
        RecyclerView recyclerView;
        RecyclerView.VI3TfJlk layoutManager;
        RecyclerView.JmXmcSi recycledViewPool;
        RecyclerView.JmXmcSi recycledViewPool2;
        MetaLayout metaLayout;
        RecyclerView.JmXmcSi recycledViewPool3;
        MetaLayout metaLayout2;
        Intrinsics.checkNotNullParameter(mItems, "mItems");
        int size = mItems.size();
        Parcelable parcelableOnSaveInstanceState = null;
        boolean z10 = Intrinsics.areEqual(view != null ? view.getType() : null, ViewHolderFactory.TYPE_SCROLL_REMINDER) && (metaLayout2 = view.getmMetaLayout()) != null && metaLayout2.isPeakin() && (this.previousItemCount <= 1) != (size <= 1);
        this.previousItemCount = size;
        if (z10) {
            this.itemWidth = -1;
            RecyclerView recyclerView2 = this.recyclerView;
            if (recyclerView2 != null && (recycledViewPool3 = recyclerView2.getRecycledViewPool()) != null) {
                recycledViewPool3.eLbhX59K();
            }
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (StringsKt.equals(ViewHolderFactory.TYPE_SCROLL_REMINDER, view != null ? view.getType() : null, true)) {
            boolean z11 = (view == null || (metaLayout = view.getmMetaLayout()) == null || !metaLayout.isPeakin()) ? false : true;
            Boolean bool = this.lastBoundScrollReminderWasPeakin;
            if (bool != null && !Intrinsics.areEqual(bool, Boolean.valueOf(z11))) {
                this.itemWidth = -1;
                RecyclerView recyclerView3 = this.recyclerView;
                if (recyclerView3 != null && (recycledViewPool2 = recyclerView3.getRecycledViewPool()) != null) {
                    recycledViewPool2.eLbhX59K();
                }
                booleanRef.element = true;
            }
            this.lastBoundScrollReminderWasPeakin = Boolean.valueOf(z11);
            this.itemWidth = -1;
            RecyclerView recyclerView4 = this.recyclerView;
            if (recyclerView4 != null && (recycledViewPool = recyclerView4.getRecycledViewPool()) != null) {
                recycledViewPool.eLbhX59K();
            }
        } else {
            this.lastBoundScrollReminderWasPeakin = null;
        }
        try {
            RecyclerView recyclerView5 = this.recyclerView;
            if (recyclerView5 != null && (layoutManager = recyclerView5.getLayoutManager()) != null) {
                parcelableOnSaveInstanceState = layoutManager.onSaveInstanceState();
            }
        } catch (NullPointerException e10) {
            LogUtils.e("SmartRemainderAdapter", "Error saving RecyclerView layout state", e10);
        }
        if (!booleanRef.element && (recyclerView = this.recyclerView) != null) {
            recyclerView.setItemAnimator(new androidx.recyclerview.widget.HicDZW());
        }
        final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        if (view != null && (type = view.getType()) != null && type.equals(ViewHolderFactory.TYPE_RECO_RECHARGE) && !view.isViewExpanded()) {
            ArrayList arrayList = new ArrayList();
            this.itemList.clear();
            this.itemList.addAll(mItems);
            if (mItems.size() > 3) {
                arrayList.addAll(mItems.subList(0, 3));
            } else {
                arrayList.addAll(mItems);
            }
            booleanRef2.element = true;
            mItems.clear();
            mItems.addAll(arrayList);
        }
        if (!booleanRef2.element) {
            this.itemList.clear();
            this.itemList.addAll(mItems);
        }
        final Parcelable parcelable = parcelableOnSaveInstanceState;
        updateItems(mItems, view, new Runnable() { // from class: net.one97.storefront.view.adapter.U080F
            @Override // java.lang.Runnable
            public final void run() {
                SmartRemainderAdapter.setItem$lambda$8(booleanRef2, mItems, booleanRef, this, parcelable);
            }
        });
        if (mItems.isEmpty()) {
            this.itemList.clear();
        }
    }

    public final void setItemList(ArrayList<Item> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.itemList = arrayList;
    }

    public final void setMaxValue(int maxValue) {
        this.maxValue = maxValue;
    }

    private final int firstVisibleItemPosition() {
        RecyclerView recyclerView = this.recyclerView;
        RecyclerView.VI3TfJlk layoutManager = recyclerView != null ? recyclerView.getLayoutManager() : null;
        Intrinsics.checkNotNull(layoutManager, COsHXoE.BFRTwxQzraMp);
        return ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.GMtmhHQ gMtmhHQ, int i10, List list) {
        onBindViewHolder((SmartReccoItem) gMtmhHQ, i10, (List<Object>) list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public SmartReccoItem onCreateViewHolder(ViewGroup parent, int viewType) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(parent, "parent");
        View view = getView();
        int i10 = -1;
        if (ViewHolderFactory.isReminderFamilyType(view != null ? view.getType() : null) && this.itemWidth == -1) {
            this.itemWidth = (!isPeakinMode() || this.itemList.size() <= 1) ? calculateItemWidthForReco(parent) : WidgetUtil.calculateScrollReminderPeakinItemWidthPx(this.parentRV, parent, p497q7.LNd998w.osx7Pl0E(12), 0);
        }
        View view2 = getView();
        String str = StringsKt.equals(ViewHolderFactory.TYPE_SCROLL_REMINDER, view2 != null ? view2.getType() : null, true) ? ViewHolderFactory.TYPE_SCROLL_REMINDER : null;
        int i11 = this.VIEWTYPE_RECO_SMALL;
        String str2 = SFConstants.RECCO_TYPE;
        if (viewType == i11 || viewType == this.VIEWTYPE_RECO) {
            Map<String, Integer> map = ItemViewHolderFactory.VIEW_TYPE_CHILD_HOLDER_MAP;
            if (str != null) {
                str2 = str;
            }
            Integer num = map.get(str2);
            Intrinsics.checkNotNull(num);
            iIntValue = num.intValue();
            if (StringUtils.isEmpty(str)) {
                i10 = this.itemWidth;
            } else if (isPeakinMode() && this.itemList.size() > 1) {
                i10 = this.itemWidth;
            }
        } else if (viewType == this.VIEWTYPE_ICON) {
            Integer num2 = ItemViewHolderFactory.VIEW_TYPE_CHILD_HOLDER_MAP.get(ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON);
            Intrinsics.checkNotNull(num2);
            iIntValue = num2.intValue();
        } else {
            Integer num3 = ItemViewHolderFactory.VIEW_TYPE_CHILD_HOLDER_MAP.get(SFConstants.RECCO_TYPE);
            Intrinsics.checkNotNull(num3);
            iIntValue = num3.intValue();
            i10 = this.itemWidth;
        }
        int i12 = i10;
        boolean z10 = viewType == this.VIEWTYPE_RECO_SMALL;
        androidx.databinding.VI3TfJlk viewBinding = DataBindingUtils.getViewBinding(parent, iIntValue);
        Intrinsics.checkNotNullExpressionValue(viewBinding, "getViewBinding(...)");
        SmartReccoItem smartReccoItem = new SmartReccoItem(viewBinding, this.gaHandler, this.customAction, i12, this.storefrontUiType);
        smartReccoItem.setSingleReminderCase(z10);
        return smartReccoItem;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(final SmartReccoItem holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        setGaData(position);
        this.itemList.get(position).setItemListSize(this.itemList.size());
        Item item = this.itemList.get(position);
        Intrinsics.checkNotNullExpressionValue(item, "get(...)");
        holder.bindItem(item, getView(), position);
        View view = getView();
        if (view != null && view.isViewExpanded() && !view.isViewAlreadyExpanded()) {
            if (position > 3) {
                holder.itemView.setAlpha(0.0f);
                holder.itemView.setVisibility(8);
            }
            holder.startOpenAnimation(3, this.layoutManager, view);
        }
        RecoRvClick recoRvClick = new RecoRvClick() { // from class: net.one97.storefront.view.adapter.SmartRemainderAdapter$onBindViewHolder$clickListener$1
            @Override // net.one97.storefront.view.actions.RecoRvClick
            public void onItemClick(android.view.View itemView, int position2) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                if (position2 >= 0 && position2 < this.this$0.getItemCount()) {
                    SmartRemainderAdapter smartRemainderAdapter = this.this$0;
                    Item item2 = smartRemainderAdapter.getItemList().get(position2);
                    Intrinsics.checkNotNullExpressionValue(item2, "get(...)");
                    smartRemainderAdapter.handleDeeplink(itemView, item2, position2);
                    return;
                }
                DebugToastUtils.INSTANCE.showDebugToast("Reco Click not fired " + position2 + " " + this.this$0.getItemCount());
            }

            @Override // net.one97.storefront.view.actions.RecoRvClick
            public void onItemLongClick(int position2, boolean isOptionClick) {
                List<DismissRecoAction> dismissActions;
                if (position2 == -1 || this.this$0.getItemList().isEmpty() || position2 >= this.this$0.getItemList().size()) {
                    return;
                }
                SmartRemainderAdapter smartRemainderAdapter = this.this$0;
                String str = isOptionClick ? SFConstants.REMINDER_OPTIONS_CLICKED : SFConstants.REMINDER_LONG_PRESS;
                Item item2 = smartRemainderAdapter.getItemList().get(position2);
                Intrinsics.checkNotNullExpressionValue(item2, "get(...)");
                smartRemainderAdapter.fireCustomActionEvent(str, null, null, item2);
                if (Intrinsics.areEqual(this.this$0.getItemList().get(position2).getItemType(), ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON) || (dismissActions = this.this$0.getItemList().get(position2).getDismissActions()) == null || dismissActions.isEmpty()) {
                    return;
                }
                RecoUtils recoUtils = new RecoUtils();
                Context context = holder.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                ArrayList<Item> itemList = this.this$0.getItemList();
                SmartRemainderAdapter smartRemainderAdapter2 = this.this$0;
                recoUtils.openDismissalBottomSheet(context, itemList, position2, smartRemainderAdapter2, smartRemainderAdapter2.customAction);
            }
        };
        Item item2 = this.itemList.get(position);
        Intrinsics.checkNotNullExpressionValue(item2, "get(...)");
        holder.setTitle(item2);
        Item item3 = this.itemList.get(position);
        Intrinsics.checkNotNullExpressionValue(item3, "get(...)");
        holder.setItemSubtitle(item3);
        holder.adjustSubtitleMaxWidth();
        holder.onClick(recoRvClick, holder);
        holder.setupCrossButton(new Function1() { // from class: net.one97.storefront.view.adapter.VI3TfJlk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SmartRemainderAdapter.onBindViewHolder$lambda$2(this.njNibPNp, holder, ((Integer) obj).intValue());
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:8:0x002c  */
    public void onBindViewHolder(SmartReccoItem holder, int position, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (!payloads.isEmpty() && (payloads.get(0) instanceof Bundle)) {
            Object obj = payloads.get(0);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.os.Bundle");
            if (!((Bundle) obj).getBoolean(SFConstants.IS_GA_ONLY)) {
                super.onBindViewHolder((RecyclerView.GMtmhHQ) holder, position, payloads);
            }
        } else {
            super.onBindViewHolder((RecyclerView.GMtmhHQ) holder, position, payloads);
        }
        if (this.itemList.size() > position) {
            Item item = this.itemList.get(position);
            Intrinsics.checkNotNullExpressionValue(item, "get(...)");
            holder.sendGa(item, position);
        }
    }
}
