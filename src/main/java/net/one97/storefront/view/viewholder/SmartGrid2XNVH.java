package net.one97.storefront.view.viewholder;

import androidx.compose.ui.platform.ComposeView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.databinding.SmartGrid2xnRootBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SmartGrid2XNCardRow;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;
import net.one97.storefront.widgets.callback.ISFContainerDataProvider;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0014J(\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J \u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0018\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lnet/one97/storefront/view/viewholder/SmartGrid2XNVH;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "binding", "Lnet/one97/storefront/databinding/SmartGrid2xnRootBinding;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "<init>", "(Lnet/one97/storefront/databinding/SmartGrid2xnRootBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "composeView", "Landroidx/compose/ui/platform/ComposeView;", "doBinding", "", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "handleHeaderEvent", "parent", "subView", "cardIndex", "", GAUtil.EVENT, "", "handleItemEvent", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "itemSlotIndex", "buildHeaderNavigationItem", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SmartGrid2XNVH extends ClickableRVChildViewHolder {
    private static final String TAG = "SmartGrid2XNVH";
    private final SmartGrid2xnRootBinding binding;
    private final ComposeView composeView;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: net.one97.storefront.view.viewholder.SmartGrid2XNVH$doBinding$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass2 implements Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> {
        final /* synthetic */ ArrayList<SmartGrid2XNCardRow> $cardRows;
        final /* synthetic */ View $view;
        final /* synthetic */ SmartGrid2XNVH this$0;

        public AnonymousClass2(View view, ArrayList<SmartGrid2XNCardRow> arrayList, SmartGrid2XNVH smartGrid2XNVH) {
            this.$view = view;
            this.$cardRows = arrayList;
            this.this$0 = smartGrid2XNVH;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(SmartGrid2XNVH smartGrid2XNVH, View parent, View sub, int i10, String event) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(sub, "sub");
            Intrinsics.checkNotNullParameter(event, "event");
            smartGrid2XNVH.handleHeaderEvent(parent, sub, i10, event);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(SmartGrid2XNVH smartGrid2XNVH, Item item, int i10, String event) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(event, "event");
            smartGrid2XNVH.handleItemEvent(item, i10, event);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.SFMiYa sFMiYa, Integer num) {
            invoke(sFMiYa, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1800123690, i10, -1, "net.one97.storefront.view.viewholder.SmartGrid2XNVH.doBinding.<anonymous> (SmartGrid2XNVH.kt:55)");
            }
            View view = this.$view;
            ArrayList<SmartGrid2XNCardRow> arrayList = this.$cardRows;
            CustomAction customAction = this.this$0.getmCustomAction();
            sFMiYa.rJCQt16(-1123585810);
            boolean zANB31q = sFMiYa.aNB31q(this.this$0);
            final SmartGrid2XNVH smartGrid2XNVH = this.this$0;
            Object objSgXstV = sFMiYa.sgXstV();
            if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function4() { // from class: net.one97.storefront.view.viewholder.JH85XRg6
                    @Override // kotlin.jvm.functions.Function4
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        return SmartGrid2XNVH.AnonymousClass2.invoke$lambda$1$lambda$0(smartGrid2XNVH, (View) obj, (View) obj2, ((Integer) obj3).intValue(), (String) obj4);
                    }
                };
                sFMiYa.z3luKc(objSgXstV);
            }
            Function4 function4 = (Function4) objSgXstV;
            sFMiYa.uYRSwDm();
            sFMiYa.rJCQt16(-1123580922);
            boolean zANB31q2 = sFMiYa.aNB31q(this.this$0);
            final SmartGrid2XNVH smartGrid2XNVH2 = this.this$0;
            Object objSgXstV2 = sFMiYa.sgXstV();
            if (zANB31q2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV2 = new Function3() { // from class: net.one97.storefront.view.viewholder.PiBgHC
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return SmartGrid2XNVH.AnonymousClass2.invoke$lambda$3$lambda$2(smartGrid2XNVH2, (Item) obj, ((Integer) obj2).intValue(), (String) obj3);
                    }
                };
                sFMiYa.z3luKc(objSgXstV2);
            }
            sFMiYa.uYRSwDm();
            SmartGrid2XNComposeKt.SmartGrid2XNWidget(view, arrayList, customAction, function4, (Function3) objSgXstV2, sFMiYa, CustomAction.$stable << 6);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmartGrid2XNVH(SmartGrid2xnRootBinding binding, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(binding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
        ComposeView smartGrid2xnComposeView = binding.smartGrid2xnComposeView;
        Intrinsics.checkNotNullExpressionValue(smartGrid2xnComposeView, "smartGrid2xnComposeView");
        this.composeView = smartGrid2xnComposeView;
        enableItemClick();
        smartGrid2xnComposeView.setViewCompositionStrategy(androidx.compose.ui.platform.A1EmNsWL.N1vNRFSd.aXYSYCVY);
    }

    private final Item buildHeaderNavigationItem(View parent, View subView) {
        Item item = new Item();
        item.setmUrl(subView.getViewTab().getUrl());
        item.setmUrlType(subView.getUrlType());
        String title = subView.getTitle();
        if (title == null) {
            title = "";
        }
        item.setmName(title);
        Long id2 = subView.getId();
        if (id2 != null) {
            item.setmId(String.valueOf(id2.longValue()));
        }
        return item;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleHeaderEvent(View parent, View subView, int cardIndex, String event) {
        String mUrl;
        Item itemBuildHeaderNavigationItem = buildHeaderNavigationItem(parent, subView);
        if (StringsKt.equals(SFConstants.GA, event, true) || !StringsKt.equals(SFConstants.CLICK, event, true) || (mUrl = itemBuildHeaderNavigationItem.getMUrl()) == null || mUrl.length() == 0) {
            return;
        }
        HashMap map = new HashMap();
        map.put(SFConstants.WIDGET_BIND_POSITION, Integer.valueOf(cardIndex));
        setGAData(map);
        if (subView != null) {
            HashMap<String, Object> map2 = new HashMap<>();
            map2.put("event_category", subView.getType());
            map2.put("vertical_name", subView.getVerticalName());
            map2.put("event_label", subView.getId());
            map2.put(GAUtil.EVENT, "custom_event");
            map2.put("screenName", subView.getGaKey());
            map2.put(GAUtil.STOREFRONT_ID, subView.getStorefrontId());
            map2.put("event_action", GAUtil.HEADER_CLICKED);
            map2.put("request_id", subView.getAdRequestId());
            map2.put("view_pos", subView.getParentPos());
            map2.put("storefront_ui_type", subView.getStorefrontUiType());
            ISFContainerDataProvider isfContainerDataProvider = getmCustomAction().getIsfContainerDataProvider();
            map2.put("is_dark", Boolean.valueOf(isfContainerDataProvider != null ? isfContainerDataProvider.get$isDark() : false));
            SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map2, getContext());
        }
        SFArtifact.getInstance().getCommunicationListener().handleDeepLink(CustomActionHelper.INSTANCE.getHostActivity(getContext(), getmCustomAction()), itemBuildHeaderNavigationItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleItemEvent(Item item, int itemSlotIndex, String event) {
        String mUrl;
        if (StringsKt.equals(SFConstants.GA, event, true)) {
            handleGAImpression(item, itemSlotIndex);
        } else {
            if (!StringsKt.equals(SFConstants.CLICK, event, true) || (mUrl = item.getMUrl()) == null || mUrl.length() == 0) {
                return;
            }
            handleDeepLink(item, itemSlotIndex);
        }
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(View view) {
        super.doBinding(view);
        if (view == null) {
            return;
        }
        this.binding.setView(view);
        this.binding.executePendingBindings();
        Object obj = view.getStateMap().get(SFConstants.SMART_GRID_2XN_CARDS);
        ArrayList arrayList = obj instanceof ArrayList ? (ArrayList) obj : null;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList<View> subViews = view.getSubViews();
        if (subViews != null) {
            for (View view2 : subViews) {
                view2.setParentPos(String.valueOf(getAdapterPosition() + 1));
                view2.getParentPos();
                List<Item> items = view2.getItems();
                if (items != null) {
                    for (Item item : items) {
                        item.setGparentPos(view2.getParentPos());
                        item.getGparentPos();
                    }
                }
            }
        }
        this.composeView.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(1800123690, true, new AnonymousClass2(view, arrayList, this)));
    }
}
