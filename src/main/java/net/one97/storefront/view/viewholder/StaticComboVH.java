package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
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
import net.one97.storefront.client.internal.SfDiffCallback;
import net.one97.storefront.databinding.ItemBorderCardRootRvBinding;
import net.one97.storefront.databinding.ItemComboReminderBinding;
import net.one97.storefront.databinding.ItemImageBannerComboBinding;
import net.one97.storefront.databinding.LytRvBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.DataBindingUtils;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0003\u0013\u0014\u0015B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0012\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lnet/one97/storefront/view/viewholder/StaticComboVH;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "binding", "Lnet/one97/storefront/databinding/ItemBorderCardRootRvBinding;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lnet/one97/storefront/databinding/ItemBorderCardRootRvBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;Landroid/view/ViewGroup;)V", "adapter", "Lnet/one97/storefront/view/viewholder/StaticComboVH$ViewAdapter;", "updateWidgetForV2AndDarkType", "", "doBinding", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "Companion", "ViewAdapter", "ISfStaticComboSubWidget", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StaticComboVH extends ClickableRVChildViewHolder {
    private ViewAdapter adapter;
    private final ItemBorderCardRootRvBinding binding;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Map<String, Pair<Integer, Integer>> MAP = MapsKt.mapOf(new Pair(ViewHolderFactory.TYPE_COMBO_RECTANGLE_V2_STATIC, new Pair(Integer.valueOf(R.layout.item_static_combo_nx3), 60)), new Pair(ViewHolderFactory.TYPE_COMBO_RECTANGLE_STATIC, new Pair(Integer.valueOf(R.layout.item_static_combo_nx2), 60)), new Pair(ViewHolderFactory.TYPE_COMBO_GRID_NX2_STATIC, new Pair(Integer.valueOf(R.layout.item_smart_grp_grid_combo), 60)), new Pair(ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2_PORTRAIT, new Pair(Integer.valueOf(R.layout.item_image_banner_combo), 40)), new Pair(ViewHolderFactory.TYPE_COMBO_REMINDER, new Pair(Integer.valueOf(R.layout.item_combo_reminder), 40)));

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R)\u0010\u0004\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lnet/one97/storefront/view/viewholder/StaticComboVH$Companion;", "", "<init>", "()V", "MAP", "", "", "Lkotlin/Pair;", "", "getMAP", "()Ljava/util/Map;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Map<String, Pair<Integer, Integer>> getMAP() {
            return StaticComboVH.MAP;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bb\u0018\u0000 \u00032\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/storefront/view/viewholder/StaticComboVH$ISfStaticComboSubWidget;", "", "SfComboSubWidget", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface ISfStaticComboSubWidget {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = Companion.$$INSTANCE;
        public static final int TYPE_COMBO_GRID_NX2_STATIC = 2;
        public static final int TYPE_COMBO_PORTRAIT_STATIC = 3;
        public static final int TYPE_COMBO_RECTANGLE_STATIC = 1;
        public static final int TYPE_COMBO_RECTANGLE_V2_STATIC = 0;
        public static final int TYPE_COMBO_REMINDER = 4;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lnet/one97/storefront/view/viewholder/StaticComboVH$ISfStaticComboSubWidget$Companion;", "", "<init>", "()V", "TYPE_COMBO_RECTANGLE_V2_STATIC", "", "TYPE_COMBO_RECTANGLE_STATIC", "TYPE_COMBO_GRID_NX2_STATIC", "TYPE_COMBO_PORTRAIT_STATIC", "TYPE_COMBO_REMINDER", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            public static final int TYPE_COMBO_GRID_NX2_STATIC = 2;
            public static final int TYPE_COMBO_PORTRAIT_STATIC = 3;
            public static final int TYPE_COMBO_RECTANGLE_STATIC = 1;
            public static final int TYPE_COMBO_RECTANGLE_V2_STATIC = 0;
            public static final int TYPE_COMBO_REMINDER = 4;

            private Companion() {
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        @Retention(RetentionPolicy.RUNTIME)
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0086\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lnet/one97/storefront/view/viewholder/StaticComboVH$ISfStaticComboSubWidget$SfComboSubWidget;", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public @interface SfComboSubWidget {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005H\u0016¨\u0006\f"}, d2 = {"Lnet/one97/storefront/view/viewholder/StaticComboVH$ViewAdapter;", "Lnet/one97/storefront/client/SFRVAdapter;", "<init>", "()V", "getItemViewType", "", "position", "onCreateViewHolder", "Lnet/one97/storefront/view/viewholder/SFBaseViewHolder;", "parent", "Landroid/view/ViewGroup;", "viewType", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ViewAdapter extends SFRVAdapter {
        public static final int $stable = 0;

        public ViewAdapter() {
            super(new SfDiffCallback() { // from class: net.one97.storefront.view.viewholder.StaticComboVH.ViewAdapter.1
                private final boolean areSFViewSame(View oldItem, View newItem) {
                    return false;
                }

                @Override // net.one97.storefront.client.internal.SfDiffCallback, androidx.recyclerview.widget.JQAVH.XbU7b
                public boolean areContentsTheSame(Object oldItem, Object newItem) {
                    Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                    Intrinsics.checkNotNullParameter(newItem, "newItem");
                    boolean zAreSFViewSame = ((oldItem instanceof View) && (newItem instanceof View)) ? areSFViewSame((View) oldItem, (View) newItem) : areCustomItemContentSame(oldItem, newItem);
                    View view = newItem instanceof View ? (View) newItem : null;
                    LogUtils.d("SfDiffCallback", "areContentsTheSame " + zAreSFViewSame + "  " + (view != null ? view.getType() : null));
                    return zAreSFViewSame;
                }

                @Override // net.one97.storefront.client.internal.SfDiffCallback, androidx.recyclerview.widget.JQAVH.XbU7b
                public boolean areItemsTheSame(Object oldItem, Object newItem) {
                    Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                    Intrinsics.checkNotNullParameter(newItem, "newItem");
                    boolean z10 = oldItem instanceof View;
                    boolean zAreCustomItemSame = false;
                    if (z10 && (newItem instanceof View)) {
                        View view = (View) oldItem;
                        if (view.getId() != null && view.getId().equals(((View) newItem).getId())) {
                            zAreCustomItemSame = true;
                        }
                    } else if (!z10 && !(newItem instanceof View)) {
                        zAreCustomItemSame = areCustomItemSame(oldItem, newItem);
                    }
                    View view2 = newItem instanceof View ? (View) newItem : null;
                    LogUtils.d("SfDiffCallback", "areItemsTheSame " + zAreCustomItemSame + " " + (view2 != null ? view2.getType() : null));
                    return zAreCustomItemSame;
                }

                @Override // net.one97.storefront.client.internal.SfDiffCallback, androidx.recyclerview.widget.JQAVH.XbU7b
                public Object getChangePayload(Object oldItem, Object newItem) {
                    Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                    Intrinsics.checkNotNullParameter(newItem, "newItem");
                    if (!(oldItem instanceof View) || !(newItem instanceof View)) {
                        return getChangePayloadFromVertical(oldItem, newItem);
                    }
                    Bundle bundle = new Bundle();
                    bundle.putBoolean(SFConstants.IS_GA_ONLY, false);
                    return bundle;
                }
            });
        }

        @Override // net.one97.storefront.client.SFRVHybridAdapter, androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public int getItemViewType(int position) {
            Object item = getItem(position);
            Intrinsics.checkNotNull(item, "null cannot be cast to non-null type net.one97.storefront.modal.sfcommon.View");
            String type = ((View) item).getType();
            if (type == null) {
                return 0;
            }
            switch (type.hashCode()) {
                case -1773872870:
                    return !type.equals(ViewHolderFactory.TYPE_COMBO_GRID_NX2_STATIC) ? 0 : 2;
                case -423956015:
                    return !type.equals(ViewHolderFactory.TYPE_COMBO_REMINDER) ? 0 : 4;
                case -374373054:
                    type.equals(ViewHolderFactory.TYPE_COMBO_RECTANGLE_V2_STATIC);
                    return 0;
                case 53844167:
                    return !type.equals(ViewHolderFactory.TYPE_COMBO_RECTANGLE_STATIC) ? 0 : 1;
                case 823913722:
                    return !type.equals(ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2_PORTRAIT) ? 0 : 3;
                default:
                    return 0;
            }
        }

        @Override // net.one97.storefront.client.SFRVHybridAdapter, androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public SFBaseViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            Integer first;
            Intrinsics.checkNotNullParameter(parent, "parent");
            if (viewType == 0) {
                androidx.databinding.VI3TfJlk viewBinding = DataBindingUtils.getViewBinding(parent, R.layout.lyt_rv);
                Intrinsics.checkNotNullExpressionValue(viewBinding, "getViewBinding(...)");
                return new StaticComboNX3VH((LytRvBinding) viewBinding, getGaListener(), getCustomAction(), ViewHolderFactory.TYPE_COMBO_RECTANGLE_V2_STATIC, parent, null, 0, 96, null);
            }
            if (viewType == 1) {
                androidx.databinding.VI3TfJlk viewBinding2 = DataBindingUtils.getViewBinding(parent, R.layout.lyt_rv);
                Intrinsics.checkNotNullExpressionValue(viewBinding2, "getViewBinding(...)");
                return new StaticComboNX3VH((LytRvBinding) viewBinding2, getGaListener(), getCustomAction(), ViewHolderFactory.TYPE_COMBO_RECTANGLE_STATIC, parent, null, 0, 96, null);
            }
            if (viewType == 2) {
                androidx.databinding.VI3TfJlk viewBinding3 = DataBindingUtils.getViewBinding(parent, R.layout.lyt_rv);
                Intrinsics.checkNotNullExpressionValue(viewBinding3, "getViewBinding(...)");
                return new StaticComboNX3VH((LytRvBinding) viewBinding3, getGaListener(), getCustomAction(), ViewHolderFactory.TYPE_COMBO_GRID_NX2_STATIC, parent, null, 0, 96, null);
            }
            if (viewType == 3) {
                Pair<Integer, Integer> pair = StaticComboVH.INSTANCE.getMAP().get(ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2_PORTRAIT);
                first = pair != null ? pair.getFirst() : null;
                Intrinsics.checkNotNull(first);
                androidx.databinding.VI3TfJlk viewBinding4 = DataBindingUtils.getViewBinding(parent, first.intValue());
                Intrinsics.checkNotNullExpressionValue(viewBinding4, "getViewBinding(...)");
                return new StaticComboPortraitVH((ItemImageBannerComboBinding) viewBinding4, getGaListener(), getCustomAction(), ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2_PORTRAIT, parent, null, 0, 96, null);
            }
            if (viewType != 4) {
                Pair<Integer, Integer> pair2 = StaticComboVH.INSTANCE.getMAP().get(ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2_PORTRAIT);
                first = pair2 != null ? pair2.getFirst() : null;
                Intrinsics.checkNotNull(first);
                androidx.databinding.VI3TfJlk viewBinding5 = DataBindingUtils.getViewBinding(parent, first.intValue());
                Intrinsics.checkNotNullExpressionValue(viewBinding5, "getViewBinding(...)");
                return new StaticComboPortraitVH((ItemImageBannerComboBinding) viewBinding5, getGaListener(), getCustomAction(), ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2_PORTRAIT, parent, null, 0, 96, null);
            }
            Pair<Integer, Integer> pair3 = StaticComboVH.INSTANCE.getMAP().get(ViewHolderFactory.TYPE_COMBO_REMINDER);
            first = pair3 != null ? pair3.getFirst() : null;
            Intrinsics.checkNotNull(first);
            androidx.databinding.VI3TfJlk viewBinding6 = DataBindingUtils.getViewBinding(parent, first.intValue());
            Intrinsics.checkNotNullExpressionValue(viewBinding6, "getViewBinding(...)");
            return new StaticComboReminderVH((ItemComboReminderBinding) viewBinding6, getGaListener(), getCustomAction(), parent, this, 0, 32, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StaticComboVH(ItemBorderCardRootRvBinding binding, IGAHandlerListener iGAHandlerListener, CustomAction customAction, ViewGroup parent) {
        super(binding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.binding = binding;
        final Context context = getContext();
        binding.accRvThinBanner.setLayoutManager(new LinearLayoutManager(context) { // from class: net.one97.storefront.view.viewholder.StaticComboVH$myLinearLayoutManager$1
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
        binding.accRvThinBanner.addItemDecoration(new RecyclerView.U080F() { // from class: net.one97.storefront.view.viewholder.StaticComboVH.2
            @Override // androidx.recyclerview.widget.RecyclerView.U080F
            public void getItemOffsets(Rect outRect, android.view.View view, RecyclerView parent2, RecyclerView.IMpOqqn state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent2, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                if ("v1".equals(StaticComboVH.this.getStorefrontUIType())) {
                    outRect.right = (int) WidgetUtil.INSTANCE.getItemRightMargin();
                } else if ("v2".equals(StaticComboVH.this.getStorefrontUIType())) {
                    outRect.right = (int) WidgetUtil.INSTANCE.getWLeftRightMarginV2();
                }
            }
        });
        if ("v2".equals(getStorefrontUIType())) {
            updateWidgetForV2AndDarkType(binding);
        }
    }

    private final void updateWidgetForV2AndDarkType(final ItemBorderCardRootRvBinding binding) {
        ViewStub viewStubRjljd6i;
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        ConstraintLayout accClParent = binding.accClParent;
        Intrinsics.checkNotNullExpressionValue(accClParent, "accClParent");
        widgetUtil.setWidgetContainerPadding(accClParent, -1.0f, 0.0f, -1.0f, widgetUtil.getWTopBottomNonBorderedNonBannerMarginV2());
        binding.headerViewStub.q1ORKN(new ViewStub.OnInflateListener() { // from class: net.one97.storefront.view.viewholder.M9pTPo
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub, android.view.View view) {
                StaticComboVH.updateWidgetForV2AndDarkType$lambda$1(binding, viewStub, view);
            }
        });
        androidx.databinding.Gyx10a headerViewStub = binding.headerViewStub;
        Intrinsics.checkNotNullExpressionValue(headerViewStub, "headerViewStub");
        if (headerViewStub.rjljd6i() != null && !headerViewStub.zPJpxWz() && (viewStubRjljd6i = headerViewStub.rjljd6i()) != null) {
            viewStubRjljd6i.inflate();
        }
        binding.accRvThinBanner.setPadding((int) widgetUtil.getWLeftRightMarginV2(), binding.accRvThinBanner.getPaddingTop(), binding.accRvThinBanner.getPaddingRight(), binding.accRvThinBanner.getPaddingBottom());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateWidgetForV2AndDarkType$lambda$1(ItemBorderCardRootRvBinding itemBorderCardRootRvBinding, ViewStub viewStub, android.view.View view) {
        ViewGroup.LayoutParams layoutParams = itemBorderCardRootRvBinding.view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ConstraintLayout.LayoutParams) layoutParams).zPJpxWz = viewStub.getId();
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(View view) {
        super.doBinding(view);
        this.binding.setView(view);
        this.binding.setHandler(this);
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList<View> subViews = view.getSubViews();
            if (subViews != null) {
                for (View view2 : subViews) {
                    view2.setParentPos(String.valueOf(getAdapterPosition() + 1));
                    arrayList.add(view2);
                }
            }
            this.adapter.submitList(arrayList, new Runnable() { // from class: net.one97.storefront.view.viewholder.N5qkh45
                @Override // java.lang.Runnable
                public final void run() {
                    StaticComboVH.doBinding$lambda$4$lambda$3();
                }
            });
            WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ConstraintLayout accClParent = this.binding.accClParent;
            Intrinsics.checkNotNullExpressionValue(accClParent, "accClParent");
            widgetUtil.setBgAndRadiusV2(view, context, accClParent, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void doBinding$lambda$4$lambda$3() {
    }
}
