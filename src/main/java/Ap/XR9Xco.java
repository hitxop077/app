package Ap;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.ui.platform.A1EmNsWL;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.client.GlobalCustomWidgetHandler;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.viewholder.SFBaseViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class XR9Xco implements GlobalCustomWidgetHandler {
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SFBaseViewHolder {
        public boolean fdmP9GD;
        public final IGAHandlerListener gmzPK;
        public final ViewGroup njNibPNp;
        public final ComposeView vo5p9AUA;
        public View vskcqLTQ;
        public final FjjWA4N xINpNt2d;
        public final CustomAction zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function2 {
            public MY3jR() {
            }

            public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1688248411, i10, -1, "net.one97.paytm.v2.features.composewidgets.gmvstreak.GmvStreakVHProvider.ComposeWidgetViewHolder.ensureComposition.<anonymous> (GmvStreakVHProvider.kt:230)");
                }
                if (!(CustomActionHelper.INSTANCE.getHostActivity(AAnYcst.this.vo5p9AUA.getContext(), AAnYcst.this.zYD7SXW6) instanceof FragmentActivity)) {
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                } else {
                    GMtmhHQ.oZ7qYn(AAnYcst.this.jdF33N(), null, null, null, sFMiYa, 0, 14);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                eszJ2B0a((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(ViewGroup root, ComposeView composeView, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
            super(root);
            Intrinsics.checkNotNullParameter(root, "root");
            Intrinsics.checkNotNullParameter(composeView, "composeView");
            this.njNibPNp = root;
            this.vo5p9AUA = composeView;
            this.gmzPK = iGAHandlerListener;
            this.zYD7SXW6 = customAction;
            this.xINpNt2d = AWBQ0Hz.ivfTYNl(new ZKBAd(null, 0, 3, null), null, 2, null);
            setmCustomAction(customAction);
            composeView.setViewCompositionStrategy(A1EmNsWL.N1vNRFSd.aXYSYCVY);
            egsKh(root, customAction);
        }

        public final void bind(View view) {
            doBinding(view);
        }

        public final void ceTXybVl(ZKBAd zKBAd) {
            this.xINpNt2d.setValue(zKBAd);
        }

        @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
        public void doBinding(View view) {
            if (view == null) {
                return;
            }
            if (H8UuVVi.osx7Pl0E(view)) {
                z3luKc(view);
                return;
            }
            if (!H8UuVVi.eszJ2B0a(view)) {
                Objects.toString(view.getStateMap());
                return;
            }
            Objects.toString(view.getStateMap());
            List<Item> items = view.getItems();
            view.isCacheResponse();
            Objects.toString(items);
            fk0tr();
            removeViewHolder(view);
        }

        public final void egsKh(ViewGroup rootView, CustomAction customAction) {
            Intrinsics.checkNotNullParameter(rootView, "rootView");
            WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
            float itemLeftMargin = widgetUtil.getItemLeftMargin();
            float wTopBottomMargin = widgetUtil.getWTopBottomMargin();
            if (customAction != null && CustomActionHelper.INSTANCE.isHomeExpEnabled(customAction)) {
                HomeRevampV3 homeRevampV3 = HomeRevampV3.INSTANCE;
                itemLeftMargin = homeRevampV3.getLEFT_RIGHT_MARGIN_V3();
                wTopBottomMargin = homeRevampV3.getTOP_BOTTOM_MARGIN_V3();
            }
            ViewGroup.LayoutParams layoutParams = rootView.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            int i10 = (int) itemLeftMargin;
            marginLayoutParams.leftMargin = i10;
            int i11 = (int) wTopBottomMargin;
            marginLayoutParams.topMargin = i11;
            marginLayoutParams.rightMargin = i10;
            marginLayoutParams.bottomMargin = i11;
            rootView.setLayoutParams(marginLayoutParams);
        }

        public final void fk0tr() {
            this.itemView.setVisibility(8);
            this.vskcqLTQ = null;
            ceTXybVl(new ZKBAd(null, jdF33N().eszJ2B0a() + 1));
            nyeBEo();
        }

        public final ZKBAd jdF33N() {
            return (ZKBAd) this.xINpNt2d.getValue();
        }

        public final void nyeBEo() {
            if (this.fdmP9GD) {
                return;
            }
            this.fdmP9GD = true;
            this.vo5p9AUA.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1688248411, true, new MY3jR()));
        }

        @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
        public void startShimmer(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            super.startShimmer(view);
            if (H8UuVVi.eLbhX59K(view)) {
                z3luKc(view);
            }
        }

        @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
        public void stopShimmer(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            super.stopShimmer(view);
            z3luKc(view);
        }

        public final void wtGiK9b(View view) {
            if (H8UuVVi.zDWsfFRp(view, this.vskcqLTQ)) {
                this.vskcqLTQ = view;
                IGAHandlerListener iGAHandlerListener = this.gmzPK;
                if (iGAHandlerListener != null) {
                    iGAHandlerListener.fireImpressionForCustomWidget(view, 0);
                }
            }
        }

        public final void z3luKc(View view) {
            ZKBAd zKBAd = new ZKBAd(view, jdF33N().eszJ2B0a() + 1);
            Jg4Z0Io9 jg4Z0Io9OyaOvpOs = GMtmhHQ.oyaOvpOs(view);
            this.itemView.setVisibility(jg4Z0Io9OyaOvpOs instanceof Jg4Z0Io9.AAnYcst ? 8 : 0);
            ceTXybVl(zKBAd);
            if (jg4Z0Io9OyaOvpOs instanceof Jg4Z0Io9.MY3jR) {
                wtGiK9b(view);
            }
            nyeBEo();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    @Override // net.one97.storefront.client.GlobalCustomWidgetHandler
    public boolean areCustomItemContentSame(View oldItem, View newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return false;
    }

    @Override // net.one97.storefront.client.GlobalCustomWidgetHandler
    public void bindViewHolderFromVertical(RecyclerView.GMtmhHQ holder, View view, List payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        AAnYcst aAnYcst = holder instanceof AAnYcst ? (AAnYcst) holder : null;
        if (aAnYcst != null) {
            aAnYcst.bind(view);
        }
    }

    @Override // net.one97.storefront.client.GlobalCustomWidgetHandler
    public RecyclerView.GMtmhHQ fetchViewHolderFromVertical(ViewGroup parent, int i10, String str, FragmentManager fragmentManager, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        composeView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        FrameLayout frameLayout = new FrameLayout(parent.getContext());
        frameLayout.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        frameLayout.addView(composeView);
        return new AAnYcst(frameLayout, composeView, iGAHandlerListener, customAction);
    }

    @Override // net.one97.storefront.client.GlobalCustomWidgetHandler
    public Object getChangePayloadFromVertical(View oldItem, View newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return null;
    }
}
