package net.one97.paytm.storefront;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.compose.material3.IvVqPzQ;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.platform.A1EmNsWL;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.deeplink.PDDeeplinkHandler;
import net.one97.storefront.client.GlobalCustomWidgetHandler;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;
import net.one97.storefront.widgets.callback.ISFContainerDataProvider;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class XbU7b implements GlobalCustomWidgetHandler {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface AAnYcst {
        void zPJpxWz(View view, List list);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class MY3jR extends RecyclerView.GMtmhHQ implements AAnYcst {
        public View gmzPK;
        public final ComposeView njNibPNp;
        public final Function3 vo5p9AUA;

        /* JADX INFO: renamed from: net.one97.paytm.storefront.XbU7b$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C2039MY3jR implements Function2 {
            public final /* synthetic */ View vo5p9AUA;

            public C2039MY3jR(View view) {
                this.vo5p9AUA = view;
            }

            public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-401862462, i10, -1, "net.one97.paytm.storefront.MTComposableVHProvider.ComposeWidgetViewHolder.bind.<anonymous> (MTComposableVHProvider.kt:158)");
                }
                MY3jR.this.vo5p9AUA.invoke(this.vo5p9AUA, sFMiYa, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                eszJ2B0a((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(ViewGroup viewGroup, ComposeView composeView, Function3 composable, CustomAction customAction) {
            super(viewGroup);
            Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
            Intrinsics.checkNotNullParameter(composeView, "composeView");
            Intrinsics.checkNotNullParameter(composable, "composable");
            this.njNibPNp = composeView;
            this.vo5p9AUA = composable;
            composeView.setViewCompositionStrategy(A1EmNsWL.N1vNRFSd.aXYSYCVY);
            bsO5Vo(viewGroup, customAction);
        }

        public final void bsO5Vo(ViewGroup rootView, CustomAction customAction) {
            ISFContainerDataProvider isfContainerDataProvider;
            Intrinsics.checkNotNullParameter(rootView, "rootView");
            if (Intrinsics.areEqual("v1", (customAction == null || (isfContainerDataProvider = customAction.getIsfContainerDataProvider()) == null) ? null : isfContainerDataProvider.getStorefrontUIType())) {
                WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
                float itemLeftMargin = widgetUtil.getItemLeftMargin();
                float wTopBottomMargin = widgetUtil.getWTopBottomMargin();
                if (CustomActionHelper.INSTANCE.isHomeExpEnabled(customAction)) {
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
        }

        @Override // net.one97.paytm.storefront.XbU7b.AAnYcst
        public void zPJpxWz(View view, List payloads) {
            Intrinsics.checkNotNullParameter(payloads, "payloads");
            Objects.toString(view != null ? view.getStateMap().get(SFConstants.LEVEL_UP_EVENT_FLUX_FIRED) : null);
            if (this.gmzPK == view) {
                if (!(view != null ? Intrinsics.areEqual(view.getStateMap().get(SFConstants.LEVEL_UP_EVENT_FLUX_FIRED), Boolean.TRUE) : false)) {
                    return;
                }
            }
            this.gmzPK = view;
            if (view != null) {
                HashMap<Object, Object> stateMap = view.getStateMap();
                Intrinsics.checkNotNullExpressionValue(stateMap, "getStateMap(...)");
                stateMap.put(SFConstants.LEVEL_UP_EVENT_FLUX_FIRED, Boolean.FALSE);
            }
            this.njNibPNp.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-401862462, true, new C2039MY3jR(view)));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class RFQ3AA8 implements Function3 {
        public final /* synthetic */ XbU7b gmzPK;
        public final /* synthetic */ ComposeView njNibPNp;
        public final /* synthetic */ CustomAction vo5p9AUA;
        public final /* synthetic */ boolean zYD7SXW6;

        public RFQ3AA8(ComposeView composeView, CustomAction customAction, XbU7b xbU7b, boolean z10) {
            this.njNibPNp = composeView;
            this.vo5p9AUA = customAction;
            this.gmzPK = xbU7b;
            this.zYD7SXW6 = z10;
        }

        public final void eszJ2B0a(View view, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1887638797, i10, -1, "net.one97.paytm.storefront.MTComposableVHProvider.fetchViewHolderFromVertical.<anonymous> (MTComposableVHProvider.kt:64)");
            }
            Activity hostActivity = CustomActionHelper.INSTANCE.getHostActivity(this.njNibPNp.getContext(), this.vo5p9AUA);
            if ((hostActivity instanceof FragmentActivity) && view != null) {
                if (Intrinsics.areEqual("user_qr_details", this.gmzPK.aXYSYCVY(view))) {
                    sFMiYa.rJCQt16(852209916);
                    com.paytm.android.receivemoney.MY3jR mY3jRDUI84 = PDDeeplinkHandler.eszJ2B0a.dUI84((FragmentActivity) hostActivity);
                    boolean z10 = this.zYD7SXW6;
                    mY3jRDUI84.ivfTYNl(CollectionsKt.listOf(view));
                    mY3jRDUI84.eszJ2B0a(z10, sFMiYa, 0);
                    sFMiYa.uYRSwDm();
                } else if (Intrinsics.areEqual("user_profile_details", this.gmzPK.aXYSYCVY(view))) {
                    sFMiYa.rJCQt16(852537307);
                    com.paytm.android.receivemoney.MY3jR mY3jRDUI85 = PDDeeplinkHandler.eszJ2B0a.dUI84((FragmentActivity) hostActivity);
                    boolean z11 = this.zYD7SXW6;
                    mY3jRDUI85.ivfTYNl(CollectionsKt.listOf(view));
                    mY3jRDUI85.osx7Pl0E(z11, sFMiYa, 0);
                    sFMiYa.uYRSwDm();
                } else {
                    sFMiYa.rJCQt16(852810634);
                    this.gmzPK.eLbhX59K(view, sFMiYa, i10 & 14);
                    sFMiYa.uYRSwDm();
                }
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((View) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final Unit zDWsfFRp(XbU7b xbU7b, View view, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        xbU7b.eLbhX59K(view, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public final String aXYSYCVY(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return view.getPropertiesMap().getString("custom_type");
    }

    @Override // net.one97.storefront.client.GlobalCustomWidgetHandler
    public boolean areCustomItemContentSame(View oldItem, View newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // net.one97.storefront.client.GlobalCustomWidgetHandler
    public void bindViewHolderFromVertical(RecyclerView.GMtmhHQ holder, View view, List payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        AAnYcst aAnYcst = holder instanceof AAnYcst ? (AAnYcst) holder : null;
        if (aAnYcst != null) {
            aAnYcst.zPJpxWz(view, payloads);
        }
    }

    public final void eLbhX59K(final View view, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(614590105);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(view) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(this) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(614590105, i11, -1, "net.one97.paytm.storefront.MTComposableVHProvider.defaultComposable (MTComposableVHProvider.kt:170)");
            }
            sFMiYa2 = sFMiYaMK94T;
            IvVqPzQ.aXYSYCVY("Default UI for which view.properties.customType is " + (view != null ? aXYSYCVY(view) : null) + " and composable definition is missing", androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.JQAVH.eszJ2B0a, ANa7XE.aXYSYCVY.zDWsfFRp(), null, 2, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa2, 48, 0, 131068);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.storefront.N1vNRFSd
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return XbU7b.zDWsfFRp(this.njNibPNp, view, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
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
        return new MY3jR(frameLayout, composeView, androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(1887638797, true, new RFQ3AA8(composeView, customAction, this, CustomActionHelper.INSTANCE.isDarkModeEnabled(customAction))), customAction);
    }

    @Override // net.one97.storefront.client.GlobalCustomWidgetHandler
    public Object getChangePayloadFromVertical(View oldItem, View newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return null;
    }
}
