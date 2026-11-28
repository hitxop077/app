package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.databinding.ItemSmartStatus4xnBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.LevelUpUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.adapter.SmartStatus4xnAdapter;
import net.one97.storefront.view.viewbindings.CommonViewBindings;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010#\u001a\u00020$H\u0016J(\u0010%\u001a\u00020 2\u0006\u0010&\u001a\u00020\"2\u0006\u0010'\u001a\u00020$2\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010)H\u0002J,\u0010*\u001a\u00020 2\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010)2\b\u0010+\u001a\u0004\u0018\u00010,2\b\u0010-\u001a\u0004\u0018\u00010,H\u0002J\u001f\u0010.\u001a\u00020 2\b\u0010/\u001a\u0004\u0018\u00010$2\u0006\u0010#\u001a\u00020$H\u0002¢\u0006\u0002\u00100J\u0010\u00101\u001a\u00020 2\u0006\u0010#\u001a\u00020$H\u0002J\u0016\u00102\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u00103\u001a\u00020$J\u001a\u00104\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\b\u00105\u001a\u0004\u0018\u00010\u000bH\u0002J\u0010\u00106\u001a\u00020$2\b\u00105\u001a\u0004\u0018\u00010\u000bJ\u0010\u00107\u001a\u00020 2\u0006\u00108\u001a\u00020$H\u0002J\u001f\u00109\u001a\u00020 2\u0006\u0010&\u001a\u00020\"2\n\b\u0002\u0010:\u001a\u0004\u0018\u00010;¢\u0006\u0002\u0010<J\u0010\u0010=\u001a\u00020 2\u0006\u0010&\u001a\u00020\"H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001bX\u0082D¢\u0006\u0002\n\u0000¨\u0006>"}, d2 = {"Lnet/one97/storefront/view/viewholder/SmartStatus4xnItemsVH;", "Lnet/one97/storefront/view/viewholder/SFItemRVViewHolder;", "binding", "Lnet/one97/storefront/databinding/ItemSmartStatus4xnBinding;", "gaHandlerListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "itemClickListener", "Lnet/one97/storefront/view/viewholder/OnItemClickListener;", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "<init>", "(Lnet/one97/storefront/databinding/ItemSmartStatus4xnBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;Lnet/one97/storefront/view/viewholder/OnItemClickListener;Lnet/one97/storefront/modal/sfcommon/View;Landroidx/recyclerview/widget/RecyclerView;)V", "getBinding", "()Lnet/one97/storefront/databinding/ItemSmartStatus4xnBinding;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "getView", "()Lnet/one97/storefront/modal/sfcommon/View;", "setView", "(Lnet/one97/storefront/modal/sfcommon/View;)V", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "GRADIENT_COMPLETE", "", "GRADIENT_INCOMPLETE", "COMPLETED_COLOR", "INCOMPLETE_COLOR", "bindItem", "", "data", "Lnet/one97/storefront/modal/sfcommon/Item;", "position", "", "handleProgress", TooltipItemAddressModel.TYPE_ITEM, "currPos", "itemList", "", "updateProgress", "completedColorLeftIntArray", "", "incompletedColorLeftIntArray", "updateLastItemProgress", p497q7.SFMiYa.EXTRA_INTENT_ITEM_COUNT, "(Ljava/lang/Integer;I)V", "updateFirstItemProgress", "handleHighlight", "pos", "checkForHighlight", "updatedView", "getPos", "setMargins", "margin", "handleItemClick", "isDefault", "", "(Lnet/one97/storefront/modal/sfcommon/Item;Ljava/lang/Boolean;)V", "fireCustomPulseEventOnCompletedTask", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SmartStatus4xnItemsVH extends SFItemRVViewHolder {
    public static final int $stable = 8;
    private final String COMPLETED_COLOR;
    private String GRADIENT_COMPLETE;
    private String GRADIENT_INCOMPLETE;
    private final String INCOMPLETE_COLOR;
    private final ItemSmartStatus4xnBinding binding;
    private final CustomAction customAction;
    private final IGAHandlerListener gaHandlerListener;
    private final OnItemClickListener itemClickListener;
    private final RecyclerView recyclerView;
    private View view;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmartStatus4xnItemsVH(ItemSmartStatus4xnBinding binding, IGAHandlerListener iGAHandlerListener, CustomAction customAction, OnItemClickListener itemClickListener, View view, RecyclerView recyclerView) {
        super(binding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(itemClickListener, "itemClickListener");
        this.binding = binding;
        this.gaHandlerListener = iGAHandlerListener;
        this.customAction = customAction;
        this.itemClickListener = itemClickListener;
        this.view = view;
        this.recyclerView = recyclerView;
        this.GRADIENT_COMPLETE = JourneyWidgetV2.KEY_COMPLETE_COLOR;
        this.GRADIENT_INCOMPLETE = JourneyWidgetV2.KEY_INACTIVE_COLOR;
        this.COMPLETED_COLOR = "#1ABF93";
        this.INCOMPLETE_COLOR = "#CECECE";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindItem$lambda$1$lambda$0(SmartStatus4xnItemsVH smartStatus4xnItemsVH, Item item) {
        OnItemClickListener onItemClickListener = smartStatus4xnItemsVH.itemClickListener;
        ConstraintLayout ssItemContainer = smartStatus4xnItemsVH.binding.ssItemContainer;
        Intrinsics.checkNotNullExpressionValue(ssItemContainer, "ssItemContainer");
        onItemClickListener.updateColor(item, ssItemContainer);
    }

    private final void checkForHighlight(Item data, View updatedView) {
        LevelUpUtils levelUpUtils = LevelUpUtils.INSTANCE;
        levelUpUtils.print("checkForHighlight called for pos == " + data.getPosition() + " and name == " + data.getmName());
        levelUpUtils.print("checkForHighlight getLastSelectedItemPosition == " + (updatedView != null ? Integer.valueOf(levelUpUtils.getLastSelectedItemPosition(updatedView)) : null));
        if (data.getPosition() == getPos(updatedView)) {
            handleItemClick(data, Boolean.TRUE);
        }
    }

    private final void fireCustomPulseEventOnCompletedTask(Item item) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_action", SFConstants.LEVEL_UP_TASK_COMPLETED);
        map.put("event_label", item.getTag());
        map.put("screenName", item.getScreenName());
        map.put("vertical_name", item.getVerticalName());
        map.put("event_category", SFConstants.LEVEL_UP_EVENT_CATEGORY);
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, SFArtifact.getInstance().getContext());
    }

    public static /* synthetic */ void handleItemClick$default(SmartStatus4xnItemsVH smartStatus4xnItemsVH, Item item, Boolean bool, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            bool = Boolean.FALSE;
        }
        smartStatus4xnItemsVH.handleItemClick(item, bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleItemClick$lambda$6(SmartStatus4xnItemsVH smartStatus4xnItemsVH, Item item) {
        OnItemClickListener onItemClickListener = smartStatus4xnItemsVH.itemClickListener;
        ConstraintLayout ssItemContainer = smartStatus4xnItemsVH.binding.ssItemContainer;
        Intrinsics.checkNotNullExpressionValue(ssItemContainer, "ssItemContainer");
        onItemClickListener.onItemClick(item, ssItemContainer);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0060  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a8  */
    private final void handleProgress(Item item, int currPos, final List<? extends Item> itemList) {
        String[] stringArray;
        String[] stringArray2;
        final int[] intGradientColorArray;
        final int[] intGradientColorArray2;
        ViewTreeObserver viewTreeObserver;
        SFJsonObject propertiesMap;
        SFJsonObject propertiesMap2;
        View view = this.view;
        if (view == null || (propertiesMap2 = view.getPropertiesMap()) == null || (stringArray = propertiesMap2.getStringArray(this.GRADIENT_COMPLETE)) == null) {
            stringArray = new String[0];
        }
        View view2 = this.view;
        if (view2 == null || (propertiesMap = view2.getPropertiesMap()) == null || (stringArray2 = propertiesMap.getStringArray(this.GRADIENT_INCOMPLETE)) == null) {
            stringArray2 = new String[0];
        }
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        String str = this.COMPLETED_COLOR;
        Context context = this.binding.rightProgress.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int[] intGradientColorArray3 = widgetUtil.getIntGradientColorArray(stringArray, str, context);
        String str2 = (String) ArraysKt.getOrNull(stringArray, stringArray.length - 1);
        if (str2 != null) {
            String str3 = this.COMPLETED_COLOR;
            Context context2 = this.binding.rightProgress.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            intGradientColorArray = widgetUtil.getIntGradientColorArray(new String[]{str2}, str3, context2);
            if (intGradientColorArray == null) {
                String str4 = this.COMPLETED_COLOR;
                Context context3 = this.binding.rightProgress.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                intGradientColorArray = widgetUtil.getIntGradientColorArray(new String[]{str4}, str4, context3);
            }
        } else {
            String str5 = this.COMPLETED_COLOR;
            Context context4 = this.binding.rightProgress.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            intGradientColorArray = widgetUtil.getIntGradientColorArray(new String[]{str5}, str5, context4);
        }
        String str6 = this.INCOMPLETE_COLOR;
        Context context5 = this.binding.rightProgress.getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        int[] intGradientColorArray4 = widgetUtil.getIntGradientColorArray(stringArray2, str6, context5);
        String str7 = (String) ArraysKt.getOrNull(stringArray2, stringArray2.length - 1);
        if (str7 != null) {
            String str8 = this.INCOMPLETE_COLOR;
            Context context6 = this.binding.rightProgress.getContext();
            Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
            intGradientColorArray2 = widgetUtil.getIntGradientColorArray(new String[]{str7}, str8, context6);
            if (intGradientColorArray2 == null) {
                String str9 = this.INCOMPLETE_COLOR;
                Context context7 = this.binding.rightProgress.getContext();
                Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
                intGradientColorArray2 = widgetUtil.getIntGradientColorArray(new String[]{str9}, str9, context7);
            }
        } else {
            String str10 = this.INCOMPLETE_COLOR;
            Context context8 = this.binding.rightProgress.getContext();
            Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
            intGradientColorArray2 = widgetUtil.getIntGradientColorArray(new String[]{str10}, str10, context8);
        }
        if (LevelUpUtils.INSTANCE.isComplete(item)) {
            CommonViewBindings.setGradientView(this.binding.rightProgress, intGradientColorArray3);
        } else {
            CommonViewBindings.setGradientView(this.binding.rightProgress, intGradientColorArray4);
        }
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView == null || (viewTreeObserver = recyclerView.getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: net.one97.storefront.view.viewholder.SmartStatus4xnItemsVH.handleProgress.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                SmartStatus4xnItemsVH.this.getRecyclerView().getViewTreeObserver().removeOnGlobalLayoutListener(this);
                SmartStatus4xnItemsVH.this.updateProgress(itemList, intGradientColorArray, intGradientColorArray2);
            }
        });
    }

    private final void setMargins(int margin) {
        ViewGroup.LayoutParams layoutParams = this.binding.itemStepCompleted.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = margin;
        this.binding.itemStepCompleted.setLayoutParams(marginLayoutParams);
        ViewGroup.LayoutParams layoutParams2 = this.binding.itemStepRemaining.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
        marginLayoutParams2.topMargin = margin;
        this.binding.itemStepRemaining.setLayoutParams(marginLayoutParams2);
    }

    private final void updateFirstItemProgress(int position) {
        if (position == 0) {
            if (this.binding.leftProgress.getVisibility() != 8) {
                this.binding.leftProgress.setVisibility(8);
            }
        } else if (this.binding.leftProgress.getVisibility() != 0) {
            this.binding.leftProgress.setVisibility(0);
        }
    }

    private final void updateLastItemProgress(Integer itemCount, int position) {
        int i10 = position + 1;
        if (itemCount != null && itemCount.intValue() == i10) {
            if (this.binding.rightProgress.getVisibility() != 8) {
                this.binding.rightProgress.setVisibility(8);
            }
        } else if (this.binding.rightProgress.getVisibility() != 0) {
            this.binding.rightProgress.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateProgress(List<? extends Item> itemList, int[] completedColorLeftIntArray, int[] incompletedColorLeftIntArray) {
        int size = itemList != null ? itemList.size() : 0;
        for (int i10 = 0; i10 < size; i10++) {
            RecyclerView recyclerView = this.recyclerView;
            android.view.View childAt = recyclerView != null ? recyclerView.getChildAt(i10) : null;
            if (childAt != null) {
                Item item = itemList != null ? (Item) CollectionsKt.getOrNull(itemList, i10 - 1) : null;
                if (item != null) {
                    LevelUpUtils.INSTANCE.isComplete(item);
                }
                childAt.toString();
                if (item == null || !LevelUpUtils.INSTANCE.isComplete(item)) {
                    CommonViewBindings.setGradientView(childAt.findViewById(R.id.left_progress), incompletedColorLeftIntArray);
                } else {
                    CommonViewBindings.setGradientView(childAt.findViewById(R.id.left_progress), completedColorLeftIntArray);
                }
            }
        }
    }

    @Override // net.one97.storefront.view.viewholder.SFItemRVViewHolder
    public void bindItem(final Item data, int position) {
        super.bindItem(data, position);
        if (data != null) {
            data.setPosition(position);
        }
        if (data != null) {
            View view = this.view;
            data.setGparentPos(view != null ? view.getParentPos() : null);
        }
        if (data != null) {
            data.getmName();
        }
        LevelUpUtils levelUpUtils = LevelUpUtils.INSTANCE;
        levelUpUtils.print("bindItem called for pos == " + position + " and name == " + (data != null ? data.getmName() : null));
        if (data != null) {
            this.binding.setItem(data);
            this.binding.setIsCompleted(Boolean.valueOf(levelUpUtils.isComplete(data)));
            this.binding.executePendingBindings();
            RecyclerView.GU39Hcg bindingAdapter = getBindingAdapter();
            SmartStatus4xnAdapter smartStatus4xnAdapter = bindingAdapter instanceof SmartStatus4xnAdapter ? (SmartStatus4xnAdapter) bindingAdapter : null;
            View view2 = smartStatus4xnAdapter != null ? smartStatus4xnAdapter.getView() : null;
            RecyclerView.GU39Hcg bindingAdapter2 = getBindingAdapter();
            SmartStatus4xnAdapter smartStatus4xnAdapter2 = bindingAdapter2 instanceof SmartStatus4xnAdapter ? (SmartStatus4xnAdapter) bindingAdapter2 : null;
            handleProgress(data, position, smartStatus4xnAdapter2 != null ? smartStatus4xnAdapter2.getMItems() : null);
            updateFirstItemProgress(position);
            RecyclerView.GU39Hcg bindingAdapter3 = getBindingAdapter();
            updateLastItemProgress(bindingAdapter3 != null ? Integer.valueOf(bindingAdapter3.getItemCount()) : null, position);
            int pos = getPos(view2);
            levelUpUtils.print("current pos == " + pos + " and data.position == " + data.getPosition() + " and name == " + data.getmName());
            handleHighlight(data, pos);
            checkForHighlight(data, view2);
            data.getmName();
            handleGAImpression(data, position);
            if (levelUpUtils.isStatusDone(data)) {
                if (view2 != null && data.getPosition() == levelUpUtils.getLastSelectedItemPosition(view2)) {
                    this.binding.ssItemContainer.post(new Runnable() { // from class: net.one97.storefront.view.viewholder.JdrFMi
                        @Override // java.lang.Runnable
                        public final void run() {
                            SmartStatus4xnItemsVH.bindItem$lambda$1$lambda$0(this.njNibPNp, data);
                        }
                    });
                }
                levelUpUtils.setStatus(data, false);
                fireCustomPulseEventOnCompletedTask(data);
            }
        }
    }

    public final ItemSmartStatus4xnBinding getBinding() {
        return this.binding;
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }

    public final int getPos(View updatedView) {
        int lastSelectedItemPosition = updatedView != null ? LevelUpUtils.INSTANCE.getLastSelectedItemPosition(updatedView) : -1;
        if (lastSelectedItemPosition != -1) {
            return lastSelectedItemPosition;
        }
        if (updatedView != null) {
            LevelUpUtils.INSTANCE.setCurrentItemPosition(updatedView, 0);
        }
        return 0;
    }

    public final RecyclerView getRecyclerView() {
        return this.recyclerView;
    }

    public final View getView() {
        return this.view;
    }

    public final void handleHighlight(Item data, int pos) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.getPosition() == pos) {
            setMargins(0);
            if (this.binding.inactiveItemImage.getVisibility() != 8) {
                this.binding.inactiveItemImage.setVisibility(8);
            }
            if (this.binding.activeItemImage.getVisibility() != 0) {
                this.binding.activeItemImage.setVisibility(0);
                return;
            }
            return;
        }
        setMargins(7);
        if (this.binding.activeItemImage.getVisibility() != 8) {
            this.binding.activeItemImage.setVisibility(8);
        }
        if (this.binding.inactiveItemImage.getVisibility() != 0) {
            this.binding.inactiveItemImage.setVisibility(0);
        }
    }

    public final void handleItemClick(final Item item, Boolean isDefault) {
        IGAHandlerListener iGAHandlerListener;
        Intrinsics.checkNotNullParameter(item, "item");
        item.setPosition(getAbsoluteAdapterPosition());
        this.binding.ssItemContainer.post(new Runnable() { // from class: net.one97.storefront.view.viewholder.F0vTb
            @Override // java.lang.Runnable
            public final void run() {
                SmartStatus4xnItemsVH.handleItemClick$lambda$6(this.njNibPNp, item);
            }
        });
        ExtensionUtils.INSTANCE.setPromotionCLickData(item, this.customAction);
        if (!Intrinsics.areEqual(isDefault, Boolean.FALSE) || (iGAHandlerListener = this.gaHandlerListener) == null) {
            return;
        }
        iGAHandlerListener.onItemClick(item, getAbsoluteAdapterPosition());
    }

    public final void setView(View view) {
        this.view = view;
    }
}
