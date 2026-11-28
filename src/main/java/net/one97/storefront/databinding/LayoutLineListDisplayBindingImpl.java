package net.one97.storefront.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.Gyx10a;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.view.viewholder.VerticalListWidgetVH;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class LayoutLineListDisplayBindingImpl extends LayoutLineListDisplayBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.header_view_stub, 1);
        sparseIntArray.put(R.id.header_view_stub_v1, 2);
        sparseIntArray.put(R.id.divider_top, 3);
        sparseIntArray.put(R.id.gl_start, 4);
        sparseIntArray.put(R.id.gl_end, 5);
        sparseIntArray.put(R.id.gl_top, 6);
        sparseIntArray.put(R.id.gl_bottom, 7);
        sparseIntArray.put(R.id.popular_search_rv, 8);
        sparseIntArray.put(R.id.acc_view_all_bottom_container, 9);
        sparseIntArray.put(R.id.divider_bottom, 10);
        sparseIntArray.put(R.id.data_view_group, 11);
        sparseIntArray.put(R.id.shimmer_layout, 12);
        sparseIntArray.put(R.id.shimmer_ll, 13);
    }

    public LayoutLineListDisplayBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 14, sIncludes, sViewsWithIds));
    }

    private boolean onChangeView(net.one97.storefront.modal.sfcommon.View view, int i10) {
        if (i10 == BR._all) {
            synchronized (this) {
                this.mDirtyFlags |= 1;
            }
            return true;
        }
        if (i10 != BR.title) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 8;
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
        VerticalListWidgetVH verticalListWidgetVH = this.mHandler;
        CustomAction customAction = this.mCustomAction;
        net.one97.storefront.modal.sfcommon.View view = this.mView;
        long j11 = 18 & j10;
        long j12 = 20 & j10;
        long j13 = 25 & j10;
        String title = (j13 == 0 || view == null) ? null : view.getTitle();
        if (j11 != 0) {
            if (this.headerViewStub.zPJpxWz()) {
                this.headerViewStub.dUI84().setVariable(BR.handler, verticalListWidgetVH);
            }
            if (this.headerViewStubV1.zPJpxWz()) {
                this.headerViewStubV1.dUI84().setVariable(BR.handler, verticalListWidgetVH);
            }
        }
        if ((j10 & 17) != 0) {
            if (this.headerViewStub.zPJpxWz()) {
                this.headerViewStub.dUI84().setVariable(BR.view, view);
            }
            if (this.headerViewStubV1.zPJpxWz()) {
                this.headerViewStubV1.dUI84().setVariable(BR.view, view);
            }
        }
        if (j12 != 0) {
            if (this.headerViewStub.zPJpxWz()) {
                this.headerViewStub.dUI84().setVariable(BR.customAction, customAction);
            }
            if (this.headerViewStubV1.zPJpxWz()) {
                this.headerViewStubV1.dUI84().setVariable(BR.customAction, customAction);
            }
        }
        if (j13 != 0 && VI3TfJlk.getBuildSdkInt() >= 4) {
            this.rootView.setContentDescription(title);
        }
        if (this.accViewAllBottomContainer.dUI84() != null) {
            VI3TfJlk.executeBindingsOn(this.accViewAllBottomContainer.dUI84());
        }
        if (this.headerViewStub.dUI84() != null) {
            VI3TfJlk.executeBindingsOn(this.headerViewStub.dUI84());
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
            this.mDirtyFlags = 16L;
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

    @Override // net.one97.storefront.databinding.LayoutLineListDisplayBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LayoutLineListDisplayBinding
    public void setHandler(VerticalListWidgetVH verticalListWidgetVH) {
        this.mHandler = verticalListWidgetVH;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.handler == i10) {
            setHandler((VerticalListWidgetVH) obj);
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

    @Override // net.one97.storefront.databinding.LayoutLineListDisplayBinding
    public void setView(net.one97.storefront.modal.sfcommon.View view) {
        updateRegistration(0, view);
        this.mView = view;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.view);
        super.requestRebind();
    }

    private LayoutLineListDisplayBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, new Gyx10a((ViewStub) objArr[9]), (Group) objArr[11], (View) objArr[10], (View) objArr[3], (Guideline) objArr[7], (Guideline) objArr[5], (Guideline) objArr[4], (Guideline) objArr[6], new Gyx10a((ViewStub) objArr[1]), new Gyx10a((ViewStub) objArr[2]), (RecyclerView) objArr[8], (ConstraintLayout) objArr[0], (ShimmerFrameLayout) objArr[12], (LinearLayout) objArr[13]);
        this.mDirtyFlags = -1L;
        this.accViewAllBottomContainer.qLLw0g(this);
        this.headerViewStub.qLLw0g(this);
        this.headerViewStubV1.qLLw0g(this);
        this.rootView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
