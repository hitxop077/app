package net.one97.storefront.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Gyx10a;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.customviews.WrapHeightFrameLayout;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.view.viewholder.SFShortcutWidget;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class LayoutComposeBindingImpl extends LayoutComposeBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.header_view_stub_v1, 2);
        sparseIntArray.put(R.id.ll_layout, 3);
        sparseIntArray.put(R.id.divider_top, 4);
        sparseIntArray.put(R.id.header_barrier, 5);
        sparseIntArray.put(R.id.compose_view_container, 6);
        sparseIntArray.put(R.id.compose_view, 7);
        sparseIntArray.put(R.id.divider_bottom, 8);
        sparseIntArray.put(R.id.shimmer_layout, 9);
        sparseIntArray.put(R.id.ll_shimmer, 10);
    }

    public LayoutComposeBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 11, sIncludes, sViewsWithIds));
    }

    private boolean onChangeView(net.one97.storefront.modal.sfcommon.View view, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        SFShortcutWidget sFShortcutWidget = this.mHandler;
        CustomAction customAction = this.mCustomAction;
        net.one97.storefront.modal.sfcommon.View view = this.mView;
        long j11 = 10 & j10;
        long j12 = 12 & j10;
        long j13 = j10 & 9;
        if (j12 != 0) {
            CommonTextBindings.setHeaderTextTheme(this.headerTv, customAction);
            if (this.headerViewStubV1.zPJpxWz()) {
                this.headerViewStubV1.dUI84().setVariable(BR.customAction, customAction);
            }
        }
        if (j11 != 0 && this.headerViewStubV1.zPJpxWz()) {
            this.headerViewStubV1.dUI84().setVariable(BR.handler, sFShortcutWidget);
        }
        if (j13 != 0 && this.headerViewStubV1.zPJpxWz()) {
            this.headerViewStubV1.dUI84().setVariable(BR.view, view);
        }
        if (this.headerViewStubV1.dUI84() != null) {
            VI3TfJlk.executeBindingsOn(this.headerViewStubV1.dUI84());
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.mDirtyFlags != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return onChangeView((net.one97.storefront.modal.sfcommon.View) obj, i11);
    }

    @Override // net.one97.storefront.databinding.LayoutComposeBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LayoutComposeBinding
    public void setHandler(SFShortcutWidget sFShortcutWidget) {
        this.mHandler = sFShortcutWidget;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.handler == i10) {
            setHandler((SFShortcutWidget) obj);
            return true;
        }
        if (BR.customAction == i10) {
            setCustomAction((CustomAction) obj);
            return true;
        }
        if (BR.view != i10) {
            return false;
        }
        setView((net.one97.storefront.modal.sfcommon.View) obj);
        return true;
    }

    @Override // net.one97.storefront.databinding.LayoutComposeBinding
    public void setView(net.one97.storefront.modal.sfcommon.View view) {
        updateRegistration(0, view);
        this.mView = view;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.view);
        super.requestRebind();
    }

    private LayoutComposeBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (ComposeView) objArr[7], (WrapHeightFrameLayout) objArr[6], (View) objArr[8], (View) objArr[4], (Barrier) objArr[5], (SFRobotoTextView) objArr[1], new Gyx10a((ViewStub) objArr[2]), (ConstraintLayout) objArr[3], (LinearLayout) objArr[10], (ShimmerFrameLayout) objArr[9], (FrameLayout) objArr[0]);
        this.mDirtyFlags = -1L;
        this.headerTv.setTag(null);
        this.headerViewStubV1.qLLw0g(this);
        this.shortcutRootWrapper.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
