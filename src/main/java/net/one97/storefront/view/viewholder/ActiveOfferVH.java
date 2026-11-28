package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.databinding.CbActiveOffersVhBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.adapter.ActiveOfferAdapter;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001'B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u0010\u001b\u001a\u00020\u001cH\u0002J\u0012\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0002J\b\u0010 \u001a\u00020\u001cH\u0002J\u0010\u0010!\u001a\u00020\u001a2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fJ\u0012\u0010\"\u001a\u00020\u001c2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0014J\u0012\u0010#\u001a\u00020\u001c2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0002J\u0010\u0010$\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\u0010\u0010%\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010&\u001a\u00020\u001cH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0003X\u0082D¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lnet/one97/storefront/view/viewholder/ActiveOfferVH;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "type", "", "binding", "Lnet/one97/storefront/databinding/CbActiveOffersVhBinding;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "<init>", "(ILnet/one97/storefront/databinding/CbActiveOffersVhBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "getType", "()I", "getBinding", "()Lnet/one97/storefront/databinding/CbActiveOffersVhBinding;", "getGaListener", "()Lnet/one97/storefront/listeners/IGAHandlerListener;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "adapter", "Lnet/one97/storefront/view/adapter/ActiveOfferAdapter;", "layoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "MAX_ITEMS_IN_LIST", "isCashbackActiveOffersHomeRevampV3", "", "applyCashbackActiveOffersRevampV3Layout", "", "applyCashbackActiveOffersRevampHeaderStyles", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "applyCashbackActiveOffersRevampHeaderMargins", "checkCashbackActiveOffersInlineViewAllVisibility", "doBinding", "setListAdapterData", "startShimmer", "stopShimmer", "applyCashbackActiveOffersShimmerPalette", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ActiveOfferVH extends ClickableRVChildViewHolder {
    private final int MAX_ITEMS_IN_LIST;
    private ActiveOfferAdapter adapter;
    private final CbActiveOffersVhBinding binding;
    private final CustomAction customAction;
    private final IGAHandlerListener gaListener;
    private LinearLayoutManager layoutManager;
    private final int type;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006\b"}, d2 = {"Lnet/one97/storefront/view/viewholder/ActiveOfferVH$Companion;", "", "<init>", "()V", "shouldApplyCashbackActiveOffersHomeRevampV3", "", "storefrontUiType", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final boolean shouldApplyCashbackActiveOffersHomeRevampV3(String storefrontUiType) {
            return StringsKt.equals("v1", storefrontUiType, true);
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActiveOfferVH(int i10, CbActiveOffersVhBinding binding, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        ViewStub viewStubRjljd6i;
        super(binding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.type = i10;
        this.binding = binding;
        this.gaListener = iGAHandlerListener;
        this.customAction = customAction;
        this.MAX_ITEMS_IN_LIST = 7;
        if (binding != null) {
            binding.setVariable(net.one97.paytm.common.widgets.RFQ3AA8.eszJ2B0a, customAction);
        }
        binding.cbRvActiveOffers.setNestedScrollingEnabled(false);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(binding.cbRvActiveOffers.getContext(), 0, false);
        this.layoutManager = linearLayoutManager;
        binding.cbRvActiveOffers.setLayoutManager(linearLayoutManager);
        ActiveOfferAdapter activeOfferAdapter = new ActiveOfferAdapter(i10, null, iGAHandlerListener, customAction);
        this.adapter = activeOfferAdapter;
        binding.cbRvActiveOffers.setAdapter(activeOfferAdapter);
        binding.cbRvActiveOffers.setItemAnimator(null);
        if (isCashbackActiveOffersHomeRevampV3()) {
            applyCashbackActiveOffersRevampV3Layout();
            applyCashbackActiveOffersRevampHeaderStyles(null);
        }
        androidx.databinding.Gyx10a headerViewStub = binding.headerViewStub;
        Intrinsics.checkNotNullExpressionValue(headerViewStub, "headerViewStub");
        if (headerViewStub.rjljd6i() == null || headerViewStub.zPJpxWz() || (viewStubRjljd6i = headerViewStub.rjljd6i()) == null) {
            return;
        }
        viewStubRjljd6i.inflate();
    }

    private final void applyCashbackActiveOffersRevampHeaderMargins() {
        int dimensionPixelSize = this.binding.getRoot().getResources().getDimensionPixelSize(R.dimen.dimen_12dp);
        ViewGroup.LayoutParams layoutParams = this.binding.viewName.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            HomeRevampV3 homeRevampV3 = HomeRevampV3.INSTANCE;
            layoutParams2.setMarginStart(homeRevampV3.getLEFT_RIGHT_MARGIN_V3() + dimensionPixelSize);
            layoutParams2.setMarginEnd(p497q7.LNd998w.osx7Pl0E(8));
            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = homeRevampV3.getSPACE_TITLE_TOP();
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = 0;
            this.binding.viewName.setLayoutParams(layoutParams2);
        }
        ViewGroup.LayoutParams layoutParams3 = this.binding.viewAll.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams4 = layoutParams3 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams3 : null;
        if (layoutParams4 != null) {
            layoutParams4.setMarginStart(dimensionPixelSize);
            layoutParams4.setMarginEnd(HomeRevampV3.INSTANCE.getLEFT_RIGHT_MARGIN_V3() + dimensionPixelSize);
            this.binding.viewAll.setLayoutParams(layoutParams4);
        }
    }

    private final void applyCashbackActiveOffersRevampHeaderStyles(View view) {
        CustomAction customAction = this.customAction;
        if (customAction != null) {
            HomeRevampV3.updateHeaderV1ForRevampV3(this.binding.viewName, null, customAction);
        }
        TextView viewAll = this.binding.viewAll;
        Intrinsics.checkNotNullExpressionValue(viewAll, "viewAll");
        HomeRevampV3.bindInlineViewTabStyle(viewAll, view, this.customAction, getStorefrontUIType());
        applyCashbackActiveOffersRevampHeaderMargins();
    }

    private final void applyCashbackActiveOffersRevampV3Layout() {
        int dimensionPixelSize = this.binding.getRoot().getResources().getDimensionPixelSize(R.dimen.dimen_6dp);
        HomeRevampV3 homeRevampV3 = HomeRevampV3.INSTANCE;
        float fCoerceAtLeast = RangesKt.coerceAtLeast(homeRevampV3.getLEFT_RIGHT_MARGIN_V3() - dimensionPixelSize, 0);
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        RecyclerView cbRvActiveOffers = this.binding.cbRvActiveOffers;
        Intrinsics.checkNotNullExpressionValue(cbRvActiveOffers, "cbRvActiveOffers");
        widgetUtil.setWidgetContainerPadding(cbRvActiveOffers, fCoerceAtLeast, 0.0f, fCoerceAtLeast, -1.0f);
        this.binding.cbRvActiveOffers.setClipToPadding(false);
        ViewGroup.LayoutParams layoutParams = this.binding.cbRvActiveOffers.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = RangesKt.coerceAtLeast(homeRevampV3.getSPACE_TITLE_TOP() - p497q7.LNd998w.osx7Pl0E(4), 0);
            this.binding.cbRvActiveOffers.setLayoutParams(marginLayoutParams);
        }
        LinearLayout parentCbActiveOffersVh = this.binding.parentCbActiveOffersVh;
        Intrinsics.checkNotNullExpressionValue(parentCbActiveOffersVh, "parentCbActiveOffersVh");
        widgetUtil.setWidgetContainerPadding(parentCbActiveOffersVh, -1.0f, homeRevampV3.getTOP_BOTTOM_MARGIN_V3(), -1.0f, homeRevampV3.getTOP_BOTTOM_MARGIN_V3());
        ViewGroup.LayoutParams layoutParams2 = this.binding.getRoot().getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        if (marginLayoutParams2 != null) {
            marginLayoutParams2.topMargin = 0;
            marginLayoutParams2.bottomMargin = 0;
            this.binding.getRoot().setLayoutParams(marginLayoutParams2);
        }
        CbActiveOffersVhBinding cbActiveOffersVhBinding = this.binding;
        cbActiveOffersVhBinding.shimmerLayout.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(cbActiveOffersVhBinding.getRoot().getContext(), android.R.color.transparent));
    }

    private final void applyCashbackActiveOffersShimmerPalette() {
        Drawable drawableMutate;
        Context context = this.binding.getRoot().getContext();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        Drawable drawable = null;
        gradientDrawable.setColor(ColorStateList.valueOf(resolveColorInVH(SFPalette.BG.SHIMMER_BG_COLOR, (String) null, R.color.sf_white)));
        Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context, R.drawable.sf_cb_active_offers_shimmer_fg);
        if (drawableOsx7Pl0E != null && (drawableMutate = drawableOsx7Pl0E.mutate()) != null) {
            Intrinsics.checkNotNull(context);
            drawableMutate.setTint(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.SHIMMER_FG_COLOR, R.color.color_F5F9FE, null, this.customAction), false, 4, null));
            drawable = drawableMutate;
        }
        this.binding.shimmerView.setBackground(new LayerDrawable(new Drawable[]{gradientDrawable, drawable}));
    }

    private final boolean isCashbackActiveOffersHomeRevampV3() {
        return INSTANCE.shouldApplyCashbackActiveOffersHomeRevampV3(getStorefrontUIType());
    }

    private final void setListAdapterData(View view) {
        List<Item> arrayList;
        if (view == null || (arrayList = view.getItems()) == null) {
            arrayList = new ArrayList<>();
        }
        ActiveOfferAdapter activeOfferAdapter = this.adapter;
        if (activeOfferAdapter != null) {
            activeOfferAdapter.setData(view, arrayList.subList(0, Math.min(this.MAX_ITEMS_IN_LIST, arrayList.size())), view != null ? view.getId() : null);
        }
    }

    @JvmStatic
    public static final boolean shouldApplyCashbackActiveOffersHomeRevampV3(String str) {
        return INSTANCE.shouldApplyCashbackActiveOffersHomeRevampV3(str);
    }

    public final boolean checkCashbackActiveOffersInlineViewAllVisibility(View view) {
        return HomeRevampV3.shouldShowInlineViewTabV3(view);
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(View view) {
        super.doBinding(view);
        if (view != null) {
            List<Item> items = view.getItems();
            Item item = items != null ? (Item) CollectionsKt.getOrNull(items, 0) : null;
            if (item != null) {
                Long l10 = item.getmItemId();
                if (l10 != null && l10.longValue() == -1) {
                    this.binding.getRoot().setVisibility(8);
                    return;
                }
                this.binding.getRoot().setVisibility(0);
                Object obj = view.getStateMap().get(SFConstants.SHOW_SHIMMER);
                if (Intrinsics.areEqual(obj instanceof Boolean ? (Boolean) obj : null, Boolean.FALSE)) {
                    this.binding.setView(view);
                    this.binding.setHandler(this);
                    setListAdapterData(view);
                    setGAData(view.getGaData());
                    this.binding.executePendingBindings();
                    if (isCashbackActiveOffersHomeRevampV3()) {
                        applyCashbackActiveOffersRevampV3Layout();
                        applyCashbackActiveOffersRevampHeaderStyles(view);
                    }
                }
            }
        }
    }

    public final CbActiveOffersVhBinding getBinding() {
        return this.binding;
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }

    public final IGAHandlerListener getGaListener() {
        return this.gaListener;
    }

    public final int getType() {
        return this.type;
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
    public void startShimmer(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.startShimmer(view);
        applyCashbackActiveOffersShimmerPalette();
        this.binding.parentCbActiveOffersVh.setVisibility(4);
        this.binding.shimmerView.setVisibility(0);
        this.binding.shimmerLayout.yxejkub();
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
    public void stopShimmer(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.stopShimmer(view);
        this.binding.parentCbActiveOffersVh.setVisibility(0);
        this.binding.shimmerView.setVisibility(8);
        this.binding.shimmerLayout.mTWLV();
        if (isCashbackActiveOffersHomeRevampV3()) {
            applyCashbackActiveOffersRevampV3Layout();
            applyCashbackActiveOffersRevampHeaderStyles(view);
        }
    }
}
