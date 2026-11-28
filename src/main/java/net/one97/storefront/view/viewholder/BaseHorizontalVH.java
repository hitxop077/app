package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u00002\u00020\u00012\u00020\u0002B#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lnet/one97/storefront/view/viewholder/BaseHorizontalVH;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "Lnet/one97/storefront/view/viewholder/IHorizontalVH;", "Landroidx/databinding/VI3TfJlk;", "viewDataBinding", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "gaListener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "<init>", "(Landroidx/databinding/VI3TfJlk;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "", "getFirstVisibleItemPosition", "()I", "getLastVisibleItemPosition", "position", "", "smoothScrollToPosition", "(I)V", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "Landroidx/recyclerview/widget/U080F;", "smoothScroller$delegate", "Lkotlin/Lazy;", "getSmoothScroller", "()Landroidx/recyclerview/widget/U080F;", "smoothScroller", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BaseHorizontalVH extends ClickableRVChildViewHolder implements IHorizontalVH {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: smoothScroller$delegate, reason: from kotlin metadata */
    private final Lazy smoothScroller;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseHorizontalVH(androidx.databinding.VI3TfJlk viewDataBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(viewDataBinding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(viewDataBinding, "viewDataBinding");
        this.smoothScroller = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.view.viewholder.Lx1jI
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseHorizontalVH.smoothScroller_delegate$lambda$0(this.njNibPNp);
            }
        });
    }

    private final androidx.recyclerview.widget.U080F getSmoothScroller() {
        return (androidx.recyclerview.widget.U080F) this.smoothScroller.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [net.one97.storefront.view.viewholder.BaseHorizontalVH$smoothScroller$2$1] */
    public static final BaseHorizontalVH$smoothScroller$2$1 smoothScroller_delegate$lambda$0(BaseHorizontalVH baseHorizontalVH) {
        final Context context = baseHorizontalVH.getRecyclerView().getContext();
        return new androidx.recyclerview.widget.U080F(context) { // from class: net.one97.storefront.view.viewholder.BaseHorizontalVH$smoothScroller$2$1
            @Override // androidx.recyclerview.widget.U080F
            public float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                Intrinsics.checkNotNullParameter(displayMetrics, "displayMetrics");
                return 240.0f / displayMetrics.densityDpi;
            }
        };
    }

    @Override // net.one97.storefront.view.viewholder.IHorizontalVH
    public int getFirstVisibleItemPosition() {
        RecyclerView.VI3TfJlk layoutManager = getRecyclerView().getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            return linearLayoutManager.findFirstCompletelyVisibleItemPosition();
        }
        return -1;
    }

    @Override // net.one97.storefront.view.viewholder.IHorizontalVH
    public int getLastVisibleItemPosition() {
        RecyclerView.VI3TfJlk layoutManager = getRecyclerView().getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            return linearLayoutManager.findLastCompletelyVisibleItemPosition();
        }
        return -1;
    }

    public abstract RecyclerView getRecyclerView();

    @Override // net.one97.storefront.view.viewholder.IHorizontalVH
    public void smoothScrollToPosition(int position) {
        RecyclerView recyclerView = getRecyclerView();
        RecyclerView.VI3TfJlk layoutManager = recyclerView.getLayoutManager();
        RecyclerView.GU39Hcg adapter = recyclerView.getAdapter();
        int itemCount = adapter != null ? adapter.getItemCount() : 0;
        androidx.recyclerview.widget.U080F smoothScroller = getSmoothScroller();
        if (position >= itemCount) {
            position = -1;
        }
        smoothScroller.setTargetPosition(position);
        if (getSmoothScroller().getTargetPosition() == -1 || layoutManager == null) {
            return;
        }
        layoutManager.startSmoothScroll(getSmoothScroller());
    }
}
