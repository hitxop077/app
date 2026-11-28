package net.one97.storefront.client.internal;

import android.os.Handler;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.common.ISFOnScrollListener;
import net.one97.storefront.utils.ExcludeFromJacocoGeneratedReport;
import net.one97.storefront.widgets.component.tooltip.SfTooltipManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"net/one97/storefront/client/internal/SFRVObserver$scrollListener$1", "Landroidx/recyclerview/widget/RecyclerView$AXWzg4r;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "dx", "dy", "", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", "newState", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFRVObserver$scrollListener$1 extends RecyclerView.AXWzg4r {
    final /* synthetic */ SFRVObserver this$0;

    public SFRVObserver$scrollListener$1(SFRVObserver sFRVObserver) {
        this.this$0 = sFRVObserver;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onScrollStateChanged$lambda$0(SFRVObserver sFRVObserver, RecyclerView recyclerView) {
        if (!Intrinsics.areEqual(sFRVObserver.rv, recyclerView)) {
            sFRVObserver.logd("tooltip", "scroll state is idle called, not for main rv " + sFRVObserver.rv + " this is for horizontal rv " + recyclerView + " " + sFRVObserver);
            sFRVObserver.logd("tooltip", "scroll state is called, not for main rv state " + sFRVObserver.rv.getScrollState() + " horizontal rv state " + recyclerView.getScrollState());
            if (sFRVObserver.rv.getScrollState() != 0) {
                sFRVObserver.logd("tooltip", "scroll state of main RV is not idle so returning " + sFRVObserver);
                return;
            }
        }
        if (recyclerView.getScrollState() != 0) {
            sFRVObserver.logd("tooltip", "scroll state is not idle after 100 ms " + recyclerView.getScrollState() + " " + sFRVObserver);
            return;
        }
        sFRVObserver.logd("tooltip", "scroll state is idle for current rv " + sFRVObserver);
        SfTooltipManager sfTooltipManager = sFRVObserver.tooltipManager;
        if (sfTooltipManager != null) {
            sfTooltipManager.onScrolled(sFRVObserver.rv != recyclerView);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
    @ExcludeFromJacocoGeneratedReport
    public void onScrollStateChanged(final RecyclerView recyclerView, int newState) {
        String str;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, newState);
        this.this$0.logd("SFRVObserver-tooltip", "onScrollStateChanged called");
        SfTooltipManager sfTooltipManager = this.this$0.tooltipManager;
        boolean zEquals = (sfTooltipManager == null || (str = sfTooltipManager.toolTipType()) == null) ? false : str.equals("walkthrough");
        if (newState == 0) {
            SFRVObserver sFRVObserver = this.this$0;
            sFRVObserver.logd("tooltip", "tooltipManager onScrolled " + sFRVObserver.tooltipManager);
            Handler handler = new Handler();
            final SFRVObserver sFRVObserver2 = this.this$0;
            handler.postDelayed(new Runnable() { // from class: net.one97.storefront.client.internal.NUIvmoc
                @Override // java.lang.Runnable
                public final void run() {
                    SFRVObserver$scrollListener$1.onScrollStateChanged$lambda$0(sFRVObserver2, recyclerView);
                }
            }, 100L);
        } else if (newState != 1) {
            SFRVObserver sFRVObserver3 = this.this$0;
            sFRVObserver3.logd("tooltip", "tooltipManager is settling  " + sFRVObserver3.tooltipManager + " " + this.this$0);
        } else {
            SFRVObserver sFRVObserver4 = this.this$0;
            sFRVObserver4.logd("tooltip", "tooltipManager dragging " + sFRVObserver4.tooltipManager + " " + this.this$0);
            if (zEquals) {
                this.this$0.logd("tooltip", "tooltipManager dragging aborting walkthrough as this is not programmatically scrolled ");
                SfTooltipManager sfTooltipManager2 = this.this$0.tooltipManager;
                if (sfTooltipManager2 != null) {
                    sfTooltipManager2.resetWalkthroughFromVertical();
                }
            }
            SfTooltipManager sfTooltipManager3 = this.this$0.tooltipManager;
            if (sfTooltipManager3 != null) {
                sfTooltipManager3.setAbortWalkthroughValue();
            }
            SfTooltipManager sfTooltipManager4 = this.this$0.tooltipManager;
            if (sfTooltipManager4 != null) {
                SfTooltipManager.dismissCurrentTooltipPopup$default(sfTooltipManager4, false, 1, null);
            }
        }
        Iterator it2 = this.this$0.listofISFOnScrollListener.iterator();
        while (it2.hasNext()) {
            ((ISFOnScrollListener) it2.next()).onScrollStateChanged(recyclerView, newState);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
    @ExcludeFromJacocoGeneratedReport
    public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, dx, dy);
        this.this$0.executeOnScroll$storefront_release(recyclerView, dx, dy);
    }
}
