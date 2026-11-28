package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.common.ViewUtils;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.databinding.ItemFullWidthRootRvSmallTiBinding;
import net.one97.storefront.databinding.SfItemTiBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.listeners.SFHybridAdapterListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.ItemViewHolderFactory;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFPreInflateLayoutManager;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.adapter.SFHybridRVAdapter;
import net.one97.storefront.view.viewbindings.CommonViewBindings;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000 <2\u00020\u0001:\u0001<B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u001f\u0010'\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u0017H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u000eH\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020$H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b.\u0010/J\u0011\u00101\u001a\u0004\u0018\u000100H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b3\u0010/J\u000f\u00104\u001a\u00020\u000eH\u0014¢\u0006\u0004\b4\u0010*R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00105R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00106\u001a\u0004\b7\u00108R\u0016\u0010:\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006="}, d2 = {"Lnet/one97/storefront/view/viewholder/SFCTAListViewHolder;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "Lnet/one97/storefront/databinding/ItemFullWidthRootRvSmallTiBinding;", "viewBinding", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "gaListener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "<init>", "(Lnet/one97/storefront/databinding/ItemFullWidthRootRvSmallTiBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "", "updateAdapterData", "(Landroidx/recyclerview/widget/RecyclerView;Lnet/one97/storefront/modal/sfcommon/View;)V", "Landroidx/recyclerview/widget/RecyclerView$GU39Hcg;", "Lnet/one97/storefront/view/viewholder/SFItemRVViewHolder;", "getAdapter", "()Landroidx/recyclerview/widget/RecyclerView$GU39Hcg;", "Lnet/one97/storefront/view/viewholder/SFBaseViewHolder;", "vh", "", "type", "adjustVH", "(Lnet/one97/storefront/view/viewholder/SFBaseViewHolder;I)V", "Lnet/one97/storefront/modal/sfcommon/Item;", TooltipItemAddressModel.TYPE_ITEM, "position", "bindView", "(Lnet/one97/storefront/view/viewholder/SFBaseViewHolder;Lnet/one97/storefront/modal/sfcommon/Item;I)V", "Lnet/one97/storefront/databinding/SfItemTiBinding;", "binding", "setUpItemVHForHomeRevampV3", "(Lnet/one97/storefront/databinding/SfItemTiBinding;)V", "Landroid/widget/ImageView;", "image", "containerSize", "setIconSize", "(Landroid/widget/ImageView;I)V", "updateHeaderForV1", "()V", "iv", "removeDefaultCallout", "(Landroid/widget/ImageView;)V", "applyListSmallTiTitleSpacing", "(Lnet/one97/storefront/modal/sfcommon/View;)V", "Landroid/view/View;", "headerStubView", "()Landroid/view/View;", "doBinding", "setupVHForHomeRevampV3", "Lnet/one97/storefront/databinding/ItemFullWidthRootRvSmallTiBinding;", "Lnet/one97/storefront/widgets/callback/CustomAction;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "", "isBorderApplied", "Z", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFCTAListViewHolder extends ClickableRVChildViewHolder {
    public static final int TI_ITEM_SIMPLE = 101;
    private final CustomAction customAction;
    private boolean isBorderApplied;
    private final ItemFullWidthRootRvSmallTiBinding viewBinding;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFCTAListViewHolder(ItemFullWidthRootRvSmallTiBinding viewBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(viewBinding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        this.viewBinding = viewBinding;
        this.customAction = customAction;
        this.isBorderApplied = true;
        viewBinding.setCustomAction(customAction);
        setupVHForHomeRevampV3();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(viewBinding.getRoot().getContext(), 1, false);
        CustomActionHelper customActionHelper = CustomActionHelper.INSTANCE;
        RecyclerView accRvThinBanner = viewBinding.accRvThinBanner;
        Intrinsics.checkNotNullExpressionValue(accRvThinBanner, "accRvThinBanner");
        customActionHelper.configurePooling(accRvThinBanner, linearLayoutManager, customAction, ViewHolderFactory.TYPE_LIST_SMALL_TI, true);
        viewBinding.accRvThinBanner.setLayoutManager(linearLayoutManager);
        viewBinding.accRvThinBanner.setAdapter(getAdapter());
        ViewHolderFactory.triggerChildPreLayoutManager(viewBinding.accRvThinBanner, ViewHolderFactory.getViewType(ViewHolderFactory.TYPE_LIST_SMALL_TI), customAction, ViewHolderFactory.TYPE_LIST_SMALL_TI, new SFPreInflateLayoutManager.ItemVHListener() { // from class: net.one97.storefront.view.viewholder.SFCTAListViewHolder.1
            @Override // net.one97.storefront.utils.SFPreInflateLayoutManager.ItemVHListener
            public SFBaseViewHolder getItemVH(int itemType, androidx.databinding.VI3TfJlk binding) {
                Intrinsics.checkNotNullParameter(binding, "binding");
                if (!(binding instanceof SfItemTiBinding)) {
                    binding = null;
                }
                SFItemRVViewHolder sFItemRVViewHolder = ItemViewHolderFactory.getSFItemRVViewHolder(SFCTAListViewHolder.this.viewBinding.accRvThinBanner, ViewHolderFactory.TYPE_LIST_SMALL_TI, SFCTAListViewHolder.this.getIgaHandlerListener(), SFCTAListViewHolder.this.getCustomAction(), "", binding);
                Intrinsics.checkNotNullExpressionValue(sFItemRVViewHolder, "getSFItemRVViewHolder(...)");
                return sFItemRVViewHolder;
            }
        });
        viewBinding.accRvThinBanner.addItemDecoration(new RecyclerView.U080F() { // from class: net.one97.storefront.view.viewholder.SFCTAListViewHolder.2
            @Override // androidx.recyclerview.widget.RecyclerView.U080F
            public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.IMpOqqn state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                RecyclerView.GU39Hcg adapter = parent.getAdapter();
                if (childAdapterPosition < (adapter != null ? adapter.getItemCount() : 0) - 1) {
                    outRect.bottom = (int) SFCTAListViewHolder.this.getContext().getResources().getDimension(R.dimen.dimen_2dp);
                }
            }
        });
        SFBaseImageView sFBaseImageView = viewBinding.viewTabImage;
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        sFBaseImageView.setForeground(widgetUtil.setCustomForeground(context, Integer.valueOf(p497q7.LNd998w.osx7Pl0E(0)), customAction));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void adjustVH(SFBaseViewHolder vh2, int type) {
        androidx.databinding.VI3TfJlk vI3TfJlk = vh2.getmChildBinding();
        if (vI3TfJlk instanceof SfItemTiBinding) {
            if (type == 101) {
                ConstraintLayout constraintLayout = ((SfItemTiBinding) vI3TfJlk).accRootLayout;
                androidx.constraintlayout.widget.RFQ3AA8 rfq3aa8 = new androidx.constraintlayout.widget.RFQ3AA8();
                rfq3aa8.mTWLV(constraintLayout);
                int i10 = R.id.icon;
                int i11 = R.id.acc_rootLayout;
                rfq3aa8.oyaOvpOs(i10, 3, i11, 3, 0);
                rfq3aa8.oyaOvpOs(i10, 4, i11, 4, 0);
                rfq3aa8.rtsRj(i10, 6, i11, 6);
                int i12 = R.id.name;
                rfq3aa8.oyaOvpOs(i12, 3, i11, 3, 0);
                rfq3aa8.oyaOvpOs(i12, 4, i11, 4, 0);
                rfq3aa8.oyaOvpOs(i12, 7, i11, 7, p497q7.Lx1jI.bsO5Vo(38));
                int i13 = R.id.backArrow;
                rfq3aa8.oyaOvpOs(i13, 3, i11, 3, 0);
                rfq3aa8.oyaOvpOs(i13, 4, i11, 4, 0);
                rfq3aa8.oyaOvpOs(i13, 7, i11, 7, (int) WidgetUtil.INSTANCE.getWLeftRightMarginV2());
                rfq3aa8.rjljd6i(constraintLayout);
                SFPreInflateLayoutManager.INSTANCE.logD("Adjust Ti widget CHild VH for 101");
            }
            SfItemTiBinding sfItemTiBinding = (SfItemTiBinding) vI3TfJlk;
            sfItemTiBinding.name.setTextSize(1, 16.0f);
            ConstraintLayout constraintLayout2 = sfItemTiBinding.accRootLayout;
            WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            constraintLayout2.setForeground(widgetUtil.setCustomForeground(context, Integer.valueOf(p497q7.LNd998w.osx7Pl0E(0)), this.customAction));
            sfItemTiBinding.dividerView.setBackgroundColor(resolveColorInVH(SFPalette.BORDER.DIVIDER_BORDER_COLOR, (String) null, R.color.color_ECF2F8));
        }
    }

    private final void applyListSmallTiTitleSpacing(net.one97.storefront.modal.sfcommon.View view) {
        boolean z10 = !StringUtils.isEmpty(view.getTitle());
        boolean z11 = !StringUtils.isEmpty(view.getSubtitle());
        HomeRevampV3 homeRevampV3 = HomeRevampV3.INSTANCE;
        ListSmallTiHeaderSpacing listSmallTiHeaderSpacing = SFCTAListViewHolderKt.listSmallTiHeaderSpacing(z10, z11, homeRevampV3.getSPACE_TITLE_TOP(), getContext().getResources().getDimensionPixelSize(R.dimen.dimen_10dp), homeRevampV3.getSPACE_TITLE_BOTTOM() / 2, getContext().getResources().getDimensionPixelSize(R.dimen.ti_title_content_padding));
        ViewGroup.LayoutParams layoutParams = this.viewBinding.viewName.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = listSmallTiHeaderSpacing.getTitleTopPx();
            this.viewBinding.viewName.setLayoutParams(marginLayoutParams);
        }
        View viewHeaderStubView = headerStubView();
        if (viewHeaderStubView != null) {
            ViewGroup.LayoutParams layoutParams2 = viewHeaderStubView.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.topMargin = listSmallTiHeaderSpacing.getHeaderStubTopPx();
                viewHeaderStubView.setLayoutParams(marginLayoutParams2);
            }
        }
        ViewGroup.LayoutParams layoutParams3 = this.viewBinding.subtitleItemSpacing.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
        if (marginLayoutParams3 != null) {
            marginLayoutParams3.topMargin = listSmallTiHeaderSpacing.getSpacerTopPx();
            marginLayoutParams3.height = listSmallTiHeaderSpacing.getSpacerHeightPx();
            this.viewBinding.subtitleItemSpacing.setLayoutParams(marginLayoutParams3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void bindView(SFBaseViewHolder vh2, Item item, int position) {
        List<Item> items;
        net.one97.storefront.modal.sfcommon.View view = this.viewBinding.getView();
        androidx.databinding.VI3TfJlk vI3TfJlk = vh2.getmChildBinding();
        if (vI3TfJlk == null || !(vI3TfJlk instanceof SfItemTiBinding)) {
            return;
        }
        int i10 = 32;
        if (!StringUtils.isEmpty(view != null ? view.getContainerSize() : null) && view != null) {
            try {
                String containerSize = view.getContainerSize();
                if (containerSize != null) {
                    i10 = Integer.parseInt(containerSize);
                }
            } catch (Exception e10) {
                LogUtils.printStackTrace(e10);
            }
        }
        SfItemTiBinding sfItemTiBinding = (SfItemTiBinding) vI3TfJlk;
        setUpItemVHForHomeRevampV3(sfItemTiBinding);
        SFBaseImageView icon = sfItemTiBinding.icon;
        Intrinsics.checkNotNullExpressionValue(icon, "icon");
        setIconSize(icon, ViewUtils.convertDpToPixel(i10, sfItemTiBinding.getRoot().getContext()));
        TextView textView = sfItemTiBinding.tvLabel;
        Intrinsics.checkNotNull(textView);
        SFPalette.TEXT text = SFPalette.TEXT.LABEL_TEXT_COLOR;
        int i11 = R.color.color_text_101010;
        Item.LayoutData layout = item.getLayout();
        SFPaletteUtility.setSfTextColor(textView, SFPaletteUtility.createSfTextColor(text, i11, layout != null ? layout.getLabelColor() : null, getmCustomAction()));
        SFPalette.BG bg2 = SFPalette.BG.LABEL_BG_COLOR;
        Item.LayoutData layout2 = item.getLayout();
        textView.setBackground(CommonViewBindings.getRoundedDrawable(resolveColorInVH(bg2, layout2 != null ? layout2.getLabelBgColor() : null, R.color.sf_tag_bg_color), textView.getContext()));
        View view2 = sfItemTiBinding.dividerView;
        if (view2 != null) {
            view2.setVisibility(position == ((view == null || (items = view.getItems()) == null) ? 0 : items.size()) + (-1) ? 4 : 0);
        }
    }

    private final RecyclerView.GU39Hcg getAdapter() {
        return new SFHybridRVAdapter(getIgaHandlerListener(), new SFHybridAdapterListener() { // from class: net.one97.storefront.view.viewholder.SFCTAListViewHolder.getAdapter.1
            private final int getItemType(Item item) {
                String str;
                String str2;
                String itemSubtitle = item.getItemSubtitle();
                if ((itemSubtitle == null || itemSubtitle.length() == 0) && (((str = item.getmTitle()) == null || str.length() == 0) && ((str2 = item.getmAltImageUrl()) == null || str2.length() == 0))) {
                    return 101;
                }
                return ViewHolderFactory.getViewType(item.getParentType());
            }

            @Override // net.one97.storefront.listeners.SFHybridAdapterListener
            public void bindViewHolder(SFBaseViewHolder sfBaseViewHolder, Item item, int position) {
                Intrinsics.checkNotNullParameter(sfBaseViewHolder, "sfBaseViewHolder");
                Intrinsics.checkNotNullParameter(item, "item");
                SFCTAListViewHolder.this.bindView(sfBaseViewHolder, item, position);
            }

            @Override // net.one97.storefront.listeners.SFHybridAdapterListener
            public void createViewHolder(SFBaseViewHolder vh2, ViewGroup viewGroup, int type) {
                Intrinsics.checkNotNullParameter(vh2, "vh");
                Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
                SFPreInflateLayoutManager.Companion companion = SFPreInflateLayoutManager.INSTANCE;
                SFCTAListViewHolder sFCTAListViewHolder = SFCTAListViewHolder.this;
                companion.logD("Creating child VH for Ti Widget for " + type + " for ParentVH " + sFCTAListViewHolder + " using pool " + sFCTAListViewHolder.viewBinding.accRvThinBanner.getRecycledViewPool());
                SFCTAListViewHolder.this.adjustVH(vh2, type);
            }

            @Override // net.one97.storefront.listeners.SFHybridAdapterListener
            public String getClassType() {
                return SFHybridAdapterListener.DefaultImpls.getClassType(this);
            }

            @Override // net.one97.storefront.listeners.SFHybridAdapterListener
            public Integer getItemViewType(Item item) {
                Intrinsics.checkNotNullParameter(item, "item");
                return Integer.valueOf(getItemType(item));
            }

            @Override // net.one97.storefront.listeners.SFHybridAdapterListener
            public String getItemViewTypeInString(int type) {
                return ViewHolderFactory.TYPE_LIST_SMALL_TI;
            }
        }, this.customAction);
    }

    private final View headerStubView() {
        return this.viewBinding.headerViewStubV1.zPJpxWz() ? this.viewBinding.headerViewStubV1.oZ7qYn() : this.viewBinding.headerViewStubV1.rjljd6i();
    }

    private final void removeDefaultCallout(ImageView iv) {
        androidx.core.view.B7egvu.iQPti(iv, new androidx.core.view.MY3jR() { // from class: net.one97.storefront.view.viewholder.SFCTAListViewHolder.removeDefaultCallout.1
            @Override // androidx.core.view.MY3jR
            public void onInitializeAccessibilityNodeInfo(View host, n61oxo9k.LksRT6 info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.cNOKsX(null);
            }
        });
    }

    private final void setIconSize(ImageView image, int containerSize) {
        ViewGroup.LayoutParams layoutParams = image.getLayoutParams();
        if (layoutParams.width == containerSize || layoutParams.height == containerSize) {
            return;
        }
        layoutParams.width = containerSize;
        layoutParams.height = containerSize;
        image.setLayoutParams(layoutParams);
    }

    private final void setUpItemVHForHomeRevampV3(SfItemTiBinding binding) {
        ViewGroup.LayoutParams layoutParams = binding.icon.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = p497q7.LNd998w.osx7Pl0E(12);
        }
        ViewGroup.LayoutParams layoutParams2 = binding.icon.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        if (marginLayoutParams2 != null) {
            marginLayoutParams2.setMarginStart(p497q7.LNd998w.osx7Pl0E(16));
        }
        ViewGroup.LayoutParams layoutParams3 = binding.backArrow.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
        if (marginLayoutParams3 != null) {
            marginLayoutParams3.setMarginEnd(p497q7.LNd998w.osx7Pl0E(16));
        }
        ViewGroup.LayoutParams layoutParams4 = binding.backArrow.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
        if (marginLayoutParams4 != null) {
            marginLayoutParams4.topMargin = p497q7.LNd998w.osx7Pl0E(12);
        }
        ViewGroup.LayoutParams layoutParams5 = binding.name.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams5 = layoutParams5 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams5 : null;
        if (marginLayoutParams5 != null) {
            marginLayoutParams5.setMarginStart(p497q7.LNd998w.osx7Pl0E(12));
        }
        ViewGroup.LayoutParams layoutParams6 = binding.subTitle.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams6 = layoutParams6 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams6 : null;
        if (marginLayoutParams6 != null) {
            marginLayoutParams6.setMarginStart(p497q7.LNd998w.osx7Pl0E(12));
        }
        ViewGroup.LayoutParams layoutParams7 = binding.subTitle.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams7 = layoutParams7 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams7 : null;
        if (marginLayoutParams7 != null) {
            marginLayoutParams7.topMargin = p497q7.LNd998w.osx7Pl0E(2);
        }
        ExtensionUtils.Companion companion = ExtensionUtils.INSTANCE;
        TextView name = binding.name;
        Intrinsics.checkNotNullExpressionValue(name, "name");
        companion.setCustomFont(name, getContext(), SFConstants.INTER_REGULAR);
        binding.name.setTextSize(1, 14.0f);
        binding.name.setTextColor(resolveColorInVH(SFPalette.TEXT.ITEM_STRONG_TITLE_COLOR, (String) null, R.color.color_282828));
        ViewGroup.LayoutParams layoutParams8 = binding.dividerView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams8 = layoutParams8 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams8 : null;
        if (marginLayoutParams8 != null) {
            marginLayoutParams8.topMargin = p497q7.LNd998w.osx7Pl0E(12);
        }
    }

    private final void updateAdapterData(RecyclerView recyclerView, net.one97.storefront.modal.sfcommon.View view) {
        RecyclerView.GU39Hcg adapter = recyclerView.getAdapter();
        if (adapter instanceof SFHybridRVAdapter) {
            List<Item> items = view.getItems();
            Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
            ((SFHybridRVAdapter) adapter).updateData(view, items);
        }
    }

    private final void updateHeaderForV1() {
        androidx.databinding.Gyx10a headerViewStubV1 = this.viewBinding.headerViewStubV1;
        Intrinsics.checkNotNullExpressionValue(headerViewStubV1, "headerViewStubV1");
        headerViewStubV1.rjljd6i();
        headerViewStubV1.zPJpxWz();
        if (headerViewStubV1.rjljd6i() == null || headerViewStubV1.zPJpxWz()) {
            return;
        }
        try {
            this.viewBinding.headerViewStubV1.q1ORKN(new ViewStub.OnInflateListener() { // from class: net.one97.storefront.view.viewholder.FtzTzIH2
                @Override // android.view.ViewStub.OnInflateListener
                public final void onInflate(ViewStub viewStub, View view) {
                    SFCTAListViewHolder.updateHeaderForV1$lambda$4(this.eszJ2B0a, viewStub, view);
                }
            });
            ViewStub viewStubRjljd6i = headerViewStubV1.rjljd6i();
            Intrinsics.checkNotNull(viewStubRjljd6i);
            viewStubRjljd6i.inflate();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateHeaderForV1$lambda$4(SFCTAListViewHolder sFCTAListViewHolder, ViewStub viewStub, View view) {
        ImageView imageView = (ImageView) view.findViewById(R.id.view_tab_image);
        imageView.getLayoutParams().width = p497q7.LNd998w.osx7Pl0E(24);
        imageView.setContentDescription(sFCTAListViewHolder.viewBinding.getRoot().getContext().getString(R.string.sf_a11y_button));
        Intrinsics.checkNotNull(imageView);
        sFCTAListViewHolder.removeDefaultCallout(imageView);
        sFCTAListViewHolder.viewBinding.setCustomAction(sFCTAListViewHolder.customAction);
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(net.one97.storefront.modal.sfcommon.View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ItemFullWidthRootRvSmallTiBinding itemFullWidthRootRvSmallTiBinding = this.viewBinding;
        if (itemFullWidthRootRvSmallTiBinding.glTop != null && itemFullWidthRootRvSmallTiBinding.glBottom != null && itemFullWidthRootRvSmallTiBinding.glStart != null && itemFullWidthRootRvSmallTiBinding.glEnd != null) {
            MetaLayout metaLayout = view.getmMetaLayout();
            boolean z10 = !StringUtils.isEmpty(metaLayout != null ? metaLayout.getmBoundaryColor() : null);
            WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
            boolean z11 = this.isBorderApplied;
            ItemFullWidthRootRvSmallTiBinding itemFullWidthRootRvSmallTiBinding2 = this.viewBinding;
            widgetUtil.adjustGuideLinesForBorder(z10, z11, itemFullWidthRootRvSmallTiBinding2.glTop, itemFullWidthRootRvSmallTiBinding2.glBottom, itemFullWidthRootRvSmallTiBinding2.glStart, itemFullWidthRootRvSmallTiBinding2.glEnd);
            boolean z12 = this.isBorderApplied;
            if (z10 != z12) {
                this.isBorderApplied = !z12;
            }
        }
        if (view.getmMetaLayout() != null) {
            MetaLayout metaLayout2 = view.getmMetaLayout();
            if ((metaLayout2 != null ? metaLayout2.getBgColor() : null) != null) {
                ConstraintLayout constraintLayout = this.viewBinding.accClRoot;
                SFPalette.BG bg2 = SFPalette.BG.BG_TRANSPARENT;
                MetaLayout metaLayout3 = view.getmMetaLayout();
                constraintLayout.setBackgroundColor(resolveColorInVH(bg2, metaLayout3 != null ? metaLayout3.getBgColor() : null, R.color.transparent));
            } else {
                this.viewBinding.accClRoot.setBackgroundColor(resolveColorInVH(SFPalette.BG.BG_TRANSPARENT, (String) null, R.color.transparent));
            }
        } else {
            this.viewBinding.accClRoot.setBackgroundColor(resolveColorInVH(SFPalette.BG.BG_TRANSPARENT, (String) null, R.color.transparent));
        }
        this.viewBinding.setView(view);
        this.viewBinding.setHandler(this);
        RecyclerView accRvThinBanner = this.viewBinding.accRvThinBanner;
        Intrinsics.checkNotNullExpressionValue(accRvThinBanner, "accRvThinBanner");
        updateAdapterData(accRvThinBanner, view);
        this.viewBinding.executePendingBindings();
        this.viewBinding.subTitle.setVisibility(StringUtils.isEmpty(view.getSubtitle()) ? 8 : 0);
        applyListSmallTiTitleSpacing(view);
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void setupVHForHomeRevampV3() {
        super.setupVHForHomeRevampV3();
        HomeRevampV3 homeRevampV3 = HomeRevampV3.INSTANCE;
        SFRobotoTextView viewName = this.viewBinding.viewName;
        Intrinsics.checkNotNullExpressionValue(viewName, "viewName");
        homeRevampV3.setTitleStyle(viewName, getmCustomAction());
        this.viewBinding.subTitle.setVisibility(8);
        ViewGroup.LayoutParams layoutParams = this.viewBinding.viewName.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.setMarginStart(homeRevampV3.getSPACE_TITLE_TOP());
        }
        ViewGroup.LayoutParams layoutParams2 = this.viewBinding.viewName.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        if (marginLayoutParams2 != null) {
            marginLayoutParams2.topMargin = homeRevampV3.getSPACE_TITLE_TOP();
        }
        ViewGroup.LayoutParams layoutParams3 = this.viewBinding.subtitleItemSpacing.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
        if (marginLayoutParams3 != null) {
            marginLayoutParams3.topMargin = homeRevampV3.getSPACE_TITLE_BOTTOM() / 2;
        }
        ViewGroup.LayoutParams layoutParams4 = this.viewBinding.accRvThinBanner.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
        if (marginLayoutParams4 != null) {
            marginLayoutParams4.topMargin = 0;
        }
    }
}
