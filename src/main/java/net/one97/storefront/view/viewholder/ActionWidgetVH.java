package net.one97.storefront.view.viewholder;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import net.one97.storefront.client.SFCacheDataType;
import net.one97.storefront.client.SFVerticalCacheData;
import net.one97.storefront.client.menusheet.adapter.SFMenuAdapter;
import net.one97.storefront.client.menusheet.model.SFActionModel;
import net.one97.storefront.client.menusheet.model.SFMenuModel;
import net.one97.storefront.client.menusheet.viewmodel.SFSharedMenuVM;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.databinding.LytRootActionWidgetBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFCacheUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.view.customviews.CustomMenuView;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 92\u00020\u0001:\u00019B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u0014\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002J\u0012\u0010\u0018\u001a\u00020\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\rH\u0014J\u001a\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002J&\u0010\u001b\u001a\u00020\u00152\u0014\u0010\u001c\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0012\u0004\u0012\u00020\u001f0\u001d2\u0006\u0010 \u001a\u00020!H\u0002J\u001a\u0010\"\u001a\u00020\u00152\b\u0010#\u001a\u0004\u0018\u00010\u001e2\u0006\u0010$\u001a\u00020\u001fH\u0016J\"\u0010%\u001a\u00020\u00152\b\u0010#\u001a\u0004\u0018\u00010\u001e2\u0006\u0010$\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0014J&\u0010&\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0012\u0004\u0012\u00020\u001f0\u001d2\u0006\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010'\u001a\u00020(2\u0006\u0010\u0019\u001a\u00020\rH\u0002J\u001e\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00170*2\u000e\u0010+\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010,H\u0002J\u0012\u0010-\u001a\u00020\u00172\b\u0010.\u001a\u0004\u0018\u00010/H\u0002J\f\u00100\u001a\u00020(*\u00020\rH\u0002J\u0010\u00101\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\rH\u0002J\u001a\u00102\u001a\u00020\u00152\b\u0010#\u001a\u0004\u0018\u00010\u001e2\u0006\u0010 \u001a\u00020!H\u0014J\u0011\u00103\u001a\u00020!*\u00020\u001eH\u0000¢\u0006\u0002\b4J\u0019\u00105\u001a\u00020\u0015*\u00020\u001e2\u0006\u00106\u001a\u00020!H\u0000¢\u0006\u0002\b7J\f\u00108\u001a\u00020!*\u00020\u0017H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011¨\u0006:"}, d2 = {"Lnet/one97/storefront/view/viewholder/ActionWidgetVH;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "viewBinding", "Lnet/one97/storefront/databinding/LytRootActionWidgetBinding;", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "<init>", "(Lnet/one97/storefront/databinding/LytRootActionWidgetBinding;Landroidx/fragment/app/FragmentManager;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "currentView", "Lnet/one97/storefront/modal/sfcommon/View;", "fragmentTag", "", "getFragmentTag", "()Ljava/lang/String;", "fragmentTag$delegate", "Lkotlin/Lazy;", "handleActionItemImpression", "", "actionModel", "Lnet/one97/storefront/client/menusheet/model/SFActionModel;", "doBinding", SFConstants.VIEW, "handleActionItemClick", "handleToggle", "itemInfo", "Lkotlin/Pair;", "Lnet/one97/storefront/modal/sfcommon/Item;", "", "toggleValue", "", "handleDeepLink", TooltipItemAddressModel.TYPE_ITEM, "position", "handleToggleClick", "getItemForTag", "constructMenuModel", "Lnet/one97/storefront/client/menusheet/model/SFMenuModel;", "constructActionItems", "Ljava/util/ArrayList;", "items", "", "constructCancelItem", "propertiesMap", "Lnet/one97/storefront/modal/sfcommon/SFJsonObject;", "getMenuModel", "sendCustomEventForCancelButton", "sendToggleEventToClientApp", "isDefaultToggleValue", "isDefaultToggleValue$storefront_release", "setDefaultToggle", "flag", "setDefaultToggle$storefront_release", "isToggleType", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ActionWidgetVH extends ClickableRVChildViewHolder {
    public static final String MENU_MODEL_KEY = "menu_model_key";
    public static final String TAG_CANCEL_BUTTON = "cancel_button_tag";
    private View currentView;
    private final FragmentManager fragmentManager;

    /* JADX INFO: renamed from: fragmentTag$delegate, reason: from kotlin metadata */
    private final Lazy fragmentTag;
    private final LytRootActionWidgetBinding viewBinding;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lnet/one97/storefront/view/viewholder/ActionWidgetVH$Companion;", "", "<init>", "()V", "TAG_CANCEL_BUTTON", "", "MENU_MODEL_KEY", "logMsg", "", "msg", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void logMsg(String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            LogUtils.d(Reflection.getOrCreateKotlinClass(ActionWidgetVH.class).getSimpleName(), msg);
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActionWidgetVH(LytRootActionWidgetBinding viewBinding, FragmentManager fragmentManager, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(viewBinding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        this.viewBinding = viewBinding;
        this.fragmentManager = fragmentManager;
        this.fragmentTag = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.view.viewholder.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ActionWidgetVH.fragmentTag_delegate$lambda$0(this.njNibPNp);
            }
        });
        Context context = viewBinding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CustomMenuView customMenuView = new CustomMenuView(context, null, 0, 6, null);
        customMenuView.setCustomAction(customAction);
        ViewGroup.LayoutParams layoutParams = customMenuView.getDismissCancel().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.bottomMargin = 0;
        customMenuView.getDismissCancel().setLayoutParams(marginLayoutParams);
        viewBinding.llRoot.addView(customMenuView);
    }

    private final ArrayList<SFActionModel> constructActionItems(List<? extends Item> items) {
        String str;
        ArrayList<SFActionModel> arrayList = new ArrayList<>();
        if (items != null) {
            for (Item item : items) {
                String str2 = item.getmImageUrl();
                if ((str2 != null && str2.length() != 0) || ((str = item.getmName()) != null && str.length() != 0)) {
                    String str3 = item.getmImageUrl();
                    if (str3 == null) {
                        str3 = "";
                    }
                    String str4 = item.getmName();
                    SFActionModel sFActionModel = new SFActionModel(str3, str4 != null ? str4 : "", item.getmId(), item.getItemType());
                    SFJsonObject customProperties = item.getCustomProperties();
                    sFActionModel.setToggleValue(customProperties != null ? Boolean.valueOf(customProperties.getBoolean("toggleDef")) : null);
                    sFActionModel.setToggleTag(item.getTag());
                    arrayList.add(sFActionModel);
                }
            }
        }
        return arrayList;
    }

    private final SFActionModel constructCancelItem(SFJsonObject propertiesMap) {
        String string;
        String string2;
        if (propertiesMap == null || (string = propertiesMap.getString("cancelIcon")) == null) {
            string = "";
        }
        if (propertiesMap == null || (string2 = propertiesMap.getString("cancelText")) == null) {
            string2 = "Cancel";
        }
        return new SFActionModel(string, string2, "cancel_button_tag");
    }

    private final SFMenuModel constructMenuModel(View view) {
        ArrayList<SFActionModel> arrayListConstructActionItems = constructActionItems(view.getItems());
        SFActionModel sFActionModelConstructCancelItem = constructCancelItem(view.getPropertiesMap());
        String fragmentTag = getFragmentTag();
        MetaLayout metaLayout = view.getmMetaLayout();
        return new SFMenuModel(arrayListConstructActionItems, sFActionModelConstructCancelItem, fragmentTag, metaLayout != null ? metaLayout.getBgColor() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit doBinding$lambda$4$lambda$3(ActionWidgetVH actionWidgetVH, SFActionModel action) {
        Intrinsics.checkNotNullParameter(action, "action");
        View view = null;
        if (action.getIsImpression()) {
            View view2 = actionWidgetVH.currentView;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentView");
            } else {
                view = view2;
            }
            actionWidgetVH.handleActionItemImpression(view, action);
        } else {
            View view3 = actionWidgetVH.currentView;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentView");
            } else {
                view = view3;
            }
            actionWidgetVH.handleActionItemClick(view, action);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String fragmentTag_delegate$lambda$0(ActionWidgetVH actionWidgetVH) {
        return String.valueOf(actionWidgetVH.hashCode());
    }

    private final String getFragmentTag() {
        return (String) this.fragmentTag.getValue();
    }

    private final Pair<Item, Integer> getItemForTag(View view, SFActionModel actionModel) {
        List<Item> items = view.getItems();
        String meta = actionModel.getMeta();
        int i10 = -1;
        Item item = null;
        if (items != null) {
            int i11 = 0;
            for (Object obj : items) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Item item2 = (Item) obj;
                String str = item2.getmId();
                if (str != null && str.equals(meta)) {
                    i10 = i11;
                    item = item2;
                }
                i11 = i12;
            }
        }
        if (item != null) {
            setDefaultToggle$storefront_release(item, actionModel.getIsToggleFromDefault());
        }
        return new Pair<>(item, Integer.valueOf(i10));
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0041  */
    /* JADX WARN: Instruction removed from duplicated block: B:15:0x0041, please report this as an issue */
    private final SFMenuModel getMenuModel(View view) {
        String fragmentTag;
        Companion companion = INSTANCE;
        companion.logMsg("getMenuModel called");
        if (view.getStateMap().containsKey(MENU_MODEL_KEY) && (view.getStateMap().get(MENU_MODEL_KEY) instanceof SFMenuModel)) {
            Object obj = view.getStateMap().get(MENU_MODEL_KEY);
            SFMenuModel sFMenuModel = obj instanceof SFMenuModel ? (SFMenuModel) obj : null;
            if (sFMenuModel != null && (fragmentTag = sFMenuModel.getFragmentTag()) != null && !fragmentTag.equals(getFragmentTag())) {
                SFMenuModel sFMenuModelConstructMenuModel = constructMenuModel(view);
                view.getStateMap().put(MENU_MODEL_KEY, sFMenuModelConstructMenuModel);
                companion.logMsg("getMenuModel creating new model, fragmentTag=" + sFMenuModelConstructMenuModel.getFragmentTag());
            }
        } else {
            SFMenuModel sFMenuModelConstructMenuModel2 = constructMenuModel(view);
            view.getStateMap().put(MENU_MODEL_KEY, sFMenuModelConstructMenuModel2);
            companion.logMsg("getMenuModel creating new model, fragmentTag=" + sFMenuModelConstructMenuModel2.getFragmentTag());
        }
        Object obj2 = view.getStateMap().get(MENU_MODEL_KEY);
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type net.one97.storefront.client.menusheet.model.SFMenuModel");
        return (SFMenuModel) obj2;
    }

    private final void handleActionItemClick(View view, SFActionModel actionModel) {
        String fragmentTag;
        if (actionModel == null || (fragmentTag = actionModel.getFragmentTag()) == null || !fragmentTag.equals(getFragmentTag())) {
            Companion companion = INSTANCE;
            companion.logMsg("Action model is null or fragment tag does not match");
            String fragmentTag2 = actionModel != null ? actionModel.getFragmentTag() : null;
            companion.logMsg("Fragment Tag is " + fragmentTag2 + " , fragment tag " + getFragmentTag());
            return;
        }
        String meta = actionModel.getMeta();
        if (meta != null && meta.equals("cancel_button_tag")) {
            INSTANCE.logMsg("Cancel button clicked");
            sendCustomEventForCancelButton(view);
            Item item = new Item();
            item.setTag("cancel_button_tag");
            item.getStateMap().put(SFConstants.DUMMY_ITEM, Boolean.TRUE);
            handleDeepLink(item, -1);
            return;
        }
        if (!isToggleType(actionModel)) {
            Pair<Item, Integer> itemForTag = getItemForTag(view, actionModel);
            if (itemForTag.getFirst() == null || itemForTag.getSecond().intValue() == -1) {
                return;
            }
            handleDeepLink(itemForTag.getFirst(), itemForTag.getSecond().intValue());
            return;
        }
        INSTANCE.logMsg("Toggle action clicked: " + actionModel.getToggleValue());
        Pair<Item, Integer> itemForTag2 = getItemForTag(view, actionModel);
        Boolean toggleValue = actionModel.getToggleValue();
        handleToggle(itemForTag2, toggleValue != null ? toggleValue.booleanValue() : false);
    }

    private final void handleActionItemImpression(View currentView, SFActionModel actionModel) {
        String fragmentTag;
        if (actionModel == null || (fragmentTag = actionModel.getFragmentTag()) == null || !fragmentTag.equals(getFragmentTag())) {
            return;
        }
        String meta = actionModel.getMeta();
        if (meta != null && meta.equals("cancel_button_tag")) {
            INSTANCE.logMsg("Cancel button Shown");
            Item item = new Item();
            item.setTag("cancel_button_tag");
            handleGAImpression(item, -1);
            return;
        }
        Pair<Item, Integer> itemForTag = getItemForTag(currentView, actionModel);
        if (itemForTag.getFirst() == null || itemForTag.getSecond().intValue() == -1) {
            return;
        }
        Item first = itemForTag.getFirst();
        Intrinsics.checkNotNull(first);
        Item item2 = first;
        if (isToggleType(actionModel)) {
            item2.setEventLabelGA(Intrinsics.areEqual(actionModel.getToggleValue(), Boolean.TRUE) ? "default_on" : "default_off");
        }
        handleGAImpression(item2, itemForTag.getSecond().intValue());
    }

    private final void handleToggle(Pair<? extends Item, Integer> itemInfo, boolean toggleValue) {
        if (itemInfo.getFirst() == null || itemInfo.getSecond().intValue() == -1) {
            INSTANCE.logMsg("Item for toggle action not found");
            return;
        }
        Companion companion = INSTANCE;
        Item first = itemInfo.getFirst();
        String str = first != null ? first.getmName() : null;
        companion.logMsg("Toggle action for item: " + str + " at position: " + itemInfo.getSecond());
        handleToggleClick(itemInfo.getFirst(), itemInfo.getSecond().intValue(), toggleValue);
    }

    private final boolean isToggleType(SFActionModel sFActionModel) {
        return SFMenuAdapter.ITEM_TYPE_TOGGLE_STRING.equals(sFActionModel.getType());
    }

    private final void sendCustomEventForCancelButton(View view) {
        HashMap<String, Object> map = new HashMap<>();
        map.put(GAUtil.EVENT, "custom_event");
        String verticalName = view.getVerticalName();
        if (verticalName == null) {
            verticalName = "default";
        }
        map.put("vertical_name", verticalName);
        String gaKey = view.getGaKey();
        map.put("screenName", gaKey != null ? gaKey : "default");
        map.put("event_action", "action_sheet_cancel_clicked");
        Object id2 = view.getId();
        if (id2 == null) {
            id2 = "";
        }
        map.put("view_id", id2);
        String storefrontId = view.getStorefrontId();
        map.put(GAUtil.STOREFRONT_ID, storefrontId != null ? storefrontId : "");
        map.put("event_label", view.getPropertiesMap().getOrDefault("cancelText", "Cancel").toString());
        Context context = SFArtifact.getInstance().getContext();
        if (context != null) {
            SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, context);
        }
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(View view) {
        super.doBinding(view);
        if (view == null) {
            INSTANCE.logMsg("View is null, cannot bind");
            return;
        }
        this.currentView = view;
        SFMenuModel menuModel = getMenuModel(view);
        android.view.View childAt = this.viewBinding.llRoot.getChildAt(0);
        CustomMenuView customMenuView = childAt instanceof CustomMenuView ? (CustomMenuView) childAt : null;
        if (customMenuView != null) {
            CustomActionHelper customActionHelper = CustomActionHelper.INSTANCE;
            Activity hostActivity = customActionHelper.getHostActivity(this.viewBinding.getRoot().getContext(), getmCustomAction());
            Intrinsics.checkNotNull(hostActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            androidx.lifecycle.AfGFIA actionLiveData = ((SFSharedMenuVM) new androidx.lifecycle.KpPYc30((FragmentActivity) hostActivity).eszJ2B0a(SFSharedMenuVM.class)).getActionLiveData();
            Activity hostActivity2 = customActionHelper.getHostActivity(this.viewBinding.getRoot().getContext(), getmCustomAction());
            Intrinsics.checkNotNull(hostActivity2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            customMenuView.setupMenu(menuModel, actionLiveData, (FragmentActivity) hostActivity2, new Function1() { // from class: net.one97.storefront.view.viewholder.AAnYcst
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ActionWidgetVH.doBinding$lambda$4$lambda$3(this.njNibPNp, (SFActionModel) obj);
                }
            });
            customMenuView.getDismissCancel().setText(menuModel.getCancelModel().getText());
        }
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder
    public void handleDeepLink(Item item, int position) {
        super.handleDeepLink(item, position);
        INSTANCE.logMsg("handleDeepLink called with item: " + (item != null ? item.getmName() : null) + " and position: " + position);
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder
    public void handleToggleClick(Item item, int position, boolean toggleValue) {
        if (item != null) {
            if (!isDefaultToggleValue$storefront_release(item)) {
                INSTANCE.logMsg("Running click handling for " + item.getmName());
                item.setEventLabelGA(toggleValue ? "clicked_on" : "clicked_off");
                super.handleToggleClick(item, position, toggleValue);
                return;
            }
            LogUtils.d("ActionWidgetVH", "Toggle click for item: " + item.getmName() + " with default value: " + toggleValue + " only notifying vertical");
            notifyVerticalForClick(item, position, toggleValue);
        }
    }

    public final boolean isDefaultToggleValue$storefront_release(Item item) {
        Intrinsics.checkNotNullParameter(item, "<this>");
        return SFUtils.INSTANCE.parseObject(item.getStateMap().get("default_toggle_value"));
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder
    public void sendToggleEventToClientApp(Item item, boolean toggleValue) {
        if (item != null) {
            SFJsonObject customProperties = item.getCustomProperties();
            if (customProperties == null || !customProperties.getBoolean("save_in_sf")) {
                super.sendToggleEventToClientApp(item, toggleValue);
                return;
            }
            INSTANCE.logMsg("Toggle event saving details for item: " + item.getmName() + " with value: " + toggleValue);
            SFCacheUtils.Companion companion = SFCacheUtils.INSTANCE;
            String tag = item.getTag();
            Intrinsics.checkNotNullExpressionValue(tag, "getTag(...)");
            companion.updateVerticalData(new SFVerticalCacheData(tag, new SFCacheDataType.BooleanTypeSF(toggleValue), true));
        }
    }

    public final void setDefaultToggle$storefront_release(Item item, boolean z10) {
        Intrinsics.checkNotNullParameter(item, "<this>");
        HashMap<Object, Object> stateMap = item.getStateMap();
        Intrinsics.checkNotNullExpressionValue(stateMap, "getStateMap(...)");
        stateMap.put("default_toggle_value", Boolean.valueOf(z10));
    }
}
