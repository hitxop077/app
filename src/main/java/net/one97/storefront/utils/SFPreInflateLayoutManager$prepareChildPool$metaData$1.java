package net.one97.storefront.utils;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.view.viewholder.SFBaseViewHolder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/one97/storefront/utils/SFPreInflateLayoutManager$prepareChildPool$metaData$1", "Lnet/one97/storefront/utils/SFPreInflateLayoutManager$OnCompleteListener;", "onComplete", "", SFConstants.VIEW, "Landroid/view/View;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFPreInflateLayoutManager$prepareChildPool$metaData$1 implements SFPreInflateLayoutManager.OnCompleteListener {
    final /* synthetic */ SFPreInflateLayoutManager.ItemVHListener $itemVHListener;
    final /* synthetic */ ViewGroup $parent;
    final /* synthetic */ int $type;
    final /* synthetic */ String $viewType;
    final /* synthetic */ String $viewTypeInString;
    final /* synthetic */ SFPreInflateLayoutManager this$0;

    public SFPreInflateLayoutManager$prepareChildPool$metaData$1(SFPreInflateLayoutManager.ItemVHListener itemVHListener, int i10, ViewGroup viewGroup, SFPreInflateLayoutManager sFPreInflateLayoutManager, String str, String str2) {
        this.$itemVHListener = itemVHListener;
        this.$type = i10;
        this.$parent = viewGroup;
        this.this$0 = sFPreInflateLayoutManager;
        this.$viewTypeInString = str;
        this.$viewType = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onComplete$lambda$0(SFPreInflateLayoutManager.ItemVHListener itemVHListener, int i10, ViewGroup viewGroup, View view, SFPreInflateLayoutManager sFPreInflateLayoutManager, String str, String str2) {
        try {
            androidx.databinding.VI3TfJlk viewBindingFromView = DataBindingUtils.getViewBindingFromView(viewGroup, view);
            Intrinsics.checkNotNullExpressionValue(viewBindingFromView, "getViewBindingFromView(...)");
            SFBaseViewHolder itemVH = itemVHListener.getItemVH(i10, viewBindingFromView);
            if (str == null) {
                str = str2;
            }
            sFPreInflateLayoutManager.setViewTypeByReflection(itemVH, str, i10);
            Intrinsics.checkNotNull(viewGroup, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
            ((RecyclerView) viewGroup).getRecycledViewPool().q1ORKN(itemVH);
            SFPreInflateLayoutManager.Companion companion = SFPreInflateLayoutManager.INSTANCE;
            companion.logD("prepareChildPool : " + ((RecyclerView) viewGroup).getRecycledViewPool() + ", " + i10 + " size : " + ((RecyclerView) viewGroup).getRecycledViewPool().rjljd6i(i10));
            if (SFArtifact.getInstance().getCommunicationListener().isLoggingEnabled()) {
                companion.logD("Created Child VH for " + i10 + " and added in Pool : " + ((RecyclerView) viewGroup).getRecycledViewPool() + " ," + viewGroup + " total poolsize for viewtype is =" + ((RecyclerView) viewGroup).getRecycledViewPool().rjljd6i(i10));
            }
        } catch (Exception e10) {
            LogUtils.e("SFPreInflateLayoutManager", "prepareChildPool onComplete", e10);
        }
    }

    @Override // net.one97.storefront.utils.SFPreInflateLayoutManager.OnCompleteListener
    public void onComplete(final View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Handler handler = new Handler(Looper.getMainLooper());
        final SFPreInflateLayoutManager.ItemVHListener itemVHListener = this.$itemVHListener;
        final int i10 = this.$type;
        final ViewGroup viewGroup = this.$parent;
        final SFPreInflateLayoutManager sFPreInflateLayoutManager = this.this$0;
        final String str = this.$viewTypeInString;
        final String str2 = this.$viewType;
        handler.post(new Runnable() { // from class: net.one97.storefront.utils.FtRxP0tp
            @Override // java.lang.Runnable
            public final void run() {
                SFPreInflateLayoutManager$prepareChildPool$metaData$1.onComplete$lambda$0(itemVHListener, i10, viewGroup, view, sFPreInflateLayoutManager, str, str2);
            }
        });
    }
}
