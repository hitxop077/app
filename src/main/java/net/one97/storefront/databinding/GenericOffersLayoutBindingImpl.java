package net.one97.storefront.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Gyx10a;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewbindings.CommonColorBindings;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.view.viewholder.GenericOfferViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class GenericOffersLayoutBindingImpl extends GenericOffersLayoutBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.header_view_stub, 2);
        sparseIntArray.put(R.id.shimmer_view, 5);
        sparseIntArray.put(R.id.recycler_view, 6);
    }

    public GenericOffersLayoutBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 7, sIncludes, sViewsWithIds));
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
        MetaLayout metaLayout;
        int i10;
        int i11;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        GenericOfferViewHolder genericOfferViewHolder = this.mHandler;
        CustomAction customAction = this.mCustomAction;
        net.one97.storefront.modal.sfcommon.View view = this.mView;
        long j11 = j10 & 13;
        int i12 = 0;
        if ((15 & j10) != 0) {
            if (j11 != 0) {
                metaLayout = view != null ? view.getmMetaLayout() : null;
                i11 = metaLayout != null ? 1 : 0;
                if (j11 != 0) {
                    j10 = i11 != 0 ? j10 | 32 : j10 | 16;
                }
            } else {
                metaLayout = null;
                i11 = 0;
            }
            long j12 = j10 & 11;
            if (j12 != 0) {
                boolean zCheckWidgetHeaderVisibility = genericOfferViewHolder != null ? genericOfferViewHolder.checkWidgetHeaderVisibility(view) : false;
                if (j12 != 0) {
                    j10 |= !zCheckWidgetHeaderVisibility ? 128L : 64L;
                }
                if (zCheckWidgetHeaderVisibility) {
                    i12 = 8;
                }
            }
            i10 = i12;
            i12 = i11;
        } else {
            metaLayout = null;
            i10 = 0;
        }
        String titleTextColor = ((32 & j10) == 0 || metaLayout == null) ? null : metaLayout.getTitleTextColor();
        long j13 = 13 & j10;
        if (j13 == 0 || i12 == 0) {
            titleTextColor = null;
        }
        if ((10 & j10) != 0 && this.headerViewStub.zPJpxWz()) {
            this.headerViewStub.dUI84().setVariable(BR.handler, genericOfferViewHolder);
        }
        if ((9 & j10) != 0 && this.headerViewStub.zPJpxWz()) {
            this.headerViewStub.dUI84().setVariable(BR.view, view);
        }
        if ((12 & j10) != 0) {
            if (this.headerViewStub.zPJpxWz()) {
                this.headerViewStub.dUI84().setVariable(BR.customAction, customAction);
            }
            ConstraintLayout constraintLayout = this.parentLayout;
            CommonColorBindings.setColorBgTheme(constraintLayout, null, VI3TfJlk.getColorFromResource(constraintLayout, R.color.sf_white), VI3TfJlk.getColorFromResource(this.parentLayout, R.color.sf_view_bg_color), customAction);
        }
        if ((j10 & 11) != 0) {
            this.viewAll.setVisibility(i10);
            this.viewTitle.setVisibility(i10);
        }
        if (j13 != 0) {
            CommonTextBindings.setTitleTextThemeWithBETextColor(this.viewTitle, customAction, titleTextColor, false, false, false);
        }
        if (this.headerViewStub.dUI84() != null) {
            VI3TfJlk.executeBindingsOn(this.headerViewStub.dUI84());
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

    @Override // net.one97.storefront.databinding.GenericOffersLayoutBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.GenericOffersLayoutBinding
    public void setHandler(GenericOfferViewHolder genericOfferViewHolder) {
        this.mHandler = genericOfferViewHolder;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.handler == i10) {
            setHandler((GenericOfferViewHolder) obj);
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

    @Override // net.one97.storefront.databinding.GenericOffersLayoutBinding
    public void setView(net.one97.storefront.modal.sfcommon.View view) {
        updateRegistration(0, view);
        this.mView = view;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.view);
        super.requestRebind();
    }

    private GenericOffersLayoutBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, new Gyx10a((ViewStub) objArr[2]), (ConstraintLayout) objArr[1], (RecyclerView) objArr[6], (ShimmerFrameLayout) objArr[0], (SFBaseImageView) objArr[5], (TextView) objArr[4], (TextView) objArr[3]);
        this.mDirtyFlags = -1L;
        this.headerViewStub.qLLw0g(this);
        this.parentLayout.setTag(null);
        this.shimmerLayout.setTag(null);
        this.viewAll.setTag(null);
        this.viewTitle.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
