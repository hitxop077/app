package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.databinding.CarouselPortraitSmallLayoutBinding;
import net.one97.storefront.databinding.LytCustomSeekbarBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.modal.sfcommon.ViewTab;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.ScrollIndicatorUtils;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.adapter.CarouselPortraitSmallAdapter;
import net.one97.storefront.view.adapter.SFItemRVAdapter;
import net.one97.storefront.view.decoration.ItemMarginDecoration;
import net.one97.storefront.view.viewbindings.CommonViewBindings;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 ;2\u00020\u0001:\u0001;B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u000eJ\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u000eJ+\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001f\u0010\u001dJ#\u0010\"\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b$\u0010\u001dJ\u000f\u0010%\u001a\u00020\u000fH\u0016¢\u0006\u0004\b%\u0010&J\u0019\u0010'\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b'\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010(R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010)R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010*R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010+\u001a\u0004\b,\u0010-R$\u0010/\u001a\u0004\u0018\u00010.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u0018\u00106\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u00109\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006<"}, d2 = {"Lnet/one97/storefront/view/viewholder/CarouselPortraitSmallVH;", "Lnet/one97/storefront/view/viewholder/BaseHorizontalVH;", "Lnet/one97/storefront/databinding/CarouselPortraitSmallLayoutBinding;", "viewBinding", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "gaListener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lnet/one97/storefront/databinding/CarouselPortraitSmallLayoutBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;Landroid/view/ViewGroup;)V", "", "initScrollIndicator", "()V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "computeIndicator", "(Landroidx/recyclerview/widget/RecyclerView;Lnet/one97/storefront/modal/sfcommon/View;)V", "updateBottomPadding", "", "getBottomPadding", "()I", "updateV1Type", "configRV", "(Landroidx/recyclerview/widget/RecyclerView;Lnet/one97/storefront/widgets/callback/CustomAction;Lnet/one97/storefront/listeners/IGAHandlerListener;)V", "updateViewAllIconSize", "(Lnet/one97/storefront/modal/sfcommon/View;)V", "updateViewAllIconMargin", "updateBg", "Landroidx/databinding/VI3TfJlk;", "binding", "updateView", "(Lnet/one97/storefront/modal/sfcommon/View;Landroidx/databinding/VI3TfJlk;)V", "updateAdapter", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "doBinding", "Lnet/one97/storefront/databinding/CarouselPortraitSmallLayoutBinding;", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "Lnet/one97/storefront/widgets/callback/CustomAction;", "Landroid/view/ViewGroup;", "getParent", "()Landroid/view/ViewGroup;", "Lnet/one97/storefront/view/adapter/SFItemRVAdapter;", "adapter", "Lnet/one97/storefront/view/adapter/SFItemRVAdapter;", "getAdapter", "()Lnet/one97/storefront/view/adapter/SFItemRVAdapter;", "setAdapter", "(Lnet/one97/storefront/view/adapter/SFItemRVAdapter;)V", "Landroid/widget/SeekBar;", "customSeekbar", "Landroid/widget/SeekBar;", "Lnet/one97/storefront/databinding/LytCustomSeekbarBinding;", "lytCustomSeekbarBinding", "Lnet/one97/storefront/databinding/LytCustomSeekbarBinding;", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CarouselPortraitSmallVH extends BaseHorizontalVH {
    private static final int VIEW_ALL_ICON_MARGIN_END_DP_BIG_IMAGE = 7;
    private static final int VIEW_ALL_ICON_MARGIN_END_DP_DEFAULT = 26;
    private static final int VIEW_ALL_ICON_SIZE_DP_20 = 20;
    private SFItemRVAdapter adapter;
    private final CustomAction customAction;
    private SeekBar customSeekbar;
    private final IGAHandlerListener gaListener;
    private LytCustomSeekbarBinding lytCustomSeekbarBinding;
    private final ViewGroup parent;
    private final CarouselPortraitSmallLayoutBinding viewBinding;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CarouselPortraitSmallVH(CarouselPortraitSmallLayoutBinding viewBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction, ViewGroup parent) {
        super(viewBinding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.viewBinding = viewBinding;
        this.gaListener = iGAHandlerListener;
        this.customAction = customAction;
        this.parent = parent;
        RecyclerView accRv = viewBinding.accRv;
        Intrinsics.checkNotNullExpressionValue(accRv, "accRv");
        configRV(accRv, customAction, iGAHandlerListener);
        initScrollIndicator();
        updateV1Type();
    }

    private final void computeIndicator(RecyclerView recyclerView, View view) {
        if (ScrollIndicatorUtils.INSTANCE.updateIndicator(recyclerView, this.customSeekbar)) {
            CommonViewBindings.setScrollerVisibility(this.customSeekbar, view, this.customAction);
        } else {
            SeekBar seekBar = this.customSeekbar;
            if (seekBar != null) {
                seekBar.setVisibility(8);
            }
        }
        updateBottomPadding();
    }

    private final void configRV(RecyclerView recyclerView, CustomAction customAction, IGAHandlerListener gaListener) {
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        this.adapter = new CarouselPortraitSmallAdapter(null, gaListener, customAction, this.parent);
        recyclerView.addItemDecoration(new ItemMarginDecoration(1, p497q7.LNd998w.osx7Pl0E(8)));
        recyclerView.setAdapter(this.adapter);
        SFUtils.INSTANCE.setScrollObserverForImpression(customAction, recyclerView, null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void doBinding$lambda$0(CarouselPortraitSmallVH carouselPortraitSmallVH, View view) {
        RecyclerView accRv = carouselPortraitSmallVH.viewBinding.accRv;
        Intrinsics.checkNotNullExpressionValue(accRv, "accRv");
        carouselPortraitSmallVH.computeIndicator(accRv, view);
    }

    private final int getBottomPadding() {
        SeekBar seekBar = this.customSeekbar;
        return (seekBar == null || seekBar.getVisibility() != 0) ? p497q7.LNd998w.osx7Pl0E(16) : p497q7.LNd998w.osx7Pl0E(0);
    }

    private final void initScrollIndicator() {
        ViewStub viewStubRjljd6i = this.viewBinding.customSeekbarStub.rjljd6i();
        if (viewStubRjljd6i != null) {
            viewStubRjljd6i.inflate();
        }
        androidx.databinding.VI3TfJlk vI3TfJlkDUI84 = this.viewBinding.customSeekbarStub.dUI84();
        LytCustomSeekbarBinding lytCustomSeekbarBinding = vI3TfJlkDUI84 instanceof LytCustomSeekbarBinding ? (LytCustomSeekbarBinding) vI3TfJlkDUI84 : null;
        this.lytCustomSeekbarBinding = lytCustomSeekbarBinding;
        SeekBar seekBar = lytCustomSeekbarBinding != null ? lytCustomSeekbarBinding.customSeekbar : null;
        this.customSeekbar = seekBar;
        if (seekBar != null) {
            seekBar.setEnabled(false);
        }
        SeekBar seekBar2 = this.customSeekbar;
        if (seekBar2 != null) {
            seekBar2.setVisibility(8);
        }
        ScrollIndicatorUtils.INSTANCE.setSeekBarColors(this.customSeekbar, resolveColorInVH(SFPalette.BG.SCROLL_INDICATOR_THUMB_COLOR, (String) null, R.color.white), resolveColorInVH(SFPalette.BG.SCROLL_INDICATOR_BG_COLOR, (String) null, R.color.color_D8E7F7));
        this.viewBinding.accRv.addOnScrollListener(new RecyclerView.AXWzg4r() { // from class: net.one97.storefront.view.viewholder.CarouselPortraitSmallVH.initScrollIndicator.1
            @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                ScrollIndicatorUtils.INSTANCE.updateIndicator(recyclerView, CarouselPortraitSmallVH.this.customSeekbar);
            }
        });
    }

    private final void updateAdapter(View view) {
        SFItemRVAdapter sFItemRVAdapter = this.adapter;
        if (sFItemRVAdapter != null) {
            sFItemRVAdapter.setData(view, view.getItems(), view.getId());
        }
        setGAData(view.getGaData());
    }

    private final void updateBg(View view) {
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        RelativeLayout accClParent = this.viewBinding.accClParent;
        Intrinsics.checkNotNullExpressionValue(accClParent, "accClParent");
        widgetUtil.updateContainerBackGround(view, context, accClParent, R.color.sf_white, getmCustomAction());
    }

    private final void updateBottomPadding() {
        int bottomPadding = getBottomPadding();
        RelativeLayout relativeLayout = this.viewBinding.accClParent;
        relativeLayout.setPadding(relativeLayout.getPaddingLeft(), this.viewBinding.accClParent.getPaddingTop(), this.viewBinding.accClParent.getPaddingRight(), bottomPadding);
    }

    private final void updateV1Type() {
        ViewGroup.LayoutParams layoutParams = this.viewBinding.accClParent.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.leftMargin = HomeRevampV3.INSTANCE.getLEFT_RIGHT_MARGIN_V3();
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = HomeRevampV3.INSTANCE.getTOP_BOTTOM_MARGIN_V3();
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.rightMargin = HomeRevampV3.INSTANCE.getLEFT_RIGHT_MARGIN_V3();
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.bottomMargin = HomeRevampV3.INSTANCE.getTOP_BOTTOM_MARGIN_V3();
        }
        this.viewBinding.accClParent.setLayoutParams(marginLayoutParams);
        RelativeLayout relativeLayout = this.viewBinding.accClParent;
        relativeLayout.setPadding(relativeLayout.getPaddingLeft(), this.viewBinding.accClParent.getPaddingTop(), this.viewBinding.accClParent.getPaddingRight(), p497q7.LNd998w.osx7Pl0E(16));
        this.viewBinding.accRv.setPadding(p497q7.LNd998w.osx7Pl0E(12), this.viewBinding.accRv.getPaddingTop(), this.viewBinding.accRv.getPaddingRight(), this.viewBinding.accRv.getPaddingBottom());
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        RecyclerView accRv = this.viewBinding.accRv;
        Intrinsics.checkNotNullExpressionValue(accRv, "accRv");
        widgetUtil.setWidgetContainerMargin(accRv, -1.0f, p497q7.LNd998w.osx7Pl0E(16), -1.0f, -1.0f);
        HomeRevampV3 homeRevampV3 = HomeRevampV3.INSTANCE;
        TextView viewName = this.viewBinding.viewName;
        Intrinsics.checkNotNullExpressionValue(viewName, "viewName");
        homeRevampV3.setTitleStyle(viewName, getmCustomAction());
        ViewGroup.LayoutParams layoutParams2 = this.viewBinding.viewName.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        if (marginLayoutParams2 != null) {
            marginLayoutParams2.topMargin = homeRevampV3.getSPACE_TITLE_TOP();
        }
        ViewGroup.LayoutParams layoutParams3 = this.viewBinding.viewAllIv.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
        if (marginLayoutParams3 != null) {
            marginLayoutParams3.topMargin = homeRevampV3.getSPACE_TITLE_TOP();
        }
    }

    private final void updateView(View view, androidx.databinding.VI3TfJlk binding) {
        if (binding != null) {
            binding.setVariable(net.one97.paytm.common.widgets.RFQ3AA8.ivfTYNl, view);
        }
    }

    private final void updateViewAllIconMargin(View view) {
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        SFBaseImageView viewAllIv = this.viewBinding.viewAllIv;
        Intrinsics.checkNotNullExpressionValue(viewAllIv, "viewAllIv");
        ViewTab viewTab = view.getViewTab();
        widgetUtil.applyViewTabIconMarginEnd(viewAllIv, viewTab != null ? viewTab.getType() : null, 7, 26);
    }

    private final void updateViewAllIconSize(View view) {
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        SFBaseImageView viewAllIv = this.viewBinding.viewAllIv;
        Intrinsics.checkNotNullExpressionValue(viewAllIv, "viewAllIv");
        ViewTab viewTab = view.getViewTab();
        widgetUtil.applyViewTabIconSize(viewAllIv, viewTab != null ? viewTab.getType() : null, 20);
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(final View view) {
        super.doBinding(view);
        if (view != null) {
            updateViewAllIconSize(view);
            updateViewAllIconMargin(view);
        }
        this.viewBinding.setVariable(BR.handler, this);
        this.viewBinding.setVariable(BR.view, view);
        this.viewBinding.executePendingBindings();
        this.viewBinding.setHandler(this);
        if (view != null) {
            updateView(view, this.viewBinding);
            updateAdapter(view);
            updateBg(view);
            this.viewBinding.accRv.post(new Runnable() { // from class: net.one97.storefront.view.viewholder.JmXmcSi
                @Override // java.lang.Runnable
                public final void run() {
                    CarouselPortraitSmallVH.doBinding$lambda$0(this.njNibPNp, view);
                }
            });
        }
    }

    public final SFItemRVAdapter getAdapter() {
        return this.adapter;
    }

    public final ViewGroup getParent() {
        return this.parent;
    }

    @Override // net.one97.storefront.view.viewholder.BaseHorizontalVH
    public RecyclerView getRecyclerView() {
        RecyclerView accRv = this.viewBinding.accRv;
        Intrinsics.checkNotNullExpressionValue(accRv, "accRv");
        return accRv;
    }

    public final void setAdapter(SFItemRVAdapter sFItemRVAdapter) {
        this.adapter = sFItemRVAdapter;
    }
}
