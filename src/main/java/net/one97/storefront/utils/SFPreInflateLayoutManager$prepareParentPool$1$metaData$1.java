package net.one97.storefront.utils;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.view.viewholder.SFBaseViewHolder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/one97/storefront/utils/SFPreInflateLayoutManager$prepareParentPool$1$metaData$1", "Lnet/one97/storefront/utils/SFPreInflateLayoutManager$OnCompleteListener;", "onComplete", "", SFConstants.VIEW, "Landroid/view/View;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFPreInflateLayoutManager$prepareParentPool$1$metaData$1 implements SFPreInflateLayoutManager.OnCompleteListener {
    final /* synthetic */ ViewGroup $parent;
    final /* synthetic */ SFPreInflateLayoutManager.ItemVHListener $vhListener;
    final /* synthetic */ String $viewType;
    final /* synthetic */ SFPreInflateLayoutManager this$0;

    public SFPreInflateLayoutManager$prepareParentPool$1$metaData$1(SFPreInflateLayoutManager sFPreInflateLayoutManager, String str, SFPreInflateLayoutManager.ItemVHListener itemVHListener, ViewGroup viewGroup) {
        this.this$0 = sFPreInflateLayoutManager;
        this.$viewType = str;
        this.$vhListener = itemVHListener;
        this.$parent = viewGroup;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onComplete$lambda$0(SFPreInflateLayoutManager sFPreInflateLayoutManager, String str, SFPreInflateLayoutManager.ItemVHListener itemVHListener, ViewGroup viewGroup, View view) {
        Intrinsics.checkNotNull(str);
        int adapterType = sFPreInflateLayoutManager.getAdapterType(str);
        int viewHolderFactoryItemType = sFPreInflateLayoutManager.getViewHolderFactoryItemType(str);
        SFPreInflateLayoutManager.Companion companion = SFPreInflateLayoutManager.INSTANCE;
        companion.logD("Inflation of layout achieved for view type -> " + adapterType);
        try {
            androidx.databinding.VI3TfJlk viewBindingFromView = DataBindingUtils.getViewBindingFromView(viewGroup, view);
            Intrinsics.checkNotNullExpressionValue(viewBindingFromView, "getViewBindingFromView(...)");
            SFBaseViewHolder itemVH = itemVHListener.getItemVH(viewHolderFactoryItemType, viewBindingFromView);
            sFPreInflateLayoutManager.setViewTypeByReflection(itemVH, str, adapterType);
            itemVH.initiateChildPreInflation(str);
            if (viewGroup instanceof RecyclerView) {
                ((RecyclerView) viewGroup).getRecycledViewPool().q1ORKN(itemVH);
                companion.logD("SFPreInflateLayoutManager :: prepareParentPool complete, parent : " + viewGroup + ", pool : " + ((RecyclerView) viewGroup).getRecycledViewPool() + " poolsize for type : " + adapterType + " : " + ((RecyclerView) viewGroup).getRecycledViewPool().rjljd6i(adapterType));
                companion.logD("ViewHolder " + itemVH.getClass().getSimpleName() + " added to main pool for type " + adapterType + " poolsize is now " + ((RecyclerView) viewGroup).getRecycledViewPool().rjljd6i(adapterType));
            }
        } catch (Exception e10) {
            LogUtils.e("SFPreInflateLayoutManager", "prepareParentPool onComplete", e10);
        }
    }

    @Override // net.one97.storefront.utils.SFPreInflateLayoutManager.OnCompleteListener
    public void onComplete(final View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Handler handler = new Handler(Looper.getMainLooper());
        final SFPreInflateLayoutManager sFPreInflateLayoutManager = this.this$0;
        final String str = this.$viewType;
        final SFPreInflateLayoutManager.ItemVHListener itemVHListener = this.$vhListener;
        final ViewGroup viewGroup = this.$parent;
        handler.postAtFrontOfQueue(new Runnable() { // from class: net.one97.storefront.utils.PNhZ1c
            @Override // java.lang.Runnable
            public final void run() {
                SFPreInflateLayoutManager$prepareParentPool$1$metaData$1.onComplete$lambda$0(sFPreInflateLayoutManager, str, itemVHListener, viewGroup, view);
            }
        });
    }
}
