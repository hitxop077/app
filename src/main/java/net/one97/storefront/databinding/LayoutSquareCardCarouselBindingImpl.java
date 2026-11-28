package net.one97.storefront.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.view.viewbindings.CommonAccessibilityBindings;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.view.viewholder.SfSquareCardCarouselWidget;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class LayoutSquareCardCarouselBindingImpl extends LayoutSquareCardCarouselBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.acc_rv, 3);
        sparseIntArray.put(R.id.acc_title_layout, 4);
        sparseIntArray.put(R.id.shimmer_layout, 5);
        sparseIntArray.put(R.id.shimmer_ll, 6);
    }

    public LayoutSquareCardCarouselBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 7, sIncludes, sViewsWithIds));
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
        CustomAction customAction = this.mCustomAction;
        net.one97.storefront.modal.sfcommon.View view = this.mView;
        long j11 = 20 & j10;
        long j12 = j10 & 25;
        String title = (j12 == 0 || view == null) ? null : view.getTitle();
        if (j12 != 0) {
            if (VI3TfJlk.getBuildSdkInt() >= 4) {
                this.accLlParent.setContentDescription(title);
            }
            cozkde5.XbU7b.osx7Pl0E(this.title, title);
            CommonAccessibilityBindings.setTitleContentDescription(this.title, title);
        }
        if (j11 != 0) {
            CommonTextBindings.setHeaderTextTheme(this.title, customAction);
            TextView textView = this.viewAll;
            CommonTextBindings.setTextColorWithItem(textView, null, customAction, VI3TfJlk.getColorFromResource(textView, R.color.primaryBlue), VI3TfJlk.getColorFromResource(this.viewAll, R.color.cta_color_dark));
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

    @Override // net.one97.storefront.databinding.LayoutSquareCardCarouselBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LayoutSquareCardCarouselBinding
    public void setHandler(SfSquareCardCarouselWidget sfSquareCardCarouselWidget) {
        this.mHandler = sfSquareCardCarouselWidget;
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.handler == i10) {
            setHandler((SfSquareCardCarouselWidget) obj);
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

    @Override // net.one97.storefront.databinding.LayoutSquareCardCarouselBinding
    public void setView(net.one97.storefront.modal.sfcommon.View view) {
        updateRegistration(0, view);
        this.mView = view;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.view);
        super.requestRebind();
    }

    private LayoutSquareCardCarouselBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (RelativeLayout) objArr[0], (RecyclerView) objArr[3], (LinearLayout) objArr[4], (ShimmerFrameLayout) objArr[5], (LinearLayout) objArr[6], (TextView) objArr[1], (TextView) objArr[2]);
        this.mDirtyFlags = -1L;
        this.accLlParent.setTag(null);
        this.title.setTag(null);
        this.viewAll.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
