package net.one97.storefront.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.Gyx10a;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.view.viewholder.HomePortraitVH;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class LayoutWidgetWithBorderBindingImpl extends LayoutWidgetWithBorderBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.header_view_stub, 1);
        sparseIntArray.put(R.id.header_view_stub_v1, 2);
        sparseIntArray.put(R.id.gl_start, 3);
        sparseIntArray.put(R.id.gl_end, 4);
        sparseIntArray.put(R.id.gl_top, 5);
        sparseIntArray.put(R.id.gl_bottom, 6);
        sparseIntArray.put(R.id.acc_rv, 7);
    }

    public LayoutWidgetWithBorderBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 8, sIncludes, sViewsWithIds));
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
        HomePortraitVH homePortraitVH = this.mHandler;
        CustomAction customAction = this.mCustomAction;
        net.one97.storefront.modal.sfcommon.View view = this.mView;
        long j11 = 10 & j10;
        long j12 = 12 & j10;
        long j13 = j10 & 9;
        if (j11 != 0) {
            if (this.headerViewStub.zPJpxWz()) {
                this.headerViewStub.dUI84().setVariable(BR.handler, homePortraitVH);
            }
            if (this.headerViewStubV1.zPJpxWz()) {
                this.headerViewStubV1.dUI84().setVariable(BR.handler, homePortraitVH);
            }
        }
        if (j13 != 0) {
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

    @Override // net.one97.storefront.databinding.LayoutWidgetWithBorderBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LayoutWidgetWithBorderBinding
    public void setHandler(HomePortraitVH homePortraitVH) {
        this.mHandler = homePortraitVH;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.handler == i10) {
            setHandler((HomePortraitVH) obj);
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

    @Override // net.one97.storefront.databinding.LayoutWidgetWithBorderBinding
    public void setView(net.one97.storefront.modal.sfcommon.View view) {
        updateRegistration(0, view);
        this.mView = view;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.view);
        super.requestRebind();
    }

    private LayoutWidgetWithBorderBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (ConstraintLayout) objArr[0], (RecyclerView) objArr[7], (Guideline) objArr[6], (Guideline) objArr[4], (Guideline) objArr[3], (Guideline) objArr[5], new Gyx10a((ViewStub) objArr[1]), new Gyx10a((ViewStub) objArr[2]));
        this.mDirtyFlags = -1L;
        this.accLlParent.setTag(null);
        this.headerViewStub.qLLw0g(this);
        this.headerViewStubV1.qLLw0g(this);
        setRootTag(view);
        invalidateAll();
    }
}
