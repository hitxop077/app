package net.one97.storefront.listeners;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RkdvoZ;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0018\b\u0007\u0018\u00002\u00020\u0001:\u0001&B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u00020\u000f*\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0016\u0010$\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lnet/one97/storefront/listeners/SnapOnScrollListener;", "Landroidx/recyclerview/widget/RecyclerView$AXWzg4r;", "Landroidx/recyclerview/widget/RkdvoZ;", "snapHelper", "Lnet/one97/storefront/listeners/SnapOnScrollListener$Behavior;", "behavior", "Lnet/one97/storefront/listeners/ISnapPositionChangeListener;", "onSnapPositionChangeListener", "<init>", "(Landroidx/recyclerview/widget/RkdvoZ;Lnet/one97/storefront/listeners/SnapOnScrollListener$Behavior;Lnet/one97/storefront/listeners/ISnapPositionChangeListener;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "maybeNotifySnapPositionChange", "(Landroidx/recyclerview/widget/RecyclerView;)V", "", "dx", "dy", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", "newState", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", "getSnapPosition", "(Landroidx/recyclerview/widget/RkdvoZ;Landroidx/recyclerview/widget/RecyclerView;)I", "Landroidx/recyclerview/widget/RkdvoZ;", "Lnet/one97/storefront/listeners/SnapOnScrollListener$Behavior;", "getBehavior", "()Lnet/one97/storefront/listeners/SnapOnScrollListener$Behavior;", "setBehavior", "(Lnet/one97/storefront/listeners/SnapOnScrollListener$Behavior;)V", "Lnet/one97/storefront/listeners/ISnapPositionChangeListener;", "getOnSnapPositionChangeListener", "()Lnet/one97/storefront/listeners/ISnapPositionChangeListener;", "setOnSnapPositionChangeListener", "(Lnet/one97/storefront/listeners/ISnapPositionChangeListener;)V", "snapPosition", "I", "Behavior", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SnapOnScrollListener extends RecyclerView.AXWzg4r {
    public static final int $stable = 8;
    private Behavior behavior;
    private ISnapPositionChangeListener onSnapPositionChangeListener;
    private final RkdvoZ snapHelper;
    private int snapPosition;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lnet/one97/storefront/listeners/SnapOnScrollListener$Behavior;", "", "<init>", "(Ljava/lang/String;I)V", "NOTIFY_ON_SCROLL", "NOTIFY_ON_SCROLL_STATE_IDLE", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Behavior {
        NOTIFY_ON_SCROLL,
        NOTIFY_ON_SCROLL_STATE_IDLE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Behavior> getEntries() {
            return $ENTRIES;
        }
    }

    public /* synthetic */ SnapOnScrollListener(RkdvoZ rkdvoZ, Behavior behavior, ISnapPositionChangeListener iSnapPositionChangeListener, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(rkdvoZ, (i10 & 2) != 0 ? Behavior.NOTIFY_ON_SCROLL : behavior, (i10 & 4) != 0 ? null : iSnapPositionChangeListener);
    }

    private final void maybeNotifySnapPositionChange(RecyclerView recyclerView) {
        int snapPosition = getSnapPosition(this.snapHelper, recyclerView);
        if (this.snapPosition != snapPosition) {
            RecyclerView.GU39Hcg adapter = recyclerView.getAdapter();
            if (snapPosition < (adapter != null ? adapter.getItemCount() : 0)) {
                ISnapPositionChangeListener iSnapPositionChangeListener = this.onSnapPositionChangeListener;
                if (iSnapPositionChangeListener != null) {
                    iSnapPositionChangeListener.onSnapPositionChange(snapPosition);
                }
                this.snapPosition = snapPosition;
            }
        }
    }

    public final Behavior getBehavior() {
        return this.behavior;
    }

    public final ISnapPositionChangeListener getOnSnapPositionChangeListener() {
        return this.onSnapPositionChangeListener;
    }

    public final int getSnapPosition(RkdvoZ rkdvoZ, RecyclerView recyclerView) {
        View viewFindSnapView;
        Intrinsics.checkNotNullParameter(rkdvoZ, "<this>");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        RecyclerView.VI3TfJlk layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null || (viewFindSnapView = rkdvoZ.findSnapView(layoutManager)) == null) {
            return -1;
        }
        return layoutManager.getPosition(viewFindSnapView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
    public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (this.behavior == Behavior.NOTIFY_ON_SCROLL_STATE_IDLE && newState == 0) {
            maybeNotifySnapPositionChange(recyclerView);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
    public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (this.behavior == Behavior.NOTIFY_ON_SCROLL) {
            maybeNotifySnapPositionChange(recyclerView);
        }
    }

    public final void setBehavior(Behavior behavior) {
        Intrinsics.checkNotNullParameter(behavior, "<set-?>");
        this.behavior = behavior;
    }

    public final void setOnSnapPositionChangeListener(ISnapPositionChangeListener iSnapPositionChangeListener) {
        this.onSnapPositionChangeListener = iSnapPositionChangeListener;
    }

    public SnapOnScrollListener(RkdvoZ snapHelper, Behavior behavior, ISnapPositionChangeListener iSnapPositionChangeListener) {
        Intrinsics.checkNotNullParameter(snapHelper, "snapHelper");
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        this.snapHelper = snapHelper;
        this.behavior = behavior;
        this.onSnapPositionChangeListener = iSnapPositionChangeListener;
        this.snapPosition = -1;
    }
}
