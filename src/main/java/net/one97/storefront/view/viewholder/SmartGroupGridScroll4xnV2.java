package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.RecyclerView;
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
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.adapter.PagerAdapter;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.ISFContainerDataProvider;
import net.one97.storefront.widgets.component.tooltip.ITooltipManager;
import net.one97.storefront.widgets.component.tooltip.SfTooltipManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002BC\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0015J'\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ=\u0010 \u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b \u0010!J)\u0010'\u001a\u00020\u00132\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\"2\b\u0010&\u001a\u0004\u0018\u00010%H\u0014¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u000bH\u0014¢\u0006\u0004\b)\u0010*J-\u0010/\u001a\u00020\u00132\b\u0010,\u001a\u0004\u0018\u00010+2\b\u0010&\u001a\u0004\u0018\u00010%2\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u000bH\u0016¢\u0006\u0004\b1\u0010*J\u000f\u00102\u001a\u00020\u000bH\u0016¢\u0006\u0004\b2\u0010*J\u0017\u00103\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b3\u0010\u0015R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00104R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u00105R\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u00106R\u0018\u00108\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010;\u001a\u00020:8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010>\u001a\u00020=8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010@\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006B"}, d2 = {"Lnet/one97/storefront/view/viewholder/SmartGroupGridScroll4xnV2;", "Lnet/one97/storefront/view/viewholder/SmartGroupGrid4XNVHV2;", "Lnet/one97/storefront/view/viewholder/IHorizontalVH;", "Landroid/view/ViewGroup;", "parent", "Landroidx/databinding/VI3TfJlk;", "parentBinding", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "gaListener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "", "columnCount", "", "borderPresent", "widgetType", "<init>", "(Landroid/view/ViewGroup;Landroidx/databinding/VI3TfJlk;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;IZI)V", "position", "", "handleGAForPosition", "(I)V", "setScrollContentDesc", "chunkPosition", "chunkSize", "localPosition", "getActualPosition", "(III)I", "resetWidgetState", "()V", "binding", "listener", "setGridBinding", "(ILandroidx/databinding/VI3TfJlk;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;I)V", "", "Lnet/one97/storefront/modal/sfcommon/Item;", "items", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "setAdapterData", "(Ljava/util/List;Lnet/one97/storefront/modal/sfcommon/View;)V", "getGridLayout", "()I", "Landroid/os/Bundle;", ScanNPayPaymentsConstants.KEY_BUNDLE, "Lnet/one97/storefront/view/viewholder/SFBaseViewHolder$IParentListProvider;", "parentListProvider", "doRebinding", "(Landroid/os/Bundle;Lnet/one97/storefront/modal/sfcommon/View;Lnet/one97/storefront/view/viewholder/SFBaseViewHolder$IParentListProvider;)V", "getFirstVisibleItemPosition", "getLastVisibleItemPosition", "smoothScrollToPosition", "Landroidx/databinding/VI3TfJlk;", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "Lnet/one97/storefront/widgets/callback/CustomAction;", "Landroidx/constraintlayout/widget/Guideline;", "glTop", "Landroidx/constraintlayout/widget/Guideline;", "Lnet/one97/storefront/databinding/LytScroll4xnBinding;", "gridBinding", "Lnet/one97/storefront/databinding/LytScroll4xnBinding;", "Lnet/one97/storefront/view/adapter/PagerAdapter;", "pagerAdapter", "Lnet/one97/storefront/view/adapter/PagerAdapter;", "lastSelectedPage", "I", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SmartGroupGridScroll4xnV2 extends SmartGroupGrid4XNVHV2 implements IHorizontalVH {
    public static final int $stable = 8;
    private final CustomAction customAction;
    private final IGAHandlerListener gaListener;
    private Guideline glTop;
    private LytScroll4xnBinding gridBinding;
    private int lastSelectedPage;
    private PagerAdapter pagerAdapter;
    private final androidx.databinding.VI3TfJlk parentBinding;

    /* JADX INFO: renamed from: net.one97.storefront.view.viewholder.SmartGroupGridScroll4xnV2$setGridBinding$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"net/one97/storefront/view/viewholder/SmartGroupGridScroll4xnV2$setGridBinding$1", "Landroidx/viewpager2/widget/ViewPager2$HicDZW;", "", "position", "", "onPageSelected", "(I)V", "state", "onPageScrollStateChanged", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass1 extends ViewPager2.HicDZW {
        final /* synthetic */ CustomAction $customAction;

        public AnonymousClass1(CustomAction customAction) {
            this.$customAction = customAction;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onPageScrollStateChanged$lambda$0(SmartGroupGridScroll4xnV2 smartGroupGridScroll4xnV2, CustomAction customAction) {
            ISFContainerDataProvider isfContainerDataProvider;
            LytScroll4xnBinding lytScroll4xnBinding = smartGroupGridScroll4xnV2.gridBinding;
            if (lytScroll4xnBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gridBinding");
                lytScroll4xnBinding = null;
            }
            int currentItem = lytScroll4xnBinding.accPager.getCurrentItem();
            int unused = smartGroupGridScroll4xnV2.lastSelectedPage;
            if (smartGroupGridScroll4xnV2.lastSelectedPage != currentItem) {
                ITooltipManager tooltipManager = (customAction == null || (isfContainerDataProvider = customAction.getIsfContainerDataProvider()) == null) ? null : isfContainerDataProvider.getTooltipManager();
                SfTooltipManager sfTooltipManager = tooltipManager instanceof SfTooltipManager ? (SfTooltipManager) tooltipManager : null;
                if (sfTooltipManager != null) {
                    sfTooltipManager.onScrolled(true);
                }
            }
            smartGroupGridScroll4xnV2.lastSelectedPage = currentItem;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.HicDZW
        public void onPageScrollStateChanged(int state) {
            ISFContainerDataProvider isfContainerDataProvider;
            ISFContainerDataProvider isfContainerDataProvider2;
            if (state == 0) {
                Handler handler = new Handler(Looper.getMainLooper());
                final SmartGroupGridScroll4xnV2 smartGroupGridScroll4xnV2 = SmartGroupGridScroll4xnV2.this;
                final CustomAction customAction = this.$customAction;
                handler.postDelayed(new Runnable() { // from class: net.one97.storefront.view.viewholder.MoZI6DVe
                    @Override // java.lang.Runnable
                    public final void run() {
                        SmartGroupGridScroll4xnV2.AnonymousClass1.onPageScrollStateChanged$lambda$0(smartGroupGridScroll4xnV2, customAction);
                    }
                }, 100L);
                return;
            }
            if (state != 1) {
                return;
            }
            CustomAction customAction2 = this.$customAction;
            ITooltipManager tooltipManager = (customAction2 == null || (isfContainerDataProvider2 = customAction2.getIsfContainerDataProvider()) == null) ? null : isfContainerDataProvider2.getTooltipManager();
            SfTooltipManager sfTooltipManager = tooltipManager instanceof SfTooltipManager ? (SfTooltipManager) tooltipManager : null;
            if (sfTooltipManager != null) {
                SfTooltipManager.dismissCurrentTooltipPopup$default(sfTooltipManager, false, 1, null);
            }
            CustomAction customAction3 = this.$customAction;
            ITooltipManager tooltipManager2 = (customAction3 == null || (isfContainerDataProvider = customAction3.getIsfContainerDataProvider()) == null) ? null : isfContainerDataProvider.getTooltipManager();
            SfTooltipManager sfTooltipManager2 = tooltipManager2 instanceof SfTooltipManager ? (SfTooltipManager) tooltipManager2 : null;
            if (sfTooltipManager2 != null) {
                sfTooltipManager2.resetWalkthroughFromVertical();
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.HicDZW
        public void onPageSelected(int position) {
            super.onPageSelected(position);
            SmartGroupGridScroll4xnV2.this.handleGAForPosition(position);
            LytScroll4xnBinding lytScroll4xnBinding = SmartGroupGridScroll4xnV2.this.gridBinding;
            if (lytScroll4xnBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gridBinding");
                lytScroll4xnBinding = null;
            }
            lytScroll4xnBinding.accPager.setImportantForAccessibility(2);
            SmartGroupGridScroll4xnV2.this.setScrollContentDesc(position);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmartGroupGridScroll4xnV2(ViewGroup parent, androidx.databinding.VI3TfJlk parentBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction, int i10, boolean z10, int i11) {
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
            int i10 = 0;
            View childAt = lytScroll4xnBinding.accPager.getChildAt(0);
            RecyclerView recyclerView = childAt instanceof RecyclerView ? (RecyclerView) childAt : null;
            RecyclerView.GMtmhHQ gMtmhHQFindViewHolderForAdapterPosition = recyclerView != null ? recyclerView.findViewHolderForAdapterPosition(position) : null;
            LytScroll4xnBinding lytScroll4xnBinding2 = this.gridBinding;
            if (lytScroll4xnBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gridBinding");
                lytScroll4xnBinding2 = null;
            }
            net.one97.storefront.modal.sfcommon.View view = lytScroll4xnBinding2.getView();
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
            for (Object obj : list) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Item item = (Item) obj;
                if (item != null) {
                    item.setParentPosition(getGAData());
                    item.setGaData(getGAData());
                    SFBaseViewHolder sFBaseViewHolder = gMtmhHQFindViewHolderForAdapterPosition instanceof SFBaseViewHolder ? (SFBaseViewHolder) gMtmhHQFindViewHolderForAdapterPosition : null;
                    if (sFBaseViewHolder != null) {
                        sFBaseViewHolder.setGAData(getGAData());
                    }
                    PagerAdapter pagerAdapter2 = this.pagerAdapter;
                    if (pagerAdapter2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("pagerAdapter");
                        pagerAdapter2 = null;
                    }
                    int actualPosition = getActualPosition(position, pagerAdapter2.getCHUNK_SIZE(), i10);
                    SFBaseViewHolder sFBaseViewHolder2 = gMtmhHQFindViewHolderForAdapterPosition instanceof SFBaseViewHolder ? (SFBaseViewHolder) gMtmhHQFindViewHolderForAdapterPosition : null;
                    if (sFBaseViewHolder2 != null) {
                        sFBaseViewHolder2.handleGAImpression(item, actualPosition);
                    }
                }
                i10 = i11;
            }
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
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
    public void doRebinding(Bundle bundle, net.one97.storefront.modal.sfcommon.View view, SFBaseViewHolder.IParentListProvider parentListProvider) {
        super.doRebinding(bundle, view, parentListProvider);
        LogUtils.d(ClickableRVChildViewHolder.TAG, "Re-bind called for 4xn-scroll widget");
    }

    @Override // net.one97.storefront.view.viewholder.IHorizontalVH
    public int getFirstVisibleItemPosition() {
        LytScroll4xnBinding lytScroll4xnBinding = this.gridBinding;
        PagerAdapter pagerAdapter = null;
        if (lytScroll4xnBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gridBinding");
            lytScroll4xnBinding = null;
        }
        int currentItem = lytScroll4xnBinding.accPager.getCurrentItem();
        PagerAdapter pagerAdapter2 = this.pagerAdapter;
        if (pagerAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagerAdapter");
            pagerAdapter2 = null;
        }
        LogUtils.d("loghai", "getFirstVisibleItemPosition " + (currentItem * pagerAdapter2.getCHUNK_SIZE()));
        LytScroll4xnBinding lytScroll4xnBinding2 = this.gridBinding;
        if (lytScroll4xnBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gridBinding");
            lytScroll4xnBinding2 = null;
        }
        int currentItem2 = lytScroll4xnBinding2.accPager.getCurrentItem();
        PagerAdapter pagerAdapter3 = this.pagerAdapter;
        if (pagerAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagerAdapter");
        } else {
            pagerAdapter = pagerAdapter3;
        }
        return currentItem2 * pagerAdapter.getCHUNK_SIZE();
    }

    @Override // net.one97.storefront.view.viewholder.SmartGroupGrid4XNVH
    public int getGridLayout() {
        return R.layout.lyt_scroll_4xn;
    }

    @Override // net.one97.storefront.view.viewholder.IHorizontalVH
    public int getLastVisibleItemPosition() {
        LytScroll4xnBinding lytScroll4xnBinding = this.gridBinding;
        PagerAdapter pagerAdapter = null;
        if (lytScroll4xnBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gridBinding");
            lytScroll4xnBinding = null;
        }
        int currentItem = lytScroll4xnBinding.accPager.getCurrentItem();
        PagerAdapter pagerAdapter2 = this.pagerAdapter;
        if (pagerAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagerAdapter");
            pagerAdapter2 = null;
        }
        int cHUNK_SIZE$storefront_release = currentItem * pagerAdapter2.getCHUNK_SIZE();
        PagerAdapter pagerAdapter3 = this.pagerAdapter;
        if (pagerAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagerAdapter");
            pagerAdapter3 = null;
        }
        LogUtils.d("loghai", "getLastVisibleItemPosition " + ((cHUNK_SIZE$storefront_release + pagerAdapter3.getCHUNK_SIZE()) - 1));
        LytScroll4xnBinding lytScroll4xnBinding2 = this.gridBinding;
        if (lytScroll4xnBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gridBinding");
            lytScroll4xnBinding2 = null;
        }
        int currentItem2 = lytScroll4xnBinding2.accPager.getCurrentItem();
        PagerAdapter pagerAdapter4 = this.pagerAdapter;
        if (pagerAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagerAdapter");
            pagerAdapter4 = null;
        }
        int cHUNK_SIZE$storefront_release2 = currentItem2 * pagerAdapter4.getCHUNK_SIZE();
        PagerAdapter pagerAdapter5 = this.pagerAdapter;
        if (pagerAdapter5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagerAdapter");
        } else {
            pagerAdapter = pagerAdapter5;
        }
        return (cHUNK_SIZE$storefront_release2 + pagerAdapter.getCHUNK_SIZE()) - 1;
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void resetWidgetState() {
        LogUtils.e("scroll4xnV2", "resetWidgetState");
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
    public void setAdapterData(List<Item> items, net.one97.storefront.modal.sfcommon.View view) {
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

    @Override // net.one97.storefront.view.viewholder.SmartGroupGrid4XNVHV2, net.one97.storefront.view.viewholder.SmartGroupGrid4XNVH
    public void setGridBinding(int columnCount, androidx.databinding.VI3TfJlk binding, IGAHandlerListener listener, CustomAction customAction, int widgetType) {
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
        lytScroll4xnBinding6.accPager.zPJpxWz(new AnonymousClass1(customAction));
        try {
            LytScroll4xnBinding lytScroll4xnBinding7 = this.gridBinding;
            if (lytScroll4xnBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gridBinding");
                lytScroll4xnBinding7 = null;
            }
            View childAt = lytScroll4xnBinding7.accPager.getChildAt(0);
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
        new com.google.android.material.tabs.AAnYcst(tabLayout, lytScroll4xnBinding3.accPager, new com.google.android.material.tabs.AAnYcst.InterfaceC0860AAnYcst() { // from class: net.one97.storefront.view.viewholder.U8IuGi0
            @Override // com.google.android.material.tabs.AAnYcst.InterfaceC0860AAnYcst
            public final void eszJ2B0a(TabLayout.W7Cnq5 w7Cnq5, int i10) {
                Intrinsics.checkNotNullParameter(w7Cnq5, "tab");
            }
        }).eszJ2B0a();
    }

    @Override // net.one97.storefront.view.viewholder.IHorizontalVH
    public void smoothScrollToPosition(int position) {
        LytScroll4xnBinding lytScroll4xnBinding = this.gridBinding;
        PagerAdapter pagerAdapter = null;
        if (lytScroll4xnBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gridBinding");
            lytScroll4xnBinding = null;
        }
        ViewPager2 viewPager2 = lytScroll4xnBinding.accPager;
        PagerAdapter pagerAdapter2 = this.pagerAdapter;
        if (pagerAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagerAdapter");
        } else {
            pagerAdapter = pagerAdapter2;
        }
        viewPager2.setCurrentItem(position / pagerAdapter.getCHUNK_SIZE(), true);
    }
}
