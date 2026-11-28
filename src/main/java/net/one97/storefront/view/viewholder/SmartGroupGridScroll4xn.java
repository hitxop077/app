package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.R;
import net.one97.storefront.databinding.LytScroll4xnBinding;
import net.one97.storefront.databinding.SmartGroupGrid4xnRvBinding;
import net.one97.storefront.databinding.SmartGroupGrid4xnRvV2Binding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.ProgrammaticIconAdsHelper;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.adapter.PagerAdapter;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.ISFContainerDataProvider;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import net.one97.storefront.widgets.component.tooltip.ITooltipManager;
import net.one97.storefront.widgets.component.tooltip.SfTooltipManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 G2\u00020\u00012\u00020\u0002:\u0001GBC\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\u0015J'\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ=\u0010!\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00052\b\u0010 \u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b!\u0010\"J)\u0010(\u001a\u00020\u00132\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#2\b\u0010'\u001a\u0004\u0018\u00010&H\u0014¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u000bH\u0014¢\u0006\u0004\b*\u0010+J-\u00100\u001a\u00020\u00132\b\u0010-\u001a\u0004\u0018\u00010,2\b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b0\u00101J\u0019\u00104\u001a\u0004\u0018\u0001032\u0006\u00102\u001a\u00020$H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u000bH\u0016¢\u0006\u0004\b6\u0010+J\u000f\u00107\u001a\u00020\u000bH\u0016¢\u0006\u0004\b7\u0010+J\u0017\u00108\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b8\u0010\u0015R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00109R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010:R\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010;R\u0018\u0010=\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010@\u001a\u00020?8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010C\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010E\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010F¨\u0006H"}, d2 = {"Lnet/one97/storefront/view/viewholder/SmartGroupGridScroll4xn;", "Lnet/one97/storefront/view/viewholder/SmartGroupGrid4XNVH;", "Lnet/one97/storefront/view/viewholder/IHorizontalVH;", "Landroid/view/ViewGroup;", "parent", "Landroidx/databinding/VI3TfJlk;", "parentBinding", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "gaListener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "", "columnCount", "", "borderPresent", "widgetType", "<init>", "(Landroid/view/ViewGroup;Landroidx/databinding/VI3TfJlk;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;IZI)V", "position", "", "handleGAForPosition", "(I)V", "handleTooltip", "setScrollContentDesc", "chunkPosition", "chunkSize", "localPosition", "getActualPosition", "(III)I", "resetWidgetState", "()V", "binding", "listener", "setGridBinding", "(ILandroidx/databinding/VI3TfJlk;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;I)V", "", "Lnet/one97/storefront/modal/sfcommon/Item;", "items", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "setAdapterData", "(Ljava/util/List;Lnet/one97/storefront/modal/sfcommon/View;)V", "getGridLayout", "()I", "Landroid/os/Bundle;", ScanNPayPaymentsConstants.KEY_BUNDLE, "Lnet/one97/storefront/view/viewholder/SFBaseViewHolder$IParentListProvider;", "parentListProvider", "doRebinding", "(Landroid/os/Bundle;Lnet/one97/storefront/modal/sfcommon/View;Lnet/one97/storefront/view/viewholder/SFBaseViewHolder$IParentListProvider;)V", TooltipItemAddressModel.TYPE_ITEM, "Landroid/view/View;", "getWidgetView", "(Lnet/one97/storefront/modal/sfcommon/Item;)Landroid/view/View;", "getFirstVisibleItemPosition", "getLastVisibleItemPosition", "smoothScrollToPosition", "Landroidx/databinding/VI3TfJlk;", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "Lnet/one97/storefront/widgets/callback/CustomAction;", "Landroidx/constraintlayout/widget/Guideline;", "glTop", "Landroidx/constraintlayout/widget/Guideline;", "Lnet/one97/storefront/databinding/LytScroll4xnBinding;", "gridBinding", "Lnet/one97/storefront/databinding/LytScroll4xnBinding;", "Lnet/one97/storefront/view/adapter/PagerAdapter;", "pagerAdapter", "Lnet/one97/storefront/view/adapter/PagerAdapter;", "lastSelectedPage", "I", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SmartGroupGridScroll4xn extends SmartGroupGrid4XNVH implements IHorizontalVH {
    public static final int MAX_ITEM_IN_PAGE = 4;
    private final CustomAction customAction;
    private final IGAHandlerListener gaListener;
    private Guideline glTop;
    private LytScroll4xnBinding gridBinding;
    private int lastSelectedPage;
    private PagerAdapter pagerAdapter;
    private final androidx.databinding.VI3TfJlk parentBinding;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmartGroupGridScroll4xn(ViewGroup parent, androidx.databinding.VI3TfJlk parentBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction, int i10, boolean z10, int i11) {
        super(parent, parentBinding, iGAHandlerListener, customAction, i10, z10, false, i11);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(parentBinding, "parentBinding");
        this.parentBinding = parentBinding;
        this.gaListener = iGAHandlerListener;
        this.customAction = customAction;
        if (parentBinding instanceof SmartGroupGrid4xnRvBinding) {
            this.glTop = ((SmartGroupGrid4xnRvBinding) parentBinding).glTop;
        } else if (parentBinding instanceof SmartGroupGrid4xnRvV2Binding) {
            this.glTop = ((SmartGroupGrid4xnRvV2Binding) parentBinding).glTop;
        }
        setScrollContentDesc(0);
    }

    private final int getActualPosition(int chunkPosition, int chunkSize, int localPosition) {
        return (chunkPosition * chunkSize) + localPosition;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleGAForPosition(int position) {
        List<Item> items;
        List list;
        try {
            LytScroll4xnBinding lytScroll4xnBinding = this.gridBinding;
            if (lytScroll4xnBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gridBinding");
                lytScroll4xnBinding = null;
            }
            View view = lytScroll4xnBinding.getView();
            if (view == null || (items = view.getItems()) == null) {
                return;
            }
            List<Item> list2 = items;
            PagerAdapter pagerAdapter = this.pagerAdapter;
            if (pagerAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pagerAdapter");
                pagerAdapter = null;
            }
            List listChunked = CollectionsKt.chunked(list2, pagerAdapter.getCHUNK_SIZE());
            if (listChunked == null || (list = (List) listChunked.get(position)) == null) {
                return;
            }
            int i10 = 0;
            for (Object obj : list) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Item item = (Item) obj;
                if (item != null) {
                    PagerAdapter pagerAdapter2 = this.pagerAdapter;
                    if (pagerAdapter2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("pagerAdapter");
                        pagerAdapter2 = null;
                    }
                    int actualPosition = getActualPosition(position, pagerAdapter2.getCHUNK_SIZE(), i10);
                    if (ProgrammaticIconAdsHelper.shouldDeferStandardImpression(item)) {
                        ProgrammaticIconAdsHelper.fireDeferredImpressionIfImageAlreadyLoaded(item, actualPosition, new ProgrammaticIconAdsHelper.ProgrammaticIconImpressionHandler() { // from class: net.one97.storefront.view.viewholder.G3aFYR0
                            @Override // net.one97.storefront.utils.ProgrammaticIconAdsHelper.ProgrammaticIconImpressionHandler
                            public final void fireImpression(Item item2, int i12) {
                                SmartGroupGridScroll4xn.handleGAForPosition$lambda$4$lambda$3$lambda$2(this.eszJ2B0a, item2, i12);
                            }
                        });
                    } else {
                        handleGAImpression(item, actualPosition);
                    }
                }
                i10 = i11;
            }
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleGAForPosition$lambda$4$lambda$3$lambda$2(SmartGroupGridScroll4xn smartGroupGridScroll4xn, Item resolved, int i10) {
        Intrinsics.checkNotNullParameter(resolved, "resolved");
        smartGroupGridScroll4xn.handleGAImpression(resolved, i10);
    }

    private final void handleTooltip(int position) {
        List<Item> items;
        List list;
        try {
            LytScroll4xnBinding lytScroll4xnBinding = this.gridBinding;
            if (lytScroll4xnBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gridBinding");
                lytScroll4xnBinding = null;
            }
            View view = lytScroll4xnBinding.getView();
            if (view == null || (items = view.getItems()) == null) {
                return;
            }
            List<Item> list2 = items;
            PagerAdapter pagerAdapter = this.pagerAdapter;
            if (pagerAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pagerAdapter");
                pagerAdapter = null;
            }
            List listChunked = CollectionsKt.chunked(list2, pagerAdapter.getCHUNK_SIZE());
            if (listChunked == null || (list = (List) listChunked.get(position)) == null) {
                return;
            }
            int i10 = 0;
            for (Object obj : list) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Item item = (Item) obj;
                if (item != null) {
                    PagerAdapter pagerAdapter2 = this.pagerAdapter;
                    if (pagerAdapter2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("pagerAdapter");
                        pagerAdapter2 = null;
                    }
                    int actualPosition = getActualPosition(position, pagerAdapter2.getCHUNK_SIZE(), i10);
                    if (ProgrammaticIconAdsHelper.shouldDeferStandardImpression(item)) {
                        ProgrammaticIconAdsHelper.fireDeferredImpressionIfImageAlreadyLoaded(item, actualPosition, new ProgrammaticIconAdsHelper.ProgrammaticIconImpressionHandler() { // from class: net.one97.storefront.view.viewholder.MsY3Fb1M
                            @Override // net.one97.storefront.utils.ProgrammaticIconAdsHelper.ProgrammaticIconImpressionHandler
                            public final void fireImpression(Item item2, int i12) {
                                SmartGroupGridScroll4xn.handleTooltip$lambda$7$lambda$6$lambda$5(this.eszJ2B0a, item2, i12);
                            }
                        });
                    } else {
                        handleGAImpression(item, actualPosition);
                    }
                }
                i10 = i11;
            }
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleTooltip$lambda$7$lambda$6$lambda$5(SmartGroupGridScroll4xn smartGroupGridScroll4xn, Item resolved, int i10) {
        Intrinsics.checkNotNullParameter(resolved, "resolved");
        smartGroupGridScroll4xn.handleGAImpression(resolved, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setScrollContentDesc(int position) {
        int i10 = position + 1;
        try {
            LytScroll4xnBinding lytScroll4xnBinding = this.gridBinding;
            LytScroll4xnBinding lytScroll4xnBinding2 = null;
            if (lytScroll4xnBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gridBinding");
                lytScroll4xnBinding = null;
            }
            String str = "page " + i10 + " of " + lytScroll4xnBinding.intoTabLayout.getTabCount();
            LytScroll4xnBinding lytScroll4xnBinding3 = this.gridBinding;
            if (lytScroll4xnBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gridBinding");
                lytScroll4xnBinding3 = null;
            }
            if (position < lytScroll4xnBinding3.intoTabLayout.getTabCount() - 1) {
                String str2 = str + SFConstants.sf_swipe_for_page + (position + 2);
                LytScroll4xnBinding lytScroll4xnBinding4 = this.gridBinding;
                if (lytScroll4xnBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("gridBinding");
                } else {
                    lytScroll4xnBinding2 = lytScroll4xnBinding4;
                }
                lytScroll4xnBinding2.accLlParent.setContentDescription(str2);
                return;
            }
            LytScroll4xnBinding lytScroll4xnBinding5 = this.gridBinding;
            if (lytScroll4xnBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gridBinding");
                lytScroll4xnBinding5 = null;
            }
            lytScroll4xnBinding5.accLlParent.announceForAccessibility(str);
            LytScroll4xnBinding lytScroll4xnBinding6 = this.gridBinding;
            if (lytScroll4xnBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gridBinding");
            } else {
                lytScroll4xnBinding2 = lytScroll4xnBinding6;
            }
            lytScroll4xnBinding2.accLlParent.setContentDescription(str);
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    @Override // net.one97.storefront.view.viewholder.SmartGroupGrid4XNVH, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doRebinding(Bundle bundle, View view, SFBaseViewHolder.IParentListProvider parentListProvider) {
        super.doRebinding(bundle, view, parentListProvider);
        LogUtils.d(ClickableRVChildViewHolder.TAG, "Re-bind called for 4xn-scroll widget");
    }

    @Override // net.one97.storefront.view.viewholder.IHorizontalVH
    public int getFirstVisibleItemPosition() {
        LytScroll4xnBinding lytScroll4xnBinding = this.gridBinding;
        if (lytScroll4xnBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gridBinding");
            lytScroll4xnBinding = null;
        }
        return lytScroll4xnBinding.accPager.getCurrentItem() * 4;
    }

    @Override // net.one97.storefront.view.viewholder.SmartGroupGrid4XNVH
    public int getGridLayout() {
        return R.layout.lyt_scroll_4xn;
    }

    @Override // net.one97.storefront.view.viewholder.IHorizontalVH
    public int getLastVisibleItemPosition() {
        LytScroll4xnBinding lytScroll4xnBinding = this.gridBinding;
        if (lytScroll4xnBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gridBinding");
            lytScroll4xnBinding = null;
        }
        return (lytScroll4xnBinding.accPager.getCurrentItem() * 4) + 3;
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public android.view.View getWidgetView(Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        LytScroll4xnBinding lytScroll4xnBinding = this.gridBinding;
        if (lytScroll4xnBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gridBinding");
            lytScroll4xnBinding = null;
        }
        return lytScroll4xnBinding.accPager;
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void resetWidgetState() {
        LogUtils.e("scroll4xn", "resetWidgetState");
        if (this.gridBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gridBinding");
        }
        LytScroll4xnBinding lytScroll4xnBinding = this.gridBinding;
        LytScroll4xnBinding lytScroll4xnBinding2 = null;
        if (lytScroll4xnBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gridBinding");
            lytScroll4xnBinding = null;
        }
        if (lytScroll4xnBinding.accPager != null) {
            if (this.pagerAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pagerAdapter");
            }
            PagerAdapter pagerAdapter = this.pagerAdapter;
            if (pagerAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pagerAdapter");
                pagerAdapter = null;
            }
            List<List<Item>> items = pagerAdapter.getItems();
            if (items == null || items.isEmpty()) {
                return;
            }
            LytScroll4xnBinding lytScroll4xnBinding3 = this.gridBinding;
            if (lytScroll4xnBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gridBinding");
            } else {
                lytScroll4xnBinding2 = lytScroll4xnBinding3;
            }
            resetViewPagerState(lytScroll4xnBinding2.accPager);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0026  */
    /* JADX WARN: Code duplicated, block: B:18:0x002a  */
    /* JADX WARN: Code duplicated, block: B:20:0x0036  */
    /* JADX WARN: Code duplicated, block: B:22:0x003e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0096  */
    /* JADX WARN: Code duplicated, block: B:47:0x009a  */
    /* JADX WARN: Code duplicated, block: B:48:0x009e  */
    @Override // net.one97.storefront.view.viewholder.SmartGroupGrid4XNVH
    public void setAdapterData(List<Item> items, View view) {
        Guideline guideline;
        float widgetVerticalMargin;
        LytScroll4xnBinding lytScroll4xnBinding;
        LytScroll4xnBinding lytScroll4xnBinding2 = null;
        if (p497q7.IJQvNt.aXYSYCVY(view != null ? view.getTitle() : null)) {
            if (p497q7.IJQvNt.aXYSYCVY(view != null ? view.getSubtitle() : null)) {
                Guideline guideline2 = this.glTop;
                if (guideline2 != null) {
                    guideline2.setGuidelineBegin(0);
                }
            } else {
                guideline = this.glTop;
                if (guideline != null) {
                    if ("v2".equals(getStorefrontUIType())) {
                        widgetVerticalMargin = WidgetUtil.INSTANCE.getWTopBottomPaddingV2();
                    } else {
                        widgetVerticalMargin = WidgetUtil.INSTANCE.getWidgetVerticalMargin();
                    }
                    guideline.setGuidelineBegin((int) widgetVerticalMargin);
                }
            }
        } else {
            guideline = this.glTop;
            if (guideline != null) {
                if ("v2".equals(getStorefrontUIType())) {
                    widgetVerticalMargin = WidgetUtil.INSTANCE.getWTopBottomPaddingV2();
                } else {
                    widgetVerticalMargin = WidgetUtil.INSTANCE.getWidgetVerticalMargin();
                }
                guideline.setGuidelineBegin((int) widgetVerticalMargin);
            }
        }
        PagerAdapter pagerAdapter = this.pagerAdapter;
        if (pagerAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagerAdapter");
            pagerAdapter = null;
        }
        pagerAdapter.updateItems(items, view);
        LytScroll4xnBinding lytScroll4xnBinding3 = this.gridBinding;
        if (lytScroll4xnBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gridBinding");
            lytScroll4xnBinding3 = null;
        }
        lytScroll4xnBinding3.setView(view);
        List<Item> list = items;
        if (list == null || list.isEmpty()) {
            lytScroll4xnBinding = this.gridBinding;
            if (lytScroll4xnBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gridBinding");
            } else {
                lytScroll4xnBinding2 = lytScroll4xnBinding;
            }
            lytScroll4xnBinding2.intoTabLayout.setVisibility(8);
        } else {
            List<Item> list2 = items;
            PagerAdapter pagerAdapter2 = this.pagerAdapter;
            if (pagerAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pagerAdapter");
                pagerAdapter2 = null;
            }
            if (CollectionsKt.chunked(list2, pagerAdapter2.getCHUNK_SIZE()).size() > 1) {
                LytScroll4xnBinding lytScroll4xnBinding4 = this.gridBinding;
                if (lytScroll4xnBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("gridBinding");
                } else {
                    lytScroll4xnBinding2 = lytScroll4xnBinding4;
                }
                lytScroll4xnBinding2.intoTabLayout.setVisibility(0);
            } else {
                lytScroll4xnBinding = this.gridBinding;
                if (lytScroll4xnBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("gridBinding");
                } else {
                    lytScroll4xnBinding2 = lytScroll4xnBinding;
                }
                lytScroll4xnBinding2.intoTabLayout.setVisibility(8);
            }
        }
        handleGAForPosition(0);
    }

    @Override // net.one97.storefront.view.viewholder.SmartGroupGrid4XNVH
    public void setGridBinding(int columnCount, androidx.databinding.VI3TfJlk binding, IGAHandlerListener listener, final CustomAction customAction, int widgetType) {
        Intrinsics.checkNotNull(binding, "null cannot be cast to non-null type net.one97.storefront.databinding.LytScroll4xnBinding");
        LytScroll4xnBinding lytScroll4xnBinding = (LytScroll4xnBinding) binding;
        this.gridBinding = lytScroll4xnBinding;
        Context context = lytScroll4xnBinding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.pagerAdapter = new PagerAdapter(context, listener, customAction, SFUtils.INSTANCE.isScroll4xnV2(widgetType));
        LytScroll4xnBinding lytScroll4xnBinding2 = this.gridBinding;
        LytScroll4xnBinding lytScroll4xnBinding3 = null;
        if (lytScroll4xnBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gridBinding");
            lytScroll4xnBinding2 = null;
        }
        ViewPager2 viewPager2 = lytScroll4xnBinding2.accPager;
        PagerAdapter pagerAdapter = this.pagerAdapter;
        if (pagerAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagerAdapter");
            pagerAdapter = null;
        }
        viewPager2.setAdapter(pagerAdapter);
        LytScroll4xnBinding lytScroll4xnBinding4 = this.gridBinding;
        if (lytScroll4xnBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gridBinding");
            lytScroll4xnBinding4 = null;
        }
        ViewPager2 viewPager3 = lytScroll4xnBinding4.accPager;
        LytScroll4xnBinding lytScroll4xnBinding5 = this.gridBinding;
        if (lytScroll4xnBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gridBinding");
            lytScroll4xnBinding5 = null;
        }
        viewPager3.setPageTransformer(new androidx.viewpager2.widget.LNd998w(p497q7.LNd998w.osx7Pl0E((int) lytScroll4xnBinding5.getRoot().getContext().getResources().getDimension(R.dimen.smart_4xn_item_horizontal_margin))));
        LytScroll4xnBinding lytScroll4xnBinding6 = this.gridBinding;
        if (lytScroll4xnBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gridBinding");
            lytScroll4xnBinding6 = null;
        }
        lytScroll4xnBinding6.accPager.zPJpxWz(new ViewPager2.HicDZW() { // from class: net.one97.storefront.view.viewholder.SmartGroupGridScroll4xn.setGridBinding.1
            @Override // androidx.viewpager2.widget.ViewPager2.HicDZW
            public void onPageScrollStateChanged(int state) {
                SfTooltipManager sfTooltipManager;
                ISFContainerDataProvider isfContainerDataProvider;
                ISFContainerDataProvider isfContainerDataProvider2;
                ISFContainerDataProvider isfContainerDataProvider3;
                if (state != 0) {
                    if (state != 1) {
                        return;
                    }
                    CustomAction customAction2 = customAction;
                    ITooltipManager tooltipManager = (customAction2 == null || (isfContainerDataProvider3 = customAction2.getIsfContainerDataProvider()) == null) ? null : isfContainerDataProvider3.getTooltipManager();
                    SfTooltipManager sfTooltipManager2 = tooltipManager instanceof SfTooltipManager ? (SfTooltipManager) tooltipManager : null;
                    if (sfTooltipManager2 != null) {
                        SfTooltipManager.dismissCurrentTooltipPopup$default(sfTooltipManager2, false, 1, null);
                    }
                    CustomAction customAction3 = customAction;
                    ITooltipManager tooltipManager2 = (customAction3 == null || (isfContainerDataProvider2 = customAction3.getIsfContainerDataProvider()) == null) ? null : isfContainerDataProvider2.getTooltipManager();
                    sfTooltipManager = tooltipManager2 instanceof SfTooltipManager ? (SfTooltipManager) tooltipManager2 : null;
                    if (sfTooltipManager != null) {
                        sfTooltipManager.resetWalkthroughFromVertical();
                        return;
                    }
                    return;
                }
                LytScroll4xnBinding lytScroll4xnBinding7 = SmartGroupGridScroll4xn.this.gridBinding;
                if (lytScroll4xnBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("gridBinding");
                    lytScroll4xnBinding7 = null;
                }
                int currentItem = lytScroll4xnBinding7.accPager.getCurrentItem();
                int unused = SmartGroupGridScroll4xn.this.lastSelectedPage;
                if (SmartGroupGridScroll4xn.this.lastSelectedPage != currentItem) {
                    CustomAction customAction4 = customAction;
                    ITooltipManager tooltipManager3 = (customAction4 == null || (isfContainerDataProvider = customAction4.getIsfContainerDataProvider()) == null) ? null : isfContainerDataProvider.getTooltipManager();
                    sfTooltipManager = tooltipManager3 instanceof SfTooltipManager ? (SfTooltipManager) tooltipManager3 : null;
                    if (sfTooltipManager != null) {
                        sfTooltipManager.onScrolled(true);
                    }
                }
                SmartGroupGridScroll4xn.this.lastSelectedPage = currentItem;
            }

            @Override // androidx.viewpager2.widget.ViewPager2.HicDZW
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                SmartGroupGridScroll4xn.this.handleGAForPosition(position);
                LytScroll4xnBinding lytScroll4xnBinding7 = SmartGroupGridScroll4xn.this.gridBinding;
                if (lytScroll4xnBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("gridBinding");
                    lytScroll4xnBinding7 = null;
                }
                lytScroll4xnBinding7.accPager.setImportantForAccessibility(2);
                SmartGroupGridScroll4xn.this.setScrollContentDesc(position);
            }
        });
        try {
            LytScroll4xnBinding lytScroll4xnBinding7 = this.gridBinding;
            if (lytScroll4xnBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gridBinding");
                lytScroll4xnBinding7 = null;
            }
            android.view.View childAt = lytScroll4xnBinding7.accPager.getChildAt(0);
            childAt.setId(R.id.acc_pager_rv);
            if (Build.VERSION.SDK_INT >= 28) {
                childAt.setScreenReaderFocusable(true);
            }
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
        LytScroll4xnBinding lytScroll4xnBinding8 = this.gridBinding;
        if (lytScroll4xnBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gridBinding");
            lytScroll4xnBinding8 = null;
        }
        TabLayout tabLayout = lytScroll4xnBinding8.intoTabLayout;
        LytScroll4xnBinding lytScroll4xnBinding9 = this.gridBinding;
        if (lytScroll4xnBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gridBinding");
        } else {
            lytScroll4xnBinding3 = lytScroll4xnBinding9;
        }
        new com.google.android.material.tabs.AAnYcst(tabLayout, lytScroll4xnBinding3.accPager, new com.google.android.material.tabs.AAnYcst.InterfaceC0860AAnYcst() { // from class: net.one97.storefront.view.viewholder.QZbqw9bE
            @Override // com.google.android.material.tabs.AAnYcst.InterfaceC0860AAnYcst
            public final void eszJ2B0a(TabLayout.W7Cnq5 w7Cnq5, int i10) {
                Intrinsics.checkNotNullParameter(w7Cnq5, "tab");
            }
        }).eszJ2B0a();
    }

    @Override // net.one97.storefront.view.viewholder.IHorizontalVH
    public void smoothScrollToPosition(int position) {
        LytScroll4xnBinding lytScroll4xnBinding = this.gridBinding;
        if (lytScroll4xnBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gridBinding");
            lytScroll4xnBinding = null;
        }
        lytScroll4xnBinding.accPager.setCurrentItem(position / 4, true);
    }
}
