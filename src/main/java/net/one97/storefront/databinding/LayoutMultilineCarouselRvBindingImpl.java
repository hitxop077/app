package net.one97.storefront.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.Gyx10a;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.view.viewholder.MultiLineCorouselWidgetVH;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class LayoutMultilineCarouselRvBindingImpl extends LayoutMultilineCarouselRvBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.header_view_stub, 1);
        sparseIntArray.put(R.id.header_view_stub_v1, 2);
        sparseIntArray.put(R.id.group, 5);
        sparseIntArray.put(R.id.gl_start, 6);
        sparseIntArray.put(R.id.gl_end, 7);
        sparseIntArray.put(R.id.gl_top, 8);
        sparseIntArray.put(R.id.gl_bottom, 9);
        sparseIntArray.put(R.id.acc_rv_multiline_list, 10);
    }

    public LayoutMultilineCarouselRvBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 11, sIncludes, sViewsWithIds));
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

    /* JADX WARN: Code duplicated, block: B:58:0x00bd A[PHI: r2
  0x00bd: PHI (r2v2 long) = (r2v1 long), (r2v8 long) binds: [B:46:0x00a4, B:55:0x00b7] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        String subtitle;
        boolean z10;
        boolean z11;
        boolean z12;
        int i10;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        MultiLineCorouselWidgetVH multiLineCorouselWidgetVH = this.mHandler;
        CustomAction customAction = this.mCustomAction;
        net.one97.storefront.modal.sfcommon.View view = this.mView;
        String title = null;
        int i11 = 0;
        if ((j10 & 27) != 0) {
            String title2 = ((j10 & 25) == 0 || view == null) ? null : view.getTitle();
            boolean zCheckWidgetHeaderVisibility = multiLineCorouselWidgetVH != null ? multiLineCorouselWidgetVH.checkWidgetHeaderVisibility(view) : false;
            z10 = !zCheckWidgetHeaderVisibility;
            if ((j10 & 19) != 0) {
                j10 = !zCheckWidgetHeaderVisibility ? j10 | 64 : j10 | 32;
            }
            if ((j10 & 27) != 0) {
                j10 = !zCheckWidgetHeaderVisibility ? j10 | 1024 : j10 | 512;
            }
            if ((j10 & 17) != 0 && view != null) {
                title = view.getSubtitle();
            }
            String str = title;
            title = title2;
            subtitle = str;
        } else {
            subtitle = null;
            z10 = false;
        }
        if ((1024 & j10) != 0) {
            if (view != null) {
                title = view.getTitle();
            }
            z11 = !TextUtils.isEmpty(title);
        } else {
            z11 = false;
        }
        String str2 = title;
        if ((64 & j10) != 0) {
            if (view != null) {
                subtitle = view.getSubtitle();
            }
            z12 = !TextUtils.isEmpty(subtitle);
        } else {
            z12 = false;
        }
        long j11 = j10 & 19;
        if (j11 == 0) {
            i10 = 0;
        } else {
            if (!z10) {
                z12 = false;
            }
            if (j11 != 0) {
                j10 |= z12 ? 4096L : 2048L;
            }
            if (z12) {
                i10 = 0;
            } else {
                i10 = 8;
            }
        }
        long j12 = j10 & 27;
        if (j12 != 0) {
            if (!z10) {
                z11 = false;
            }
            if (j12 != 0) {
                j10 |= z11 ? 256L : 128L;
            }
            if (!z11) {
                i11 = 8;
            }
        }
        int i12 = i11;
        if ((j10 & 18) != 0) {
            if (this.headerViewStub.zPJpxWz()) {
                this.headerViewStub.dUI84().setVariable(BR.handler, multiLineCorouselWidgetVH);
            }
            if (this.headerViewStubV1.zPJpxWz()) {
                this.headerViewStubV1.dUI84().setVariable(BR.handler, multiLineCorouselWidgetVH);
            }
        }
        if ((j10 & 17) != 0) {
            if (this.headerViewStub.zPJpxWz()) {
                this.headerViewStub.dUI84().setVariable(BR.view, view);
            }
            if (this.headerViewStubV1.zPJpxWz()) {
                this.headerViewStubV1.dUI84().setVariable(BR.view, view);
            }
            cozkde5.XbU7b.osx7Pl0E(this.subtitle, subtitle);
        }
        if ((20 & j10) != 0) {
            if (this.headerViewStub.zPJpxWz()) {
                this.headerViewStub.dUI84().setVariable(BR.customAction, customAction);
            }
            if (this.headerViewStubV1.zPJpxWz()) {
                this.headerViewStubV1.dUI84().setVariable(BR.customAction, customAction);
            }
            CommonTextBindings.setSubtitleTextTheme(this.subtitle, customAction);
            CommonTextBindings.setTitleTextTheme(this.viewName, customAction);
        }
        if ((j10 & 19) != 0) {
            this.subtitle.setVisibility(i10);
        }
        if ((j10 & 25) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.viewName, str2);
        }
        if ((j10 & 27) != 0) {
            this.viewName.setVisibility(i12);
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

    @Override // net.one97.storefront.databinding.LayoutMultilineCarouselRvBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LayoutMultilineCarouselRvBinding
    public void setHandler(MultiLineCorouselWidgetVH multiLineCorouselWidgetVH) {
        this.mHandler = multiLineCorouselWidgetVH;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.handler == i10) {
            setHandler((MultiLineCorouselWidgetVH) obj);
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

    @Override // net.one97.storefront.databinding.LayoutMultilineCarouselRvBinding
    public void setView(net.one97.storefront.modal.sfcommon.View view) {
        updateRegistration(0, view);
        this.mView = view;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.view);
        super.requestRebind();
    }

    private LayoutMultilineCarouselRvBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (ConstraintLayout) objArr[0], (RecyclerView) objArr[10], (Guideline) objArr[9], (Guideline) objArr[7], (Guideline) objArr[6], (Guideline) objArr[8], (Group) objArr[5], new Gyx10a((ViewStub) objArr[1]), new Gyx10a((ViewStub) objArr[2]), (TextView) objArr[4], (SFRobotoTextView) objArr[3]);
        this.mDirtyFlags = -1L;
        this.accMultilineListParent.setTag(null);
        this.headerViewStub.qLLw0g(this);
        this.headerViewStubV1.qLLw0g(this);
        this.subtitle.setTag(null);
        this.viewName.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
