package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.R;
import net.one97.storefront.databinding.LytRvBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.DataBindingUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.adapter.DiffItemAdapter;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001)BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(H\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR\u001b\u0010\u001f\u001a\u00020 8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b!\u0010\"¨\u0006*"}, d2 = {"Lnet/one97/storefront/view/viewholder/StaticComboNX3VH;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "binding", "Lnet/one97/storefront/databinding/LytRvBinding;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "subViewType", "", "parent", "Landroid/view/ViewGroup;", "parentType", "noOfSubViews", "", "<init>", "(Lnet/one97/storefront/databinding/LytRvBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;Ljava/lang/String;Landroid/view/ViewGroup;Ljava/lang/String;I)V", "mDivider", "Landroid/graphics/drawable/GradientDrawable;", "getMDivider", "()Landroid/graphics/drawable/GradientDrawable;", "setMDivider", "(Landroid/graphics/drawable/GradientDrawable;)V", "itemWidth", "getItemWidth", "()I", "setItemWidth", "(I)V", "itemHeight", "getItemHeight", "setItemHeight", "adapter", "Lnet/one97/storefront/view/viewholder/StaticComboNX3VH$ItemAdapter;", "getAdapter", "()Lnet/one97/storefront/view/viewholder/StaticComboNX3VH$ItemAdapter;", "adapter$delegate", "Lkotlin/Lazy;", "doBinding", "", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "ItemAdapter", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StaticComboNX3VH extends ClickableRVChildViewHolder {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: adapter$delegate, reason: from kotlin metadata */
    private final Lazy adapter;
    private final LytRvBinding binding;
    private int itemHeight;
    private int itemWidth;
    private GradientDrawable mDivider;
    private final String subViewType;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B;\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\nH\u0016J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\nH\u0016J\b\u0010\u0017\u001a\u00020\nH\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lnet/one97/storefront/view/viewholder/StaticComboNX3VH$ItemAdapter;", "Lnet/one97/storefront/view/adapter/DiffItemAdapter;", "Lnet/one97/storefront/view/viewholder/StaticComboItemNX3VH;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "subViewType", "", "itemWidth", "", "itemHeight", "parentType", "<init>", "(Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;Ljava/lang/String;IILjava/lang/String;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "", "holder", "position", "getItemCount", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ItemAdapter extends DiffItemAdapter<StaticComboItemNX3VH> {
        public static final int $stable = 8;
        private final CustomAction customAction;
        private final IGAHandlerListener gaListener;
        private final int itemHeight;
        private final int itemWidth;
        private final String parentType;
        private final String subViewType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItemAdapter(IGAHandlerListener iGAHandlerListener, CustomAction customAction, String subViewType, int i10, int i11, String parentType) {
            super(null, 1, null);
            Intrinsics.checkNotNullParameter(subViewType, "subViewType");
            Intrinsics.checkNotNullParameter(parentType, "parentType");
            this.gaListener = iGAHandlerListener;
            this.customAction = customAction;
            this.subViewType = subViewType;
            this.itemWidth = i10;
            this.itemHeight = i11;
            this.parentType = parentType;
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public int getItemCount() {
            String str = this.subViewType;
            switch (str.hashCode()) {
                case -1802700372:
                    if (str.equals(ViewHolderFactory.TYPE_COMBO_2X1)) {
                        if (getItems().size() > 2) {
                            return 2;
                        }
                        return getItems().size();
                    }
                    break;
                case -1773872870:
                    if (str.equals(ViewHolderFactory.TYPE_COMBO_GRID_NX2_STATIC)) {
                        if (getItems().size() > 4) {
                            return 4;
                        }
                        return getItems().size();
                    }
                    break;
                case -374373054:
                    if (str.equals(ViewHolderFactory.TYPE_COMBO_RECTANGLE_V2_STATIC)) {
                        if (getItems().size() > 3) {
                            return 3;
                        }
                        return getItems().size();
                    }
                    break;
                case 53844167:
                    if (str.equals(ViewHolderFactory.TYPE_COMBO_RECTANGLE_STATIC)) {
                        if (getItems().size() > 2) {
                            return 2;
                        }
                        return getItems().size();
                    }
                    break;
            }
            return getItems().size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public void onBindViewHolder(StaticComboItemNX3VH holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            holder.bindItem(getItems().get(position), getView(), position);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public StaticComboItemNX3VH onCreateViewHolder(ViewGroup parent, int viewType) {
            Integer first;
            int iIntValue;
            Intrinsics.checkNotNullParameter(parent, "parent");
            if (StringsKt.equals(ViewHolderFactory.TYPE_COMBO_STATIC_V2, this.parentType, true)) {
                Pair<Integer, Integer> pair = StaticComboVHV2.INSTANCE.getMAP().get(this.subViewType);
                first = pair != null ? pair.getFirst() : null;
                Intrinsics.checkNotNull(first);
                iIntValue = first.intValue();
            } else {
                Pair<Integer, Integer> pair2 = StaticComboVH.INSTANCE.getMAP().get(this.subViewType);
                first = pair2 != null ? pair2.getFirst() : null;
                Intrinsics.checkNotNull(first);
                iIntValue = first.intValue();
            }
            androidx.databinding.VI3TfJlk viewBinding = DataBindingUtils.getViewBinding(parent, iIntValue);
            Intrinsics.checkNotNullExpressionValue(viewBinding, "getViewBinding(...)");
            return new StaticComboItemNX3VH(viewBinding, this.gaListener, this.customAction, parent, this.subViewType, this.itemWidth, this.itemHeight, this.parentType);
        }
    }

    public /* synthetic */ StaticComboNX3VH(LytRvBinding lytRvBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction, String str, ViewGroup viewGroup, String str2, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(lytRvBinding, iGAHandlerListener, customAction, str, viewGroup, (i11 & 32) != 0 ? ViewHolderFactory.TYPE_COMBO_STATIC : str2, (i11 & 64) != 0 ? 2 : i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ItemAdapter adapter_delegate$lambda$0(IGAHandlerListener iGAHandlerListener, CustomAction customAction, StaticComboNX3VH staticComboNX3VH, String str) {
        return new ItemAdapter(iGAHandlerListener, customAction, staticComboNX3VH.subViewType, staticComboNX3VH.itemWidth, staticComboNX3VH.itemHeight, str);
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(View view) {
        MetaLayout metaLayout;
        MetaLayout metaLayout2;
        MetaLayout metaLayout3;
        super.doBinding(view);
        if (ViewHolderFactory.TYPE_COMBO_GRID_NX2_STATIC.equals(this.subViewType) || ViewHolderFactory.TYPE_COMBO_2X1.equals(this.subViewType)) {
            int i10 = R.color.transparent;
            int i11 = R.color.sf_white;
            RecyclerView recyclerView = this.binding.accRvThinBanner;
            WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            String str = null;
            recyclerView.setBackground(widgetUtil.getWidgetBackground(context, SFSColorUtils.getParsedColor((view == null || (metaLayout3 = view.getmMetaLayout()) == null) ? null : metaLayout3.getmBoundaryColor(), getContext(), i10), SFSColorUtils.getParsedColor((view == null || (metaLayout2 = view.getmMetaLayout()) == null) ? null : metaLayout2.getBgColor(), getContext(), i11), 2));
            GradientDrawable gradientDrawable = this.mDivider;
            if (gradientDrawable != null) {
                gradientDrawable.clearColorFilter();
                if (view != null && (metaLayout = view.getmMetaLayout()) != null) {
                    str = metaLayout.getmBoundaryColor();
                }
                gradientDrawable.setColor(SFSColorUtils.getParsedColor(str, getContext(), i10));
            }
        }
        if (view != null) {
            DiffItemAdapter.updateItems$default(getAdapter(), view.getItems(), view, null, 4, null);
        }
    }

    public final ItemAdapter getAdapter() {
        return (ItemAdapter) this.adapter.getValue();
    }

    public final int getItemHeight() {
        return this.itemHeight;
    }

    public final int getItemWidth() {
        return this.itemWidth;
    }

    public final GradientDrawable getMDivider() {
        return this.mDivider;
    }

    public final void setItemHeight(int i10) {
        this.itemHeight = i10;
    }

    public final void setItemWidth(int i10) {
        this.itemWidth = i10;
    }

    public final void setMDivider(GradientDrawable gradientDrawable) {
        this.mDivider = gradientDrawable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StaticComboNX3VH(LytRvBinding binding, final IGAHandlerListener iGAHandlerListener, final CustomAction customAction, String subViewType, ViewGroup parent, final String parentType, int i10) {
        RecyclerView.VI3TfJlk gridLayoutManager;
        super(binding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(subViewType, "subViewType");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(parentType, "parentType");
        this.binding = binding;
        this.subViewType = subViewType;
        this.itemWidth = -1;
        this.itemHeight = -1;
        this.adapter = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.view.viewholder.LQxb1W8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StaticComboNX3VH.adapter_delegate$lambda$0(iGAHandlerListener, customAction, this, parentType);
            }
        });
        int iIntValue = 50;
        if (ViewHolderFactory.TYPE_COMBO_STATIC_V2.equals(parentType)) {
            Pair<Integer, Integer> pair = StaticComboVHV2.INSTANCE.getMAP().get(subViewType);
            if (pair != null) {
                iIntValue = pair.getSecond().intValue();
            }
        } else {
            Pair<Integer, Integer> pair2 = StaticComboVH.INSTANCE.getMAP().get(subViewType);
            if (pair2 != null) {
                iIntValue = pair2.getSecond().intValue();
            }
        }
        int i11 = iIntValue;
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        double ratioForComboStatic = widgetUtil.getRatioForComboStatic(i11);
        String storefrontUIType = getStorefrontUIType();
        Intrinsics.checkNotNullExpressionValue(storefrontUIType, "getStorefrontUIType(...)");
        int iCalculateItemWidth = widgetUtil.calculateItemWidth(parent, parent, i11, storefrontUIType, i10);
        this.itemWidth = iCalculateItemWidth;
        this.itemHeight = (int) (((double) iCalculateItemWidth) * ratioForComboStatic);
        binding.getRoot().getLayoutParams().width = this.itemWidth;
        binding.getRoot().getLayoutParams().height = this.itemHeight;
        RecyclerView recyclerView = binding.accRvThinBanner;
        if (!ViewHolderFactory.TYPE_COMBO_GRID_NX2_STATIC.equals(subViewType) && !ViewHolderFactory.TYPE_COMBO_2X1.equals(subViewType)) {
            gridLayoutManager = new LinearLayoutManager(getContext()) { // from class: net.one97.storefront.view.viewholder.StaticComboNX3VH.1
                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.VI3TfJlk
                public void onLayoutChildren(RecyclerView.Jg4Z0Io9 recycler, RecyclerView.IMpOqqn state) {
                    try {
                        super.onLayoutChildren(recycler, state);
                    } catch (IndexOutOfBoundsException e10) {
                        e10.getMessage();
                    }
                }
            };
        } else {
            this.mDivider = (GradientDrawable) fc6oya3h.RFQ3AA8.osx7Pl0E(binding.getRoot().getContext(), R.drawable.item_combo_divider);
            gridLayoutManager = new GridLayoutManager(binding.getRoot().getContext(), 2, 0, false);
        }
        recyclerView.setLayoutManager(gridLayoutManager);
        binding.accRvThinBanner.addItemDecoration(new RecyclerView.U080F() { // from class: net.one97.storefront.view.viewholder.StaticComboNX3VH.2
            @Override // androidx.recyclerview.widget.RecyclerView.U080F
            public void getItemOffsets(Rect outRect, android.view.View view, RecyclerView parent2, RecyclerView.IMpOqqn state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent2, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int childLayoutPosition = parent2.getChildLayoutPosition(view);
                String str = StaticComboNX3VH.this.subViewType;
                if (Intrinsics.areEqual(str, ViewHolderFactory.TYPE_COMBO_RECTANGLE_STATIC)) {
                    if (childLayoutPosition % 2 == 0) {
                        outRect.bottom = p497q7.LNd998w.osx7Pl0E(6);
                        return;
                    } else {
                        outRect.top = p497q7.LNd998w.osx7Pl0E(6);
                        return;
                    }
                }
                if (Intrinsics.areEqual(str, ViewHolderFactory.TYPE_COMBO_RECTANGLE_V2_STATIC)) {
                    if (ViewHolderFactory.TYPE_COMBO_STATIC_V2.equals(parentType)) {
                        int i12 = childLayoutPosition % 3;
                        if (i12 == 0) {
                            outRect.bottom = p497q7.LNd998w.osx7Pl0E(4) * 2;
                            return;
                        } else if (i12 != 1) {
                            outRect.top = p497q7.LNd998w.osx7Pl0E(4) * 2;
                            return;
                        } else {
                            outRect.top = p497q7.LNd998w.osx7Pl0E(4);
                            outRect.bottom = p497q7.LNd998w.osx7Pl0E(4);
                            return;
                        }
                    }
                    int i13 = childLayoutPosition % 3;
                    if (i13 == 0) {
                        outRect.bottom = p497q7.LNd998w.osx7Pl0E(5) * 2;
                    } else if (i13 != 1) {
                        outRect.top = p497q7.LNd998w.osx7Pl0E(5) * 2;
                    } else {
                        outRect.top = p497q7.LNd998w.osx7Pl0E(5);
                        outRect.bottom = p497q7.LNd998w.osx7Pl0E(5);
                    }
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.U080F
            public void onDrawOver(Canvas c10, RecyclerView parent2, RecyclerView.IMpOqqn state) {
                Intrinsics.checkNotNullParameter(c10, "c");
                Intrinsics.checkNotNullParameter(parent2, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.onDrawOver(c10, parent2, state);
                if (ViewHolderFactory.TYPE_COMBO_GRID_NX2_STATIC.equals(StaticComboNX3VH.this.subViewType) || ViewHolderFactory.TYPE_COMBO_2X1.equals(StaticComboNX3VH.this.subViewType)) {
                    int childCount = parent2.getChildCount();
                    for (int i12 = 0; i12 < childCount; i12++) {
                        if (i12 % 2 == 1) {
                            android.view.View childAt = parent2.getChildAt(i12);
                            Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                            int top = childAt.getTop();
                            GradientDrawable mDivider = StaticComboNX3VH.this.getMDivider();
                            int intrinsicHeight = (mDivider != null ? mDivider.getIntrinsicHeight() : 0) + top;
                            int paddingLeft = parent2.getPaddingLeft() + p497q7.LNd998w.osx7Pl0E(1);
                            int width = (parent2.getWidth() - parent2.getPaddingRight()) - p497q7.LNd998w.osx7Pl0E(1);
                            GradientDrawable mDivider2 = StaticComboNX3VH.this.getMDivider();
                            if (mDivider2 != null) {
                                mDivider2.setBounds(paddingLeft, top, width, intrinsicHeight);
                            }
                            GradientDrawable mDivider3 = StaticComboNX3VH.this.getMDivider();
                            if (mDivider3 != null) {
                                mDivider3.draw(c10);
                            }
                        }
                        if (i12 > 1) {
                            android.view.View childAt2 = parent2.getChildAt(i12);
                            Intrinsics.checkNotNullExpressionValue(childAt2, "getChildAt(...)");
                            int left = childAt2.getLeft();
                            GradientDrawable mDivider4 = StaticComboNX3VH.this.getMDivider();
                            int intrinsicWidth = (mDivider4 != null ? mDivider4.getIntrinsicWidth() : 0) + left;
                            int paddingTop = parent2.getPaddingTop() + p497q7.LNd998w.osx7Pl0E(1);
                            int height = (parent2.getHeight() - parent2.getPaddingBottom()) - p497q7.LNd998w.osx7Pl0E(1);
                            GradientDrawable mDivider5 = StaticComboNX3VH.this.getMDivider();
                            if (mDivider5 != null) {
                                mDivider5.setBounds(left, paddingTop, intrinsicWidth, height);
                            }
                            GradientDrawable mDivider6 = StaticComboNX3VH.this.getMDivider();
                            if (mDivider6 != null) {
                                mDivider6.draw(c10);
                            }
                        }
                    }
                }
            }
        });
        binding.accRvThinBanner.setAdapter(getAdapter());
    }
}
