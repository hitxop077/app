package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.BR;
import net.one97.storefront.client.MetaDetails;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.databinding.LytButton2xBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Header;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.modal.sfcommon.ViewTab;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.ImageUtility;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;
import net.one97.storefront.widgets.callback.ISFContainerDataProvider;
import net.one97.storefront.widgets.callback.SFListener;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import q202qs6s.PH.pJAFbdR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0014J&\u0010\u0018\u001a\u00020\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002J$\u0010\u001b\u001a\u00020\u00152\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0012\u0010 \u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002J\u0012\u0010!\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002J\u0010\u0010\"\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u001c\u0010#\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\n\u0010$\u001a\u0004\u0018\u00010%H\u0016J\u0010\u0010&\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010'\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006("}, d2 = {"Lnet/one97/storefront/view/viewholder/Button2XVH;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "binding", "Lnet/one97/storefront/databinding/LytButton2xBinding;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "<init>", "(Lnet/one97/storefront/databinding/LytButton2xBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "getBinding", "()Lnet/one97/storefront/databinding/LytButton2xBinding;", "getGaListener", "()Lnet/one97/storefront/listeners/IGAHandlerListener;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "getWidgetView", "Landroid/view/View;", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "doBinding", "", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "updateItems", "item1", "item2", "handleGAForPosition", "parentPos", "", "pos", "", "updateData", "setHeaderImage", "startShimmer", "refreshWidget", "getChildVHImageView", "Landroid/widget/ImageView;", "stopShimmer", "inValidConfig", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Button2XVH extends ClickableRVChildViewHolder {
    public static final int $stable = 8;
    private final LytButton2xBinding binding;
    private final CustomAction customAction;
    private final IGAHandlerListener gaListener;

    private final void handleGAForPosition(Item item, String parentPos, int pos) {
        if (item != null) {
            if (parentPos != null) {
                try {
                    item.setGparentPos(parentPos);
                } catch (Exception e10) {
                    LogUtils.printStackTrace(e10);
                    return;
                }
            }
            handleGAImpression(item, pos);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0047  */
    private final void setHeaderImage(View view) {
        MetaDetails metaDetails;
        Header header;
        ISFContainerDataProvider isfContainerDataProvider;
        Header header2;
        if (TextUtils.isEmpty((view == null || (header2 = view.getHeader()) == null) ? null : header2.getImageUrl())) {
            this.binding.headerImageView.setVisibility(8);
            return;
        }
        this.binding.headerImageView.setVisibility(0);
        CustomAction customAction = this.customAction;
        if ((customAction != null ? customAction.getIsfContainerDataProvider() : null) == null) {
            metaDetails = null;
        } else {
            ISFContainerDataProvider isfContainerDataProvider2 = this.customAction.getIsfContainerDataProvider();
            if ((isfContainerDataProvider2 != null ? isfContainerDataProvider2.getMetaDetails() : null) == null || (isfContainerDataProvider = this.customAction.getIsfContainerDataProvider()) == null) {
                metaDetails = null;
            } else {
                metaDetails = isfContainerDataProvider.getMetaDetails();
            }
        }
        ImageUtility.getInstance().loadImageWithOutPlaceHolder(this.binding.headerImageView, (view == null || (header = view.getHeader()) == null) ? null : header.getImageUrl(), false, getContext(), view != null ? view.getVerticalName() : null, metaDetails);
    }

    private final void updateData(final View view) {
        if (view != null) {
            setHeaderImage(view);
            this.binding.viewTabImage.setOnClickListener(new android.view.View.OnClickListener() { // from class: net.one97.storefront.view.viewholder.SFMiYa
                @Override // android.view.View.OnClickListener
                public final void onClick(android.view.View view2) {
                    Button2XVH.updateData$lambda$4$lambda$3(view, this, view2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateData$lambda$4$lambda$3(View view, Button2XVH button2XVH, android.view.View view2) {
        String url;
        String label;
        ViewTab viewTab = view.getViewTab();
        if (viewTab == null || (url = viewTab.getUrl()) == null || url.length() <= 0) {
            return;
        }
        Item item = new Item();
        item.setUrlType(view.getUrlType());
        ViewTab viewTab2 = view.getViewTab();
        item.setmUrl(viewTab2 != null ? viewTab2.getUrl() : null);
        ViewTab viewTab3 = view.getViewTab();
        if (viewTab3 == null || (label = viewTab3.getLabel()) == null) {
            label = "";
        }
        item.setmName(label);
        SFArtifact.getInstance().getCommunicationListener().handleDeepLink(CustomActionHelper.INSTANCE.getHostActivity(button2XVH.getContext(), button2XVH.customAction), item);
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_action", GAUtil.EVENT_ACTION_VIEW_TAB_CLICKED);
        map.put("vertical_name", view.getVerticalName());
        map.put("screenName", view.getGaKey());
        map.put("event_category", view.getType());
        map.put("view_id", view.getId());
        map.put(GAUtil.EVENT, "custom_event");
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, button2XVH.getContext());
    }

    private final void updateItems(Item item1, Item item2, View view) {
        Integer num = 8;
        if (item1 != null) {
            this.binding.setItem1Model(item1);
            handleGAForPosition(item1, view != null ? view.getParentPos() : null, 0);
        } else {
            int iIntValue = num.intValue();
            this.binding.cashbackOverlay.setVisibility(iIntValue);
            this.binding.cashbackPointsValue.setVisibility(iIntValue);
            this.binding.cashbackPointsRefresh.setVisibility(iIntValue);
            this.binding.cashbackPointsRefreshIcon.setVisibility(iIntValue);
            this.binding.cashbackPointsText.setVisibility(iIntValue);
            this.binding.cashbackRefreshOverlay.setVisibility(iIntValue);
        }
        if (item2 != null) {
            this.binding.setItem2Model(item2);
            handleGAForPosition(item2, view != null ? view.getParentPos() : null, 1);
            return;
        }
        int iIntValue2 = num.intValue();
        this.binding.divider.setVisibility(iIntValue2);
        this.binding.expiryOverlay.setVisibility(iIntValue2);
        this.binding.expiryPointsValue.setVisibility(iIntValue2);
        this.binding.expiryPointsRefresh.setVisibility(iIntValue2);
        this.binding.expiryPointsRefreshIcon.setVisibility(iIntValue2);
        this.binding.expiryPointsText.setVisibility(iIntValue2);
        this.binding.expiryRefreshOverlay.setVisibility(iIntValue2);
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(View view) {
        HashMap<Object, Object> stateMap;
        setGAData(view != null ? view.getGaData() : null);
        Object obj = (view == null || (stateMap = view.getStateMap()) == null) ? null : stateMap.get(SFConstants.SHOW_SHIMMER);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
        if (!((Boolean) obj).booleanValue()) {
            List<Item> items = view.getItems();
            Item item = items != null ? (Item) CollectionsKt.getOrNull(items, 0) : null;
            List<Item> items2 = view.getItems();
            updateItems(item, items2 != null ? (Item) CollectionsKt.getOrNull(items2, 1) : null, view);
            updateData(view);
        }
        this.binding.setVariable(BR.view, view);
        this.binding.setHandler(this);
        this.binding.setCustomAction(this.customAction);
        this.binding.executePendingBindings();
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ConstraintLayout clParent = this.binding.clParent;
        Intrinsics.checkNotNullExpressionValue(clParent, "clParent");
        WidgetUtil.setBgAndRadiusV2$default(widgetUtil, view, context, clParent, null, 8, null);
        super.doBinding(view);
    }

    public final LytButton2xBinding getBinding() {
        return this.binding;
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public ImageView getChildVHImageView() {
        return null;
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }

    public final IGAHandlerListener getGaListener() {
        return this.gaListener;
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public android.view.View getWidgetView(Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return this.binding.impressionLogic;
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
    public void inValidConfig(View view) {
        CustomAction customAction;
        SFListener sfListener;
        Intrinsics.checkNotNullParameter(view, "view");
        if (!view.getItems().isEmpty() || (customAction = this.customAction) == null || (sfListener = customAction.getSfListener()) == null) {
            return;
        }
        sfListener.notifyModelRemovedWithModel(getAbsoluteAdapterPosition(), view);
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void refreshWidget(View view, Item item) {
        super.refreshWidget(view, item);
        if ((view != null ? view.getExternalConfig() : null) != null) {
            this.binding.cashbackPointsRefresh.setVisibility(8);
            this.binding.cashbackPointsRefreshIcon.setVisibility(8);
            this.binding.expiryPointsRefresh.setVisibility(8);
            this.binding.expiryPointsRefreshIcon.setVisibility(8);
        }
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
    public void startShimmer(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.startShimmer(view);
        LogUtils.d("Button2XVH", "startShimmer called");
        if (this.binding != null) {
            HashMap<Object, Object> stateMap = view.getStateMap();
            Object obj = stateMap != null ? stateMap.get(SFConstants.SHOW_SHIMMER) : null;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
            if (((Boolean) obj).booleanValue()) {
                this.binding.shimmerButton.setVisibility(0);
                this.binding.button2xViews.setVisibility(4);
                this.binding.cashbackPointsRefresh.setVisibility(8);
                this.binding.cashbackPointsRefreshIcon.setVisibility(8);
                this.binding.cashbackRefreshOverlay.setVisibility(8);
                this.binding.expiryPointsRefresh.setVisibility(8);
                this.binding.expiryPointsRefreshIcon.setVisibility(8);
                this.binding.expiryRefreshOverlay.setVisibility(8);
                this.binding.shimmerButton.yxejkub();
            }
        }
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
    public void stopShimmer(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.stopShimmer(view);
        LogUtils.d("Button2XVH", "stopShimmer called");
        view.getStateMap().put(SFConstants.SHOW_SHIMMER, Boolean.FALSE);
        LytButton2xBinding lytButton2xBinding = this.binding;
        if (lytButton2xBinding != null) {
            lytButton2xBinding.shimmerButton.setVisibility(8);
            this.binding.shimmerButton.mTWLV();
            this.binding.button2xViews.setVisibility(0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Button2XVH(LytButton2xBinding lytButton2xBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(lytButton2xBinding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(lytButton2xBinding, pJAFbdR.uXhFUYQi);
        this.binding = lytButton2xBinding;
        this.gaListener = iGAHandlerListener;
        this.customAction = customAction;
    }
}
