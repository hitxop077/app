package net.one97.storefront.view.viewholder;

import androidx.compose.ui.platform.ComposeView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.databinding.SmartCarouselCard2xnRootV1Binding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0001\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0014J \u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J(\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lnet/one97/storefront/view/viewholder/SmartCarouselCard2XNVHV1;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "binding", "Lnet/one97/storefront/databinding/SmartCarouselCard2xnRootV1Binding;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "<init>", "(Lnet/one97/storefront/databinding/SmartCarouselCard2xnRootV1Binding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "composeView", "Landroidx/compose/ui/platform/ComposeView;", "doBinding", "", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "handleCarouselItemEvent", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "position", "", GAUtil.EVENT, "", "handleColumnItemEvent", "columnIndex", "itemIndex", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SmartCarouselCard2XNVHV1 extends ClickableRVChildViewHolder {
    private static final String TAG = "SmartCarouselCard2XNVHV1";
    private final SmartCarouselCard2xnRootV1Binding binding;
    private final ComposeView composeView;
    private final CustomAction customAction;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: net.one97.storefront.view.viewholder.SmartCarouselCard2XNVHV1$doBinding$3, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass3 implements Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> {
        final /* synthetic */ View $view;
        final /* synthetic */ SmartCarouselCard2XNVHV1 this$0;

        public AnonymousClass3(View view, SmartCarouselCard2XNVHV1 smartCarouselCard2XNVHV1) {
            this.$view = view;
            this.this$0 = smartCarouselCard2XNVHV1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(SmartCarouselCard2XNVHV1 smartCarouselCard2XNVHV1, Item item, int i10, String event) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(event, "event");
            smartCarouselCard2XNVHV1.handleCarouselItemEvent(item, i10, event);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(SmartCarouselCard2XNVHV1 smartCarouselCard2XNVHV1, Item item, int i10, int i11, String event) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(event, "event");
            smartCarouselCard2XNVHV1.handleColumnItemEvent(item, i10, i11, event);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4(SmartCarouselCard2XNVHV1 smartCarouselCard2XNVHV1, View view) {
            smartCarouselCard2XNVHV1.handleViewAllClick(view);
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
                androidx.compose.runtime.Gyx10a.rrOpSI(173172682, i10, -1, "net.one97.storefront.view.viewholder.SmartCarouselCard2XNVHV1.doBinding.<anonymous> (SmartCarouselCard2XNVHV1.kt:47)");
            }
            View view = this.$view;
            CustomAction customAction = this.this$0.getmCustomAction();
            sFMiYa.rJCQt16(223214869);
            boolean zANB31q = sFMiYa.aNB31q(this.this$0);
            final SmartCarouselCard2XNVHV1 smartCarouselCard2XNVHV1 = this.this$0;
            Object objSgXstV = sFMiYa.sgXstV();
            if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function3() { // from class: net.one97.storefront.view.viewholder.N5eB4Pb
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return SmartCarouselCard2XNVHV1.AnonymousClass3.invoke$lambda$1$lambda$0(smartCarouselCard2XNVHV1, (Item) obj, ((Integer) obj2).intValue(), (String) obj3);
                    }
                };
                sFMiYa.z3luKc(objSgXstV);
            }
            Function3 function3 = (Function3) objSgXstV;
            sFMiYa.uYRSwDm();
            sFMiYa.rJCQt16(223219663);
            boolean zANB31q2 = sFMiYa.aNB31q(this.this$0);
            final SmartCarouselCard2XNVHV1 smartCarouselCard2XNVHV2 = this.this$0;
            Object objSgXstV2 = sFMiYa.sgXstV();
            if (zANB31q2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV2 = new Function4() { // from class: net.one97.storefront.view.viewholder.XDcqeica
                    @Override // kotlin.jvm.functions.Function4
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        return SmartCarouselCard2XNVHV1.AnonymousClass3.invoke$lambda$3$lambda$2(smartCarouselCard2XNVHV2, (Item) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue(), (String) obj4);
                    }
                };
                sFMiYa.z3luKc(objSgXstV2);
            }
            Function4 function4 = (Function4) objSgXstV2;
            sFMiYa.uYRSwDm();
            sFMiYa.rJCQt16(223225094);
            boolean zANB31q3 = sFMiYa.aNB31q(this.this$0) | sFMiYa.aNB31q(this.$view);
            final SmartCarouselCard2XNVHV1 smartCarouselCard2XNVHV3 = this.this$0;
            final View view2 = this.$view;
            Object objSgXstV3 = sFMiYa.sgXstV();
            if (zANB31q3 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV3 = new Function0() { // from class: net.one97.storefront.view.viewholder.MwFCYRl
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SmartCarouselCard2XNVHV1.AnonymousClass3.invoke$lambda$5$lambda$4(smartCarouselCard2XNVHV3, view2);
                    }
                };
                sFMiYa.z3luKc(objSgXstV3);
            }
            sFMiYa.uYRSwDm();
            SmartCarouselCard2XNComposeKt.SmartCarouselCard2XNWidget(view, customAction, function3, function4, (Function0) objSgXstV3, sFMiYa, CustomAction.$stable << 3);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmartCarouselCard2XNVHV1(SmartCarouselCard2xnRootV1Binding binding, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(binding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
        this.customAction = customAction;
        ComposeView smartCarouselCard2xnComposeView = binding.smartCarouselCard2xnComposeView;
        Intrinsics.checkNotNullExpressionValue(smartCarouselCard2xnComposeView, "smartCarouselCard2xnComposeView");
        this.composeView = smartCarouselCard2xnComposeView;
        enableItemClick();
        smartCarouselCard2xnComposeView.setViewCompositionStrategy(androidx.compose.ui.platform.A1EmNsWL.N1vNRFSd.aXYSYCVY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleCarouselItemEvent(Item item, int position, String event) {
        if (StringsKt.equals(SFConstants.GA, event, true)) {
            handleGAImpression(item, position);
        } else if (StringsKt.equals(SFConstants.CLICK, event, true)) {
            handleDeepLink(item, position);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleColumnItemEvent(Item item, int columnIndex, int itemIndex, String event) {
        if (StringsKt.equals(SFConstants.GA, event, true)) {
            handleGAImpression(item, itemIndex);
        } else if (StringsKt.equals(SFConstants.CLICK, event, true)) {
            handleDeepLink(item, itemIndex);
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
        ArrayList<View> subViews = view.getSubViews();
        if (subViews != null) {
            for (View view2 : subViews) {
                view2.setParentPos(String.valueOf(getAdapterPosition() + 1));
                List<Item> items = view2.getItems();
                if (items != null) {
                    Iterator<T> it2 = items.iterator();
                    while (it2.hasNext()) {
                        ((Item) it2.next()).setGparentPos(view2.getParentPos());
                    }
                }
            }
        }
        List<Item> items2 = view.getItems();
        if (items2 != null) {
            Iterator<T> it3 = items2.iterator();
            while (it3.hasNext()) {
                ((Item) it3.next()).setGparentPos(String.valueOf(getAdapterPosition() + 1));
            }
        }
        this.composeView.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(173172682, true, new AnonymousClass3(view, this)));
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }
}
