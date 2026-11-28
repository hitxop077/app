package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Gyx10a;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.customviews.WrapHeightFrameLayout;
import net.one97.storefront.view.viewholder.SFShortcutWidget;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LayoutComposeBinding extends VI3TfJlk {
    public final ComposeView composeView;
    public final WrapHeightFrameLayout composeViewContainer;
    public final View dividerBottom;
    public final View dividerTop;
    public final Barrier headerBarrier;
    public final SFRobotoTextView headerTv;
    public final Gyx10a headerViewStubV1;
    public final ConstraintLayout llLayout;
    public final LinearLayout llShimmer;
    protected CustomAction mCustomAction;
    protected SFShortcutWidget mHandler;
    protected net.one97.storefront.modal.sfcommon.View mView;
    public final ShimmerFrameLayout shimmerLayout;
    public final FrameLayout shortcutRootWrapper;

    public LayoutComposeBinding(Object obj, View view, int i10, ComposeView composeView, WrapHeightFrameLayout wrapHeightFrameLayout, View view2, View view3, Barrier barrier, SFRobotoTextView sFRobotoTextView, Gyx10a gyx10a, ConstraintLayout constraintLayout, LinearLayout linearLayout, ShimmerFrameLayout shimmerFrameLayout, FrameLayout frameLayout) {
        super(obj, view, i10);
        this.composeView = composeView;
        this.composeViewContainer = wrapHeightFrameLayout;
        this.dividerBottom = view2;
        this.dividerTop = view3;
        this.headerBarrier = barrier;
        this.headerTv = sFRobotoTextView;
        this.headerViewStubV1 = gyx10a;
        this.llLayout = constraintLayout;
        this.llShimmer = linearLayout;
        this.shimmerLayout = shimmerFrameLayout;
        this.shortcutRootWrapper = frameLayout;
    }

    public static LayoutComposeBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutComposeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CustomAction getCustomAction() {
        return this.mCustomAction;
    }

    public SFShortcutWidget getHandler() {
        return this.mHandler;
    }

    public net.one97.storefront.modal.sfcommon.View getView() {
        return this.mView;
    }

    public abstract void setCustomAction(CustomAction customAction);

    public abstract void setHandler(SFShortcutWidget sFShortcutWidget);

    public abstract void setView(net.one97.storefront.modal.sfcommon.View view);

    @Deprecated
    public static LayoutComposeBinding bind(View view, Object obj) {
        return (LayoutComposeBinding) VI3TfJlk.bind(obj, view, R.layout.layout_compose);
    }

    @Deprecated
    public static LayoutComposeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutComposeBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_compose, viewGroup, z10, obj);
    }

    public static LayoutComposeBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutComposeBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutComposeBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_compose, null, false, obj);
    }
}
