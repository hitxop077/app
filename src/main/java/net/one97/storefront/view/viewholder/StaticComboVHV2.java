package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.client.SFRVAdapter;
import net.one97.storefront.databinding.ItemImageBannerComboBinding;
import net.one97.storefront.databinding.ItemRvWithHeaderFooterBinding;
import net.one97.storefront.databinding.LytRvBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Header;
import net.one97.storefront.utils.DataBindingUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0003\u0014\u0015\u0016B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lnet/one97/storefront/view/viewholder/StaticComboVHV2;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "binding", "Lnet/one97/storefront/databinding/ItemRvWithHeaderFooterBinding;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lnet/one97/storefront/databinding/ItemRvWithHeaderFooterBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;Landroid/view/ViewGroup;)V", "adapter", "Lnet/one97/storefront/view/viewholder/StaticComboVHV2$ViewAdapter;", "footerView", "Landroid/view/View;", "doBinding", "", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "Companion", "ViewAdapter", "ISfStaticComboV2SubWidget", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StaticComboVHV2 extends ClickableRVChildViewHolder {
    private static final Map<String, Pair<Integer, Integer>> MAP;
    public static final int OVERSCROLL_MODE = 2;
    private ViewAdapter adapter;
    private final ItemRvWithHeaderFooterBinding binding;
    private View footerView;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R)\u0010\u0006\u001a\u001a\u0012\u0004\u0012\u00020\b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lnet/one97/storefront/view/viewholder/StaticComboVHV2$Companion;", "", "<init>", "()V", "OVERSCROLL_MODE", "", "MAP", "", "", "Lkotlin/Pair;", "getMAP", "()Ljava/util/Map;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Map<String, Pair<Integer, Integer>> getMAP() {
            return StaticComboVHV2.MAP;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bb\u0018\u0000 \u00032\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/storefront/view/viewholder/StaticComboVHV2$ISfStaticComboV2SubWidget;", "", "SfComboSubV2Widget", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface ISfStaticComboV2SubWidget {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = Companion.$$INSTANCE;
        public static final int TYPE_COMBO_2X1 = 4;
        public static final int TYPE_COMBO_CAROUSEL_NX2_PORTRAIT = 2;
        public static final int TYPE_COMBO_CAROUSEL_SQUARE = 1;
        public static final int TYPE_COMBO_RECTANGLE_V2_STATIC = 0;
        public static final int TYPE_COMBO_THIN_BANNER = 3;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lnet/one97/storefront/view/viewholder/StaticComboVHV2$ISfStaticComboV2SubWidget$Companion;", "", "<init>", "()V", "TYPE_COMBO_RECTANGLE_V2_STATIC", "", "TYPE_COMBO_CAROUSEL_SQUARE", "TYPE_COMBO_CAROUSEL_NX2_PORTRAIT", "TYPE_COMBO_THIN_BANNER", "TYPE_COMBO_2X1", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            public static final int TYPE_COMBO_2X1 = 4;
            public static final int TYPE_COMBO_CAROUSEL_NX2_PORTRAIT = 2;
            public static final int TYPE_COMBO_CAROUSEL_SQUARE = 1;
            public static final int TYPE_COMBO_RECTANGLE_V2_STATIC = 0;
            public static final int TYPE_COMBO_THIN_BANNER = 3;

            private Companion() {
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        @Retention(RetentionPolicy.RUNTIME)
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0086\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lnet/one97/storefront/view/viewholder/StaticComboVHV2$ISfStaticComboV2SubWidget$SfComboSubV2Widget;", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public @interface SfComboSubV2Widget {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005H\u0016¨\u0006\f"}, d2 = {"Lnet/one97/storefront/view/viewholder/StaticComboVHV2$ViewAdapter;", "Lnet/one97/storefront/client/SFRVAdapter;", "<init>", "()V", "getItemViewType", "", "position", "onCreateViewHolder", "Lnet/one97/storefront/view/viewholder/SFBaseViewHolder;", "parent", "Landroid/view/ViewGroup;", "viewType", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ViewAdapter extends SFRVAdapter {
        public static final int $stable = 0;

        public ViewAdapter() {
            super(null, 1, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // net.one97.storefront.client.SFRVHybridAdapter, androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public int getItemViewType(int position) {
            Object item = getItem(position);
            Intrinsics.checkNotNull(item, "null cannot be cast to non-null type net.one97.storefront.modal.sfcommon.View");
            String type = ((net.one97.storefront.modal.sfcommon.View) item).getType();
            if (type != null) {
                switch (type.hashCode()) {
                    case -1802700372:
                        if (type.equals(ViewHolderFactory.TYPE_COMBO_2X1)) {
                            return 4;
                        }
                        break;
                    case -1613427935:
                        if (type.equals(ViewHolderFactory.TYPE_COMBO_THIN_BANNER)) {
                            return 3;
                        }
                        break;
                    case -374373054:
                        type.equals(ViewHolderFactory.TYPE_COMBO_RECTANGLE_V2_STATIC);
                        return 0;
                    case 823913722:
                        if (type.equals(ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2_PORTRAIT)) {
                            return 2;
                        }
                        break;
                    case 1880839740:
                        if (type.equals(ViewHolderFactory.TYPE_COMBO_CAROUSEL_SQUARE)) {
                            return 1;
                        }
                        break;
                }
            }
            return 0;
        }

        @Override // net.one97.storefront.client.SFRVHybridAdapter, androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public SFBaseViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            Integer first;
            Intrinsics.checkNotNullParameter(parent, "parent");
            if (viewType == 0) {
                androidx.databinding.VI3TfJlk viewBinding = DataBindingUtils.getViewBinding(parent, R.layout.lyt_rv);
                Intrinsics.checkNotNullExpressionValue(viewBinding, "getViewBinding(...)");
                return new StaticComboNX3VH((LytRvBinding) viewBinding, getGaListener(), getCustomAction(), ViewHolderFactory.TYPE_COMBO_RECTANGLE_V2_STATIC, parent, ViewHolderFactory.TYPE_COMBO_STATIC_V2, getItemCount());
            }
            if (viewType == 1) {
                Pair<Integer, Integer> pair = StaticComboVHV2.INSTANCE.getMAP().get(ViewHolderFactory.TYPE_COMBO_CAROUSEL_SQUARE);
                first = pair != null ? pair.getFirst() : null;
                Intrinsics.checkNotNull(first);
                androidx.databinding.VI3TfJlk viewBinding2 = DataBindingUtils.getViewBinding(parent, first.intValue());
                Intrinsics.checkNotNullExpressionValue(viewBinding2, "getViewBinding(...)");
                return new StaticComboPortraitVH((ItemImageBannerComboBinding) viewBinding2, getGaListener(), getCustomAction(), ViewHolderFactory.TYPE_COMBO_CAROUSEL_SQUARE, parent, ViewHolderFactory.TYPE_COMBO_STATIC_V2, getItemCount());
            }
            if (viewType == 2) {
                Pair<Integer, Integer> pair2 = StaticComboVHV2.INSTANCE.getMAP().get(ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2_PORTRAIT);
                first = pair2 != null ? pair2.getFirst() : null;
                Intrinsics.checkNotNull(first);
                androidx.databinding.VI3TfJlk viewBinding3 = DataBindingUtils.getViewBinding(parent, first.intValue());
                Intrinsics.checkNotNullExpressionValue(viewBinding3, "getViewBinding(...)");
                return new StaticComboPortraitVH((ItemImageBannerComboBinding) viewBinding3, getGaListener(), getCustomAction(), ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2_PORTRAIT, parent, ViewHolderFactory.TYPE_COMBO_STATIC_V2, getItemCount());
            }
            if (viewType == 3) {
                Pair<Integer, Integer> pair3 = StaticComboVHV2.INSTANCE.getMAP().get(ViewHolderFactory.TYPE_COMBO_THIN_BANNER);
                first = pair3 != null ? pair3.getFirst() : null;
                Intrinsics.checkNotNull(first);
                androidx.databinding.VI3TfJlk viewBinding4 = DataBindingUtils.getViewBinding(parent, first.intValue());
                Intrinsics.checkNotNullExpressionValue(viewBinding4, "getViewBinding(...)");
                return new StaticComboPortraitVH((ItemImageBannerComboBinding) viewBinding4, getGaListener(), getCustomAction(), ViewHolderFactory.TYPE_COMBO_THIN_BANNER, parent, ViewHolderFactory.TYPE_COMBO_STATIC_V2, getItemCount());
            }
            if (viewType == 4) {
                androidx.databinding.VI3TfJlk viewBinding5 = DataBindingUtils.getViewBinding(parent, R.layout.lyt_rv);
                Intrinsics.checkNotNullExpressionValue(viewBinding5, "getViewBinding(...)");
                return new StaticComboNX3VH((LytRvBinding) viewBinding5, getGaListener(), getCustomAction(), ViewHolderFactory.TYPE_COMBO_2X1, parent, ViewHolderFactory.TYPE_COMBO_STATIC_V2, getItemCount());
            }
            Pair<Integer, Integer> pair4 = StaticComboVHV2.INSTANCE.getMAP().get(ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2_PORTRAIT);
            first = pair4 != null ? pair4.getFirst() : null;
            Intrinsics.checkNotNull(first);
            androidx.databinding.VI3TfJlk viewBinding6 = DataBindingUtils.getViewBinding(parent, first.intValue());
            Intrinsics.checkNotNullExpressionValue(viewBinding6, "getViewBinding(...)");
            return new StaticComboPortraitVH((ItemImageBannerComboBinding) viewBinding6, getGaListener(), getCustomAction(), ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2_PORTRAIT, parent, ViewHolderFactory.TYPE_COMBO_STATIC_V2, getItemCount());
        }
    }

    static {
        Pair pair = new Pair(ViewHolderFactory.TYPE_COMBO_RECTANGLE_V2_STATIC, new Pair(Integer.valueOf(R.layout.item_static_combo_nx2), 48));
        int i10 = R.layout.item_image_banner_combo;
        MAP = MapsKt.mapOf(pair, new Pair(ViewHolderFactory.TYPE_COMBO_CAROUSEL_SQUARE, new Pair(Integer.valueOf(i10), 52)), new Pair(ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2_PORTRAIT, new Pair(Integer.valueOf(i10), 48)), new Pair(ViewHolderFactory.TYPE_COMBO_THIN_BANNER, new Pair(Integer.valueOf(i10), 26)), new Pair(ViewHolderFactory.TYPE_COMBO_2X1, new Pair(Integer.valueOf(R.layout.item_smart_grp_grid_combo), 26)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StaticComboVHV2(ItemRvWithHeaderFooterBinding binding, IGAHandlerListener iGAHandlerListener, CustomAction customAction, ViewGroup parent) {
        super(binding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.binding = binding;
        final Context context = getContext();
        binding.accRvThinBanner.setLayoutManager(new LinearLayoutManager(context) { // from class: net.one97.storefront.view.viewholder.StaticComboVHV2$myLinearLayoutManager$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.VI3TfJlk
            public boolean canScrollHorizontally() {
                return false;
            }
        });
        ViewAdapter viewAdapter = new ViewAdapter();
        viewAdapter.setGaListener(iGAHandlerListener);
        viewAdapter.setCustomAction(customAction);
        this.adapter = viewAdapter;
        binding.accRvThinBanner.setOverScrollMode(2);
        binding.accRvThinBanner.setAdapter(this.adapter);
        binding.accRvThinBanner.addItemDecoration(new RecyclerView.U080F() { // from class: net.one97.storefront.view.viewholder.StaticComboVHV2.2
            @Override // androidx.recyclerview.widget.RecyclerView.U080F
            public void getItemOffsets(Rect outRect, View view, RecyclerView parent2, RecyclerView.IMpOqqn state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent2, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                if (Intrinsics.areEqual(StaticComboVHV2.this.getStorefrontUIType(), "v1")) {
                    outRect.right = (int) WidgetUtil.INSTANCE.getItemRightMargin();
                } else {
                    outRect.right = (int) WidgetUtil.INSTANCE.getWLeftRightMarginV2();
                }
            }
        });
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(net.one97.storefront.modal.sfcommon.View view) {
        String altImageUrl;
        Header header;
        super.doBinding(view);
        if (ClickableRVChildViewHolder.isValidTextFooter(view)) {
            androidx.databinding.Gyx10a viewstubFooter = this.binding.viewstubFooter;
            Intrinsics.checkNotNullExpressionValue(viewstubFooter, "viewstubFooter");
            if (viewstubFooter.rjljd6i() != null && !viewstubFooter.zPJpxWz()) {
                ViewStub viewStubRjljd6i = viewstubFooter.rjljd6i();
                View viewInflate = viewStubRjljd6i != null ? viewStubRjljd6i.inflate() : null;
                this.footerView = viewInflate;
                if (viewInflate != null) {
                    viewInflate.setVisibility(0);
                }
            }
            View view2 = this.footerView;
            if (view2 != null) {
                view2.setVisibility(0);
            }
        } else {
            View view3 = this.footerView;
            if (view3 != null && view3 != null) {
                view3.setVisibility(8);
            }
        }
        this.binding.setView(view);
        this.binding.setHandler(this);
        if (TextUtils.isEmpty(getViewAllDeepLink(view))) {
            this.binding.headerTitle.setForeground(null);
        } else {
            this.binding.headerTitle.setForeground(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), R.drawable.sf_item_list_ripple));
        }
        if (TextUtils.isEmpty((view == null || (header = view.getHeader()) == null) ? null : header.getUrl())) {
            this.binding.overlay.setForeground(null);
        } else {
            this.binding.overlay.setForeground(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), R.drawable.sf_item_list_ripple));
        }
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList<net.one97.storefront.modal.sfcommon.View> subViews = view.getSubViews();
            if (subViews != null) {
                for (net.one97.storefront.modal.sfcommon.View view4 : subViews) {
                    view4.setParentPos(String.valueOf(getAdapterPosition() + 1));
                    arrayList.add(view4);
                }
            }
            this.adapter.submitList(arrayList);
            WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ConstraintLayout accClParent = this.binding.accClParent;
            Intrinsics.checkNotNullExpressionValue(accClParent, "accClParent");
            widgetUtil.setBgAndRadiusV2(view, context, accClParent, null);
            Header header2 = view.getHeader();
            if (header2 == null || (altImageUrl = header2.getAltImageUrl()) == null) {
                Object obj = view.getPropertiesMap().get("left_tab_image_url");
                altImageUrl = obj instanceof String ? (String) obj : null;
            }
            if (altImageUrl != null && altImageUrl.length() != 0) {
                Header header3 = view.getHeader();
                if (!TextUtils.isEmpty(header3 != null ? header3.getTitle() : null)) {
                    Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), R.drawable.circle_filled);
                    GradientDrawable gradientDrawable = drawableOsx7Pl0E instanceof GradientDrawable ? (GradientDrawable) drawableOsx7Pl0E : null;
                    if (gradientDrawable != null) {
                        gradientDrawable.clearColorFilter();
                        gradientDrawable.setColor(fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), R.color.color_E0E0E0));
                    }
                    com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
                    Context context2 = this.binding.getRoot().getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context2), altImageUrl, null, 2, null).ivfTYNl(B7.AAnYcst.ALL).pwNLHN6(false).e13FQ6(true).zPJpxWz(drawableOsx7Pl0E).aB0u11(drawableOsx7Pl0E), this.binding.iconStart, null, 2, null);
                    this.binding.iconStart.setVisibility(0);
                    this.binding.iconEndView.setVisibility(0);
                    return;
                }
            }
            this.binding.iconStart.setVisibility(8);
            this.binding.iconEndView.setVisibility(8);
        }
    }
}
